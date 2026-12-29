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
public final class tl5 {
    public static volatile tl5[] g = new tl5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final sl5 b;
    public final sl5 c;
    public final sl5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public tl5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new sl5(i);
        this.c = new sl5(i);
        this.d = new sl5(i);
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

    public static tl5 a(int i) {
        tl5 tl5Var;
        tl5 tl5Var2 = g[i];
        if (tl5Var2 == null) {
            synchronized (h[i]) {
                tl5Var = g[i];
                if (tl5Var == null) {
                    tl5[] tl5VarArr = g;
                    tl5 tl5Var3 = new tl5(i);
                    tl5VarArr[i] = tl5Var3;
                    tl5Var = tl5Var3;
                }
            }
            return tl5Var;
        }
        return tl5Var2;
    }

    public final sl5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        gn4.h("Unknown search type");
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
            edit.putString(mob.j(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final tl5 tl5Var;
        k5e k5eVar;
        final sl5 b = b(i2);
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
                TLObject g2 = mk7.w1(i4).g2(str4);
                if (g2 == null) {
                    mre a = mk7.w1(i4).e2().a(str4, null, new ubf() {
                        @Override
                        public final void a(Object obj) {
                            Long l = (Long) obj;
                            tl5 tl5Var2 = tl5.this;
                            int i5 = tl5Var2.a;
                            sl5 sl5Var = b;
                            String str6 = sl5Var.k;
                            String str7 = str2;
                            if (TextUtils.equals(str6, str7)) {
                                TLObject g22 = mk7.w1(i5).g2(str4);
                                int i6 = i;
                                if (g22 == null) {
                                    if (r5[0] == sl5Var.e) {
                                        sl5Var.e = null;
                                        sl5Var.f = false;
                                        sl5Var.n = true;
                                        sl5Var.m = 0;
                                        ex7.f(i5).k(ex7.K0, Integer.valueOf(i6), Integer.valueOf(sl5Var.m), Boolean.valueOf(sl5Var.n), Integer.valueOf(sl5Var.b()), Integer.valueOf(sl5Var.l), 0);
                                        return;
                                    }
                                    return;
                                }
                                tl5Var2.e(i6, i2, i3, str7);
                            }
                        }
                    });
                    b.e = a;
                    final Runnable[] runnableArr = {a};
                    return;
                }
                tl5Var = this;
                tLObject = g2;
            } else {
                tl5Var = this;
            }
            if (i2 == 1) {
                ?? tLMethod = new TLMethod();
                tLMethod.limit = 21;
                tLMethod.q = str2;
                tLMethod.filter = new tic((byte) 2);
                tLMethod.offset_peer = new TLObject();
                k5eVar = tLMethod;
                if (b.i != null) {
                    tLMethod.offset_rate = b.g;
                    tLMethod.offset_id = b.h;
                    tLMethod.offset_peer = mk7.w1(i4).p1(b.i);
                    k5eVar = tLMethod;
                }
            } else if (tLObject != null) {
                k5e k5eVar2 = new k5e();
                k5eVar2.filter = new tic((byte) 2);
                k5eVar2.peer = mk7.r1(tLObject);
                k5eVar2.q = str3;
                k5eVar2.limit = 21;
                int i5 = b.h;
                k5eVar = k5eVar2;
                if (i5 != 0) {
                    k5eVar2.offset_id = i5;
                    k5eVar = k5eVar2;
                }
            } else {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.flags |= 1;
                tLMethod2.hashtag = str2;
                tLMethod2.limit = 21;
                tLMethod2.offset_peer = new TLObject();
                k5eVar = tLMethod2;
                if (b.i != null) {
                    tLMethod2.offset_rate = b.g;
                    tLMethod2.offset_id = b.h;
                    tLMethod2.offset_peer = mk7.w1(i4).p1(b.i);
                    k5eVar = tLMethod2;
                }
            }
            int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(k5eVar, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                    if (tLObject2 instanceof ifd) {
                        final ifd ifdVar = (ifd) tLObject2;
                        final ArrayList arrayList = new ArrayList();
                        ArrayList<TLRPC.Message> arrayList2 = ifdVar.messages;
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            final tl5 tl5Var2 = tl5.this;
                            if (i6 < size) {
                                TLRPC.Message message = arrayList2.get(i6);
                                i6++;
                                dc7 dc7Var = new dc7(tl5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                                if (dc7Var.L2()) {
                                    dc7Var.W2 = true;
                                }
                                dc7Var.a6(str2, false);
                                arrayList.add(dc7Var);
                            } else {
                                final int[] iArr = r4;
                                final sl5 sl5Var = b;
                                final int i7 = i;
                                final int i8 = i3;
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        boolean z;
                                        int i9 = tl5.this.a;
                                        int i10 = iArr[0];
                                        sl5 sl5Var2 = sl5Var;
                                        int i11 = sl5Var2.d;
                                        HashMap hashMap = sl5Var2.b;
                                        if (i10 == i11) {
                                            sl5Var2.d = -1;
                                            sl5Var2.f = false;
                                            ifd ifdVar2 = ifdVar;
                                            sl5Var2.g = ifdVar2.next_rate;
                                            ArrayList arrayList3 = arrayList;
                                            int size2 = arrayList3.size();
                                            int i12 = 0;
                                            while (i12 < size2) {
                                                Object obj = arrayList3.get(i12);
                                                i12++;
                                                dc7 dc7Var2 = (dc7) obj;
                                                rl5 rl5Var = new rl5(dc7Var2.k);
                                                Integer num = (Integer) hashMap.get(rl5Var);
                                                if (num == null) {
                                                    int i13 = sl5Var2.j;
                                                    sl5Var2.j = i13 - 1;
                                                    num = Integer.valueOf(i13);
                                                    hashMap.put(rl5Var, num);
                                                    sl5Var2.a.add(dc7Var2);
                                                }
                                                TLRPC.Message message2 = dc7Var2.k;
                                                message2.realId = message2.id;
                                                message2.id = num.intValue();
                                            }
                                            if (!ifdVar2.messages.isEmpty()) {
                                                TLRPC.Message message3 = (TLRPC.Message) h50.g(1, ifdVar2.messages);
                                                sl5Var2.h = message3.realId;
                                                sl5Var2.i = message3.peer_id;
                                            }
                                            cn7.c0(i9).s1(ifdVar2.users, ifdVar2.chats, true, true);
                                            mk7.w1(i9).o4(ifdVar2.users, false);
                                            mk7.w1(i9).h4(ifdVar2.chats, false);
                                            if (ifdVar2.messages.size() < 21) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            sl5Var2.n = z;
                                            sl5Var2.m = Math.max(ifdVar2.count, ifdVar2.messages.size());
                                            ex7 f = ex7.f(i9);
                                            Integer valueOf = Integer.valueOf(arrayList3.size());
                                            int i14 = i7;
                                            f.k(ex7.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                            ex7.f(i9).k(ex7.K0, Integer.valueOf(i14), Integer.valueOf(sl5Var2.m), Boolean.valueOf(sl5Var2.n), Integer.valueOf(sl5Var2.b()), Integer.valueOf(sl5Var2.l), 0);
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
