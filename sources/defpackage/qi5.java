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
public final class qi5 {
    public static volatile qi5[] g = new qi5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final pi5 b;
    public final pi5 c;
    public final pi5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public qi5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new pi5(i);
        this.c = new pi5(i);
        this.d = new pi5(i);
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

    public static qi5 a(int i) {
        qi5 qi5Var;
        qi5 qi5Var2 = g[i];
        if (qi5Var2 == null) {
            synchronized (h[i]) {
                qi5Var = g[i];
                if (qi5Var == null) {
                    qi5[] qi5VarArr = g;
                    qi5 qi5Var3 = new qi5(i);
                    qi5VarArr[i] = qi5Var3;
                    qi5Var = qi5Var3;
                }
            }
            return qi5Var;
        }
        return qi5Var2;
    }

    public final pi5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        tk4.h("Unknown search type");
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
            edit.putString(loa.k(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final qi5 qi5Var;
        lee leeVar;
        final pi5 b = b(i2);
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
                TLObject g2 = gg7.w1(i4).g2(str4);
                if (g2 == null) {
                    i0f A = gg7.w1(i4).e2().A(str4, null, new yjf() {
                        @Override
                        public final void a(Object obj) {
                            Long l = (Long) obj;
                            qi5 qi5Var2 = qi5.this;
                            int i5 = qi5Var2.a;
                            pi5 pi5Var = b;
                            String str6 = pi5Var.k;
                            String str7 = str2;
                            if (TextUtils.equals(str6, str7)) {
                                TLObject g22 = gg7.w1(i5).g2(str4);
                                int i6 = i;
                                if (g22 == null) {
                                    if (r5[0] == pi5Var.e) {
                                        pi5Var.e = null;
                                        pi5Var.f = false;
                                        pi5Var.n = true;
                                        pi5Var.m = 0;
                                        ws7.f(i5).k(ws7.K0, Integer.valueOf(i6), Integer.valueOf(pi5Var.m), Boolean.valueOf(pi5Var.n), Integer.valueOf(pi5Var.b()), Integer.valueOf(pi5Var.l), 0);
                                        return;
                                    }
                                    return;
                                }
                                qi5Var2.e(i6, i2, i3, str7);
                            }
                        }
                    });
                    b.e = A;
                    final Runnable[] runnableArr = {A};
                    return;
                }
                qi5Var = this;
                tLObject = g2;
            } else {
                qi5Var = this;
            }
            if (i2 == 1) {
                ?? tLMethod = new TLMethod();
                tLMethod.limit = 21;
                tLMethod.q = str2;
                tLMethod.filter = new ric((byte) 2);
                tLMethod.offset_peer = new TLObject();
                leeVar = tLMethod;
                if (b.i != null) {
                    tLMethod.offset_rate = b.g;
                    tLMethod.offset_id = b.h;
                    tLMethod.offset_peer = gg7.w1(i4).p1(b.i);
                    leeVar = tLMethod;
                }
            } else if (tLObject != null) {
                lee leeVar2 = new lee();
                leeVar2.filter = new ric((byte) 2);
                leeVar2.peer = gg7.r1(tLObject);
                leeVar2.q = str3;
                leeVar2.limit = 21;
                int i5 = b.h;
                leeVar = leeVar2;
                if (i5 != 0) {
                    leeVar2.offset_id = i5;
                    leeVar = leeVar2;
                }
            } else {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.flags |= 1;
                tLMethod2.hashtag = str2;
                tLMethod2.limit = 21;
                tLMethod2.offset_peer = new TLObject();
                leeVar = tLMethod2;
                if (b.i != null) {
                    tLMethod2.offset_rate = b.g;
                    tLMethod2.offset_id = b.h;
                    tLMethod2.offset_peer = gg7.w1(i4).p1(b.i);
                    leeVar = tLMethod2;
                }
            }
            int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(leeVar, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject2, jxb jxbVar) {
                    if (tLObject2 instanceof pnd) {
                        final pnd pndVar = (pnd) tLObject2;
                        final ArrayList arrayList = new ArrayList();
                        ArrayList<fac> arrayList2 = pndVar.messages;
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            final qi5 qi5Var2 = qi5.this;
                            if (i6 < size) {
                                fac facVar = arrayList2.get(i6);
                                i6++;
                                z77 z77Var = new z77(qi5Var2.a, facVar, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                                if (z77Var.L2()) {
                                    z77Var.W2 = true;
                                }
                                z77Var.a6(str2, false);
                                arrayList.add(z77Var);
                            } else {
                                final int[] iArr = r4;
                                final pi5 pi5Var = b;
                                final int i7 = i;
                                final int i8 = i3;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        boolean z;
                                        int i9 = qi5.this.a;
                                        int i10 = iArr[0];
                                        pi5 pi5Var2 = pi5Var;
                                        int i11 = pi5Var2.d;
                                        HashMap hashMap = pi5Var2.b;
                                        if (i10 == i11) {
                                            pi5Var2.d = -1;
                                            pi5Var2.f = false;
                                            pnd pndVar2 = pndVar;
                                            pi5Var2.g = pndVar2.next_rate;
                                            ArrayList arrayList3 = arrayList;
                                            int size2 = arrayList3.size();
                                            int i12 = 0;
                                            while (i12 < size2) {
                                                Object obj = arrayList3.get(i12);
                                                i12++;
                                                z77 z77Var2 = (z77) obj;
                                                oi5 oi5Var = new oi5(z77Var2.k);
                                                Integer num = (Integer) hashMap.get(oi5Var);
                                                if (num == null) {
                                                    int i13 = pi5Var2.j;
                                                    pi5Var2.j = i13 - 1;
                                                    num = Integer.valueOf(i13);
                                                    hashMap.put(oi5Var, num);
                                                    pi5Var2.a.add(z77Var2);
                                                }
                                                fac facVar2 = z77Var2.k;
                                                facVar2.realId = facVar2.id;
                                                facVar2.id = num.intValue();
                                            }
                                            if (!pndVar2.messages.isEmpty()) {
                                                fac facVar3 = (fac) c50.g(1, pndVar2.messages);
                                                pi5Var2.h = facVar3.realId;
                                                pi5Var2.i = facVar3.peer_id;
                                            }
                                            wi7.c0(i9).s1(pndVar2.users, pndVar2.chats, true, true);
                                            gg7.w1(i9).o4(pndVar2.users, false);
                                            gg7.w1(i9).h4(pndVar2.chats, false);
                                            if (pndVar2.messages.size() < 21) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            pi5Var2.n = z;
                                            pi5Var2.m = Math.max(pndVar2.count, pndVar2.messages.size());
                                            ws7 f = ws7.f(i9);
                                            Integer valueOf = Integer.valueOf(arrayList3.size());
                                            int i14 = i7;
                                            f.k(ws7.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                            ws7.f(i9).k(ws7.K0, Integer.valueOf(i14), Integer.valueOf(pi5Var2.m), Boolean.valueOf(pi5Var2.n), Integer.valueOf(pi5Var2.b()), Integer.valueOf(pi5Var2.l), 0);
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
