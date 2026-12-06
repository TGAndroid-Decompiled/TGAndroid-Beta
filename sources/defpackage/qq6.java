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
public final class qq6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public qq6(m27 m27Var, l17 l17Var, Runnable runnable) {
        this.a = (byte) 13;
        this.b = m27Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        we7 we7Var;
        long U;
        long S;
        float f;
        float N;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i;
        by6 by6Var;
        t00 t00Var;
        q63 q63Var;
        int i2;
        boolean z;
        x9c x9cVar;
        lha lhaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                vq6 vq6Var = (vq6) this.b;
                if (!((boolean[]) this.c)[0] && (we7Var = vq6Var.R) != null) {
                    we7Var.run();
                }
                vq6Var.R = null;
                return;
            case 1:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i5 = mediaController.l0 + 1;
                    mediaController.l0 = i5;
                    inc incVar = mediaController.k0;
                    if (incVar != null) {
                        incVar.l0();
                    }
                    inc incVar2 = new inc(false, false);
                    mediaController.k0 = incVar2;
                    incVar2.K = new rd(mediaController, i5, (byte) 10);
                    incVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    inc incVar3 = mediaController.k0;
                    if (incVar3 != null) {
                        incVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 2:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                df4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 3:
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                ((MediaController) this.b).U((k97) this.c, true);
                return;
            case 4:
                ((MediaController) ((lw3) this.b).b).y1.add((ByteBuffer) this.c);
                return;
            case 5:
                k03 k03Var = (k03) this.b;
                k97 k97Var = (k97) this.c;
                MediaController mediaController2 = (MediaController) k03Var.c;
                inc incVar4 = mediaController2.j0;
                if ((incVar4 != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        inc incVar5 = mediaController2.F0;
                        if (incVar5 != null) {
                            U = incVar5.U();
                            S = ((MediaController) k03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = (float) U;
                                N = ((float) ((MediaController) k03Var.c).F0.N()) / f4;
                                f2 = ((float) S) / f4;
                                if (f2 >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = incVar4.U();
                            S = ((MediaController) k03Var.c).j0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            N = ((float) ((MediaController) k03Var.c).j0.N()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) k03Var.c).u0 == 0.0f) {
                                f2 = f;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) k03Var.c;
                        k97Var.j0 = (int) (U / 1000);
                        k97Var.b0 = f2;
                        k97Var.i0 = (int) (S / 1000);
                        k97Var.e0 = S;
                        k97Var.f0 = U;
                        k97Var.g0 = N;
                        if (f2 >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) k03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new qs6(str, f2, (byte) 0));
                            }
                        }
                        yt7.f(k97Var.K1).k(151, Integer.valueOf(k97Var.f1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e2) {
                        if4.g(e2, true);
                        return;
                    }
                }
                return;
            case 6:
                ys6 ys6Var = (ys6) this.b;
                k97 k97Var2 = (k97) this.c;
                TLRPC.Document F0 = k97Var2.F0();
                TLRPC.Document document = k97Var2.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    ys6Var.d.put(df4.s(null, F0), k97Var2);
                    df4 H = df4.H(ys6Var.a.a);
                    if (!k97.S5(k97Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, k97Var2, 3, i3);
                    return;
                }
                return;
            case 7:
                Runnable runnable = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable != null) {
                    ul.e3(runnable);
                    return;
                }
                return;
            case 8:
                boolean[] zArr = (boolean[]) this.c;
                sv6 sv6Var = (sv6) this.b;
                if (!zArr[0]) {
                    sv6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 9:
                yw6 yw6Var = (yw6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = yw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        yw6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        ul.e3(new bu6(yw6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if4.g(th, true);
                    return;
                }
            case 10:
                yw6 yw6Var2 = (yw6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    yw6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    yw6Var2.getMessagesStorage().b.beginTransaction();
                    yw6Var2.getMessagesStorage().o1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = yw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, k97.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    yw6Var2.getMessagesStorage().b.commitTransaction();
                    ul.e3(new xt6(yw6Var2, (byte) 6));
                    return;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
            case 11:
                ArrayList arrayList = ((yw6) ((dw4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 12:
                ArrayList arrayList2 = ((yw6) ((br) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                yt7.e().k(303, new Object[0]);
                return;
            case 13:
                ((m27) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 14:
                m27 m27Var = (m27) this.b;
                in8 in8Var = (in8) this.c;
                e37 e37Var = m27Var.h;
                m27Var.t = in8Var;
                zs6 zs6Var = new zs6(m27Var, in8Var);
                in8Var.y(zs6Var);
                m27Var.u = zs6Var;
                try {
                    e37Var.l.p(0, in8Var);
                } catch (RemoteException e4) {
                    vnd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((u17) e37Var.p.b).a.setActive(true);
                j84 U2 = in8Var.U();
                iha R0 = in8Var.R0();
                wm8 Q0 = in8Var.Q0();
                wm8 Q02 = in8Var.Q0();
                im8 j = in8Var.j();
                int x0 = in8Var.x0();
                boolean F02 = in8Var.F0();
                foc B = in8Var.B();
                uzb T0 = in8Var.T0();
                if (in8Var.m0(18)) {
                    by6Var = in8Var.g0();
                } else {
                    by6Var = by6.M;
                }
                by6 by6Var2 = by6Var;
                if (in8Var.m0(22)) {
                    f3 = in8Var.D();
                }
                float f5 = f3;
                if (in8Var.m0(21)) {
                    t00Var = in8Var.F();
                } else {
                    t00Var = t00.i;
                }
                t00 t00Var2 = t00Var;
                if (in8Var.m0(28)) {
                    q63Var = in8Var.h0();
                } else {
                    q63Var = q63.d;
                }
                q63 q63Var2 = q63Var;
                bh3 H2 = in8Var.H();
                if (in8Var.m0(23)) {
                    i2 = in8Var.l();
                } else {
                    i2 = 0;
                }
                if (in8Var.m0(23) && in8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = in8Var.s();
                int v0 = in8Var.v0();
                int h = in8Var.h();
                boolean g = in8Var.g();
                boolean e5 = in8Var.e();
                by6 U0 = in8Var.U0();
                long O0 = in8Var.O0();
                long X = in8Var.X();
                long x = in8Var.x();
                if (in8Var.m0(30)) {
                    x9cVar = in8Var.f0();
                } else {
                    x9cVar = x9c.b;
                }
                m27Var.s = new en8(U2, 0, R0, Q0, Q02, 0, j, x0, F02, B, T0, 0, by6Var2, f5, 1.0f, t00Var2, 0, q63Var2, H2, i2, z, s, 1, v0, h, g, e5, U0, O0, X, x, x9cVar, in8Var.G0());
                m27Var.f(in8Var.q());
                return;
            case 15:
                ms5 ms5Var = (ms5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    lhaVar = (lha) ms5Var.a;
                    u4f.l(lhaVar, "SessionResult must not be null");
                } catch (InterruptedException e6) {
                    e = e6;
                    vnd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    lhaVar = new lha(-1);
                } catch (CancellationException e7) {
                    vnd.g("MediaSessionLegacyStub", "Custom command cancelled", e7);
                    lhaVar = new lha(1);
                } catch (ExecutionException e8) {
                    e = e8;
                    vnd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    lhaVar = new lha(-1);
                }
                resultReceiver.send(lhaVar.a, lhaVar.b);
                return;
            case 16:
                ((ov2) this.b).accept((n47) this.c);
                return;
            case 17:
                n7 n7Var = (n7) this.c;
                ((t02) this.b).r0(true);
                n7Var.requestFocus();
                ul.e3(new mx5(n7Var, (byte) 3));
                return;
            case 18:
                t57 t57Var = (t57) this.b;
                h57 h57Var = (h57) this.c;
                int i8 = t57Var.k;
                e eVar = t57Var.g;
                TLRPC.TL_chatInviteImporter importer = h57Var.getImporter();
                t57Var.r = importer;
                LongSparseArray longSparseArray = t57Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = ul.q;
                    if (point.x > point.y) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (user.photo != null && !z2) {
                        if (t57Var.s == null) {
                            s57 s57Var = new s57(t57Var, eVar.getParentActivity(), (ce9) h57Var.getParent(), eVar.getResourceProvider(), t57Var.a);
                            t57Var.s = s57Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = t57Var.r;
                            gf0 avatarImageView = h57Var.getAvatarImageView();
                            TextView textView = s57Var.e;
                            g09 g09Var = s57Var.h;
                            s57Var.r = tL_chatInviteImporter;
                            s57Var.w = avatarImageView;
                            TLRPC.User X1 = qh7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            sr5 m = sr5.m(i8, 0, X1);
                            sr5 m2 = sr5.m(i8, 1, X1);
                            if (qh7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                qh7.s1(i8).o3(0, X1, false);
                            }
                            g09Var.setParentAvatarImage(avatarImageView);
                            g09Var.M(tL_chatInviteImporter.user_id, true);
                            g09Var.H(null, m, m2, true);
                            s57Var.d.setText(ijc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            s57Var.E.requestLayout();
                            t57Var.s.setOnDismissListener(new o1(t57Var, (byte) 27));
                            t57Var.s.show();
                            return;
                        }
                        return;
                    }
                    t57Var.b = true;
                    eVar.dismissCurrentDialog();
                    Bundle bundle = new Bundle();
                    ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                    bundle.putLong("user_id", user.id);
                    bundle.putBoolean("removeFragmentOnChatOpen", false);
                    eVar.presentFragment(profileActivity);
                    return;
                }
                return;
            case 19:
                k97 k97Var3 = (k97) this.b;
                k97Var3.n = (TLRPC.Document) this.c;
                yt7.f(k97Var3.K1).k(119, k97Var3);
                return;
            case 20:
                tb7 tb7Var = (tb7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (tb7Var.getParentActivity() != null) {
                    Toast.makeText(tb7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 21:
                qh7 qh7Var = (qh7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] d2 = qh7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    ul.e3(new ql6(qh7Var, d2, tL_updateMessageID, (byte) 19));
                    return;
                }
                return;
            case 22:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((qh7) this.b).getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 23:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((qh7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 24:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((qh7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 25:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((qh7) this.b).getNotificationCenter().k(302, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 26:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((qh7) this.b).getNotificationCenter().k(302, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            case 27:
                qh7 qh7Var2 = (qh7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                qh7Var2.k4(tL_channels_channelParticipant.users, false);
                qh7Var2.d4(tL_channels_channelParticipant.chats, false);
                return;
            case 28:
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.c;
                ((qh7) this.b).q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            default:
                qh7 qh7Var3 = (qh7) this.b;
                qh7Var3.getClass();
                qh7Var3.J0(((TL_update.TL_updateChannel) this.c).channel_id, 1, 0L, null);
                return;
        }
    }

    public qq6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qq6(boolean[] zArr, sv6 sv6Var) {
        this.a = (byte) 8;
        this.c = zArr;
        this.b = sv6Var;
    }
}
