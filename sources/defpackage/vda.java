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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class vda {
    public int a;
    public final TL_stories.StoryItem b;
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
    public final kda s = new kda();

    public vda(int i, long j, TL_stories.StoryItem storyItem) {
        boolean z;
        int i2;
        boolean z2;
        vuc vucVar;
        this.d = i;
        this.b = storyItem;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.c = j;
        vuc vucVar2 = storyItem.views;
        if (vucVar2 == null) {
            i2 = 0;
        } else {
            i2 = vucVar2.views_count;
        }
        this.a = i2;
        if (i2 < 200) {
            this.q = true;
        }
        if (mgb.v(storyItem) && !t9f.h(i).p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        if (z2 && (vucVar = storyItem.views) != null && vucVar.reactions_count > 0) {
            this.j = false;
            this.k = true;
            z2 = false;
        }
        if (!z2) {
            this.l = true;
            if (storyItem.views != null) {
                for (int i3 = 0; i3 < storyItem.views.recent_viewers.size(); i3++) {
                    Long l = storyItem.views.recent_viewers.get(i3);
                    long longValue = l.longValue();
                    if (mk7.w1(i).b2(l) != null) {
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
            kda kdaVar = this.s;
            boolean z2 = kdaVar.b;
            ArrayList arrayList2 = this.h;
            if (!z2 && TextUtils.isEmpty(kdaVar.c)) {
                arrayList.addAll(arrayList2);
            } else {
                if (!TextUtils.isEmpty(kdaVar.c)) {
                    str = kdaVar.c.trim().toLowerCase();
                    str2 = fj6.D0().S0(str, true, false);
                    str4 = h50.i(" ", str);
                    str3 = h50.i(" ", str2);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                for (int i = 0; i < arrayList2.size(); i++) {
                    k2d b2 = mk7.w1(this.d).b2(Long.valueOf(((ruc) arrayList2.get(i)).user_id));
                    if (kdaVar.b && (b2 == null || !b2.contact)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && str != null) {
                        String lowerCase = jx2.m(0, b2.first_name, b2.last_name).toLowerCase();
                        String p = faf.p(b2);
                        String N3 = nm.N3(lowerCase);
                        if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !N3.startsWith(str2) && !N3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                            z = false;
                        }
                    }
                    if (z) {
                        arrayList.add((ruc) arrayList2.get(i));
                    }
                }
            }
            if (!kdaVar.a) {
                Collections.sort(arrayList, Comparator$CC.comparingInt(new tn((byte) 13)));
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
            TL_stories.StoryItem storyItem = this.b;
            kda kdaVar = this.s;
            if (z) {
                ?? tLMethod = new TLMethod();
                tLMethod.forwards_first = kdaVar.a;
                tLMethod.id = storyItem.id;
                tLMethod.peer = mk7.w1(i2).n1(j);
                if (this.l || this.i.size() < 20) {
                    i = 20;
                }
                tLMethod.limit = i;
                tLMethod.offset = this.n;
                this.e = true;
                ug4.b("SelfStoryViewsPage reactions load next " + storyItem.id + " " + this.l + " offset=" + tLMethod.offset);
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new RequestDelegate(this) {
                    public final vda b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                final vda vdaVar = this.b;
                                final int[] iArr = r2;
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3;
                                        TL_stories.StoryItem storyItem2;
                                        boolean z2;
                                        boolean z3;
                                        boolean z4;
                                        boolean z5;
                                        byte b = r5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        TLObject tLObject2 = tLObject;
                                        int[] iArr2 = iArr;
                                        vda vdaVar2 = vdaVar;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = vdaVar2.r;
                                                ArrayList arrayList2 = vdaVar2.h;
                                                int i4 = vdaVar2.d;
                                                TL_stories.StoryItem storyItem3 = vdaVar2.b;
                                                ArrayList arrayList3 = vdaVar2.g;
                                                if (iArr2[0] != vdaVar2.o) {
                                                    ug4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                    return;
                                                }
                                                vdaVar2.e = false;
                                                vdaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    rkd rkdVar = (rkd) tLObject2;
                                                    sp6 sp6Var = mk7.w1(i4).S1().M;
                                                    if (rkdVar.views != null) {
                                                        int i5 = 0;
                                                        while (i5 < rkdVar.views.size()) {
                                                            ruc rucVar = rkdVar.views.get(i5);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (sp6Var.d(rucVar.user_id)) {
                                                                sp6Var.k(rucVar.user_id, Boolean.valueOf(rucVar.blocked_my_stories_from));
                                                            }
                                                            i5++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    mk7.w1(i4).o4(rkdVar.users, false);
                                                    mk7.w1(i4).h4(rkdVar.chats, false);
                                                    cn7.c0(i4).s1(rkdVar.users, rkdVar.chats, true, false);
                                                    if (vdaVar2.l) {
                                                        vdaVar2.l = false;
                                                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                            vdaVar2.p.add(Long.valueOf(((ruc) arrayList3.get(i6)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z6 = vdaVar2.q;
                                                    ArrayList<ruc> arrayList4 = rkdVar.views;
                                                    if (z6) {
                                                        arrayList2.addAll(arrayList4);
                                                        vdaVar2.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (!rkdVar.views.isEmpty()) {
                                                        vdaVar2.m = true;
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                        vdaVar2.m = false;
                                                    }
                                                    String str = rkdVar.next_offset;
                                                    vdaVar2.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        vdaVar2.m = z2;
                                                    }
                                                    vuc vucVar = storyItem2.views;
                                                    if (vucVar == null) {
                                                        vucVar = new vuc();
                                                        storyItem2.views = vucVar;
                                                    }
                                                    if (rkdVar.count > vucVar.views_count) {
                                                        vucVar.recent_viewers.clear();
                                                        int i7 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, rkdVar.users.size());
                                                            vuc vucVar2 = storyItem2.views;
                                                            if (i7 < min) {
                                                                i7 = zkg.f(i7, 1, rkdVar.users.get(i7).id, vucVar2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                vucVar2.views_count = rkdVar.count;
                                                                vucVar = vucVar2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i8 = vucVar.reactions_count;
                                                    int i9 = rkdVar.reactions_count;
                                                    if (i8 != i9) {
                                                        vucVar.reactions_count = i9;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i3 = 0;
                                                        ex7.f(i4).k(334, new Object[0]);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        vdaVar2.a = 0;
                                                    }
                                                    vdaVar2.m = false;
                                                }
                                                ug4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + vdaVar2.m);
                                                for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                    ((wda) arrayList.get(i10)).c(vdaVar2);
                                                }
                                                if (arrayList3.size() < 20 && vdaVar2.m) {
                                                    vdaVar2.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList5 = vdaVar2.r;
                                                TL_stories.StoryItem storyItem5 = vdaVar2.b;
                                                int i11 = vdaVar2.d;
                                                ArrayList arrayList6 = vdaVar2.i;
                                                if (iArr2[0] != vdaVar2.o) {
                                                    ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                    return;
                                                }
                                                vdaVar2.e = false;
                                                vdaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    pkd pkdVar = (pkd) tLObject2;
                                                    mk7.w1(i11).o4(pkdVar.users, false);
                                                    mk7.w1(i11).h4(pkdVar.chats, false);
                                                    cn7.c0(i11).s1(pkdVar.users, pkdVar.chats, true, false);
                                                    if (vdaVar2.l) {
                                                        vdaVar2.l = false;
                                                        for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                            vdaVar2.p.add(Long.valueOf(gj3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        vdaVar2.h.clear();
                                                    }
                                                    arrayList6.addAll(pkdVar.reactions);
                                                    if (!pkdVar.reactions.isEmpty()) {
                                                        vdaVar2.m = true;
                                                    } else {
                                                        vdaVar2.m = false;
                                                    }
                                                    String str2 = pkdVar.next_offset;
                                                    vdaVar2.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        vdaVar2.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new vuc();
                                                    }
                                                    int i13 = vdaVar2.a;
                                                    int i14 = pkdVar.count;
                                                    if (i13 != i14) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    vdaVar2.a = i14;
                                                    if (z5) {
                                                        ex7.f(i11).k(334, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        vdaVar2.a = 0;
                                                    }
                                                    vdaVar2.m = false;
                                                }
                                                ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + vdaVar2.m);
                                                for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                    ((wda) arrayList5.get(i15)).c(vdaVar2);
                                                }
                                                if (arrayList6.size() < 20 && vdaVar2.m) {
                                                    vdaVar2.c();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final vda vdaVar2 = this.b;
                                final int[] iArr2 = r2;
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3;
                                        TL_stories.StoryItem storyItem2;
                                        boolean z2;
                                        boolean z3;
                                        boolean z4;
                                        boolean z5;
                                        byte b = r5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        TLObject tLObject2 = tLObject;
                                        int[] iArr22 = iArr2;
                                        vda vdaVar22 = vdaVar2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = vdaVar22.r;
                                                ArrayList arrayList2 = vdaVar22.h;
                                                int i4 = vdaVar22.d;
                                                TL_stories.StoryItem storyItem3 = vdaVar22.b;
                                                ArrayList arrayList3 = vdaVar22.g;
                                                if (iArr22[0] != vdaVar22.o) {
                                                    ug4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                    return;
                                                }
                                                vdaVar22.e = false;
                                                vdaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    rkd rkdVar = (rkd) tLObject2;
                                                    sp6 sp6Var = mk7.w1(i4).S1().M;
                                                    if (rkdVar.views != null) {
                                                        int i5 = 0;
                                                        while (i5 < rkdVar.views.size()) {
                                                            ruc rucVar = rkdVar.views.get(i5);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (sp6Var.d(rucVar.user_id)) {
                                                                sp6Var.k(rucVar.user_id, Boolean.valueOf(rucVar.blocked_my_stories_from));
                                                            }
                                                            i5++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    mk7.w1(i4).o4(rkdVar.users, false);
                                                    mk7.w1(i4).h4(rkdVar.chats, false);
                                                    cn7.c0(i4).s1(rkdVar.users, rkdVar.chats, true, false);
                                                    if (vdaVar22.l) {
                                                        vdaVar22.l = false;
                                                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                            vdaVar22.p.add(Long.valueOf(((ruc) arrayList3.get(i6)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z6 = vdaVar22.q;
                                                    ArrayList<ruc> arrayList4 = rkdVar.views;
                                                    if (z6) {
                                                        arrayList2.addAll(arrayList4);
                                                        vdaVar22.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (!rkdVar.views.isEmpty()) {
                                                        vdaVar22.m = true;
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                        vdaVar22.m = false;
                                                    }
                                                    String str = rkdVar.next_offset;
                                                    vdaVar22.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        vdaVar22.m = z2;
                                                    }
                                                    vuc vucVar = storyItem2.views;
                                                    if (vucVar == null) {
                                                        vucVar = new vuc();
                                                        storyItem2.views = vucVar;
                                                    }
                                                    if (rkdVar.count > vucVar.views_count) {
                                                        vucVar.recent_viewers.clear();
                                                        int i7 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, rkdVar.users.size());
                                                            vuc vucVar2 = storyItem2.views;
                                                            if (i7 < min) {
                                                                i7 = zkg.f(i7, 1, rkdVar.users.get(i7).id, vucVar2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                vucVar2.views_count = rkdVar.count;
                                                                vucVar = vucVar2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i8 = vucVar.reactions_count;
                                                    int i9 = rkdVar.reactions_count;
                                                    if (i8 != i9) {
                                                        vucVar.reactions_count = i9;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i3 = 0;
                                                        ex7.f(i4).k(334, new Object[0]);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        vdaVar22.a = 0;
                                                    }
                                                    vdaVar22.m = false;
                                                }
                                                ug4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + vdaVar22.m);
                                                for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                    ((wda) arrayList.get(i10)).c(vdaVar22);
                                                }
                                                if (arrayList3.size() < 20 && vdaVar22.m) {
                                                    vdaVar22.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList5 = vdaVar22.r;
                                                TL_stories.StoryItem storyItem5 = vdaVar22.b;
                                                int i11 = vdaVar22.d;
                                                ArrayList arrayList6 = vdaVar22.i;
                                                if (iArr22[0] != vdaVar22.o) {
                                                    ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                    return;
                                                }
                                                vdaVar22.e = false;
                                                vdaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    pkd pkdVar = (pkd) tLObject2;
                                                    mk7.w1(i11).o4(pkdVar.users, false);
                                                    mk7.w1(i11).h4(pkdVar.chats, false);
                                                    cn7.c0(i11).s1(pkdVar.users, pkdVar.chats, true, false);
                                                    if (vdaVar22.l) {
                                                        vdaVar22.l = false;
                                                        for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                            vdaVar22.p.add(Long.valueOf(gj3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        vdaVar22.h.clear();
                                                    }
                                                    arrayList6.addAll(pkdVar.reactions);
                                                    if (!pkdVar.reactions.isEmpty()) {
                                                        vdaVar22.m = true;
                                                    } else {
                                                        vdaVar22.m = false;
                                                    }
                                                    String str2 = pkdVar.next_offset;
                                                    vdaVar22.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        vdaVar22.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new vuc();
                                                    }
                                                    int i13 = vdaVar22.a;
                                                    int i14 = pkdVar.count;
                                                    if (i13 != i14) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    vdaVar22.a = i14;
                                                    if (z5) {
                                                        ex7.f(i11).k(334, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        vdaVar22.a = 0;
                                                    }
                                                    vdaVar22.m = false;
                                                }
                                                ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + vdaVar22.m);
                                                for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                    ((wda) arrayList5.get(i15)).c(vdaVar22);
                                                }
                                                if (arrayList6.size() < 20 && vdaVar22.m) {
                                                    vdaVar22.c();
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
            tLMethod2.id = storyItem.id;
            tLMethod2.peer = mk7.w1(i2).n1(j);
            if (this.q) {
                tLMethod2.just_contacts = false;
                tLMethod2.reactions_first = true;
            } else {
                if (!TextUtils.isEmpty(kdaVar.c)) {
                    tLMethod2.q = kdaVar.c;
                }
                tLMethod2.just_contacts = kdaVar.b;
                tLMethod2.reactions_first = kdaVar.a;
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
            ug4.b("SelfStoryViewsPage load next " + storyItem.id + " " + this.l + " offset=" + tLMethod2.offset + " q" + tLMethod2.q + " " + tLMethod2.just_contacts + " " + tLMethod2.reactions_first);
            int sendRequest2 = ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new RequestDelegate(this) {
                public final vda b;

                {
                    this.b = this;
                }

                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (r3) {
                        case 0:
                            final vda vdaVar = this.b;
                            final int[] iArr2 = r2;
                            nm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    int i3;
                                    TL_stories.StoryItem storyItem2;
                                    boolean z2;
                                    boolean z3;
                                    boolean z4;
                                    boolean z5;
                                    byte b = r5;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr22 = iArr2;
                                    vda vdaVar22 = vdaVar;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = vdaVar22.r;
                                            ArrayList arrayList2 = vdaVar22.h;
                                            int i4 = vdaVar22.d;
                                            TL_stories.StoryItem storyItem3 = vdaVar22.b;
                                            ArrayList arrayList3 = vdaVar22.g;
                                            if (iArr22[0] != vdaVar22.o) {
                                                ug4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                return;
                                            }
                                            vdaVar22.e = false;
                                            vdaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                rkd rkdVar = (rkd) tLObject2;
                                                sp6 sp6Var = mk7.w1(i4).S1().M;
                                                if (rkdVar.views != null) {
                                                    int i5 = 0;
                                                    while (i5 < rkdVar.views.size()) {
                                                        ruc rucVar = rkdVar.views.get(i5);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (sp6Var.d(rucVar.user_id)) {
                                                            sp6Var.k(rucVar.user_id, Boolean.valueOf(rucVar.blocked_my_stories_from));
                                                        }
                                                        i5++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                mk7.w1(i4).o4(rkdVar.users, false);
                                                mk7.w1(i4).h4(rkdVar.chats, false);
                                                cn7.c0(i4).s1(rkdVar.users, rkdVar.chats, true, false);
                                                if (vdaVar22.l) {
                                                    vdaVar22.l = false;
                                                    for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                        vdaVar22.p.add(Long.valueOf(((ruc) arrayList3.get(i6)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z6 = vdaVar22.q;
                                                ArrayList<ruc> arrayList4 = rkdVar.views;
                                                if (z6) {
                                                    arrayList2.addAll(arrayList4);
                                                    vdaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (!rkdVar.views.isEmpty()) {
                                                    vdaVar22.m = true;
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                    vdaVar22.m = false;
                                                }
                                                String str2 = rkdVar.next_offset;
                                                vdaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    vdaVar22.m = z2;
                                                }
                                                vuc vucVar = storyItem2.views;
                                                if (vucVar == null) {
                                                    vucVar = new vuc();
                                                    storyItem2.views = vucVar;
                                                }
                                                if (rkdVar.count > vucVar.views_count) {
                                                    vucVar.recent_viewers.clear();
                                                    int i7 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, rkdVar.users.size());
                                                        vuc vucVar2 = storyItem2.views;
                                                        if (i7 < min) {
                                                            i7 = zkg.f(i7, 1, rkdVar.users.get(i7).id, vucVar2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            vucVar2.views_count = rkdVar.count;
                                                            vucVar = vucVar2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i8 = vucVar.reactions_count;
                                                int i9 = rkdVar.reactions_count;
                                                if (i8 != i9) {
                                                    vucVar.reactions_count = i9;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i3 = 0;
                                                    ex7.f(i4).k(334, new Object[0]);
                                                } else {
                                                    i3 = 0;
                                                }
                                            } else {
                                                i3 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    vdaVar22.a = 0;
                                                }
                                                vdaVar22.m = false;
                                            }
                                            ug4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + vdaVar22.m);
                                            for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                ((wda) arrayList.get(i10)).c(vdaVar22);
                                            }
                                            if (arrayList3.size() < 20 && vdaVar22.m) {
                                                vdaVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = vdaVar22.r;
                                            TL_stories.StoryItem storyItem5 = vdaVar22.b;
                                            int i11 = vdaVar22.d;
                                            ArrayList arrayList6 = vdaVar22.i;
                                            if (iArr22[0] != vdaVar22.o) {
                                                ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                return;
                                            }
                                            vdaVar22.e = false;
                                            vdaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                pkd pkdVar = (pkd) tLObject2;
                                                mk7.w1(i11).o4(pkdVar.users, false);
                                                mk7.w1(i11).h4(pkdVar.chats, false);
                                                cn7.c0(i11).s1(pkdVar.users, pkdVar.chats, true, false);
                                                if (vdaVar22.l) {
                                                    vdaVar22.l = false;
                                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                        vdaVar22.p.add(Long.valueOf(gj3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    vdaVar22.h.clear();
                                                }
                                                arrayList6.addAll(pkdVar.reactions);
                                                if (!pkdVar.reactions.isEmpty()) {
                                                    vdaVar22.m = true;
                                                } else {
                                                    vdaVar22.m = false;
                                                }
                                                String str22 = pkdVar.next_offset;
                                                vdaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    vdaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new vuc();
                                                }
                                                int i13 = vdaVar22.a;
                                                int i14 = pkdVar.count;
                                                if (i13 != i14) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                vdaVar22.a = i14;
                                                if (z5) {
                                                    ex7.f(i11).k(334, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    vdaVar22.a = 0;
                                                }
                                                vdaVar22.m = false;
                                            }
                                            ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + vdaVar22.m);
                                            for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                ((wda) arrayList5.get(i15)).c(vdaVar22);
                                            }
                                            if (arrayList6.size() < 20 && vdaVar22.m) {
                                                vdaVar22.c();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final vda vdaVar2 = this.b;
                            final int[] iArr22 = r2;
                            nm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    int i3;
                                    TL_stories.StoryItem storyItem2;
                                    boolean z2;
                                    boolean z3;
                                    boolean z4;
                                    boolean z5;
                                    byte b = r5;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr222 = iArr22;
                                    vda vdaVar22 = vdaVar2;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = vdaVar22.r;
                                            ArrayList arrayList2 = vdaVar22.h;
                                            int i4 = vdaVar22.d;
                                            TL_stories.StoryItem storyItem3 = vdaVar22.b;
                                            ArrayList arrayList3 = vdaVar22.g;
                                            if (iArr222[0] != vdaVar22.o) {
                                                ug4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                return;
                                            }
                                            vdaVar22.e = false;
                                            vdaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                rkd rkdVar = (rkd) tLObject2;
                                                sp6 sp6Var = mk7.w1(i4).S1().M;
                                                if (rkdVar.views != null) {
                                                    int i5 = 0;
                                                    while (i5 < rkdVar.views.size()) {
                                                        ruc rucVar = rkdVar.views.get(i5);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (sp6Var.d(rucVar.user_id)) {
                                                            sp6Var.k(rucVar.user_id, Boolean.valueOf(rucVar.blocked_my_stories_from));
                                                        }
                                                        i5++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                mk7.w1(i4).o4(rkdVar.users, false);
                                                mk7.w1(i4).h4(rkdVar.chats, false);
                                                cn7.c0(i4).s1(rkdVar.users, rkdVar.chats, true, false);
                                                if (vdaVar22.l) {
                                                    vdaVar22.l = false;
                                                    for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                        vdaVar22.p.add(Long.valueOf(((ruc) arrayList3.get(i6)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z6 = vdaVar22.q;
                                                ArrayList<ruc> arrayList4 = rkdVar.views;
                                                if (z6) {
                                                    arrayList2.addAll(arrayList4);
                                                    vdaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (!rkdVar.views.isEmpty()) {
                                                    vdaVar22.m = true;
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                    vdaVar22.m = false;
                                                }
                                                String str2 = rkdVar.next_offset;
                                                vdaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    vdaVar22.m = z2;
                                                }
                                                vuc vucVar = storyItem2.views;
                                                if (vucVar == null) {
                                                    vucVar = new vuc();
                                                    storyItem2.views = vucVar;
                                                }
                                                if (rkdVar.count > vucVar.views_count) {
                                                    vucVar.recent_viewers.clear();
                                                    int i7 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, rkdVar.users.size());
                                                        vuc vucVar2 = storyItem2.views;
                                                        if (i7 < min) {
                                                            i7 = zkg.f(i7, 1, rkdVar.users.get(i7).id, vucVar2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            vucVar2.views_count = rkdVar.count;
                                                            vucVar = vucVar2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i8 = vucVar.reactions_count;
                                                int i9 = rkdVar.reactions_count;
                                                if (i8 != i9) {
                                                    vucVar.reactions_count = i9;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i3 = 0;
                                                    ex7.f(i4).k(334, new Object[0]);
                                                } else {
                                                    i3 = 0;
                                                }
                                            } else {
                                                i3 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    vdaVar22.a = 0;
                                                }
                                                vdaVar22.m = false;
                                            }
                                            ug4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + vdaVar22.m);
                                            for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                ((wda) arrayList.get(i10)).c(vdaVar22);
                                            }
                                            if (arrayList3.size() < 20 && vdaVar22.m) {
                                                vdaVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = vdaVar22.r;
                                            TL_stories.StoryItem storyItem5 = vdaVar22.b;
                                            int i11 = vdaVar22.d;
                                            ArrayList arrayList6 = vdaVar22.i;
                                            if (iArr222[0] != vdaVar22.o) {
                                                ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                return;
                                            }
                                            vdaVar22.e = false;
                                            vdaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                pkd pkdVar = (pkd) tLObject2;
                                                mk7.w1(i11).o4(pkdVar.users, false);
                                                mk7.w1(i11).h4(pkdVar.chats, false);
                                                cn7.c0(i11).s1(pkdVar.users, pkdVar.chats, true, false);
                                                if (vdaVar22.l) {
                                                    vdaVar22.l = false;
                                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                        vdaVar22.p.add(Long.valueOf(gj3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    vdaVar22.h.clear();
                                                }
                                                arrayList6.addAll(pkdVar.reactions);
                                                if (!pkdVar.reactions.isEmpty()) {
                                                    vdaVar22.m = true;
                                                } else {
                                                    vdaVar22.m = false;
                                                }
                                                String str22 = pkdVar.next_offset;
                                                vdaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    vdaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new vuc();
                                                }
                                                int i13 = vdaVar22.a;
                                                int i14 = pkdVar.count;
                                                if (i13 != i14) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                vdaVar22.a = i14;
                                                if (z5) {
                                                    ex7.f(i11).k(334, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    vdaVar22.a = 0;
                                                }
                                                vdaVar22.m = false;
                                            }
                                            ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + vdaVar22.m);
                                            for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                ((wda) arrayList5.get(i15)).c(vdaVar22);
                                            }
                                            if (arrayList6.size() < 20 && vdaVar22.m) {
                                                vdaVar22.c();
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

    public final void e(kda kdaVar, boolean z, boolean z2) {
        kda kdaVar2 = new kda();
        kdaVar2.a = kdaVar.a;
        kdaVar2.b = kdaVar.b;
        kdaVar2.c = kdaVar.c;
        int i = 0;
        if (!z) {
            kdaVar2.b = false;
        }
        if (!z2) {
            kdaVar2.a = true;
        }
        kda kdaVar3 = this.s;
        if (!kdaVar3.equals(kdaVar2)) {
            kdaVar3.a = kdaVar2.a;
            kdaVar3.b = kdaVar2.b;
            kdaVar3.c = kdaVar2.c;
            if (!this.f && this.q) {
                a();
                while (true) {
                    ArrayList arrayList = this.r;
                    if (i < arrayList.size()) {
                        ((wda) arrayList.get(i)).c(this);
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
