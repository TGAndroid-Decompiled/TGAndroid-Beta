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
public final class rb2 extends e implements kp7 {
    public nb2 E;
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
    public ob2 a;
    public u99 b;
    public moa c;
    public g44 d;
    public qb2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public ie r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final void Z(ie[] ieVarArr) {
        try {
            ieVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        ieVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        op7 f = op7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(op7.T, this.h, 0, bool, bool);
        hm.d3(new eb2(this, (byte) 2), 1000L);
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
        hashSet.add(Integer.valueOf(brb.v6));
        hashSet.add(Integer.valueOf(brb.u6));
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.g9));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final void b0(ie[] ieVarArr, TLRPC.Chat chat, re5 re5Var) {
        ie ieVar = ieVarArr[0];
        if (ieVar != null) {
            try {
                ieVar.dismiss();
            } catch (Throwable unused) {
            }
            ieVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        op7 f = op7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(op7.T, this.h, 0, bool, bool);
        hm.d3(new eb2(this, (byte) 1), 1000L);
        if (re5Var != null) {
            removeSelfFromStack();
            re5Var.finishFragment();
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
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131751322, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 26));
        moa a = this.simpleActionBar.v().a(0, 2131232503);
        a.N();
        a.C0 = new q20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        this.e = new qb2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g44 g44Var = new g44(context, null);
        this.d = g44Var;
        g44Var.b();
        this.d.setText(nd6.M0(2131747866, null));
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new v66(1, false));
        u99 u99Var2 = this.b;
        ob2 ob2Var = new ob2(this, context);
        this.a = ob2Var;
        u99Var2.setAdapter(ob2Var);
        u99 u99Var3 = this.b;
        if (!nd6.a0) {
            i = 2;
        }
        u99Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        frameLayout.addView(this.d, dve.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 11));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, re5 re5Var) {
        if (chat == null) {
            return;
        }
        if (!de2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new t82(this, re5Var, (byte) 3), null);
            return;
        }
        ie ieVar = null;
        if (re5Var == null) {
            ieVar = new ie(3, null, getParentActivity());
        }
        ie[] ieVarArr = {ieVar};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = ye7.j1(this.f);
        tL_channels_setDiscussionGroup.group = ye7.j1(chat);
        hm.d3(new fb2(this, ieVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new av0(this, ieVarArr, chat, re5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nb2 nb2Var;
        TLRPC.Chat N0;
        TLRPC.Chat chat = null;
        if (i == op7.T) {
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
            int i3 = ye7.t5;
            if ((intValue & 8192) != 0 && this.f != null) {
                TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(this.f.id));
                if (N02 != null) {
                    this.f = N02;
                }
                if (this.w.size() > 0 && (N0 = getMessagesController().N0(Long.valueOf(((TLRPC.Chat) this.w.get(0)).id))) != null) {
                    this.w.set(0, N0);
                }
                if (this.s) {
                    if (this.w.size() > 0) {
                        chat = (TLRPC.Chat) this.w.get(0);
                    }
                } else {
                    chat = this.f;
                }
                if (chat != null && (nb2Var = this.E) != null) {
                    if (!this.Q) {
                        nb2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.P) {
                        this.E.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == op7.y1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                qm5 qm5Var = this.parentLayout;
                if (qm5Var != null && qm5Var.getLastFragment() == this) {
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
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.h.linked_chat_id));
            if (N0 != null) {
                this.w.add(N0);
            }
            moa moaVar = this.c;
            if (moaVar != null) {
                moaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new zf(this, (byte) 13));
        }
    }

    public final void f0(TLRPC.Chat chat, boolean z) {
        int i;
        String a0;
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.ChatFull O0 = getMessagesController().O0(chat.id);
        int i6 = 3;
        if (O0 == null) {
            if (z) {
                getMessagesController().f3(0, chat.id, true);
                this.n = chat;
                this.r = new ie(3, null, getParentActivity());
                hm.d3(new eb2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        asb.X(textView, brb.j5, null);
        textView.setTextSize(1, 16.0f);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!de2.t0(chat)) {
            a0 = nd6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751309, chat.title, this.f.title);
        } else {
            boolean t0 = de2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = nd6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751311, str, chat2.title);
            } else {
                a0 = nd6.a0("DiscussionLinkGroupPublicAlert", null, 2131751310, str, chat2.title);
            }
        }
        if (O0.hidden_prehistory) {
            StringBuilder l = b10.l(a0, "\n\n");
            l.append(nd6.M0(2131751312, null));
            a0 = l.toString();
        }
        textView.setText(hm.S2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.s(hm.L(12.0f));
        df0 df0Var = new df0(getParentActivity());
        df0Var.setRoundRadius(hm.L(20.0f));
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(df0Var, dve.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        te4.w(textView2, brb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = nd6.a0;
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
        frameLayout.addView(textView2, dve.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (nd6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, dve.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        rc0Var.p(chat);
        df0Var.g(chat, rc0Var);
        alertDialog$Builder.j(nd6.M0(2131751313, null), new jf(this, O0, chat, (byte) 28));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb2.g0():void");
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ib2 ib2Var = new ib2(this, (byte) 0);
        arrayList.add(new csb(this.b, 0, new Class[]{ll6.class}, new String[]{"statusColor"}, (Drawable[]) null, ib2Var, brb.y6));
        arrayList.add(new csb(this.b, 0, new Class[]{ll6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ib2Var, brb.n6));
        return arrayList;
    }

    public final void h0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.b != null) {
                int w0 = brb.w0(null, brb.y6, false);
                int w02 = brb.w0(null, brb.n6, false);
                if (!this.R || w0 != this.S || w02 != this.T) {
                    this.R = true;
                    this.S = w0;
                    this.T = w02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            u99 u99Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = u99Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = u99Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = u99Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.b.getChildAt(i2);
                            } else {
                                u99 u99Var2 = this.b;
                                if (i == 1) {
                                    P = u99Var2.X(i2);
                                } else if (i == 2) {
                                    P = u99Var2.Q(i2);
                                } else {
                                    P = u99Var2.P(i2);
                                }
                            }
                            if (P instanceof ll6) {
                                ll6 ll6Var = (ll6) P;
                                ll6Var.P = true;
                                ll6Var.I = w0;
                                ll6Var.J = w02;
                                if (i != 0) {
                                    ((ll6) P).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, op7.T);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, op7.y1);
        e0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.T);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, op7.y1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ob2 ob2Var = this.a;
        if (ob2Var != null) {
            ob2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
