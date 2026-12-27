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
public final class dma {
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
    public final sla s = new sla();

    public dma(int i, long j, TL_stories.StoryItem storyItem) {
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
        if (dqb.v(storyItem) && !mfe.h(i).p()) {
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
                    if (kq7.w1(i).b2(l) != null) {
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
            sla slaVar = this.s;
            boolean z2 = slaVar.b;
            ArrayList arrayList2 = this.h;
            if (!z2 && TextUtils.isEmpty(slaVar.c)) {
                arrayList.addAll(arrayList2);
            } else {
                if (!TextUtils.isEmpty(slaVar.c)) {
                    str = slaVar.c.trim().toLowerCase();
                    str2 = qo6.D0().S0(str, true, false);
                    str4 = w50.i(" ", str);
                    str3 = w50.i(" ", str2);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                for (int i = 0; i < arrayList2.size(); i++) {
                    TLRPC.User b2 = kq7.w1(this.d).b2(Long.valueOf(((TL_stories.StoryView) arrayList2.get(i)).user_id));
                    if (slaVar.b && (b2 == null || !b2.contact)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && str != null) {
                        String lowerCase = b03.m(0, b2.first_name, b2.last_name).toLowerCase();
                        String p = zfe.p(b2);
                        String N3 = an.N3(lowerCase);
                        if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !N3.startsWith(str2) && !N3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                            z = false;
                        }
                    }
                    if (z) {
                        arrayList.add((TL_stories.StoryView) arrayList2.get(i));
                    }
                }
            }
            if (!slaVar.a) {
                Collections.sort(arrayList, Comparator$CC.comparingInt(new ho((byte) 13)));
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
            sla slaVar = this.s;
            if (z) {
                ?? tLMethod = new TLMethod();
                tLMethod.forwards_first = slaVar.a;
                tLMethod.id = storyItem.id;
                tLMethod.peer = kq7.w1(i2).n1(j);
                if (this.l || this.i.size() < 20) {
                    i = 20;
                }
                tLMethod.limit = i;
                tLMethod.offset = this.n;
                this.e = true;
                mk4.b("SelfStoryViewsPage reactions load next " + storyItem.id + " " + this.l + " offset=" + tLMethod.offset);
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new RequestDelegate(this) {
                    public final dma b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                final dma dmaVar = this.b;
                                final int[] iArr = r2;
                                an.h3(new Runnable() {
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
                                        dma dmaVar2 = dmaVar;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = dmaVar2.r;
                                                ArrayList arrayList2 = dmaVar2.h;
                                                int i4 = dmaVar2.d;
                                                TL_stories.StoryItem storyItem3 = dmaVar2.b;
                                                ArrayList arrayList3 = dmaVar2.g;
                                                if (iArr2[0] != dmaVar2.o) {
                                                    mk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                    return;
                                                }
                                                dmaVar2.e = false;
                                                dmaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    fv6 fv6Var = kq7.w1(i4).S1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i5 = 0;
                                                        while (i5 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (fv6Var.d(storyView.user_id)) {
                                                                fv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i5++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    kq7.w1(i4).q4(storyViewsList.users, false);
                                                    kq7.w1(i4).j4(storyViewsList.chats, false);
                                                    at7.b0(i4).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (dmaVar2.l) {
                                                        dmaVar2.l = false;
                                                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                            dmaVar2.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z6 = dmaVar2.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z6) {
                                                        arrayList2.addAll(arrayList4);
                                                        dmaVar2.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (!storyViewsList.views.isEmpty()) {
                                                        dmaVar2.m = true;
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                        dmaVar2.m = false;
                                                    }
                                                    String str = storyViewsList.next_offset;
                                                    dmaVar2.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        dmaVar2.m = z2;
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
                                                                i7 = kuf.f(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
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
                                                        e38.f(i4).k(334, new Object[0]);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dmaVar2.a = 0;
                                                    }
                                                    dmaVar2.m = false;
                                                }
                                                mk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dmaVar2.m);
                                                for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                    ((ema) arrayList.get(i10)).c(dmaVar2);
                                                }
                                                if (arrayList3.size() < 20 && dmaVar2.m) {
                                                    dmaVar2.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList5 = dmaVar2.r;
                                                TL_stories.StoryItem storyItem5 = dmaVar2.b;
                                                int i11 = dmaVar2.d;
                                                ArrayList arrayList6 = dmaVar2.i;
                                                if (iArr2[0] != dmaVar2.o) {
                                                    mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                    return;
                                                }
                                                dmaVar2.e = false;
                                                dmaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    kq7.w1(i11).q4(tL_storyReactionsList.users, false);
                                                    kq7.w1(i11).j4(tL_storyReactionsList.chats, false);
                                                    at7.b0(i11).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (dmaVar2.l) {
                                                        dmaVar2.l = false;
                                                        for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                            dmaVar2.p.add(Long.valueOf(dm3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        dmaVar2.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                        dmaVar2.m = true;
                                                    } else {
                                                        dmaVar2.m = false;
                                                    }
                                                    String str2 = tL_storyReactionsList.next_offset;
                                                    dmaVar2.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        dmaVar2.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i13 = dmaVar2.a;
                                                    int i14 = tL_storyReactionsList.count;
                                                    if (i13 != i14) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    dmaVar2.a = i14;
                                                    if (z5) {
                                                        e38.f(i11).k(334, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dmaVar2.a = 0;
                                                    }
                                                    dmaVar2.m = false;
                                                }
                                                mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dmaVar2.m);
                                                for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                    ((ema) arrayList5.get(i15)).c(dmaVar2);
                                                }
                                                if (arrayList6.size() < 20 && dmaVar2.m) {
                                                    dmaVar2.c();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final dma dmaVar2 = this.b;
                                final int[] iArr2 = r2;
                                an.h3(new Runnable() {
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
                                        dma dmaVar22 = dmaVar2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = dmaVar22.r;
                                                ArrayList arrayList2 = dmaVar22.h;
                                                int i4 = dmaVar22.d;
                                                TL_stories.StoryItem storyItem3 = dmaVar22.b;
                                                ArrayList arrayList3 = dmaVar22.g;
                                                if (iArr22[0] != dmaVar22.o) {
                                                    mk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                    return;
                                                }
                                                dmaVar22.e = false;
                                                dmaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    fv6 fv6Var = kq7.w1(i4).S1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i5 = 0;
                                                        while (i5 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (fv6Var.d(storyView.user_id)) {
                                                                fv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i5++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    kq7.w1(i4).q4(storyViewsList.users, false);
                                                    kq7.w1(i4).j4(storyViewsList.chats, false);
                                                    at7.b0(i4).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (dmaVar22.l) {
                                                        dmaVar22.l = false;
                                                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                            dmaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z6 = dmaVar22.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z6) {
                                                        arrayList2.addAll(arrayList4);
                                                        dmaVar22.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (!storyViewsList.views.isEmpty()) {
                                                        dmaVar22.m = true;
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                        dmaVar22.m = false;
                                                    }
                                                    String str = storyViewsList.next_offset;
                                                    dmaVar22.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        dmaVar22.m = z2;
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
                                                                i7 = kuf.f(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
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
                                                        e38.f(i4).k(334, new Object[0]);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dmaVar22.a = 0;
                                                    }
                                                    dmaVar22.m = false;
                                                }
                                                mk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dmaVar22.m);
                                                for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                    ((ema) arrayList.get(i10)).c(dmaVar22);
                                                }
                                                if (arrayList3.size() < 20 && dmaVar22.m) {
                                                    dmaVar22.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList5 = dmaVar22.r;
                                                TL_stories.StoryItem storyItem5 = dmaVar22.b;
                                                int i11 = dmaVar22.d;
                                                ArrayList arrayList6 = dmaVar22.i;
                                                if (iArr22[0] != dmaVar22.o) {
                                                    mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                    return;
                                                }
                                                dmaVar22.e = false;
                                                dmaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    kq7.w1(i11).q4(tL_storyReactionsList.users, false);
                                                    kq7.w1(i11).j4(tL_storyReactionsList.chats, false);
                                                    at7.b0(i11).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (dmaVar22.l) {
                                                        dmaVar22.l = false;
                                                        for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                            dmaVar22.p.add(Long.valueOf(dm3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        dmaVar22.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                        dmaVar22.m = true;
                                                    } else {
                                                        dmaVar22.m = false;
                                                    }
                                                    String str2 = tL_storyReactionsList.next_offset;
                                                    dmaVar22.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        dmaVar22.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i13 = dmaVar22.a;
                                                    int i14 = tL_storyReactionsList.count;
                                                    if (i13 != i14) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    dmaVar22.a = i14;
                                                    if (z5) {
                                                        e38.f(i11).k(334, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dmaVar22.a = 0;
                                                    }
                                                    dmaVar22.m = false;
                                                }
                                                mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dmaVar22.m);
                                                for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                    ((ema) arrayList5.get(i15)).c(dmaVar22);
                                                }
                                                if (arrayList6.size() < 20 && dmaVar22.m) {
                                                    dmaVar22.c();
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
            tLMethod2.peer = kq7.w1(i2).n1(j);
            if (this.q) {
                tLMethod2.just_contacts = false;
                tLMethod2.reactions_first = true;
            } else {
                if (!TextUtils.isEmpty(slaVar.c)) {
                    tLMethod2.q = slaVar.c;
                }
                tLMethod2.just_contacts = slaVar.b;
                tLMethod2.reactions_first = slaVar.a;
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
            mk4.b("SelfStoryViewsPage load next " + storyItem.id + " " + this.l + " offset=" + tLMethod2.offset + " q" + tLMethod2.q + " " + tLMethod2.just_contacts + " " + tLMethod2.reactions_first);
            int sendRequest2 = ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new RequestDelegate(this) {
                public final dma b;

                {
                    this.b = this;
                }

                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (r3) {
                        case 0:
                            final dma dmaVar = this.b;
                            final int[] iArr2 = r2;
                            an.h3(new Runnable() {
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
                                    dma dmaVar22 = dmaVar;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = dmaVar22.r;
                                            ArrayList arrayList2 = dmaVar22.h;
                                            int i4 = dmaVar22.d;
                                            TL_stories.StoryItem storyItem3 = dmaVar22.b;
                                            ArrayList arrayList3 = dmaVar22.g;
                                            if (iArr22[0] != dmaVar22.o) {
                                                mk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                return;
                                            }
                                            dmaVar22.e = false;
                                            dmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                fv6 fv6Var = kq7.w1(i4).S1().M;
                                                if (storyViewsList.views != null) {
                                                    int i5 = 0;
                                                    while (i5 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (fv6Var.d(storyView.user_id)) {
                                                            fv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i5++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                kq7.w1(i4).q4(storyViewsList.users, false);
                                                kq7.w1(i4).j4(storyViewsList.chats, false);
                                                at7.b0(i4).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (dmaVar22.l) {
                                                    dmaVar22.l = false;
                                                    for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                        dmaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z6 = dmaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z6) {
                                                    arrayList2.addAll(arrayList4);
                                                    dmaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (!storyViewsList.views.isEmpty()) {
                                                    dmaVar22.m = true;
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                    dmaVar22.m = false;
                                                }
                                                String str2 = storyViewsList.next_offset;
                                                dmaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    dmaVar22.m = z2;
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
                                                            i7 = kuf.f(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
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
                                                    e38.f(i4).k(334, new Object[0]);
                                                } else {
                                                    i3 = 0;
                                                }
                                            } else {
                                                i3 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dmaVar22.a = 0;
                                                }
                                                dmaVar22.m = false;
                                            }
                                            mk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dmaVar22.m);
                                            for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                ((ema) arrayList.get(i10)).c(dmaVar22);
                                            }
                                            if (arrayList3.size() < 20 && dmaVar22.m) {
                                                dmaVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = dmaVar22.r;
                                            TL_stories.StoryItem storyItem5 = dmaVar22.b;
                                            int i11 = dmaVar22.d;
                                            ArrayList arrayList6 = dmaVar22.i;
                                            if (iArr22[0] != dmaVar22.o) {
                                                mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                return;
                                            }
                                            dmaVar22.e = false;
                                            dmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                kq7.w1(i11).q4(tL_storyReactionsList.users, false);
                                                kq7.w1(i11).j4(tL_storyReactionsList.chats, false);
                                                at7.b0(i11).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (dmaVar22.l) {
                                                    dmaVar22.l = false;
                                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                        dmaVar22.p.add(Long.valueOf(dm3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    dmaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                    dmaVar22.m = true;
                                                } else {
                                                    dmaVar22.m = false;
                                                }
                                                String str22 = tL_storyReactionsList.next_offset;
                                                dmaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    dmaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i13 = dmaVar22.a;
                                                int i14 = tL_storyReactionsList.count;
                                                if (i13 != i14) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                dmaVar22.a = i14;
                                                if (z5) {
                                                    e38.f(i11).k(334, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dmaVar22.a = 0;
                                                }
                                                dmaVar22.m = false;
                                            }
                                            mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dmaVar22.m);
                                            for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                ((ema) arrayList5.get(i15)).c(dmaVar22);
                                            }
                                            if (arrayList6.size() < 20 && dmaVar22.m) {
                                                dmaVar22.c();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final dma dmaVar2 = this.b;
                            final int[] iArr22 = r2;
                            an.h3(new Runnable() {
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
                                    dma dmaVar22 = dmaVar2;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = dmaVar22.r;
                                            ArrayList arrayList2 = dmaVar22.h;
                                            int i4 = dmaVar22.d;
                                            TL_stories.StoryItem storyItem3 = dmaVar22.b;
                                            ArrayList arrayList3 = dmaVar22.g;
                                            if (iArr222[0] != dmaVar22.o) {
                                                mk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                return;
                                            }
                                            dmaVar22.e = false;
                                            dmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                fv6 fv6Var = kq7.w1(i4).S1().M;
                                                if (storyViewsList.views != null) {
                                                    int i5 = 0;
                                                    while (i5 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (fv6Var.d(storyView.user_id)) {
                                                            fv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i5++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                kq7.w1(i4).q4(storyViewsList.users, false);
                                                kq7.w1(i4).j4(storyViewsList.chats, false);
                                                at7.b0(i4).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (dmaVar22.l) {
                                                    dmaVar22.l = false;
                                                    for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                        dmaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z6 = dmaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z6) {
                                                    arrayList2.addAll(arrayList4);
                                                    dmaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (!storyViewsList.views.isEmpty()) {
                                                    dmaVar22.m = true;
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                    dmaVar22.m = false;
                                                }
                                                String str2 = storyViewsList.next_offset;
                                                dmaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    dmaVar22.m = z2;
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
                                                            i7 = kuf.f(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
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
                                                    e38.f(i4).k(334, new Object[0]);
                                                } else {
                                                    i3 = 0;
                                                }
                                            } else {
                                                i3 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dmaVar22.a = 0;
                                                }
                                                dmaVar22.m = false;
                                            }
                                            mk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dmaVar22.m);
                                            for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                ((ema) arrayList.get(i10)).c(dmaVar22);
                                            }
                                            if (arrayList3.size() < 20 && dmaVar22.m) {
                                                dmaVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = dmaVar22.r;
                                            TL_stories.StoryItem storyItem5 = dmaVar22.b;
                                            int i11 = dmaVar22.d;
                                            ArrayList arrayList6 = dmaVar22.i;
                                            if (iArr222[0] != dmaVar22.o) {
                                                mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                return;
                                            }
                                            dmaVar22.e = false;
                                            dmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                kq7.w1(i11).q4(tL_storyReactionsList.users, false);
                                                kq7.w1(i11).j4(tL_storyReactionsList.chats, false);
                                                at7.b0(i11).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (dmaVar22.l) {
                                                    dmaVar22.l = false;
                                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                        dmaVar22.p.add(Long.valueOf(dm3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    dmaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                    dmaVar22.m = true;
                                                } else {
                                                    dmaVar22.m = false;
                                                }
                                                String str22 = tL_storyReactionsList.next_offset;
                                                dmaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    dmaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i13 = dmaVar22.a;
                                                int i14 = tL_storyReactionsList.count;
                                                if (i13 != i14) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                dmaVar22.a = i14;
                                                if (z5) {
                                                    e38.f(i11).k(334, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dmaVar22.a = 0;
                                                }
                                                dmaVar22.m = false;
                                            }
                                            mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dmaVar22.m);
                                            for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                ((ema) arrayList5.get(i15)).c(dmaVar22);
                                            }
                                            if (arrayList6.size() < 20 && dmaVar22.m) {
                                                dmaVar22.c();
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

    public final void e(sla slaVar, boolean z, boolean z2) {
        sla slaVar2 = new sla();
        slaVar2.a = slaVar.a;
        slaVar2.b = slaVar.b;
        slaVar2.c = slaVar.c;
        int i = 0;
        if (!z) {
            slaVar2.b = false;
        }
        if (!z2) {
            slaVar2.a = true;
        }
        sla slaVar3 = this.s;
        if (!slaVar3.equals(slaVar2)) {
            slaVar3.a = slaVar2.a;
            slaVar3.b = slaVar2.b;
            slaVar3.c = slaVar2.c;
            if (!this.f && this.q) {
                a();
                while (true) {
                    ArrayList arrayList = this.r;
                    if (i < arrayList.size()) {
                        ((ema) arrayList.get(i)).c(this);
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
