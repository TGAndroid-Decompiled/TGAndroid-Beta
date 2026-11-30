package defpackage;

import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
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
public final class ro6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ro6(cz6 cz6Var, by6 by6Var, Runnable runnable) {
        this.a = (byte) 11;
        this.b = cz6Var;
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
        ru6 ru6Var;
        nz nzVar;
        w43 w43Var;
        int i2;
        boolean z;
        w4c w4cVar;
        tca tcaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                String[] strArr = MediaController.W1;
                tc4.H(((k5) this.b).a).Y((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 1:
                String[] strArr2 = MediaController.W1;
                ((MediaController) this.b).V((y57) this.c, true);
                return;
            case 2:
                ((MediaController) ((i04) this.b).b).y1.add((ByteBuffer) this.c);
                return;
            case 3:
                ry2 ry2Var = (ry2) this.b;
                y57 y57Var = (y57) this.c;
                MediaController mediaController = (MediaController) ry2Var.c;
                bic bicVar = mediaController.j0;
                if ((bicVar != null || mediaController.F0 != null) && !mediaController.h0) {
                    try {
                        bic bicVar2 = mediaController.F0;
                        if (bicVar2 != null) {
                            U = bicVar2.U();
                            S = ((MediaController) ry2Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = (float) U;
                                f2 = ((float) ((MediaController) ry2Var.c).F0.N()) / f4;
                                f = ((float) S) / f4;
                                if (f >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = bicVar.U();
                            S = ((MediaController) ry2Var.c).j0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float N = ((float) ((MediaController) ry2Var.c).j0.N()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) ry2Var.c).u0 == 0.0f) {
                                f2 = N;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController2 = (MediaController) ry2Var.c;
                        y57Var.j0 = (int) (U / 1000);
                        y57Var.b0 = f;
                        y57Var.i0 = (int) (S / 1000);
                        y57Var.e0 = S;
                        y57Var.f0 = U;
                        y57Var.g0 = f2;
                        if (f >= 0.0f && mediaController2.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController3 = (MediaController) ry2Var.c;
                            if (elapsedRealtime - mediaController3.p0 >= 1000) {
                                String str = mediaController3.o0;
                                mediaController3.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new fp6(str, f, (byte) 0));
                            }
                        }
                        ep7.f(y57Var.K1).k(149, Integer.valueOf(y57Var.e1()), Float.valueOf(f));
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                np6 np6Var = (np6) this.b;
                y57 y57Var2 = (y57) this.c;
                TLRPC.Document F0 = y57Var2.F0();
                TLRPC.Document document = y57Var2.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    np6Var.d.put(tc4.s(null, F0), y57Var2);
                    tc4 H = tc4.H(np6Var.a.a);
                    if (!y57.Q5(y57Var2.k)) {
                        i3 = 0;
                    }
                    H.Y(F0, y57Var2, 3, i3);
                    return;
                }
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable != null) {
                    gl.d3(runnable);
                    return;
                }
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.b;
                is6 is6Var = (is6) this.c;
                if (!zArr[0]) {
                    is6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 7:
                ot6 ot6Var = (ot6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = ot6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        ot6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        gl.d3(new qq6(ot6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    yc4.g(th, true);
                    return;
                }
            case 8:
                ot6 ot6Var2 = (ot6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    ot6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    ot6Var2.getMessagesStorage().b.beginTransaction();
                    ot6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = ot6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i5 = 0; i5 < tL_contacts_topPeers.categories.size(); i5++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i5);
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
                        for (int i6 = 0; i6 < tL_topPeerCategoryPeers.peers.size(); i6++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i6);
                            executeFast.requery();
                            executeFast.bindLong(1, y57.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    ot6Var2.getMessagesStorage().b.commitTransaction();
                    gl.d3(new mq6(ot6Var2, (byte) 6));
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 9:
                ArrayList arrayList = ((ot6) ((ut4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 10:
                ArrayList arrayList2 = ((ot6) ((jq) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                ep7.e().k(301, new Object[0]);
                return;
            case 11:
                ((cz6) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 12:
                cz6 cz6Var = (cz6) this.b;
                qi8 qi8Var = (qi8) this.c;
                uz6 uz6Var = cz6Var.h;
                cz6Var.t = qi8Var;
                op6 op6Var = new op6(cz6Var, qi8Var);
                qi8Var.y(op6Var);
                cz6Var.u = op6Var;
                try {
                    uz6Var.l.p(0, qi8Var);
                } catch (RemoteException e3) {
                    bid.d("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((ky6) uz6Var.p.b).a.setActive(true);
                n64 U2 = qi8Var.U();
                qca R0 = qi8Var.R0();
                ei8 Q0 = qi8Var.Q0();
                ei8 Q02 = qi8Var.Q0();
                qh8 f5 = qi8Var.f();
                int x0 = qi8Var.x0();
                boolean F02 = qi8Var.F0();
                xic B = qi8Var.B();
                qub T0 = qi8Var.T0();
                if (qi8Var.m0(18)) {
                    ru6Var = qi8Var.g0();
                } else {
                    ru6Var = ru6.M;
                }
                ru6 ru6Var2 = ru6Var;
                if (qi8Var.m0(22)) {
                    f3 = qi8Var.D();
                }
                float f6 = f3;
                if (qi8Var.m0(21)) {
                    nzVar = qi8Var.F();
                } else {
                    nzVar = nz.i;
                }
                nz nzVar2 = nzVar;
                if (qi8Var.m0(28)) {
                    w43Var = qi8Var.h0();
                } else {
                    w43Var = w43.d;
                }
                w43 w43Var2 = w43Var;
                gf3 H2 = qi8Var.H();
                if (qi8Var.m0(23)) {
                    i2 = qi8Var.l();
                } else {
                    i2 = 0;
                }
                if (qi8Var.m0(23) && qi8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = qi8Var.s();
                int v0 = qi8Var.v0();
                int h = qi8Var.h();
                boolean i7 = qi8Var.i();
                boolean e4 = qi8Var.e();
                ru6 U0 = qi8Var.U0();
                long O0 = qi8Var.O0();
                long X = qi8Var.X();
                long x = qi8Var.x();
                if (qi8Var.m0(30)) {
                    w4cVar = qi8Var.f0();
                } else {
                    w4cVar = w4c.b;
                }
                cz6Var.s = new mi8(U2, 0, R0, Q0, Q02, 0, f5, x0, F02, B, T0, 0, ru6Var2, f6, 1.0f, nzVar2, 0, w43Var2, H2, i2, z, s, 1, v0, h, i7, e4, U0, O0, X, x, w4cVar, qi8Var.G0());
                cz6Var.f(qi8Var.q());
                return;
            case 13:
                cp5 cp5Var = (cp5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    tcaVar = (tca) cp5Var.a;
                    yye.l(tcaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    bid.g("MediaSessionLegacyStub", "Custom command failed", e);
                    tcaVar = new tca(-1);
                } catch (CancellationException e6) {
                    bid.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    tcaVar = new tca(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    bid.g("MediaSessionLegacyStub", "Custom command failed", e);
                    tcaVar = new tca(-1);
                }
                resultReceiver.send(tcaVar.a, tcaVar.b);
                return;
            case 14:
                ((xt2) this.b).accept((d17) this.c);
                return;
            case 15:
                l7 l7Var = (l7) this.c;
                ((qz1) this.b).w0(true);
                l7Var.requestFocus();
                gl.d3(new cu5(l7Var, (byte) 3));
                return;
            case 16:
                i27 i27Var = (i27) this.b;
                w17 w17Var = (w17) this.c;
                int i8 = i27Var.k;
                e eVar = i27Var.g;
                TLRPC.TL_chatInviteImporter importer = w17Var.getImporter();
                i27Var.r = importer;
                LongSparseArray longSparseArray = i27Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().i4(user, false, false);
                    Point point = gl.q;
                    if (point.x > point.y) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (user.photo != null && !z2) {
                        if (i27Var.s == null) {
                            h27 h27Var = new h27(i27Var, eVar.getParentActivity(), (l99) w17Var.getParent(), eVar.getResourceProvider(), i27Var.a);
                            i27Var.s = h27Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = i27Var.r;
                            de0 avatarImageView = w17Var.getAvatarImageView();
                            TextView textView = h27Var.e;
                            kv8 kv8Var = h27Var.h;
                            h27Var.r = tL_chatInviteImporter;
                            h27Var.w = avatarImageView;
                            TLRPC.User X1 = ce7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            io5 m = io5.m(i8, 0, X1);
                            io5 m2 = io5.m(i8, 1, X1);
                            if (ce7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                ce7.s1(i8).o3(0, X1, false);
                            }
                            kv8Var.setParentAvatarImage(avatarImageView);
                            kv8Var.M(tL_chatInviteImporter.user_id, true);
                            kv8Var.H(null, m, m2, true);
                            h27Var.d.setText(cec.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            h27Var.E.requestLayout();
                            i27Var.s.setOnDismissListener(new o1(i27Var, (byte) 26));
                            i27Var.s.show();
                            return;
                        }
                        return;
                    }
                    i27Var.b = true;
                    eVar.dismissCurrentDialog();
                    Bundle bundle = new Bundle();
                    ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                    bundle.putLong("user_id", user.id);
                    bundle.putBoolean("removeFragmentOnChatOpen", false);
                    eVar.presentFragment(profileActivity);
                    return;
                }
                return;
            case 17:
                y57 y57Var3 = (y57) this.b;
                y57Var3.n = (TLRPC.Document) this.c;
                ep7.f(y57Var3.K1).k(117, y57Var3);
                return;
            case 18:
                g87 g87Var = (g87) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (g87Var.getParentActivity() != null) {
                    Toast.makeText(g87Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 19:
                ce7 ce7Var = (ce7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = ce7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    gl.d3(new di6(ce7Var, c2, tL_updateMessageID, (byte) 18));
                    return;
                }
                return;
            case 20:
                ce7 ce7Var2 = (ce7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ce7Var2.i1.clear();
                ce7Var2.p1.clear();
                ce7Var2.j4(updates_difference.users, false);
                ce7Var2.c4(updates_difference.chats, false);
                return;
            case 21:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((ce7) this.b).getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 22:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((ce7) this.b).getNotificationCenter().k(178, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 23:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((ce7) this.b).getNotificationCenter().k(178, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 24:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((ce7) this.b).getNotificationCenter().k(300, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 25:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((ce7) this.b).getNotificationCenter().k(300, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            case 26:
                ce7 ce7Var3 = (ce7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                ce7Var3.j4(tL_channels_channelParticipant.users, false);
                ce7Var3.c4(tL_channels_channelParticipant.chats, false);
                return;
            case 27:
                ((ce7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
            case 28:
                ce7 ce7Var4 = (ce7) this.b;
                lm4 lm4Var = (lm4) this.c;
                if (lm4Var != null) {
                    lm4Var.run();
                }
                ce7Var4.getNotificationCenter().k(2, 2);
                ce7Var4.getNotificationCenter().k(40, new Object[0]);
                return;
            default:
                ((ce7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                return;
        }
    }

    public ro6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
