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
public final class ht6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ht6(ta7 ta7Var, s97 s97Var, Runnable runnable) {
        this.a = (byte) 25;
        this.b = ta7Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        int i;
        jn7 jn7Var;
        long U;
        long S;
        float f;
        float f2;
        float f3;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i2;
        l67 l67Var;
        e20 e20Var;
        n93 n93Var;
        int i3;
        boolean z;
        tlc tlcVar;
        csa csaVar;
        float f4 = 1.0f;
        int i4 = 2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        switch (this.a) {
            case 0:
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) this.c;
                i = ((e) ((nt6) this.b).U).currentAccount;
                cq7 w1 = cq7.w1(i);
                if (fileLocation != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(mk4.B(4));
                    sb.append("/");
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    w1.L2 = bxb.j(sb, fileLocation.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    return;
                }
                return;
            case 1:
                ot6 ot6Var = (ot6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                bv6 bv6Var = ot6Var.K;
                bv6Var.O1(false, true);
                if (tL_error == null) {
                    if (ot6Var.r != null && ot6Var.s != null && ot6Var.w != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("phoneFormated", ot6Var.r);
                        bundle.putString("phoneHash", ot6Var.s);
                        bundle.putString("code", ot6Var.w);
                        bv6Var.a2(5, true, bundle, false);
                        return;
                    }
                    bv6Var.a2(0, true, null, true);
                    return;
                } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
                    bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131745676, "ResetAccountCancelledAlert"));
                    return;
                } else {
                    bv6Var.P1(uo6.M0(2131745632, null), tL_error.text);
                    return;
                }
            case 2:
                ((fu6) this.b).y0.S1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 3:
                ((fu6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 4:
                fu6 fu6Var = (fu6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = uo6.M0(2131752522, null);
                alertDialog$Builder.a.X = uo6.a0("CancelLinkSuccess", null, 2131752523, bxb.k(new StringBuilder("+"), fu6Var.b, an8.g()));
                alertDialog$Builder.j(uo6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new bu6(fu6Var, (byte) 3));
                alertDialog$Builder.o();
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                po2 po2Var = ((fu6) this.b).f;
                int i5 = 0;
                while (true) {
                    cp2[] cp2VarArr = po2Var.f;
                    if (i5 < cp2VarArr.length) {
                        cp2VarArr[i5].E(0.0f);
                        i5++;
                    } else {
                        runnable.run();
                        po2Var.e = false;
                        return;
                    }
                }
            case 6:
                ((jq3) this.b).a((String) this.c);
                return;
            case 7:
                ArrayList arrayList = (ArrayList) this.c;
                bv6 bv6Var2 = ((av6) this.b).m0;
                SharedPreferences g1 = cq7.g1();
                if (!g1.getBoolean("firstloginshow", true) && !bv6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    bv6Var2.i0++;
                    try {
                        bv6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        bv6Var2.V1();
                        return;
                    }
                }
                g1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bv6Var2.getParentActivity());
                int i6 = d7c.F5;
                alertDialog$Builder2.l(2131624083, 46, d7c.v0(null, i6, false), null);
                alertDialog$Builder2.m(i6, null);
                alertDialog$Builder2.j(uo6.M0(2131751694, "Continue"), null);
                String M0 = uo6.M0(2131754231, "AllowFillNumber");
                ef efVar = alertDialog$Builder2.a;
                efVar.X = M0;
                bv6Var2.n = bv6Var2.showDialog(efVar, true, null);
                bv6Var2.g0 = true;
                return;
            case 8:
                av6 av6Var = (av6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (av6Var.o()) {
                    ef efVar2 = new ef(3, null, av6Var.getContext());
                    efVar2.setOnCancelListener(new yu0(cancellationTokenSource, (byte) 12));
                    efVar2.show();
                    av6Var.h0 = efVar2;
                    return;
                }
                return;
            case 9:
                ((ev6) this.b).h0((ef) this.c);
                return;
            case 10:
                nx6 nx6Var = (nx6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                nx6Var.g0 = false;
                if (tL_error2 == null) {
                    fx6 s0 = nx6Var.s0();
                    nx6Var.n0.clear();
                    nx6Var.v0(s0);
                    return;
                }
                return;
            case 11:
                nx6 nx6Var2 = ((ex6) this.b).a;
                fx6 s02 = nx6Var2.s0();
                nx6Var2.m0.add(0, (TLRPC.TL_chatInviteExported) ((TLObject) this.c));
                TLRPC.ChatFull chatFull = nx6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    nx6Var2.getMessagesStorage().A1(nx6Var2.d.invitesCount, nx6Var2.n);
                }
                nx6Var2.v0(s02);
                return;
            case 12:
                qz6 qz6Var = (qz6) this.b;
                if (!((boolean[]) this.c)[0] && (jn7Var = qz6Var.U) != null) {
                    jn7Var.run();
                }
                qz6Var.U = null;
                return;
            case 13:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i7 = mediaController.o0 + 1;
                    mediaController.o0 = i7;
                    a1d a1dVar = mediaController.n0;
                    if (a1dVar != null) {
                        a1dVar.l0();
                    }
                    a1d a1dVar2 = new a1d(false, false);
                    mediaController.n0 = a1dVar2;
                    a1dVar2.N = new re(mediaController, i7, (byte) 8);
                    a1dVar2.i0(Uri.fromFile(file), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    a1d a1dVar3 = mediaController.n0;
                    if (a1dVar3 != null) {
                        a1dVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 14:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                mk4.I(((k5) this.b).a).a0((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 15:
                ef efVar3 = (ef) this.b;
                Float f5 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    efVar3.o((int) (f5.floatValue() * 100.0f));
                    return;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
            case 16:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                ((MediaController) this.b).P((qh7) this.c, true);
                return;
            case 17:
                e33 e33Var = (e33) this.b;
                qh7 qh7Var = (qh7) this.c;
                MediaController mediaController2 = (MediaController) e33Var.c;
                a1d a1dVar4 = mediaController2.m0;
                if ((a1dVar4 != null || mediaController2.I0 != null) && !mediaController2.k0) {
                    try {
                        a1d a1dVar5 = mediaController2.I0;
                        if (a1dVar5 != null) {
                            U = a1dVar5.U();
                            S = ((MediaController) e33Var.c).I0.S();
                            if (S >= 0 && U > 0) {
                                float f6 = (float) U;
                                f3 = ((float) ((MediaController) e33Var.c).I0.J()) / f6;
                                f2 = ((float) S) / f6;
                                if (f2 >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = a1dVar4.U();
                            S = ((MediaController) e33Var.c).m0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float J = ((float) ((MediaController) e33Var.c).m0.J()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) e33Var.c).x0 == 0.0f) {
                                f2 = f;
                                f3 = J;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) e33Var.c;
                        qh7Var.j0 = (int) (U / 1000);
                        qh7Var.b0 = f2;
                        qh7Var.i0 = (int) (S / 1000);
                        qh7Var.e0 = S;
                        qh7Var.f0 = U;
                        qh7Var.g0 = f3;
                        if (f2 >= 0.0f && mediaController3.r0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) e33Var.c;
                            if (elapsedRealtime - mediaController4.s0 >= 1000) {
                                String str = mediaController4.r0;
                                mediaController4.s0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new z07(str, f2, (byte) 0));
                            }
                        }
                        v28.f(qh7Var.K1).k(151, Integer.valueOf(qh7Var.i1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e4) {
                        rk4.g(e4, true);
                        return;
                    }
                }
                return;
            case 18:
                h17 h17Var = (h17) this.b;
                qh7 qh7Var2 = (qh7) this.c;
                TLRPC.Document I0 = qh7Var2.I0();
                TLRPC.Document document = qh7Var2.n3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    h17Var.d.put(mk4.t(null, I0), qh7Var2);
                    mk4 I = mk4.I(h17Var.a.a);
                    if (!qh7.f6(qh7Var2.k)) {
                        i4 = 0;
                    }
                    I.a0(I0, qh7Var2, 3, i4);
                    return;
                }
                return;
            case 19:
                Runnable runnable2 = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable2 != null) {
                    cn.g3(runnable2);
                    return;
                }
                return;
            case 20:
                boolean[] zArr = (boolean[]) this.b;
                z37 z37Var = (z37) this.c;
                if (!zArr[0]) {
                    z37Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 21:
                i57 i57Var = (i57) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = i57Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        i57Var.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        cn.g3(new e27(i57Var, tL_messages_stickerSet, (byte) 1));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    rk4.g(th, true);
                    return;
                }
            case 22:
                i57 i57Var2 = (i57) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    i57Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    i57Var2.getMessagesStorage().b.beginTransaction();
                    i57Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = i57Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, qh7.F1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i2);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    i57Var2.getMessagesStorage().b.commitTransaction();
                    cn.g3(new i27(i57Var2, (byte) 6));
                    return;
                } catch (Exception e5) {
                    rk4.g(e5, true);
                    return;
                }
            case 23:
                ArrayList arrayList2 = ((i57) ((d25) this.b).c).E0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                return;
            case 24:
                ArrayList arrayList3 = ((i57) ((ks) this.b).d).E0;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) this.c);
                v28.e().k(307, new Object[0]);
                return;
            case 25:
                ((ta7) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 26:
                ta7 ta7Var = (ta7) this.b;
                pw8 pw8Var = (pw8) this.c;
                lb7 lb7Var = ta7Var.h;
                ta7Var.t = pw8Var;
                ld4 ld4Var = new ld4(ta7Var, pw8Var);
                pw8Var.y(ld4Var);
                ta7Var.u = ld4Var;
                try {
                    lb7Var.l.p(0, pw8Var);
                } catch (RemoteException e6) {
                    b2e.e("MediaSessionImpl", "Exception in using media1 API", e6);
                }
                ((ba7) lb7Var.p.b).a.setActive(true);
                hd4 U2 = pw8Var.U();
                zra R0 = pw8Var.R0();
                dw8 Q0 = pw8Var.Q0();
                dw8 Q02 = pw8Var.Q0();
                ov8 j = pw8Var.j();
                int x0 = pw8Var.x0();
                boolean F0 = pw8Var.F0();
                a2d B = pw8Var.B();
                lbc T0 = pw8Var.T0();
                if (pw8Var.m0(18)) {
                    l67Var = pw8Var.g0();
                } else {
                    l67Var = l67.M;
                }
                l67 l67Var2 = l67Var;
                if (pw8Var.m0(22)) {
                    f4 = pw8Var.D();
                }
                float f7 = f4;
                if (pw8Var.m0(21)) {
                    e20Var = pw8Var.F();
                } else {
                    e20Var = e20.i;
                }
                e20 e20Var2 = e20Var;
                if (pw8Var.m0(28)) {
                    n93Var = pw8Var.h0();
                } else {
                    n93Var = n93.d;
                }
                n93 n93Var2 = n93Var;
                jl3 H = pw8Var.H();
                if (pw8Var.m0(23)) {
                    i3 = pw8Var.l();
                } else {
                    i3 = 0;
                }
                if (pw8Var.m0(23) && pw8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = pw8Var.s();
                int v0 = pw8Var.v0();
                int h = pw8Var.h();
                boolean g = pw8Var.g();
                boolean f8 = pw8Var.f();
                l67 U0 = pw8Var.U0();
                long O0 = pw8Var.O0();
                long X = pw8Var.X();
                long x = pw8Var.x();
                if (pw8Var.m0(30)) {
                    tlcVar = pw8Var.f0();
                } else {
                    tlcVar = tlc.b;
                }
                ta7Var.s = new lw8(U2, 0, R0, Q0, Q02, 0, j, x0, F0, B, T0, 0, l67Var2, f7, 1.0f, e20Var2, 0, n93Var2, H, i3, z, s, 1, v0, h, g, f8, U0, O0, X, x, tlcVar, pw8Var.G0());
                ta7Var.f(pw8Var.q());
                return;
            case 27:
                m06 m06Var = (m06) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    csaVar = (csa) m06Var.a;
                    tjf.l(csaVar, "SessionResult must not be null");
                } catch (InterruptedException e7) {
                    e = e7;
                    b2e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    csaVar = new csa(-1);
                } catch (CancellationException e8) {
                    b2e.h("MediaSessionLegacyStub", "Custom command cancelled", e8);
                    csaVar = new csa(1);
                } catch (ExecutionException e9) {
                    e = e9;
                    b2e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    csaVar = new csa(-1);
                }
                resultReceiver.send(csaVar.a, csaVar.b);
                return;
            case 28:
                ((ly2) this.b).accept((uc7) this.c);
                return;
            default:
                n7 n7Var = (n7) this.c;
                ((r22) this.b).r0(true);
                n7Var.requestFocus();
                cn.g3(new y56(n7Var, (byte) 3));
                return;
        }
    }

    public ht6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
