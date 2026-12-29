package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class dn6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public dn6(l57 l57Var, j47 j47Var, Runnable runnable) {
        this.a = (byte) 28;
        this.b = l57Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte[] bArr;
        int i;
        int i2;
        lh7 lh7Var;
        long U;
        long S;
        float f;
        float f2;
        int i3;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        c17 c17Var;
        n10 n10Var;
        l63 l63Var;
        int i4;
        boolean z;
        l0f l0fVar;
        float f3 = 1.0f;
        int i5 = 2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        switch (this.a) {
            case 0:
                en6 en6Var = (en6) this.b;
                String str = (String) this.c;
                nkc nkcVar = en6Var.n.current_algo;
                boolean z2 = nkcVar instanceof okc;
                if (z2) {
                    bArr = i0i.c(nm.k1(str), (okc) nkcVar);
                } else {
                    bArr = null;
                }
                bn6 bn6Var = new bn6(en6Var, (byte) 2);
                if (z2) {
                    j6d j6dVar = en6Var.n;
                    p5c d = i0i.d(bArr, j6dVar.srp_id, j6dVar.srp_B, (okc) nkcVar);
                    if (d == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        bn6Var.run(null, tL_error);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.password = d;
                    i = ((e) en6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, bn6Var, 10);
                    return;
                }
                return;
            case 1:
                xn6 xn6Var = (xn6) this.b;
                xn6Var.U.O1(false, false);
                nm.x1(xn6Var.U.fragmentView.findFocus());
                xn6Var.U.S1((d8d) ((c8d) this.c), true);
                TLRPC.FileLocation fileLocation = xn6Var.T;
                if (fileLocation != null) {
                    Utilities.f.b(new dn6(xn6Var, fileLocation, (byte) 2));
                    return;
                }
                return;
            case 2:
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i2 = ((e) ((xn6) this.b).U).currentAccount;
                mk7 w1 = mk7.w1(i2);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(pg4.B(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    w1.L2 = mob.k(sb, fileLocation2.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    return;
                }
                return;
            case 3:
                yn6 yn6Var = (yn6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                kp6 kp6Var = yn6Var.K;
                kp6Var.O1(false, true);
                if (tL_error2 == null) {
                    if (yn6Var.r != null && yn6Var.s != null && yn6Var.w != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("phoneFormated", yn6Var.r);
                        bundle.putString("phoneHash", yn6Var.s);
                        bundle.putString("code", yn6Var.w);
                        kp6Var.a2(5, true, bundle, false);
                        return;
                    }
                    kp6Var.a2(0, true, null, true);
                    return;
                } else if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                    kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131745643, "ResetAccountCancelledAlert"));
                    return;
                } else {
                    kp6Var.P1(fj6.M0(2131745599, null), tL_error2.text);
                    return;
                }
            case 4:
                ((po6) this.b).y0.S1((d8d) ((TLObject) this.c), false);
                return;
            case 5:
                ((po6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 6:
                po6 po6Var = (po6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = fj6.M0(2131752522, null);
                alertDialog$Builder.a.X = fj6.a0("CancelLinkSuccess", null, 2131752523, mob.l(new StringBuilder("+"), po6Var.b, kh8.g()));
                alertDialog$Builder.j(fj6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new lo6(po6Var, (byte) 3));
                alertDialog$Builder.o();
                return;
            case 7:
                Runnable runnable = (Runnable) this.c;
                vl2 vl2Var = ((po6) this.b).f;
                int i6 = 0;
                while (true) {
                    im2[] im2VarArr = vl2Var.f;
                    if (i6 < im2VarArr.length) {
                        im2VarArr[i6].E(0.0f);
                        i6++;
                    } else {
                        runnable.run();
                        vl2Var.e = false;
                        return;
                    }
                }
            case 8:
                ((fn3) this.b).a((String) this.c);
                return;
            case 9:
                ArrayList arrayList = (ArrayList) this.c;
                kp6 kp6Var2 = ((jp6) this.b).m0;
                SharedPreferences g1 = mk7.g1();
                if (!g1.getBoolean("firstloginshow", true) && !kp6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    kp6Var2.i0++;
                    try {
                        kp6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        kp6Var2.V1();
                        return;
                    }
                }
                g1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kp6Var2.getParentActivity());
                int i7 = yle.F5;
                alertDialog$Builder2.l(2131624083, 46, yle.v0(null, i7, false), null);
                alertDialog$Builder2.m(i7, null);
                alertDialog$Builder2.j(fj6.M0(2131751694, "Continue"), null);
                String M0 = fj6.M0(2131754231, "AllowFillNumber");
                ze zeVar = alertDialog$Builder2.a;
                zeVar.X = M0;
                kp6Var2.n = kp6Var2.showDialog(zeVar, true, null);
                kp6Var2.g0 = true;
                return;
            case 10:
                jp6 jp6Var = (jp6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (jp6Var.o()) {
                    ze zeVar2 = new ze(3, null, jp6Var.getContext());
                    zeVar2.setOnCancelListener(new vt0(cancellationTokenSource, (byte) 12));
                    zeVar2.show();
                    jp6Var.h0 = zeVar2;
                    return;
                }
                return;
            case 11:
                ((np6) this.b).i0((ze) this.c);
                return;
            case 12:
                sr6 sr6Var = (sr6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                sr6Var.g0 = false;
                if (tL_error3 == null) {
                    mr6 t0 = sr6Var.t0();
                    sr6Var.n0.clear();
                    sr6Var.v0(t0);
                    return;
                }
                return;
            case 13:
                sr6 sr6Var2 = (sr6) ((nk4) this.b).a;
                mr6 t02 = sr6Var2.t0();
                sr6Var2.m0.add(0, (o2c) ((TLObject) this.c));
                dxb dxbVar = sr6Var2.d;
                if (dxbVar != null) {
                    dxbVar.invitesCount++;
                    sr6Var2.getMessagesStorage().C1(sr6Var2.d.invitesCount, sr6Var2.n);
                }
                sr6Var2.v0(t02);
                return;
            case 14:
                File file = (File) this.b;
                byte[] bArr2 = (byte[]) this.c;
                File file2 = new File(file.getPath() + ".tmp");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream.write(bArr2);
                    fileOutputStream.close();
                    file2.renameTo(file);
                    return;
                } catch (IOException e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 15:
                gu6 gu6Var = (gu6) this.b;
                if (!((boolean[]) this.c)[0] && (lh7Var = gu6Var.U) != null) {
                    lh7Var.run();
                }
                gu6Var.U = null;
                return;
            case 16:
                MediaController mediaController = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i8 = mediaController.o0 + 1;
                    mediaController.o0 = i8;
                    yff yffVar = mediaController.n0;
                    if (yffVar != null) {
                        yffVar.l0();
                    }
                    yff yffVar2 = new yff(false, false);
                    mediaController.n0 = yffVar2;
                    yffVar2.N = new ne(mediaController, i8, (byte) 9);
                    yffVar2.i0(Uri.fromFile(file3), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    return;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    yff yffVar3 = mediaController.n0;
                    if (yffVar3 != null) {
                        yffVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 17:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                pg4.I(((j5) this.b).a).a0((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 18:
                ze zeVar3 = (ze) this.b;
                Float f4 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    zeVar3.o((int) (f4.floatValue() * 100.0f));
                    return;
                } catch (Exception e4) {
                    ug4.g(e4, true);
                    return;
                }
            case 19:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                ((MediaController) this.b).P((dc7) this.c, true);
                return;
            case 20:
                f03 f03Var = (f03) this.b;
                dc7 dc7Var = (dc7) this.c;
                MediaController mediaController2 = (MediaController) f03Var.c;
                yff yffVar4 = mediaController2.m0;
                if ((yffVar4 != null || mediaController2.I0 != null) && !mediaController2.k0) {
                    try {
                        yff yffVar5 = mediaController2.I0;
                        if (yffVar5 != null) {
                            U = yffVar5.U();
                            S = ((MediaController) f03Var.c).I0.S();
                            if (S >= 0 && U > 0) {
                                float f5 = (float) U;
                                f2 = ((float) ((MediaController) f03Var.c).I0.J()) / f5;
                                f = ((float) S) / f5;
                                if (f >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = yffVar4.U();
                            S = ((MediaController) f03Var.c).m0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float J = ((float) ((MediaController) f03Var.c).m0.J()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) f03Var.c).x0 == 0.0f) {
                                f2 = J;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) f03Var.c;
                        dc7Var.j0 = (int) (U / 1000);
                        dc7Var.b0 = f;
                        dc7Var.i0 = (int) (S / 1000);
                        dc7Var.e0 = S;
                        dc7Var.f0 = U;
                        dc7Var.g0 = f2;
                        if (f >= 0.0f && mediaController3.r0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) f03Var.c;
                            if (elapsedRealtime - mediaController4.s0 >= 1000) {
                                String str2 = mediaController4.r0;
                                mediaController4.s0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new pv6(str2, f, (byte) 0));
                            }
                        }
                        ex7.f(dc7Var.K1).k(151, Integer.valueOf(dc7Var.j1()), Float.valueOf(f));
                        return;
                    } catch (Exception e5) {
                        ug4.g(e5, true);
                        return;
                    }
                }
                return;
            case 21:
                xv6 xv6Var = (xv6) this.b;
                dc7 dc7Var2 = (dc7) this.c;
                TLRPC.Document I0 = dc7Var2.I0();
                TLRPC.Document document = dc7Var2.o3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    xv6Var.d.put(pg4.t(null, I0), dc7Var2);
                    pg4 I = pg4.I(xv6Var.a.a);
                    if (!dc7.h6(dc7Var2.k)) {
                        i5 = 0;
                    }
                    I.a0(I0, dc7Var2, 3, i5);
                    return;
                }
                return;
            case 22:
                zz6 zz6Var = (zz6) this.b;
                kad kadVar = (kad) this.c;
                try {
                    zz6Var.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    zz6Var.getMessagesStorage().b.beginTransaction();
                    zz6Var.getMessagesStorage().s1(kadVar.users, kadVar.chats, false, false);
                    SQLitePreparedStatement executeFast = zz6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i9 = 0; i9 < kadVar.categories.size(); i9++) {
                        ovc ovcVar = kadVar.categories.get(i9);
                        nvc nvcVar = ovcVar.category;
                        if (nvcVar == nvc.topPeerCategoryBotsInline) {
                            i3 = 1;
                        } else if (nvcVar == nvc.topPeerCategoryBotsApp) {
                            i3 = 2;
                        } else if (nvcVar == nvc.topPeerCategoryBotsGuestChat) {
                            i3 = 3;
                        } else {
                            i3 = 0;
                        }
                        for (int i10 = 0; i10 < ovcVar.peers.size(); i10++) {
                            mvc mvcVar = ovcVar.peers.get(i10);
                            executeFast.requery();
                            executeFast.bindLong(1, dc7.G1(mvcVar.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, mvcVar.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    zz6Var.getMessagesStorage().b.commitTransaction();
                    nm.h3(new mz6(zz6Var, (byte) 9));
                    return;
                } catch (Exception e6) {
                    ug4.g(e6, true);
                    return;
                }
            case 23:
                Runnable runnable2 = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable2 != null) {
                    nm.h3(runnable2);
                    return;
                }
                return;
            case 24:
                boolean[] zArr = (boolean[]) this.b;
                ry6 ry6Var = (ry6) this.c;
                if (!zArr[0]) {
                    ry6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 25:
                zz6 zz6Var2 = (zz6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = zz6Var2.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        zz6Var2.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        nm.h3(new uw6(zz6Var2, tL_messages_stickerSet, (byte) 1));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ug4.g(th, true);
                    return;
                }
            case 26:
                ArrayList arrayList2 = ((zz6) ((ay4) this.b).c).E0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                return;
            case 27:
                ArrayList arrayList3 = ((zz6) ((vr) this.b).d).E0;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) this.c);
                ex7.e().k(307, new Object[0]);
                return;
            case 28:
                ((l57) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            default:
                l57 l57Var = (l57) this.b;
                sq8 sq8Var = (sq8) this.c;
                d67 d67Var = l57Var.h;
                l57Var.t = sq8Var;
                s94 s94Var = new s94(l57Var, sq8Var);
                sq8Var.y(s94Var);
                l57Var.u = s94Var;
                try {
                    d67Var.l.A(0, sq8Var);
                } catch (RemoteException e7) {
                    tgg.e("MediaSessionImpl", "Exception in using media1 API", e7);
                }
                ((s47) d67Var.p.b).a.setActive(true);
                o94 U2 = sq8Var.U();
                dka R0 = sq8Var.R0();
                gq8 Q0 = sq8Var.Q0();
                gq8 Q02 = sq8Var.Q0();
                rp8 j = sq8Var.j();
                int x0 = sq8Var.x0();
                boolean F0 = sq8Var.F0();
                ahf B = sq8Var.B();
                dqe T0 = sq8Var.T0();
                if (sq8Var.m0(18)) {
                    c17Var = sq8Var.g0();
                } else {
                    c17Var = c17.M;
                }
                c17 c17Var2 = c17Var;
                if (sq8Var.m0(22)) {
                    f3 = sq8Var.D();
                }
                float f6 = f3;
                if (sq8Var.m0(21)) {
                    n10Var = sq8Var.F();
                } else {
                    n10Var = n10.i;
                }
                n10 n10Var2 = n10Var;
                if (sq8Var.m0(28)) {
                    l63Var = sq8Var.h0();
                } else {
                    l63Var = l63.d;
                }
                l63 l63Var2 = l63Var;
                ii3 H = sq8Var.H();
                if (sq8Var.m0(23)) {
                    i4 = sq8Var.l();
                } else {
                    i4 = 0;
                }
                if (sq8Var.m0(23) && sq8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = sq8Var.s();
                int v0 = sq8Var.v0();
                int h = sq8Var.h();
                boolean g = sq8Var.g();
                boolean f7 = sq8Var.f();
                c17 U0 = sq8Var.U0();
                long O0 = sq8Var.O0();
                long X = sq8Var.X();
                long x = sq8Var.x();
                if (sq8Var.m0(30)) {
                    l0fVar = sq8Var.f0();
                } else {
                    l0fVar = l0f.b;
                }
                l57Var.s = new oq8(U2, 0, R0, Q0, Q02, 0, j, x0, F0, B, T0, 0, c17Var2, f6, 1.0f, n10Var2, 0, l63Var2, H, i4, z, s, 1, v0, h, g, f7, U0, O0, X, x, l0fVar, sq8Var.G0());
                l57Var.f(sq8Var.q());
                return;
        }
    }

    public dn6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
