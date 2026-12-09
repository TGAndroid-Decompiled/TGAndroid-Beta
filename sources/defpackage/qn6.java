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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class qn6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public qn6(q37 q37Var, p27 p27Var, Runnable runnable) {
        this.a = (byte) 16;
        this.b = q37Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        bg7 bg7Var;
        long U;
        long S;
        float f;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i;
        gz6 gz6Var;
        y00 y00Var;
        w63 w63Var;
        int i2;
        boolean z;
        rac racVar;
        gia giaVar;
        boolean z2;
        float f3 = 1.0f;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((rn6) this.b).a0((de) this.c);
                return;
            case 1:
                aq6 aq6Var = (aq6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                aq6Var.d0 = false;
                if (tL_error == null) {
                    sp6 l0 = aq6Var.l0();
                    aq6Var.k0.clear();
                    aq6Var.n0(l0);
                    return;
                }
                return;
            case 2:
                aq6 aq6Var2 = ((rp6) this.b).a;
                sp6 l02 = aq6Var2.l0();
                aq6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) ((TLObject) this.c));
                TLRPC.ChatFull chatFull = aq6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    aq6Var2.getMessagesStorage().y1(aq6Var2.d.invitesCount, aq6Var2.n);
                }
                aq6Var2.n0(l02);
                return;
            case 3:
                as6 as6Var = (as6) this.b;
                if (!((boolean[]) this.c)[0] && (bg7Var = as6Var.R) != null) {
                    bg7Var.run();
                }
                as6Var.R = null;
                return;
            case 4:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i5 = mediaController.l0 + 1;
                    mediaController.l0 = i5;
                    doc docVar = mediaController.k0;
                    if (docVar != null) {
                        docVar.l0();
                    }
                    doc docVar2 = new doc(false, false);
                    mediaController.k0 = docVar2;
                    docVar2.K = new qd(mediaController, i5, (byte) 10);
                    docVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    doc docVar3 = mediaController.k0;
                    if (docVar3 != null) {
                        docVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 5:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                hf4.H(((k5) this.b).a).Z((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 6:
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                ((MediaController) this.b).U((pa7) this.c, true);
                return;
            case 7:
                ((MediaController) ((qw3) this.b).b).y1.add((ByteBuffer) this.c);
                return;
            case 8:
                p03 p03Var = (p03) this.b;
                pa7 pa7Var = (pa7) this.c;
                MediaController mediaController2 = (MediaController) p03Var.c;
                doc docVar4 = mediaController2.j0;
                if ((docVar4 != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        doc docVar5 = mediaController2.F0;
                        if (docVar5 != null) {
                            U = docVar5.U();
                            S = ((MediaController) p03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = (float) U;
                                f2 = ((float) ((MediaController) p03Var.c).F0.N()) / f4;
                                f = ((float) S) / f4;
                                if (f >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = docVar4.U();
                            S = ((MediaController) p03Var.c).j0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            float N = ((float) ((MediaController) p03Var.c).j0.N()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) p03Var.c).u0 == 0.0f) {
                                f2 = N;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) p03Var.c;
                        pa7Var.j0 = (int) (U / 1000);
                        pa7Var.b0 = f;
                        pa7Var.i0 = (int) (S / 1000);
                        pa7Var.e0 = S;
                        pa7Var.f0 = U;
                        pa7Var.g0 = f2;
                        if (f >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) p03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new vt6(str, f, (byte) 0));
                            }
                        }
                        dv7.f(pa7Var.K1).k(151, Integer.valueOf(pa7Var.f1()), Float.valueOf(f));
                        return;
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                        return;
                    }
                }
                return;
            case 9:
                du6 du6Var = (du6) this.b;
                pa7 pa7Var2 = (pa7) this.c;
                TLRPC.Document F0 = pa7Var2.F0();
                TLRPC.Document document = pa7Var2.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    du6Var.d.put(hf4.s(null, F0), pa7Var2);
                    hf4 H = hf4.H(du6Var.a.a);
                    if (!pa7.S5(pa7Var2.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, pa7Var2, 3, i3);
                    return;
                }
                return;
            case 10:
                Runnable runnable = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable != null) {
                    bm.f3(runnable);
                    return;
                }
                return;
            case 11:
                boolean[] zArr = (boolean[]) this.b;
                xw6 xw6Var = (xw6) this.c;
                if (!zArr[0]) {
                    xw6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 12:
                dy6 dy6Var = (dy6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = dy6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        dy6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        bm.f3(new gv6(dy6Var, tL_messages_stickerSet, (byte) 0));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    mf4.g(th, true);
                    return;
                }
            case 13:
                dy6 dy6Var2 = (dy6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    dy6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    dy6Var2.getMessagesStorage().b.beginTransaction();
                    dy6Var2.getMessagesStorage().o1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = dy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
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
                            executeFast.bindLong(1, pa7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    dy6Var2.getMessagesStorage().b.commitTransaction();
                    bm.f3(new cv6(dy6Var2, (byte) 6));
                    return;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
            case 14:
                ArrayList arrayList = ((dy6) ((iw4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 15:
                ArrayList arrayList2 = ((dy6) ((ir) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                dv7.e().k(303, new Object[0]);
                return;
            case 16:
                ((q37) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 17:
                q37 q37Var = (q37) this.b;
                po8 po8Var = (po8) this.c;
                i47 i47Var = q37Var.h;
                q37Var.t = po8Var;
                eu6 eu6Var = new eu6(q37Var, po8Var);
                po8Var.y(eu6Var);
                q37Var.u = eu6Var;
                try {
                    i47Var.l.p(0, po8Var);
                } catch (RemoteException e4) {
                    ood.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((y27) i47Var.p.b).a.setActive(true);
                n84 U2 = po8Var.U();
                dia R0 = po8Var.R0();
                do8 Q0 = po8Var.Q0();
                do8 Q02 = po8Var.Q0();
                pn8 j = po8Var.j();
                int x0 = po8Var.x0();
                boolean F02 = po8Var.F0();
                zoc B = po8Var.B();
                o0c T0 = po8Var.T0();
                if (po8Var.m0(18)) {
                    gz6Var = po8Var.g0();
                } else {
                    gz6Var = gz6.M;
                }
                gz6 gz6Var2 = gz6Var;
                if (po8Var.m0(22)) {
                    f3 = po8Var.D();
                }
                float f5 = f3;
                if (po8Var.m0(21)) {
                    y00Var = po8Var.F();
                } else {
                    y00Var = y00.i;
                }
                y00 y00Var2 = y00Var;
                if (po8Var.m0(28)) {
                    w63Var = po8Var.h0();
                } else {
                    w63Var = w63.d;
                }
                w63 w63Var2 = w63Var;
                gh3 H2 = po8Var.H();
                if (po8Var.m0(23)) {
                    i2 = po8Var.l();
                } else {
                    i2 = 0;
                }
                if (po8Var.m0(23) && po8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = po8Var.s();
                int v0 = po8Var.v0();
                int h = po8Var.h();
                boolean g = po8Var.g();
                boolean e5 = po8Var.e();
                gz6 U0 = po8Var.U0();
                long O0 = po8Var.O0();
                long X = po8Var.X();
                long x = po8Var.x();
                if (po8Var.m0(30)) {
                    racVar = po8Var.f0();
                } else {
                    racVar = rac.b;
                }
                q37Var.s = new lo8(U2, 0, R0, Q0, Q02, 0, j, x0, F02, B, T0, 0, gz6Var2, f5, 1.0f, y00Var2, 0, w63Var2, H2, i2, z, s, 1, v0, h, g, e5, U0, O0, X, x, racVar, po8Var.G0());
                q37Var.f(po8Var.q());
                return;
            case 18:
                qt5 qt5Var = (qt5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    giaVar = (gia) qt5Var.a;
                    p5f.l(giaVar, "SessionResult must not be null");
                } catch (InterruptedException e6) {
                    e = e6;
                    ood.g("MediaSessionLegacyStub", "Custom command failed", e);
                    giaVar = new gia(-1);
                } catch (CancellationException e7) {
                    ood.g("MediaSessionLegacyStub", "Custom command cancelled", e7);
                    giaVar = new gia(1);
                } catch (ExecutionException e8) {
                    e = e8;
                    ood.g("MediaSessionLegacyStub", "Custom command failed", e);
                    giaVar = new gia(-1);
                }
                resultReceiver.send(giaVar.a, giaVar.b);
                return;
            case 19:
                ((uv2) this.b).accept((r57) this.c);
                return;
            case 20:
                n7 n7Var = (n7) this.c;
                ((x02) this.b).r0(true);
                n7Var.requestFocus();
                bm.f3(new qy5(n7Var, (byte) 3));
                return;
            case 21:
                x67 x67Var = (x67) this.b;
                l67 l67Var = (l67) this.c;
                int i8 = x67Var.k;
                e eVar = x67Var.g;
                TLRPC.TL_chatInviteImporter importer = l67Var.getImporter();
                x67Var.r = importer;
                LongSparseArray longSparseArray = x67Var.d;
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
                        if (x67Var.s == null) {
                            w67 w67Var = new w67(x67Var, eVar.getParentActivity(), (hf9) l67Var.getParent(), eVar.getResourceProvider(), x67Var.a);
                            x67Var.s = w67Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = x67Var.r;
                            lf0 avatarImageView = l67Var.getAvatarImageView();
                            TextView textView = w67Var.e;
                            p19 p19Var = w67Var.h;
                            w67Var.r = tL_chatInviteImporter;
                            w67Var.w = avatarImageView;
                            TLRPC.User X1 = xi7.s1(i8).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            ws5 m = ws5.m(i8, 0, X1);
                            ws5 m2 = ws5.m(i8, 1, X1);
                            if (xi7.s1(i8).Y1(tL_chatInviteImporter.user_id) == null) {
                                xi7.s1(i8).o3(0, X1, false);
                            }
                            p19Var.setParentAvatarImage(avatarImageView);
                            p19Var.M(tL_chatInviteImporter.user_id, true);
                            p19Var.H(null, m, m2, true);
                            w67Var.d.setText(bkc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            w67Var.E.requestLayout();
                            x67Var.s.setOnDismissListener(new o1(x67Var, (byte) 27));
                            x67Var.s.show();
                            return;
                        }
                        return;
                    }
                    x67Var.b = true;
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
                pa7 pa7Var3 = (pa7) this.b;
                pa7Var3.n = (TLRPC.Document) this.c;
                dv7.f(pa7Var3.K1).k(119, pa7Var3);
                return;
            case 23:
                zc7 zc7Var = (zc7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (zc7Var.getParentActivity() != null) {
                    Toast.makeText(zc7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 24:
                xi7 xi7Var = (xi7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] d2 = xi7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    bm.f3(new fn6(xi7Var, d2, tL_updateMessageID, (byte) 18));
                    return;
                }
                return;
            case 25:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((xi7) this.b).getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 26:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((xi7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 27:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((xi7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 28:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((xi7) this.b).getNotificationCenter().k(302, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            default:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((xi7) this.b).getNotificationCenter().k(302, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
        }
    }

    public qn6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
