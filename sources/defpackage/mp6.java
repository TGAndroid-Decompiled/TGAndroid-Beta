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
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class mp6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mp6(vz6 vz6Var, uy6 uy6Var, Runnable runnable) {
        this.a = (byte) 12;
        this.b = vz6Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        long U;
        long S;
        float f;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i;
        lv6 lv6Var;
        o00 o00Var;
        u53 u53Var;
        int i2;
        boolean z;
        g5c g5cVar;
        zca zcaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i5 = mediaController.l0 + 1;
                    mediaController.l0 = i5;
                    mic micVar = mediaController.k0;
                    if (micVar != null) {
                        micVar.l0();
                    }
                    mic micVar2 = new mic(false, false);
                    mediaController.k0 = micVar2;
                    micVar2.K = new ee(mediaController, i5, (byte) 10);
                    micVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    mic micVar3 = mediaController.k0;
                    if (micVar3 != null) {
                        micVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                ad4.G(((k5) this.b).a).X((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                ((MediaController) this.b).U((s67) this.c, true);
                return;
            case 3:
                ((MediaController) ((e14) this.b).b).y1.add((ByteBuffer) this.c);
                return;
            case 4:
                oz2 oz2Var = (oz2) this.b;
                s67 s67Var = (s67) this.c;
                MediaController mediaController2 = (MediaController) oz2Var.c;
                mic micVar4 = mediaController2.j0;
                if ((micVar4 != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        mic micVar5 = mediaController2.F0;
                        if (micVar5 != null) {
                            U = micVar5.U();
                            S = ((MediaController) oz2Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = (float) U;
                                f2 = ((float) ((MediaController) oz2Var.c).F0.N()) / f4;
                                f = ((float) S) / f4;
                                if (f >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = micVar4.U();
                            S = ((MediaController) oz2Var.c).j0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float N = ((float) ((MediaController) oz2Var.c).j0.N()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) oz2Var.c).u0 == 0.0f) {
                                f2 = N;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) oz2Var.c;
                        s67Var.j0 = (int) (U / 1000);
                        s67Var.b0 = f;
                        s67Var.i0 = (int) (S / 1000);
                        s67Var.e0 = S;
                        s67Var.f0 = U;
                        s67Var.g0 = f2;
                        if (f >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) oz2Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new zp6(str, f, (byte) 0));
                            }
                        }
                        op7.f(s67Var.K1).k(149, Integer.valueOf(s67Var.e1()), Float.valueOf(f));
                        return;
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                        return;
                    }
                }
                return;
            case 5:
                hq6 hq6Var = (hq6) this.b;
                s67 s67Var2 = (s67) this.c;
                TLRPC.Document F0 = s67Var2.F0();
                TLRPC.Document document = s67Var2.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    hq6Var.d.put(ad4.r(null, F0), s67Var2);
                    ad4 G = ad4.G(hq6Var.a.a);
                    if (!s67.Q5(s67Var2.k)) {
                        i3 = 0;
                    }
                    G.X(F0, s67Var2, 3, i3);
                    return;
                }
                return;
            case 6:
                Runnable runnable = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable != null) {
                    hm.c3(runnable);
                    return;
                }
                return;
            case 7:
                boolean[] zArr = (boolean[]) this.b;
                ct6 ct6Var = (ct6) this.c;
                if (!zArr[0]) {
                    ct6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 8:
                iu6 iu6Var = (iu6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = iu6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        iu6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        hm.c3(new kr6(iu6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    fd4.g(th, true);
                    return;
                }
            case 9:
                iu6 iu6Var2 = (iu6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    iu6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    iu6Var2.getMessagesStorage().b.beginTransaction();
                    iu6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = iu6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, s67.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    iu6Var2.getMessagesStorage().b.commitTransaction();
                    hm.c3(new gr6(iu6Var2, (byte) 6));
                    return;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            case 10:
                ArrayList arrayList = ((iu6) ((zt4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 11:
                ArrayList arrayList2 = ((iu6) ((jr) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                op7.e().k(301, new Object[0]);
                return;
            case 12:
                ((vz6) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 13:
                vz6 vz6Var = (vz6) this.b;
                zi8 zi8Var = (zi8) this.c;
                n07 n07Var = vz6Var.h;
                vz6Var.t = zi8Var;
                iq6 iq6Var = new iq6(vz6Var, zi8Var);
                zi8Var.y(iq6Var);
                vz6Var.u = iq6Var;
                try {
                    n07Var.l.p(0, zi8Var);
                } catch (RemoteException e4) {
                    rid.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((dz6) n07Var.p.b).a.setActive(true);
                i74 U2 = zi8Var.U();
                wca R0 = zi8Var.R0();
                ni8 Q0 = zi8Var.Q0();
                ni8 Q02 = zi8Var.Q0();
                zh8 f5 = zi8Var.f();
                int x0 = zi8Var.x0();
                boolean F02 = zi8Var.F0();
                ijc B = zi8Var.B();
                cvb T0 = zi8Var.T0();
                if (zi8Var.m0(18)) {
                    lv6Var = zi8Var.g0();
                } else {
                    lv6Var = lv6.M;
                }
                lv6 lv6Var2 = lv6Var;
                if (zi8Var.m0(22)) {
                    f3 = zi8Var.D();
                }
                float f6 = f3;
                if (zi8Var.m0(21)) {
                    o00Var = zi8Var.F();
                } else {
                    o00Var = o00.i;
                }
                o00 o00Var2 = o00Var;
                if (zi8Var.m0(28)) {
                    u53Var = zi8Var.h0();
                } else {
                    u53Var = u53.d;
                }
                u53 u53Var2 = u53Var;
                fg3 H = zi8Var.H();
                if (zi8Var.m0(23)) {
                    i2 = zi8Var.l();
                } else {
                    i2 = 0;
                }
                if (zi8Var.m0(23) && zi8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = zi8Var.s();
                int v0 = zi8Var.v0();
                int h = zi8Var.h();
                boolean i8 = zi8Var.i();
                boolean e5 = zi8Var.e();
                lv6 U0 = zi8Var.U0();
                long O0 = zi8Var.O0();
                long X = zi8Var.X();
                long x = zi8Var.x();
                if (zi8Var.m0(30)) {
                    g5cVar = zi8Var.f0();
                } else {
                    g5cVar = g5c.b;
                }
                vz6Var.s = new vi8(U2, 0, R0, Q0, Q02, 0, f5, x0, F02, B, T0, 0, lv6Var2, f6, 1.0f, o00Var2, 0, u53Var2, H, i2, z, s, 1, v0, h, i8, e5, U0, O0, X, x, g5cVar, zi8Var.G0());
                vz6Var.f(zi8Var.q());
                return;
            case 14:
                yp5 yp5Var = (yp5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    zcaVar = (zca) yp5Var.a;
                    kze.l(zcaVar, "SessionResult must not be null");
                } catch (InterruptedException e6) {
                    e = e6;
                    rid.g("MediaSessionLegacyStub", "Custom command failed", e);
                    zcaVar = new zca(-1);
                } catch (CancellationException e7) {
                    rid.g("MediaSessionLegacyStub", "Custom command cancelled", e7);
                    zcaVar = new zca(1);
                } catch (ExecutionException e8) {
                    e = e8;
                    rid.g("MediaSessionLegacyStub", "Custom command failed", e);
                    zcaVar = new zca(-1);
                }
                resultReceiver.send(zcaVar.a, zcaVar.b);
                return;
            case 15:
                ((tu2) this.b).accept((w17) this.c);
                return;
            case 16:
                l7 l7Var = (l7) this.c;
                ((m02) this.b).w0(true);
                l7Var.requestFocus();
                hm.c3(new xu5(l7Var, (byte) 3));
                return;
            case 17:
                c37 c37Var = (c37) this.b;
                q27 q27Var = (q27) this.c;
                int i9 = c37Var.k;
                e eVar = c37Var.g;
                TLRPC.TL_chatInviteImporter importer = q27Var.getImporter();
                c37Var.r = importer;
                LongSparseArray longSparseArray = c37Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = hm.q;
                    if (point.x > point.y) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (user.photo != null && !z2) {
                        if (c37Var.s == null) {
                            b37 b37Var = new b37(c37Var, eVar.getParentActivity(), (u99) q27Var.getParent(), eVar.getResourceProvider(), c37Var.a);
                            c37Var.s = b37Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = c37Var.r;
                            df0 avatarImageView = q27Var.getAvatarImageView();
                            TextView textView = b37Var.e;
                            tv8 tv8Var = b37Var.h;
                            b37Var.r = tL_chatInviteImporter;
                            b37Var.w = avatarImageView;
                            TLRPC.User Y1 = ye7.t1(i9).Y1(Long.valueOf(tL_chatInviteImporter.user_id));
                            ep5 m = ep5.m(i9, 0, Y1);
                            ep5 m2 = ep5.m(i9, 1, Y1);
                            if (ye7.t1(i9).Z1(tL_chatInviteImporter.user_id) == null) {
                                ye7.t1(i9).p3(0, Y1, false);
                            }
                            tv8Var.setParentAvatarImage(avatarImageView);
                            tv8Var.M(tL_chatInviteImporter.user_id, true);
                            tv8Var.H(null, m, m2, true);
                            b37Var.d.setText(nec.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            b37Var.E.requestLayout();
                            c37Var.s.setOnDismissListener(new o1(c37Var, (byte) 26));
                            c37Var.s.show();
                            return;
                        }
                        return;
                    }
                    c37Var.b = true;
                    eVar.dismissCurrentDialog();
                    Bundle bundle = new Bundle();
                    ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                    bundle.putLong("user_id", user.id);
                    bundle.putBoolean("removeFragmentOnChatOpen", false);
                    eVar.presentFragment(profileActivity);
                    return;
                }
                return;
            case 18:
                s67 s67Var3 = (s67) this.b;
                s67Var3.n = (TLRPC.Document) this.c;
                op7.f(s67Var3.K1).k(117, s67Var3);
                return;
            case 19:
                a97 a97Var = (a97) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (a97Var.getParentActivity() != null) {
                    Toast.makeText(a97Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 20:
                ye7 ye7Var = (ye7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = ye7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    hm.c3(new aj6(ye7Var, c2, tL_updateMessageID, (byte) 18));
                    return;
                }
                return;
            case 21:
                ye7 ye7Var2 = (ye7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ye7Var2.i1.clear();
                ye7Var2.p1.clear();
                ye7Var2.k4(updates_difference.users, false);
                ye7Var2.d4(updates_difference.chats, false);
                return;
            case 22:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((ye7) this.b).getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 23:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((ye7) this.b).getNotificationCenter().k(177, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 24:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((ye7) this.b).getNotificationCenter().k(177, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 25:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((ye7) this.b).getNotificationCenter().k(300, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 26:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((ye7) this.b).getNotificationCenter().k(300, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            case 27:
                ye7 ye7Var3 = (ye7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                ye7Var3.k4(tL_channels_channelParticipant.users, false);
                ye7Var3.d4(tL_channels_channelParticipant.chats, false);
                return;
            case 28:
                ((ye7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
            default:
                ye7 ye7Var4 = (ye7) this.b;
                na5 na5Var = (na5) this.c;
                if (na5Var != null) {
                    na5Var.run();
                }
                ye7Var4.getNotificationCenter().k(2, 2);
                ye7Var4.getNotificationCenter().k(40, new Object[0]);
                return;
        }
    }

    public mp6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
