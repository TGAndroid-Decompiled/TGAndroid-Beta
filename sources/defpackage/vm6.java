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
public final class vm6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public vm6(d47 d47Var, c37 c37Var, Runnable runnable) {
        this.a = (byte) 25;
        this.b = d47Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        int i;
        eg7 eg7Var;
        long U;
        long S;
        float f;
        float f2;
        int i2;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        vz6 vz6Var;
        n10 n10Var;
        k63 k63Var;
        int i3;
        boolean z;
        ixe ixeVar;
        mia miaVar;
        float f3 = 1.0f;
        int i4 = 2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        switch (this.a) {
            case 0:
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) this.c;
                i = ((e) ((bn6) this.b).U).currentAccount;
                gj7 w1 = gj7.w1(i);
                if (fileLocation != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(og4.B(4));
                    sb.append("/");
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    w1.L2 = emb.k(sb, fileLocation.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    return;
                }
                return;
            case 1:
                cn6 cn6Var = (cn6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                po6 po6Var = cn6Var.K;
                po6Var.O1(false, true);
                if (tL_error == null) {
                    if (cn6Var.r != null && cn6Var.s != null && cn6Var.w != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("phoneFormated", cn6Var.r);
                        bundle.putString("phoneHash", cn6Var.s);
                        bundle.putString("code", cn6Var.w);
                        po6Var.a2(5, true, bundle, false);
                        return;
                    }
                    po6Var.a2(0, true, null, true);
                    return;
                } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
                    po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131745676, "ResetAccountCancelledAlert"));
                    return;
                } else {
                    po6Var.P1(ki6.M0(2131745632, null), tL_error.text);
                    return;
                }
            case 2:
                ((un6) this.b).y0.S1((j5d) ((TLObject) this.c), false);
                return;
            case 3:
                ((un6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 4:
                un6 un6Var = (un6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = ki6.M0(2131752522, null);
                alertDialog$Builder.a.X = ki6.a0("CancelLinkSuccess", null, 2131752523, emb.l(new StringBuilder("+"), un6Var.b, sf8.g()));
                alertDialog$Builder.j(ki6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new qn6(un6Var, (byte) 3));
                alertDialog$Builder.o();
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                ul2 ul2Var = ((un6) this.b).f;
                int i5 = 0;
                while (true) {
                    hm2[] hm2VarArr = ul2Var.f;
                    if (i5 < hm2VarArr.length) {
                        hm2VarArr[i5].E(0.0f);
                        i5++;
                    } else {
                        runnable.run();
                        ul2Var.e = false;
                        return;
                    }
                }
            case 6:
                ((en3) this.b).a((String) this.c);
                return;
            case 7:
                ArrayList arrayList = (ArrayList) this.c;
                po6 po6Var2 = ((oo6) this.b).m0;
                SharedPreferences g1 = gj7.g1();
                if (!g1.getBoolean("firstloginshow", true) && !po6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    po6Var2.i0++;
                    try {
                        po6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        po6Var2.V1();
                        return;
                    }
                }
                g1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(po6Var2.getParentActivity());
                int i6 = aje.F5;
                alertDialog$Builder2.l(2131624083, 46, aje.v0(null, i6, false), null);
                alertDialog$Builder2.m(i6, null);
                alertDialog$Builder2.j(ki6.M0(2131751694, "Continue"), null);
                String M0 = ki6.M0(2131754231, "AllowFillNumber");
                ze zeVar = alertDialog$Builder2.a;
                zeVar.X = M0;
                po6Var2.n = po6Var2.showDialog(zeVar, true, null);
                po6Var2.g0 = true;
                return;
            case 8:
                oo6 oo6Var = (oo6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (oo6Var.o()) {
                    ze zeVar2 = new ze(3, null, oo6Var.getContext());
                    zeVar2.setOnCancelListener(new vt0(cancellationTokenSource, (byte) 12));
                    zeVar2.show();
                    oo6Var.h0 = zeVar2;
                    return;
                }
                return;
            case 9:
                ((so6) this.b).i0((ze) this.c);
                return;
            case 10:
                xq6 xq6Var = (xq6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                xq6Var.g0 = false;
                if (tL_error2 == null) {
                    rq6 t0 = xq6Var.t0();
                    xq6Var.n0.clear();
                    xq6Var.v0(t0);
                    return;
                }
                return;
            case 11:
                xq6 xq6Var2 = (xq6) ((mk4) this.b).a;
                rq6 t02 = xq6Var2.t0();
                xq6Var2.m0.add(0, (xzb) ((TLObject) this.c));
                vub vubVar = xq6Var2.d;
                if (vubVar != null) {
                    vubVar.invitesCount++;
                    xq6Var2.getMessagesStorage().B1(xq6Var2.d.invitesCount, xq6Var2.n);
                }
                xq6Var2.v0(t02);
                return;
            case 12:
                zs6 zs6Var = (zs6) this.b;
                if (!((boolean[]) this.c)[0] && (eg7Var = zs6Var.U) != null) {
                    eg7Var.run();
                }
                zs6Var.U = null;
                return;
            case 13:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i7 = mediaController.o0 + 1;
                    mediaController.o0 = i7;
                    ccf ccfVar = mediaController.n0;
                    if (ccfVar != null) {
                        ccfVar.l0();
                    }
                    ccf ccfVar2 = new ccf(false, false);
                    mediaController.n0 = ccfVar2;
                    ccfVar2.N = new ne(mediaController, i7, (byte) 9);
                    ccfVar2.i0(Uri.fromFile(file), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    ccf ccfVar3 = mediaController.n0;
                    if (ccfVar3 != null) {
                        ccfVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 14:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                og4.I(((j5) this.b).a).a0((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 15:
                ze zeVar3 = (ze) this.b;
                Float f4 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    zeVar3.o((int) (f4.floatValue() * 100.0f));
                    return;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
            case 16:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                ((MediaController) this.b).P((xa7) this.c, true);
                return;
            case 17:
                d03 d03Var = (d03) this.b;
                xa7 xa7Var = (xa7) this.c;
                MediaController mediaController2 = (MediaController) d03Var.c;
                ccf ccfVar4 = mediaController2.m0;
                if ((ccfVar4 != null || mediaController2.I0 != null) && !mediaController2.k0) {
                    try {
                        ccf ccfVar5 = mediaController2.I0;
                        if (ccfVar5 != null) {
                            U = ccfVar5.U();
                            S = ((MediaController) d03Var.c).I0.S();
                            if (S >= 0 && U > 0) {
                                float f5 = (float) U;
                                f2 = ((float) ((MediaController) d03Var.c).I0.J()) / f5;
                                f = ((float) S) / f5;
                                if (f >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = ccfVar4.U();
                            S = ((MediaController) d03Var.c).m0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float J = ((float) ((MediaController) d03Var.c).m0.J()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) d03Var.c).x0 == 0.0f) {
                                f2 = J;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) d03Var.c;
                        xa7Var.j0 = (int) (U / 1000);
                        xa7Var.b0 = f;
                        xa7Var.i0 = (int) (S / 1000);
                        xa7Var.e0 = S;
                        xa7Var.f0 = U;
                        xa7Var.g0 = f2;
                        if (f >= 0.0f && mediaController3.r0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) d03Var.c;
                            if (elapsedRealtime - mediaController4.s0 >= 1000) {
                                String str = mediaController4.r0;
                                mediaController4.s0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new ju6(str, f, (byte) 0));
                            }
                        }
                        yv7.f(xa7Var.K1).k(151, Integer.valueOf(xa7Var.j1()), Float.valueOf(f));
                        return;
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                        return;
                    }
                }
                return;
            case 18:
                ru6 ru6Var = (ru6) this.b;
                xa7 xa7Var2 = (xa7) this.c;
                TLRPC.Document I0 = xa7Var2.I0();
                TLRPC.Document document = xa7Var2.n3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    ru6Var.d.put(og4.t(null, I0), xa7Var2);
                    og4 I = og4.I(ru6Var.a.a);
                    if (!xa7.g6(xa7Var2.k)) {
                        i4 = 0;
                    }
                    I.a0(I0, xa7Var2, 3, i4);
                    return;
                }
                return;
            case 19:
                sy6 sy6Var = (sy6) this.b;
                q7d q7dVar = (q7d) this.c;
                try {
                    sy6Var.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    sy6Var.getMessagesStorage().b.beginTransaction();
                    sy6Var.getMessagesStorage().r1(q7dVar.users, q7dVar.chats, false, false);
                    SQLitePreparedStatement executeFast = sy6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i8 = 0; i8 < q7dVar.categories.size(); i8++) {
                        wsc wscVar = q7dVar.categories.get(i8);
                        usc uscVar = wscVar.category;
                        if (uscVar == usc.topPeerCategoryBotsInline) {
                            i2 = 1;
                        } else if (uscVar == usc.topPeerCategoryBotsApp) {
                            i2 = 2;
                        } else if (uscVar == usc.topPeerCategoryBotsGuestChat) {
                            i2 = 3;
                        } else {
                            i2 = 0;
                        }
                        for (int i9 = 0; i9 < wscVar.peers.size(); i9++) {
                            tsc tscVar = wscVar.peers.get(i9);
                            executeFast.requery();
                            executeFast.bindLong(1, xa7.G1(tscVar.peer));
                            executeFast.bindInteger(2, i2);
                            executeFast.bindDouble(3, tscVar.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    sy6Var.getMessagesStorage().b.commitTransaction();
                    nm.h3(new fy6(sy6Var, (byte) 9));
                    return;
                } catch (Exception e5) {
                    tg4.g(e5, true);
                    return;
                }
            case 20:
                Runnable runnable2 = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable2 != null) {
                    nm.h3(runnable2);
                    return;
                }
                return;
            case 21:
                boolean[] zArr = (boolean[]) this.b;
                lx6 lx6Var = (lx6) this.c;
                if (!zArr[0]) {
                    lx6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 22:
                sy6 sy6Var2 = (sy6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = sy6Var2.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        sy6Var2.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        nm.h3(new ov6(sy6Var2, tL_messages_stickerSet, (byte) 1));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    tg4.g(th, true);
                    return;
                }
            case 23:
                ArrayList arrayList2 = ((sy6) ((zx4) this.b).c).E0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                return;
            case 24:
                ArrayList arrayList3 = ((sy6) ((vr) this.b).d).E0;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) this.c);
                yv7.e().k(307, new Object[0]);
                return;
            case 25:
                ((d47) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 26:
                d47 d47Var = (d47) this.b;
                ap8 ap8Var = (ap8) this.c;
                v47 v47Var = d47Var.h;
                d47Var.t = ap8Var;
                r94 r94Var = new r94(d47Var, ap8Var);
                ap8Var.y(r94Var);
                d47Var.u = r94Var;
                try {
                    v47Var.l.A(0, ap8Var);
                } catch (RemoteException e6) {
                    cdg.e("MediaSessionImpl", "Exception in using media1 API", e6);
                }
                ((l37) v47Var.p.b).a.setActive(true);
                n94 U2 = ap8Var.U();
                jia R0 = ap8Var.R0();
                oo8 Q0 = ap8Var.Q0();
                oo8 Q02 = ap8Var.Q0();
                zn8 j = ap8Var.j();
                int x0 = ap8Var.x0();
                boolean F0 = ap8Var.F0();
                edf B = ap8Var.B();
                cne T0 = ap8Var.T0();
                if (ap8Var.m0(18)) {
                    vz6Var = ap8Var.g0();
                } else {
                    vz6Var = vz6.M;
                }
                vz6 vz6Var2 = vz6Var;
                if (ap8Var.m0(22)) {
                    f3 = ap8Var.D();
                }
                float f6 = f3;
                if (ap8Var.m0(21)) {
                    n10Var = ap8Var.F();
                } else {
                    n10Var = n10.i;
                }
                n10 n10Var2 = n10Var;
                if (ap8Var.m0(28)) {
                    k63Var = ap8Var.h0();
                } else {
                    k63Var = k63.d;
                }
                k63 k63Var2 = k63Var;
                hi3 H = ap8Var.H();
                if (ap8Var.m0(23)) {
                    i3 = ap8Var.l();
                } else {
                    i3 = 0;
                }
                if (ap8Var.m0(23) && ap8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = ap8Var.s();
                int v0 = ap8Var.v0();
                int h = ap8Var.h();
                boolean g = ap8Var.g();
                boolean f7 = ap8Var.f();
                vz6 U0 = ap8Var.U0();
                long O0 = ap8Var.O0();
                long X = ap8Var.X();
                long x = ap8Var.x();
                if (ap8Var.m0(30)) {
                    ixeVar = ap8Var.f0();
                } else {
                    ixeVar = ixe.b;
                }
                d47Var.s = new wo8(U2, 0, R0, Q0, Q02, 0, j, x0, F0, B, T0, 0, vz6Var2, f6, 1.0f, n10Var2, 0, k63Var2, H, i3, z, s, 1, v0, h, g, f7, U0, O0, X, x, ixeVar, ap8Var.G0());
                d47Var.f(ap8Var.q());
                return;
            case 27:
                su5 su5Var = (su5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    miaVar = (mia) su5Var.a;
                    evh.l(miaVar, "SessionResult must not be null");
                } catch (InterruptedException e7) {
                    e = e7;
                    cdg.h("MediaSessionLegacyStub", "Custom command failed", e);
                    miaVar = new mia(-1);
                } catch (CancellationException e8) {
                    cdg.h("MediaSessionLegacyStub", "Custom command cancelled", e8);
                    miaVar = new mia(1);
                } catch (ExecutionException e9) {
                    e = e9;
                    cdg.h("MediaSessionLegacyStub", "Custom command failed", e);
                    miaVar = new mia(-1);
                }
                resultReceiver.send(miaVar.a, miaVar.b);
                return;
            case 28:
                ((nv2) this.b).accept((e67) this.c);
                return;
            default:
                l7 l7Var = (l7) this.c;
                ((r02) this.b).s0(true);
                l7Var.requestFocus();
                nm.h3(new c06(l7Var, (byte) 3));
                return;
        }
    }

    public vm6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
