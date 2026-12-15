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
public final class oo6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public oo6(e47 e47Var, b37 b37Var, Runnable runnable) {
        this.a = (byte) 15;
        this.b = e47Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        qg7 qg7Var;
        long U;
        long S;
        float f;
        float N;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i;
        tz6 tz6Var;
        y00 y00Var;
        i73 i73Var;
        int i2;
        boolean z;
        ncc nccVar;
        nja njaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((po6) this.b).b0((de) this.c);
                return;
            case 1:
                wq6 wq6Var = (wq6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                wq6Var.d0 = false;
                if (tL_error == null) {
                    oq6 m0 = wq6Var.m0();
                    wq6Var.k0.clear();
                    wq6Var.o0(m0);
                    return;
                }
                return;
            case 2:
                wq6 wq6Var2 = ((nq6) this.b).a;
                oq6 m02 = wq6Var2.m0();
                wq6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) ((TLObject) this.c));
                TLRPC.ChatFull chatFull = wq6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    wq6Var2.getMessagesStorage().A1(wq6Var2.d.invitesCount, wq6Var2.n);
                }
                wq6Var2.o0(m02);
                return;
            case 3:
                xs6 xs6Var = (xs6) this.b;
                if (!((boolean[]) this.c)[0] && (qg7Var = xs6Var.R) != null) {
                    qg7Var.run();
                }
                xs6Var.R = null;
                return;
            case 4:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                    int i5 = mediaController.l0 + 1;
                    mediaController.l0 = i5;
                    vpc vpcVar = mediaController.k0;
                    if (vpcVar != null) {
                        vpcVar.l0();
                    }
                    vpc vpcVar2 = new vpc(false, false);
                    mediaController.k0 = vpcVar2;
                    vpcVar2.K = new qd(mediaController, i5, (byte) 10);
                    vpcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    vpc vpcVar3 = mediaController.k0;
                    if (vpcVar3 != null) {
                        vpcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 5:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                xf4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 6:
                ConcurrentHashMap concurrentHashMap3 = MediaController.K1;
                ((MediaController) this.b).P((bb7) this.c, true);
                return;
            case 7:
                z03 z03Var = (z03) this.b;
                bb7 bb7Var = (bb7) this.c;
                MediaController mediaController2 = (MediaController) z03Var.c;
                vpc vpcVar4 = mediaController2.j0;
                if ((vpcVar4 != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        vpc vpcVar5 = mediaController2.F0;
                        if (vpcVar5 != null) {
                            U = vpcVar5.U();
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
                            U = vpcVar4.U();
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
                        bb7Var.j0 = (int) (U / 1000);
                        bb7Var.b0 = f2;
                        bb7Var.i0 = (int) (S / 1000);
                        bb7Var.e0 = S;
                        bb7Var.f0 = U;
                        bb7Var.g0 = N;
                        if (f2 >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) z03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new gu6(str, f2, (byte) 0));
                            }
                        }
                        sv7.f(bb7Var.K1).k(151, Integer.valueOf(bb7Var.f1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        return;
                    }
                }
                return;
            case 8:
                pu6 pu6Var = (pu6) this.b;
                bb7 bb7Var2 = (bb7) this.c;
                TLRPC.Document F0 = bb7Var2.F0();
                TLRPC.Document document = bb7Var2.g3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    pu6Var.d.put(xf4.s(null, F0), bb7Var2);
                    xf4 H = xf4.H(pu6Var.a.a);
                    if (!bb7.V5(bb7Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, bb7Var2, 3, i3);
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
                kx6 kx6Var = (kx6) this.c;
                if (!zArr[0]) {
                    kx6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 11:
                qy6 qy6Var = (qy6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = qy6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        qy6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        bm.f3(new tv6(qy6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    cg4.g(th, true);
                    return;
                }
            case 12:
                qy6 qy6Var2 = (qy6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    qy6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    qy6Var2.getMessagesStorage().b.beginTransaction();
                    qy6Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = qy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, bb7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    qy6Var2.getMessagesStorage().b.commitTransaction();
                    bm.f3(new pv6(qy6Var2, (byte) 6));
                    return;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            case 13:
                ArrayList arrayList = ((qy6) ((ww4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 14:
                ArrayList arrayList2 = ((qy6) ((jr) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                sv7.e().k(303, new Object[0]);
                return;
            case 15:
                ((e47) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 16:
                e47 e47Var = (e47) this.b;
                jp8 jp8Var = (jp8) this.c;
                v47 v47Var = e47Var.h;
                e47Var.t = jp8Var;
                qu6 qu6Var = new qu6(e47Var, jp8Var);
                jp8Var.y(qu6Var);
                e47Var.u = qu6Var;
                try {
                    v47Var.l.p(0, jp8Var);
                } catch (RemoteException e4) {
                    lqd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((l37) v47Var.p.b).a.setActive(true);
                d94 U2 = jp8Var.U();
                jja R0 = jp8Var.R0();
                xo8 Q0 = jp8Var.Q0();
                xo8 Q02 = jp8Var.Q0();
                jo8 e5 = jp8Var.e();
                int x0 = jp8Var.x0();
                boolean F02 = jp8Var.F0();
                sqc B = jp8Var.B();
                j2c T0 = jp8Var.T0();
                if (jp8Var.m0(18)) {
                    tz6Var = jp8Var.g0();
                } else {
                    tz6Var = tz6.M;
                }
                tz6 tz6Var2 = tz6Var;
                if (jp8Var.m0(22)) {
                    f3 = jp8Var.D();
                }
                float f5 = f3;
                if (jp8Var.m0(21)) {
                    y00Var = jp8Var.F();
                } else {
                    y00Var = y00.i;
                }
                y00 y00Var2 = y00Var;
                if (jp8Var.m0(28)) {
                    i73Var = jp8Var.h0();
                } else {
                    i73Var = i73.d;
                }
                i73 i73Var2 = i73Var;
                rh3 H2 = jp8Var.H();
                if (jp8Var.m0(23)) {
                    i2 = jp8Var.i();
                } else {
                    i2 = 0;
                }
                if (jp8Var.m0(23) && jp8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = jp8Var.s();
                int v0 = jp8Var.v0();
                int h = jp8Var.h();
                boolean k = jp8Var.k();
                boolean d = jp8Var.d();
                tz6 U0 = jp8Var.U0();
                long O0 = jp8Var.O0();
                long X = jp8Var.X();
                long x = jp8Var.x();
                if (jp8Var.m0(30)) {
                    nccVar = jp8Var.f0();
                } else {
                    nccVar = ncc.b;
                }
                e47Var.s = new fp8(U2, 0, R0, Q0, Q02, 0, e5, x0, F02, B, T0, 0, tz6Var2, f5, 1.0f, y00Var2, 0, i73Var2, H2, i2, z, s, 1, v0, h, k, d, U0, O0, X, x, nccVar, jp8Var.G0());
                e47Var.f(jp8Var.q());
                return;
            case 17:
                nu5 nu5Var = (nu5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    njaVar = (nja) nu5Var.a;
                    m7f.l(njaVar, "SessionResult must not be null");
                } catch (InterruptedException e6) {
                    e = e6;
                    lqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    njaVar = new nja(-1);
                } catch (CancellationException e7) {
                    lqd.g("MediaSessionLegacyStub", "Custom command cancelled", e7);
                    njaVar = new nja(1);
                } catch (ExecutionException e8) {
                    e = e8;
                    lqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    njaVar = new nja(-1);
                }
                resultReceiver.send(njaVar.a, njaVar.b);
                return;
            case 18:
                ((ew2) this.b).accept((e67) this.c);
                return;
            case 19:
                n7 n7Var = (n7) this.c;
                ((u02) this.b).r0(true);
                n7Var.requestFocus();
                bm.f3(new nz5(n7Var, (byte) 3));
                return;
            case 20:
                k77 k77Var = (k77) this.b;
                y67 y67Var = (y67) this.c;
                int i8 = k77Var.k;
                e eVar = k77Var.g;
                TLRPC.TL_chatInviteImporter importer = y67Var.getImporter();
                k77Var.r = importer;
                LongSparseArray longSparseArray = k77Var.d;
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
                        if (k77Var.s == null) {
                            j77 j77Var = new j77(k77Var, eVar.getParentActivity(), (eg9) y67Var.getParent(), eVar.getResourceProvider(), k77Var.a);
                            k77Var.s = j77Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = k77Var.r;
                            mf0 avatarImageView = y67Var.getAvatarImageView();
                            TextView textView = j77Var.e;
                            l29 l29Var = j77Var.h;
                            j77Var.r = tL_chatInviteImporter;
                            j77Var.w = avatarImageView;
                            TLRPC.User X1 = mj7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            tt5 m = tt5.m(i8, 0, X1);
                            tt5 m2 = tt5.m(i8, 1, X1);
                            if (mj7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                mj7.s1(i8).o3(0, X1, false);
                            }
                            l29Var.setParentAvatarImage(avatarImageView);
                            l29Var.M(tL_chatInviteImporter.user_id, true);
                            l29Var.H(null, m, m2, true);
                            j77Var.d.setText(tlc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            j77Var.E.requestLayout();
                            k77Var.s.setOnDismissListener(new o1(k77Var, (byte) 27));
                            k77Var.s.show();
                            return;
                        }
                        return;
                    }
                    k77Var.b = true;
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
                bb7 bb7Var3 = (bb7) this.b;
                bb7Var3.n = (TLRPC.Document) this.c;
                sv7.f(bb7Var3.K1).k(119, bb7Var3);
                return;
            case 22:
                md7 md7Var = (md7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (md7Var.getParentActivity() != null) {
                    Toast.makeText(md7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 23:
                mj7 mj7Var = (mj7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] f22 = mj7Var.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (f22 != null) {
                    bm.f3(new un6(mj7Var, f22, tL_updateMessageID, (byte) 20));
                    return;
                }
                return;
            case 24:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((mj7) this.b).getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 25:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((mj7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 26:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((mj7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 27:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((mj7) this.b).getNotificationCenter().k(302, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 28:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((mj7) this.b).getNotificationCenter().k(302, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            default:
                mj7 mj7Var2 = (mj7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                mj7Var2.k4(tL_channels_channelParticipant.users, false);
                mj7Var2.d4(tL_channels_channelParticipant.chats, false);
                return;
        }
    }

    public oo6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
