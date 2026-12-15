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
public final class qo6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public qo6(g47 g47Var, d37 d37Var, Runnable runnable) {
        this.a = (byte) 15;
        this.b = g47Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        sg7 sg7Var;
        long U;
        long S;
        float f;
        float N;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i;
        vz6 vz6Var;
        y00 y00Var;
        i73 i73Var;
        int i2;
        boolean z;
        pcc pccVar;
        pja pjaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((ro6) this.b).b0((de) this.c);
                return;
            case 1:
                yq6 yq6Var = (yq6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                yq6Var.d0 = false;
                if (tL_error == null) {
                    qq6 m0 = yq6Var.m0();
                    yq6Var.k0.clear();
                    yq6Var.o0(m0);
                    return;
                }
                return;
            case 2:
                yq6 yq6Var2 = ((pq6) this.b).a;
                qq6 m02 = yq6Var2.m0();
                yq6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) ((TLObject) this.c));
                TLRPC.ChatFull chatFull = yq6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    yq6Var2.getMessagesStorage().A1(yq6Var2.d.invitesCount, yq6Var2.n);
                }
                yq6Var2.o0(m02);
                return;
            case 3:
                zs6 zs6Var = (zs6) this.b;
                if (!((boolean[]) this.c)[0] && (sg7Var = zs6Var.R) != null) {
                    sg7Var.run();
                }
                zs6Var.R = null;
                return;
            case 4:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                    int i5 = mediaController.l0 + 1;
                    mediaController.l0 = i5;
                    xpc xpcVar = mediaController.k0;
                    if (xpcVar != null) {
                        xpcVar.l0();
                    }
                    xpc xpcVar2 = new xpc(false, false);
                    mediaController.k0 = xpcVar2;
                    xpcVar2.K = new qd(mediaController, i5, (byte) 10);
                    xpcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    xpc xpcVar3 = mediaController.k0;
                    if (xpcVar3 != null) {
                        xpcVar3.l0();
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
                ((MediaController) this.b).P((db7) this.c, true);
                return;
            case 7:
                z03 z03Var = (z03) this.b;
                db7 db7Var = (db7) this.c;
                MediaController mediaController2 = (MediaController) z03Var.c;
                xpc xpcVar4 = mediaController2.j0;
                if ((xpcVar4 != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        xpc xpcVar5 = mediaController2.F0;
                        if (xpcVar5 != null) {
                            U = xpcVar5.U();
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
                            U = xpcVar4.U();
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
                        db7Var.j0 = (int) (U / 1000);
                        db7Var.b0 = f2;
                        db7Var.i0 = (int) (S / 1000);
                        db7Var.e0 = S;
                        db7Var.f0 = U;
                        db7Var.g0 = N;
                        if (f2 >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) z03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new iu6(str, f2, (byte) 0));
                            }
                        }
                        uv7.f(db7Var.K1).k(151, Integer.valueOf(db7Var.f1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        return;
                    }
                }
                return;
            case 8:
                ru6 ru6Var = (ru6) this.b;
                db7 db7Var2 = (db7) this.c;
                TLRPC.Document F0 = db7Var2.F0();
                TLRPC.Document document = db7Var2.g3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    ru6Var.d.put(xf4.s(null, F0), db7Var2);
                    xf4 H = xf4.H(ru6Var.a.a);
                    if (!db7.V5(db7Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, db7Var2, 3, i3);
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
                mx6 mx6Var = (mx6) this.c;
                if (!zArr[0]) {
                    mx6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 11:
                sy6 sy6Var = (sy6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = sy6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        sy6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        bm.f3(new vv6(sy6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    cg4.g(th, true);
                    return;
                }
            case 12:
                sy6 sy6Var2 = (sy6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    sy6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    sy6Var2.getMessagesStorage().b.beginTransaction();
                    sy6Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = sy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, db7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    sy6Var2.getMessagesStorage().b.commitTransaction();
                    bm.f3(new rv6(sy6Var2, (byte) 6));
                    return;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            case 13:
                ArrayList arrayList = ((sy6) ((yw4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 14:
                ArrayList arrayList2 = ((sy6) ((jr) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                uv7.e().k(303, new Object[0]);
                return;
            case 15:
                ((g47) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 16:
                g47 g47Var = (g47) this.b;
                lp8 lp8Var = (lp8) this.c;
                x47 x47Var = g47Var.h;
                g47Var.t = lp8Var;
                su6 su6Var = new su6(g47Var, lp8Var);
                lp8Var.y(su6Var);
                g47Var.u = su6Var;
                try {
                    x47Var.l.p(0, lp8Var);
                } catch (RemoteException e4) {
                    nqd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((n37) x47Var.p.b).a.setActive(true);
                d94 U2 = lp8Var.U();
                lja R0 = lp8Var.R0();
                zo8 Q0 = lp8Var.Q0();
                zo8 Q02 = lp8Var.Q0();
                lo8 e5 = lp8Var.e();
                int x0 = lp8Var.x0();
                boolean F02 = lp8Var.F0();
                uqc B = lp8Var.B();
                l2c T0 = lp8Var.T0();
                if (lp8Var.m0(18)) {
                    vz6Var = lp8Var.g0();
                } else {
                    vz6Var = vz6.M;
                }
                vz6 vz6Var2 = vz6Var;
                if (lp8Var.m0(22)) {
                    f3 = lp8Var.D();
                }
                float f5 = f3;
                if (lp8Var.m0(21)) {
                    y00Var = lp8Var.F();
                } else {
                    y00Var = y00.i;
                }
                y00 y00Var2 = y00Var;
                if (lp8Var.m0(28)) {
                    i73Var = lp8Var.h0();
                } else {
                    i73Var = i73.d;
                }
                i73 i73Var2 = i73Var;
                rh3 H2 = lp8Var.H();
                if (lp8Var.m0(23)) {
                    i2 = lp8Var.i();
                } else {
                    i2 = 0;
                }
                if (lp8Var.m0(23) && lp8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = lp8Var.s();
                int v0 = lp8Var.v0();
                int h = lp8Var.h();
                boolean k = lp8Var.k();
                boolean d = lp8Var.d();
                vz6 U0 = lp8Var.U0();
                long O0 = lp8Var.O0();
                long X = lp8Var.X();
                long x = lp8Var.x();
                if (lp8Var.m0(30)) {
                    pccVar = lp8Var.f0();
                } else {
                    pccVar = pcc.b;
                }
                g47Var.s = new hp8(U2, 0, R0, Q0, Q02, 0, e5, x0, F02, B, T0, 0, vz6Var2, f5, 1.0f, y00Var2, 0, i73Var2, H2, i2, z, s, 1, v0, h, k, d, U0, O0, X, x, pccVar, lp8Var.G0());
                g47Var.f(lp8Var.q());
                return;
            case 17:
                pu5 pu5Var = (pu5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    pjaVar = (pja) pu5Var.a;
                    o7f.l(pjaVar, "SessionResult must not be null");
                } catch (InterruptedException e6) {
                    e = e6;
                    nqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    pjaVar = new pja(-1);
                } catch (CancellationException e7) {
                    nqd.g("MediaSessionLegacyStub", "Custom command cancelled", e7);
                    pjaVar = new pja(1);
                } catch (ExecutionException e8) {
                    e = e8;
                    nqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    pjaVar = new pja(-1);
                }
                resultReceiver.send(pjaVar.a, pjaVar.b);
                return;
            case 18:
                ((ew2) this.b).accept((g67) this.c);
                return;
            case 19:
                n7 n7Var = (n7) this.c;
                ((u02) this.b).r0(true);
                n7Var.requestFocus();
                bm.f3(new pz5(n7Var, (byte) 3));
                return;
            case 20:
                m77 m77Var = (m77) this.b;
                a77 a77Var = (a77) this.c;
                int i8 = m77Var.k;
                e eVar = m77Var.g;
                TLRPC.TL_chatInviteImporter importer = a77Var.getImporter();
                m77Var.r = importer;
                LongSparseArray longSparseArray = m77Var.d;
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
                        if (m77Var.s == null) {
                            l77 l77Var = new l77(m77Var, eVar.getParentActivity(), (gg9) a77Var.getParent(), eVar.getResourceProvider(), m77Var.a);
                            m77Var.s = l77Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = m77Var.r;
                            mf0 avatarImageView = a77Var.getAvatarImageView();
                            TextView textView = l77Var.e;
                            n29 n29Var = l77Var.h;
                            l77Var.r = tL_chatInviteImporter;
                            l77Var.w = avatarImageView;
                            TLRPC.User X1 = oj7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            vt5 m = vt5.m(i8, 0, X1);
                            vt5 m2 = vt5.m(i8, 1, X1);
                            if (oj7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                oj7.s1(i8).o3(0, X1, false);
                            }
                            n29Var.setParentAvatarImage(avatarImageView);
                            n29Var.M(tL_chatInviteImporter.user_id, true);
                            n29Var.H(null, m, m2, true);
                            l77Var.d.setText(wlc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            l77Var.E.requestLayout();
                            m77Var.s.setOnDismissListener(new o1(m77Var, (byte) 27));
                            m77Var.s.show();
                            return;
                        }
                        return;
                    }
                    m77Var.b = true;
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
                db7 db7Var3 = (db7) this.b;
                db7Var3.n = (TLRPC.Document) this.c;
                uv7.f(db7Var3.K1).k(119, db7Var3);
                return;
            case 22:
                od7 od7Var = (od7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (od7Var.getParentActivity() != null) {
                    Toast.makeText(od7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 23:
                oj7 oj7Var = (oj7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] f22 = oj7Var.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (f22 != null) {
                    bm.f3(new wn6(oj7Var, f22, tL_updateMessageID, (byte) 20));
                    return;
                }
                return;
            case 24:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((oj7) this.b).getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 25:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((oj7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 26:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((oj7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 27:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((oj7) this.b).getNotificationCenter().k(302, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 28:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((oj7) this.b).getNotificationCenter().k(302, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            default:
                oj7 oj7Var2 = (oj7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                oj7Var2.k4(tL_channels_channelParticipant.users, false);
                oj7Var2.d4(tL_channels_channelParticipant.chats, false);
                return;
        }
    }

    public qo6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
