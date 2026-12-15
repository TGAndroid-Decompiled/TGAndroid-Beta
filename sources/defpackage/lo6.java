package defpackage;

import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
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
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class lo6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public lo6(a47 a47Var, x27 x27Var, Runnable runnable) {
        this.a = (byte) 15;
        this.b = a47Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        mg7 mg7Var;
        long U;
        long S;
        float f;
        float N;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i;
        pz6 pz6Var;
        y00 y00Var;
        i73 i73Var;
        int i2;
        boolean z;
        ecc eccVar;
        jja jjaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((mo6) this.b).b0((de) this.c);
                return;
            case 1:
                tq6 tq6Var = (tq6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                tq6Var.d0 = false;
                if (tL_error == null) {
                    lq6 m0 = tq6Var.m0();
                    tq6Var.k0.clear();
                    tq6Var.o0(m0);
                    return;
                }
                return;
            case 2:
                tq6 tq6Var2 = ((kq6) this.b).a;
                lq6 m02 = tq6Var2.m0();
                tq6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) ((TLObject) this.c));
                TLRPC.ChatFull chatFull = tq6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    tq6Var2.getMessagesStorage().z1(tq6Var2.d.invitesCount, tq6Var2.n);
                }
                tq6Var2.o0(m02);
                return;
            case 3:
                us6 us6Var = (us6) this.b;
                if (!((boolean[]) this.c)[0] && (mg7Var = us6Var.R) != null) {
                    mg7Var.run();
                }
                us6Var.R = null;
                return;
            case 4:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                try {
                    int i5 = mediaController.l0 + 1;
                    mediaController.l0 = i5;
                    mpc mpcVar = mediaController.k0;
                    if (mpcVar != null) {
                        mpcVar.l0();
                    }
                    mpc mpcVar2 = new mpc(false, false);
                    mediaController.k0 = mpcVar2;
                    mpcVar2.K = new qd(mediaController, i5, (byte) 10);
                    mpcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    mpc mpcVar3 = mediaController.k0;
                    if (mpcVar3 != null) {
                        mpcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 5:
                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                uf4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 6:
                ConcurrentHashMap concurrentHashMap3 = MediaController.J1;
                ((MediaController) this.b).P((xa7) this.c, true);
                return;
            case 7:
                z03 z03Var = (z03) this.b;
                xa7 xa7Var = (xa7) this.c;
                MediaController mediaController2 = (MediaController) z03Var.c;
                mpc mpcVar4 = mediaController2.j0;
                if ((mpcVar4 != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        mpc mpcVar5 = mediaController2.F0;
                        if (mpcVar5 != null) {
                            U = mpcVar5.U();
                            S = ((MediaController) z03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = (float) U;
                                N = ((float) ((MediaController) z03Var.c).F0.N()) / f4;
                                f2 = ((float) S) / f4;
                                if (f2 >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = mpcVar4.U();
                            S = ((MediaController) z03Var.c).j0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            N = ((float) ((MediaController) z03Var.c).j0.N()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) z03Var.c).u0 == 0.0f) {
                                f2 = f;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) z03Var.c;
                        xa7Var.j0 = (int) (U / 1000);
                        xa7Var.b0 = f2;
                        xa7Var.i0 = (int) (S / 1000);
                        xa7Var.e0 = S;
                        xa7Var.f0 = U;
                        xa7Var.g0 = N;
                        if (f2 >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) z03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new du6(str, f2, (byte) 0));
                            }
                        }
                        ov7.f(xa7Var.K1).k(151, Integer.valueOf(xa7Var.f1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        return;
                    }
                }
                return;
            case 8:
                mu6 mu6Var = (mu6) this.b;
                xa7 xa7Var2 = (xa7) this.c;
                TLRPC.Document F0 = xa7Var2.F0();
                TLRPC.Document document = xa7Var2.g3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    mu6Var.d.put(uf4.s(null, F0), xa7Var2);
                    uf4 H = uf4.H(mu6Var.a.a);
                    if (!xa7.V5(xa7Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, xa7Var2, 3, i3);
                    return;
                }
                return;
            case 9:
                Runnable runnable = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable != null) {
                    bm.f3(runnable);
                    return;
                }
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.b;
                gx6 gx6Var = (gx6) this.c;
                if (!zArr[0]) {
                    gx6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 11:
                my6 my6Var = (my6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = my6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        my6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        bm.f3(new pv6(my6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    zf4.g(th, true);
                    return;
                }
            case 12:
                my6 my6Var2 = (my6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    my6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    my6Var2.getMessagesStorage().b.beginTransaction();
                    my6Var2.getMessagesStorage().p1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = my6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i6 = 0; i6 < tL_contacts_topPeers.categories.size(); i6++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i6);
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
                        for (int i7 = 0; i7 < tL_topPeerCategoryPeers.peers.size(); i7++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i7);
                            executeFast.requery();
                            executeFast.bindLong(1, xa7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    my6Var2.getMessagesStorage().b.commitTransaction();
                    bm.f3(new lv6(my6Var2, (byte) 6));
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 13:
                ArrayList arrayList = ((my6) ((tw4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 14:
                ArrayList arrayList2 = ((my6) ((jr) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                ov7.e().k(303, new Object[0]);
                return;
            case 15:
                ((a47) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 16:
                a47 a47Var = (a47) this.b;
                fp8 fp8Var = (fp8) this.c;
                r47 r47Var = a47Var.h;
                a47Var.t = fp8Var;
                nu6 nu6Var = new nu6(a47Var, fp8Var);
                fp8Var.y(nu6Var);
                a47Var.u = nu6Var;
                try {
                    r47Var.l.p(0, fp8Var);
                } catch (RemoteException e4) {
                    zpd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((h37) r47Var.p.b).a.setActive(true);
                a94 U2 = fp8Var.U();
                fja R0 = fp8Var.R0();
                to8 Q0 = fp8Var.Q0();
                to8 Q02 = fp8Var.Q0();
                fo8 e5 = fp8Var.e();
                int x0 = fp8Var.x0();
                boolean F02 = fp8Var.F0();
                iqc B = fp8Var.B();
                a2c T0 = fp8Var.T0();
                if (fp8Var.m0(18)) {
                    pz6Var = fp8Var.g0();
                } else {
                    pz6Var = pz6.M;
                }
                pz6 pz6Var2 = pz6Var;
                if (fp8Var.m0(22)) {
                    f3 = fp8Var.D();
                }
                float f5 = f3;
                if (fp8Var.m0(21)) {
                    y00Var = fp8Var.F();
                } else {
                    y00Var = y00.i;
                }
                y00 y00Var2 = y00Var;
                if (fp8Var.m0(28)) {
                    i73Var = fp8Var.h0();
                } else {
                    i73Var = i73.d;
                }
                i73 i73Var2 = i73Var;
                rh3 H2 = fp8Var.H();
                if (fp8Var.m0(23)) {
                    i2 = fp8Var.i();
                } else {
                    i2 = 0;
                }
                if (fp8Var.m0(23) && fp8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = fp8Var.s();
                int v0 = fp8Var.v0();
                int h = fp8Var.h();
                boolean k = fp8Var.k();
                boolean d = fp8Var.d();
                pz6 U0 = fp8Var.U0();
                long O0 = fp8Var.O0();
                long X = fp8Var.X();
                long x = fp8Var.x();
                if (fp8Var.m0(30)) {
                    eccVar = fp8Var.f0();
                } else {
                    eccVar = ecc.b;
                }
                a47Var.s = new bp8(U2, 0, R0, Q0, Q02, 0, e5, x0, F02, B, T0, 0, pz6Var2, f5, 1.0f, y00Var2, 0, i73Var2, H2, i2, z, s, 1, v0, h, k, d, U0, O0, X, x, eccVar, fp8Var.G0());
                a47Var.f(fp8Var.q());
                return;
            case 17:
                ku5 ku5Var = (ku5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    jjaVar = (jja) ku5Var.a;
                    a7f.l(jjaVar, "SessionResult must not be null");
                } catch (InterruptedException e6) {
                    e = e6;
                    zpd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    jjaVar = new jja(-1);
                } catch (CancellationException e7) {
                    zpd.g("MediaSessionLegacyStub", "Custom command cancelled", e7);
                    jjaVar = new jja(1);
                } catch (ExecutionException e8) {
                    e = e8;
                    zpd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    jjaVar = new jja(-1);
                }
                resultReceiver.send(jjaVar.a, jjaVar.b);
                return;
            case 18:
                ((ew2) this.b).accept((a67) this.c);
                return;
            case 19:
                n7 n7Var = (n7) this.c;
                ((u02) this.b).r0(true);
                n7Var.requestFocus();
                bm.f3(new kz5(n7Var, (byte) 3));
                return;
            case 20:
                g77 g77Var = (g77) this.b;
                u67 u67Var = (u67) this.c;
                int i8 = g77Var.k;
                e eVar = g77Var.g;
                TLRPC.TL_chatInviteImporter importer = u67Var.getImporter();
                g77Var.r = importer;
                LongSparseArray longSparseArray = g77Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = bm.q;
                    if (point.x > point.y) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (user.photo != null && !z2) {
                        if (g77Var.s == null) {
                            f77 f77Var = new f77(g77Var, eVar.getParentActivity(), (ag9) u67Var.getParent(), eVar.getResourceProvider(), g77Var.a);
                            g77Var.s = f77Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = g77Var.r;
                            mf0 avatarImageView = u67Var.getAvatarImageView();
                            TextView textView = f77Var.e;
                            h29 h29Var = f77Var.h;
                            f77Var.r = tL_chatInviteImporter;
                            f77Var.w = avatarImageView;
                            TLRPC.User X1 = ij7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            qt5 m = qt5.m(i8, 0, X1);
                            qt5 m2 = qt5.m(i8, 1, X1);
                            if (ij7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                ij7.s1(i8).o3(0, X1, false);
                            }
                            h29Var.setParentAvatarImage(avatarImageView);
                            h29Var.M(tL_chatInviteImporter.user_id, true);
                            h29Var.H(null, m, m2, true);
                            f77Var.d.setText(klc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            f77Var.E.requestLayout();
                            g77Var.s.setOnDismissListener(new o1(g77Var, (byte) 27));
                            g77Var.s.show();
                            return;
                        }
                        return;
                    }
                    g77Var.b = true;
                    eVar.dismissCurrentDialog();
                    Bundle bundle = new Bundle();
                    ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                    bundle.putLong("user_id", user.id);
                    bundle.putBoolean("removeFragmentOnChatOpen", false);
                    eVar.presentFragment(profileActivity);
                    return;
                }
                return;
            case 21:
                xa7 xa7Var3 = (xa7) this.b;
                xa7Var3.n = (TLRPC.Document) this.c;
                ov7.f(xa7Var3.K1).k(119, xa7Var3);
                return;
            case 22:
                id7 id7Var = (id7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (id7Var.getParentActivity() != null) {
                    Toast.makeText(id7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 23:
                ij7 ij7Var = (ij7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] e22 = ij7Var.getMessagesStorage().e2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (e22 != null) {
                    bm.f3(new rn6(ij7Var, e22, tL_updateMessageID, (byte) 20));
                    return;
                }
                return;
            case 24:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((ij7) this.b).getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 25:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((ij7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 26:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((ij7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 27:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((ij7) this.b).getNotificationCenter().k(302, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 28:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((ij7) this.b).getNotificationCenter().k(302, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            default:
                ij7 ij7Var2 = (ij7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                ij7Var2.k4(tL_channels_channelParticipant.users, false);
                ij7Var2.d4(tL_channels_channelParticipant.chats, false);
                return;
        }
    }

    public lo6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
