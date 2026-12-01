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
public final class sq6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public sq6(b17 b17Var, a07 a07Var, Runnable runnable) {
        this.a = (byte) 11;
        this.b = b17Var;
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
        qw6 qw6Var;
        a00 a00Var;
        t53 t53Var;
        int i2;
        boolean z;
        k7c k7cVar;
        efa efaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                ud4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                ((MediaController) this.b).U((z77) this.c, true);
                return;
            case 2:
                ((MediaController) ((lv3) this.b).b).y1.add((ByteBuffer) this.c);
                return;
            case 3:
                mz2 mz2Var = (mz2) this.b;
                z77 z77Var = (z77) this.c;
                MediaController mediaController = (MediaController) mz2Var.c;
                rkc rkcVar = mediaController.j0;
                if ((rkcVar != null || mediaController.F0 != null) && !mediaController.h0) {
                    try {
                        rkc rkcVar2 = mediaController.F0;
                        if (rkcVar2 != null) {
                            U = rkcVar2.U();
                            S = ((MediaController) mz2Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = (float) U;
                                f2 = ((float) ((MediaController) mz2Var.c).F0.N()) / f4;
                                f = ((float) S) / f4;
                                if (f >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = rkcVar.U();
                            S = ((MediaController) mz2Var.c).j0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float N = ((float) ((MediaController) mz2Var.c).j0.N()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) mz2Var.c).u0 == 0.0f) {
                                f2 = N;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController2 = (MediaController) mz2Var.c;
                        z77Var.j0 = (int) (U / 1000);
                        z77Var.b0 = f;
                        z77Var.i0 = (int) (S / 1000);
                        z77Var.e0 = S;
                        z77Var.f0 = U;
                        z77Var.g0 = f2;
                        if (f >= 0.0f && mediaController2.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController3 = (MediaController) mz2Var.c;
                            if (elapsedRealtime - mediaController3.p0 >= 1000) {
                                String str = mediaController3.o0;
                                mediaController3.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new fr6(str, f, (byte) 0));
                            }
                        }
                        or7.f(z77Var.K1).k(149, Integer.valueOf(z77Var.e1()), Float.valueOf(f));
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                nr6 nr6Var = (nr6) this.b;
                z77 z77Var2 = (z77) this.c;
                TLRPC.Document F0 = z77Var2.F0();
                TLRPC.Document document = z77Var2.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    nr6Var.d.put(ud4.s(null, F0), z77Var2);
                    ud4 H = ud4.H(nr6Var.a.a);
                    if (!z77.Q5(z77Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, z77Var2, 3, i3);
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
                hu6 hu6Var = (hu6) this.c;
                if (!zArr[0]) {
                    hu6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 7:
                nv6 nv6Var = (nv6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = nv6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        nv6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        gl.d3(new qs6(nv6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    zd4.g(th, true);
                    return;
                }
            case 8:
                nv6 nv6Var2 = (nv6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    nv6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    nv6Var2.getMessagesStorage().b.beginTransaction();
                    nv6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = nv6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, z77.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    nv6Var2.getMessagesStorage().b.commitTransaction();
                    gl.d3(new ms6(nv6Var2, (byte) 6));
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 9:
                ArrayList arrayList = ((nv6) ((vu4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 10:
                ArrayList arrayList2 = ((nv6) ((iq) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                or7.e().k(301, new Object[0]);
                return;
            case 11:
                ((b17) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 12:
                b17 b17Var = (b17) this.b;
                el8 el8Var = (el8) this.c;
                t17 t17Var = b17Var.h;
                b17Var.t = el8Var;
                or6 or6Var = new or6(b17Var, el8Var);
                el8Var.y(or6Var);
                b17Var.u = or6Var;
                try {
                    t17Var.l.p(0, el8Var);
                } catch (RemoteException e3) {
                    bld.d("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((j07) t17Var.p.b).a.setActive(true);
                k74 U2 = el8Var.U();
                bfa R0 = el8Var.R0();
                sk8 Q0 = el8Var.Q0();
                sk8 Q02 = el8Var.Q0();
                ek8 i7 = el8Var.i();
                int x0 = el8Var.x0();
                boolean F02 = el8Var.F0();
                nlc B = el8Var.B();
                exb T0 = el8Var.T0();
                if (el8Var.m0(18)) {
                    qw6Var = el8Var.g0();
                } else {
                    qw6Var = qw6.M;
                }
                qw6 qw6Var2 = qw6Var;
                if (el8Var.m0(22)) {
                    f3 = el8Var.D();
                }
                float f5 = f3;
                if (el8Var.m0(21)) {
                    a00Var = el8Var.F();
                } else {
                    a00Var = a00.i;
                }
                a00 a00Var2 = a00Var;
                if (el8Var.m0(28)) {
                    t53Var = el8Var.h0();
                } else {
                    t53Var = t53.d;
                }
                t53 t53Var2 = t53Var;
                cg3 H2 = el8Var.H();
                if (el8Var.m0(23)) {
                    i2 = el8Var.l();
                } else {
                    i2 = 0;
                }
                if (el8Var.m0(23) && el8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = el8Var.s();
                int v0 = el8Var.v0();
                int h = el8Var.h();
                boolean g = el8Var.g();
                boolean f6 = el8Var.f();
                qw6 U0 = el8Var.U0();
                long O0 = el8Var.O0();
                long X = el8Var.X();
                long x = el8Var.x();
                if (el8Var.m0(30)) {
                    k7cVar = el8Var.f0();
                } else {
                    k7cVar = k7c.b;
                }
                b17Var.s = new al8(U2, 0, R0, Q0, Q02, 0, i7, x0, F02, B, T0, 0, qw6Var2, f5, 1.0f, a00Var2, 0, t53Var2, H2, i2, z, s, 1, v0, h, g, f6, U0, O0, X, x, k7cVar, el8Var.G0());
                b17Var.f(el8Var.q());
                return;
            case 13:
                cr5 cr5Var = (cr5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    efaVar = (efa) cr5Var.a;
                    y1f.l(efaVar, "SessionResult must not be null");
                } catch (InterruptedException e4) {
                    e = e4;
                    bld.g("MediaSessionLegacyStub", "Custom command failed", e);
                    efaVar = new efa(-1);
                } catch (CancellationException e5) {
                    bld.g("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    efaVar = new efa(1);
                } catch (ExecutionException e6) {
                    e = e6;
                    bld.g("MediaSessionLegacyStub", "Custom command failed", e);
                    efaVar = new efa(-1);
                }
                resultReceiver.send(efaVar.a, efaVar.b);
                return;
            case 14:
                ((ru2) this.b).accept((c37) this.c);
                return;
            case 15:
                l7 l7Var = (l7) this.c;
                ((b02) this.b).r0(true);
                l7Var.requestFocus();
                gl.d3(new dw5(l7Var, (byte) 3));
                return;
            case 16:
                i47 i47Var = (i47) this.b;
                w37 w37Var = (w37) this.c;
                int i8 = i47Var.k;
                e eVar = i47Var.g;
                TLRPC.TL_chatInviteImporter importer = w37Var.getImporter();
                i47Var.r = importer;
                LongSparseArray longSparseArray = i47Var.d;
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
                        if (i47Var.s == null) {
                            h47 h47Var = new h47(i47Var, eVar.getParentActivity(), (ub9) w37Var.getParent(), eVar.getResourceProvider(), i47Var.a);
                            i47Var.s = h47Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = i47Var.r;
                            ne0 avatarImageView = w37Var.getAvatarImageView();
                            TextView textView = h47Var.e;
                            xx8 xx8Var = h47Var.h;
                            h47Var.r = tL_chatInviteImporter;
                            h47Var.w = avatarImageView;
                            TLRPC.User X1 = fg7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            iq5 m = iq5.m(i8, 0, X1);
                            iq5 m2 = iq5.m(i8, 1, X1);
                            if (fg7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                fg7.s1(i8).o3(0, X1, false);
                            }
                            xx8Var.setParentAvatarImage(avatarImageView);
                            xx8Var.M(tL_chatInviteImporter.user_id, true);
                            xx8Var.H(null, m, m2, true);
                            h47Var.d.setText(rgc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            h47Var.E.requestLayout();
                            i47Var.s.setOnDismissListener(new o1(i47Var, (byte) 27));
                            i47Var.s.show();
                            return;
                        }
                        return;
                    }
                    i47Var.b = true;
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
                z77 z77Var3 = (z77) this.b;
                z77Var3.n = (TLRPC.Document) this.c;
                or7.f(z77Var3.K1).k(117, z77Var3);
                return;
            case 18:
                ia7 ia7Var = (ia7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (ia7Var.getParentActivity() != null) {
                    Toast.makeText(ia7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 19:
                fg7 fg7Var = (fg7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = fg7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    gl.d3(new ok6(fg7Var, c2, tL_updateMessageID, (byte) 17));
                    return;
                }
                return;
            case 20:
                fg7 fg7Var2 = (fg7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                fg7Var2.i1.clear();
                fg7Var2.p1.clear();
                fg7Var2.j4(updates_difference.users, false);
                fg7Var2.c4(updates_difference.chats, false);
                return;
            case 21:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((fg7) this.b).getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 22:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((fg7) this.b).getNotificationCenter().k(177, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 23:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((fg7) this.b).getNotificationCenter().k(177, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 24:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((fg7) this.b).getNotificationCenter().k(300, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 25:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((fg7) this.b).getNotificationCenter().k(300, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            case 26:
                fg7 fg7Var3 = (fg7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                fg7Var3.j4(tL_channels_channelParticipant.users, false);
                fg7Var3.c4(tL_channels_channelParticipant.chats, false);
                return;
            case 27:
                ((fg7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
            case 28:
                fg7 fg7Var4 = (fg7) this.b;
                tb5 tb5Var = (tb5) this.c;
                if (tb5Var != null) {
                    tb5Var.run();
                }
                fg7Var4.getNotificationCenter().k(2, 2);
                fg7Var4.getNotificationCenter().k(40, new Object[0]);
                return;
            default:
                ((fg7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                return;
        }
    }

    public sq6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
