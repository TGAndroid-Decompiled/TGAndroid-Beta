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
public final class mr6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mr6(v17 v17Var, u07 u07Var, Runnable runnable) {
        this.a = (byte) 11;
        this.b = v17Var;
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
        kx6 kx6Var;
        n00 n00Var;
        m63 m63Var;
        int i2;
        boolean z;
        d8c d8cVar;
        tfa tfaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                qe4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                ((MediaController) this.b).T((t87) this.c, true);
                return;
            case 2:
                ((MediaController) ((fw3) this.b).b).y1.add((ByteBuffer) this.c);
                return;
            case 3:
                f03 f03Var = (f03) this.b;
                t87 t87Var = (t87) this.c;
                MediaController mediaController = (MediaController) f03Var.c;
                mlc mlcVar = mediaController.j0;
                if ((mlcVar != null || mediaController.F0 != null) && !mediaController.h0) {
                    try {
                        mlc mlcVar2 = mediaController.F0;
                        if (mlcVar2 != null) {
                            U = mlcVar2.U();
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
                            U = mlcVar.U();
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
                        t87Var.j0 = (int) (U / 1000);
                        t87Var.b0 = f;
                        t87Var.i0 = (int) (S / 1000);
                        t87Var.e0 = S;
                        t87Var.f0 = U;
                        t87Var.g0 = f2;
                        if (f >= 0.0f && mediaController2.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController3 = (MediaController) f03Var.c;
                            if (elapsedRealtime - mediaController3.p0 >= 1000) {
                                String str = mediaController3.o0;
                                mediaController3.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new zr6(str, f, (byte) 0));
                            }
                        }
                        es7.f(t87Var.K1).k(149, Integer.valueOf(t87Var.e1()), Float.valueOf(f));
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                hs6 hs6Var = (hs6) this.b;
                t87 t87Var2 = (t87) this.c;
                TLRPC.Document F0 = t87Var2.F0();
                TLRPC.Document document = t87Var2.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    hs6Var.d.put(qe4.s(null, F0), t87Var2);
                    qe4 H = qe4.H(hs6Var.a.a);
                    if (!t87.R5(t87Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, t87Var2, 3, i3);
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
                bv6 bv6Var = (bv6) this.c;
                if (!zArr[0]) {
                    bv6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 7:
                hw6 hw6Var = (hw6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = hw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        hw6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        ol.d3(new kt6(hw6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ve4.g(th, true);
                    return;
                }
            case 8:
                hw6 hw6Var2 = (hw6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    hw6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    hw6Var2.getMessagesStorage().b.beginTransaction();
                    hw6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = hw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, t87.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    hw6Var2.getMessagesStorage().b.commitTransaction();
                    ol.d3(new gt6(hw6Var2, (byte) 6));
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 9:
                ArrayList arrayList = ((hw6) ((pv4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 10:
                ArrayList arrayList2 = ((hw6) ((vq) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                es7.e().k(301, new Object[0]);
                return;
            case 11:
                ((v17) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 12:
                v17 v17Var = (v17) this.b;
                ul8 ul8Var = (ul8) this.c;
                n27 n27Var = v17Var.h;
                v17Var.t = ul8Var;
                is6 is6Var = new is6(v17Var, ul8Var);
                ul8Var.y(is6Var);
                v17Var.u = is6Var;
                try {
                    n27Var.l.p(0, ul8Var);
                } catch (RemoteException e3) {
                    bmd.d("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((d17) n27Var.p.b).a.setActive(true);
                f84 U2 = ul8Var.U();
                qfa R0 = ul8Var.R0();
                il8 Q0 = ul8Var.Q0();
                il8 Q02 = ul8Var.Q0();
                uk8 i7 = ul8Var.i();
                int x0 = ul8Var.x0();
                boolean F02 = ul8Var.F0();
                imc B = ul8Var.B();
                xxb T0 = ul8Var.T0();
                if (ul8Var.m0(18)) {
                    kx6Var = ul8Var.g0();
                } else {
                    kx6Var = kx6.M;
                }
                kx6 kx6Var2 = kx6Var;
                if (ul8Var.m0(22)) {
                    f3 = ul8Var.D();
                }
                float f5 = f3;
                if (ul8Var.m0(21)) {
                    n00Var = ul8Var.F();
                } else {
                    n00Var = n00.i;
                }
                n00 n00Var2 = n00Var;
                if (ul8Var.m0(28)) {
                    m63Var = ul8Var.h0();
                } else {
                    m63Var = m63.d;
                }
                m63 m63Var2 = m63Var;
                vg3 H2 = ul8Var.H();
                if (ul8Var.m0(23)) {
                    i2 = ul8Var.l();
                } else {
                    i2 = 0;
                }
                if (ul8Var.m0(23) && ul8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = ul8Var.s();
                int v0 = ul8Var.v0();
                int h = ul8Var.h();
                boolean g = ul8Var.g();
                boolean f6 = ul8Var.f();
                kx6 U0 = ul8Var.U0();
                long O0 = ul8Var.O0();
                long X = ul8Var.X();
                long x = ul8Var.x();
                if (ul8Var.m0(30)) {
                    d8cVar = ul8Var.f0();
                } else {
                    d8cVar = d8c.b;
                }
                v17Var.s = new ql8(U2, 0, R0, Q0, Q02, 0, i7, x0, F02, B, T0, 0, kx6Var2, f5, 1.0f, n00Var2, 0, m63Var2, H2, i2, z, s, 1, v0, h, g, f6, U0, O0, X, x, d8cVar, ul8Var.G0());
                v17Var.f(ul8Var.q());
                return;
            case 13:
                xr5 xr5Var = (xr5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    tfaVar = (tfa) xr5Var.a;
                    w2f.l(tfaVar, "SessionResult must not be null");
                } catch (InterruptedException e4) {
                    e = e4;
                    bmd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    tfaVar = new tfa(-1);
                } catch (CancellationException e5) {
                    bmd.g("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    tfaVar = new tfa(1);
                } catch (ExecutionException e6) {
                    e = e6;
                    bmd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    tfaVar = new tfa(-1);
                }
                resultReceiver.send(tfaVar.a, tfaVar.b);
                return;
            case 14:
                ((kv2) this.b).accept((w37) this.c);
                return;
            case 15:
                l7 l7Var = (l7) this.c;
                ((o02) this.b).r0(true);
                l7Var.requestFocus();
                ol.d3(new yw5(l7Var, (byte) 3));
                return;
            case 16:
                c57 c57Var = (c57) this.b;
                q47 q47Var = (q47) this.c;
                int i8 = c57Var.k;
                e eVar = c57Var.g;
                TLRPC.TL_chatInviteImporter importer = q47Var.getImporter();
                c57Var.r = importer;
                LongSparseArray longSparseArray = c57Var.d;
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
                        if (c57Var.s == null) {
                            b57 b57Var = new b57(c57Var, eVar.getParentActivity(), (mc9) q47Var.getParent(), eVar.getResourceProvider(), c57Var.a);
                            c57Var.s = b57Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = c57Var.r;
                            af0 avatarImageView = q47Var.getAvatarImageView();
                            TextView textView = b57Var.e;
                            oy8 oy8Var = b57Var.h;
                            b57Var.r = tL_chatInviteImporter;
                            b57Var.w = avatarImageView;
                            TLRPC.User X1 = zg7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            dr5 m = dr5.m(i8, 0, X1);
                            dr5 m2 = dr5.m(i8, 1, X1);
                            if (zg7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                zg7.s1(i8).n3(0, X1, false);
                            }
                            oy8Var.setParentAvatarImage(avatarImageView);
                            oy8Var.M(tL_chatInviteImporter.user_id, true);
                            oy8Var.H(null, m, m2, true);
                            b57Var.d.setText(mhc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            b57Var.E.requestLayout();
                            c57Var.s.setOnDismissListener(new o1(c57Var, (byte) 27));
                            c57Var.s.show();
                            return;
                        }
                        return;
                    }
                    c57Var.b = true;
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
                t87 t87Var3 = (t87) this.b;
                t87Var3.n = (TLRPC.Document) this.c;
                es7.f(t87Var3.K1).k(117, t87Var3);
                return;
            case 18:
                cb7 cb7Var = (cb7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (cb7Var.getParentActivity() != null) {
                    Toast.makeText(cb7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 19:
                zg7 zg7Var = (zg7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = zg7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    ol.d3(new jl6(zg7Var, c2, tL_updateMessageID, (byte) 17));
                    return;
                }
                return;
            case 20:
                zg7 zg7Var2 = (zg7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                zg7Var2.i1.clear();
                zg7Var2.p1.clear();
                zg7Var2.i4(updates_difference.users, false);
                zg7Var2.b4(updates_difference.chats, false);
                return;
            case 21:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((zg7) this.b).getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 22:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((zg7) this.b).getNotificationCenter().k(177, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 23:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((zg7) this.b).getNotificationCenter().k(177, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 24:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((zg7) this.b).getNotificationCenter().k(300, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 25:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((zg7) this.b).getNotificationCenter().k(300, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            case 26:
                zg7 zg7Var3 = (zg7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                zg7Var3.i4(tL_channels_channelParticipant.users, false);
                zg7Var3.b4(tL_channels_channelParticipant.chats, false);
                return;
            case 27:
                ((zg7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
            case 28:
                zg7 zg7Var4 = (zg7) this.b;
                vl4 vl4Var = (vl4) this.c;
                if (vl4Var != null) {
                    vl4Var.run();
                }
                zg7Var4.getNotificationCenter().k(2, 2);
                zg7Var4.getNotificationCenter().k(40, new Object[0]);
                return;
            default:
                ((zg7) this.b).V2((TLRPC.TL_help_appConfig) this.c);
                return;
        }
    }

    public mr6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
