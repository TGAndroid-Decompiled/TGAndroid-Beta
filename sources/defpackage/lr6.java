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
import j$.util.concurrent.ConcurrentHashMap;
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
public final class lr6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public lr6(u17 u17Var, t07 t07Var, Runnable runnable) {
        this.a = (byte) 11;
        this.b = u17Var;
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
        jx6 jx6Var;
        n00 n00Var;
        m63 m63Var;
        int i2;
        boolean z;
        c8c c8cVar;
        sfa sfaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                pe4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                ((MediaController) this.b).T((s87) this.c, true);
                return;
            case 2:
                ((MediaController) ((fw3) this.b).b).y1.add((ByteBuffer) this.c);
                return;
            case 3:
                f03 f03Var = (f03) this.b;
                s87 s87Var = (s87) this.c;
                MediaController mediaController = (MediaController) f03Var.c;
                llc llcVar = mediaController.j0;
                if ((llcVar != null || mediaController.F0 != null) && !mediaController.h0) {
                    try {
                        llc llcVar2 = mediaController.F0;
                        if (llcVar2 != null) {
                            U = llcVar2.U();
                            S = ((MediaController) f03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = (float) U;
                                f2 = ((float) ((MediaController) f03Var.c).F0.N()) / f4;
                                f = ((float) S) / f4;
                                if (f >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = llcVar.U();
                            S = ((MediaController) f03Var.c).j0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float N = ((float) ((MediaController) f03Var.c).j0.N()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) f03Var.c).u0 == 0.0f) {
                                f2 = N;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController2 = (MediaController) f03Var.c;
                        s87Var.j0 = (int) (U / 1000);
                        s87Var.b0 = f;
                        s87Var.i0 = (int) (S / 1000);
                        s87Var.e0 = S;
                        s87Var.f0 = U;
                        s87Var.g0 = f2;
                        if (f >= 0.0f && mediaController2.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController3 = (MediaController) f03Var.c;
                            if (elapsedRealtime - mediaController3.p0 >= 1000) {
                                String str = mediaController3.o0;
                                mediaController3.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new yr6(str, f, (byte) 0));
                            }
                        }
                        ds7.f(s87Var.K1).k(149, Integer.valueOf(s87Var.e1()), Float.valueOf(f));
                        return;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                gs6 gs6Var = (gs6) this.b;
                s87 s87Var2 = (s87) this.c;
                TLRPC.Document F0 = s87Var2.F0();
                TLRPC.Document document = s87Var2.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    gs6Var.d.put(pe4.s(null, F0), s87Var2);
                    pe4 H = pe4.H(gs6Var.a.a);
                    if (!s87.R5(s87Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, s87Var2, 3, i3);
                    return;
                }
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable != null) {
                    ol.d3(runnable);
                    return;
                }
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.b;
                av6 av6Var = (av6) this.c;
                if (!zArr[0]) {
                    av6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 7:
                gw6 gw6Var = (gw6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = gw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        gw6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        ol.d3(new jt6(gw6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ue4.g(th, true);
                    return;
                }
            case 8:
                gw6 gw6Var2 = (gw6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    gw6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    gw6Var2.getMessagesStorage().b.beginTransaction();
                    gw6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = gw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, s87.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    gw6Var2.getMessagesStorage().b.commitTransaction();
                    ol.d3(new ft6(gw6Var2, (byte) 6));
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 9:
                ArrayList arrayList = ((gw6) ((ov4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 10:
                ArrayList arrayList2 = ((gw6) ((vq) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                ds7.e().k(301, new Object[0]);
                return;
            case 11:
                ((u17) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 12:
                u17 u17Var = (u17) this.b;
                tl8 tl8Var = (tl8) this.c;
                m27 m27Var = u17Var.h;
                u17Var.t = tl8Var;
                hs6 hs6Var = new hs6(u17Var, tl8Var);
                tl8Var.y(hs6Var);
                u17Var.u = hs6Var;
                try {
                    m27Var.l.p(0, tl8Var);
                } catch (RemoteException e3) {
                    amd.d("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((c17) m27Var.p.b).a.setActive(true);
                f84 U2 = tl8Var.U();
                pfa R0 = tl8Var.R0();
                hl8 Q0 = tl8Var.Q0();
                hl8 Q02 = tl8Var.Q0();
                tk8 i7 = tl8Var.i();
                int x0 = tl8Var.x0();
                boolean F02 = tl8Var.F0();
                hmc B = tl8Var.B();
                wxb T0 = tl8Var.T0();
                if (tl8Var.m0(18)) {
                    jx6Var = tl8Var.g0();
                } else {
                    jx6Var = jx6.M;
                }
                jx6 jx6Var2 = jx6Var;
                if (tl8Var.m0(22)) {
                    f3 = tl8Var.D();
                }
                float f5 = f3;
                if (tl8Var.m0(21)) {
                    n00Var = tl8Var.F();
                } else {
                    n00Var = n00.i;
                }
                n00 n00Var2 = n00Var;
                if (tl8Var.m0(28)) {
                    m63Var = tl8Var.h0();
                } else {
                    m63Var = m63.d;
                }
                m63 m63Var2 = m63Var;
                vg3 H2 = tl8Var.H();
                if (tl8Var.m0(23)) {
                    i2 = tl8Var.l();
                } else {
                    i2 = 0;
                }
                if (tl8Var.m0(23) && tl8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = tl8Var.s();
                int v0 = tl8Var.v0();
                int h = tl8Var.h();
                boolean g = tl8Var.g();
                boolean f6 = tl8Var.f();
                jx6 U0 = tl8Var.U0();
                long O0 = tl8Var.O0();
                long X = tl8Var.X();
                long x = tl8Var.x();
                if (tl8Var.m0(30)) {
                    c8cVar = tl8Var.f0();
                } else {
                    c8cVar = c8c.b;
                }
                u17Var.s = new pl8(U2, 0, R0, Q0, Q02, 0, i7, x0, F02, B, T0, 0, jx6Var2, f5, 1.0f, n00Var2, 0, m63Var2, H2, i2, z, s, 1, v0, h, g, f6, U0, O0, X, x, c8cVar, tl8Var.G0());
                u17Var.f(tl8Var.q());
                return;
            case 13:
                wr5 wr5Var = (wr5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    sfaVar = (sfa) wr5Var.a;
                    v2f.l(sfaVar, "SessionResult must not be null");
                } catch (InterruptedException e4) {
                    e = e4;
                    amd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    sfaVar = new sfa(-1);
                } catch (CancellationException e5) {
                    amd.g("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    sfaVar = new sfa(1);
                } catch (ExecutionException e6) {
                    e = e6;
                    amd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    sfaVar = new sfa(-1);
                }
                resultReceiver.send(sfaVar.a, sfaVar.b);
                return;
            case 14:
                ((kv2) this.b).accept((v37) this.c);
                return;
            case 15:
                l7 l7Var = (l7) this.c;
                ((o02) this.b).r0(true);
                l7Var.requestFocus();
                ol.d3(new xw5(l7Var, (byte) 3));
                return;
            case 16:
                b57 b57Var = (b57) this.b;
                p47 p47Var = (p47) this.c;
                int i8 = b57Var.k;
                e eVar = b57Var.g;
                TLRPC.TL_chatInviteImporter importer = p47Var.getImporter();
                b57Var.r = importer;
                LongSparseArray longSparseArray = b57Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().h4(user, false, false);
                    Point point = ol.q;
                    if (point.x > point.y) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (user.photo != null && !z2) {
                        if (b57Var.s == null) {
                            a57 a57Var = new a57(b57Var, eVar.getParentActivity(), (lc9) p47Var.getParent(), eVar.getResourceProvider(), b57Var.a);
                            b57Var.s = a57Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b57Var.r;
                            af0 avatarImageView = p47Var.getAvatarImageView();
                            TextView textView = a57Var.e;
                            ny8 ny8Var = a57Var.h;
                            a57Var.r = tL_chatInviteImporter;
                            a57Var.w = avatarImageView;
                            TLRPC.User X1 = yg7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            cr5 m = cr5.m(i8, 0, X1);
                            cr5 m2 = cr5.m(i8, 1, X1);
                            if (yg7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                yg7.s1(i8).n3(0, X1, false);
                            }
                            ny8Var.setParentAvatarImage(avatarImageView);
                            ny8Var.M(tL_chatInviteImporter.user_id, true);
                            ny8Var.H(null, m, m2, true);
                            a57Var.d.setText(lhc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            a57Var.E.requestLayout();
                            b57Var.s.setOnDismissListener(new o1(b57Var, (byte) 27));
                            b57Var.s.show();
                            return;
                        }
                        return;
                    }
                    b57Var.b = true;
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
                s87 s87Var3 = (s87) this.b;
                s87Var3.n = (TLRPC.Document) this.c;
                ds7.f(s87Var3.K1).k(117, s87Var3);
                return;
            case 18:
                bb7 bb7Var = (bb7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (bb7Var.getParentActivity() != null) {
                    Toast.makeText(bb7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 19:
                yg7 yg7Var = (yg7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = yg7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    ol.d3(new il6(yg7Var, c2, tL_updateMessageID, (byte) 17));
                    return;
                }
                return;
            case 20:
                yg7 yg7Var2 = (yg7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                yg7Var2.i1.clear();
                yg7Var2.p1.clear();
                yg7Var2.i4(updates_difference.users, false);
                yg7Var2.b4(updates_difference.chats, false);
                return;
            case 21:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((yg7) this.b).getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 22:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((yg7) this.b).getNotificationCenter().k(177, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 23:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((yg7) this.b).getNotificationCenter().k(177, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 24:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((yg7) this.b).getNotificationCenter().k(300, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 25:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((yg7) this.b).getNotificationCenter().k(300, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            case 26:
                yg7 yg7Var3 = (yg7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                yg7Var3.i4(tL_channels_channelParticipant.users, false);
                yg7Var3.b4(tL_channels_channelParticipant.chats, false);
                return;
            case 27:
                ((yg7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
            case 28:
                yg7 yg7Var4 = (yg7) this.b;
                ul4 ul4Var = (ul4) this.c;
                if (ul4Var != null) {
                    ul4Var.run();
                }
                yg7Var4.getNotificationCenter().k(2, 2);
                yg7Var4.getNotificationCenter().k(40, new Object[0]);
                return;
            default:
                ((yg7) this.b).V2((TLRPC.TL_help_appConfig) this.c);
                return;
        }
    }

    public lr6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
