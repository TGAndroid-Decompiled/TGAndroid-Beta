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
public final class dt6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public dt6(ab7 ab7Var, z97 z97Var, Runnable runnable) {
        this.a = (byte) 26;
        this.b = ab7Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        int i;
        pn7 pn7Var;
        long U;
        long S;
        float f;
        float f2;
        float f3;
        int i2;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        t67 t67Var;
        c20 c20Var;
        g93 g93Var;
        int i3;
        boolean z;
        g6e g6eVar;
        usa usaVar;
        float f4 = 1.0f;
        int i4 = 2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        switch (this.a) {
            case 0:
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) this.c;
                i = ((e) ((jt6) this.b).U).currentAccount;
                kq7 w1 = kq7.w1(i);
                if (fileLocation != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(hk4.B(4));
                    sb.append("/");
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    w1.L2 = ayb.j(sb, fileLocation.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    return;
                }
                return;
            case 1:
                kt6 kt6Var = (kt6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                xu6 xu6Var = kt6Var.K;
                xu6Var.O1(false, true);
                if (tL_error == null) {
                    if (kt6Var.r != null && kt6Var.s != null && kt6Var.w != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("phoneFormated", kt6Var.r);
                        bundle.putString("phoneHash", kt6Var.s);
                        bundle.putString("code", kt6Var.w);
                        xu6Var.a2(5, true, bundle, false);
                        return;
                    }
                    xu6Var.a2(0, true, null, true);
                    return;
                } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
                    xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131745676, "ResetAccountCancelledAlert"));
                    return;
                } else {
                    xu6Var.P1(qo6.M0(2131745632, null), tL_error.text);
                    return;
                }
            case 2:
                ((cu6) this.b).y0.S1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 3:
                ((cu6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 4:
                cu6 cu6Var = (cu6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = qo6.M0(2131752522, null);
                alertDialog$Builder.a.X = qo6.a0("CancelLinkSuccess", null, 2131752523, ayb.k(new StringBuilder("+"), cu6Var.b, wn8.g()));
                alertDialog$Builder.j(qo6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new yt6(cu6Var, (byte) 3));
                alertDialog$Builder.o();
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                jo2 jo2Var = ((cu6) this.b).f;
                int i5 = 0;
                while (true) {
                    wo2[] wo2VarArr = jo2Var.f;
                    if (i5 < wo2VarArr.length) {
                        wo2VarArr[i5].E(0.0f);
                        i5++;
                    } else {
                        runnable.run();
                        jo2Var.e = false;
                        return;
                    }
                }
            case 6:
                ((eq3) this.b).a((String) this.c);
                return;
            case 7:
                ArrayList arrayList = (ArrayList) this.c;
                xu6 xu6Var2 = ((wu6) this.b).m0;
                SharedPreferences g1 = kq7.g1();
                if (!g1.getBoolean("firstloginshow", true) && !xu6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    xu6Var2.i0++;
                    try {
                        xu6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        xu6Var2.V1();
                        return;
                    }
                }
                g1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xu6Var2.getParentActivity());
                int i6 = ord.F5;
                alertDialog$Builder2.l(2131624083, 46, ord.v0(null, i6, false), null);
                alertDialog$Builder2.m(i6, null);
                alertDialog$Builder2.j(qo6.M0(2131751694, "Continue"), null);
                String M0 = qo6.M0(2131754231, "AllowFillNumber");
                df dfVar = alertDialog$Builder2.a;
                dfVar.X = M0;
                xu6Var2.n = xu6Var2.showDialog(dfVar, true, null);
                xu6Var2.g0 = true;
                return;
            case 8:
                wu6 wu6Var = (wu6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (wu6Var.o()) {
                    df dfVar2 = new df(3, null, wu6Var.getContext());
                    dfVar2.setOnCancelListener(new tu0(cancellationTokenSource, (byte) 12));
                    dfVar2.show();
                    wu6Var.h0 = dfVar2;
                    return;
                }
                return;
            case 9:
                ((av6) this.b).i0((df) this.c);
                return;
            case 10:
                jx6 jx6Var = (jx6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                jx6Var.g0 = false;
                if (tL_error2 == null) {
                    bx6 t0 = jx6Var.t0();
                    jx6Var.n0.clear();
                    jx6Var.v0(t0);
                    return;
                }
                return;
            case 11:
                jx6 jx6Var2 = ((ax6) this.b).a;
                bx6 t02 = jx6Var2.t0();
                jx6Var2.m0.add(0, (TLRPC.TL_chatInviteExported) ((TLObject) this.c));
                TLRPC.ChatFull chatFull = jx6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    jx6Var2.getMessagesStorage().B1(jx6Var2.d.invitesCount, jx6Var2.n);
                }
                jx6Var2.v0(t02);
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
                    mk4.g(e2, true);
                    return;
                }
            case 13:
                xz6 xz6Var = (xz6) this.b;
                if (!((boolean[]) this.c)[0] && (pn7Var = xz6Var.U) != null) {
                    pn7Var.run();
                }
                xz6Var.U = null;
                return;
            case 14:
                MediaController mediaController = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i7 = mediaController.o0 + 1;
                    mediaController.o0 = i7;
                    rle rleVar = mediaController.n0;
                    if (rleVar != null) {
                        rleVar.l0();
                    }
                    rle rleVar2 = new rle(false, false);
                    mediaController.n0 = rleVar2;
                    rleVar2.N = new re(mediaController, i7, (byte) 8);
                    rleVar2.i0(Uri.fromFile(file3), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    return;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    rle rleVar3 = mediaController.n0;
                    if (rleVar3 != null) {
                        rleVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 15:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                hk4.I(((k5) this.b).a).a0((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 16:
                df dfVar3 = (df) this.b;
                Float f5 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    dfVar3.o((int) (f5.floatValue() * 100.0f));
                    return;
                } catch (Exception e4) {
                    mk4.g(e4, true);
                    return;
                }
            case 17:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                ((MediaController) this.b).P((vh7) this.c, true);
                return;
            case 18:
                y23 y23Var = (y23) this.b;
                vh7 vh7Var = (vh7) this.c;
                MediaController mediaController2 = (MediaController) y23Var.c;
                rle rleVar4 = mediaController2.m0;
                if ((rleVar4 != null || mediaController2.I0 != null) && !mediaController2.k0) {
                    try {
                        rle rleVar5 = mediaController2.I0;
                        if (rleVar5 != null) {
                            U = rleVar5.U();
                            S = ((MediaController) y23Var.c).I0.S();
                            if (S >= 0 && U > 0) {
                                float f6 = (float) U;
                                f3 = ((float) ((MediaController) y23Var.c).I0.J()) / f6;
                                f2 = ((float) S) / f6;
                                if (f2 >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = rleVar4.U();
                            S = ((MediaController) y23Var.c).m0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float J = ((float) ((MediaController) y23Var.c).m0.J()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) y23Var.c).x0 == 0.0f) {
                                f2 = f;
                                f3 = J;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) y23Var.c;
                        vh7Var.j0 = (int) (U / 1000);
                        vh7Var.b0 = f2;
                        vh7Var.i0 = (int) (S / 1000);
                        vh7Var.e0 = S;
                        vh7Var.f0 = U;
                        vh7Var.g0 = f3;
                        if (f2 >= 0.0f && mediaController3.r0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) y23Var.c;
                            if (elapsedRealtime - mediaController4.s0 >= 1000) {
                                String str = mediaController4.r0;
                                mediaController4.s0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new h17(str, f2, (byte) 0));
                            }
                        }
                        e38.f(vh7Var.K1).k(151, Integer.valueOf(vh7Var.i1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e5) {
                        mk4.g(e5, true);
                        return;
                    }
                }
                return;
            case 19:
                p17 p17Var = (p17) this.b;
                vh7 vh7Var2 = (vh7) this.c;
                TLRPC.Document I0 = vh7Var2.I0();
                TLRPC.Document document = vh7Var2.n3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    p17Var.d.put(hk4.t(null, I0), vh7Var2);
                    hk4 I = hk4.I(p17Var.a.a);
                    if (!vh7.f6(vh7Var2.k)) {
                        i4 = 0;
                    }
                    I.a0(I0, vh7Var2, 3, i4);
                    return;
                }
                return;
            case 20:
                q57 q57Var = (q57) this.b;
                njc njcVar = (njc) this.c;
                try {
                    q57Var.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    q57Var.getMessagesStorage().b.beginTransaction();
                    q57Var.getMessagesStorage().r1(njcVar.users, njcVar.chats, false, false);
                    SQLitePreparedStatement executeFast = q57Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i8 = 0; i8 < njcVar.categories.size(); i8++) {
                        v9c v9cVar = njcVar.categories.get(i8);
                        u9c u9cVar = v9cVar.category;
                        if (u9cVar == u9c.topPeerCategoryBotsInline) {
                            i2 = 1;
                        } else if (u9cVar == u9c.topPeerCategoryBotsApp) {
                            i2 = 2;
                        } else if (u9cVar == u9c.topPeerCategoryBotsGuestChat) {
                            i2 = 3;
                        } else {
                            i2 = 0;
                        }
                        for (int i9 = 0; i9 < v9cVar.peers.size(); i9++) {
                            t9c t9cVar = v9cVar.peers.get(i9);
                            executeFast.requery();
                            executeFast.bindLong(1, vh7.F1(t9cVar.peer));
                            executeFast.bindInteger(2, i2);
                            executeFast.bindDouble(3, t9cVar.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    q57Var.getMessagesStorage().b.commitTransaction();
                    an.h3(new p27(q57Var, (byte) 9));
                    return;
                } catch (Exception e6) {
                    mk4.g(e6, true);
                    return;
                }
            case 21:
                Runnable runnable2 = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable2 != null) {
                    an.h3(runnable2);
                    return;
                }
                return;
            case 22:
                boolean[] zArr = (boolean[]) this.b;
                g47 g47Var = (g47) this.c;
                if (!zArr[0]) {
                    g47Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 23:
                q57 q57Var2 = (q57) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = q57Var2.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        q57Var2.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        an.h3(new l27(q57Var2, tL_messages_stickerSet, (byte) 1));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    mk4.g(th, true);
                    return;
                }
            case 24:
                ArrayList arrayList2 = ((q57) ((z15) this.b).c).E0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                return;
            case 25:
                ArrayList arrayList3 = ((q57) ((is) this.b).d).E0;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) this.c);
                e38.e().k(307, new Object[0]);
                return;
            case 26:
                ((ab7) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 27:
                ab7 ab7Var = (ab7) this.b;
                kx8 kx8Var = (kx8) this.c;
                sb7 sb7Var = ab7Var.h;
                ab7Var.t = kx8Var;
                gd4 gd4Var = new gd4(ab7Var, kx8Var);
                kx8Var.y(gd4Var);
                ab7Var.u = gd4Var;
                try {
                    sb7Var.l.p(0, kx8Var);
                } catch (RemoteException e7) {
                    rmf.e("MediaSessionImpl", "Exception in using media1 API", e7);
                }
                ((ia7) sb7Var.p.b).a.setActive(true);
                cd4 U2 = kx8Var.U();
                rsa R0 = kx8Var.R0();
                yw8 Q0 = kx8Var.Q0();
                yw8 Q02 = kx8Var.Q0();
                jw8 k = kx8Var.k();
                int x0 = kx8Var.x0();
                boolean F0 = kx8Var.F0();
                rme B = kx8Var.B();
                awd T0 = kx8Var.T0();
                if (kx8Var.m0(18)) {
                    t67Var = kx8Var.g0();
                } else {
                    t67Var = t67.M;
                }
                t67 t67Var2 = t67Var;
                if (kx8Var.m0(22)) {
                    f4 = kx8Var.D();
                }
                float f7 = f4;
                if (kx8Var.m0(21)) {
                    c20Var = kx8Var.F();
                } else {
                    c20Var = c20.i;
                }
                c20 c20Var2 = c20Var;
                if (kx8Var.m0(28)) {
                    g93Var = kx8Var.h0();
                } else {
                    g93Var = g93.d;
                }
                g93 g93Var2 = g93Var;
                el3 H = kx8Var.H();
                if (kx8Var.m0(23)) {
                    i3 = kx8Var.l();
                } else {
                    i3 = 0;
                }
                if (kx8Var.m0(23) && kx8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = kx8Var.s();
                int v0 = kx8Var.v0();
                int h = kx8Var.h();
                boolean g = kx8Var.g();
                boolean f8 = kx8Var.f();
                t67 U0 = kx8Var.U0();
                long O0 = kx8Var.O0();
                long X = kx8Var.X();
                long x = kx8Var.x();
                if (kx8Var.m0(30)) {
                    g6eVar = kx8Var.f0();
                } else {
                    g6eVar = g6e.b;
                }
                ab7Var.s = new gx8(U2, 0, R0, Q0, Q02, 0, k, x0, F0, B, T0, 0, t67Var2, f7, 1.0f, c20Var2, 0, g93Var2, H, i3, z, s, 1, v0, h, g, f8, U0, O0, X, x, g6eVar, kx8Var.G0());
                ab7Var.f(kx8Var.q());
                return;
            case 28:
                i06 i06Var = (i06) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    usaVar = (usa) i06Var.a;
                    i4h.l(usaVar, "SessionResult must not be null");
                } catch (InterruptedException e8) {
                    e = e8;
                    rmf.h("MediaSessionLegacyStub", "Custom command failed", e);
                    usaVar = new usa(-1);
                } catch (CancellationException e9) {
                    rmf.h("MediaSessionLegacyStub", "Custom command cancelled", e9);
                    usaVar = new usa(1);
                } catch (ExecutionException e10) {
                    e = e10;
                    rmf.h("MediaSessionLegacyStub", "Custom command failed", e);
                    usaVar = new usa(-1);
                }
                resultReceiver.send(usaVar.a, usaVar.b);
                return;
            default:
                ((fy2) this.b).accept((bd7) this.c);
                return;
        }
    }

    public dt6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
