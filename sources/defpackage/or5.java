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
public final class or5 {
    public static volatile or5[] g = new or5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final nr5 b;
    public final nr5 c;
    public final nr5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public or5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new nr5(i);
        this.c = new nr5(i);
        this.d = new nr5(i);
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

    public static or5 a(int i) {
        or5 or5Var;
        or5 or5Var2 = g[i];
        if (or5Var2 == null) {
            synchronized (h[i]) {
                or5Var = g[i];
                if (or5Var == null) {
                    or5[] or5VarArr = g;
                    or5 or5Var3 = new or5(i);
                    or5VarArr[i] = or5Var3;
                    or5Var = or5Var3;
                }
            }
            return or5Var;
        }
        return or5Var2;
    }

    public final nr5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        jr4.h("Unknown search type");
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
            edit.putString(dg9.m(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final or5 or5Var;
        TLMethod_channels_searchPosts tLMethod_channels_searchPosts;
        final nr5 b = b(i2);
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
                TLObject f2 = pq7.v1(i4).f2(str4);
                if (f2 == null) {
                    fec a = pq7.v1(i4).d2().a(str4, null, new kyc() {
                        @Override
                        public final void a(Object obj) {
                            Long l = (Long) obj;
                            or5 or5Var2 = or5.this;
                            int i5 = or5Var2.a;
                            nr5 nr5Var = b;
                            String str6 = nr5Var.k;
                            String str7 = str2;
                            if (TextUtils.equals(str6, str7)) {
                                TLObject f22 = pq7.v1(i5).f2(str4);
                                int i6 = i;
                                if (f22 == null) {
                                    if (r5[0] == nr5Var.e) {
                                        nr5Var.e = null;
                                        nr5Var.f = false;
                                        nr5Var.n = true;
                                        nr5Var.m = 0;
                                        j38.f(i5).k(j38.K0, Integer.valueOf(i6), Integer.valueOf(nr5Var.m), Boolean.valueOf(nr5Var.n), Integer.valueOf(nr5Var.b()), Integer.valueOf(nr5Var.l), 0);
                                        return;
                                    }
                                    return;
                                }
                                or5Var2.e(i6, i2, i3, str7);
                            }
                        }
                    });
                    b.e = a;
                    final Runnable[] runnableArr = {a};
                    return;
                }
                or5Var = this;
                tLObject = f2;
            } else {
                or5Var = this;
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
                    tLMethod_messages_searchGlobal.offset_peer = pq7.v1(i4).p1(b.i);
                    tLMethod_channels_searchPosts = tLMethod_messages_searchGlobal;
                }
            } else if (tLObject != null) {
                TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tLMethod_messages_search.peer = pq7.n1(tLObject);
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
                    tLMethod_channels_searchPosts2.offset_peer = pq7.v1(i4).p1(b.i);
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
                            final or5 or5Var2 = or5.this;
                            if (i6 < size) {
                                TLRPC.Message message = arrayList2.get(i6);
                                i6++;
                                fi7 fi7Var = new fi7(or5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                                if (fi7Var.J2()) {
                                    fi7Var.V2 = true;
                                }
                                fi7Var.Y5(str2, false);
                                arrayList.add(fi7Var);
                            } else {
                                final int[] iArr = r4;
                                final nr5 nr5Var = b;
                                final int i7 = i;
                                final int i8 = i3;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        boolean z;
                                        int i9 = or5.this.a;
                                        int i10 = iArr[0];
                                        nr5 nr5Var2 = nr5Var;
                                        int i11 = nr5Var2.d;
                                        HashMap hashMap = nr5Var2.b;
                                        if (i10 == i11) {
                                            nr5Var2.d = -1;
                                            nr5Var2.f = false;
                                            TLRPC.messages_Messages messages_messages2 = messages_messages;
                                            nr5Var2.g = messages_messages2.next_rate;
                                            ArrayList arrayList3 = arrayList;
                                            int size2 = arrayList3.size();
                                            int i12 = 0;
                                            while (i12 < size2) {
                                                Object obj = arrayList3.get(i12);
                                                i12++;
                                                fi7 fi7Var2 = (fi7) obj;
                                                mr5 mr5Var = new mr5(fi7Var2.k);
                                                Integer num = (Integer) hashMap.get(mr5Var);
                                                if (num == null) {
                                                    int i13 = nr5Var2.j;
                                                    nr5Var2.j = i13 - 1;
                                                    num = Integer.valueOf(i13);
                                                    hashMap.put(mr5Var, num);
                                                    nr5Var2.a.add(fi7Var2);
                                                }
                                                TLRPC.Message message2 = fi7Var2.k;
                                                message2.realId = message2.id;
                                                message2.id = num.intValue();
                                            }
                                            if (!messages_messages2.messages.isEmpty()) {
                                                TLRPC.Message message3 = (TLRPC.Message) y50.g(1, messages_messages2.messages);
                                                nr5Var2.h = message3.realId;
                                                nr5Var2.i = message3.peer_id;
                                            }
                                            et7.a0(i9).q1(messages_messages2.users, messages_messages2.chats, true, true);
                                            pq7.v1(i9).o4(messages_messages2.users, false);
                                            pq7.v1(i9).h4(messages_messages2.chats, false);
                                            if (messages_messages2.messages.size() < 21) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            nr5Var2.n = z;
                                            nr5Var2.m = Math.max(messages_messages2.count, messages_messages2.messages.size());
                                            j38 f = j38.f(i9);
                                            Integer valueOf = Integer.valueOf(arrayList3.size());
                                            int i14 = i7;
                                            f.k(j38.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                            j38.f(i9).k(j38.K0, Integer.valueOf(i14), Integer.valueOf(nr5Var2.m), Boolean.valueOf(nr5Var2.n), Integer.valueOf(nr5Var2.b()), Integer.valueOf(nr5Var2.l), 0);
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
