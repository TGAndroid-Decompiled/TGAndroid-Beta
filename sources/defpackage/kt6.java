package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class kt6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public kt6(ib7 ib7Var, ha7 ha7Var, Runnable runnable) {
        this.a = (byte) 26;
        this.b = ib7Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        int i;
        xn7 xn7Var;
        long U;
        long S;
        float f;
        float f2;
        float f3;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i2;
        a77 a77Var;
        e20 e20Var;
        p93 p93Var;
        int i3;
        boolean z;
        cnc cncVar;
        cta ctaVar;
        float f4 = 1.0f;
        int i4 = 2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        switch (this.a) {
            case 0:
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) this.c;
                i = ((e) ((qt6) this.b).U).currentAccount;
                pq7 v1 = pq7.v1(i);
                if (fileLocation != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ok4.B(4));
                    sb.append("/");
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    v1.L2 = xyb.i(sb, fileLocation.local_id, ".jpg");
                    v1.getFileLoader().k0(false, 16777216, v1.L2, true);
                    return;
                }
                return;
            case 1:
                rt6 rt6Var = (rt6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                ev6 ev6Var = rt6Var.K;
                ev6Var.O1(false, true);
                if (tL_error == null) {
                    if (rt6Var.r != null && rt6Var.s != null && rt6Var.w != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("phoneFormated", rt6Var.r);
                        bundle.putString("phoneHash", rt6Var.s);
                        bundle.putString("code", rt6Var.w);
                        ev6Var.a2(5, true, bundle, false);
                        return;
                    }
                    ev6Var.a2(0, true, null, true);
                    return;
                } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
                    ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131745673, "ResetAccountCancelledAlert"));
                    return;
                } else {
                    ev6Var.P1(xo6.M0(2131745629, null), tL_error.text);
                    return;
                }
            case 2:
                ((iu6) this.b).y0.S1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 3:
                ((iu6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 4:
                iu6 iu6Var = (iu6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = xo6.M0(2131752522, null);
                alertDialog$Builder.a.X = xo6.a0("CancelLinkSuccess", null, 2131752523, xyb.j(new StringBuilder("+"), iu6Var.b, ao8.g()));
                alertDialog$Builder.j(xo6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new eu6(iu6Var, (byte) 3));
                alertDialog$Builder.o();
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                ro2 ro2Var = ((iu6) this.b).f;
                int i5 = 0;
                while (true) {
                    ep2[] ep2VarArr = ro2Var.f;
                    if (i5 < ep2VarArr.length) {
                        ep2VarArr[i5].E(0.0f);
                        i5++;
                    } else {
                        runnable.run();
                        ro2Var.e = false;
                        return;
                    }
                }
            case 6:
                ((lq3) this.b).a((String) this.c);
                return;
            case 7:
                ArrayList arrayList = (ArrayList) this.c;
                ev6 ev6Var2 = ((dv6) this.b).m0;
                SharedPreferences f1 = pq7.f1();
                if (!f1.getBoolean("firstloginshow", true) && !ev6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    ev6Var2.i0++;
                    try {
                        ev6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        ev6Var2.V1();
                        return;
                    }
                }
                f1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ev6Var2.getParentActivity());
                int i6 = l8c.F5;
                alertDialog$Builder2.l(2131624083, 46, l8c.v0(null, i6, false), null);
                alertDialog$Builder2.m(i6, null);
                alertDialog$Builder2.j(xo6.M0(2131751694, "Continue"), null);
                String M0 = xo6.M0(2131754231, "AllowFillNumber");
                ef efVar = alertDialog$Builder2.a;
                efVar.X = M0;
                ev6Var2.n = ev6Var2.showDialog(efVar, true, null);
                ev6Var2.g0 = true;
                return;
            case 8:
                dv6 dv6Var = (dv6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (dv6Var.o()) {
                    ef efVar2 = new ef(3, null, dv6Var.getContext());
                    efVar2.setOnCancelListener(new zu0(cancellationTokenSource, (byte) 12));
                    efVar2.show();
                    dv6Var.h0 = efVar2;
                    return;
                }
                return;
            case 9:
                ((hv6) this.b).h0((ef) this.c);
                return;
            case 10:
                qx6 qx6Var = (qx6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                qx6Var.g0 = false;
                if (tL_error2 == null) {
                    hx6 s0 = qx6Var.s0();
                    qx6Var.n0.clear();
                    qx6Var.u0(s0);
                    return;
                }
                return;
            case 11:
                qx6 qx6Var2 = ((gx6) this.b).a;
                hx6 s02 = qx6Var2.s0();
                qx6Var2.m0.add(0, (TLRPC.TL_chatInviteExported) ((TLObject) this.c));
                TLRPC.ChatFull chatFull = qx6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    qx6Var2.getMessagesStorage().A1(qx6Var2.d.invitesCount, qx6Var2.n);
                }
                qx6Var2.u0(s02);
                return;
            case 12:
                File file = (File) this.b;
                byte[] bArr = (byte[]) this.c;
                File file2 = new File(file.getPath() + ".tmp");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                    file2.renameTo(file);
                    return;
                } catch (IOException e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 13:
                f07 f07Var = (f07) this.b;
                if (!((boolean[]) this.c)[0] && (xn7Var = f07Var.U) != null) {
                    xn7Var.run();
                }
                f07Var.U = null;
                return;
            case 14:
                MediaController mediaController = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i7 = mediaController.o0 + 1;
                    mediaController.o0 = i7;
                    m2d m2dVar = mediaController.n0;
                    if (m2dVar != null) {
                        m2dVar.l0();
                    }
                    m2d m2dVar2 = new m2d(false, false);
                    mediaController.n0 = m2dVar2;
                    m2dVar2.N = new re(mediaController, i7, (byte) 8);
                    m2dVar2.i0(Uri.fromFile(file3), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    return;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    m2d m2dVar3 = mediaController.n0;
                    if (m2dVar3 != null) {
                        m2dVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 15:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                ok4.I(((k5) this.b).a).a0((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 16:
                ef efVar3 = (ef) this.b;
                Float f5 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    efVar3.o((int) (f5.floatValue() * 100.0f));
                    return;
                } catch (Exception e4) {
                    tk4.g(e4, true);
                    return;
                }
            case 17:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                ((MediaController) this.b).P((fi7) this.c, true);
                return;
            case 18:
                g33 g33Var = (g33) this.b;
                fi7 fi7Var = (fi7) this.c;
                MediaController mediaController2 = (MediaController) g33Var.c;
                m2d m2dVar4 = mediaController2.m0;
                if ((m2dVar4 != null || mediaController2.I0 != null) && !mediaController2.k0) {
                    try {
                        m2d m2dVar5 = mediaController2.I0;
                        if (m2dVar5 != null) {
                            U = m2dVar5.U();
                            S = ((MediaController) g33Var.c).I0.S();
                            if (S >= 0 && U > 0) {
                                float f6 = (float) U;
                                f3 = ((float) ((MediaController) g33Var.c).I0.J()) / f6;
                                f2 = ((float) S) / f6;
                                if (f2 >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = m2dVar4.U();
                            S = ((MediaController) g33Var.c).m0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float J = ((float) ((MediaController) g33Var.c).m0.J()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) g33Var.c).x0 == 0.0f) {
                                f2 = f;
                                f3 = J;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) g33Var.c;
                        fi7Var.j0 = (int) (U / 1000);
                        fi7Var.b0 = f2;
                        fi7Var.i0 = (int) (S / 1000);
                        fi7Var.e0 = S;
                        fi7Var.f0 = U;
                        fi7Var.g0 = f3;
                        if (f2 >= 0.0f && mediaController3.r0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) g33Var.c;
                            if (elapsedRealtime - mediaController4.s0 >= 1000) {
                                String str = mediaController4.r0;
                                mediaController4.s0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new o17(str, f2, (byte) 0));
                            }
                        }
                        j38.f(fi7Var.K1).k(151, Integer.valueOf(fi7Var.i1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e5) {
                        tk4.g(e5, true);
                        return;
                    }
                }
                return;
            case 19:
                w17 w17Var = (w17) this.b;
                fi7 fi7Var2 = (fi7) this.c;
                TLRPC.Document I0 = fi7Var2.I0();
                TLRPC.Document document = fi7Var2.n3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    w17Var.d.put(ok4.t(null, I0), fi7Var2);
                    ok4 I = ok4.I(w17Var.a.a);
                    if (!fi7.f6(fi7Var2.k)) {
                        i4 = 0;
                    }
                    I.a0(I0, fi7Var2, 3, i4);
                    return;
                }
                return;
            case 20:
                Runnable runnable2 = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable2 != null) {
                    cn.g3(runnable2);
                    return;
                }
                return;
            case 21:
                boolean[] zArr = (boolean[]) this.b;
                n47 n47Var = (n47) this.c;
                if (!zArr[0]) {
                    n47Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 22:
                x57 x57Var = (x57) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = x57Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        x57Var.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        cn.g3(new s27(x57Var, tL_messages_stickerSet, (byte) 1));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    tk4.g(th, true);
                    return;
                }
            case 23:
                x57 x57Var2 = (x57) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    x57Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    x57Var2.getMessagesStorage().b.beginTransaction();
                    x57Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = x57Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i8 = 0; i8 < tL_contacts_topPeers.categories.size(); i8++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i8);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline) {
                            i2 = 1;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            i2 = 2;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            i2 = 3;
                        } else {
                            i2 = 0;
                        }
                        for (int i9 = 0; i9 < tL_topPeerCategoryPeers.peers.size(); i9++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i9);
                            executeFast.requery();
                            executeFast.bindLong(1, fi7.F1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i2);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    x57Var2.getMessagesStorage().b.commitTransaction();
                    cn.g3(new w27(x57Var2, (byte) 6));
                    return;
                } catch (Exception e6) {
                    tk4.g(e6, true);
                    return;
                }
            case 24:
                ArrayList arrayList2 = ((x57) ((f25) this.b).c).E0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                return;
            case 25:
                ArrayList arrayList3 = ((x57) ((ks) this.b).d).E0;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) this.c);
                j38.e().k(307, new Object[0]);
                return;
            case 26:
                ((ib7) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 27:
                ib7 ib7Var = (ib7) this.b;
                px8 px8Var = (px8) this.c;
                ac7 ac7Var = ib7Var.h;
                ib7Var.t = px8Var;
                nd4 nd4Var = new nd4(ib7Var, px8Var);
                px8Var.y(nd4Var);
                ib7Var.u = nd4Var;
                try {
                    ac7Var.l.p(0, px8Var);
                } catch (RemoteException e7) {
                    j3e.e("MediaSessionImpl", "Exception in using media1 API", e7);
                }
                ((qa7) ac7Var.p.b).a.setActive(true);
                jd4 U2 = px8Var.U();
                zsa R0 = px8Var.R0();
                dx8 Q0 = px8Var.Q0();
                dx8 Q02 = px8Var.Q0();
                ow8 j = px8Var.j();
                int x0 = px8Var.x0();
                boolean F0 = px8Var.F0();
                l3d B = px8Var.B();
                wcc T0 = px8Var.T0();
                if (px8Var.m0(18)) {
                    a77Var = px8Var.g0();
                } else {
                    a77Var = a77.M;
                }
                a77 a77Var2 = a77Var;
                if (px8Var.m0(22)) {
                    f4 = px8Var.D();
                }
                float f7 = f4;
                if (px8Var.m0(21)) {
                    e20Var = px8Var.F();
                } else {
                    e20Var = e20.i;
                }
                e20 e20Var2 = e20Var;
                if (px8Var.m0(28)) {
                    p93Var = px8Var.h0();
                } else {
                    p93Var = p93.d;
                }
                p93 p93Var2 = p93Var;
                ll3 H = px8Var.H();
                if (px8Var.m0(23)) {
                    i3 = px8Var.l();
                } else {
                    i3 = 0;
                }
                if (px8Var.m0(23) && px8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = px8Var.s();
                int v0 = px8Var.v0();
                int h = px8Var.h();
                boolean g = px8Var.g();
                boolean f8 = px8Var.f();
                a77 U0 = px8Var.U0();
                long O0 = px8Var.O0();
                long X = px8Var.X();
                long x = px8Var.x();
                if (px8Var.m0(30)) {
                    cncVar = px8Var.f0();
                } else {
                    cncVar = cnc.b;
                }
                ib7Var.s = new lx8(U2, 0, R0, Q0, Q02, 0, j, x0, F0, B, T0, 0, a77Var2, f7, 1.0f, e20Var2, 0, p93Var2, H, i3, z, s, 1, v0, h, g, f8, U0, O0, X, x, cncVar, px8Var.G0());
                ib7Var.f(px8Var.q());
                return;
            case 28:
                q06 q06Var = (q06) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    ctaVar = (cta) q06Var.a;
                    alf.l(ctaVar, "SessionResult must not be null");
                } catch (InterruptedException e8) {
                    e = e8;
                    j3e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    ctaVar = new cta(-1);
                } catch (CancellationException e9) {
                    j3e.h("MediaSessionLegacyStub", "Custom command cancelled", e9);
                    ctaVar = new cta(1);
                } catch (ExecutionException e10) {
                    e = e10;
                    j3e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    ctaVar = new cta(-1);
                }
                resultReceiver.send(ctaVar.a, ctaVar.b);
                return;
            default:
                ((ny2) this.b).accept((jd7) this.c);
                return;
        }
    }

    public kt6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
