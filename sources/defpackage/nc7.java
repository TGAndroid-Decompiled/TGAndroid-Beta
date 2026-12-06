package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
public final class nc7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final int d;
    public final Object e;

    public nc7(gk7 gk7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = gk7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc7.a():void");
    }

    private final void b() {
        TLRPC.Chat Q;
        TLRPC.User j0;
        vea veaVar = (vea) this.b;
        byte[] bArr = (byte[]) this.e;
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        sb.append(j);
        sb.append("_");
        int i = this.d;
        sb.append(i);
        sb.append("_");
        sb.append(Utilities.f(bArr));
        sb.append("_0");
        String sb2 = sb.toString();
        veaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = veaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (ai3.D(j)) {
            if (veaVar.getMessagesController().X1(Long.valueOf(j)) == null && (j0 = veaVar.getMessagesStorage().j0(j)) != null) {
                veaVar.getMessagesController().j4(j0, true, false);
            }
        } else {
            long j2 = -j;
            if (veaVar.getMessagesController().M0(Long.valueOf(j2)) == null && (Q = veaVar.getMessagesStorage().Q(j2)) != null) {
                veaVar.getMessagesController().b4(Q, true);
            }
        }
        TLRPC.TL_messages_getBotCallbackAnswer tL_messages_getBotCallbackAnswer = new TLRPC.TL_messages_getBotCallbackAnswer();
        tL_messages_getBotCallbackAnswer.peer = veaVar.getMessagesController().j1(j);
        tL_messages_getBotCallbackAnswer.msg_id = i;
        tL_messages_getBotCallbackAnswer.game = false;
        if (bArr != null) {
            tL_messages_getBotCallbackAnswer.flags |= 1;
            tL_messages_getBotCallbackAnswer.data = bArr;
        }
        veaVar.getConnectionsManager().sendRequest(tL_messages_getBotCallbackAnswer, new ju8(veaVar, sb2, list, (byte) 11), 2);
        veaVar.getMessagesController().r3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        vrb vrbVar = (vrb) this.b;
        gk7 gk7Var = (gk7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = gk7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, uic.h(i).n);
                    byteBufferValue.reuse();
                    if (k97.L3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        k97 k97Var = new k97(i, TLdeserialize, false, true);
                        arrayList.add(k97Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), k97Var.z1(true), k97Var.x1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            if4.g(e, true);
        }
        ul.e3(new a00(vrbVar, i, j, arrayList, arrayList2, (byte) 14));
    }

    @Override
    public final void run() {
        Object obj;
        int i;
        long[] jArr;
        Object obj2;
        final long j;
        final long j2;
        long j3;
        uq0 uq0Var;
        int i2;
        Object obj3;
        long[] jArr2;
        Object obj4;
        long j4;
        long j5;
        long j6;
        uq0 uq0Var2;
        int i3;
        zq0 zq0Var;
        SQLitePreparedStatement executeFast;
        SQLiteCursor queryFinalized;
        TLRPC.Chat chat;
        NativeByteBuffer byteBufferValue;
        boolean isEmpty;
        SQLiteDatabase sQLiteDatabase;
        SQLitePreparedStatement sQLitePreparedStatement = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r9 = null;
        r9 = null;
        r9 = null;
        r9 = null;
        SQLiteCursor sQLiteCursor = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        long j7 = this.c;
        int i4 = this.d;
        boolean z = false;
        int i5 = 0;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (sQLitePreparedStatement) {
            case 0:
                TLRPC.TL_sendMessageTextDraftAction tL_sendMessageTextDraftAction = (TLRPC.TL_sendMessageTextDraftAction) obj5;
                final zq0 b = zq0.b(((qh7) obj6).currentAccount);
                mhd mhdVar = b.a;
                long j8 = tL_sendMessageTextDraftAction.random_id;
                TLRPC.TL_textWithEntities tL_textWithEntities = tL_sendMessageTextDraftAction.text;
                boolean z2 = tL_sendMessageTextDraftAction.can_stop;
                boolean z3 = tL_sendMessageTextDraftAction.keep_on_stop;
                StringBuilder sb = new StringBuilder("[BotForum] onDraftNewDraft ");
                long j9 = this.c;
                sb.append(j9);
                sb.append(" ");
                int i6 = this.d;
                sb.append(i6);
                sb.append(" ");
                sb.append(j8);
                if4.b(sb.toString());
                long j10 = i6;
                LongSparseArray x = b.b.x(j9, j10);
                if (x == null) {
                    obj = null;
                } else {
                    obj = x.get(j8);
                }
                if (obj != null) {
                    if4.b("[BotForum] onDraftNewDraft ignore " + j9 + " " + i6 + " " + j8);
                    return;
                }
                LongSparseArray x2 = mhdVar.x(j9, j10);
                if (x2 != null && x2.size() > 0) {
                    long[] jArr3 = new long[x2.size()];
                    int size = x2.size();
                    i = i6;
                    for (int i7 = 0; i7 < size; i7++) {
                        jArr3[i7] = x2.keyAt(i7);
                    }
                    jArr = jArr3;
                } else {
                    i = i6;
                    jArr = null;
                }
                LongSparseArray x3 = mhdVar.x(j9, j10);
                if (x3 == null) {
                    obj2 = null;
                } else {
                    obj2 = x3.get(j8);
                }
                uq0 uq0Var3 = (uq0) obj2;
                if (uq0Var3 == null) {
                    uq0 uq0Var4 = new uq0(j8, b.getUserConfig().i());
                    j = j8;
                    mhdVar.I(j9, j10, j, uq0Var4);
                    j3 = j10;
                    j2 = j9;
                    uq0Var = uq0Var4;
                } else {
                    j = j8;
                    j2 = j9;
                    j3 = j10;
                    uq0Var = uq0Var3;
                }
                uq0Var.d = z3;
                uq0Var.c = z2;
                if (jArr != null) {
                    int length = jArr.length;
                    int i8 = 0;
                    while (i8 < length) {
                        long j11 = jArr[i8];
                        if (j11 == j) {
                            i2 = i;
                        } else {
                            Runnable runnable = ((uq0) x2.get(j11)).f;
                            if (runnable != null) {
                                ul.r(runnable);
                            }
                            int i9 = i;
                            long j12 = j2;
                            b.f(j12, i9, j11);
                            j2 = j12;
                            i2 = i9;
                        }
                        i8++;
                        i = i2;
                    }
                }
                final int i10 = i;
                Runnable runnable2 = uq0Var.f;
                if (runnable2 != null) {
                    ul.r(runnable2);
                }
                long j13 = j2;
                uq0Var.f = new Runnable() {
                    @Override
                    public final void run() {
                        switch (r7) {
                            case 0:
                                b.f(j2, i10, j);
                                return;
                            default:
                                b.f(j2, i10, j);
                                return;
                        }
                    }
                };
                uq0Var.g = tL_textWithEntities;
                int i11 = uq0Var.b;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.dialog_id = j13;
                tL_message.peer_id = b.getMessagesController().y1(j13);
                tL_message.from_id = b.getMessagesController().y1(j13);
                tL_message.local_id = i11;
                tL_message.id = i11;
                tL_message.random_id = j;
                tL_message.message = tL_textWithEntities.text;
                tL_message.entities = tL_textWithEntities.entities;
                tL_message.flags |= 128;
                tL_message.date = b.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                tL_message.flags |= 16;
                tL_messageReplyHeader.forum_topic = true;
                tL_messageReplyHeader.reply_to_top_id = i10;
                tL_messageReplyHeader.flags |= 2;
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.flags |= 512;
                k97 k97Var = new k97(b.currentAccount, tL_message, false, true);
                k97Var.Y1 = true;
                k97Var.S1 = false;
                uq0Var.h = k97Var;
                ul.f3(uq0Var.f, b.getAppGlobalConfig().D.g(timeUnit));
                b.getNotificationCenter().k(345, new wq0(j13, j3, uq0Var.h));
                return;
            case 1:
                TLRPC.TL_sendMessageRichMessageDraftAction tL_sendMessageRichMessageDraftAction = (TLRPC.TL_sendMessageRichMessageDraftAction) obj5;
                zq0 b2 = zq0.b(((qh7) obj6).currentAccount);
                mhd mhdVar2 = b2.a;
                long j14 = tL_sendMessageRichMessageDraftAction.random_id;
                TL_iv.RichMessage richMessage = tL_sendMessageRichMessageDraftAction.rich_message;
                boolean z4 = tL_sendMessageRichMessageDraftAction.can_stop;
                boolean z5 = tL_sendMessageRichMessageDraftAction.keep_on_stop;
                StringBuilder sb2 = new StringBuilder("[BotForum] onDraftNewDraft (rich_message) ");
                long j15 = this.c;
                sb2.append(j15);
                sb2.append(" ");
                int i12 = this.d;
                sb2.append(i12);
                sb2.append(" ");
                sb2.append(j14);
                if4.b(sb2.toString());
                long j16 = i12;
                LongSparseArray x4 = b2.b.x(j15, j16);
                if (x4 == null) {
                    obj3 = null;
                } else {
                    obj3 = x4.get(j14);
                }
                if (obj3 != null) {
                    if4.b("[BotForum] onDraftNewDraft (rich_message) ignore " + j15 + " " + i12 + " " + j14);
                    return;
                }
                LongSparseArray x5 = mhdVar2.x(j15, j16);
                if (x5 != null && x5.size() > 0) {
                    jArr2 = new long[x5.size()];
                    int size2 = x5.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        jArr2[i13] = x5.keyAt(i13);
                    }
                } else {
                    jArr2 = null;
                }
                LongSparseArray x6 = mhdVar2.x(j15, j16);
                if (x6 == null) {
                    obj4 = null;
                } else {
                    obj4 = x6.get(j14);
                }
                uq0 uq0Var5 = (uq0) obj4;
                if (uq0Var5 == null) {
                    uq0 uq0Var6 = new uq0(j14, b2.getUserConfig().i());
                    j4 = j15;
                    mhdVar2.I(j4, j16, j14, uq0Var6);
                    j6 = j16;
                    j5 = j14;
                    uq0Var2 = uq0Var6;
                } else {
                    j4 = j15;
                    j5 = j14;
                    j6 = j16;
                    uq0Var2 = uq0Var5;
                }
                uq0Var2.d = z5;
                uq0Var2.c = z4;
                if (jArr2 != null) {
                    int length2 = jArr2.length;
                    int i14 = 0;
                    while (i14 < length2) {
                        long j17 = jArr2[i14];
                        if (j17 == j5) {
                            i3 = i12;
                            zq0Var = b2;
                        } else {
                            Runnable runnable3 = ((uq0) x5.get(j17)).f;
                            if (runnable3 != null) {
                                ul.r(runnable3);
                            }
                            i3 = i12;
                            zq0Var = b2;
                            zq0Var.f(j4, i3, j17);
                        }
                        i14++;
                        b2 = zq0Var;
                        i12 = i3;
                    }
                }
                final int i15 = i12;
                final zq0 zq0Var2 = b2;
                Runnable runnable4 = uq0Var2.f;
                if (runnable4 != null) {
                    ul.r(runnable4);
                }
                final long j18 = j4;
                final long j19 = j5;
                uq0Var2.f = new Runnable() {
                    @Override
                    public final void run() {
                        switch (r7) {
                            case 0:
                                zq0Var2.f(j18, i15, j19);
                                return;
                            default:
                                zq0Var2.f(j18, i15, j19);
                                return;
                        }
                    }
                };
                int i16 = uq0Var2.b;
                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                tL_message2.dialog_id = j18;
                tL_message2.peer_id = zq0Var2.getMessagesController().y1(j18);
                tL_message2.from_id = zq0Var2.getMessagesController().y1(j18);
                tL_message2.local_id = i16;
                tL_message2.id = i16;
                tL_message2.random_id = j5;
                tL_message2.message = "";
                tL_message2.flags |= 8192;
                tL_message2.rich_message = richMessage;
                tL_message2.date = zq0Var2.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                tL_message2.reply_to = tL_messageReplyHeader2;
                tL_message2.flags |= 16;
                tL_messageReplyHeader2.forum_topic = true;
                tL_messageReplyHeader2.reply_to_top_id = i15;
                tL_messageReplyHeader2.flags |= 2;
                tL_message2.media = new TLRPC.TL_messageMediaEmpty();
                tL_message2.flags |= 512;
                k97 k97Var2 = new k97(zq0Var2.currentAccount, tL_message2, false, true);
                k97Var2.Y1 = true;
                k97Var2.S1 = false;
                uq0Var2.h = k97Var2;
                ul.f3(uq0Var2.f, zq0Var2.getAppGlobalConfig().D.g(timeUnit));
                zq0Var2.getNotificationCenter().k(345, new wq0(j18, j6, uq0Var2.h));
                return;
            case 2:
                o oVar = (o) obj6;
                TLObject tLObject = (TLObject) obj5;
                if (oVar.I0 != 0) {
                    oVar.I0 = 0;
                    oVar.Z(false);
                    if (tLObject != null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        qh7.s1(i4).k4(tL_contacts_resolvedPeer.users, false);
                        gk7.a0(i4).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                        if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                            oVar.N(j7, tL_contacts_resolvedPeer.users.get(0));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                h11 h11Var = (h11) obj6;
                byte[] bArr = (byte[]) obj5;
                if (!h11Var.u) {
                    h11Var.f.put(Long.valueOf(j7), new e11(i4, bArr));
                    if (j7 == h11Var.m) {
                        h11Var.m = -1L;
                    }
                    if (!h11Var.t && !h11Var.u) {
                        h11Var.t = true;
                        h11Var.c.postDelayed(new f11(h11Var, (byte) 2), 16L);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                p pVar = (p) obj6;
                long currentTimeMillis = System.currentTimeMillis();
                Float valueOf = Float.valueOf(((int[]) obj5)[0] / i4);
                if (currentTimeMillis - j7 > 250) {
                    z = true;
                }
                pVar.a(valueOf, Boolean.valueOf(z));
                return;
            case 5:
                e7d e7dVar = (e7d) obj5;
                b85 b85Var = ((a85) obj6).c;
                if (!b85Var.c(e7dVar, i4)) {
                    b85Var.d("closing stale connected websocket; attempt=" + i4);
                    e7dVar.c();
                    return;
                }
                b85Var.d("websocket connected after " + (SystemClock.elapsedRealtime() - j7) + " ms");
                y75 y75Var = b85Var.o;
                try {
                    JSONArray put = new JSONArray().put(b85Var.b);
                    StringBuilder sb3 = new StringBuilder("wallet-");
                    int i17 = b85Var.g + 1;
                    b85Var.g = i17;
                    sb3.append(i17);
                    b85Var.f = sb3.toString();
                    JSONObject put2 = new JSONObject().put("operation", "subscribe").put("id", b85Var.f).put("types", new JSONArray().put("transactions").put("account_state_change")).put("include_address_book", true).put("addresses", put).put("min_finality", "pending");
                    ul.r(y75Var);
                    ul.f3(y75Var, 30000L);
                    b85Var.g(put2.toString());
                    return;
                } catch (JSONException unused) {
                    b85Var.f("could not encode subscription");
                    return;
                }
            case 6:
                h95 h95Var = (h95) obj6;
                h95Var.getClass();
                TL_wallet.tonConnectGetPending tonconnectgetpending = new TL_wallet.tonConnectGetPending();
                long j20 = this.c;
                tonconnectgetpending.session_id = Long.valueOf(j20);
                h95Var.f.sendRequestTyped(tonconnectgetpending, new sc((byte) 0), new w85(h95Var, (n85) obj5, j20, this.d, (byte) 0));
                return;
            case 7:
                yw6 yw6Var = (yw6) obj6;
                TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) obj5;
                try {
                    if (tL_attachMenuBots != null) {
                        yw6Var.getMessagesStorage().b.executeFast("DELETE FROM attach_menu_bots").stepThis().dispose();
                        SQLitePreparedStatement executeFast2 = yw6Var.getMessagesStorage().b.executeFast("REPLACE INTO attach_menu_bots VALUES(?, ?, ?)");
                        executeFast2.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_attachMenuBots.getObjectSize());
                        tL_attachMenuBots.serializeToStream(nativeByteBuffer);
                        executeFast2.bindByteBuffer(1, nativeByteBuffer);
                        executeFast2.bindLong(2, j7);
                        executeFast2.bindInteger(3, i4);
                        executeFast2.step();
                        nativeByteBuffer.reuse();
                        executeFast2.dispose();
                    } else {
                        SQLitePreparedStatement executeFast3 = yw6Var.getMessagesStorage().b.executeFast("UPDATE attach_menu_bots SET date = ?");
                        executeFast3.requery();
                        executeFast3.bindLong(1, i4);
                        executeFast3.step();
                        executeFast3.dispose();
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 8:
                yw6 yw6Var2 = (yw6) obj6;
                if (((ArrayList) obj5) != null && j7 != 0) {
                    yw6Var2.Y[i4] = j7;
                }
                yw6Var2.c1(i4, false, false);
                return;
            case 9:
                qh7 qh7Var = (qh7) obj6;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj5;
                qh7Var.F4 = qh7Var.getConnectionsManager().getCurrentTime();
                TLRPC.Dialog dialog = qh7Var.s2;
                long j21 = this.c;
                if (dialog != null && j21 != dialog.id) {
                    qh7Var.v4();
                }
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) qh7Var.T.f(j21);
                qh7Var.s2 = dialog2;
                if (dialog2 != null) {
                    qh7Var.p2 = false;
                    qh7Var.i5(null);
                    qh7Var.getNotificationCenter().k(3, Boolean.TRUE);
                    return;
                }
                qm6 qm6Var = new qm6();
                qm6 qm6Var2 = new qm6();
                for (int i18 = 0; i18 < tL_help_promoData.users.size(); i18++) {
                    TLRPC.User user = tL_help_promoData.users.get(i18);
                    qm6Var.k(user.id, user);
                }
                for (int i19 = 0; i19 < tL_help_promoData.chats.size(); i19++) {
                    TLRPC.Chat chat2 = tL_help_promoData.chats.get(i19);
                    qm6Var2.k(chat2.id, chat2);
                }
                TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                TLRPC.Peer peer = tL_help_promoData.peer;
                if (peer == null) {
                    TLRPC.Dialog dialog3 = qh7Var.s2;
                    if (dialog3 != null) {
                        long j22 = dialog3.id;
                        if (j22 < 0) {
                            TLRPC.Chat M0 = qh7Var.M0(Long.valueOf(-j22));
                            if (se2.r0(M0) || M0.restricted) {
                                qh7Var.r4(qh7Var.s2);
                            }
                        } else {
                            qh7Var.r4(dialog3);
                        }
                        qh7Var.s2 = null;
                        qh7Var.i5(null);
                        qh7Var.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                    return;
                }
                if (peer.user_id != 0) {
                    TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                    tL_inputDialogPeer.peer = tL_inputPeerUser;
                    long j23 = tL_help_promoData.peer.user_id;
                    tL_inputPeerUser.user_id = j23;
                    TLRPC.User user2 = (TLRPC.User) qm6Var.f(j23);
                    if (user2 != null) {
                        tL_inputDialogPeer.peer.access_hash = user2.access_hash;
                    }
                } else if (peer.chat_id != 0) {
                    TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                    tL_inputDialogPeer.peer = tL_inputPeerChat;
                    long j24 = tL_help_promoData.peer.chat_id;
                    tL_inputPeerChat.chat_id = j24;
                    TLRPC.Chat chat3 = (TLRPC.Chat) qm6Var2.f(j24);
                    if (chat3 != null) {
                        tL_inputDialogPeer.peer.access_hash = chat3.access_hash;
                    }
                } else {
                    TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                    tL_inputDialogPeer.peer = tL_inputPeerChannel;
                    long j25 = tL_help_promoData.peer.channel_id;
                    tL_inputPeerChannel.channel_id = j25;
                    TLRPC.Chat chat4 = (TLRPC.Chat) qm6Var2.f(j25);
                    if (chat4 != null) {
                        tL_inputDialogPeer.peer.access_hash = chat4.access_hash;
                    }
                }
                tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                qh7Var.q2 = qh7Var.getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new ug(qh7Var, this.d, tL_help_promoData, j21, (byte) 5));
                return;
            case 10:
                ((gk7) obj6).getMessagesController().j4.D(j7, (TLRPC.TL_forumTopic) obj5, i4);
                return;
            case 11:
                gk7 gk7Var = (gk7) obj6;
                TLRPC.Message message = (TLRPC.Message) obj5;
                try {
                    try {
                        gk7Var.b.beginTransaction();
                        TLRPC.TL_message e0 = gk7Var.e0(i4, j7);
                        e0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                        e0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                        e0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                        e0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                        e0.voiceTranscriptionId = message.voiceTranscriptionId;
                        while (true) {
                            SQLiteDatabase sQLiteDatabase2 = gk7Var.b;
                            if (i5 < 2) {
                                if (i5 == 0) {
                                    executeFast = sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?");
                                } else {
                                    executeFast = sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                                }
                                try {
                                    executeFast.requery();
                                    NativeByteBuffer c = h87.c(e0);
                                    if (c != null) {
                                        executeFast.bindByteBuffer(1, c);
                                    } else {
                                        executeFast.bindNull(1);
                                    }
                                    executeFast.bindInteger(2, i4);
                                    executeFast.bindLong(3, j7);
                                    executeFast.step();
                                    executeFast.dispose();
                                    if (c != null) {
                                        c.reuse();
                                    }
                                    i5++;
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLitePreparedStatement2 = executeFast;
                                    gk7Var.p(e, true);
                                    SQLiteDatabase sQLiteDatabase3 = gk7Var.b;
                                    if (sQLiteDatabase3 != null) {
                                        sQLiteDatabase3.commitTransaction();
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                        sQLitePreparedStatement2.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    sQLitePreparedStatement4 = executeFast;
                                    SQLiteDatabase sQLiteDatabase4 = gk7Var.b;
                                    if (sQLiteDatabase4 != null) {
                                        sQLiteDatabase4.commitTransaction();
                                    }
                                    if (sQLitePreparedStatement4 != null) {
                                        sQLitePreparedStatement4.dispose();
                                    }
                                    throw th;
                                }
                            } else {
                                sQLiteDatabase2.commitTransaction();
                                SQLiteDatabase sQLiteDatabase5 = gk7Var.b;
                                if (sQLiteDatabase5 != null) {
                                    sQLiteDatabase5.commitTransaction();
                                    return;
                                }
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            case 12:
                gk7 gk7Var2 = (gk7) obj6;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj5;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase6 = gk7Var2.b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase6.queryFinalized("SELECT data FROM chats WHERE uid = " + j7, new Object[0]);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        if (queryFinalized.next() && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                            chat = TLRPC.Chat.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            byteBufferValue.reuse();
                        } else {
                            chat = null;
                        }
                        queryFinalized.dispose();
                    } catch (Exception e4) {
                        e = e4;
                        sQLiteCursor = queryFinalized;
                        sQLitePreparedStatement = 0;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLiteCursor = queryFinalized;
                        sQLitePreparedStatement = 0;
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        if (sQLitePreparedStatement != 0) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = 0;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = 0;
                }
                if (chat != null) {
                    if (chat.default_banned_rights == null || i4 >= chat.version) {
                        chat.default_banned_rights = tL_chatBannedRights;
                        chat.flags |= 262144;
                        chat.version = i4;
                        sQLitePreparedStatement = gk7Var2.b.executeFast("UPDATE chats SET data = ? WHERE uid = ?");
                        try {
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(chat.getObjectSize());
                            chat.serializeToStream(nativeByteBuffer2);
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer2);
                            sQLitePreparedStatement.bindLong(2, chat.id);
                            sQLitePreparedStatement.step();
                            nativeByteBuffer2.reuse();
                            sQLitePreparedStatement.dispose();
                        } catch (Exception e6) {
                            e = e6;
                            gk7Var2.p(e, true);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            if (sQLitePreparedStatement != 0) {
                                sQLitePreparedStatement.dispose();
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                gk7 gk7Var3 = (gk7) obj6;
                String str = (String) obj5;
                try {
                    try {
                        isEmpty = str.isEmpty();
                        sQLiteDatabase = gk7Var3.b;
                    } catch (Throwable th6) {
                        if (0 != 0) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th6;
                    }
                } catch (Exception e7) {
                    gk7Var3.p(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                if (isEmpty) {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM widget_state WHERE uid = " + j7 + " AND mid = " + i4).stepThis().dispose();
                    return;
                }
                sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO widget_state VALUES(?, ?, ?)");
                sQLitePreparedStatement3.bindLong(1, j7);
                sQLitePreparedStatement3.bindInteger(2, i4);
                sQLitePreparedStatement3.bindString(3, str);
                sQLitePreparedStatement3.step();
                sQLitePreparedStatement3.dispose();
                return;
            case 15:
                ((boolean[]) obj6)[0] = true;
                jz7.b.add(Long.valueOf(j7));
                jz7.j(j7, 60000L);
                jz7.d.put(jz7.a(i4, j7), Long.valueOf(SystemClock.elapsedRealtime() + 600000));
                jz7.c();
                z31 Q = jz7.h().Q(2131623990, 36, fg6.a0(null, null, 2131749524, (String) obj5));
                Q.u = true;
                Q.j();
                return;
            case 16:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj6).getMessagesController().O1().a(i4, j7, (ArrayList) obj5);
                return;
            case 17:
                b();
                return;
            case 18:
                ((g61) obj6).setLoading(false);
                qy0 qy0Var = ((qy0[]) obj5)[0];
                if (qy0Var != null) {
                    qy0Var.dismiss();
                }
                x4b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(gw1.ga(j7));
                    return;
                }
                return;
            case 19:
                c();
                return;
            case 20:
                tcc tccVar = (tcc) obj6;
                k97 k97Var3 = (k97) obj5;
                k97Var3.k.originalLanguage = "und";
                tccVar.getMessagesStorage().a2(j7, k97Var3.k);
                tccVar.x.remove(Integer.valueOf(i4));
                return;
            default:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (nvb) obj5, (Context) obj6);
                String M02 = fg6.M0(2131742665, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M02;
                wdVar.U = ul.T2(fg6.V(null, null, 2131742663, c.D(i4).q(j7, true)));
                f10.u(null, 2131742655, alertDialog$Builder, null);
                return;
        }
    }

    public nc7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public nc7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public nc7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public nc7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
