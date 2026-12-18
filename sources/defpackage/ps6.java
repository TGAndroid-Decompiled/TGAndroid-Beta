package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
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
import org.telegram.ui.ProfileActivity;
public final class ps6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ps6(w97 w97Var, v87 v87Var, Runnable runnable) {
        this.a = (byte) 24;
        this.b = w97Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        hm7 hm7Var;
        long U;
        long S;
        float f;
        float J;
        float f2;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i;
        o57 o57Var;
        e10 e10Var;
        l83 l83Var;
        int i2;
        boolean z;
        ykc ykcVar;
        lra lraVar;
        boolean z2;
        int i3;
        float f3 = 1.0f;
        int i4 = 2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        switch (this.a) {
            case 0:
                ys6 ys6Var = (ys6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = on6.M0(2131752554, null);
                alertDialog$Builder.a.X = on6.a0("CancelLinkSuccess", null, 2131752555, cyb.i(new StringBuilder("+"), ys6Var.b, om8.g()));
                alertDialog$Builder.j(on6.M0(2131752000, null), null);
                alertDialog$Builder.a.setOnDismissListener(new ts6(ys6Var, (byte) 0));
                alertDialog$Builder.o();
                return;
            case 1:
                ((ys6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 2:
                ((ys6) this.b).y0.K1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 3:
                Runnable runnable = (Runnable) this.c;
                on2 on2Var = ((ys6) this.b).f;
                int i5 = 0;
                while (true) {
                    co2[] co2VarArr = on2Var.f;
                    if (i5 < co2VarArr.length) {
                        co2VarArr[i5].E(0.0f);
                        i5++;
                    } else {
                        runnable.run();
                        on2Var.e = false;
                        return;
                    }
                }
            case 4:
                ((gp3) this.b).a((String) this.c);
                return;
            case 5:
                ArrayList arrayList = (ArrayList) this.c;
                ut6 ut6Var = ((tt6) this.b).k0;
                SharedPreferences e1 = ep7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !ut6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    ut6Var.i0++;
                    try {
                        ut6Var.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        ut6Var.N1();
                        return;
                    }
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ut6Var.getParentActivity());
                int i6 = j6c.F5;
                alertDialog$Builder2.l(2131624082, 46, j6c.v0(null, i6, false), null);
                alertDialog$Builder2.m(i6, null);
                alertDialog$Builder2.j(on6.M0(2131751730, "Continue"), null);
                String M0 = on6.M0(2131754263, "AllowFillNumber");
                ee eeVar = alertDialog$Builder2.a;
                eeVar.X = M0;
                ut6Var.n = ut6Var.showDialog(eeVar, true, null);
                ut6Var.g0 = true;
                return;
            case 6:
                tt6 tt6Var = (tt6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (tt6Var.o()) {
                    ee eeVar2 = new ee(3, null, tt6Var.getContext());
                    eeVar2.setOnCancelListener(new zt0(cancellationTokenSource, (byte) 12));
                    eeVar2.show();
                    tt6Var.f0 = eeVar2;
                    return;
                }
                return;
            case 7:
                ((xt6) this.b).h0((ee) this.c);
                return;
            case 8:
                fw6 fw6Var = (fw6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                fw6Var.g0 = false;
                if (tL_error == null) {
                    xv6 s0 = fw6Var.s0();
                    fw6Var.n0.clear();
                    fw6Var.u0(s0);
                    return;
                }
                return;
            case 9:
                fw6 fw6Var2 = ((wv6) this.b).a;
                xv6 s02 = fw6Var2.s0();
                fw6Var2.m0.add(0, (TLRPC.TL_chatInviteExported) ((TLObject) this.c));
                TLRPC.ChatFull chatFull = fw6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    fw6Var2.getMessagesStorage().A1(fw6Var2.d.invitesCount, fw6Var2.n);
                }
                fw6Var2.u0(s02);
                return;
            case 10:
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
                    pj4.g(e2, true);
                    return;
                }
            case 11:
                uy6 uy6Var = (uy6) this.b;
                if (!((boolean[]) this.c)[0] && (hm7Var = uy6Var.U) != null) {
                    hm7Var.run();
                }
                uy6Var.U = null;
                return;
            case 12:
                MediaController mediaController = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i7 = mediaController.o0 + 1;
                    mediaController.o0 = i7;
                    b0d b0dVar = mediaController.n0;
                    if (b0dVar != null) {
                        b0dVar.l0();
                    }
                    b0d b0dVar2 = new b0d(false, false);
                    mediaController.n0 = b0dVar2;
                    b0dVar2.N = new rd(mediaController, i7, (byte) 8);
                    b0dVar2.i0(Uri.fromFile(file3), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    return;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    b0d b0dVar3 = mediaController.n0;
                    if (b0dVar3 != null) {
                        b0dVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 13:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                kj4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 14:
                ee eeVar3 = (ee) this.b;
                Float f4 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    eeVar3.o((int) (f4.floatValue() * 100.0f));
                    return;
                } catch (Exception e4) {
                    pj4.g(e4, true);
                    return;
                }
            case 15:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                ((MediaController) this.b).P((ug7) this.c, true);
                return;
            case 16:
                e23 e23Var = (e23) this.b;
                ug7 ug7Var = (ug7) this.c;
                MediaController mediaController2 = (MediaController) e23Var.c;
                b0d b0dVar4 = mediaController2.m0;
                if ((b0dVar4 != null || mediaController2.I0 != null) && !mediaController2.k0) {
                    try {
                        b0d b0dVar5 = mediaController2.I0;
                        if (b0dVar5 != null) {
                            U = b0dVar5.U();
                            S = ((MediaController) e23Var.c).I0.S();
                            if (S >= 0 && U > 0) {
                                float f5 = (float) U;
                                J = ((float) ((MediaController) e23Var.c).I0.J()) / f5;
                                f2 = ((float) S) / f5;
                                if (f2 >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = b0dVar4.U();
                            S = ((MediaController) e23Var.c).m0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            J = ((float) ((MediaController) e23Var.c).m0.J()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) e23Var.c).x0 == 0.0f) {
                                f2 = f;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) e23Var.c;
                        ug7Var.j0 = (int) (U / 1000);
                        ug7Var.b0 = f2;
                        ug7Var.i0 = (int) (S / 1000);
                        ug7Var.e0 = S;
                        ug7Var.f0 = U;
                        ug7Var.g0 = J;
                        if (f2 >= 0.0f && mediaController3.r0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) e23Var.c;
                            if (elapsedRealtime - mediaController4.s0 >= 1000) {
                                String str = mediaController4.r0;
                                mediaController4.s0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new d07(str, f2, (byte) 0));
                            }
                        }
                        v18.f(ug7Var.K1).k(151, Integer.valueOf(ug7Var.f1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e5) {
                        pj4.g(e5, true);
                        return;
                    }
                }
                return;
            case 17:
                l07 l07Var = (l07) this.b;
                ug7 ug7Var2 = (ug7) this.c;
                TLRPC.Document F0 = ug7Var2.F0();
                TLRPC.Document document = ug7Var2.j3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    l07Var.d.put(kj4.s(null, F0), ug7Var2);
                    kj4 H = kj4.H(l07Var.a.a);
                    if (!ug7.Y5(ug7Var2.k)) {
                        i4 = 0;
                    }
                    H.Z(F0, ug7Var2, 3, i4);
                    return;
                }
                return;
            case 18:
                Runnable runnable2 = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable2 != null) {
                    cm.f3(runnable2);
                    return;
                }
                return;
            case 19:
                boolean[] zArr = (boolean[]) this.b;
                e37 e37Var = (e37) this.c;
                if (!zArr[0]) {
                    e37Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 20:
                l47 l47Var = (l47) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = l47Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        l47Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        cm.f3(new o17(l47Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    pj4.g(th, true);
                    return;
                }
            case 21:
                l47 l47Var2 = (l47) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    l47Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    l47Var2.getMessagesStorage().b.beginTransaction();
                    l47Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = l47Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i8 = 0; i8 < tL_contacts_topPeers.categories.size(); i8++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i8);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline) {
                            i = 1;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            i = 2;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            i = 3;
                        } else {
                            i = 0;
                        }
                        for (int i9 = 0; i9 < tL_topPeerCategoryPeers.peers.size(); i9++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i9);
                            executeFast.requery();
                            executeFast.bindLong(1, ug7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    l47Var2.getMessagesStorage().b.commitTransaction();
                    cm.f3(new k17(l47Var2, (byte) 6));
                    return;
                } catch (Exception e6) {
                    pj4.g(e6, true);
                    return;
                }
            case 22:
                ArrayList arrayList2 = ((l47) ((a15) this.b).c).E0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                return;
            case 23:
                ArrayList arrayList3 = ((l47) ((kr) this.b).d).E0;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) this.c);
                v18.e().k(303, new Object[0]);
                return;
            case 24:
                ((w97) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 25:
                w97 w97Var = (w97) this.b;
                cw8 cw8Var = (cw8) this.c;
                na7 na7Var = w97Var.h;
                w97Var.t = cw8Var;
                hc4 hc4Var = new hc4(w97Var, cw8Var);
                cw8Var.y(hc4Var);
                w97Var.u = hc4Var;
                try {
                    na7Var.l.p(0, cw8Var);
                } catch (RemoteException e7) {
                    v0e.e("MediaSessionImpl", "Exception in using media1 API", e7);
                }
                ((e97) na7Var.p.a).a.setActive(true);
                dc4 U2 = cw8Var.U();
                ira R0 = cw8Var.R0();
                qv8 Q0 = cw8Var.Q0();
                qv8 Q02 = cw8Var.Q0();
                bv8 j = cw8Var.j();
                int x0 = cw8Var.x0();
                boolean F02 = cw8Var.F0();
                b1d B = cw8Var.B();
                uac T0 = cw8Var.T0();
                if (cw8Var.m0(18)) {
                    o57Var = cw8Var.g0();
                } else {
                    o57Var = o57.M;
                }
                o57 o57Var2 = o57Var;
                if (cw8Var.m0(22)) {
                    f3 = cw8Var.D();
                }
                float f6 = f3;
                if (cw8Var.m0(21)) {
                    e10Var = cw8Var.F();
                } else {
                    e10Var = e10.i;
                }
                e10 e10Var2 = e10Var;
                if (cw8Var.m0(28)) {
                    l83Var = cw8Var.h0();
                } else {
                    l83Var = l83.d;
                }
                l83 l83Var2 = l83Var;
                gk3 H2 = cw8Var.H();
                if (cw8Var.m0(23)) {
                    i2 = cw8Var.l();
                } else {
                    i2 = 0;
                }
                if (cw8Var.m0(23) && cw8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = cw8Var.s();
                int v0 = cw8Var.v0();
                int h = cw8Var.h();
                boolean g = cw8Var.g();
                boolean f7 = cw8Var.f();
                o57 U0 = cw8Var.U0();
                long O0 = cw8Var.O0();
                long X = cw8Var.X();
                long x = cw8Var.x();
                if (cw8Var.m0(30)) {
                    ykcVar = cw8Var.f0();
                } else {
                    ykcVar = ykc.b;
                }
                w97Var.s = new yv8(U2, 0, R0, Q0, Q02, 0, j, x0, F02, B, T0, 0, o57Var2, f6, 1.0f, e10Var2, 0, l83Var2, H2, i2, z, s, 1, v0, h, g, f7, U0, O0, X, x, ykcVar, cw8Var.G0());
                w97Var.f(cw8Var.q());
                return;
            case 26:
                jz5 jz5Var = (jz5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    lraVar = (lra) jz5Var.a;
                    nif.l(lraVar, "SessionResult must not be null");
                } catch (InterruptedException e8) {
                    e = e8;
                    v0e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    lraVar = new lra(-1);
                } catch (CancellationException e9) {
                    v0e.h("MediaSessionLegacyStub", "Custom command cancelled", e9);
                    lraVar = new lra(1);
                } catch (ExecutionException e10) {
                    e = e10;
                    v0e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    lraVar = new lra(-1);
                }
                resultReceiver.send(lraVar.a, lraVar.b);
                return;
            case 27:
                ((kx2) this.b).accept((wb7) this.c);
                return;
            case 28:
                n7 n7Var = (n7) this.c;
                ((w12) this.b).q0(true);
                n7Var.requestFocus();
                cm.f3(new s46(n7Var, (byte) 3));
                return;
            default:
                cd7 cd7Var = (cd7) this.b;
                qc7 qc7Var = (qc7) this.c;
                int i10 = cd7Var.k;
                e eVar = cd7Var.g;
                TLRPC.TL_chatInviteImporter importer = qc7Var.getImporter();
                cd7Var.r = importer;
                LongSparseArray longSparseArray = cd7Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = cm.q;
                    if (point.x > point.y) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (user.photo != null && !z2) {
                        if (cd7Var.s == null) {
                            bd7 bd7Var = new bd7(cd7Var, eVar.getParentActivity(), (bn9) qc7Var.getParent(), eVar.getResourceProvider(), cd7Var.a);
                            cd7Var.s = bd7Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = cd7Var.r;
                            xf0 avatarImageView = qc7Var.getAvatarImageView();
                            TextView textView = bd7Var.e;
                            f99 f99Var = bd7Var.h;
                            bd7Var.r = tL_chatInviteImporter;
                            bd7Var.w = avatarImageView;
                            TLRPC.User X1 = ep7.s1(i10).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            qy5 m = qy5.m(i10, 0, X1);
                            qy5 m2 = qy5.m(i10, 1, X1);
                            if (ep7.s1(i10).Y1(tL_chatInviteImporter.user_id) == null) {
                                ep7.s1(i10).o3(0, X1, false);
                            }
                            f99Var.setParentAvatarImage(avatarImageView);
                            f99Var.M(tL_chatInviteImporter.user_id, true);
                            f99Var.H(null, m, m2, true);
                            bd7Var.d.setText(muc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i3 = 8;
                            } else {
                                i3 = 0;
                            }
                            textView.setVisibility(i3);
                            bd7Var.H.requestLayout();
                            cd7Var.s.setOnDismissListener(new n1(cd7Var, (byte) 27));
                            cd7Var.s.show();
                            return;
                        }
                        return;
                    }
                    cd7Var.b = true;
                    eVar.dismissCurrentDialog();
                    Bundle bundle = new Bundle();
                    ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                    bundle.putLong("user_id", user.id);
                    bundle.putBoolean("removeFragmentOnChatOpen", false);
                    eVar.presentFragment(profileActivity);
                    return;
                }
                return;
        }
    }

    public ps6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
