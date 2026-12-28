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
public final class bca {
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
    public final qba s = new qba();

    public bca(int i, long j, TL_stories.StoryItem storyItem) {
        boolean z;
        int i2;
        boolean z2;
        dsc dscVar;
        this.d = i;
        this.b = storyItem;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.c = j;
        dsc dscVar2 = storyItem.views;
        if (dscVar2 == null) {
            i2 = 0;
        } else {
            i2 = dscVar2.views_count;
        }
        this.a = i2;
        if (i2 < 200) {
            this.q = true;
        }
        if (teb.v(storyItem) && !b6f.h(i).p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        if (z2 && (dscVar = storyItem.views) != null && dscVar.reactions_count > 0) {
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
                    if (gj7.w1(i).b2(l) != null) {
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
            qba qbaVar = this.s;
            boolean z2 = qbaVar.b;
            ArrayList arrayList2 = this.h;
            if (!z2 && TextUtils.isEmpty(qbaVar.c)) {
                arrayList.addAll(arrayList2);
            } else {
                if (!TextUtils.isEmpty(qbaVar.c)) {
                    str = qbaVar.c.trim().toLowerCase();
                    str2 = ki6.D0().S0(str, true, false);
                    str4 = h50.i(" ", str);
                    str3 = h50.i(" ", str2);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                for (int i = 0; i < arrayList2.size(); i++) {
                    qzc b2 = gj7.w1(this.d).b2(Long.valueOf(((zrc) arrayList2.get(i)).user_id));
                    if (qbaVar.b && (b2 == null || !b2.contact)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && str != null) {
                        String lowerCase = hx2.m(0, b2.first_name, b2.last_name).toLowerCase();
                        String p = n6f.p(b2);
                        String N3 = nm.N3(lowerCase);
                        if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !N3.startsWith(str2) && !N3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                            z = false;
                        }
                    }
                    if (z) {
                        arrayList.add((zrc) arrayList2.get(i));
                    }
                }
            }
            if (!qbaVar.a) {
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
            qba qbaVar = this.s;
            if (z) {
                ?? tLMethod = new TLMethod();
                tLMethod.forwards_first = qbaVar.a;
                tLMethod.id = storyItem.id;
                tLMethod.peer = gj7.w1(i2).n1(j);
                if (this.l || this.i.size() < 20) {
                    i = 20;
                }
                tLMethod.limit = i;
                tLMethod.offset = this.n;
                this.e = true;
                tg4.b("SelfStoryViewsPage reactions load next " + storyItem.id + " " + this.l + " offset=" + tLMethod.offset);
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new RequestDelegate(this) {
                    public final bca b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                final bca bcaVar = this.b;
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
                                        bca bcaVar2 = bcaVar;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = bcaVar2.r;
                                                ArrayList arrayList2 = bcaVar2.h;
                                                int i4 = bcaVar2.d;
                                                TL_stories.StoryItem storyItem3 = bcaVar2.b;
                                                ArrayList arrayList3 = bcaVar2.g;
                                                if (iArr2[0] != bcaVar2.o) {
                                                    tg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                    return;
                                                }
                                                bcaVar2.e = false;
                                                bcaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    xhd xhdVar = (xhd) tLObject2;
                                                    xo6 xo6Var = gj7.w1(i4).S1().M;
                                                    if (xhdVar.views != null) {
                                                        int i5 = 0;
                                                        while (i5 < xhdVar.views.size()) {
                                                            zrc zrcVar = xhdVar.views.get(i5);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (xo6Var.d(zrcVar.user_id)) {
                                                                xo6Var.k(zrcVar.user_id, Boolean.valueOf(zrcVar.blocked_my_stories_from));
                                                            }
                                                            i5++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    gj7.w1(i4).q4(xhdVar.users, false);
                                                    gj7.w1(i4).j4(xhdVar.chats, false);
                                                    xl7.b0(i4).r1(xhdVar.users, xhdVar.chats, true, false);
                                                    if (bcaVar2.l) {
                                                        bcaVar2.l = false;
                                                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                            bcaVar2.p.add(Long.valueOf(((zrc) arrayList3.get(i6)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z6 = bcaVar2.q;
                                                    ArrayList<zrc> arrayList4 = xhdVar.views;
                                                    if (z6) {
                                                        arrayList2.addAll(arrayList4);
                                                        bcaVar2.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (!xhdVar.views.isEmpty()) {
                                                        bcaVar2.m = true;
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                        bcaVar2.m = false;
                                                    }
                                                    String str = xhdVar.next_offset;
                                                    bcaVar2.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        bcaVar2.m = z2;
                                                    }
                                                    dsc dscVar = storyItem2.views;
                                                    if (dscVar == null) {
                                                        dscVar = new dsc();
                                                        storyItem2.views = dscVar;
                                                    }
                                                    if (xhdVar.count > dscVar.views_count) {
                                                        dscVar.recent_viewers.clear();
                                                        int i7 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, xhdVar.users.size());
                                                            dsc dscVar2 = storyItem2.views;
                                                            if (i7 < min) {
                                                                i7 = fhg.f(i7, 1, xhdVar.users.get(i7).id, dscVar2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                dscVar2.views_count = xhdVar.count;
                                                                dscVar = dscVar2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i8 = dscVar.reactions_count;
                                                    int i9 = xhdVar.reactions_count;
                                                    if (i8 != i9) {
                                                        dscVar.reactions_count = i9;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i3 = 0;
                                                        yv7.f(i4).k(334, new Object[0]);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bcaVar2.a = 0;
                                                    }
                                                    bcaVar2.m = false;
                                                }
                                                tg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bcaVar2.m);
                                                for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                    ((cca) arrayList.get(i10)).c(bcaVar2);
                                                }
                                                if (arrayList3.size() < 20 && bcaVar2.m) {
                                                    bcaVar2.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList5 = bcaVar2.r;
                                                TL_stories.StoryItem storyItem5 = bcaVar2.b;
                                                int i11 = bcaVar2.d;
                                                ArrayList arrayList6 = bcaVar2.i;
                                                if (iArr2[0] != bcaVar2.o) {
                                                    tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                    return;
                                                }
                                                bcaVar2.e = false;
                                                bcaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    vhd vhdVar = (vhd) tLObject2;
                                                    gj7.w1(i11).q4(vhdVar.users, false);
                                                    gj7.w1(i11).j4(vhdVar.chats, false);
                                                    xl7.b0(i11).r1(vhdVar.users, vhdVar.chats, true, false);
                                                    if (bcaVar2.l) {
                                                        bcaVar2.l = false;
                                                        for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                            bcaVar2.p.add(Long.valueOf(fj3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        bcaVar2.h.clear();
                                                    }
                                                    arrayList6.addAll(vhdVar.reactions);
                                                    if (!vhdVar.reactions.isEmpty()) {
                                                        bcaVar2.m = true;
                                                    } else {
                                                        bcaVar2.m = false;
                                                    }
                                                    String str2 = vhdVar.next_offset;
                                                    bcaVar2.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        bcaVar2.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new dsc();
                                                    }
                                                    int i13 = bcaVar2.a;
                                                    int i14 = vhdVar.count;
                                                    if (i13 != i14) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    bcaVar2.a = i14;
                                                    if (z5) {
                                                        yv7.f(i11).k(334, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bcaVar2.a = 0;
                                                    }
                                                    bcaVar2.m = false;
                                                }
                                                tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bcaVar2.m);
                                                for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                    ((cca) arrayList5.get(i15)).c(bcaVar2);
                                                }
                                                if (arrayList6.size() < 20 && bcaVar2.m) {
                                                    bcaVar2.c();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final bca bcaVar2 = this.b;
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
                                        bca bcaVar22 = bcaVar2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = bcaVar22.r;
                                                ArrayList arrayList2 = bcaVar22.h;
                                                int i4 = bcaVar22.d;
                                                TL_stories.StoryItem storyItem3 = bcaVar22.b;
                                                ArrayList arrayList3 = bcaVar22.g;
                                                if (iArr22[0] != bcaVar22.o) {
                                                    tg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                    return;
                                                }
                                                bcaVar22.e = false;
                                                bcaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    xhd xhdVar = (xhd) tLObject2;
                                                    xo6 xo6Var = gj7.w1(i4).S1().M;
                                                    if (xhdVar.views != null) {
                                                        int i5 = 0;
                                                        while (i5 < xhdVar.views.size()) {
                                                            zrc zrcVar = xhdVar.views.get(i5);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (xo6Var.d(zrcVar.user_id)) {
                                                                xo6Var.k(zrcVar.user_id, Boolean.valueOf(zrcVar.blocked_my_stories_from));
                                                            }
                                                            i5++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    gj7.w1(i4).q4(xhdVar.users, false);
                                                    gj7.w1(i4).j4(xhdVar.chats, false);
                                                    xl7.b0(i4).r1(xhdVar.users, xhdVar.chats, true, false);
                                                    if (bcaVar22.l) {
                                                        bcaVar22.l = false;
                                                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                            bcaVar22.p.add(Long.valueOf(((zrc) arrayList3.get(i6)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z6 = bcaVar22.q;
                                                    ArrayList<zrc> arrayList4 = xhdVar.views;
                                                    if (z6) {
                                                        arrayList2.addAll(arrayList4);
                                                        bcaVar22.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (!xhdVar.views.isEmpty()) {
                                                        bcaVar22.m = true;
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                        bcaVar22.m = false;
                                                    }
                                                    String str = xhdVar.next_offset;
                                                    bcaVar22.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        bcaVar22.m = z2;
                                                    }
                                                    dsc dscVar = storyItem2.views;
                                                    if (dscVar == null) {
                                                        dscVar = new dsc();
                                                        storyItem2.views = dscVar;
                                                    }
                                                    if (xhdVar.count > dscVar.views_count) {
                                                        dscVar.recent_viewers.clear();
                                                        int i7 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, xhdVar.users.size());
                                                            dsc dscVar2 = storyItem2.views;
                                                            if (i7 < min) {
                                                                i7 = fhg.f(i7, 1, xhdVar.users.get(i7).id, dscVar2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                dscVar2.views_count = xhdVar.count;
                                                                dscVar = dscVar2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i8 = dscVar.reactions_count;
                                                    int i9 = xhdVar.reactions_count;
                                                    if (i8 != i9) {
                                                        dscVar.reactions_count = i9;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i3 = 0;
                                                        yv7.f(i4).k(334, new Object[0]);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bcaVar22.a = 0;
                                                    }
                                                    bcaVar22.m = false;
                                                }
                                                tg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bcaVar22.m);
                                                for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                    ((cca) arrayList.get(i10)).c(bcaVar22);
                                                }
                                                if (arrayList3.size() < 20 && bcaVar22.m) {
                                                    bcaVar22.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList5 = bcaVar22.r;
                                                TL_stories.StoryItem storyItem5 = bcaVar22.b;
                                                int i11 = bcaVar22.d;
                                                ArrayList arrayList6 = bcaVar22.i;
                                                if (iArr22[0] != bcaVar22.o) {
                                                    tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                    return;
                                                }
                                                bcaVar22.e = false;
                                                bcaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    vhd vhdVar = (vhd) tLObject2;
                                                    gj7.w1(i11).q4(vhdVar.users, false);
                                                    gj7.w1(i11).j4(vhdVar.chats, false);
                                                    xl7.b0(i11).r1(vhdVar.users, vhdVar.chats, true, false);
                                                    if (bcaVar22.l) {
                                                        bcaVar22.l = false;
                                                        for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                            bcaVar22.p.add(Long.valueOf(fj3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        bcaVar22.h.clear();
                                                    }
                                                    arrayList6.addAll(vhdVar.reactions);
                                                    if (!vhdVar.reactions.isEmpty()) {
                                                        bcaVar22.m = true;
                                                    } else {
                                                        bcaVar22.m = false;
                                                    }
                                                    String str2 = vhdVar.next_offset;
                                                    bcaVar22.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        bcaVar22.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new dsc();
                                                    }
                                                    int i13 = bcaVar22.a;
                                                    int i14 = vhdVar.count;
                                                    if (i13 != i14) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    bcaVar22.a = i14;
                                                    if (z5) {
                                                        yv7.f(i11).k(334, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bcaVar22.a = 0;
                                                    }
                                                    bcaVar22.m = false;
                                                }
                                                tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bcaVar22.m);
                                                for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                    ((cca) arrayList5.get(i15)).c(bcaVar22);
                                                }
                                                if (arrayList6.size() < 20 && bcaVar22.m) {
                                                    bcaVar22.c();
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
            tLMethod2.peer = gj7.w1(i2).n1(j);
            if (this.q) {
                tLMethod2.just_contacts = false;
                tLMethod2.reactions_first = true;
            } else {
                if (!TextUtils.isEmpty(qbaVar.c)) {
                    tLMethod2.q = qbaVar.c;
                }
                tLMethod2.just_contacts = qbaVar.b;
                tLMethod2.reactions_first = qbaVar.a;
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
            tg4.b("SelfStoryViewsPage load next " + storyItem.id + " " + this.l + " offset=" + tLMethod2.offset + " q" + tLMethod2.q + " " + tLMethod2.just_contacts + " " + tLMethod2.reactions_first);
            int sendRequest2 = ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new RequestDelegate(this) {
                public final bca b;

                {
                    this.b = this;
                }

                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (r3) {
                        case 0:
                            final bca bcaVar = this.b;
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
                                    bca bcaVar22 = bcaVar;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = bcaVar22.r;
                                            ArrayList arrayList2 = bcaVar22.h;
                                            int i4 = bcaVar22.d;
                                            TL_stories.StoryItem storyItem3 = bcaVar22.b;
                                            ArrayList arrayList3 = bcaVar22.g;
                                            if (iArr22[0] != bcaVar22.o) {
                                                tg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                return;
                                            }
                                            bcaVar22.e = false;
                                            bcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                xhd xhdVar = (xhd) tLObject2;
                                                xo6 xo6Var = gj7.w1(i4).S1().M;
                                                if (xhdVar.views != null) {
                                                    int i5 = 0;
                                                    while (i5 < xhdVar.views.size()) {
                                                        zrc zrcVar = xhdVar.views.get(i5);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (xo6Var.d(zrcVar.user_id)) {
                                                            xo6Var.k(zrcVar.user_id, Boolean.valueOf(zrcVar.blocked_my_stories_from));
                                                        }
                                                        i5++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                gj7.w1(i4).q4(xhdVar.users, false);
                                                gj7.w1(i4).j4(xhdVar.chats, false);
                                                xl7.b0(i4).r1(xhdVar.users, xhdVar.chats, true, false);
                                                if (bcaVar22.l) {
                                                    bcaVar22.l = false;
                                                    for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                        bcaVar22.p.add(Long.valueOf(((zrc) arrayList3.get(i6)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z6 = bcaVar22.q;
                                                ArrayList<zrc> arrayList4 = xhdVar.views;
                                                if (z6) {
                                                    arrayList2.addAll(arrayList4);
                                                    bcaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (!xhdVar.views.isEmpty()) {
                                                    bcaVar22.m = true;
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                    bcaVar22.m = false;
                                                }
                                                String str2 = xhdVar.next_offset;
                                                bcaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    bcaVar22.m = z2;
                                                }
                                                dsc dscVar = storyItem2.views;
                                                if (dscVar == null) {
                                                    dscVar = new dsc();
                                                    storyItem2.views = dscVar;
                                                }
                                                if (xhdVar.count > dscVar.views_count) {
                                                    dscVar.recent_viewers.clear();
                                                    int i7 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, xhdVar.users.size());
                                                        dsc dscVar2 = storyItem2.views;
                                                        if (i7 < min) {
                                                            i7 = fhg.f(i7, 1, xhdVar.users.get(i7).id, dscVar2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            dscVar2.views_count = xhdVar.count;
                                                            dscVar = dscVar2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i8 = dscVar.reactions_count;
                                                int i9 = xhdVar.reactions_count;
                                                if (i8 != i9) {
                                                    dscVar.reactions_count = i9;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i3 = 0;
                                                    yv7.f(i4).k(334, new Object[0]);
                                                } else {
                                                    i3 = 0;
                                                }
                                            } else {
                                                i3 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bcaVar22.a = 0;
                                                }
                                                bcaVar22.m = false;
                                            }
                                            tg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bcaVar22.m);
                                            for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                ((cca) arrayList.get(i10)).c(bcaVar22);
                                            }
                                            if (arrayList3.size() < 20 && bcaVar22.m) {
                                                bcaVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = bcaVar22.r;
                                            TL_stories.StoryItem storyItem5 = bcaVar22.b;
                                            int i11 = bcaVar22.d;
                                            ArrayList arrayList6 = bcaVar22.i;
                                            if (iArr22[0] != bcaVar22.o) {
                                                tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                return;
                                            }
                                            bcaVar22.e = false;
                                            bcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                vhd vhdVar = (vhd) tLObject2;
                                                gj7.w1(i11).q4(vhdVar.users, false);
                                                gj7.w1(i11).j4(vhdVar.chats, false);
                                                xl7.b0(i11).r1(vhdVar.users, vhdVar.chats, true, false);
                                                if (bcaVar22.l) {
                                                    bcaVar22.l = false;
                                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                        bcaVar22.p.add(Long.valueOf(fj3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    bcaVar22.h.clear();
                                                }
                                                arrayList6.addAll(vhdVar.reactions);
                                                if (!vhdVar.reactions.isEmpty()) {
                                                    bcaVar22.m = true;
                                                } else {
                                                    bcaVar22.m = false;
                                                }
                                                String str22 = vhdVar.next_offset;
                                                bcaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    bcaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new dsc();
                                                }
                                                int i13 = bcaVar22.a;
                                                int i14 = vhdVar.count;
                                                if (i13 != i14) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                bcaVar22.a = i14;
                                                if (z5) {
                                                    yv7.f(i11).k(334, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bcaVar22.a = 0;
                                                }
                                                bcaVar22.m = false;
                                            }
                                            tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bcaVar22.m);
                                            for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                ((cca) arrayList5.get(i15)).c(bcaVar22);
                                            }
                                            if (arrayList6.size() < 20 && bcaVar22.m) {
                                                bcaVar22.c();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final bca bcaVar2 = this.b;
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
                                    bca bcaVar22 = bcaVar2;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = bcaVar22.r;
                                            ArrayList arrayList2 = bcaVar22.h;
                                            int i4 = bcaVar22.d;
                                            TL_stories.StoryItem storyItem3 = bcaVar22.b;
                                            ArrayList arrayList3 = bcaVar22.g;
                                            if (iArr222[0] != bcaVar22.o) {
                                                tg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                return;
                                            }
                                            bcaVar22.e = false;
                                            bcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                xhd xhdVar = (xhd) tLObject2;
                                                xo6 xo6Var = gj7.w1(i4).S1().M;
                                                if (xhdVar.views != null) {
                                                    int i5 = 0;
                                                    while (i5 < xhdVar.views.size()) {
                                                        zrc zrcVar = xhdVar.views.get(i5);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (xo6Var.d(zrcVar.user_id)) {
                                                            xo6Var.k(zrcVar.user_id, Boolean.valueOf(zrcVar.blocked_my_stories_from));
                                                        }
                                                        i5++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                gj7.w1(i4).q4(xhdVar.users, false);
                                                gj7.w1(i4).j4(xhdVar.chats, false);
                                                xl7.b0(i4).r1(xhdVar.users, xhdVar.chats, true, false);
                                                if (bcaVar22.l) {
                                                    bcaVar22.l = false;
                                                    for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                        bcaVar22.p.add(Long.valueOf(((zrc) arrayList3.get(i6)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z6 = bcaVar22.q;
                                                ArrayList<zrc> arrayList4 = xhdVar.views;
                                                if (z6) {
                                                    arrayList2.addAll(arrayList4);
                                                    bcaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (!xhdVar.views.isEmpty()) {
                                                    bcaVar22.m = true;
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                    bcaVar22.m = false;
                                                }
                                                String str2 = xhdVar.next_offset;
                                                bcaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    bcaVar22.m = z2;
                                                }
                                                dsc dscVar = storyItem2.views;
                                                if (dscVar == null) {
                                                    dscVar = new dsc();
                                                    storyItem2.views = dscVar;
                                                }
                                                if (xhdVar.count > dscVar.views_count) {
                                                    dscVar.recent_viewers.clear();
                                                    int i7 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, xhdVar.users.size());
                                                        dsc dscVar2 = storyItem2.views;
                                                        if (i7 < min) {
                                                            i7 = fhg.f(i7, 1, xhdVar.users.get(i7).id, dscVar2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            dscVar2.views_count = xhdVar.count;
                                                            dscVar = dscVar2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i8 = dscVar.reactions_count;
                                                int i9 = xhdVar.reactions_count;
                                                if (i8 != i9) {
                                                    dscVar.reactions_count = i9;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i3 = 0;
                                                    yv7.f(i4).k(334, new Object[0]);
                                                } else {
                                                    i3 = 0;
                                                }
                                            } else {
                                                i3 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bcaVar22.a = 0;
                                                }
                                                bcaVar22.m = false;
                                            }
                                            tg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bcaVar22.m);
                                            for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                ((cca) arrayList.get(i10)).c(bcaVar22);
                                            }
                                            if (arrayList3.size() < 20 && bcaVar22.m) {
                                                bcaVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = bcaVar22.r;
                                            TL_stories.StoryItem storyItem5 = bcaVar22.b;
                                            int i11 = bcaVar22.d;
                                            ArrayList arrayList6 = bcaVar22.i;
                                            if (iArr222[0] != bcaVar22.o) {
                                                tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                return;
                                            }
                                            bcaVar22.e = false;
                                            bcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                vhd vhdVar = (vhd) tLObject2;
                                                gj7.w1(i11).q4(vhdVar.users, false);
                                                gj7.w1(i11).j4(vhdVar.chats, false);
                                                xl7.b0(i11).r1(vhdVar.users, vhdVar.chats, true, false);
                                                if (bcaVar22.l) {
                                                    bcaVar22.l = false;
                                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                        bcaVar22.p.add(Long.valueOf(fj3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    bcaVar22.h.clear();
                                                }
                                                arrayList6.addAll(vhdVar.reactions);
                                                if (!vhdVar.reactions.isEmpty()) {
                                                    bcaVar22.m = true;
                                                } else {
                                                    bcaVar22.m = false;
                                                }
                                                String str22 = vhdVar.next_offset;
                                                bcaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    bcaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new dsc();
                                                }
                                                int i13 = bcaVar22.a;
                                                int i14 = vhdVar.count;
                                                if (i13 != i14) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                bcaVar22.a = i14;
                                                if (z5) {
                                                    yv7.f(i11).k(334, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bcaVar22.a = 0;
                                                }
                                                bcaVar22.m = false;
                                            }
                                            tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bcaVar22.m);
                                            for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                ((cca) arrayList5.get(i15)).c(bcaVar22);
                                            }
                                            if (arrayList6.size() < 20 && bcaVar22.m) {
                                                bcaVar22.c();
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

    public final void e(qba qbaVar, boolean z, boolean z2) {
        qba qbaVar2 = new qba();
        qbaVar2.a = qbaVar.a;
        qbaVar2.b = qbaVar.b;
        qbaVar2.c = qbaVar.c;
        int i = 0;
        if (!z) {
            qbaVar2.b = false;
        }
        if (!z2) {
            qbaVar2.a = true;
        }
        qba qbaVar3 = this.s;
        if (!qbaVar3.equals(qbaVar2)) {
            qbaVar3.a = qbaVar2.a;
            qbaVar3.b = qbaVar2.b;
            qbaVar3.c = qbaVar2.c;
            if (!this.f && this.q) {
                a();
                while (true) {
                    ArrayList arrayList = this.r;
                    if (i < arrayList.size()) {
                        ((cca) arrayList.get(i)).c(this);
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
