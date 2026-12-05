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
public final class kq6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public kq6(g27 g27Var, f17 f17Var, Runnable runnable) {
        this.a = (byte) 13;
        this.b = g27Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        re7 re7Var;
        long U;
        long S;
        float f;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i;
        vx6 vx6Var;
        o00 o00Var;
        m63 m63Var;
        int i2;
        boolean z;
        r9c r9cVar;
        aha ahaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                pq6 pq6Var = (pq6) this.b;
                if (!((boolean[]) this.c)[0] && (re7Var = pq6Var.R) != null) {
                    re7Var.run();
                }
                pq6Var.R = null;
                return;
            case 1:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i5 = mediaController.l0 + 1;
                    mediaController.l0 = i5;
                    bnc bncVar = mediaController.k0;
                    if (bncVar != null) {
                        bncVar.l0();
                    }
                    bnc bncVar2 = new bnc(false, false);
                    mediaController.k0 = bncVar2;
                    bncVar2.K = new md(mediaController, i5, (byte) 10);
                    bncVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    bnc bncVar3 = mediaController.k0;
                    if (bncVar3 != null) {
                        bncVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 2:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                ze4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 3:
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                ((MediaController) this.b).U((e97) this.c, true);
                return;
            case 4:
                ((MediaController) ((hw3) this.b).b).y1.add((ByteBuffer) this.c);
                return;
            case 5:
                f03 f03Var = (f03) this.b;
                e97 e97Var = (e97) this.c;
                MediaController mediaController2 = (MediaController) f03Var.c;
                bnc bncVar4 = mediaController2.j0;
                if ((bncVar4 != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        bnc bncVar5 = mediaController2.F0;
                        if (bncVar5 != null) {
                            U = bncVar5.U();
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
                            U = bncVar4.U();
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
                        MediaController mediaController3 = (MediaController) f03Var.c;
                        e97Var.j0 = (int) (U / 1000);
                        e97Var.b0 = f;
                        e97Var.i0 = (int) (S / 1000);
                        e97Var.e0 = S;
                        e97Var.f0 = U;
                        e97Var.g0 = f2;
                        if (f >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) f03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new ks6(str, f, (byte) 0));
                            }
                        }
                        rt7.f(e97Var.K1).k(151, Integer.valueOf(e97Var.f1()), Float.valueOf(f));
                        return;
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                        return;
                    }
                }
                return;
            case 6:
                ss6 ss6Var = (ss6) this.b;
                e97 e97Var2 = (e97) this.c;
                TLRPC.Document F0 = e97Var2.F0();
                TLRPC.Document document = e97Var2.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    ss6Var.d.put(ze4.s(null, F0), e97Var2);
                    ze4 H = ze4.H(ss6Var.a.a);
                    if (!e97.S5(e97Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, e97Var2, 3, i3);
                    return;
                }
                return;
            case 7:
                Runnable runnable = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable != null) {
                    pl.e3(runnable);
                    return;
                }
                return;
            case 8:
                boolean[] zArr = (boolean[]) this.c;
                mv6 mv6Var = (mv6) this.b;
                if (!zArr[0]) {
                    mv6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 9:
                sw6 sw6Var = (sw6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = sw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        sw6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        pl.e3(new vt6(sw6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ef4.g(th, true);
                    return;
                }
            case 10:
                sw6 sw6Var2 = (sw6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    sw6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    sw6Var2.getMessagesStorage().b.beginTransaction();
                    sw6Var2.getMessagesStorage().o1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = sw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, e97.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    sw6Var2.getMessagesStorage().b.commitTransaction();
                    pl.e3(new rt6(sw6Var2, (byte) 6));
                    return;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
            case 11:
                ArrayList arrayList = ((sw6) ((yv4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 12:
                ArrayList arrayList2 = ((sw6) ((wq) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                rt7.e().k(303, new Object[0]);
                return;
            case 13:
                ((g27) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 14:
                g27 g27Var = (g27) this.b;
                bn8 bn8Var = (bn8) this.c;
                y27 y27Var = g27Var.h;
                g27Var.t = bn8Var;
                ts6 ts6Var = new ts6(g27Var, bn8Var);
                bn8Var.y(ts6Var);
                g27Var.u = ts6Var;
                try {
                    y27Var.l.p(0, bn8Var);
                } catch (RemoteException e4) {
                    qnd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((o17) y27Var.p.b).a.setActive(true);
                f84 U2 = bn8Var.U();
                xga R0 = bn8Var.R0();
                pm8 Q0 = bn8Var.Q0();
                pm8 Q02 = bn8Var.Q0();
                bm8 i8 = bn8Var.i();
                int x0 = bn8Var.x0();
                boolean F02 = bn8Var.F0();
                ync B = bn8Var.B();
                nzb T0 = bn8Var.T0();
                if (bn8Var.m0(18)) {
                    vx6Var = bn8Var.g0();
                } else {
                    vx6Var = vx6.M;
                }
                vx6 vx6Var2 = vx6Var;
                if (bn8Var.m0(22)) {
                    f3 = bn8Var.D();
                }
                float f5 = f3;
                if (bn8Var.m0(21)) {
                    o00Var = bn8Var.F();
                } else {
                    o00Var = o00.i;
                }
                o00 o00Var2 = o00Var;
                if (bn8Var.m0(28)) {
                    m63Var = bn8Var.h0();
                } else {
                    m63Var = m63.d;
                }
                m63 m63Var2 = m63Var;
                vg3 H2 = bn8Var.H();
                if (bn8Var.m0(23)) {
                    i2 = bn8Var.l();
                } else {
                    i2 = 0;
                }
                if (bn8Var.m0(23) && bn8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = bn8Var.s();
                int v0 = bn8Var.v0();
                int h = bn8Var.h();
                boolean g = bn8Var.g();
                boolean f6 = bn8Var.f();
                vx6 U0 = bn8Var.U0();
                long O0 = bn8Var.O0();
                long X = bn8Var.X();
                long x = bn8Var.x();
                if (bn8Var.m0(30)) {
                    r9cVar = bn8Var.f0();
                } else {
                    r9cVar = r9c.b;
                }
                g27Var.s = new xm8(U2, 0, R0, Q0, Q02, 0, i8, x0, F02, B, T0, 0, vx6Var2, f5, 1.0f, o00Var2, 0, m63Var2, H2, i2, z, s, 1, v0, h, g, f6, U0, O0, X, x, r9cVar, bn8Var.G0());
                g27Var.f(bn8Var.q());
                return;
            case 15:
                fs5 fs5Var = (fs5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    ahaVar = (aha) fs5Var.a;
                    q4f.l(ahaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    qnd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    ahaVar = new aha(-1);
                } catch (CancellationException e6) {
                    qnd.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    ahaVar = new aha(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    qnd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    ahaVar = new aha(-1);
                }
                resultReceiver.send(ahaVar.a, ahaVar.b);
                return;
            case 16:
                ((kv2) this.b).accept((h47) this.c);
                return;
            case 17:
                m7 m7Var = (m7) this.c;
                ((o02) this.b).r0(true);
                m7Var.requestFocus();
                pl.e3(new hx5(m7Var, (byte) 3));
                return;
            case 18:
                n57 n57Var = (n57) this.b;
                b57 b57Var = (b57) this.c;
                int i9 = n57Var.k;
                e eVar = n57Var.g;
                TLRPC.TL_chatInviteImporter importer = b57Var.getImporter();
                n57Var.r = importer;
                LongSparseArray longSparseArray = n57Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = pl.q;
                    if (point.x > point.y) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (user.photo != null && !z2) {
                        if (n57Var.s == null) {
                            m57 m57Var = new m57(n57Var, eVar.getParentActivity(), (td9) b57Var.getParent(), eVar.getResourceProvider(), n57Var.a);
                            n57Var.s = m57Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = n57Var.r;
                            bf0 avatarImageView = b57Var.getAvatarImageView();
                            TextView textView = m57Var.e;
                            wz8 wz8Var = m57Var.h;
                            m57Var.r = tL_chatInviteImporter;
                            m57Var.w = avatarImageView;
                            TLRPC.User X1 = kh7.s1(i9).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            lr5 m = lr5.m(i9, 0, X1);
                            lr5 m2 = lr5.m(i9, 1, X1);
                            if (kh7.s1(i9).Y1(tL_chatInviteImporter.user_id) == null) {
                                kh7.s1(i9).o3(0, X1, false);
                            }
                            wz8Var.setParentAvatarImage(avatarImageView);
                            wz8Var.M(tL_chatInviteImporter.user_id, true);
                            wz8Var.H(null, m, m2, true);
                            m57Var.d.setText(bjc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            m57Var.E.requestLayout();
                            n57Var.s.setOnDismissListener(new o1(n57Var, (byte) 27));
                            n57Var.s.show();
                            return;
                        }
                        return;
                    }
                    n57Var.b = true;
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
                e97 e97Var3 = (e97) this.b;
                e97Var3.n = (TLRPC.Document) this.c;
                rt7.f(e97Var3.K1).k(119, e97Var3);
                return;
            case 20:
                nb7 nb7Var = (nb7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (nb7Var.getParentActivity() != null) {
                    Toast.makeText(nb7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 21:
                kh7 kh7Var = (kh7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] d2 = kh7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    pl.e3(new ll6(kh7Var, d2, tL_updateMessageID, (byte) 18));
                    return;
                }
                return;
            case 22:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((kh7) this.b).getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 23:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((kh7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 24:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((kh7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 25:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((kh7) this.b).getNotificationCenter().k(302, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 26:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((kh7) this.b).getNotificationCenter().k(302, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            case 27:
                kh7 kh7Var2 = (kh7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                kh7Var2.k1.clear();
                kh7Var2.r1.clear();
                kh7Var2.k4(updates_difference.users, false);
                kh7Var2.d4(updates_difference.chats, false);
                return;
            case 28:
                kh7 kh7Var3 = (kh7) this.b;
                kh7Var3.getClass();
                kh7Var3.J0(((TL_update.TL_updateChannel) this.c).channel_id, 1, 0L, null);
                return;
            default:
                ((kh7) this.b).getNotificationCenter().k(78, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
        }
    }

    public kq6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public kq6(boolean[] zArr, mv6 mv6Var) {
        this.a = (byte) 8;
        this.c = zArr;
        this.b = mv6Var;
    }
}
