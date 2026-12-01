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
public final class ci5 {
    public static volatile ci5[] g = new ci5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final bi5 b;
    public final bi5 c;
    public final bi5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public ci5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new bi5(i);
        this.c = new bi5(i);
        this.d = new bi5(i);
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

    public static ci5 a(int i) {
        ci5 ci5Var;
        ci5 ci5Var2 = g[i];
        if (ci5Var2 == null) {
            synchronized (h[i]) {
                ci5Var = g[i];
                if (ci5Var == null) {
                    ci5[] ci5VarArr = g;
                    ci5 ci5Var3 = new ci5(i);
                    ci5VarArr[i] = ci5Var3;
                    ci5Var = ci5Var3;
                }
            }
            return ci5Var;
        }
        return ci5Var2;
    }

    public final bi5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        kk4.j("Unknown search type");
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
            edit.putString(jm9.j(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final ci5 ci5Var;
        TLRPC.TL_channels_searchPosts tL_channels_searchPosts;
        final bi5 b = b(i2);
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
                TLObject c2 = fg7.s1(i4).c2(str4);
                if (c2 == null) {
                    n79 a = fg7.s1(i4).a2().a(str4, null, new phc() {
                        @Override
                        public final void a(Object obj) {
                            Long l = (Long) obj;
                            ci5 ci5Var2 = ci5.this;
                            int i5 = ci5Var2.a;
                            bi5 bi5Var = b;
                            String str6 = bi5Var.k;
                            String str7 = str2;
                            if (TextUtils.equals(str6, str7)) {
                                TLObject c22 = fg7.s1(i5).c2(str4);
                                int i6 = i;
                                if (c22 == null) {
                                    if (r5[0] == bi5Var.e) {
                                        bi5Var.e = null;
                                        bi5Var.f = false;
                                        bi5Var.n = true;
                                        bi5Var.m = 0;
                                        kr7.f(i5).k(kr7.I0, Integer.valueOf(i6), Integer.valueOf(bi5Var.m), Boolean.valueOf(bi5Var.n), Integer.valueOf(bi5Var.b()), Integer.valueOf(bi5Var.l), 0);
                                        return;
                                    }
                                    return;
                                }
                                ci5Var2.e(i6, i2, i3, str7);
                            }
                        }
                    });
                    b.e = a;
                    final Runnable[] runnableArr = {a};
                    return;
                }
                ci5Var = this;
                tLObject = c2;
            } else {
                ci5Var = this;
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
                    tL_messages_searchGlobal.offset_peer = fg7.s1(i4).m1(b.i);
                    tL_channels_searchPosts = tL_messages_searchGlobal;
                }
            } else if (tLObject != null) {
                TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tL_messages_search.peer = fg7.k1(tLObject);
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
                    tL_channels_searchPosts2.offset_peer = fg7.s1(i4).m1(b.i);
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
                            final ci5 ci5Var2 = ci5.this;
                            if (i6 < size) {
                                TLRPC.Message message = arrayList2.get(i6);
                                i6++;
                                z77 z77Var = new z77(ci5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                                if (z77Var.z2()) {
                                    z77Var.S2 = true;
                                }
                                z77Var.J5(str2, false);
                                arrayList.add(z77Var);
                            } else {
                                final int[] iArr = r4;
                                final bi5 bi5Var = b;
                                final int i7 = i;
                                final int i8 = i3;
                                gl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        boolean z;
                                        int i9 = ci5.this.a;
                                        int i10 = iArr[0];
                                        bi5 bi5Var2 = bi5Var;
                                        int i11 = bi5Var2.d;
                                        HashMap hashMap = bi5Var2.b;
                                        if (i10 == i11) {
                                            bi5Var2.d = -1;
                                            bi5Var2.f = false;
                                            TLRPC.messages_Messages messages_messages2 = messages_messages;
                                            bi5Var2.g = messages_messages2.next_rate;
                                            ArrayList arrayList3 = arrayList;
                                            int size2 = arrayList3.size();
                                            int i12 = 0;
                                            while (i12 < size2) {
                                                Object obj = arrayList3.get(i12);
                                                i12++;
                                                z77 z77Var2 = (z77) obj;
                                                ai5 ai5Var = new ai5(z77Var2.k);
                                                Integer num = (Integer) hashMap.get(ai5Var);
                                                if (num == null) {
                                                    int i13 = bi5Var2.j;
                                                    bi5Var2.j = i13 - 1;
                                                    num = Integer.valueOf(i13);
                                                    hashMap.put(ai5Var, num);
                                                    bi5Var2.a.add(z77Var2);
                                                }
                                                TLRPC.Message message2 = z77Var2.k;
                                                message2.realId = message2.id;
                                                message2.id = num.intValue();
                                            }
                                            if (!messages_messages2.messages.isEmpty()) {
                                                TLRPC.Message message3 = (TLRPC.Message) m00.g(1, messages_messages2.messages);
                                                bi5Var2.h = message3.realId;
                                                bi5Var2.i = message3.peer_id;
                                            }
                                            ui7.a0(i9).n1(messages_messages2.users, messages_messages2.chats, true, true);
                                            fg7.s1(i9).j4(messages_messages2.users, false);
                                            fg7.s1(i9).c4(messages_messages2.chats, false);
                                            if (messages_messages2.messages.size() < 21) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            bi5Var2.n = z;
                                            bi5Var2.m = Math.max(messages_messages2.count, messages_messages2.messages.size());
                                            kr7 f = kr7.f(i9);
                                            Integer valueOf = Integer.valueOf(arrayList3.size());
                                            int i14 = i7;
                                            f.k(kr7.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                            kr7.f(i9).k(kr7.I0, Integer.valueOf(i14), Integer.valueOf(bi5Var2.m), Boolean.valueOf(bi5Var2.n), Integer.valueOf(bi5Var2.b()), Integer.valueOf(bi5Var2.l), 0);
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
