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
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
public final class am5 {
    public static volatile am5[] g = new am5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final zl5 b;
    public final zl5 c;
    public final zl5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public am5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new zl5(i);
        this.c = new zl5(i);
        this.d = new zl5(i);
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

    public static am5 a(int i) {
        am5 am5Var;
        am5 am5Var2 = g[i];
        if (am5Var2 == null) {
            synchronized (h[i]) {
                am5Var = g[i];
                if (am5Var == null) {
                    am5[] am5VarArr = g;
                    am5 am5Var3 = new am5(i);
                    am5VarArr[i] = am5Var3;
                    am5Var = am5Var3;
                }
            }
            return am5Var;
        }
        return am5Var2;
    }

    public final zl5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        nm4.j("Unknown search type");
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
            edit.putString(nu9.k(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final am5 am5Var;
        TLMethod_channels_searchPosts tLMethod_channels_searchPosts;
        final zl5 b = b(i2);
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
                TLObject e2 = pk7.u1(i4).e2(str4);
                if (e2 == null) {
                    h6c a = pk7.u1(i4).c2().a(str4, null, new cqc() {
                        @Override
                        public final void a(Object obj) {
                            Long l = (Long) obj;
                            am5 am5Var2 = am5.this;
                            int i5 = am5Var2.a;
                            zl5 zl5Var = b;
                            String str6 = zl5Var.k;
                            String str7 = str2;
                            if (TextUtils.equals(str6, str7)) {
                                TLObject e22 = pk7.u1(i5).e2(str4);
                                int i6 = i;
                                if (e22 == null) {
                                    if (r5[0] == zl5Var.e) {
                                        zl5Var.e = null;
                                        zl5Var.f = false;
                                        zl5Var.n = true;
                                        zl5Var.m = 0;
                                        xw7.f(i5).k(xw7.K0, Integer.valueOf(i6), Integer.valueOf(zl5Var.m), Boolean.valueOf(zl5Var.n), Integer.valueOf(zl5Var.b()), Integer.valueOf(zl5Var.l), 0);
                                        return;
                                    }
                                    return;
                                }
                                am5Var2.e(i6, i2, i3, str7);
                            }
                        }
                    });
                    b.e = a;
                    final Runnable[] runnableArr = {a};
                    return;
                }
                am5Var = this;
                tLObject = e2;
            } else {
                am5Var = this;
            }
            if (i2 == 1) {
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
                tLMethod_messages_searchGlobal.limit = 21;
                tLMethod_messages_searchGlobal.q = str2;
                tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                tLMethod_channels_searchPosts = tLMethod_messages_searchGlobal;
                if (b.i != null) {
                    tLMethod_messages_searchGlobal.offset_rate = b.g;
                    tLMethod_messages_searchGlobal.offset_id = b.h;
                    tLMethod_messages_searchGlobal.offset_peer = pk7.u1(i4).o1(b.i);
                    tLMethod_channels_searchPosts = tLMethod_messages_searchGlobal;
                }
            } else if (tLObject != null) {
                TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tLMethod_messages_search.peer = pk7.m1(tLObject);
                tLMethod_messages_search.q = str3;
                tLMethod_messages_search.limit = 21;
                int i5 = b.h;
                tLMethod_channels_searchPosts = tLMethod_messages_search;
                if (i5 != 0) {
                    tLMethod_messages_search.offset_id = i5;
                    tLMethod_channels_searchPosts = tLMethod_messages_search;
                }
            } else {
                TLMethod_channels_searchPosts tLMethod_channels_searchPosts2 = new TLMethod_channels_searchPosts();
                tLMethod_channels_searchPosts2.flags |= 1;
                tLMethod_channels_searchPosts2.hashtag = str2;
                tLMethod_channels_searchPosts2.limit = 21;
                tLMethod_channels_searchPosts2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                tLMethod_channels_searchPosts = tLMethod_channels_searchPosts2;
                if (b.i != null) {
                    tLMethod_channels_searchPosts2.offset_rate = b.g;
                    tLMethod_channels_searchPosts2.offset_id = b.h;
                    tLMethod_channels_searchPosts2.offset_peer = pk7.u1(i4).o1(b.i);
                    tLMethod_channels_searchPosts = tLMethod_channels_searchPosts2;
                }
            }
            int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(tLMethod_channels_searchPosts, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        final ArrayList arrayList = new ArrayList();
                        ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            final am5 am5Var2 = am5.this;
                            if (i6 < size) {
                                TLRPC.Message message = arrayList2.get(i6);
                                i6++;
                                fc7 fc7Var = new fc7(am5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                                if (fc7Var.F2()) {
                                    fc7Var.V2 = true;
                                }
                                fc7Var.W5(str2, false);
                                arrayList.add(fc7Var);
                            } else {
                                final int[] iArr = r4;
                                final zl5 zl5Var = b;
                                final int i7 = i;
                                final int i8 = i3;
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        boolean z;
                                        int i9 = am5.this.a;
                                        int i10 = iArr[0];
                                        zl5 zl5Var2 = zl5Var;
                                        int i11 = zl5Var2.d;
                                        HashMap hashMap = zl5Var2.b;
                                        if (i10 == i11) {
                                            zl5Var2.d = -1;
                                            zl5Var2.f = false;
                                            TLRPC.messages_Messages messages_messages2 = messages_messages;
                                            zl5Var2.g = messages_messages2.next_rate;
                                            ArrayList arrayList3 = arrayList;
                                            int size2 = arrayList3.size();
                                            int i12 = 0;
                                            while (i12 < size2) {
                                                Object obj = arrayList3.get(i12);
                                                i12++;
                                                fc7 fc7Var2 = (fc7) obj;
                                                yl5 yl5Var = new yl5(fc7Var2.k);
                                                Integer num = (Integer) hashMap.get(yl5Var);
                                                if (num == null) {
                                                    int i13 = zl5Var2.j;
                                                    zl5Var2.j = i13 - 1;
                                                    num = Integer.valueOf(i13);
                                                    hashMap.put(yl5Var, num);
                                                    zl5Var2.a.add(fc7Var2);
                                                }
                                                TLRPC.Message message2 = fc7Var2.k;
                                                message2.realId = message2.id;
                                                message2.id = num.intValue();
                                            }
                                            if (!messages_messages2.messages.isEmpty()) {
                                                TLRPC.Message message3 = (TLRPC.Message) o40.h(1, messages_messages2.messages);
                                                zl5Var2.h = message3.realId;
                                                zl5Var2.i = message3.peer_id;
                                            }
                                            en7.a0(i9).q1(messages_messages2.users, messages_messages2.chats, true, true);
                                            pk7.u1(i9).m4(messages_messages2.users, false);
                                            pk7.u1(i9).f4(messages_messages2.chats, false);
                                            if (messages_messages2.messages.size() < 21) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            zl5Var2.n = z;
                                            zl5Var2.m = Math.max(messages_messages2.count, messages_messages2.messages.size());
                                            xw7 f = xw7.f(i9);
                                            Integer valueOf = Integer.valueOf(arrayList3.size());
                                            int i14 = i7;
                                            f.k(xw7.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                            xw7.f(i9).k(xw7.K0, Integer.valueOf(i14), Integer.valueOf(zl5Var2.m), Boolean.valueOf(zl5Var2.n), Integer.valueOf(zl5Var2.b()), Integer.valueOf(zl5Var2.l), 0);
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
