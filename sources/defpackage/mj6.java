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
public final class mj6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mj6(n17 n17Var, l07 l07Var, Runnable runnable) {
        this.a = (byte) 28;
        this.b = n17Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte[] bArr;
        int i;
        int i2;
        kd7 kd7Var;
        boolean z;
        long U;
        long S;
        float f;
        float f2;
        float f3;
        MediaController mediaController;
        rzc rzcVar;
        NativeByteBuffer byteBufferValue;
        int i3;
        ex6 ex6Var;
        i10 i10Var;
        w43 w43Var;
        int i4;
        boolean z2;
        t8f t8fVar;
        float f4 = 1.0f;
        int i5 = 2;
        dpd dpdVar = null;
        switch (this.a) {
            case 0:
                nj6 nj6Var = (nj6) this.b;
                String str = (String) this.c;
                umc umcVar = nj6Var.n.current_algo;
                boolean z3 = umcVar instanceof vmc;
                if (z3) {
                    bArr = k8i.c(pm.k1(str), (vmc) umcVar);
                } else {
                    bArr = null;
                }
                kj6 kj6Var = new kj6(nj6Var, (byte) 2);
                if (z3) {
                    led ledVar = nj6Var.n;
                    t0c d = k8i.d(bArr, ledVar.srp_id, ledVar.srp_B, (vmc) umcVar);
                    if (d == null) {
                        ?? tLObject = new TLObject();
                        tLObject.text = "PASSWORD_HASH_INVALID";
                        kj6Var.run(null, tLObject);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.password = d;
                    i = ((e) nj6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, kj6Var, 10);
                    return;
                }
                return;
            case 1:
                gk6 gk6Var = (gk6) this.b;
                gk6Var.U.O1(false, false);
                pm.x1(gk6Var.U.fragmentView.findFocus());
                gk6Var.U.S1((fgd) ((egd) this.c), true);
                TLRPC.FileLocation fileLocation = gk6Var.T;
                if (fileLocation != null) {
                    Utilities.f.b(new mj6(gk6Var, fileLocation, (byte) 2));
                    return;
                }
                return;
            case 2:
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i2 = ((e) ((gk6) this.b).U).currentAccount;
                gg7 w1 = gg7.w1(i2);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(le4.B(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    w1.L2 = loa.l(sb, fileLocation2.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    return;
                }
                return;
            case 3:
                hk6 hk6Var = (hk6) this.b;
                jxb jxbVar = (jxb) this.c;
                tl6 tl6Var = hk6Var.K;
                tl6Var.O1(false, true);
                if (jxbVar == null) {
                    if (hk6Var.r != null && hk6Var.s != null && hk6Var.w != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("phoneFormated", hk6Var.r);
                        bundle.putString("phoneHash", hk6Var.s);
                        bundle.putString("code", hk6Var.w);
                        tl6Var.a2(5, true, bundle, false);
                        return;
                    }
                    tl6Var.a2(0, true, null, true);
                    return;
                } else if (jxbVar.text.equals("2FA_RECENT_CONFIRM")) {
                    tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131745643, "ResetAccountCancelledAlert"));
                    return;
                } else {
                    tl6Var.P1(rf6.M0(2131745599, null), jxbVar.text);
                    return;
                }
            case 4:
                ((yk6) this.b).y0.S1((fgd) ((TLObject) this.c), false);
                return;
            case 5:
                ((yk6) this.b).k0 = ((jxb) this.c).text;
                return;
            case 6:
                yk6 yk6Var = (yk6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = rf6.M0(2131752522, null);
                alertDialog$Builder.a.X = rf6.a0("CancelLinkSuccess", null, 2131752523, loa.m(new StringBuilder("+"), yk6Var.b, oc8.g()));
                alertDialog$Builder.j(rf6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new uk6(yk6Var, (byte) 3));
                alertDialog$Builder.o();
                return;
            case 7:
                Runnable runnable = (Runnable) this.c;
                ik2 ik2Var = ((yk6) this.b).f;
                int i6 = 0;
                while (true) {
                    vk2[] vk2VarArr = ik2Var.f;
                    if (i6 < vk2VarArr.length) {
                        vk2VarArr[i6].E(0.0f);
                        i6++;
                    } else {
                        runnable.run();
                        ik2Var.e = false;
                        return;
                    }
                }
            case 8:
                ((ol3) this.b).a((String) this.c);
                return;
            case 9:
                ArrayList arrayList = (ArrayList) this.c;
                tl6 tl6Var2 = ((sl6) this.b).n0;
                SharedPreferences g1 = gg7.g1();
                if (!g1.getBoolean("firstloginshow", true) && !tl6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    tl6Var2.i0++;
                    try {
                        tl6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        tl6Var2.V1();
                        return;
                    }
                }
                g1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var2.getParentActivity());
                int i7 = ave.F5;
                alertDialog$Builder2.l(2131624083, 46, ave.v0(null, i7, false), null);
                alertDialog$Builder2.m(i7, null);
                alertDialog$Builder2.j(rf6.M0(2131751694, "Continue"), null);
                String M0 = rf6.M0(2131754231, "AllowFillNumber");
                bf bfVar = alertDialog$Builder2.a;
                bfVar.X = M0;
                tl6Var2.n = tl6Var2.showDialog(bfVar, true, null);
                tl6Var2.g0 = true;
                return;
            case 10:
                sl6 sl6Var = (sl6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (sl6Var.o()) {
                    bf bfVar2 = new bf(3, null, sl6Var.getContext());
                    bfVar2.setOnCancelListener(new kt0(cancellationTokenSource, (byte) 12));
                    bfVar2.show();
                    sl6Var.i0 = bfVar2;
                    return;
                }
                return;
            case 11:
                ((wl6) this.b).f0((bf) this.c);
                return;
            case 12:
                zn6 zn6Var = (zn6) this.b;
                jxb jxbVar2 = (jxb) this.c;
                zn6Var.g0 = false;
                if (jxbVar2 == null) {
                    un6 s0 = zn6Var.s0();
                    zn6Var.n0.clear();
                    zn6Var.u0(s0);
                    return;
                }
                return;
            case 13:
                zn6 zn6Var2 = (zn6) ((ej4) this.b).b;
                un6 s02 = zn6Var2.s0();
                zn6Var2.m0.add(0, (kxb) ((TLObject) this.c));
                lqb lqbVar = zn6Var2.d;
                if (lqbVar != null) {
                    lqbVar.invitesCount++;
                    zn6Var2.getMessagesStorage().C1(zn6Var2.d.invitesCount, zn6Var2.n);
                }
                zn6Var2.u0(s02);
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
                    qe4.g(e2, true);
                    return;
                }
            case 15:
                jq6 jq6Var = (jq6) this.b;
                if (!((boolean[]) this.c)[0] && (kd7Var = jq6Var.U) != null) {
                    kd7Var.run();
                }
                jq6Var.U = null;
                return;
            case 16:
                MediaController mediaController2 = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i8 = mediaController2.o0 + 1;
                    mediaController2.o0 = i8;
                    bof bofVar = mediaController2.n0;
                    if (bofVar != null) {
                        bofVar.l0();
                    }
                    bof bofVar2 = new bof(false, false);
                    mediaController2.n0 = bofVar2;
                    bofVar2.N = new pe(mediaController2, i8, (byte) 10);
                    bofVar2.i0(Uri.fromFile(file3), "other");
                    mediaController2.n0.w0(3);
                    mediaController2.n0.g0();
                    return;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    bof bofVar3 = mediaController2.n0;
                    if (bofVar3 != null) {
                        bofVar3.l0();
                        mediaController2.n0 = null;
                        return;
                    }
                    return;
                }
            case 17:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                le4.I(((l5) this.b).a).a0((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 18:
                bf bfVar3 = (bf) this.b;
                Float f5 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    bfVar3.o((int) (f5.floatValue() * 100.0f));
                    return;
                } catch (Exception e4) {
                    qe4.g(e4, true);
                    return;
                }
            case 19:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                ((MediaController) this.b).P((z77) this.c, true);
                return;
            case 20:
                qy2 qy2Var = (qy2) this.b;
                z77 z77Var = (z77) this.c;
                MediaController mediaController3 = (MediaController) qy2Var.c;
                bof bofVar4 = mediaController3.m0;
                if ((bofVar4 != null || mediaController3.I0 != null) && !mediaController3.k0) {
                    try {
                        bof bofVar5 = mediaController3.I0;
                        if (bofVar5 != null) {
                            U = bofVar5.U();
                            S = ((MediaController) qy2Var.c).I0.S();
                            if (S >= 0 && U > 0) {
                                float f6 = (float) U;
                                f3 = ((float) ((MediaController) qy2Var.c).I0.J()) / f6;
                                f2 = ((float) S) / f6;
                                if (f2 >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = bofVar4.U();
                            S = ((MediaController) qy2Var.c).m0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float J = ((float) ((MediaController) qy2Var.c).m0.J()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) qy2Var.c).x0 == 0.0f) {
                                f2 = f;
                                f3 = J;
                            } else {
                                return;
                            }
                        }
                        mediaController = (MediaController) qy2Var.c;
                        z = true;
                    } catch (Exception e5) {
                        e = e5;
                        z = true;
                    }
                    try {
                        z77Var.j0 = (int) (U / 1000);
                        z77Var.b0 = f2;
                        z77Var.i0 = (int) (S / 1000);
                        z77Var.e0 = S;
                        z77Var.f0 = U;
                        z77Var.g0 = f3;
                        if (f2 >= 0.0f && mediaController.r0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) qy2Var.c;
                            if (elapsedRealtime - mediaController4.s0 >= 1000) {
                                String str2 = mediaController4.r0;
                                mediaController4.s0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new sr6(str2, f2, (byte) 0));
                            }
                        }
                        ws7.f(z77Var.K1).k(151, Integer.valueOf(z77Var.j1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e6) {
                        e = e6;
                        qe4.g(e, z);
                        return;
                    }
                }
                return;
            case 21:
                as6 as6Var = (as6) this.b;
                z77 z77Var2 = (z77) this.c;
                TLRPC.Document I0 = z77Var2.I0();
                TLRPC.Document document = z77Var2.o3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    as6Var.d.put(le4.t(null, I0), z77Var2);
                    le4 I = le4.I(as6Var.a.a);
                    if (!z77.h6(z77Var2.k)) {
                        i5 = 0;
                    }
                    I.a0(I0, z77Var2, 3, i5);
                    return;
                }
                return;
            case 22:
                Runnable runnable2 = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable2 != null) {
                    pm.h3(runnable2);
                    return;
                }
                return;
            case 23:
                boolean[] zArr = (boolean[]) this.b;
                vu6 vu6Var = (vu6) this.c;
                if (!zArr[0]) {
                    vu6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 24:
                cw6 cw6Var = (cw6) this.b;
                rzc rzcVar2 = (rzc) this.c;
                try {
                    SQLiteCursor queryFinalized = cw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + rzcVar2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        dpdVar = dpd.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (dpdVar == null || (rzcVar = dpdVar.set) == null || rzcVar.hash != rzcVar2.hash) {
                        cw6Var.P0(rzcVar2, false);
                    }
                    if (dpdVar != null && dpdVar.set != null) {
                        pm.h3(new xs6(cw6Var, dpdVar, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    qe4.g(th, true);
                    return;
                }
            case 25:
                cw6 cw6Var2 = (cw6) this.b;
                nid nidVar = (nid) this.c;
                try {
                    cw6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    cw6Var2.getMessagesStorage().b.beginTransaction();
                    cw6Var2.getMessagesStorage().s1(nidVar.users, nidVar.chats, false, false);
                    SQLitePreparedStatement executeFast = cw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i9 = 0; i9 < nidVar.categories.size(); i9++) {
                        x1d x1dVar = nidVar.categories.get(i9);
                        w1d w1dVar = x1dVar.category;
                        if (w1dVar == w1d.topPeerCategoryBotsInline) {
                            i3 = 1;
                        } else if (w1dVar == w1d.topPeerCategoryBotsApp) {
                            i3 = 2;
                        } else if (w1dVar == w1d.topPeerCategoryBotsGuestChat) {
                            i3 = 3;
                        } else {
                            i3 = 0;
                        }
                        for (int i10 = 0; i10 < x1dVar.peers.size(); i10++) {
                            v1d v1dVar = x1dVar.peers.get(i10);
                            executeFast.requery();
                            executeFast.bindLong(1, z77.G1(v1dVar.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, v1dVar.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    cw6Var2.getMessagesStorage().b.commitTransaction();
                    pm.h3(new rv6(cw6Var2, (byte) 9));
                    return;
                } catch (Exception e7) {
                    qe4.g(e7, true);
                    return;
                }
            case 26:
                ArrayList arrayList2 = ((cw6) ((kv4) this.b).c).E0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                return;
            case 27:
                ArrayList arrayList3 = ((cw6) ((xr) this.b).d).E0;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) this.c);
                ws7.e().k(307, new Object[0]);
                return;
            case 28:
                ((n17) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            default:
                n17 n17Var = (n17) this.b;
                yl8 yl8Var = (yl8) this.c;
                g27 g27Var = n17Var.h;
                n17Var.t = yl8Var;
                r74 r74Var = new r74(n17Var, yl8Var);
                yl8Var.y(r74Var);
                n17Var.u = r74Var;
                try {
                    g27Var.l.B(0, yl8Var);
                } catch (RemoteException e8) {
                    log.e("MediaSessionImpl", "Exception in using media1 API", e8);
                }
                ((u07) g27Var.p.b).a.setActive(true);
                n74 U2 = yl8Var.U();
                vda R0 = yl8Var.R0();
                ml8 Q0 = yl8Var.Q0();
                ml8 Q02 = yl8Var.Q0();
                xk8 j = yl8Var.j();
                int x0 = yl8Var.x0();
                boolean F0 = yl8Var.F0();
                dpf B = yl8Var.B();
                zye T0 = yl8Var.T0();
                if (yl8Var.m0(18)) {
                    ex6Var = yl8Var.g0();
                } else {
                    ex6Var = ex6.M;
                }
                ex6 ex6Var2 = ex6Var;
                if (yl8Var.m0(22)) {
                    f4 = yl8Var.D();
                }
                float f7 = f4;
                if (yl8Var.m0(21)) {
                    i10Var = yl8Var.F();
                } else {
                    i10Var = i10.i;
                }
                i10 i10Var2 = i10Var;
                if (yl8Var.m0(28)) {
                    w43Var = yl8Var.h0();
                } else {
                    w43Var = w43.d;
                }
                w43 w43Var2 = w43Var;
                qg3 H = yl8Var.H();
                if (yl8Var.m0(23)) {
                    i4 = yl8Var.l();
                } else {
                    i4 = 0;
                }
                if (yl8Var.m0(23) && yl8Var.z0()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean s = yl8Var.s();
                int v0 = yl8Var.v0();
                int h = yl8Var.h();
                boolean g = yl8Var.g();
                boolean d2 = yl8Var.d();
                ex6 U0 = yl8Var.U0();
                long O0 = yl8Var.O0();
                long X = yl8Var.X();
                long x = yl8Var.x();
                if (yl8Var.m0(30)) {
                    t8fVar = yl8Var.f0();
                } else {
                    t8fVar = t8f.b;
                }
                n17Var.s = new ul8(U2, 0, R0, Q0, Q02, 0, j, x0, F0, B, T0, 0, ex6Var2, f7, 1.0f, i10Var2, 0, w43Var2, H, i4, z2, s, 1, v0, h, g, d2, U0, O0, X, x, t8fVar, yl8Var.G0());
                n17Var.f(yl8Var.q());
                return;
        }
    }

    public mj6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
