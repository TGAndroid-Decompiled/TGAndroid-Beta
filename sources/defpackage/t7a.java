package defpackage;

import android.text.TextUtils;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class t7a {
    public int a;
    public final e0d b;
    public final long c;
    public final int d;
    public boolean e;
    public final boolean f;
    public final boolean j;
    public final boolean k;
    public boolean l;
    public String n;
    public final boolean q;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public boolean m = true;
    public int o = -1;
    public final HashSet p = new HashSet();
    public final ArrayList r = new ArrayList();
    public final j7a s = new j7a();

    public t7a(int i, long j, e0d e0dVar) {
        boolean z;
        int i2;
        boolean z2;
        x0d x0dVar;
        this.d = i;
        this.b = e0dVar;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.c = j;
        x0d x0dVar2 = e0dVar.views;
        if (x0dVar2 == null) {
            i2 = 0;
        } else {
            i2 = x0dVar2.views_count;
        }
        this.a = i2;
        if (i2 < 200) {
            this.q = true;
        }
        if (h9b.v(e0dVar) && !zhf.h(i).p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        if (z2 && (x0dVar = e0dVar.views) != null && x0dVar.reactions_count > 0) {
            this.j = false;
            this.k = true;
            z2 = false;
        }
        if (!z2) {
            this.l = true;
            if (e0dVar.views != null) {
                for (int i3 = 0; i3 < e0dVar.views.recent_viewers.size(); i3++) {
                    Long l = e0dVar.views.recent_viewers.get(i3);
                    long longValue = l.longValue();
                    if (gg7.w1(i).b2(l) != null) {
                        ?? tLObject = new TLObject();
                        tLObject.user_id = longValue;
                        tLObject.date = 0;
                        this.g.add(tLObject);
                    }
                }
            }
        }
    }

    public final void a() {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z;
        if (!this.f) {
            ArrayList arrayList = this.g;
            arrayList.clear();
            j7a j7aVar = this.s;
            boolean z2 = j7aVar.b;
            ArrayList arrayList2 = this.h;
            if (!z2 && TextUtils.isEmpty(j7aVar.c)) {
                arrayList.addAll(arrayList2);
            } else {
                if (!TextUtils.isEmpty(j7aVar.c)) {
                    str = j7aVar.c.trim().toLowerCase();
                    str2 = rf6.D0().S0(str, true, false);
                    str4 = c50.i(" ", str);
                    str3 = c50.i(" ", str2);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                for (int i = 0; i < arrayList2.size(); i++) {
                    s8d b2 = gg7.w1(this.d).b2(Long.valueOf(((s0d) arrayList2.get(i)).user_id));
                    if (j7aVar.b && (b2 == null || !b2.contact)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && str != null) {
                        String lowerCase = uv2.m(0, b2.first_name, b2.last_name).toLowerCase();
                        String p = iif.p(b2);
                        String N3 = pm.N3(lowerCase);
                        if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !N3.startsWith(str2) && !N3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                            z = false;
                        }
                    }
                    if (z) {
                        arrayList.add((s0d) arrayList2.get(i));
                    }
                }
            }
            if (!j7aVar.a) {
                Collections.sort(arrayList, Comparator$CC.comparingInt(new vn((byte) 13)));
            }
        }
    }

    public final int b() {
        ArrayList arrayList;
        if (this.f) {
            arrayList = this.i;
        } else {
            arrayList = this.g;
        }
        return arrayList.size();
    }

    public final void c() {
        if (!this.e && this.m && !this.j) {
            boolean z = this.f;
            int i = 100;
            long j = this.c;
            int i2 = this.d;
            e0d e0dVar = this.b;
            j7a j7aVar = this.s;
            if (z) {
                ?? tLMethod = new TLMethod();
                tLMethod.forwards_first = j7aVar.a;
                tLMethod.id = e0dVar.id;
                tLMethod.peer = gg7.w1(i2).n1(j);
                if (this.l || this.i.size() < 20) {
                    i = 20;
                }
                tLMethod.limit = i;
                tLMethod.offset = this.n;
                this.e = true;
                qe4.b("SelfStoryViewsPage reactions load next " + e0dVar.id + " " + this.l + " offset=" + tLMethod.offset);
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new RequestDelegate(this) {
                    public final t7a b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                        switch (r3) {
                            case 0:
                                final t7a t7aVar = this.b;
                                final int[] iArr = r2;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        String str;
                                        String str2;
                                        boolean z2;
                                        boolean z3;
                                        byte b = r5;
                                        String str3 = " has next ";
                                        String str4 = " response  totalItems ";
                                        int i3 = 0;
                                        jxb jxbVar2 = jxbVar;
                                        TLObject tLObject2 = tLObject;
                                        int[] iArr2 = iArr;
                                        t7a t7aVar2 = t7aVar;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = t7aVar2.r;
                                                e0d e0dVar2 = t7aVar2.b;
                                                int i4 = t7aVar2.d;
                                                ArrayList arrayList2 = t7aVar2.i;
                                                if (iArr2[0] != t7aVar2.o) {
                                                    qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " localId != reqId");
                                                    return;
                                                }
                                                t7aVar2.e = false;
                                                t7aVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    jtd jtdVar = (jtd) tLObject2;
                                                    gg7.w1(i4).o4(jtdVar.users, false);
                                                    gg7.w1(i4).h4(jtdVar.chats, false);
                                                    wi7.c0(i4).s1(jtdVar.users, jtdVar.chats, true, false);
                                                    if (t7aVar2.l) {
                                                        t7aVar2.l = false;
                                                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                                            t7aVar2.p.add(Long.valueOf(nth.n(((o0d) arrayList2.get(i5)).peer_id)));
                                                        }
                                                        arrayList2.clear();
                                                        t7aVar2.h.clear();
                                                    }
                                                    arrayList2.addAll(jtdVar.reactions);
                                                    boolean z4 = true;
                                                    if (!jtdVar.reactions.isEmpty()) {
                                                        t7aVar2.m = true;
                                                    } else {
                                                        t7aVar2.m = false;
                                                    }
                                                    String str5 = jtdVar.next_offset;
                                                    t7aVar2.n = str5;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        t7aVar2.m = false;
                                                    }
                                                    if (e0dVar2.views == null) {
                                                        e0dVar2.views = new x0d();
                                                    }
                                                    int i6 = t7aVar2.a;
                                                    int i7 = jtdVar.count;
                                                    if (i6 == i7) {
                                                        z4 = false;
                                                    }
                                                    t7aVar2.a = i7;
                                                    if (z4) {
                                                        ws7.f(i4).k(334, new Object[0]);
                                                    }
                                                } else {
                                                    if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                        t7aVar2.a = 0;
                                                    }
                                                    t7aVar2.m = false;
                                                }
                                                qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + t7aVar2.m);
                                                while (i3 < arrayList.size()) {
                                                    ((u7a) arrayList.get(i3)).c(t7aVar2);
                                                    i3++;
                                                }
                                                if (arrayList2.size() < 20 && t7aVar2.m) {
                                                    t7aVar2.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList3 = t7aVar2.r;
                                                ArrayList arrayList4 = t7aVar2.h;
                                                int i8 = t7aVar2.d;
                                                e0d e0dVar3 = t7aVar2.b;
                                                ArrayList arrayList5 = t7aVar2.g;
                                                if (iArr2[0] != t7aVar2.o) {
                                                    qe4.b("SelfStoryViewsPage " + e0dVar3.id + " localId != reqId");
                                                    return;
                                                }
                                                t7aVar2.e = false;
                                                t7aVar2.o = -1;
                                                if (tLObject2 == null) {
                                                    str = " has next ";
                                                    str2 = " response  totalItems ";
                                                    if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                        t7aVar2.a = 0;
                                                    }
                                                    t7aVar2.m = false;
                                                } else {
                                                    ltd ltdVar = (ltd) tLObject2;
                                                    bm6 bm6Var = gg7.w1(i8).S1().M;
                                                    if (ltdVar.views != null) {
                                                        int i9 = 0;
                                                        while (i9 < ltdVar.views.size()) {
                                                            s0d s0dVar = ltdVar.views.get(i9);
                                                            String str6 = str3;
                                                            String str7 = str4;
                                                            if (bm6Var.d(s0dVar.user_id)) {
                                                                bm6Var.k(s0dVar.user_id, Boolean.valueOf(s0dVar.blocked_my_stories_from));
                                                            }
                                                            i9++;
                                                            str3 = str6;
                                                            str4 = str7;
                                                        }
                                                    }
                                                    str = str3;
                                                    str2 = str4;
                                                    gg7.w1(i8).o4(ltdVar.users, false);
                                                    gg7.w1(i8).h4(ltdVar.chats, false);
                                                    wi7.c0(i8).s1(ltdVar.users, ltdVar.chats, true, false);
                                                    if (t7aVar2.l) {
                                                        t7aVar2.l = false;
                                                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                                                            t7aVar2.p.add(Long.valueOf(((s0d) arrayList5.get(i10)).user_id));
                                                        }
                                                        arrayList5.clear();
                                                        arrayList4.clear();
                                                    }
                                                    boolean z5 = t7aVar2.q;
                                                    ArrayList<s0d> arrayList6 = ltdVar.views;
                                                    if (z5) {
                                                        arrayList4.addAll(arrayList6);
                                                        t7aVar2.a();
                                                    } else {
                                                        arrayList5.addAll(arrayList6);
                                                    }
                                                    if (!ltdVar.views.isEmpty()) {
                                                        t7aVar2.m = true;
                                                    } else {
                                                        t7aVar2.m = false;
                                                    }
                                                    String str8 = ltdVar.next_offset;
                                                    t7aVar2.n = str8;
                                                    if (TextUtils.isEmpty(str8)) {
                                                        t7aVar2.m = false;
                                                    }
                                                    x0d x0dVar = e0dVar3.views;
                                                    if (x0dVar == null) {
                                                        x0dVar = new x0d();
                                                        e0dVar3.views = x0dVar;
                                                    }
                                                    if (ltdVar.count > x0dVar.views_count) {
                                                        x0dVar.recent_viewers.clear();
                                                        int i11 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, ltdVar.users.size());
                                                            x0d x0dVar2 = e0dVar3.views;
                                                            if (i11 < min) {
                                                                i11 = emg.f(i11, 1, ltdVar.users.get(i11).id, x0dVar2.recent_viewers);
                                                            } else {
                                                                x0dVar2.views_count = ltdVar.count;
                                                                x0dVar = x0dVar2;
                                                                z2 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    int i12 = x0dVar.reactions_count;
                                                    int i13 = ltdVar.reactions_count;
                                                    if (i12 != i13) {
                                                        x0dVar.reactions_count = i13;
                                                        z3 = true;
                                                    } else {
                                                        z3 = z2;
                                                    }
                                                    if (z3) {
                                                        ws7.f(i8).k(334, new Object[0]);
                                                    }
                                                }
                                                qe4.b("SelfStoryViewsPage " + e0dVar3.id + str2 + arrayList5.size() + str + t7aVar2.m);
                                                while (i3 < arrayList3.size()) {
                                                    ((u7a) arrayList3.get(i3)).c(t7aVar2);
                                                    i3++;
                                                }
                                                if (arrayList5.size() < 20 && t7aVar2.m) {
                                                    t7aVar2.c();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final t7a t7aVar2 = this.b;
                                final int[] iArr2 = r2;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        String str;
                                        String str2;
                                        boolean z2;
                                        boolean z3;
                                        byte b = r5;
                                        String str3 = " has next ";
                                        String str4 = " response  totalItems ";
                                        int i3 = 0;
                                        jxb jxbVar2 = jxbVar;
                                        TLObject tLObject2 = tLObject;
                                        int[] iArr22 = iArr2;
                                        t7a t7aVar22 = t7aVar2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = t7aVar22.r;
                                                e0d e0dVar2 = t7aVar22.b;
                                                int i4 = t7aVar22.d;
                                                ArrayList arrayList2 = t7aVar22.i;
                                                if (iArr22[0] != t7aVar22.o) {
                                                    qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " localId != reqId");
                                                    return;
                                                }
                                                t7aVar22.e = false;
                                                t7aVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    jtd jtdVar = (jtd) tLObject2;
                                                    gg7.w1(i4).o4(jtdVar.users, false);
                                                    gg7.w1(i4).h4(jtdVar.chats, false);
                                                    wi7.c0(i4).s1(jtdVar.users, jtdVar.chats, true, false);
                                                    if (t7aVar22.l) {
                                                        t7aVar22.l = false;
                                                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                                            t7aVar22.p.add(Long.valueOf(nth.n(((o0d) arrayList2.get(i5)).peer_id)));
                                                        }
                                                        arrayList2.clear();
                                                        t7aVar22.h.clear();
                                                    }
                                                    arrayList2.addAll(jtdVar.reactions);
                                                    boolean z4 = true;
                                                    if (!jtdVar.reactions.isEmpty()) {
                                                        t7aVar22.m = true;
                                                    } else {
                                                        t7aVar22.m = false;
                                                    }
                                                    String str5 = jtdVar.next_offset;
                                                    t7aVar22.n = str5;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        t7aVar22.m = false;
                                                    }
                                                    if (e0dVar2.views == null) {
                                                        e0dVar2.views = new x0d();
                                                    }
                                                    int i6 = t7aVar22.a;
                                                    int i7 = jtdVar.count;
                                                    if (i6 == i7) {
                                                        z4 = false;
                                                    }
                                                    t7aVar22.a = i7;
                                                    if (z4) {
                                                        ws7.f(i4).k(334, new Object[0]);
                                                    }
                                                } else {
                                                    if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                        t7aVar22.a = 0;
                                                    }
                                                    t7aVar22.m = false;
                                                }
                                                qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + t7aVar22.m);
                                                while (i3 < arrayList.size()) {
                                                    ((u7a) arrayList.get(i3)).c(t7aVar22);
                                                    i3++;
                                                }
                                                if (arrayList2.size() < 20 && t7aVar22.m) {
                                                    t7aVar22.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList3 = t7aVar22.r;
                                                ArrayList arrayList4 = t7aVar22.h;
                                                int i8 = t7aVar22.d;
                                                e0d e0dVar3 = t7aVar22.b;
                                                ArrayList arrayList5 = t7aVar22.g;
                                                if (iArr22[0] != t7aVar22.o) {
                                                    qe4.b("SelfStoryViewsPage " + e0dVar3.id + " localId != reqId");
                                                    return;
                                                }
                                                t7aVar22.e = false;
                                                t7aVar22.o = -1;
                                                if (tLObject2 == null) {
                                                    str = " has next ";
                                                    str2 = " response  totalItems ";
                                                    if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                        t7aVar22.a = 0;
                                                    }
                                                    t7aVar22.m = false;
                                                } else {
                                                    ltd ltdVar = (ltd) tLObject2;
                                                    bm6 bm6Var = gg7.w1(i8).S1().M;
                                                    if (ltdVar.views != null) {
                                                        int i9 = 0;
                                                        while (i9 < ltdVar.views.size()) {
                                                            s0d s0dVar = ltdVar.views.get(i9);
                                                            String str6 = str3;
                                                            String str7 = str4;
                                                            if (bm6Var.d(s0dVar.user_id)) {
                                                                bm6Var.k(s0dVar.user_id, Boolean.valueOf(s0dVar.blocked_my_stories_from));
                                                            }
                                                            i9++;
                                                            str3 = str6;
                                                            str4 = str7;
                                                        }
                                                    }
                                                    str = str3;
                                                    str2 = str4;
                                                    gg7.w1(i8).o4(ltdVar.users, false);
                                                    gg7.w1(i8).h4(ltdVar.chats, false);
                                                    wi7.c0(i8).s1(ltdVar.users, ltdVar.chats, true, false);
                                                    if (t7aVar22.l) {
                                                        t7aVar22.l = false;
                                                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                                                            t7aVar22.p.add(Long.valueOf(((s0d) arrayList5.get(i10)).user_id));
                                                        }
                                                        arrayList5.clear();
                                                        arrayList4.clear();
                                                    }
                                                    boolean z5 = t7aVar22.q;
                                                    ArrayList<s0d> arrayList6 = ltdVar.views;
                                                    if (z5) {
                                                        arrayList4.addAll(arrayList6);
                                                        t7aVar22.a();
                                                    } else {
                                                        arrayList5.addAll(arrayList6);
                                                    }
                                                    if (!ltdVar.views.isEmpty()) {
                                                        t7aVar22.m = true;
                                                    } else {
                                                        t7aVar22.m = false;
                                                    }
                                                    String str8 = ltdVar.next_offset;
                                                    t7aVar22.n = str8;
                                                    if (TextUtils.isEmpty(str8)) {
                                                        t7aVar22.m = false;
                                                    }
                                                    x0d x0dVar = e0dVar3.views;
                                                    if (x0dVar == null) {
                                                        x0dVar = new x0d();
                                                        e0dVar3.views = x0dVar;
                                                    }
                                                    if (ltdVar.count > x0dVar.views_count) {
                                                        x0dVar.recent_viewers.clear();
                                                        int i11 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, ltdVar.users.size());
                                                            x0d x0dVar2 = e0dVar3.views;
                                                            if (i11 < min) {
                                                                i11 = emg.f(i11, 1, ltdVar.users.get(i11).id, x0dVar2.recent_viewers);
                                                            } else {
                                                                x0dVar2.views_count = ltdVar.count;
                                                                x0dVar = x0dVar2;
                                                                z2 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    int i12 = x0dVar.reactions_count;
                                                    int i13 = ltdVar.reactions_count;
                                                    if (i12 != i13) {
                                                        x0dVar.reactions_count = i13;
                                                        z3 = true;
                                                    } else {
                                                        z3 = z2;
                                                    }
                                                    if (z3) {
                                                        ws7.f(i8).k(334, new Object[0]);
                                                    }
                                                }
                                                qe4.b("SelfStoryViewsPage " + e0dVar3.id + str2 + arrayList5.size() + str + t7aVar22.m);
                                                while (i3 < arrayList3.size()) {
                                                    ((u7a) arrayList3.get(i3)).c(t7aVar22);
                                                    i3++;
                                                }
                                                if (arrayList5.size() < 20 && t7aVar22.m) {
                                                    t7aVar22.c();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
                this.o = sendRequest;
                final int[] iArr = {sendRequest};
                return;
            }
            ?? tLMethod2 = new TLMethod();
            tLMethod2.id = e0dVar.id;
            tLMethod2.peer = gg7.w1(i2).n1(j);
            if (this.q) {
                tLMethod2.just_contacts = false;
                tLMethod2.reactions_first = true;
            } else {
                if (!TextUtils.isEmpty(j7aVar.c)) {
                    tLMethod2.q = j7aVar.c;
                }
                tLMethod2.just_contacts = j7aVar.b;
                tLMethod2.reactions_first = j7aVar.a;
            }
            if (this.l || this.g.size() < 20) {
                i = 20;
            }
            tLMethod2.limit = i;
            String str = this.n;
            tLMethod2.offset = str;
            if (str == null) {
                tLMethod2.offset = "";
            }
            this.e = true;
            qe4.b("SelfStoryViewsPage load next " + e0dVar.id + " " + this.l + " offset=" + tLMethod2.offset + " q" + tLMethod2.q + " " + tLMethod2.just_contacts + " " + tLMethod2.reactions_first);
            int sendRequest2 = ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new RequestDelegate(this) {
                public final t7a b;

                {
                    this.b = this;
                }

                @Override
                public final void run(final TLObject tLObject, final jxb jxbVar) {
                    switch (r3) {
                        case 0:
                            final t7a t7aVar = this.b;
                            final int[] iArr2 = r2;
                            pm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    String str2;
                                    String str22;
                                    boolean z2;
                                    boolean z3;
                                    byte b = r5;
                                    String str3 = " has next ";
                                    String str4 = " response  totalItems ";
                                    int i3 = 0;
                                    jxb jxbVar2 = jxbVar;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr22 = iArr2;
                                    t7a t7aVar22 = t7aVar;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = t7aVar22.r;
                                            e0d e0dVar2 = t7aVar22.b;
                                            int i4 = t7aVar22.d;
                                            ArrayList arrayList2 = t7aVar22.i;
                                            if (iArr22[0] != t7aVar22.o) {
                                                qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " localId != reqId");
                                                return;
                                            }
                                            t7aVar22.e = false;
                                            t7aVar22.o = -1;
                                            if (tLObject2 != null) {
                                                jtd jtdVar = (jtd) tLObject2;
                                                gg7.w1(i4).o4(jtdVar.users, false);
                                                gg7.w1(i4).h4(jtdVar.chats, false);
                                                wi7.c0(i4).s1(jtdVar.users, jtdVar.chats, true, false);
                                                if (t7aVar22.l) {
                                                    t7aVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                                        t7aVar22.p.add(Long.valueOf(nth.n(((o0d) arrayList2.get(i5)).peer_id)));
                                                    }
                                                    arrayList2.clear();
                                                    t7aVar22.h.clear();
                                                }
                                                arrayList2.addAll(jtdVar.reactions);
                                                boolean z4 = true;
                                                if (!jtdVar.reactions.isEmpty()) {
                                                    t7aVar22.m = true;
                                                } else {
                                                    t7aVar22.m = false;
                                                }
                                                String str5 = jtdVar.next_offset;
                                                t7aVar22.n = str5;
                                                if (TextUtils.isEmpty(str5)) {
                                                    t7aVar22.m = false;
                                                }
                                                if (e0dVar2.views == null) {
                                                    e0dVar2.views = new x0d();
                                                }
                                                int i6 = t7aVar22.a;
                                                int i7 = jtdVar.count;
                                                if (i6 == i7) {
                                                    z4 = false;
                                                }
                                                t7aVar22.a = i7;
                                                if (z4) {
                                                    ws7.f(i4).k(334, new Object[0]);
                                                }
                                            } else {
                                                if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                    t7aVar22.a = 0;
                                                }
                                                t7aVar22.m = false;
                                            }
                                            qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + t7aVar22.m);
                                            while (i3 < arrayList.size()) {
                                                ((u7a) arrayList.get(i3)).c(t7aVar22);
                                                i3++;
                                            }
                                            if (arrayList2.size() < 20 && t7aVar22.m) {
                                                t7aVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList3 = t7aVar22.r;
                                            ArrayList arrayList4 = t7aVar22.h;
                                            int i8 = t7aVar22.d;
                                            e0d e0dVar3 = t7aVar22.b;
                                            ArrayList arrayList5 = t7aVar22.g;
                                            if (iArr22[0] != t7aVar22.o) {
                                                qe4.b("SelfStoryViewsPage " + e0dVar3.id + " localId != reqId");
                                                return;
                                            }
                                            t7aVar22.e = false;
                                            t7aVar22.o = -1;
                                            if (tLObject2 == null) {
                                                str2 = " has next ";
                                                str22 = " response  totalItems ";
                                                if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                    t7aVar22.a = 0;
                                                }
                                                t7aVar22.m = false;
                                            } else {
                                                ltd ltdVar = (ltd) tLObject2;
                                                bm6 bm6Var = gg7.w1(i8).S1().M;
                                                if (ltdVar.views != null) {
                                                    int i9 = 0;
                                                    while (i9 < ltdVar.views.size()) {
                                                        s0d s0dVar = ltdVar.views.get(i9);
                                                        String str6 = str3;
                                                        String str7 = str4;
                                                        if (bm6Var.d(s0dVar.user_id)) {
                                                            bm6Var.k(s0dVar.user_id, Boolean.valueOf(s0dVar.blocked_my_stories_from));
                                                        }
                                                        i9++;
                                                        str3 = str6;
                                                        str4 = str7;
                                                    }
                                                }
                                                str2 = str3;
                                                str22 = str4;
                                                gg7.w1(i8).o4(ltdVar.users, false);
                                                gg7.w1(i8).h4(ltdVar.chats, false);
                                                wi7.c0(i8).s1(ltdVar.users, ltdVar.chats, true, false);
                                                if (t7aVar22.l) {
                                                    t7aVar22.l = false;
                                                    for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                                                        t7aVar22.p.add(Long.valueOf(((s0d) arrayList5.get(i10)).user_id));
                                                    }
                                                    arrayList5.clear();
                                                    arrayList4.clear();
                                                }
                                                boolean z5 = t7aVar22.q;
                                                ArrayList<s0d> arrayList6 = ltdVar.views;
                                                if (z5) {
                                                    arrayList4.addAll(arrayList6);
                                                    t7aVar22.a();
                                                } else {
                                                    arrayList5.addAll(arrayList6);
                                                }
                                                if (!ltdVar.views.isEmpty()) {
                                                    t7aVar22.m = true;
                                                } else {
                                                    t7aVar22.m = false;
                                                }
                                                String str8 = ltdVar.next_offset;
                                                t7aVar22.n = str8;
                                                if (TextUtils.isEmpty(str8)) {
                                                    t7aVar22.m = false;
                                                }
                                                x0d x0dVar = e0dVar3.views;
                                                if (x0dVar == null) {
                                                    x0dVar = new x0d();
                                                    e0dVar3.views = x0dVar;
                                                }
                                                if (ltdVar.count > x0dVar.views_count) {
                                                    x0dVar.recent_viewers.clear();
                                                    int i11 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, ltdVar.users.size());
                                                        x0d x0dVar2 = e0dVar3.views;
                                                        if (i11 < min) {
                                                            i11 = emg.f(i11, 1, ltdVar.users.get(i11).id, x0dVar2.recent_viewers);
                                                        } else {
                                                            x0dVar2.views_count = ltdVar.count;
                                                            x0dVar = x0dVar2;
                                                            z2 = true;
                                                        }
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                                int i12 = x0dVar.reactions_count;
                                                int i13 = ltdVar.reactions_count;
                                                if (i12 != i13) {
                                                    x0dVar.reactions_count = i13;
                                                    z3 = true;
                                                } else {
                                                    z3 = z2;
                                                }
                                                if (z3) {
                                                    ws7.f(i8).k(334, new Object[0]);
                                                }
                                            }
                                            qe4.b("SelfStoryViewsPage " + e0dVar3.id + str22 + arrayList5.size() + str2 + t7aVar22.m);
                                            while (i3 < arrayList3.size()) {
                                                ((u7a) arrayList3.get(i3)).c(t7aVar22);
                                                i3++;
                                            }
                                            if (arrayList5.size() < 20 && t7aVar22.m) {
                                                t7aVar22.c();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final t7a t7aVar2 = this.b;
                            final int[] iArr22 = r2;
                            pm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    String str2;
                                    String str22;
                                    boolean z2;
                                    boolean z3;
                                    byte b = r5;
                                    String str3 = " has next ";
                                    String str4 = " response  totalItems ";
                                    int i3 = 0;
                                    jxb jxbVar2 = jxbVar;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr222 = iArr22;
                                    t7a t7aVar22 = t7aVar2;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = t7aVar22.r;
                                            e0d e0dVar2 = t7aVar22.b;
                                            int i4 = t7aVar22.d;
                                            ArrayList arrayList2 = t7aVar22.i;
                                            if (iArr222[0] != t7aVar22.o) {
                                                qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " localId != reqId");
                                                return;
                                            }
                                            t7aVar22.e = false;
                                            t7aVar22.o = -1;
                                            if (tLObject2 != null) {
                                                jtd jtdVar = (jtd) tLObject2;
                                                gg7.w1(i4).o4(jtdVar.users, false);
                                                gg7.w1(i4).h4(jtdVar.chats, false);
                                                wi7.c0(i4).s1(jtdVar.users, jtdVar.chats, true, false);
                                                if (t7aVar22.l) {
                                                    t7aVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                                        t7aVar22.p.add(Long.valueOf(nth.n(((o0d) arrayList2.get(i5)).peer_id)));
                                                    }
                                                    arrayList2.clear();
                                                    t7aVar22.h.clear();
                                                }
                                                arrayList2.addAll(jtdVar.reactions);
                                                boolean z4 = true;
                                                if (!jtdVar.reactions.isEmpty()) {
                                                    t7aVar22.m = true;
                                                } else {
                                                    t7aVar22.m = false;
                                                }
                                                String str5 = jtdVar.next_offset;
                                                t7aVar22.n = str5;
                                                if (TextUtils.isEmpty(str5)) {
                                                    t7aVar22.m = false;
                                                }
                                                if (e0dVar2.views == null) {
                                                    e0dVar2.views = new x0d();
                                                }
                                                int i6 = t7aVar22.a;
                                                int i7 = jtdVar.count;
                                                if (i6 == i7) {
                                                    z4 = false;
                                                }
                                                t7aVar22.a = i7;
                                                if (z4) {
                                                    ws7.f(i4).k(334, new Object[0]);
                                                }
                                            } else {
                                                if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                    t7aVar22.a = 0;
                                                }
                                                t7aVar22.m = false;
                                            }
                                            qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + t7aVar22.m);
                                            while (i3 < arrayList.size()) {
                                                ((u7a) arrayList.get(i3)).c(t7aVar22);
                                                i3++;
                                            }
                                            if (arrayList2.size() < 20 && t7aVar22.m) {
                                                t7aVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList3 = t7aVar22.r;
                                            ArrayList arrayList4 = t7aVar22.h;
                                            int i8 = t7aVar22.d;
                                            e0d e0dVar3 = t7aVar22.b;
                                            ArrayList arrayList5 = t7aVar22.g;
                                            if (iArr222[0] != t7aVar22.o) {
                                                qe4.b("SelfStoryViewsPage " + e0dVar3.id + " localId != reqId");
                                                return;
                                            }
                                            t7aVar22.e = false;
                                            t7aVar22.o = -1;
                                            if (tLObject2 == null) {
                                                str2 = " has next ";
                                                str22 = " response  totalItems ";
                                                if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                    t7aVar22.a = 0;
                                                }
                                                t7aVar22.m = false;
                                            } else {
                                                ltd ltdVar = (ltd) tLObject2;
                                                bm6 bm6Var = gg7.w1(i8).S1().M;
                                                if (ltdVar.views != null) {
                                                    int i9 = 0;
                                                    while (i9 < ltdVar.views.size()) {
                                                        s0d s0dVar = ltdVar.views.get(i9);
                                                        String str6 = str3;
                                                        String str7 = str4;
                                                        if (bm6Var.d(s0dVar.user_id)) {
                                                            bm6Var.k(s0dVar.user_id, Boolean.valueOf(s0dVar.blocked_my_stories_from));
                                                        }
                                                        i9++;
                                                        str3 = str6;
                                                        str4 = str7;
                                                    }
                                                }
                                                str2 = str3;
                                                str22 = str4;
                                                gg7.w1(i8).o4(ltdVar.users, false);
                                                gg7.w1(i8).h4(ltdVar.chats, false);
                                                wi7.c0(i8).s1(ltdVar.users, ltdVar.chats, true, false);
                                                if (t7aVar22.l) {
                                                    t7aVar22.l = false;
                                                    for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                                                        t7aVar22.p.add(Long.valueOf(((s0d) arrayList5.get(i10)).user_id));
                                                    }
                                                    arrayList5.clear();
                                                    arrayList4.clear();
                                                }
                                                boolean z5 = t7aVar22.q;
                                                ArrayList<s0d> arrayList6 = ltdVar.views;
                                                if (z5) {
                                                    arrayList4.addAll(arrayList6);
                                                    t7aVar22.a();
                                                } else {
                                                    arrayList5.addAll(arrayList6);
                                                }
                                                if (!ltdVar.views.isEmpty()) {
                                                    t7aVar22.m = true;
                                                } else {
                                                    t7aVar22.m = false;
                                                }
                                                String str8 = ltdVar.next_offset;
                                                t7aVar22.n = str8;
                                                if (TextUtils.isEmpty(str8)) {
                                                    t7aVar22.m = false;
                                                }
                                                x0d x0dVar = e0dVar3.views;
                                                if (x0dVar == null) {
                                                    x0dVar = new x0d();
                                                    e0dVar3.views = x0dVar;
                                                }
                                                if (ltdVar.count > x0dVar.views_count) {
                                                    x0dVar.recent_viewers.clear();
                                                    int i11 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, ltdVar.users.size());
                                                        x0d x0dVar2 = e0dVar3.views;
                                                        if (i11 < min) {
                                                            i11 = emg.f(i11, 1, ltdVar.users.get(i11).id, x0dVar2.recent_viewers);
                                                        } else {
                                                            x0dVar2.views_count = ltdVar.count;
                                                            x0dVar = x0dVar2;
                                                            z2 = true;
                                                        }
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                                int i12 = x0dVar.reactions_count;
                                                int i13 = ltdVar.reactions_count;
                                                if (i12 != i13) {
                                                    x0dVar.reactions_count = i13;
                                                    z3 = true;
                                                } else {
                                                    z3 = z2;
                                                }
                                                if (z3) {
                                                    ws7.f(i8).k(334, new Object[0]);
                                                }
                                            }
                                            qe4.b("SelfStoryViewsPage " + e0dVar3.id + str22 + arrayList5.size() + str2 + t7aVar22.m);
                                            while (i3 < arrayList3.size()) {
                                                ((u7a) arrayList3.get(i3)).c(t7aVar22);
                                                i3++;
                                            }
                                            if (arrayList5.size() < 20 && t7aVar22.m) {
                                                t7aVar22.c();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            return;
                    }
                }
            });
            this.o = sendRequest2;
            final int[] iArr2 = {sendRequest2};
        }
    }

    public final void d() {
        if (this.o >= 0) {
            ConnectionsManager.getInstance(this.d).cancelRequest(this.o, false);
        }
        this.o = -1;
    }

    public final void e(j7a j7aVar, boolean z, boolean z2) {
        j7a j7aVar2 = new j7a();
        j7aVar2.a = j7aVar.a;
        j7aVar2.b = j7aVar.b;
        j7aVar2.c = j7aVar.c;
        int i = 0;
        if (!z) {
            j7aVar2.b = false;
        }
        if (!z2) {
            j7aVar2.a = true;
        }
        j7a j7aVar3 = this.s;
        if (!j7aVar3.equals(j7aVar2)) {
            j7aVar3.a = j7aVar2.a;
            j7aVar3.b = j7aVar2.b;
            j7aVar3.c = j7aVar2.c;
            if (!this.f && this.q) {
                a();
                while (true) {
                    ArrayList arrayList = this.r;
                    if (i < arrayList.size()) {
                        ((u7a) arrayList.get(i)).c(this);
                        i++;
                    } else {
                        return;
                    }
                }
            } else {
                d();
                this.g.clear();
                this.i.clear();
                this.l = true;
                this.e = false;
                this.m = true;
                this.n = "";
                c();
            }
        }
    }
}
