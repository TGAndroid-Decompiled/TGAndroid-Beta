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
import org.telegram.tlgen.TLMethod_channels_getGroupsForDiscussion;
import org.telegram.tlgen.TLMethod_channels_setDiscussionGroup;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class oc2 extends e implements tw7 {
    public kc2 E;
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
    public lc2 a;
    public bi9 b;
    public kxa c;
    public a64 d;
    public nc2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public de r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final void Z(de[] deVarArr) {
        try {
            deVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        deVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        xw7 f = xw7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(xw7.V, this.h, 0, bool, bool);
        bm.h3(new bc2(this, (byte) 2), 1000L);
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
        hashSet.add(Integer.valueOf(p0c.p6));
        hashSet.add(Integer.valueOf(p0c.o6));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.a9));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    public final void b0(de[] deVarArr, TLRPC.Chat chat, uj5 uj5Var) {
        de deVar = deVarArr[0];
        if (deVar != null) {
            try {
                deVar.dismiss();
            } catch (Throwable unused) {
            }
            deVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        xw7 f = xw7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(xw7.V, this.h, 0, bool, bool);
        bm.h3(new bc2(this, (byte) 1), 1000L);
        if (uj5Var != null) {
            removeSelfFromStack();
            uj5Var.finishFragment();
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
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131751345, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 26));
        kxa a = this.simpleActionBar.D().a(0, 2131232516);
        a.N();
        a.E0 = new y20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        this.e = new nc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a64 a64Var = new a64(context, null);
        this.d = a64Var;
        a64Var.b();
        this.d.setText(wi6.M0(2131747764, null));
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new cc6(1, false));
        bi9 bi9Var2 = this.b;
        lc2 lc2Var = new lc2(this, context);
        this.a = lc2Var;
        bi9Var2.setAdapter(lc2Var);
        bi9 bi9Var3 = this.b;
        if (!wi6.a0) {
            i = 2;
        }
        bi9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, n6f.c(-1.0f, -1));
        frameLayout.addView(this.d, n6f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, uj5 uj5Var) {
        if (chat == null) {
            return;
        }
        if (!bf2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new g92(this, uj5Var, (byte) 3), null);
            return;
        }
        de deVar = null;
        if (uj5Var == null) {
            deVar = new de(3, null, getParentActivity());
        }
        de[] deVarArr = {deVar};
        TLMethod_channels_setDiscussionGroup tLMethod_channels_setDiscussionGroup = new TLMethod_channels_setDiscussionGroup();
        tLMethod_channels_setDiscussionGroup.broadcast = pk7.i1(this.f);
        tLMethod_channels_setDiscussionGroup.group = pk7.i1(chat);
        bm.h3(new cc2(this, deVarArr, getConnectionsManager().sendRequest(tLMethod_channels_setDiscussionGroup, new fv0(this, deVarArr, chat, uj5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kc2 kc2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == xw7.V) {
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
            int i3 = pk7.w5;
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
                if (chat != null && (kc2Var = this.E) != null) {
                    if (!this.Q) {
                        kc2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.P) {
                        this.E.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == xw7.A1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                tr5 tr5Var = this.parentLayout;
                if (tr5Var != null && tr5Var.getLastFragment() == this) {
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
            kxa kxaVar = this.c;
            if (kxaVar != null) {
                kxaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLMethod_channels_getGroupsForDiscussion(), new tf(this, (byte) 13));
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
                getMessagesController().g3(0, chat.id, true);
                this.n = chat;
                this.r = new de(3, null, getParentActivity());
                bm.h3(new bc2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        r1c.X(textView, p0c.d5, null);
        textView.setTextSize(1, 16.0f);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!bf2.t0(chat)) {
            a0 = wi6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751332, chat.title, this.f.title);
        } else {
            boolean t0 = bf2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = wi6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751334, str, chat2.title);
            } else {
                a0 = wi6.a0("DiscussionLinkGroupPublicAlert", null, 2131751333, str, chat2.title);
            }
        }
        if (N0.hidden_prehistory) {
            StringBuilder m = o40.m(a0, "\n\n");
            m.append(wi6.M0(2131751335, null));
            a0 = m.toString();
        }
        textView.setText(bm.W2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.s(bm.M(12.0f));
        mf0 mf0Var = new mf0(getParentActivity());
        mf0Var.setRoundRadius(bm.M(20.0f));
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(mf0Var, n6f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        xu2.s(textView2, p0c.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = wi6.a0;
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
        frameLayout.addView(textView2, n6f.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (wi6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, n6f.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        ad0Var.p(chat);
        mf0Var.g(chat, ad0Var);
        alertDialog$Builder.j(wi6.M0(2131751336, null), new cf(this, N0, chat, (byte) 28));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc2.g0():void");
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ec2 ec2Var = new ec2(this, (byte) 0);
        arrayList.add(new t1c(this.b, 0, new Class[]{xq6.class}, new String[]{"statusColor"}, (Drawable[]) null, ec2Var, p0c.s6));
        arrayList.add(new t1c(this.b, 0, new Class[]{xq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ec2Var, p0c.h6));
        return arrayList;
    }

    public final void h0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.b != null) {
                int v0 = p0c.v0(null, p0c.s6, false);
                int v02 = p0c.v0(null, p0c.h6, false);
                if (!this.R || v0 != this.S || v02 != this.T) {
                    this.R = true;
                    this.S = v0;
                    this.T = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            bi9 bi9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = bi9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = bi9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = bi9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.b.getChildAt(i2);
                            } else {
                                bi9 bi9Var2 = this.b;
                                if (i == 1) {
                                    R = bi9Var2.Z(i2);
                                } else if (i == 2) {
                                    R = bi9Var2.S(i2);
                                } else {
                                    R = bi9Var2.R(i2);
                                }
                            }
                            if (R instanceof xq6) {
                                xq6 xq6Var = (xq6) R;
                                xq6Var.P = true;
                                xq6Var.I = v0;
                                xq6Var.J = v02;
                                if (i != 0) {
                                    ((xq6) R).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, xw7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, xw7.A1);
        e0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, xw7.A1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        lc2 lc2Var = this.a;
        if (lc2Var != null) {
            lc2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
