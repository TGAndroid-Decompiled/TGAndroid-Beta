package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class hc2 extends e implements ut7 {
    public dc2 E;
    public long F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public ec2 a;
    public ce9 b;
    public hta c;
    public j54 d;
    public gc2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public wd r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final void Z(wd[] wdVarArr) {
        try {
            wdVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        wdVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        yt7 f = yt7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(yt7.V, this.h, 0, bool, bool);
        ul.f3(new ub2(this, (byte) 2), 1000L);
        if (!this.s) {
            finishFragment();
        }
    }

    public final void a0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.v6));
        hashSet.add(Integer.valueOf(svb.u6));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.g9));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    public final void b0(wd[] wdVarArr, TLRPC.Chat chat, gh5 gh5Var) {
        wd wdVar = wdVarArr[0];
        if (wdVar != null) {
            try {
                wdVar.dismiss();
            } catch (Throwable unused) {
            }
            wdVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        yt7 f = yt7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(yt7.V, this.h, 0, bool, bool);
        ul.f3(new ub2(this, (byte) 1), 1000L);
        if (gh5Var != null) {
            removeSelfFromStack();
            gh5Var.finishFragment();
            return;
        }
        finishFragment();
    }

    public final void c0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.O = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fg6.M0(2131751347, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 25));
        hta a = this.simpleActionBar.D().a(0, 2131232510);
        a.N();
        a.E0 = new u20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        this.e = new gc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j54 j54Var = new j54(context, null);
        this.d = j54Var;
        j54Var.b();
        this.d.setText(fg6.M0(2131747846, null));
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new l96(1, false));
        ce9 ce9Var2 = this.b;
        ec2 ec2Var = new ec2(this, context);
        this.a = ec2Var;
        ce9Var2.setAdapter(ec2Var);
        ce9 ce9Var3 = this.b;
        if (!fg6.a0) {
            i = 2;
        }
        ce9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        frameLayout.addView(this.d, n0f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, gh5 gh5Var) {
        if (chat == null) {
            return;
        }
        if (!se2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new j92(this, gh5Var, (byte) 3), null);
            return;
        }
        wd wdVar = null;
        if (gh5Var == null) {
            wdVar = new wd(3, null, getParentActivity());
        }
        wd[] wdVarArr = {wdVar};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = qh7.i1(this.f);
        tL_channels_setDiscussionGroup.group = qh7.i1(chat);
        ul.f3(new vb2(this, wdVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new ev0(this, wdVarArr, chat, gh5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dc2 dc2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == yt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            if (j == this.F) {
                this.h = chatFull;
                e0();
                g0();
                return;
            }
            TLRPC.Chat chat2 = this.n;
            if (chat2 != null && chat2.id == j) {
                try {
                    this.r.dismiss();
                } catch (Throwable unused) {
                }
                this.r = null;
                f0(this.n, false);
                this.n = null;
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = qh7.w5;
            if ((intValue & 8192) != 0 && this.f != null) {
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.f.id));
                if (M02 != null) {
                    this.f = M02;
                }
                if (this.w.size() > 0 && (M0 = getMessagesController().M0(Long.valueOf(((TLRPC.Chat) this.w.get(0)).id))) != null) {
                    this.w.set(0, M0);
                }
                if (this.s) {
                    if (this.w.size() > 0) {
                        chat = (TLRPC.Chat) this.w.get(0);
                    }
                } else {
                    chat = this.f;
                }
                if (chat != null && (dc2Var = this.E) != null) {
                    if (!this.Q) {
                        dc2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.P) {
                        this.E.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == yt7.A1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                fp5 fp5Var = this.parentLayout;
                if (fp5Var != null && fp5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void e0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.h.linked_chat_id));
            if (M0 != null) {
                this.w.add(M0);
            }
            hta htaVar = this.c;
            if (htaVar != null) {
                htaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new nf(this, (byte) 13));
        }
    }

    public final void f0(TLRPC.Chat chat, boolean z) {
        int i;
        String a0;
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.ChatFull N0 = getMessagesController().N0(chat.id);
        int i6 = 3;
        if (N0 == null) {
            if (z) {
                getMessagesController().e3(0, chat.id, true);
                this.n = chat;
                this.r = new wd(3, null, getParentActivity());
                ul.f3(new ub2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        qwb.X(textView, svb.j5, null);
        textView.setTextSize(1, 16.0f);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!se2.t0(chat)) {
            a0 = fg6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751334, chat.title, this.f.title);
        } else {
            boolean t0 = se2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = fg6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751336, str, chat2.title);
            } else {
                a0 = fg6.a0("DiscussionLinkGroupPublicAlert", null, 2131751335, str, chat2.title);
            }
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = f10.l(a0, "\n\n");
            l.append(fg6.M0(2131751337, null));
            a0 = l.toString();
        }
        textView.setText(ul.U2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.s(ul.M(12.0f));
        gf0 gf0Var = new gf0(getParentActivity());
        gf0Var.setRoundRadius(ul.M(20.0f));
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(gf0Var, n0f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        xg4.w(textView2, svb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = fg6.a0;
        if (z2) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i7 = i4 | 48;
        int i8 = 76;
        if (z2) {
            i5 = 21;
        } else {
            i5 = 76;
        }
        float f = i5;
        if (!z2) {
            i8 = 21;
        }
        frameLayout.addView(textView2, n0f.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (fg6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, n0f.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        uc0Var.p(chat);
        gf0Var.g(chat, uc0Var);
        alertDialog$Builder.j(fg6.M0(2131751338, null), new we(this, N0, chat, (byte) 28));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc2.g0():void");
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xb2 xb2Var = new xb2(this, (byte) 0);
        arrayList.add(new swb(this.b, 0, new Class[]{co6.class}, new String[]{"statusColor"}, (Drawable[]) null, xb2Var, svb.y6));
        arrayList.add(new swb(this.b, 0, new Class[]{co6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, xb2Var, svb.n6));
        return arrayList;
    }

    public final void h0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.b != null) {
                int x0 = svb.x0(null, svb.y6, false);
                int x02 = svb.x0(null, svb.n6, false);
                if (!this.R || x0 != this.S || x02 != this.T) {
                    this.R = true;
                    this.S = x0;
                    this.T = x02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            ce9 ce9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = ce9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = ce9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = ce9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.b.getChildAt(i2);
                            } else {
                                ce9 ce9Var2 = this.b;
                                if (i == 1) {
                                    P = ce9Var2.X(i2);
                                } else if (i == 2) {
                                    P = ce9Var2.Q(i2);
                                } else {
                                    P = ce9Var2.P(i2);
                                }
                            }
                            if (P instanceof co6) {
                                co6 co6Var = (co6) P;
                                co6Var.P = true;
                                co6Var.I = x0;
                                co6Var.J = x02;
                                if (i != 0) {
                                    ((co6) P).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, yt7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yt7.A1);
        e0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yt7.A1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ec2 ec2Var = this.a;
        if (ec2Var != null) {
            ec2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
