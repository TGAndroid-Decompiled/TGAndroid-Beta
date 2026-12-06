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
public final class bba {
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
    public final qaa s = new qaa();

    public bba(int i, long j, TL_stories.StoryItem storyItem) {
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
        if (meb.v(storyItem) && !uic.h(i).p()) {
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
                    if (qh7.s1(i).X1(l) != null) {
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
            qaa qaaVar = this.s;
            boolean z2 = qaaVar.b;
            ArrayList arrayList2 = this.h;
            if (!z2 && TextUtils.isEmpty(qaaVar.c)) {
                arrayList.addAll(arrayList2);
            } else {
                if (!TextUtils.isEmpty(qaaVar.c)) {
                    str = qaaVar.c.trim().toLowerCase();
                    str2 = fg6.D0().S0(str, true, false);
                    str4 = f10.i(" ", str);
                    str3 = f10.i(" ", str2);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                for (int i = 0; i < arrayList2.size(); i++) {
                    TLRPC.User X1 = qh7.s1(this.d).X1(Long.valueOf(((TL_stories.StoryView) arrayList2.get(i)).user_id));
                    if (qaaVar.b && (X1 == null || !X1.contact)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && str != null) {
                        String lowerCase = nx2.m(0, X1.first_name, X1.last_name).toLowerCase();
                        String p = ijc.p(X1);
                        String K3 = ul.K3(lowerCase);
                        if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !K3.startsWith(str2) && !K3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                            z = false;
                        }
                    }
                    if (z) {
                        arrayList.add((TL_stories.StoryView) arrayList2.get(i));
                    }
                }
            }
            if (!qaaVar.a) {
                Collections.sort(arrayList, Comparator$CC.comparingInt(new an((byte) 13)));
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
            qaa qaaVar = this.s;
            int i2 = this.d;
            TL_stories.StoryItem storyItem = this.b;
            if (z) {
                TL_stories.TL_getStoryReactionsList tL_getStoryReactionsList = new TL_stories.TL_getStoryReactionsList();
                tL_getStoryReactionsList.forwards_first = qaaVar.a;
                tL_getStoryReactionsList.id = storyItem.id;
                tL_getStoryReactionsList.peer = qh7.s1(i2).j1(j);
                if (this.l || this.i.size() < 20) {
                    i = 20;
                }
                tL_getStoryReactionsList.limit = i;
                String str = this.n;
                tL_getStoryReactionsList.offset = str;
                if (str == null) {
                    tL_getStoryReactionsList.offset = "";
                } else {
                    tL_getStoryReactionsList.flags |= 2;
                }
                this.e = true;
                if4.b("SelfStoryViewsPage reactions load next " + storyItem.id + " " + this.l + " offset=" + tL_getStoryReactionsList.offset);
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_getStoryReactionsList, new RequestDelegate(this) {
                    public final bba b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                final bba bbaVar = this.b;
                                final int[] iArr = r2;
                                ul.e3(new Runnable() {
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
                                        bba bbaVar2 = bbaVar;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = bbaVar2.r;
                                                ArrayList arrayList2 = bbaVar2.h;
                                                int i4 = bbaVar2.d;
                                                TL_stories.StoryItem storyItem3 = bbaVar2.b;
                                                ArrayList arrayList3 = bbaVar2.g;
                                                if (iArr2[0] != bbaVar2.o) {
                                                    if4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                    return;
                                                }
                                                bbaVar2.e = false;
                                                bbaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    qm6 qm6Var = qh7.s1(i4).O1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i5 = 0;
                                                        while (i5 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (qm6Var.d(storyView.user_id)) {
                                                                qm6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i5++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    qh7.s1(i4).k4(storyViewsList.users, false);
                                                    qh7.s1(i4).d4(storyViewsList.chats, false);
                                                    gk7.a0(i4).o1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (bbaVar2.l) {
                                                        bbaVar2.l = false;
                                                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                            bbaVar2.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z6 = bbaVar2.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z6) {
                                                        arrayList2.addAll(arrayList4);
                                                        bbaVar2.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (!storyViewsList.views.isEmpty()) {
                                                        bbaVar2.m = true;
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                        bbaVar2.m = false;
                                                    }
                                                    String str2 = storyViewsList.next_offset;
                                                    bbaVar2.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        bbaVar2.m = z2;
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
                                                                i7 = o7f.c(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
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
                                                        yt7.f(i4).k(330, new Object[0]);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bbaVar2.a = 0;
                                                    }
                                                    bbaVar2.m = false;
                                                }
                                                if4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bbaVar2.m);
                                                for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                    ((cba) arrayList.get(i10)).c(bbaVar2);
                                                }
                                                if (arrayList3.size() < 20 && bbaVar2.m) {
                                                    bbaVar2.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList5 = bbaVar2.r;
                                                TL_stories.StoryItem storyItem5 = bbaVar2.b;
                                                int i11 = bbaVar2.d;
                                                ArrayList arrayList6 = bbaVar2.i;
                                                if (iArr2[0] != bbaVar2.o) {
                                                    if4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                    return;
                                                }
                                                bbaVar2.e = false;
                                                bbaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    qh7.s1(i11).k4(tL_storyReactionsList.users, false);
                                                    qh7.s1(i11).d4(tL_storyReactionsList.chats, false);
                                                    gk7.a0(i11).o1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (bbaVar2.l) {
                                                        bbaVar2.l = false;
                                                        for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                            bbaVar2.p.add(Long.valueOf(ai3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        bbaVar2.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                        bbaVar2.m = true;
                                                    } else {
                                                        bbaVar2.m = false;
                                                    }
                                                    String str3 = tL_storyReactionsList.next_offset;
                                                    bbaVar2.n = str3;
                                                    if (TextUtils.isEmpty(str3)) {
                                                        bbaVar2.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i13 = bbaVar2.a;
                                                    int i14 = tL_storyReactionsList.count;
                                                    if (i13 != i14) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    bbaVar2.a = i14;
                                                    if (z5) {
                                                        yt7.f(i11).k(330, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bbaVar2.a = 0;
                                                    }
                                                    bbaVar2.m = false;
                                                }
                                                if4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bbaVar2.m);
                                                for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                    ((cba) arrayList5.get(i15)).c(bbaVar2);
                                                }
                                                if (arrayList6.size() < 20 && bbaVar2.m) {
                                                    bbaVar2.c();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final bba bbaVar2 = this.b;
                                final int[] iArr2 = r2;
                                ul.e3(new Runnable() {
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
                                        bba bbaVar22 = bbaVar2;
                                        switch (b) {
                                            case 0:
                                                ArrayList arrayList = bbaVar22.r;
                                                ArrayList arrayList2 = bbaVar22.h;
                                                int i4 = bbaVar22.d;
                                                TL_stories.StoryItem storyItem3 = bbaVar22.b;
                                                ArrayList arrayList3 = bbaVar22.g;
                                                if (iArr22[0] != bbaVar22.o) {
                                                    if4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                    return;
                                                }
                                                bbaVar22.e = false;
                                                bbaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    qm6 qm6Var = qh7.s1(i4).O1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i5 = 0;
                                                        while (i5 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (qm6Var.d(storyView.user_id)) {
                                                                qm6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i5++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    qh7.s1(i4).k4(storyViewsList.users, false);
                                                    qh7.s1(i4).d4(storyViewsList.chats, false);
                                                    gk7.a0(i4).o1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (bbaVar22.l) {
                                                        bbaVar22.l = false;
                                                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                            bbaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z6 = bbaVar22.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z6) {
                                                        arrayList2.addAll(arrayList4);
                                                        bbaVar22.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (!storyViewsList.views.isEmpty()) {
                                                        bbaVar22.m = true;
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                        bbaVar22.m = false;
                                                    }
                                                    String str2 = storyViewsList.next_offset;
                                                    bbaVar22.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        bbaVar22.m = z2;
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
                                                                i7 = o7f.c(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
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
                                                        yt7.f(i4).k(330, new Object[0]);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bbaVar22.a = 0;
                                                    }
                                                    bbaVar22.m = false;
                                                }
                                                if4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bbaVar22.m);
                                                for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                    ((cba) arrayList.get(i10)).c(bbaVar22);
                                                }
                                                if (arrayList3.size() < 20 && bbaVar22.m) {
                                                    bbaVar22.c();
                                                    return;
                                                }
                                                return;
                                            default:
                                                ArrayList arrayList5 = bbaVar22.r;
                                                TL_stories.StoryItem storyItem5 = bbaVar22.b;
                                                int i11 = bbaVar22.d;
                                                ArrayList arrayList6 = bbaVar22.i;
                                                if (iArr22[0] != bbaVar22.o) {
                                                    if4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                    return;
                                                }
                                                bbaVar22.e = false;
                                                bbaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    qh7.s1(i11).k4(tL_storyReactionsList.users, false);
                                                    qh7.s1(i11).d4(tL_storyReactionsList.chats, false);
                                                    gk7.a0(i11).o1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (bbaVar22.l) {
                                                        bbaVar22.l = false;
                                                        for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                            bbaVar22.p.add(Long.valueOf(ai3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        bbaVar22.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                        bbaVar22.m = true;
                                                    } else {
                                                        bbaVar22.m = false;
                                                    }
                                                    String str3 = tL_storyReactionsList.next_offset;
                                                    bbaVar22.n = str3;
                                                    if (TextUtils.isEmpty(str3)) {
                                                        bbaVar22.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i13 = bbaVar22.a;
                                                    int i14 = tL_storyReactionsList.count;
                                                    if (i13 != i14) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    bbaVar22.a = i14;
                                                    if (z5) {
                                                        yt7.f(i11).k(330, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bbaVar22.a = 0;
                                                    }
                                                    bbaVar22.m = false;
                                                }
                                                if4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bbaVar22.m);
                                                for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                    ((cba) arrayList5.get(i15)).c(bbaVar22);
                                                }
                                                if (arrayList6.size() < 20 && bbaVar22.m) {
                                                    bbaVar22.c();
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
            TL_stories.TL_stories_getStoryViewsList tL_stories_getStoryViewsList = new TL_stories.TL_stories_getStoryViewsList();
            tL_stories_getStoryViewsList.id = storyItem.id;
            tL_stories_getStoryViewsList.peer = qh7.s1(i2).j1(j);
            if (this.q) {
                tL_stories_getStoryViewsList.q = "";
                tL_stories_getStoryViewsList.just_contacts = false;
                tL_stories_getStoryViewsList.reactions_first = true;
            } else {
                String str2 = qaaVar.c;
                tL_stories_getStoryViewsList.q = str2;
                if (!TextUtils.isEmpty(str2)) {
                    tL_stories_getStoryViewsList.flags |= 2;
                }
                tL_stories_getStoryViewsList.just_contacts = qaaVar.b;
                tL_stories_getStoryViewsList.reactions_first = qaaVar.a;
            }
            if (this.l || this.g.size() < 20) {
                i = 20;
            }
            tL_stories_getStoryViewsList.limit = i;
            String str3 = this.n;
            tL_stories_getStoryViewsList.offset = str3;
            if (str3 == null) {
                tL_stories_getStoryViewsList.offset = "";
            }
            this.e = true;
            if4.b("SelfStoryViewsPage load next " + storyItem.id + " " + this.l + " offset=" + tL_stories_getStoryViewsList.offset + " q" + tL_stories_getStoryViewsList.q + " " + tL_stories_getStoryViewsList.just_contacts + " " + tL_stories_getStoryViewsList.reactions_first);
            int sendRequest2 = ConnectionsManager.getInstance(i2).sendRequest(tL_stories_getStoryViewsList, new RequestDelegate(this) {
                public final bba b;

                {
                    this.b = this;
                }

                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (r3) {
                        case 0:
                            final bba bbaVar = this.b;
                            final int[] iArr2 = r2;
                            ul.e3(new Runnable() {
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
                                    bba bbaVar22 = bbaVar;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = bbaVar22.r;
                                            ArrayList arrayList2 = bbaVar22.h;
                                            int i4 = bbaVar22.d;
                                            TL_stories.StoryItem storyItem3 = bbaVar22.b;
                                            ArrayList arrayList3 = bbaVar22.g;
                                            if (iArr22[0] != bbaVar22.o) {
                                                if4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                return;
                                            }
                                            bbaVar22.e = false;
                                            bbaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                qm6 qm6Var = qh7.s1(i4).O1().M;
                                                if (storyViewsList.views != null) {
                                                    int i5 = 0;
                                                    while (i5 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (qm6Var.d(storyView.user_id)) {
                                                            qm6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i5++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                qh7.s1(i4).k4(storyViewsList.users, false);
                                                qh7.s1(i4).d4(storyViewsList.chats, false);
                                                gk7.a0(i4).o1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (bbaVar22.l) {
                                                    bbaVar22.l = false;
                                                    for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                        bbaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z6 = bbaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z6) {
                                                    arrayList2.addAll(arrayList4);
                                                    bbaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (!storyViewsList.views.isEmpty()) {
                                                    bbaVar22.m = true;
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                    bbaVar22.m = false;
                                                }
                                                String str22 = storyViewsList.next_offset;
                                                bbaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    bbaVar22.m = z2;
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
                                                            i7 = o7f.c(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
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
                                                    yt7.f(i4).k(330, new Object[0]);
                                                } else {
                                                    i3 = 0;
                                                }
                                            } else {
                                                i3 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bbaVar22.a = 0;
                                                }
                                                bbaVar22.m = false;
                                            }
                                            if4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bbaVar22.m);
                                            for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                ((cba) arrayList.get(i10)).c(bbaVar22);
                                            }
                                            if (arrayList3.size() < 20 && bbaVar22.m) {
                                                bbaVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = bbaVar22.r;
                                            TL_stories.StoryItem storyItem5 = bbaVar22.b;
                                            int i11 = bbaVar22.d;
                                            ArrayList arrayList6 = bbaVar22.i;
                                            if (iArr22[0] != bbaVar22.o) {
                                                if4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                return;
                                            }
                                            bbaVar22.e = false;
                                            bbaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                qh7.s1(i11).k4(tL_storyReactionsList.users, false);
                                                qh7.s1(i11).d4(tL_storyReactionsList.chats, false);
                                                gk7.a0(i11).o1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (bbaVar22.l) {
                                                    bbaVar22.l = false;
                                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                        bbaVar22.p.add(Long.valueOf(ai3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    bbaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                    bbaVar22.m = true;
                                                } else {
                                                    bbaVar22.m = false;
                                                }
                                                String str32 = tL_storyReactionsList.next_offset;
                                                bbaVar22.n = str32;
                                                if (TextUtils.isEmpty(str32)) {
                                                    bbaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i13 = bbaVar22.a;
                                                int i14 = tL_storyReactionsList.count;
                                                if (i13 != i14) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                bbaVar22.a = i14;
                                                if (z5) {
                                                    yt7.f(i11).k(330, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bbaVar22.a = 0;
                                                }
                                                bbaVar22.m = false;
                                            }
                                            if4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bbaVar22.m);
                                            for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                ((cba) arrayList5.get(i15)).c(bbaVar22);
                                            }
                                            if (arrayList6.size() < 20 && bbaVar22.m) {
                                                bbaVar22.c();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final bba bbaVar2 = this.b;
                            final int[] iArr22 = r2;
                            ul.e3(new Runnable() {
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
                                    bba bbaVar22 = bbaVar2;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = bbaVar22.r;
                                            ArrayList arrayList2 = bbaVar22.h;
                                            int i4 = bbaVar22.d;
                                            TL_stories.StoryItem storyItem3 = bbaVar22.b;
                                            ArrayList arrayList3 = bbaVar22.g;
                                            if (iArr222[0] != bbaVar22.o) {
                                                if4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                return;
                                            }
                                            bbaVar22.e = false;
                                            bbaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                qm6 qm6Var = qh7.s1(i4).O1().M;
                                                if (storyViewsList.views != null) {
                                                    int i5 = 0;
                                                    while (i5 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i5);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (qm6Var.d(storyView.user_id)) {
                                                            qm6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i5++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                qh7.s1(i4).k4(storyViewsList.users, false);
                                                qh7.s1(i4).d4(storyViewsList.chats, false);
                                                gk7.a0(i4).o1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (bbaVar22.l) {
                                                    bbaVar22.l = false;
                                                    for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                                        bbaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i6)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z6 = bbaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z6) {
                                                    arrayList2.addAll(arrayList4);
                                                    bbaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (!storyViewsList.views.isEmpty()) {
                                                    bbaVar22.m = true;
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                    bbaVar22.m = false;
                                                }
                                                String str22 = storyViewsList.next_offset;
                                                bbaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    bbaVar22.m = z2;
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
                                                            i7 = o7f.c(i7, 1, storyViewsList.users.get(i7).id, storyViews2.recent_viewers);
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
                                                    yt7.f(i4).k(330, new Object[0]);
                                                } else {
                                                    i3 = 0;
                                                }
                                            } else {
                                                i3 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bbaVar22.a = 0;
                                                }
                                                bbaVar22.m = false;
                                            }
                                            if4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bbaVar22.m);
                                            for (int i10 = i3; i10 < arrayList.size(); i10++) {
                                                ((cba) arrayList.get(i10)).c(bbaVar22);
                                            }
                                            if (arrayList3.size() < 20 && bbaVar22.m) {
                                                bbaVar22.c();
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = bbaVar22.r;
                                            TL_stories.StoryItem storyItem5 = bbaVar22.b;
                                            int i11 = bbaVar22.d;
                                            ArrayList arrayList6 = bbaVar22.i;
                                            if (iArr222[0] != bbaVar22.o) {
                                                if4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                return;
                                            }
                                            bbaVar22.e = false;
                                            bbaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                qh7.s1(i11).k4(tL_storyReactionsList.users, false);
                                                qh7.s1(i11).d4(tL_storyReactionsList.chats, false);
                                                gk7.a0(i11).o1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (bbaVar22.l) {
                                                    bbaVar22.l = false;
                                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                                        bbaVar22.p.add(Long.valueOf(ai3.n(((TL_stories.StoryReaction) arrayList6.get(i12)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    bbaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (!tL_storyReactionsList.reactions.isEmpty()) {
                                                    bbaVar22.m = true;
                                                } else {
                                                    bbaVar22.m = false;
                                                }
                                                String str32 = tL_storyReactionsList.next_offset;
                                                bbaVar22.n = str32;
                                                if (TextUtils.isEmpty(str32)) {
                                                    bbaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i13 = bbaVar22.a;
                                                int i14 = tL_storyReactionsList.count;
                                                if (i13 != i14) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                bbaVar22.a = i14;
                                                if (z5) {
                                                    yt7.f(i11).k(330, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bbaVar22.a = 0;
                                                }
                                                bbaVar22.m = false;
                                            }
                                            if4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bbaVar22.m);
                                            for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                                                ((cba) arrayList5.get(i15)).c(bbaVar22);
                                            }
                                            if (arrayList6.size() < 20 && bbaVar22.m) {
                                                bbaVar22.c();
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

    public final void e(qaa qaaVar, boolean z, boolean z2) {
        qaa qaaVar2 = new qaa();
        qaaVar2.a = qaaVar.a;
        qaaVar2.b = qaaVar.b;
        qaaVar2.c = qaaVar.c;
        int i = 0;
        if (!z) {
            qaaVar2.b = false;
        }
        if (!z2) {
            qaaVar2.a = true;
        }
        qaa qaaVar3 = this.s;
        if (!qaaVar3.equals(qaaVar2)) {
            qaaVar3.a = qaaVar2.a;
            qaaVar3.b = qaaVar2.b;
            qaaVar3.c = qaaVar2.c;
            if (!this.f && this.q) {
                a();
                while (true) {
                    ArrayList arrayList = this.r;
                    if (i < arrayList.size()) {
                        ((cba) arrayList.get(i)).c(this);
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
