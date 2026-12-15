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
public final class no6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public no6(d47 d47Var, a37 a37Var, Runnable runnable) {
        this.a = (byte) 15;
        this.b = d47Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        pg7 pg7Var;
        long U;
        long S;
        float f;
        float N;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i;
        sz6 sz6Var;
        y00 y00Var;
        i73 i73Var;
        int i2;
        boolean z;
        lcc lccVar;
        mja mjaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((oo6) this.b).b0((de) this.c);
                return;
            case 1:
                vq6 vq6Var = (vq6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                vq6Var.d0 = false;
                if (tL_error == null) {
                    nq6 m0 = vq6Var.m0();
                    vq6Var.k0.clear();
                    vq6Var.o0(m0);
                    return;
                }
                return;
            case 2:
                vq6 vq6Var2 = ((mq6) this.b).a;
                nq6 m02 = vq6Var2.m0();
                vq6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) ((TLObject) this.c));
                TLRPC.ChatFull chatFull = vq6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    vq6Var2.getMessagesStorage().A1(vq6Var2.d.invitesCount, vq6Var2.n);
                }
                vq6Var2.o0(m02);
                return;
            case 3:
                ws6 ws6Var = (ws6) this.b;
                if (!((boolean[]) this.c)[0] && (pg7Var = ws6Var.R) != null) {
                    pg7Var.run();
                }
                ws6Var.R = null;
                return;
            case 4:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                    int i5 = mediaController.l0 + 1;
                    mediaController.l0 = i5;
                    tpc tpcVar = mediaController.k0;
                    if (tpcVar != null) {
                        tpcVar.l0();
                    }
                    tpc tpcVar2 = new tpc(false, false);
                    mediaController.k0 = tpcVar2;
                    tpcVar2.K = new qd(mediaController, i5, (byte) 10);
                    tpcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    tpc tpcVar3 = mediaController.k0;
                    if (tpcVar3 != null) {
                        tpcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 5:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                wf4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 6:
                ConcurrentHashMap concurrentHashMap3 = MediaController.K1;
                ((MediaController) this.b).P((ab7) this.c, true);
                return;
            case 7:
                z03 z03Var = (z03) this.b;
                ab7 ab7Var = (ab7) this.c;
                MediaController mediaController2 = (MediaController) z03Var.c;
                tpc tpcVar4 = mediaController2.j0;
                if ((tpcVar4 != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        tpc tpcVar5 = mediaController2.F0;
                        if (tpcVar5 != null) {
                            U = tpcVar5.U();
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
                            U = tpcVar4.U();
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
                        ab7Var.j0 = (int) (U / 1000);
                        ab7Var.b0 = f2;
                        ab7Var.i0 = (int) (S / 1000);
                        ab7Var.e0 = S;
                        ab7Var.f0 = U;
                        ab7Var.g0 = N;
                        if (f2 >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) z03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new fu6(str, f2, (byte) 0));
                            }
                        }
                        rv7.f(ab7Var.K1).k(151, Integer.valueOf(ab7Var.f1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e2) {
                        bg4.g(e2, true);
                        return;
                    }
                }
                return;
            case 8:
                ou6 ou6Var = (ou6) this.b;
                ab7 ab7Var2 = (ab7) this.c;
                TLRPC.Document F0 = ab7Var2.F0();
                TLRPC.Document document = ab7Var2.g3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    ou6Var.d.put(wf4.s(null, F0), ab7Var2);
                    wf4 H = wf4.H(ou6Var.a.a);
                    if (!ab7.V5(ab7Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, ab7Var2, 3, i3);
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
                jx6 jx6Var = (jx6) this.c;
                if (!zArr[0]) {
                    jx6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 11:
                py6 py6Var = (py6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = py6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        py6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        bm.f3(new sv6(py6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    bg4.g(th, true);
                    return;
                }
            case 12:
                py6 py6Var2 = (py6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    py6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    py6Var2.getMessagesStorage().b.beginTransaction();
                    py6Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = py6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, ab7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    py6Var2.getMessagesStorage().b.commitTransaction();
                    bm.f3(new ov6(py6Var2, (byte) 6));
                    return;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
            case 13:
                ArrayList arrayList = ((py6) ((vw4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 14:
                ArrayList arrayList2 = ((py6) ((jr) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                rv7.e().k(303, new Object[0]);
                return;
            case 15:
                ((d47) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 16:
                d47 d47Var = (d47) this.b;
                ip8 ip8Var = (ip8) this.c;
                u47 u47Var = d47Var.h;
                d47Var.t = ip8Var;
                pu6 pu6Var = new pu6(d47Var, ip8Var);
                ip8Var.y(pu6Var);
                d47Var.u = pu6Var;
                try {
                    u47Var.l.p(0, ip8Var);
                } catch (RemoteException e4) {
                    jqd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((k37) u47Var.p.b).a.setActive(true);
                c94 U2 = ip8Var.U();
                ija R0 = ip8Var.R0();
                wo8 Q0 = ip8Var.Q0();
                wo8 Q02 = ip8Var.Q0();
                io8 e5 = ip8Var.e();
                int x0 = ip8Var.x0();
                boolean F02 = ip8Var.F0();
                qqc B = ip8Var.B();
                h2c T0 = ip8Var.T0();
                if (ip8Var.m0(18)) {
                    sz6Var = ip8Var.g0();
                } else {
                    sz6Var = sz6.M;
                }
                sz6 sz6Var2 = sz6Var;
                if (ip8Var.m0(22)) {
                    f3 = ip8Var.D();
                }
                float f5 = f3;
                if (ip8Var.m0(21)) {
                    y00Var = ip8Var.F();
                } else {
                    y00Var = y00.i;
                }
                y00 y00Var2 = y00Var;
                if (ip8Var.m0(28)) {
                    i73Var = ip8Var.h0();
                } else {
                    i73Var = i73.d;
                }
                i73 i73Var2 = i73Var;
                rh3 H2 = ip8Var.H();
                if (ip8Var.m0(23)) {
                    i2 = ip8Var.i();
                } else {
                    i2 = 0;
                }
                if (ip8Var.m0(23) && ip8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = ip8Var.s();
                int v0 = ip8Var.v0();
                int h = ip8Var.h();
                boolean k = ip8Var.k();
                boolean d = ip8Var.d();
                sz6 U0 = ip8Var.U0();
                long O0 = ip8Var.O0();
                long X = ip8Var.X();
                long x = ip8Var.x();
                if (ip8Var.m0(30)) {
                    lccVar = ip8Var.f0();
                } else {
                    lccVar = lcc.b;
                }
                d47Var.s = new ep8(U2, 0, R0, Q0, Q02, 0, e5, x0, F02, B, T0, 0, sz6Var2, f5, 1.0f, y00Var2, 0, i73Var2, H2, i2, z, s, 1, v0, h, k, d, U0, O0, X, x, lccVar, ip8Var.G0());
                d47Var.f(ip8Var.q());
                return;
            case 17:
                mu5 mu5Var = (mu5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    mjaVar = (mja) mu5Var.a;
                    k7f.l(mjaVar, "SessionResult must not be null");
                } catch (InterruptedException e6) {
                    e = e6;
                    jqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    mjaVar = new mja(-1);
                } catch (CancellationException e7) {
                    jqd.g("MediaSessionLegacyStub", "Custom command cancelled", e7);
                    mjaVar = new mja(1);
                } catch (ExecutionException e8) {
                    e = e8;
                    jqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    mjaVar = new mja(-1);
                }
                resultReceiver.send(mjaVar.a, mjaVar.b);
                return;
            case 18:
                ((ew2) this.b).accept((d67) this.c);
                return;
            case 19:
                n7 n7Var = (n7) this.c;
                ((u02) this.b).r0(true);
                n7Var.requestFocus();
                bm.f3(new mz5(n7Var, (byte) 3));
                return;
            case 20:
                j77 j77Var = (j77) this.b;
                x67 x67Var = (x67) this.c;
                int i8 = j77Var.k;
                e eVar = j77Var.g;
                TLRPC.TL_chatInviteImporter importer = x67Var.getImporter();
                j77Var.r = importer;
                LongSparseArray longSparseArray = j77Var.d;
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
                        if (j77Var.s == null) {
                            i77 i77Var = new i77(j77Var, eVar.getParentActivity(), (dg9) x67Var.getParent(), eVar.getResourceProvider(), j77Var.a);
                            j77Var.s = i77Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = j77Var.r;
                            mf0 avatarImageView = x67Var.getAvatarImageView();
                            TextView textView = i77Var.e;
                            k29 k29Var = i77Var.h;
                            i77Var.r = tL_chatInviteImporter;
                            i77Var.w = avatarImageView;
                            TLRPC.User X1 = lj7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            st5 m = st5.m(i8, 0, X1);
                            st5 m2 = st5.m(i8, 1, X1);
                            if (lj7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                lj7.s1(i8).o3(0, X1, false);
                            }
                            k29Var.setParentAvatarImage(avatarImageView);
                            k29Var.M(tL_chatInviteImporter.user_id, true);
                            k29Var.H(null, m, m2, true);
                            i77Var.d.setText(rlc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            i77Var.E.requestLayout();
                            j77Var.s.setOnDismissListener(new o1(j77Var, (byte) 27));
                            j77Var.s.show();
                            return;
                        }
                        return;
                    }
                    j77Var.b = true;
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
                ab7 ab7Var3 = (ab7) this.b;
                ab7Var3.n = (TLRPC.Document) this.c;
                rv7.f(ab7Var3.K1).k(119, ab7Var3);
                return;
            case 22:
                ld7 ld7Var = (ld7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (ld7Var.getParentActivity() != null) {
                    Toast.makeText(ld7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 23:
                lj7 lj7Var = (lj7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] f22 = lj7Var.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (f22 != null) {
                    bm.f3(new tn6(lj7Var, f22, tL_updateMessageID, (byte) 20));
                    return;
                }
                return;
            case 24:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((lj7) this.b).getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 25:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((lj7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 26:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((lj7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 27:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((lj7) this.b).getNotificationCenter().k(302, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 28:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((lj7) this.b).getNotificationCenter().k(302, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            default:
                lj7 lj7Var2 = (lj7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                lj7Var2.k4(tL_channels_channelParticipant.users, false);
                lj7Var2.d4(tL_channels_channelParticipant.chats, false);
                return;
        }
    }

    public no6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
