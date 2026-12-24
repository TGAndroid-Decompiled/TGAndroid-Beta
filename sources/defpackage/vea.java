package defpackage;

import android.text.TextUtils;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_stories_getStoryReactionsList;
import org.telegram.tlgen.TLMethod_stories_getStoryViewsList;
public final class vea {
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
    public final kea s = new kea();

    public vea(int i, long j, TL_stories.StoryItem storyItem) {
        boolean z;
        int i2;
        boolean z2;
        TL_stories.StoryViews storyViews;
        this.d = i;
        this.b = storyItem;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.c = j;
        TL_stories.StoryViews storyViews2 = storyItem.views;
        if (storyViews2 == null) {
            i2 = 0;
        } else {
            i2 = storyViews2.views_count;
        }
        this.a = i2;
        if (i2 < 200) {
            this.q = true;
        }
        if (oib.v(storyItem) && !znc.h(i).p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        if (z2 && (storyViews = storyItem.views) != null && storyViews.reactions_count > 0) {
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
                    if (pk7.u1(i).Z1(l) != null) {
                        TL_stories.TL_storyView tL_storyView = new TL_stories.TL_storyView();
                        tL_storyView.user_id = longValue;
                        tL_storyView.date = 0;
                        this.g.add(tL_storyView);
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
            kea keaVar = this.s;
            boolean z2 = keaVar.b;
            ArrayList arrayList2 = this.h;
            if (!z2 && TextUtils.isEmpty(keaVar.c)) {
                arrayList.addAll(arrayList2);
            } else {
                if (!TextUtils.isEmpty(keaVar.c)) {
                    str = keaVar.c.trim().toLowerCase();
                    str2 = wi6.D0().S0(str, true, false);
                    str4 = o40.j(" ", str);
                    str3 = o40.j(" ", str2);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                for (int i = 0; i < arrayList2.size(); i++) {
                    TLRPC.User Z1 = pk7.u1(this.d).Z1(Long.valueOf(((TL_stories.StoryView) arrayList2.get(i)).user_id));
                    if (keaVar.b && (Z1 == null || !Z1.contact)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && str != null) {
                        String lowerCase = yx2.m(0, Z1.first_name, Z1.last_name).toLowerCase();
                        String p = moc.p(Z1);
                        String M3 = bm.M3(lowerCase);
                        if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !M3.startsWith(str2) && !M3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                            z = false;
                        }
                    }
                    if (z) {
                        arrayList.add((TL_stories.StoryView) arrayList2.get(i));
                    }
                }
            }
            if (!keaVar.a) {
                Collections.sort(arrayList, Comparator$CC.comparingInt(new hn((byte) 13)));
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
            kea keaVar = this.s;
            if (z) {
                TLMethod_stories_getStoryReactionsList tLMethod_stories_getStoryReactionsList = new TLMethod_stories_getStoryReactionsList();
                tLMethod_stories_getStoryReactionsList.forwards_first = keaVar.a;
                tLMethod_stories_getStoryReactionsList.id = storyItem.id;
                tLMethod_stories_getStoryReactionsList.peer = pk7.u1(i2).l1(j);
                if (this.l || this.i.size() < 20) {
                    i = 20;
                }
                tLMethod_stories_getStoryReactionsList.limit = i;
                tLMethod_stories_getStoryReactionsList.offset = this.n;
                this.e = true;
                zf4.b("SelfStoryViewsPage reactions load next " + storyItem.id + " " + this.l + " offset=" + tLMethod_stories_getStoryReactionsList.offset);
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_stories_getStoryReactionsList, new RequestDelegate(this) {
                    public final vea b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                final vea veaVar = this.b;
                                final int[] iArr = r2;
                                bm.g3(new Runnable() {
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
                                        vea veaVar2 = veaVar;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = veaVar2.r;
                                                ArrayList arrayList2 = veaVar2.h;
                                                int i4 = veaVar2.d;
                                                TL_stories.StoryItem storyItem3 = veaVar2.b;
                                                ArrayList arrayList3 = veaVar2.g;
                                                if (iArr2[0] != veaVar2.o) {
                                                    zf4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                    return;
                                                }
                                                veaVar2.e = false;
                                                veaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    kp6 kp6Var = pk7.u1(i4).Q1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i5 = 0;
                                                        while (i5 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (kp6Var.d(storyView.user_id)) {
                                                                kp6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i5++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    pk7.u1(i4).m4(storyViewsList.users, false);
                                                    pk7.u1(i4).f4(storyViewsList.chats, false);
                                                    en7.a0(i4).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (veaVar2.l) {
                                                        veaVar2.l = false;
                                                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                            veaVar2.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z6 = veaVar2.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z6) {
                                                        arrayList2.addAll(arrayList4);
                                                        veaVar2.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (!storyViewsList.views.isEmpty()) {
                                                        veaVar2.m = true;
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                        veaVar2.m = false;
                                                    }
                                                    String str = storyViewsList.next_offset;
                                                    veaVar2.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        veaVar2.m = z2;
                                                    }
                                                    TL_stories.StoryViews storyViews = storyItem2.views;
                                                    if (storyViews == null) {
                                                        storyViews = new TL_stories.TL_storyViews();
                                                        storyItem2.views = storyViews;
                                                    }
                                                    if (storyViewsList.count > storyViews.views_count) {
                                                        storyViews.recent_viewers.clear();
                                                        int i7 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, storyViewsList.users.size());
                                                            TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                            if (i7 < min) {
                                                                i7 = pdf.c(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                storyViews2.views_count = storyViewsList.count;
                                                                storyViews = storyViews2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i8 = storyViews.reactions_count;
                                                    int i9 = storyViewsList.reactions_count;
                                                    if (i8 != i9) {
                                                        storyViews.reactions_count = i9;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i3 = 0;
                                                        xw7.f(i4).k(333, new Object[0]);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        veaVar2.a = 0;
                                                    }
                                                    veaVar2.m = false;
                                                }
                                                zf4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + veaVar2.m);
                                                for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                    ((wea) arrayList.get(i10)).c(veaVar2);
                                                }
                                                if (arrayList3.size() < 20 && veaVar2.m) {
                                                    veaVar2.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList5 = veaVar2.r;
                                                TL_stories.StoryItem storyItem5 = veaVar2.b;
                                                int i11 = veaVar2.d;
                                                ArrayList arrayList6 = veaVar2.i;
                                                if (iArr2[0] != veaVar2.o) {
                                                    zf4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                    return;
                                                }
                                                veaVar2.e = false;
                                                veaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    pk7.u1(i11).m4(tL_storyReactionsList.users, false);
                                                    pk7.u1(i11).f4(tL_storyReactionsList.chats, false);
                                                    en7.a0(i11).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (veaVar2.l) {
                                                        veaVar2.l = false;
                                                        for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                            veaVar2.p.add(Long.valueOf(qi3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        veaVar2.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                        veaVar2.m = true;
                                                    } else {
                                                        veaVar2.m = false;
                                                    }
                                                    String str2 = tL_storyReactionsList.next_offset;
                                                    veaVar2.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        veaVar2.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i13 = veaVar2.a;
                                                    int i14 = tL_storyReactionsList.count;
                                                    if (i13 != i14) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    veaVar2.a = i14;
                                                    if (z5) {
                                                        xw7.f(i11).k(333, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        veaVar2.a = 0;
                                                    }
                                                    veaVar2.m = false;
                                                }
                                                zf4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + veaVar2.m);
                                                for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                    ((wea) arrayList5.get(i15)).c(veaVar2);
                                                }
                                                if (arrayList6.size() < 20 && veaVar2.m) {
                                                    veaVar2.c();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final vea veaVar2 = this.b;
                                final int[] iArr2 = r2;
                                bm.g3(new Runnable() {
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
                                        vea veaVar22 = veaVar2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = veaVar22.r;
                                                ArrayList arrayList2 = veaVar22.h;
                                                int i4 = veaVar22.d;
                                                TL_stories.StoryItem storyItem3 = veaVar22.b;
                                                ArrayList arrayList3 = veaVar22.g;
                                                if (iArr22[0] != veaVar22.o) {
                                                    zf4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                    return;
                                                }
                                                veaVar22.e = false;
                                                veaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    kp6 kp6Var = pk7.u1(i4).Q1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i5 = 0;
                                                        while (i5 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (kp6Var.d(storyView.user_id)) {
                                                                kp6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i5++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    pk7.u1(i4).m4(storyViewsList.users, false);
                                                    pk7.u1(i4).f4(storyViewsList.chats, false);
                                                    en7.a0(i4).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (veaVar22.l) {
                                                        veaVar22.l = false;
                                                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                            veaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z6 = veaVar22.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z6) {
                                                        arrayList2.addAll(arrayList4);
                                                        veaVar22.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (!storyViewsList.views.isEmpty()) {
                                                        veaVar22.m = true;
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                        veaVar22.m = false;
                                                    }
                                                    String str = storyViewsList.next_offset;
                                                    veaVar22.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        veaVar22.m = z2;
                                                    }
                                                    TL_stories.StoryViews storyViews = storyItem2.views;
                                                    if (storyViews == null) {
                                                        storyViews = new TL_stories.TL_storyViews();
                                                        storyItem2.views = storyViews;
                                                    }
                                                    if (storyViewsList.count > storyViews.views_count) {
                                                        storyViews.recent_viewers.clear();
                                                        int i7 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, storyViewsList.users.size());
                                                            TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                            if (i7 < min) {
                                                                i7 = pdf.c(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                storyViews2.views_count = storyViewsList.count;
                                                                storyViews = storyViews2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i8 = storyViews.reactions_count;
                                                    int i9 = storyViewsList.reactions_count;
                                                    if (i8 != i9) {
                                                        storyViews.reactions_count = i9;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i3 = 0;
                                                        xw7.f(i4).k(333, new Object[0]);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        veaVar22.a = 0;
                                                    }
                                                    veaVar22.m = false;
                                                }
                                                zf4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + veaVar22.m);
                                                for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                    ((wea) arrayList.get(i10)).c(veaVar22);
                                                }
                                                if (arrayList3.size() < 20 && veaVar22.m) {
                                                    veaVar22.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList5 = veaVar22.r;
                                                TL_stories.StoryItem storyItem5 = veaVar22.b;
                                                int i11 = veaVar22.d;
                                                ArrayList arrayList6 = veaVar22.i;
                                                if (iArr22[0] != veaVar22.o) {
                                                    zf4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                    return;
                                                }
                                                veaVar22.e = false;
                                                veaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    pk7.u1(i11).m4(tL_storyReactionsList.users, false);
                                                    pk7.u1(i11).f4(tL_storyReactionsList.chats, false);
                                                    en7.a0(i11).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (veaVar22.l) {
                                                        veaVar22.l = false;
                                                        for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                            veaVar22.p.add(Long.valueOf(qi3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        veaVar22.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                        veaVar22.m = true;
                                                    } else {
                                                        veaVar22.m = false;
                                                    }
                                                    String str2 = tL_storyReactionsList.next_offset;
                                                    veaVar22.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        veaVar22.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i13 = veaVar22.a;
                                                    int i14 = tL_storyReactionsList.count;
                                                    if (i13 != i14) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    veaVar22.a = i14;
                                                    if (z5) {
                                                        xw7.f(i11).k(333, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        veaVar22.a = 0;
                                                    }
                                                    veaVar22.m = false;
                                                }
                                                zf4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + veaVar22.m);
                                                for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                    ((wea) arrayList5.get(i15)).c(veaVar22);
                                                }
                                                if (arrayList6.size() < 20 && veaVar22.m) {
                                                    veaVar22.c();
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
            TLMethod_stories_getStoryViewsList tLMethod_stories_getStoryViewsList = new TLMethod_stories_getStoryViewsList();
            tLMethod_stories_getStoryViewsList.id = storyItem.id;
            tLMethod_stories_getStoryViewsList.peer = pk7.u1(i2).l1(j);
            if (this.q) {
                tLMethod_stories_getStoryViewsList.just_contacts = false;
                tLMethod_stories_getStoryViewsList.reactions_first = true;
            } else {
                if (!TextUtils.isEmpty(keaVar.c)) {
                    tLMethod_stories_getStoryViewsList.q = keaVar.c;
                }
                tLMethod_stories_getStoryViewsList.just_contacts = keaVar.b;
                tLMethod_stories_getStoryViewsList.reactions_first = keaVar.a;
            }
            if (this.l || this.g.size() < 20) {
                i = 20;
            }
            tLMethod_stories_getStoryViewsList.limit = i;
            String str = this.n;
            tLMethod_stories_getStoryViewsList.offset = str;
            if (str == null) {
                tLMethod_stories_getStoryViewsList.offset = "";
            }
            this.e = true;
            zf4.b("SelfStoryViewsPage load next " + storyItem.id + " " + this.l + " offset=" + tLMethod_stories_getStoryViewsList.offset + " q" + tLMethod_stories_getStoryViewsList.q + " " + tLMethod_stories_getStoryViewsList.just_contacts + " " + tLMethod_stories_getStoryViewsList.reactions_first);
            int sendRequest2 = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_stories_getStoryViewsList, new RequestDelegate(this) {
                public final vea b;

                {
                    this.b = this;
                }

                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (r3) {
                        case 0:
                            final vea veaVar = this.b;
                            final int[] iArr2 = r2;
                            bm.g3(new Runnable() {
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
                                    vea veaVar22 = veaVar;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = veaVar22.r;
                                            ArrayList arrayList2 = veaVar22.h;
                                            int i4 = veaVar22.d;
                                            TL_stories.StoryItem storyItem3 = veaVar22.b;
                                            ArrayList arrayList3 = veaVar22.g;
                                            if (iArr22[0] != veaVar22.o) {
                                                zf4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                return;
                                            }
                                            veaVar22.e = false;
                                            veaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                kp6 kp6Var = pk7.u1(i4).Q1().M;
                                                if (storyViewsList.views != null) {
                                                    int i5 = 0;
                                                    while (i5 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (kp6Var.d(storyView.user_id)) {
                                                            kp6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i5++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                pk7.u1(i4).m4(storyViewsList.users, false);
                                                pk7.u1(i4).f4(storyViewsList.chats, false);
                                                en7.a0(i4).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (veaVar22.l) {
                                                    veaVar22.l = false;
                                                    for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                        veaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z6 = veaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z6) {
                                                    arrayList2.addAll(arrayList4);
                                                    veaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (!storyViewsList.views.isEmpty()) {
                                                    veaVar22.m = true;
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                    veaVar22.m = false;
                                                }
                                                String str2 = storyViewsList.next_offset;
                                                veaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    veaVar22.m = z2;
                                                }
                                                TL_stories.StoryViews storyViews = storyItem2.views;
                                                if (storyViews == null) {
                                                    storyViews = new TL_stories.TL_storyViews();
                                                    storyItem2.views = storyViews;
                                                }
                                                if (storyViewsList.count > storyViews.views_count) {
                                                    storyViews.recent_viewers.clear();
                                                    int i7 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, storyViewsList.users.size());
                                                        TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                        if (i7 < min) {
                                                            i7 = pdf.c(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            storyViews2.views_count = storyViewsList.count;
                                                            storyViews = storyViews2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i8 = storyViews.reactions_count;
                                                int i9 = storyViewsList.reactions_count;
                                                if (i8 != i9) {
                                                    storyViews.reactions_count = i9;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i3 = 0;
                                                    xw7.f(i4).k(333, new Object[0]);
                                                } else {
                                                    i3 = 0;
                                                }
                                            } else {
                                                i3 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    veaVar22.a = 0;
                                                }
                                                veaVar22.m = false;
                                            }
                                            zf4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + veaVar22.m);
                                            for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                ((wea) arrayList.get(i10)).c(veaVar22);
                                            }
                                            if (arrayList3.size() < 20 && veaVar22.m) {
                                                veaVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = veaVar22.r;
                                            TL_stories.StoryItem storyItem5 = veaVar22.b;
                                            int i11 = veaVar22.d;
                                            ArrayList arrayList6 = veaVar22.i;
                                            if (iArr22[0] != veaVar22.o) {
                                                zf4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                return;
                                            }
                                            veaVar22.e = false;
                                            veaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                pk7.u1(i11).m4(tL_storyReactionsList.users, false);
                                                pk7.u1(i11).f4(tL_storyReactionsList.chats, false);
                                                en7.a0(i11).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (veaVar22.l) {
                                                    veaVar22.l = false;
                                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                        veaVar22.p.add(Long.valueOf(qi3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    veaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                    veaVar22.m = true;
                                                } else {
                                                    veaVar22.m = false;
                                                }
                                                String str22 = tL_storyReactionsList.next_offset;
                                                veaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    veaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i13 = veaVar22.a;
                                                int i14 = tL_storyReactionsList.count;
                                                if (i13 != i14) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                veaVar22.a = i14;
                                                if (z5) {
                                                    xw7.f(i11).k(333, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    veaVar22.a = 0;
                                                }
                                                veaVar22.m = false;
                                            }
                                            zf4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + veaVar22.m);
                                            for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                ((wea) arrayList5.get(i15)).c(veaVar22);
                                            }
                                            if (arrayList6.size() < 20 && veaVar22.m) {
                                                veaVar22.c();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final vea veaVar2 = this.b;
                            final int[] iArr22 = r2;
                            bm.g3(new Runnable() {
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
                                    vea veaVar22 = veaVar2;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = veaVar22.r;
                                            ArrayList arrayList2 = veaVar22.h;
                                            int i4 = veaVar22.d;
                                            TL_stories.StoryItem storyItem3 = veaVar22.b;
                                            ArrayList arrayList3 = veaVar22.g;
                                            if (iArr222[0] != veaVar22.o) {
                                                zf4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                return;
                                            }
                                            veaVar22.e = false;
                                            veaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                kp6 kp6Var = pk7.u1(i4).Q1().M;
                                                if (storyViewsList.views != null) {
                                                    int i5 = 0;
                                                    while (i5 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (kp6Var.d(storyView.user_id)) {
                                                            kp6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i5++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                pk7.u1(i4).m4(storyViewsList.users, false);
                                                pk7.u1(i4).f4(storyViewsList.chats, false);
                                                en7.a0(i4).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (veaVar22.l) {
                                                    veaVar22.l = false;
                                                    for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                        veaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z6 = veaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z6) {
                                                    arrayList2.addAll(arrayList4);
                                                    veaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (!storyViewsList.views.isEmpty()) {
                                                    veaVar22.m = true;
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                    veaVar22.m = false;
                                                }
                                                String str2 = storyViewsList.next_offset;
                                                veaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    veaVar22.m = z2;
                                                }
                                                TL_stories.StoryViews storyViews = storyItem2.views;
                                                if (storyViews == null) {
                                                    storyViews = new TL_stories.TL_storyViews();
                                                    storyItem2.views = storyViews;
                                                }
                                                if (storyViewsList.count > storyViews.views_count) {
                                                    storyViews.recent_viewers.clear();
                                                    int i7 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, storyViewsList.users.size());
                                                        TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                        if (i7 < min) {
                                                            i7 = pdf.c(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            storyViews2.views_count = storyViewsList.count;
                                                            storyViews = storyViews2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i8 = storyViews.reactions_count;
                                                int i9 = storyViewsList.reactions_count;
                                                if (i8 != i9) {
                                                    storyViews.reactions_count = i9;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i3 = 0;
                                                    xw7.f(i4).k(333, new Object[0]);
                                                } else {
                                                    i3 = 0;
                                                }
                                            } else {
                                                i3 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    veaVar22.a = 0;
                                                }
                                                veaVar22.m = false;
                                            }
                                            zf4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + veaVar22.m);
                                            for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                ((wea) arrayList.get(i10)).c(veaVar22);
                                            }
                                            if (arrayList3.size() < 20 && veaVar22.m) {
                                                veaVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = veaVar22.r;
                                            TL_stories.StoryItem storyItem5 = veaVar22.b;
                                            int i11 = veaVar22.d;
                                            ArrayList arrayList6 = veaVar22.i;
                                            if (iArr222[0] != veaVar22.o) {
                                                zf4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                return;
                                            }
                                            veaVar22.e = false;
                                            veaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                pk7.u1(i11).m4(tL_storyReactionsList.users, false);
                                                pk7.u1(i11).f4(tL_storyReactionsList.chats, false);
                                                en7.a0(i11).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (veaVar22.l) {
                                                    veaVar22.l = false;
                                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                        veaVar22.p.add(Long.valueOf(qi3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    veaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                    veaVar22.m = true;
                                                } else {
                                                    veaVar22.m = false;
                                                }
                                                String str22 = tL_storyReactionsList.next_offset;
                                                veaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    veaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i13 = veaVar22.a;
                                                int i14 = tL_storyReactionsList.count;
                                                if (i13 != i14) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                veaVar22.a = i14;
                                                if (z5) {
                                                    xw7.f(i11).k(333, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    veaVar22.a = 0;
                                                }
                                                veaVar22.m = false;
                                            }
                                            zf4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + veaVar22.m);
                                            for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                ((wea) arrayList5.get(i15)).c(veaVar22);
                                            }
                                            if (arrayList6.size() < 20 && veaVar22.m) {
                                                veaVar22.c();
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

    public final void e(kea keaVar, boolean z, boolean z2) {
        kea keaVar2 = new kea();
        keaVar2.a = keaVar.a;
        keaVar2.b = keaVar.b;
        keaVar2.c = keaVar.c;
        int i = 0;
        if (!z) {
            keaVar2.b = false;
        }
        if (!z2) {
            keaVar2.a = true;
        }
        kea keaVar3 = this.s;
        if (!keaVar3.equals(keaVar2)) {
            keaVar3.a = keaVar2.a;
            keaVar3.b = keaVar2.b;
            keaVar3.c = keaVar2.c;
            if (!this.f && this.q) {
                a();
                while (true) {
                    ArrayList arrayList = this.r;
                    if (i < arrayList.size()) {
                        ((wea) arrayList.get(i)).c(this);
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
