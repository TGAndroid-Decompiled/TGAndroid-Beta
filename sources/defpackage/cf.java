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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class cf implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public cf(int i, long j, jz0 jz0Var, f6c f6cVar, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.a = (byte) 1;
        this.b = i;
        this.e = context;
        this.c = j;
        this.f = connectedbotstarref;
        this.d = jz0Var;
        this.h = f6cVar;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        String a0;
        int i;
        long j = 0;
        TLRPC.GroupCall groupCall = null;
        switch (this.a) {
            case 0:
                TLObject tLObject = (TLObject) this.e;
                int i2 = this.b;
                f71 f71Var = (f71) this.f;
                jz0 jz0Var = (jz0) this.d;
                long j2 = this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.h;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ep7.s1(i2).k4(updates.users, false);
                    ep7.s1(i2).d4(updates.chats, false);
                    ArrayList y0 = ep7.y0(updates, TL_update.TL_updateGroupCall.class);
                    int size = y0.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = y0.get(i3);
                        i3++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    Utilities.d.b(new jf(i2, updates, (byte) 0));
                    if (groupCall != null && LaunchActivity.L1 != null) {
                        jz0Var.dismiss();
                        noa.B(i2).q0(loa.a(j2, groupCall.invite_link));
                        e S = LaunchActivity.S();
                        if (S != null) {
                            if (S instanceof zw1) {
                                zw1 zw1Var = (zw1) S;
                                if (zw1Var.a() == j2 && zw1Var.j4 == 0) {
                                    return;
                                }
                            }
                            S.presentFragment(zw1.ka(j2));
                            return;
                        }
                        return;
                    }
                    f71Var.setLoading(false);
                    return;
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ep7.s1(i2).k4(groupcall.users, false);
                    ep7.s1(i2).d4(groupcall.chats, false);
                    if (LaunchActivity.L1 == null) {
                        f71Var.setLoading(false);
                        return;
                    }
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    jz0Var.dismiss();
                    u5d.g(LaunchActivity.L1, i2, tL_inputGroupCall, false, groupcall.call, null);
                    noa.B(i2).q0(loa.a(j2, groupcall.call.invite_link));
                    return;
                } else if (tL_error != null) {
                    wz8.v(jz0Var.H, null, tL_error, false);
                    return;
                } else {
                    return;
                }
            case 1:
                int i4 = this.b;
                Context context = (Context) this.e;
                long j3 = this.c;
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) this.f;
                hv0.g(i4).f(context, j3, connectedbotstarref.bot_id, new ji1(i4, j3, (jz0) this.d, (f6c) this.h, context, connectedbotstarref));
                return;
            case 2:
                final di7 di7Var = (di7) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                TLObject tLObject2 = (TLObject) this.e;
                long j4 = this.c;
                final int i5 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                if (tL_error2 == null && (tLObject2 instanceof Vector)) {
                    Vector vector = (Vector) tLObject2;
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    final ArrayList arrayList5 = new ArrayList();
                    int size2 = vector.objects.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        long j5 = j;
                        Object obj2 = vector.objects.get(i6);
                        if (obj2 instanceof TLRPC.TL_readParticipantDate) {
                            TLRPC.TL_readParticipantDate tL_readParticipantDate = (TLRPC.TL_readParticipantDate) obj2;
                            int i7 = tL_readParticipantDate.date;
                            arrayList = arrayList4;
                            long j6 = tL_readParticipantDate.user_id;
                            Long valueOf = Long.valueOf(j6);
                            if (j4 != j6) {
                                ep7.s1(i5).X1(valueOf);
                                arrayList5.add(new Pair(valueOf, Integer.valueOf(i7)));
                                arrayList3.add(valueOf);
                            }
                        } else {
                            arrayList = arrayList4;
                            if (obj2 instanceof Long) {
                                Long l = (Long) obj2;
                                if (j4 != l.longValue()) {
                                    if (l.longValue() > j5) {
                                        ep7.s1(i5).X1(l);
                                        arrayList5.add(new Pair(l, 0));
                                        arrayList3.add(l);
                                    } else {
                                        ep7.s1(i5).M0(Long.valueOf(-l.longValue()));
                                        arrayList5.add(new Pair(l, 0));
                                        arrayList2 = arrayList;
                                        arrayList2.add(l);
                                        i6++;
                                        arrayList4 = arrayList2;
                                        j = j5;
                                    }
                                }
                            }
                        }
                        arrayList2 = arrayList;
                        i6++;
                        arrayList4 = arrayList2;
                        j = j5;
                    }
                    if (arrayList3.isEmpty()) {
                        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                            Pair pair = (Pair) arrayList5.get(i8);
                            di7Var.a.add((Long) pair.first);
                            di7Var.b.add((Integer) pair.second);
                            di7Var.c.add((TLObject) hashMap.get(pair.first));
                        }
                        di7Var.b();
                        return;
                    } else if (dg2.T(chat)) {
                        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
                        tL_channels_getParticipants.limit = ep7.s1(i5).q4.X0.f();
                        tL_channels_getParticipants.offset = 0;
                        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                        tL_channels_getParticipants.channel = ep7.s1(i5).h1(chat.id);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_channels_getParticipants, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (r5) {
                                    case 0:
                                        final di7 di7Var2 = di7Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList6 = arrayList5;
                                        cm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i10 = 0;
                                                ArrayList arrayList7 = arrayList6;
                                                HashMap hashMap3 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                di7 di7Var3 = di7Var2;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject4;
                                                            for (int i12 = 0; i12 < tL_channels_channelParticipants.users.size(); i12++) {
                                                                TLRPC.User user = tL_channels_channelParticipants.users.get(i12);
                                                                ep7.s1(i11).j4(user, false, false);
                                                                hashMap3.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i10 < arrayList7.size()) {
                                                                Pair pair2 = (Pair) arrayList7.get(i10);
                                                                di7Var3.a.add((Long) pair2.first);
                                                                di7Var3.b.add((Integer) pair2.second);
                                                                di7Var3.c.add((TLObject) hashMap3.get(pair2.first));
                                                                i10++;
                                                            }
                                                        }
                                                        di7Var3.b();
                                                        return;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject4;
                                                            for (int i13 = 0; i13 < tL_messages_chatFull.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_messages_chatFull.users.get(i13);
                                                                ep7.s1(i11).j4(user2, false, false);
                                                                hashMap3.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i10 < arrayList7.size()) {
                                                                Pair pair3 = (Pair) arrayList7.get(i10);
                                                                di7Var3.a.add((Long) pair3.first);
                                                                di7Var3.b.add((Integer) pair3.second);
                                                                di7Var3.c.add((TLObject) hashMap3.get(pair3.first));
                                                                i10++;
                                                            }
                                                        }
                                                        di7Var3.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final di7 di7Var3 = di7Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList7 = arrayList5;
                                        cm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i102 = 0;
                                                ArrayList arrayList72 = arrayList7;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                di7 di7Var32 = di7Var3;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject4;
                                                            for (int i12 = 0; i12 < tL_channels_channelParticipants.users.size(); i12++) {
                                                                TLRPC.User user = tL_channels_channelParticipants.users.get(i12);
                                                                ep7.s1(i11).j4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i102 < arrayList72.size()) {
                                                                Pair pair2 = (Pair) arrayList72.get(i102);
                                                                di7Var32.a.add((Long) pair2.first);
                                                                di7Var32.b.add((Integer) pair2.second);
                                                                di7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        di7Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject4;
                                                            for (int i13 = 0; i13 < tL_messages_chatFull.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_messages_chatFull.users.get(i13);
                                                                ep7.s1(i11).j4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i102 < arrayList72.size()) {
                                                                Pair pair3 = (Pair) arrayList72.get(i102);
                                                                di7Var32.a.add((Long) pair3.first);
                                                                di7Var32.b.add((Integer) pair3.second);
                                                                di7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        di7Var32.b();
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
                        TLRPC.TL_messages_getFullChat tL_messages_getFullChat = new TLRPC.TL_messages_getFullChat();
                        tL_messages_getFullChat.chat_id = chat.id;
                        ConnectionsManager.getInstance(i5).sendRequest(tL_messages_getFullChat, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (r5) {
                                    case 0:
                                        final di7 di7Var2 = di7Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList6 = arrayList5;
                                        cm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i102 = 0;
                                                ArrayList arrayList72 = arrayList6;
                                                HashMap hashMap32 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                di7 di7Var32 = di7Var2;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject4;
                                                            for (int i12 = 0; i12 < tL_channels_channelParticipants.users.size(); i12++) {
                                                                TLRPC.User user = tL_channels_channelParticipants.users.get(i12);
                                                                ep7.s1(i11).j4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i102 < arrayList72.size()) {
                                                                Pair pair2 = (Pair) arrayList72.get(i102);
                                                                di7Var32.a.add((Long) pair2.first);
                                                                di7Var32.b.add((Integer) pair2.second);
                                                                di7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        di7Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject4;
                                                            for (int i13 = 0; i13 < tL_messages_chatFull.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_messages_chatFull.users.get(i13);
                                                                ep7.s1(i11).j4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i102 < arrayList72.size()) {
                                                                Pair pair3 = (Pair) arrayList72.get(i102);
                                                                di7Var32.a.add((Long) pair3.first);
                                                                di7Var32.b.add((Integer) pair3.second);
                                                                di7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        di7Var32.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final di7 di7Var3 = di7Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList7 = arrayList5;
                                        cm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i102 = 0;
                                                ArrayList arrayList72 = arrayList7;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                di7 di7Var32 = di7Var3;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject4;
                                                            for (int i12 = 0; i12 < tL_channels_channelParticipants.users.size(); i12++) {
                                                                TLRPC.User user = tL_channels_channelParticipants.users.get(i12);
                                                                ep7.s1(i11).j4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i102 < arrayList72.size()) {
                                                                Pair pair2 = (Pair) arrayList72.get(i102);
                                                                di7Var32.a.add((Long) pair2.first);
                                                                di7Var32.b.add((Integer) pair2.second);
                                                                di7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        di7Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject4;
                                                            for (int i13 = 0; i13 < tL_messages_chatFull.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_messages_chatFull.users.get(i13);
                                                                ep7.s1(i11).j4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i102 < arrayList72.size()) {
                                                                Pair pair3 = (Pair) arrayList72.get(i102);
                                                                di7Var32.a.add((Long) pair3.first);
                                                                di7Var32.b.add((Integer) pair3.second);
                                                                di7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        di7Var32.b();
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
                di7Var.b();
                return;
            case 3:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.f;
                long j7 = this.c;
                String str = (String) this.d;
                int i9 = this.b;
                h9b h9bVar = (h9b) this.h;
                ((Runnable) this.e).run();
                if (j7 != 0) {
                    a0 = on6.a0(null, null, 2131749564, str, gl3.r(i9, j7));
                } else {
                    a0 = on6.a0(null, null, 2131749565, str);
                }
                j88.x(tL_starGiftUnique, a0, h9bVar);
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.f;
                String str2 = (String) this.h;
                int i10 = this.b;
                long j8 = this.c;
                ((u8b) this.e).run();
                if (((Boolean) this.d).booleanValue()) {
                    i = 2131749422;
                } else {
                    i = 2131749423;
                }
                j88.x(tL_starGiftUnique2, on6.a0(null, null, i, str2), null);
                String str3 = tL_starGiftUnique2.slug;
                if (!TextUtils.isEmpty(str3)) {
                    cm.g3(new vx1(i10, 0, j8, str3, true), j88.b[0]);
                    return;
                }
                return;
            case 5:
                ((t89) this.f).c((TLObject) this.e, (sr7) this.d, this.c, this.b, (ArrayList) this.h);
                return;
            case 6:
                ((uva) this.e).k((ArrayList) this.f, Integer.valueOf(this.b), Long.valueOf(this.c), (ArrayList) this.d, (ArrayList) this.h);
                return;
            default:
                ug7 ug7Var = (ug7) this.e;
                TLRPC.Message message = (TLRPC.Message) this.f;
                String str4 = (String) this.d;
                int[] iArr = (int[]) this.h;
                int i11 = this.b;
                long j9 = this.c;
                HashMap hashMap2 = nlc.Q;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(nlc.v(ug7Var)));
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
                nlc.u(ug7Var);
                sr7 a02 = sr7.a0(i11);
                a02.a.b(new m00(a02, ug7Var.f1(), j9, message, str4, (byte) 6));
                v18 f = v18.f(i11);
                Boolean bool = Boolean.TRUE;
                f.k(118, ug7Var, null, null, bool, bool);
                return;
        }
    }

    public cf(di7 di7Var, TLRPC.TL_error tL_error, TLObject tLObject, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 2;
        this.f = di7Var;
        this.h = tL_error;
        this.e = tLObject;
        this.c = j;
        this.b = i;
        this.d = chat;
    }

    public cf(t89 t89Var, TLObject tLObject, sr7 sr7Var, long j, int i, ArrayList arrayList) {
        this.a = (byte) 5;
        this.f = t89Var;
        this.e = tLObject;
        this.d = sr7Var;
        this.c = j;
        this.b = i;
        this.h = arrayList;
    }

    public cf(uva uvaVar, ArrayList arrayList, int i, long j, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.e = uvaVar;
        this.f = arrayList;
        this.b = i;
        this.c = j;
        this.d = arrayList2;
        this.h = arrayList3;
    }

    public cf(Object obj, TLObject tLObject, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.e = obj;
        this.f = tLObject;
        this.d = obj2;
        this.h = serializable;
        this.b = i;
        this.c = j;
    }

    public cf(Runnable runnable, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, String str, int i, h9b h9bVar) {
        this.a = (byte) 3;
        this.e = runnable;
        this.f = tL_starGiftUnique;
        this.c = j;
        this.d = str;
        this.b = i;
        this.h = h9bVar;
    }

    public cf(TLObject tLObject, int i, f71 f71Var, jz0 jz0Var, long j, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.e = tLObject;
        this.b = i;
        this.f = f71Var;
        this.d = jz0Var;
        this.c = j;
        this.h = tL_error;
    }
}
