package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fr5 {
    public static volatile fr5[] g = new fr5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final er5 b;
    public final er5 c;
    public final er5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public fr5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new er5(i);
        this.c = new er5(i);
        this.d = new er5(i);
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("hashtag_search_history" + i, 0);
        this.e = sharedPreferences;
        int i2 = sharedPreferences.getInt("count", 0);
        arrayList.clear();
        arrayList.ensureCapacity(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            String string = sharedPreferences.getString("e_" + i3, "");
            if (!string.startsWith("#") && !string.startsWith("$")) {
                string = "#".concat(string);
            }
            arrayList.add(string);
        }
    }

    public static fr5 a(int i) {
        fr5 fr5Var;
        fr5 fr5Var2 = g[i];
        if (fr5Var2 == null) {
            synchronized (h[i]) {
                fr5Var = g[i];
                if (fr5Var == null) {
                    fr5[] fr5VarArr = g;
                    fr5 fr5Var3 = new fr5(i);
                    fr5VarArr[i] = fr5Var3;
                    fr5Var = fr5Var3;
                }
            }
            return fr5Var;
        }
        return fr5Var2;
    }

    public final er5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        ar4.i("Unknown search type");
        return null;
    }

    public final void c(String str) {
        if (str.startsWith("#") || str.startsWith("$")) {
            ArrayList arrayList = this.f;
            int indexOf = arrayList.indexOf(str);
            if (indexOf != -1) {
                if (indexOf == 0) {
                    return;
                }
                arrayList.remove(indexOf);
            }
            arrayList.add(0, str);
            if (arrayList.size() >= 100) {
                arrayList.subList(99, arrayList.size()).clear();
            }
            d();
        }
    }

    public final void d() {
        SharedPreferences.Editor edit = this.e.edit();
        edit.clear();
        ArrayList arrayList = this.f;
        edit.putInt("count", arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            edit.putString(ayb.i(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final fr5 fr5Var;
        pad padVar;
        final er5 b = b(i2);
        String str5 = b.k;
        if (str5 != null || str != null) {
            if (str != null) {
                if (!str.isEmpty()) {
                    if (!TextUtils.equals(str, b.k)) {
                        b.a();
                    } else if (b.f) {
                        return;
                    }
                    str2 = str;
                } else {
                    return;
                }
            } else {
                str2 = str5;
            }
            b.k = str2;
            int indexOf = str2.indexOf(64);
            TLObject tLObject = null;
            if (indexOf >= 0) {
                String substring = str2.substring(indexOf + 1);
                str3 = str2.substring(0, indexOf);
                str4 = substring;
            } else {
                str3 = str2;
                str4 = null;
            }
            b.f = true;
            boolean isEmpty = TextUtils.isEmpty(str4);
            int i4 = this.a;
            if (!isEmpty) {
                TLObject g2 = kq7.w1(i4).g2(str4);
                if (g2 == null) {
                    uud a = kq7.w1(i4).e2().a(str4, null, new qhe() {
                        @Override
                        public final void a(Object obj) {
                            Long l = (Long) obj;
                            fr5 fr5Var2 = fr5.this;
                            int i5 = fr5Var2.a;
                            er5 er5Var = b;
                            String str6 = er5Var.k;
                            String str7 = str2;
                            if (TextUtils.equals(str6, str7)) {
                                TLObject g22 = kq7.w1(i5).g2(str4);
                                int i6 = i;
                                if (g22 == null) {
                                    if (r5[0] == er5Var.e) {
                                        er5Var.e = null;
                                        er5Var.f = false;
                                        er5Var.n = true;
                                        er5Var.m = 0;
                                        e38.f(i5).k(e38.K0, Integer.valueOf(i6), Integer.valueOf(er5Var.m), Boolean.valueOf(er5Var.n), Integer.valueOf(er5Var.b()), Integer.valueOf(er5Var.l), 0);
                                        return;
                                    }
                                    return;
                                }
                                fr5Var2.e(i6, i2, i3, str7);
                            }
                        }
                    });
                    b.e = a;
                    final Runnable[] runnableArr = {a};
                    return;
                }
                fr5Var = this;
                tLObject = g2;
            } else {
                fr5Var = this;
            }
            if (i2 == 1) {
                ?? tLMethod = new TLMethod();
                tLMethod.limit = 21;
                tLMethod.q = str2;
                tLMethod.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tLMethod.offset_peer = new TLRPC.TL_inputPeerEmpty();
                padVar = tLMethod;
                if (b.i != null) {
                    tLMethod.offset_rate = b.g;
                    tLMethod.offset_id = b.h;
                    tLMethod.offset_peer = kq7.w1(i4).q1(b.i);
                    padVar = tLMethod;
                }
            } else if (tLObject != null) {
                pad padVar2 = new pad();
                padVar2.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                padVar2.peer = kq7.o1(tLObject);
                padVar2.q = str3;
                padVar2.limit = 21;
                int i5 = b.h;
                padVar = padVar2;
                if (i5 != 0) {
                    padVar2.offset_id = i5;
                    padVar = padVar2;
                }
            } else {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.flags |= 1;
                tLMethod2.hashtag = str2;
                tLMethod2.limit = 21;
                tLMethod2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                padVar = tLMethod2;
                if (b.i != null) {
                    tLMethod2.offset_rate = b.g;
                    tLMethod2.offset_id = b.h;
                    tLMethod2.offset_peer = kq7.w1(i4).q1(b.i);
                    padVar = tLMethod2;
                }
            }
            int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(padVar, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        final ArrayList arrayList = new ArrayList();
                        ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            final fr5 fr5Var2 = fr5.this;
                            if (i6 < size) {
                                TLRPC.Message message = arrayList2.get(i6);
                                i6++;
                                vh7 vh7Var = new vh7(fr5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                                if (vh7Var.J2()) {
                                    vh7Var.V2 = true;
                                }
                                vh7Var.Y5(str2, false);
                                arrayList.add(vh7Var);
                            } else {
                                final int[] iArr = r4;
                                final er5 er5Var = b;
                                final int i7 = i;
                                final int i8 = i3;
                                an.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        boolean z;
                                        int i9 = fr5.this.a;
                                        int i10 = iArr[0];
                                        er5 er5Var2 = er5Var;
                                        int i11 = er5Var2.d;
                                        HashMap hashMap = er5Var2.b;
                                        if (i10 == i11) {
                                            er5Var2.d = -1;
                                            er5Var2.f = false;
                                            TLRPC.messages_Messages messages_messages2 = messages_messages;
                                            er5Var2.g = messages_messages2.next_rate;
                                            ArrayList arrayList3 = arrayList;
                                            int size2 = arrayList3.size();
                                            int i12 = 0;
                                            while (i12 < size2) {
                                                Object obj = arrayList3.get(i12);
                                                i12++;
                                                vh7 vh7Var2 = (vh7) obj;
                                                dr5 dr5Var = new dr5(vh7Var2.k);
                                                Integer num = (Integer) hashMap.get(dr5Var);
                                                if (num == null) {
                                                    int i13 = er5Var2.j;
                                                    er5Var2.j = i13 - 1;
                                                    num = Integer.valueOf(i13);
                                                    hashMap.put(dr5Var, num);
                                                    er5Var2.a.add(vh7Var2);
                                                }
                                                TLRPC.Message message2 = vh7Var2.k;
                                                message2.realId = message2.id;
                                                message2.id = num.intValue();
                                            }
                                            if (!messages_messages2.messages.isEmpty()) {
                                                TLRPC.Message message3 = (TLRPC.Message) w50.g(1, messages_messages2.messages);
                                                er5Var2.h = message3.realId;
                                                er5Var2.i = message3.peer_id;
                                            }
                                            at7.b0(i9).r1(messages_messages2.users, messages_messages2.chats, true, true);
                                            kq7.w1(i9).q4(messages_messages2.users, false);
                                            kq7.w1(i9).j4(messages_messages2.chats, false);
                                            if (messages_messages2.messages.size() < 21) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            er5Var2.n = z;
                                            er5Var2.m = Math.max(messages_messages2.count, messages_messages2.messages.size());
                                            e38 f = e38.f(i9);
                                            Integer valueOf = Integer.valueOf(arrayList3.size());
                                            int i14 = i7;
                                            f.k(e38.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                            e38.f(i9).k(e38.K0, Integer.valueOf(i14), Integer.valueOf(er5Var2.m), Boolean.valueOf(er5Var2.n), Integer.valueOf(er5Var2.b()), Integer.valueOf(er5Var2.l), 0);
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                }
            });
            b.d = sendRequest;
            final int[] iArr = {sendRequest};
        }
    }
}
