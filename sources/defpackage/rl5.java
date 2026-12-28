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
public final class rl5 {
    public static volatile rl5[] g = new rl5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final ql5 b;
    public final ql5 c;
    public final ql5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public rl5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new ql5(i);
        this.c = new ql5(i);
        this.d = new ql5(i);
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

    public static rl5 a(int i) {
        rl5 rl5Var;
        rl5 rl5Var2 = g[i];
        if (rl5Var2 == null) {
            synchronized (h[i]) {
                rl5Var = g[i];
                if (rl5Var == null) {
                    rl5[] rl5VarArr = g;
                    rl5 rl5Var3 = new rl5(i);
                    rl5VarArr[i] = rl5Var3;
                    rl5Var = rl5Var3;
                }
            }
            return rl5Var;
        }
        return rl5Var2;
    }

    public final ql5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        fn4.g("Unknown search type");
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
            edit.putString(emb.j(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final rl5 rl5Var;
        n2e n2eVar;
        final ql5 b = b(i2);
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
                TLObject g2 = gj7.w1(i4).g2(str4);
                if (g2 == null) {
                    ame a = gj7.w1(i4).e2().a(str4, null, new d8f() {
                        @Override
                        public final void a(Object obj) {
                            Long l = (Long) obj;
                            rl5 rl5Var2 = rl5.this;
                            int i5 = rl5Var2.a;
                            ql5 ql5Var = b;
                            String str6 = ql5Var.k;
                            String str7 = str2;
                            if (TextUtils.equals(str6, str7)) {
                                TLObject g22 = gj7.w1(i5).g2(str4);
                                int i6 = i;
                                if (g22 == null) {
                                    if (r5[0] == ql5Var.e) {
                                        ql5Var.e = null;
                                        ql5Var.f = false;
                                        ql5Var.n = true;
                                        ql5Var.m = 0;
                                        yv7.f(i5).k(yv7.K0, Integer.valueOf(i6), Integer.valueOf(ql5Var.m), Boolean.valueOf(ql5Var.n), Integer.valueOf(ql5Var.b()), Integer.valueOf(ql5Var.l), 0);
                                        return;
                                    }
                                    return;
                                }
                                rl5Var2.e(i6, i2, i3, str7);
                            }
                        }
                    });
                    b.e = a;
                    final Runnable[] runnableArr = {a};
                    return;
                }
                rl5Var = this;
                tLObject = g2;
            } else {
                rl5Var = this;
            }
            if (i2 == 1) {
                ?? tLMethod = new TLMethod();
                tLMethod.limit = 21;
                tLMethod.q = str2;
                tLMethod.filter = new bgc((byte) 2);
                tLMethod.offset_peer = new TLObject();
                n2eVar = tLMethod;
                if (b.i != null) {
                    tLMethod.offset_rate = b.g;
                    tLMethod.offset_id = b.h;
                    tLMethod.offset_peer = gj7.w1(i4).p1(b.i);
                    n2eVar = tLMethod;
                }
            } else if (tLObject != null) {
                n2e n2eVar2 = new n2e();
                n2eVar2.filter = new bgc((byte) 2);
                n2eVar2.peer = gj7.r1(tLObject);
                n2eVar2.q = str3;
                n2eVar2.limit = 21;
                int i5 = b.h;
                n2eVar = n2eVar2;
                if (i5 != 0) {
                    n2eVar2.offset_id = i5;
                    n2eVar = n2eVar2;
                }
            } else {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.flags |= 1;
                tLMethod2.hashtag = str2;
                tLMethod2.limit = 21;
                tLMethod2.offset_peer = new TLObject();
                n2eVar = tLMethod2;
                if (b.i != null) {
                    tLMethod2.offset_rate = b.g;
                    tLMethod2.offset_id = b.h;
                    tLMethod2.offset_peer = gj7.w1(i4).p1(b.i);
                    n2eVar = tLMethod2;
                }
            }
            int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(n2eVar, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                    if (tLObject2 instanceof pcd) {
                        final pcd pcdVar = (pcd) tLObject2;
                        final ArrayList arrayList = new ArrayList();
                        ArrayList<TLRPC.Message> arrayList2 = pcdVar.messages;
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            final rl5 rl5Var2 = rl5.this;
                            if (i6 < size) {
                                TLRPC.Message message = arrayList2.get(i6);
                                i6++;
                                xa7 xa7Var = new xa7(rl5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                                if (xa7Var.K2()) {
                                    xa7Var.V2 = true;
                                }
                                xa7Var.Z5(str2, false);
                                arrayList.add(xa7Var);
                            } else {
                                final int[] iArr = r4;
                                final ql5 ql5Var = b;
                                final int i7 = i;
                                final int i8 = i3;
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        boolean z;
                                        int i9 = rl5.this.a;
                                        int i10 = iArr[0];
                                        ql5 ql5Var2 = ql5Var;
                                        int i11 = ql5Var2.d;
                                        HashMap hashMap = ql5Var2.b;
                                        if (i10 == i11) {
                                            ql5Var2.d = -1;
                                            ql5Var2.f = false;
                                            pcd pcdVar2 = pcdVar;
                                            ql5Var2.g = pcdVar2.next_rate;
                                            ArrayList arrayList3 = arrayList;
                                            int size2 = arrayList3.size();
                                            int i12 = 0;
                                            while (i12 < size2) {
                                                Object obj = arrayList3.get(i12);
                                                i12++;
                                                xa7 xa7Var2 = (xa7) obj;
                                                pl5 pl5Var = new pl5(xa7Var2.k);
                                                Integer num = (Integer) hashMap.get(pl5Var);
                                                if (num == null) {
                                                    int i13 = ql5Var2.j;
                                                    ql5Var2.j = i13 - 1;
                                                    num = Integer.valueOf(i13);
                                                    hashMap.put(pl5Var, num);
                                                    ql5Var2.a.add(xa7Var2);
                                                }
                                                TLRPC.Message message2 = xa7Var2.k;
                                                message2.realId = message2.id;
                                                message2.id = num.intValue();
                                            }
                                            if (!pcdVar2.messages.isEmpty()) {
                                                TLRPC.Message message3 = (TLRPC.Message) h50.g(1, pcdVar2.messages);
                                                ql5Var2.h = message3.realId;
                                                ql5Var2.i = message3.peer_id;
                                            }
                                            xl7.b0(i9).r1(pcdVar2.users, pcdVar2.chats, true, true);
                                            gj7.w1(i9).q4(pcdVar2.users, false);
                                            gj7.w1(i9).j4(pcdVar2.chats, false);
                                            if (pcdVar2.messages.size() < 21) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            ql5Var2.n = z;
                                            ql5Var2.m = Math.max(pcdVar2.count, pcdVar2.messages.size());
                                            yv7 f = yv7.f(i9);
                                            Integer valueOf = Integer.valueOf(arrayList3.size());
                                            int i14 = i7;
                                            f.k(yv7.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                            yv7.f(i9).k(yv7.K0, Integer.valueOf(i14), Integer.valueOf(ql5Var2.m), Boolean.valueOf(ql5Var2.n), Integer.valueOf(ql5Var2.b()), Integer.valueOf(ql5Var2.l), 0);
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
