package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hq5 {
    public static volatile hq5[] g = new hq5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final gq5 b;
    public final gq5 c;
    public final gq5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public hq5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new gq5(i);
        this.c = new gq5(i);
        this.d = new gq5(i);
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

    public static hq5 a(int i) {
        hq5 hq5Var;
        hq5 hq5Var2 = g[i];
        if (hq5Var2 == null) {
            synchronized (h[i]) {
                hq5Var = g[i];
                if (hq5Var == null) {
                    hq5[] hq5VarArr = g;
                    hq5 hq5Var3 = new hq5(i);
                    hq5VarArr[i] = hq5Var3;
                    hq5Var = hq5Var3;
                }
            }
            return hq5Var;
        }
        return hq5Var2;
    }

    public final gq5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        cq4.i("Unknown search type");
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
            edit.putString(le9.l(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final hq5 hq5Var;
        TLRPC.TL_channels_searchPosts tL_channels_searchPosts;
        final gq5 b = b(i2);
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
                TLObject c2 = ep7.s1(i4).c2(str4);
                if (c2 == null) {
                    xac a = ep7.s1(i4).a2().a(str4, null, new yvc() {
                        @Override
                        public final void a(Object obj) {
                            Long l = (Long) obj;
                            hq5 hq5Var2 = hq5.this;
                            int i5 = hq5Var2.a;
                            gq5 gq5Var = b;
                            String str6 = gq5Var.k;
                            String str7 = str2;
                            if (TextUtils.equals(str6, str7)) {
                                TLObject c22 = ep7.s1(i5).c2(str4);
                                int i6 = i;
                                if (c22 == null) {
                                    if (r5[0] == gq5Var.e) {
                                        gq5Var.e = null;
                                        gq5Var.f = false;
                                        gq5Var.n = true;
                                        gq5Var.m = 0;
                                        v18.f(i5).k(v18.K0, Integer.valueOf(i6), Integer.valueOf(gq5Var.m), Boolean.valueOf(gq5Var.n), Integer.valueOf(gq5Var.b()), Integer.valueOf(gq5Var.l), 0);
                                        return;
                                    }
                                    return;
                                }
                                hq5Var2.e(i6, i2, i3, str7);
                            }
                        }
                    });
                    b.e = a;
                    final Runnable[] runnableArr = {a};
                    return;
                }
                hq5Var = this;
                tLObject = c2;
            } else {
                hq5Var = this;
            }
            if (i2 == 1) {
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
                tL_messages_searchGlobal.limit = 21;
                tL_messages_searchGlobal.q = str2;
                tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                tL_channels_searchPosts = tL_messages_searchGlobal;
                if (b.i != null) {
                    tL_messages_searchGlobal.offset_rate = b.g;
                    tL_messages_searchGlobal.offset_id = b.h;
                    tL_messages_searchGlobal.offset_peer = ep7.s1(i4).m1(b.i);
                    tL_channels_searchPosts = tL_messages_searchGlobal;
                }
            } else if (tLObject != null) {
                TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tL_messages_search.peer = ep7.k1(tLObject);
                tL_messages_search.q = str3;
                tL_messages_search.limit = 21;
                int i5 = b.h;
                tL_channels_searchPosts = tL_messages_search;
                if (i5 != 0) {
                    tL_messages_search.offset_id = i5;
                    tL_channels_searchPosts = tL_messages_search;
                }
            } else {
                TLRPC.TL_channels_searchPosts tL_channels_searchPosts2 = new TLRPC.TL_channels_searchPosts();
                tL_channels_searchPosts2.flags |= 1;
                tL_channels_searchPosts2.hashtag = str2;
                tL_channels_searchPosts2.limit = 21;
                tL_channels_searchPosts2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                tL_channels_searchPosts = tL_channels_searchPosts2;
                if (b.i != null) {
                    tL_channels_searchPosts2.offset_rate = b.g;
                    tL_channels_searchPosts2.offset_id = b.h;
                    tL_channels_searchPosts2.offset_peer = ep7.s1(i4).m1(b.i);
                    tL_channels_searchPosts = tL_channels_searchPosts2;
                }
            }
            int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(tL_channels_searchPosts, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        final ArrayList arrayList = new ArrayList();
                        ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            final hq5 hq5Var2 = hq5.this;
                            if (i6 < size) {
                                TLRPC.Message message = arrayList2.get(i6);
                                i6++;
                                ug7 ug7Var = new ug7(hq5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                                if (ug7Var.E2()) {
                                    ug7Var.T2 = true;
                                }
                                ug7Var.R5(str2, false);
                                arrayList.add(ug7Var);
                            } else {
                                final int[] iArr = r4;
                                final gq5 gq5Var = b;
                                final int i7 = i;
                                final int i8 = i3;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        boolean z;
                                        int i9 = hq5.this.a;
                                        int i10 = iArr[0];
                                        gq5 gq5Var2 = gq5Var;
                                        int i11 = gq5Var2.d;
                                        HashMap hashMap = gq5Var2.b;
                                        if (i10 == i11) {
                                            gq5Var2.d = -1;
                                            gq5Var2.f = false;
                                            TLRPC.messages_Messages messages_messages2 = messages_messages;
                                            gq5Var2.g = messages_messages2.next_rate;
                                            ArrayList arrayList3 = arrayList;
                                            int size2 = arrayList3.size();
                                            int i12 = 0;
                                            while (i12 < size2) {
                                                Object obj = arrayList3.get(i12);
                                                i12++;
                                                ug7 ug7Var2 = (ug7) obj;
                                                fq5 fq5Var = new fq5(ug7Var2.k);
                                                Integer num = (Integer) hashMap.get(fq5Var);
                                                if (num == null) {
                                                    int i13 = gq5Var2.j;
                                                    gq5Var2.j = i13 - 1;
                                                    num = Integer.valueOf(i13);
                                                    hashMap.put(fq5Var, num);
                                                    gq5Var2.a.add(ug7Var2);
                                                }
                                                TLRPC.Message message2 = ug7Var2.k;
                                                message2.realId = message2.id;
                                                message2.id = num.intValue();
                                            }
                                            if (!messages_messages2.messages.isEmpty()) {
                                                TLRPC.Message message3 = (TLRPC.Message) y40.g(1, messages_messages2.messages);
                                                gq5Var2.h = message3.realId;
                                                gq5Var2.i = message3.peer_id;
                                            }
                                            sr7.a0(i9).q1(messages_messages2.users, messages_messages2.chats, true, true);
                                            ep7.s1(i9).k4(messages_messages2.users, false);
                                            ep7.s1(i9).d4(messages_messages2.chats, false);
                                            if (messages_messages2.messages.size() < 21) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            gq5Var2.n = z;
                                            gq5Var2.m = Math.max(messages_messages2.count, messages_messages2.messages.size());
                                            v18 f = v18.f(i9);
                                            Integer valueOf = Integer.valueOf(arrayList3.size());
                                            int i14 = i7;
                                            f.k(v18.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                            v18.f(i9).k(v18.K0, Integer.valueOf(i14), Integer.valueOf(gq5Var2.m), Boolean.valueOf(gq5Var2.n), Integer.valueOf(gq5Var2.b()), Integer.valueOf(gq5Var2.l), 0);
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
