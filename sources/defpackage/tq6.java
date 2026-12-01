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
public final class tq6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public tq6(c17 c17Var, b07 b07Var, Runnable runnable) {
        this.a = (byte) 11;
        this.b = c17Var;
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
        rw6 rw6Var;
        a00 a00Var;
        t53 t53Var;
        int i2;
        boolean z;
        i7c i7cVar;
        dfa dfaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                vd4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                ((MediaController) this.b).U((a87) this.c, true);
                return;
            case 2:
                ((MediaController) ((mv3) this.b).b).y1.add((ByteBuffer) this.c);
                return;
            case 3:
                mz2 mz2Var = (mz2) this.b;
                a87 a87Var = (a87) this.c;
                MediaController mediaController = (MediaController) mz2Var.c;
                okc okcVar = mediaController.j0;
                if ((okcVar != null || mediaController.F0 != null) && !mediaController.h0) {
                    try {
                        okc okcVar2 = mediaController.F0;
                        if (okcVar2 != null) {
                            U = okcVar2.U();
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
                            U = okcVar.U();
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
                        a87Var.j0 = (int) (U / 1000);
                        a87Var.b0 = f;
                        a87Var.i0 = (int) (S / 1000);
                        a87Var.e0 = S;
                        a87Var.f0 = U;
                        a87Var.g0 = f2;
                        if (f >= 0.0f && mediaController2.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController3 = (MediaController) mz2Var.c;
                            if (elapsedRealtime - mediaController3.p0 >= 1000) {
                                String str = mediaController3.o0;
                                mediaController3.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new gr6(str, f, (byte) 0));
                            }
                        }
                        nr7.f(a87Var.K1).k(149, Integer.valueOf(a87Var.e1()), Float.valueOf(f));
                        return;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                or6 or6Var = (or6) this.b;
                a87 a87Var2 = (a87) this.c;
                TLRPC.Document F0 = a87Var2.F0();
                TLRPC.Document document = a87Var2.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    or6Var.d.put(vd4.s(null, F0), a87Var2);
                    vd4 H = vd4.H(or6Var.a.a);
                    if (!a87.Q5(a87Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, a87Var2, 3, i3);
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
                iu6 iu6Var = (iu6) this.c;
                if (!zArr[0]) {
                    iu6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 7:
                ov6 ov6Var = (ov6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = ov6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        ov6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        gl.d3(new rs6(ov6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ae4.g(th, true);
                    return;
                }
            case 8:
                ov6 ov6Var2 = (ov6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    ov6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    ov6Var2.getMessagesStorage().b.beginTransaction();
                    ov6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = ov6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, a87.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    ov6Var2.getMessagesStorage().b.commitTransaction();
                    gl.d3(new ns6(ov6Var2, (byte) 6));
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 9:
                ArrayList arrayList = ((ov6) ((wu4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 10:
                ArrayList arrayList2 = ((ov6) ((iq) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                nr7.e().k(301, new Object[0]);
                return;
            case 11:
                ((c17) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 12:
                c17 c17Var = (c17) this.b;
                cl8 cl8Var = (cl8) this.c;
                u17 u17Var = c17Var.h;
                c17Var.t = cl8Var;
                pr6 pr6Var = new pr6(c17Var, cl8Var);
                cl8Var.y(pr6Var);
                c17Var.u = pr6Var;
                try {
                    u17Var.l.p(0, cl8Var);
                } catch (RemoteException e3) {
                    ald.d("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((k07) u17Var.p.b).a.setActive(true);
                l74 U2 = cl8Var.U();
                afa R0 = cl8Var.R0();
                qk8 Q0 = cl8Var.Q0();
                qk8 Q02 = cl8Var.Q0();
                ck8 i7 = cl8Var.i();
                int x0 = cl8Var.x0();
                boolean F02 = cl8Var.F0();
                klc B = cl8Var.B();
                cxb T0 = cl8Var.T0();
                if (cl8Var.m0(18)) {
                    rw6Var = cl8Var.g0();
                } else {
                    rw6Var = rw6.M;
                }
                rw6 rw6Var2 = rw6Var;
                if (cl8Var.m0(22)) {
                    f3 = cl8Var.D();
                }
                float f5 = f3;
                if (cl8Var.m0(21)) {
                    a00Var = cl8Var.F();
                } else {
                    a00Var = a00.i;
                }
                a00 a00Var2 = a00Var;
                if (cl8Var.m0(28)) {
                    t53Var = cl8Var.h0();
                } else {
                    t53Var = t53.d;
                }
                t53 t53Var2 = t53Var;
                cg3 H2 = cl8Var.H();
                if (cl8Var.m0(23)) {
                    i2 = cl8Var.l();
                } else {
                    i2 = 0;
                }
                if (cl8Var.m0(23) && cl8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = cl8Var.s();
                int v0 = cl8Var.v0();
                int h = cl8Var.h();
                boolean g = cl8Var.g();
                boolean f6 = cl8Var.f();
                rw6 U0 = cl8Var.U0();
                long O0 = cl8Var.O0();
                long X = cl8Var.X();
                long x = cl8Var.x();
                if (cl8Var.m0(30)) {
                    i7cVar = cl8Var.f0();
                } else {
                    i7cVar = i7c.b;
                }
                c17Var.s = new yk8(U2, 0, R0, Q0, Q02, 0, i7, x0, F02, B, T0, 0, rw6Var2, f5, 1.0f, a00Var2, 0, t53Var2, H2, i2, z, s, 1, v0, h, g, f6, U0, O0, X, x, i7cVar, cl8Var.G0());
                c17Var.f(cl8Var.q());
                return;
            case 13:
                dr5 dr5Var = (dr5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    dfaVar = (dfa) dr5Var.a;
                    x1f.l(dfaVar, "SessionResult must not be null");
                } catch (InterruptedException e4) {
                    e = e4;
                    ald.g("MediaSessionLegacyStub", "Custom command failed", e);
                    dfaVar = new dfa(-1);
                } catch (CancellationException e5) {
                    ald.g("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    dfaVar = new dfa(1);
                } catch (ExecutionException e6) {
                    e = e6;
                    ald.g("MediaSessionLegacyStub", "Custom command failed", e);
                    dfaVar = new dfa(-1);
                }
                resultReceiver.send(dfaVar.a, dfaVar.b);
                return;
            case 14:
                ((ru2) this.b).accept((d37) this.c);
                return;
            case 15:
                l7 l7Var = (l7) this.c;
                ((b02) this.b).r0(true);
                l7Var.requestFocus();
                gl.d3(new ew5(l7Var, (byte) 3));
                return;
            case 16:
                j47 j47Var = (j47) this.b;
                x37 x37Var = (x37) this.c;
                int i8 = j47Var.k;
                e eVar = j47Var.g;
                TLRPC.TL_chatInviteImporter importer = x37Var.getImporter();
                j47Var.r = importer;
                LongSparseArray longSparseArray = j47Var.d;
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
                        if (j47Var.s == null) {
                            i47 i47Var = new i47(j47Var, eVar.getParentActivity(), (tb9) x37Var.getParent(), eVar.getResourceProvider(), j47Var.a);
                            j47Var.s = i47Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = j47Var.r;
                            ne0 avatarImageView = x37Var.getAvatarImageView();
                            TextView textView = i47Var.e;
                            wx8 wx8Var = i47Var.h;
                            i47Var.r = tL_chatInviteImporter;
                            i47Var.w = avatarImageView;
                            TLRPC.User X1 = fg7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            jq5 m = jq5.m(i8, 0, X1);
                            jq5 m2 = jq5.m(i8, 1, X1);
                            if (fg7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                fg7.s1(i8).o3(0, X1, false);
                            }
                            wx8Var.setParentAvatarImage(avatarImageView);
                            wx8Var.M(tL_chatInviteImporter.user_id, true);
                            wx8Var.H(null, m, m2, true);
                            i47Var.d.setText(ogc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            i47Var.E.requestLayout();
                            j47Var.s.setOnDismissListener(new o1(j47Var, (byte) 27));
                            j47Var.s.show();
                            return;
                        }
                        return;
                    }
                    j47Var.b = true;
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
                a87 a87Var3 = (a87) this.b;
                a87Var3.n = (TLRPC.Document) this.c;
                nr7.f(a87Var3.K1).k(117, a87Var3);
                return;
            case 18:
                ja7 ja7Var = (ja7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (ja7Var.getParentActivity() != null) {
                    Toast.makeText(ja7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 19:
                fg7 fg7Var = (fg7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = fg7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    gl.d3(new pk6(fg7Var, c2, tL_updateMessageID, (byte) 17));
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
                ql4 ql4Var = (ql4) this.c;
                if (ql4Var != null) {
                    ql4Var.run();
                }
                fg7Var4.getNotificationCenter().k(2, 2);
                fg7Var4.getNotificationCenter().k(40, new Object[0]);
                return;
            default:
                ((fg7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                return;
        }
    }

    public tq6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
