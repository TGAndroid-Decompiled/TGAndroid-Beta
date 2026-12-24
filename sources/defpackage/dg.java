package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getFullChat;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dg implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public dg(int i, long j, i01 i01Var, h8c h8cVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.a = (byte) 1;
        this.b = i;
        this.e = context;
        this.c = j;
        this.f = connectedbotstarref;
        this.d = i01Var;
        this.h = h8cVar;
    }

    @Override
    public final void run() {
        Integer num;
        Integer num2;
        ArrayList arrayList;
        Vector vector;
        String a0;
        int i;
        long j = 0;
        TLRPC.GroupCall groupCall = null;
        r5 = null;
        TLRPC.Chat chat = null;
        switch (this.a) {
            case 0:
                TLObject tLObject = (TLObject) this.e;
                int i2 = this.b;
                f81 f81Var = (f81) this.f;
                i01 i01Var = (i01) this.d;
                long j2 = this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.h;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pq7.v1(i2).o4(updates.users, false);
                    pq7.v1(i2).h4(updates.chats, false);
                    ArrayList y0 = pq7.y0(updates, TL_update.TL_updateGroupCall.class);
                    int size = y0.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = y0.get(i3);
                        i3++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    Utilities.d.b(new jg(i2, updates, (byte) 0));
                    if (groupCall != null && LaunchActivity.O1 != null) {
                        i01Var.dismiss();
                        eqa.B(i2).q0(cqa.a(j2, groupCall.invite_link));
                        e T = LaunchActivity.T();
                        if (T != null) {
                            if (T instanceof yx1) {
                                yx1 yx1Var = (yx1) T;
                                if (yx1Var.a() == j2 && yx1Var.k4 == 0) {
                                    return;
                                }
                            }
                            T.presentFragment(yx1.na(j2));
                            return;
                        }
                        return;
                    }
                    f81Var.setLoading(false);
                    return;
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    pq7.v1(i2).o4(groupcall.users, false);
                    pq7.v1(i2).h4(groupcall.chats, false);
                    if (LaunchActivity.O1 == null) {
                        f81Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    i01Var.dismiss();
                    d8d.g(LaunchActivity.O1, i2, tL_inputGroupCall, false, groupcall.call, null);
                    eqa.B(i2).q0(cqa.a(j2, groupcall.call.invite_link));
                    return;
                } else if (tL_error != null) {
                    j19.v(i01Var.H, null, tL_error, false);
                    return;
                } else {
                    return;
                }
            case 1:
                int i4 = this.b;
                Context context = (Context) this.e;
                long j3 = this.c;
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) this.f;
                gw0.g(i4).f(context, j3, connectedbotstarref.bot_id, new hj1(i4, j3, (i01) this.d, (h8c) this.h, context, connectedbotstarref));
                return;
            case 2:
                final oj7 oj7Var = (oj7) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                TLObject tLObject2 = (TLObject) this.e;
                long j4 = this.c;
                final int i5 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                Integer num3 = 0;
                if (tL_error2 == null && (tLObject2 instanceof Vector)) {
                    Vector vector2 = (Vector) tLObject2;
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    final ArrayList arrayList4 = new ArrayList();
                    int size2 = vector2.objects.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        long j5 = j;
                        Object obj2 = vector2.objects.get(i6);
                        if (obj2 instanceof TLRPC.TL_readParticipantDate) {
                            TLRPC.TL_readParticipantDate tL_readParticipantDate = (TLRPC.TL_readParticipantDate) obj2;
                            int i7 = tL_readParticipantDate.date;
                            num = num3;
                            long j6 = tL_readParticipantDate.user_id;
                            Long valueOf = Long.valueOf(j6);
                            if (j4 != j6) {
                                pq7.v1(i5).a2(valueOf);
                                arrayList4.add(new Pair(valueOf, Integer.valueOf(i7)));
                                arrayList2.add(valueOf);
                            }
                        } else {
                            num = num3;
                            if (obj2 instanceof Long) {
                                Long l = (Long) obj2;
                                if (j4 != l.longValue()) {
                                    if (l.longValue() > j5) {
                                        pq7.v1(i5).a2(l);
                                        num2 = num;
                                        arrayList4.add(new Pair(l, num2));
                                        arrayList2.add(l);
                                        arrayList = arrayList2;
                                        vector = vector2;
                                        i6++;
                                        vector2 = vector;
                                        arrayList2 = arrayList;
                                        j = j5;
                                        num3 = num2;
                                    } else {
                                        num2 = num;
                                        arrayList = arrayList2;
                                        vector = vector2;
                                        pq7.v1(i5).N0(Long.valueOf(-l.longValue()));
                                        arrayList4.add(new Pair(l, num2));
                                        arrayList3.add(l);
                                        i6++;
                                        vector2 = vector;
                                        arrayList2 = arrayList;
                                        j = j5;
                                        num3 = num2;
                                    }
                                }
                            }
                        }
                        num2 = num;
                        arrayList = arrayList2;
                        vector = vector2;
                        i6++;
                        vector2 = vector;
                        arrayList2 = arrayList;
                        j = j5;
                        num3 = num2;
                    }
                    if (arrayList2.isEmpty()) {
                        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                            Pair pair = (Pair) arrayList4.get(i8);
                            oj7Var.a.add((Long) pair.first);
                            oj7Var.b.add((Integer) pair.second);
                            oj7Var.c.add((TLObject) hashMap.get(pair.first));
                        }
                        oj7Var.b();
                        return;
                    } else if (hh2.T(chat2)) {
                        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
                        tLMethod_channels_getParticipants.limit = pq7.v1(i5).r4.c1.f();
                        tLMethod_channels_getParticipants.offset = 0;
                        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                        tLMethod_channels_getParticipants.channel = pq7.v1(i5).i1(chat2.id);
                        ConnectionsManager.getInstance(i5).sendRequest(tLMethod_channels_getParticipants, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (r5) {
                                    case 0:
                                        final oj7 oj7Var2 = oj7Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList5 = arrayList4;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i10 = 0;
                                                ArrayList arrayList6 = arrayList5;
                                                HashMap hashMap3 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                oj7 oj7Var3 = oj7Var2;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject4;
                                                            for (int i12 = 0; i12 < tL_channels_channelParticipants.users.size(); i12++) {
                                                                TLRPC.User user = tL_channels_channelParticipants.users.get(i12);
                                                                pq7.v1(i11).n4(user, false, false);
                                                                hashMap3.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i10 < arrayList6.size()) {
                                                                Pair pair2 = (Pair) arrayList6.get(i10);
                                                                oj7Var3.a.add((Long) pair2.first);
                                                                oj7Var3.b.add((Integer) pair2.second);
                                                                oj7Var3.c.add((TLObject) hashMap3.get(pair2.first));
                                                                i10++;
                                                            }
                                                        }
                                                        oj7Var3.b();
                                                        return;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject4;
                                                            for (int i13 = 0; i13 < tL_messages_chatFull.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_messages_chatFull.users.get(i13);
                                                                pq7.v1(i11).n4(user2, false, false);
                                                                hashMap3.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i10 < arrayList6.size()) {
                                                                Pair pair3 = (Pair) arrayList6.get(i10);
                                                                oj7Var3.a.add((Long) pair3.first);
                                                                oj7Var3.b.add((Integer) pair3.second);
                                                                oj7Var3.c.add((TLObject) hashMap3.get(pair3.first));
                                                                i10++;
                                                            }
                                                        }
                                                        oj7Var3.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final oj7 oj7Var3 = oj7Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList6 = arrayList4;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i102 = 0;
                                                ArrayList arrayList62 = arrayList6;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                oj7 oj7Var32 = oj7Var3;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject4;
                                                            for (int i12 = 0; i12 < tL_channels_channelParticipants.users.size(); i12++) {
                                                                TLRPC.User user = tL_channels_channelParticipants.users.get(i12);
                                                                pq7.v1(i11).n4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i102 < arrayList62.size()) {
                                                                Pair pair2 = (Pair) arrayList62.get(i102);
                                                                oj7Var32.a.add((Long) pair2.first);
                                                                oj7Var32.b.add((Integer) pair2.second);
                                                                oj7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        oj7Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject4;
                                                            for (int i13 = 0; i13 < tL_messages_chatFull.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_messages_chatFull.users.get(i13);
                                                                pq7.v1(i11).n4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i102 < arrayList62.size()) {
                                                                Pair pair3 = (Pair) arrayList62.get(i102);
                                                                oj7Var32.a.add((Long) pair3.first);
                                                                oj7Var32.b.add((Integer) pair3.second);
                                                                oj7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        oj7Var32.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        TLMethod_messages_getFullChat tLMethod_messages_getFullChat = new TLMethod_messages_getFullChat();
                        tLMethod_messages_getFullChat.chat_id = chat2.id;
                        ConnectionsManager.getInstance(i5).sendRequest(tLMethod_messages_getFullChat, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (r5) {
                                    case 0:
                                        final oj7 oj7Var2 = oj7Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList5 = arrayList4;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i102 = 0;
                                                ArrayList arrayList62 = arrayList5;
                                                HashMap hashMap32 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                oj7 oj7Var32 = oj7Var2;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject4;
                                                            for (int i12 = 0; i12 < tL_channels_channelParticipants.users.size(); i12++) {
                                                                TLRPC.User user = tL_channels_channelParticipants.users.get(i12);
                                                                pq7.v1(i11).n4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i102 < arrayList62.size()) {
                                                                Pair pair2 = (Pair) arrayList62.get(i102);
                                                                oj7Var32.a.add((Long) pair2.first);
                                                                oj7Var32.b.add((Integer) pair2.second);
                                                                oj7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        oj7Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject4;
                                                            for (int i13 = 0; i13 < tL_messages_chatFull.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_messages_chatFull.users.get(i13);
                                                                pq7.v1(i11).n4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i102 < arrayList62.size()) {
                                                                Pair pair3 = (Pair) arrayList62.get(i102);
                                                                oj7Var32.a.add((Long) pair3.first);
                                                                oj7Var32.b.add((Integer) pair3.second);
                                                                oj7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        oj7Var32.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final oj7 oj7Var3 = oj7Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList6 = arrayList4;
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i102 = 0;
                                                ArrayList arrayList62 = arrayList6;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                oj7 oj7Var32 = oj7Var3;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject4;
                                                            for (int i12 = 0; i12 < tL_channels_channelParticipants.users.size(); i12++) {
                                                                TLRPC.User user = tL_channels_channelParticipants.users.get(i12);
                                                                pq7.v1(i11).n4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i102 < arrayList62.size()) {
                                                                Pair pair2 = (Pair) arrayList62.get(i102);
                                                                oj7Var32.a.add((Long) pair2.first);
                                                                oj7Var32.b.add((Integer) pair2.second);
                                                                oj7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        oj7Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject4;
                                                            for (int i13 = 0; i13 < tL_messages_chatFull.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_messages_chatFull.users.get(i13);
                                                                pq7.v1(i11).n4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i102 < arrayList62.size()) {
                                                                Pair pair3 = (Pair) arrayList62.get(i102);
                                                                oj7Var32.a.add((Long) pair3.first);
                                                                oj7Var32.b.add((Integer) pair3.second);
                                                                oj7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        oj7Var32.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                oj7Var.b();
                return;
            case 3:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.f;
                long j7 = this.c;
                String str = (String) this.d;
                int i9 = this.b;
                cbb cbbVar = (cbb) this.h;
                ((Runnable) this.e).run();
                if (j7 != 0) {
                    a0 = xo6.a0(null, null, 2131749518, str, km3.r(i9, j7));
                } else {
                    a0 = xo6.a0(null, null, 2131749519, str);
                }
                z98.x(tL_starGiftUnique, a0, cbbVar);
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.f;
                String str2 = (String) this.h;
                int i10 = this.b;
                long j8 = this.c;
                ((tab) this.e).run();
                if (((Boolean) this.d).booleanValue()) {
                    i = 2131749376;
                } else {
                    i = 2131749377;
                }
                z98.x(tL_starGiftUnique2, xo6.a0(null, null, i, str2), null);
                String str3 = tL_starGiftUnique2.slug;
                if (!TextUtils.isEmpty(str3)) {
                    cn.h3(new az1(i10, 0, j8, str3, true), z98.b[0]);
                    return;
                }
                return;
            case 5:
                ((ea9) this.f).c((TLObject) this.e, (et7) this.d, this.c, this.b, (ArrayList) this.h);
                return;
            case 6:
                ((wka) this.e).m((ArrayList) this.f, Integer.valueOf(this.b), Long.valueOf(this.c), (ArrayList) this.d, (ArrayList) this.h);
                return;
            default:
                fi7 fi7Var = (fi7) this.e;
                TLRPC.Message message = (TLRPC.Message) this.f;
                String str4 = (String) this.d;
                int[] iArr = (int[]) this.h;
                int i11 = this.b;
                long j9 = this.c;
                HashMap hashMap2 = rnc.R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(rnc.v(fi7Var)));
                }
                message.voiceTranscription = str4;
                if (iArr.length <= 0) {
                    iArr = null;
                }
                message.voiceTranscriptionWords = iArr;
                message.voiceTranscriptionLocal = true;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionOpen = true;
                message.voiceTranscriptionId = 0L;
                rnc.u(fi7Var);
                et7 a02 = et7.a0(i11);
                a02.a.b(new m10(a02, fi7Var.i1(), j9, message, str4, (byte) 6));
                j38 f = j38.f(i11);
                Boolean bool = Boolean.TRUE;
                f.k(118, fi7Var, null, null, bool, bool);
                int[] iArr2 = message.voiceTranscriptionWords;
                TLRPC.Message message2 = fi7Var.k;
                if (!TextUtils.isEmpty(str4) && message2 != null && !message2.transcribed && TextUtils.isEmpty(message2.message) && !fi7Var.r1 && fi7.d5(fi7Var.k)) {
                    int i12 = fi7Var.K1;
                    pq7 v1 = pq7.v1(i12);
                    TLRPC.Peer peer = message2.peer_id;
                    if (peer != null) {
                        long j10 = peer.channel_id;
                        if (j10 != 0) {
                            chat = v1.N0(Long.valueOf(j10));
                        }
                    }
                    if (fi7Var.u(chat)) {
                        TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                        tLMethod_messages_editMessage.peer = v1.m1(fi7.E0(fi7Var.k));
                        tLMethod_messages_editMessage.id = fi7Var.i1();
                        tLMethod_messages_editMessage.message = str4;
                        tLMethod_messages_editMessage.transcribed = true;
                        if (iArr2 != null && iArr2.length >= 4) {
                            tLMethod_messages_editMessage.transcription_timestamps = new ArrayList<>();
                            for (int i13 = 0; i13 + 3 < iArr2.length; i13 += 4) {
                                TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = new TLRPC.TL_transcriptionTimestamp();
                                tL_transcriptionTimestamp.offset = iArr2[i13];
                                tL_transcriptionTimestamp.time_ms = iArr2[i13 + 2];
                                tLMethod_messages_editMessage.transcription_timestamps.add(tL_transcriptionTimestamp);
                            }
                        }
                        if (g41.a) {
                            tk4.b("saving local transcription of msg_id=" + tLMethod_messages_editMessage.id + " on the server");
                        }
                        ConnectionsManager.getInstance(i12).sendRequest(tLMethod_messages_editMessage, new f4b(v1, tLMethod_messages_editMessage, (byte) 22));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public dg(oj7 oj7Var, TLRPC.TL_error tL_error, TLObject tLObject, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 2;
        this.f = oj7Var;
        this.h = tL_error;
        this.e = tLObject;
        this.c = j;
        this.b = i;
        this.d = chat;
    }

    public dg(ea9 ea9Var, TLObject tLObject, et7 et7Var, long j, int i, ArrayList arrayList) {
        this.a = (byte) 5;
        this.f = ea9Var;
        this.e = tLObject;
        this.d = et7Var;
        this.c = j;
        this.b = i;
        this.h = arrayList;
    }

    public dg(wka wkaVar, ArrayList arrayList, int i, long j, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.e = wkaVar;
        this.f = arrayList;
        this.b = i;
        this.c = j;
        this.d = arrayList2;
        this.h = arrayList3;
    }

    public dg(Object obj, TLObject tLObject, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.e = obj;
        this.f = tLObject;
        this.d = obj2;
        this.h = serializable;
        this.b = i;
        this.c = j;
    }

    public dg(Runnable runnable, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, String str, int i, cbb cbbVar) {
        this.a = (byte) 3;
        this.e = runnable;
        this.f = tL_starGiftUnique;
        this.c = j;
        this.d = str;
        this.b = i;
        this.h = cbbVar;
    }

    public dg(TLObject tLObject, int i, f81 f81Var, i01 i01Var, long j, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.e = tLObject;
        this.b = i;
        this.f = f81Var;
        this.d = i01Var;
        this.c = j;
        this.h = tL_error;
    }
}
