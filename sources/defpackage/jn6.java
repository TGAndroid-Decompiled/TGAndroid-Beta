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
import com.google.android.gms.tasks.CancellationTokenSource;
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
public final class jn6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public jn6(e37 e37Var, d27 d27Var, Runnable runnable) {
        this.a = (byte) 16;
        this.b = e37Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        pf7 pf7Var;
        long U;
        long S;
        float f;
        float N;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i;
        uy6 uy6Var;
        x00 x00Var;
        u63 u63Var;
        int i2;
        boolean z;
        lac lacVar;
        yha yhaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                mn6 mn6Var = (mn6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (mn6Var.o()) {
                    ce ceVar = new ce(3, null, mn6Var.getContext());
                    ceVar.setOnCancelListener(new lt0(cancellationTokenSource, (byte) 12));
                    ceVar.show();
                    mn6Var.c0 = ceVar;
                    return;
                }
                return;
            case 1:
                ((qn6) this.b).b0((ce) this.c);
                return;
            case 2:
                zp6 zp6Var = (zp6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                zp6Var.d0 = false;
                if (tL_error == null) {
                    rp6 m0 = zp6Var.m0();
                    zp6Var.k0.clear();
                    zp6Var.o0(m0);
                    return;
                }
                return;
            case 3:
                zp6 zp6Var2 = ((qp6) this.b).a;
                rp6 m02 = zp6Var2.m0();
                zp6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) ((TLObject) this.c));
                TLRPC.ChatFull chatFull = zp6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    zp6Var2.getMessagesStorage().y1(zp6Var2.d.invitesCount, zp6Var2.n);
                }
                zp6Var2.o0(m02);
                return;
            case 4:
                zr6 zr6Var = (zr6) this.b;
                if (!((boolean[]) this.c)[0] && (pf7Var = zr6Var.R) != null) {
                    pf7Var.run();
                }
                zr6Var.R = null;
                return;
            case 5:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                try {
                    int i5 = mediaController.l0 + 1;
                    mediaController.l0 = i5;
                    tnc tncVar = mediaController.k0;
                    if (tncVar != null) {
                        tncVar.l0();
                    }
                    tnc tncVar2 = new tnc(false, false);
                    mediaController.k0 = tncVar2;
                    tncVar2.K = new pd(mediaController, i5, (byte) 10);
                    tncVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    tnc tncVar3 = mediaController.k0;
                    if (tncVar3 != null) {
                        tncVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 6:
                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                gf4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 7:
                ConcurrentHashMap concurrentHashMap3 = MediaController.J1;
                ((MediaController) this.b).Q((ca7) this.c, true);
                return;
            case 8:
                m03 m03Var = (m03) this.b;
                ca7 ca7Var = (ca7) this.c;
                MediaController mediaController2 = (MediaController) m03Var.c;
                tnc tncVar4 = mediaController2.j0;
                if ((tncVar4 != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        tnc tncVar5 = mediaController2.F0;
                        if (tncVar5 != null) {
                            U = tncVar5.U();
                            S = ((MediaController) m03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = (float) U;
                                N = ((float) ((MediaController) m03Var.c).F0.N()) / f4;
                                f2 = ((float) S) / f4;
                                if (f2 >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = tncVar4.U();
                            S = ((MediaController) m03Var.c).j0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            N = ((float) ((MediaController) m03Var.c).j0.N()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) m03Var.c).u0 == 0.0f) {
                                f2 = f;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) m03Var.c;
                        ca7Var.j0 = (int) (U / 1000);
                        ca7Var.b0 = f2;
                        ca7Var.i0 = (int) (S / 1000);
                        ca7Var.e0 = S;
                        ca7Var.f0 = U;
                        ca7Var.g0 = N;
                        if (f2 >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) m03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new it6(str, f2, (byte) 0));
                            }
                        }
                        ru7.f(ca7Var.K1).k(151, Integer.valueOf(ca7Var.f1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                        return;
                    }
                }
                return;
            case 9:
                rt6 rt6Var = (rt6) this.b;
                ca7 ca7Var2 = (ca7) this.c;
                TLRPC.Document F0 = ca7Var2.F0();
                TLRPC.Document document = ca7Var2.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    rt6Var.d.put(gf4.s(null, F0), ca7Var2);
                    gf4 H = gf4.H(rt6Var.a.a);
                    if (!ca7.T5(ca7Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, ca7Var2, 3, i3);
                    return;
                }
                return;
            case 10:
                Runnable runnable = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable != null) {
                    am.f3(runnable);
                    return;
                }
                return;
            case 11:
                boolean[] zArr = (boolean[]) this.b;
                lw6 lw6Var = (lw6) this.c;
                if (!zArr[0]) {
                    lw6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 12:
                rx6 rx6Var = (rx6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = rx6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        rx6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        am.f3(new uu6(rx6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    lf4.g(th, true);
                    return;
                }
            case 13:
                rx6 rx6Var2 = (rx6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    rx6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    rx6Var2.getMessagesStorage().b.beginTransaction();
                    rx6Var2.getMessagesStorage().o1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = rx6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, ca7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    rx6Var2.getMessagesStorage().b.commitTransaction();
                    am.f3(new qu6(rx6Var2, (byte) 6));
                    return;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
            case 14:
                ArrayList arrayList = ((rx6) ((gw4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 15:
                ArrayList arrayList2 = ((rx6) ((ir) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                ru7.e().k(303, new Object[0]);
                return;
            case 16:
                ((e37) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 17:
                e37 e37Var = (e37) this.b;
                fo8 fo8Var = (fo8) this.c;
                w37 w37Var = e37Var.h;
                e37Var.t = fo8Var;
                st6 st6Var = new st6(e37Var, fo8Var);
                fo8Var.y(st6Var);
                e37Var.u = st6Var;
                try {
                    w37Var.l.p(0, fo8Var);
                } catch (RemoteException e4) {
                    hod.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((m27) w37Var.p.b).a.setActive(true);
                m84 U2 = fo8Var.U();
                vha R0 = fo8Var.R0();
                tn8 Q0 = fo8Var.Q0();
                tn8 Q02 = fo8Var.Q0();
                fn8 j = fo8Var.j();
                int x0 = fo8Var.x0();
                boolean F02 = fo8Var.F0();
                poc B = fo8Var.B();
                j0c T0 = fo8Var.T0();
                if (fo8Var.m0(18)) {
                    uy6Var = fo8Var.g0();
                } else {
                    uy6Var = uy6.M;
                }
                uy6 uy6Var2 = uy6Var;
                if (fo8Var.m0(22)) {
                    f3 = fo8Var.D();
                }
                float f5 = f3;
                if (fo8Var.m0(21)) {
                    x00Var = fo8Var.F();
                } else {
                    x00Var = x00.i;
                }
                x00 x00Var2 = x00Var;
                if (fo8Var.m0(28)) {
                    u63Var = fo8Var.h0();
                } else {
                    u63Var = u63.d;
                }
                u63 u63Var2 = u63Var;
                fh3 H2 = fo8Var.H();
                if (fo8Var.m0(23)) {
                    i2 = fo8Var.l();
                } else {
                    i2 = 0;
                }
                if (fo8Var.m0(23) && fo8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = fo8Var.s();
                int v0 = fo8Var.v0();
                int h = fo8Var.h();
                boolean f6 = fo8Var.f();
                boolean g = fo8Var.g();
                uy6 U0 = fo8Var.U0();
                long O0 = fo8Var.O0();
                long X = fo8Var.X();
                long x = fo8Var.x();
                if (fo8Var.m0(30)) {
                    lacVar = fo8Var.f0();
                } else {
                    lacVar = lac.b;
                }
                e37Var.s = new bo8(U2, 0, R0, Q0, Q02, 0, j, x0, F02, B, T0, 0, uy6Var2, f5, 1.0f, x00Var2, 0, u63Var2, H2, i2, z, s, 1, v0, h, f6, g, U0, O0, X, x, lacVar, fo8Var.G0());
                e37Var.f(fo8Var.q());
                return;
            case 18:
                pt5 pt5Var = (pt5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    yhaVar = (yha) pt5Var.a;
                    g5f.l(yhaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    hod.g("MediaSessionLegacyStub", "Custom command failed", e);
                    yhaVar = new yha(-1);
                } catch (CancellationException e6) {
                    hod.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    yhaVar = new yha(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    hod.g("MediaSessionLegacyStub", "Custom command failed", e);
                    yhaVar = new yha(-1);
                }
                resultReceiver.send(yhaVar.a, yhaVar.b);
                return;
            case 19:
                ((sv2) this.b).accept((f57) this.c);
                return;
            case 20:
                n7 n7Var = (n7) this.c;
                ((u02) this.b).r0(true);
                n7Var.requestFocus();
                am.f3(new oy5(n7Var, (byte) 3));
                return;
            case 21:
                l67 l67Var = (l67) this.b;
                z57 z57Var = (z57) this.c;
                int i8 = l67Var.k;
                e eVar = l67Var.g;
                TLRPC.TL_chatInviteImporter importer = z57Var.getImporter();
                l67Var.r = importer;
                LongSparseArray longSparseArray = l67Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = am.q;
                    if (point.x > point.y) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (user.photo != null && !z2) {
                        if (l67Var.s == null) {
                            k67 k67Var = new k67(l67Var, eVar.getParentActivity(), (ye9) z57Var.getParent(), eVar.getResourceProvider(), l67Var.a);
                            l67Var.s = k67Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = l67Var.r;
                            lf0 avatarImageView = z57Var.getAvatarImageView();
                            TextView textView = k67Var.e;
                            e19 e19Var = k67Var.h;
                            k67Var.r = tL_chatInviteImporter;
                            k67Var.w = avatarImageView;
                            TLRPC.User X1 = li7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            vs5 m = vs5.m(i8, 0, X1);
                            vs5 m2 = vs5.m(i8, 1, X1);
                            if (li7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                li7.s1(i8).o3(0, X1, false);
                            }
                            e19Var.setParentAvatarImage(avatarImageView);
                            e19Var.M(tL_chatInviteImporter.user_id, true);
                            e19Var.H(null, m, m2, true);
                            k67Var.d.setText(rjc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            k67Var.E.requestLayout();
                            l67Var.s.setOnDismissListener(new o1(l67Var, (byte) 27));
                            l67Var.s.show();
                            return;
                        }
                        return;
                    }
                    l67Var.b = true;
                    eVar.dismissCurrentDialog();
                    Bundle bundle = new Bundle();
                    ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                    bundle.putLong("user_id", user.id);
                    bundle.putBoolean("removeFragmentOnChatOpen", false);
                    eVar.presentFragment(profileActivity);
                    return;
                }
                return;
            case 22:
                ca7 ca7Var3 = (ca7) this.b;
                ca7Var3.n = (TLRPC.Document) this.c;
                ru7.f(ca7Var3.K1).k(119, ca7Var3);
                return;
            case 23:
                nc7 nc7Var = (nc7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (nc7Var.getParentActivity() != null) {
                    Toast.makeText(nc7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 24:
                li7 li7Var = (li7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] d2 = li7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    am.f3(new vm6(li7Var, d2, tL_updateMessageID, (byte) 20));
                    return;
                }
                return;
            case 25:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((li7) this.b).getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 26:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((li7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 27:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((li7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 28:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((li7) this.b).getNotificationCenter().k(302, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            default:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((li7) this.b).getNotificationCenter().k(302, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
        }
    }

    public jn6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
