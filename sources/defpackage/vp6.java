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
public final class vp6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public vp6(d07 d07Var, cz6 cz6Var, Runnable runnable) {
        this.a = (byte) 12;
        this.b = d07Var;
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
        tv6 tv6Var;
        nz nzVar;
        y43 y43Var;
        int i2;
        boolean z;
        d6c d6cVar;
        zda zdaVar;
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
                    jjc jjcVar = mediaController.k0;
                    if (jjcVar != null) {
                        jjcVar.l0();
                    }
                    jjc jjcVar2 = new jjc(false, false);
                    mediaController.k0 = jjcVar2;
                    jjcVar2.K = new ed(mediaController, i5, (byte) 10);
                    jjcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    jjc jjcVar3 = mediaController.k0;
                    if (jjcVar3 != null) {
                        jjcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                zc4.H(((k5) this.b).a).Y((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                ((MediaController) this.b).U((a77) this.c, true);
                return;
            case 3:
                ((MediaController) ((l04) this.b).b).y1.add((ByteBuffer) this.c);
                return;
            case 4:
                ty2 ty2Var = (ty2) this.b;
                a77 a77Var = (a77) this.c;
                MediaController mediaController2 = (MediaController) ty2Var.c;
                jjc jjcVar4 = mediaController2.j0;
                if ((jjcVar4 != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        jjc jjcVar5 = mediaController2.F0;
                        if (jjcVar5 != null) {
                            U = jjcVar5.U();
                            S = ((MediaController) ty2Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = (float) U;
                                f2 = ((float) ((MediaController) ty2Var.c).F0.N()) / f4;
                                f = ((float) S) / f4;
                                if (f >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = jjcVar4.U();
                            S = ((MediaController) ty2Var.c).j0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float N = ((float) ((MediaController) ty2Var.c).j0.N()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) ty2Var.c).u0 == 0.0f) {
                                f2 = N;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) ty2Var.c;
                        a77Var.j0 = (int) (U / 1000);
                        a77Var.b0 = f;
                        a77Var.i0 = (int) (S / 1000);
                        a77Var.e0 = S;
                        a77Var.f0 = U;
                        a77Var.g0 = f2;
                        if (f >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) ty2Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new iq6(str, f, (byte) 0));
                            }
                        }
                        lq7.f(a77Var.K1).k(149, Integer.valueOf(a77Var.e1()), Float.valueOf(f));
                        return;
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                        return;
                    }
                }
                return;
            case 5:
                qq6 qq6Var = (qq6) this.b;
                a77 a77Var2 = (a77) this.c;
                TLRPC.Document F0 = a77Var2.F0();
                TLRPC.Document document = a77Var2.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    qq6Var.d.put(zc4.s(null, F0), a77Var2);
                    zc4 H = zc4.H(qq6Var.a.a);
                    if (!a77.Q5(a77Var2.k)) {
                        i3 = 0;
                    }
                    H.Y(F0, a77Var2, 3, i3);
                    return;
                }
                return;
            case 6:
                Runnable runnable = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable != null) {
                    hl.d3(runnable);
                    return;
                }
                return;
            case 7:
                boolean[] zArr = (boolean[]) this.b;
                kt6 kt6Var = (kt6) this.c;
                if (!zArr[0]) {
                    kt6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 8:
                qu6 qu6Var = (qu6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = qu6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        qu6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        hl.d3(new tr6(qu6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ed4.g(th, true);
                    return;
                }
            case 9:
                qu6 qu6Var2 = (qu6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    qu6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    qu6Var2.getMessagesStorage().b.beginTransaction();
                    qu6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = qu6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, a77.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    qu6Var2.getMessagesStorage().b.commitTransaction();
                    hl.d3(new pr6(qu6Var2, (byte) 6));
                    return;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                    return;
                }
            case 10:
                ArrayList arrayList = ((qu6) ((zt4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 11:
                ArrayList arrayList2 = ((qu6) ((jq) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                lq7.e().k(301, new Object[0]);
                return;
            case 12:
                ((d07) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 13:
                d07 d07Var = (d07) this.b;
                yj8 yj8Var = (yj8) this.c;
                v07 v07Var = d07Var.h;
                d07Var.t = yj8Var;
                rq6 rq6Var = new rq6(d07Var, yj8Var);
                yj8Var.y(rq6Var);
                d07Var.u = rq6Var;
                try {
                    v07Var.l.p(0, yj8Var);
                } catch (RemoteException e4) {
                    xjd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((lz6) v07Var.p.b).a.setActive(true);
                p64 U2 = yj8Var.U();
                wda R0 = yj8Var.R0();
                mj8 Q0 = yj8Var.Q0();
                mj8 Q02 = yj8Var.Q0();
                yi8 f5 = yj8Var.f();
                int x0 = yj8Var.x0();
                boolean F02 = yj8Var.F0();
                fkc B = yj8Var.B();
                xvb T0 = yj8Var.T0();
                if (yj8Var.m0(18)) {
                    tv6Var = yj8Var.g0();
                } else {
                    tv6Var = tv6.M;
                }
                tv6 tv6Var2 = tv6Var;
                if (yj8Var.m0(22)) {
                    f3 = yj8Var.D();
                }
                float f6 = f3;
                if (yj8Var.m0(21)) {
                    nzVar = yj8Var.F();
                } else {
                    nzVar = nz.i;
                }
                nz nzVar2 = nzVar;
                if (yj8Var.m0(28)) {
                    y43Var = yj8Var.h0();
                } else {
                    y43Var = y43.d;
                }
                y43 y43Var2 = y43Var;
                jf3 H2 = yj8Var.H();
                if (yj8Var.m0(23)) {
                    i2 = yj8Var.l();
                } else {
                    i2 = 0;
                }
                if (yj8Var.m0(23) && yj8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = yj8Var.s();
                int v0 = yj8Var.v0();
                int h = yj8Var.h();
                boolean i8 = yj8Var.i();
                boolean e5 = yj8Var.e();
                tv6 U0 = yj8Var.U0();
                long O0 = yj8Var.O0();
                long X = yj8Var.X();
                long x = yj8Var.x();
                if (yj8Var.m0(30)) {
                    d6cVar = yj8Var.f0();
                } else {
                    d6cVar = d6c.b;
                }
                d07Var.s = new uj8(U2, 0, R0, Q0, Q02, 0, f5, x0, F02, B, T0, 0, tv6Var2, f6, 1.0f, nzVar2, 0, y43Var2, H2, i2, z, s, 1, v0, h, i8, e5, U0, O0, X, x, d6cVar, yj8Var.G0());
                d07Var.f(yj8Var.q());
                return;
            case 14:
                gq5 gq5Var = (gq5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    zdaVar = (zda) gq5Var.a;
                    u0f.l(zdaVar, "SessionResult must not be null");
                } catch (InterruptedException e6) {
                    e = e6;
                    xjd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    zdaVar = new zda(-1);
                } catch (CancellationException e7) {
                    xjd.g("MediaSessionLegacyStub", "Custom command cancelled", e7);
                    zdaVar = new zda(1);
                } catch (ExecutionException e8) {
                    e = e8;
                    xjd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    zdaVar = new zda(-1);
                }
                resultReceiver.send(zdaVar.a, zdaVar.b);
                return;
            case 15:
                ((xt2) this.b).accept((e27) this.c);
                return;
            case 16:
                l7 l7Var = (l7) this.c;
                ((qz1) this.b).w0(true);
                l7Var.requestFocus();
                hl.d3(new fv5(l7Var, (byte) 3));
                return;
            case 17:
                k37 k37Var = (k37) this.b;
                y27 y27Var = (y27) this.c;
                int i9 = k37Var.k;
                e eVar = k37Var.g;
                TLRPC.TL_chatInviteImporter importer = y27Var.getImporter();
                k37Var.r = importer;
                LongSparseArray longSparseArray = k37Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().i4(user, false, false);
                    Point point = hl.q;
                    if (point.x > point.y) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (user.photo != null && !z2) {
                        if (k37Var.s == null) {
                            j37 j37Var = new j37(k37Var, eVar.getParentActivity(), (ra9) y27Var.getParent(), eVar.getResourceProvider(), k37Var.a);
                            k37Var.s = j37Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = k37Var.r;
                            de0 avatarImageView = y27Var.getAvatarImageView();
                            TextView textView = j37Var.e;
                            tw8 tw8Var = j37Var.h;
                            j37Var.r = tL_chatInviteImporter;
                            j37Var.w = avatarImageView;
                            TLRPC.User X1 = ef7.s1(i9).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            mp5 m = mp5.m(i9, 0, X1);
                            mp5 m2 = mp5.m(i9, 1, X1);
                            if (ef7.s1(i9).Y1(tL_chatInviteImporter.user_id) == null) {
                                ef7.s1(i9).o3(0, X1, false);
                            }
                            tw8Var.setParentAvatarImage(avatarImageView);
                            tw8Var.M(tL_chatInviteImporter.user_id, true);
                            tw8Var.H(null, m, m2, true);
                            j37Var.d.setText(jfc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            j37Var.E.requestLayout();
                            k37Var.s.setOnDismissListener(new o1(k37Var, (byte) 26));
                            k37Var.s.show();
                            return;
                        }
                        return;
                    }
                    k37Var.b = true;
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
                a77 a77Var3 = (a77) this.b;
                a77Var3.n = (TLRPC.Document) this.c;
                lq7.f(a77Var3.K1).k(117, a77Var3);
                return;
            case 19:
                i97 i97Var = (i97) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (i97Var.getParentActivity() != null) {
                    Toast.makeText(i97Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 20:
                ef7 ef7Var = (ef7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = ef7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    hl.d3(new ij6(ef7Var, c2, tL_updateMessageID, (byte) 18));
                    return;
                }
                return;
            case 21:
                ef7 ef7Var2 = (ef7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ef7Var2.i1.clear();
                ef7Var2.p1.clear();
                ef7Var2.j4(updates_difference.users, false);
                ef7Var2.c4(updates_difference.chats, false);
                return;
            case 22:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((ef7) this.b).getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 23:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((ef7) this.b).getNotificationCenter().k(177, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 24:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((ef7) this.b).getNotificationCenter().k(177, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 25:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((ef7) this.b).getNotificationCenter().k(300, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 26:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((ef7) this.b).getNotificationCenter().k(300, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            case 27:
                ef7 ef7Var3 = (ef7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                ef7Var3.j4(tL_channels_channelParticipant.users, false);
                ef7Var3.c4(tL_channels_channelParticipant.chats, false);
                return;
            case 28:
                ((ef7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
            default:
                ef7 ef7Var4 = (ef7) this.b;
                qm4 qm4Var = (qm4) this.c;
                if (qm4Var != null) {
                    qm4Var.run();
                }
                ef7Var4.getNotificationCenter().k(2, 2);
                ef7Var4.getNotificationCenter().k(40, new Object[0]);
                return;
        }
    }

    public vp6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
