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
public final class kc2 extends e implements nu7 {
    public gc2 E;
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
    public hc2 a;
    public ye9 b;
    public xta c;
    public l54 d;
    public jc2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public ce r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final void a0(ce[] ceVarArr) {
        try {
            ceVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        ceVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        ru7 f = ru7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ru7.V, this.h, 0, bool, bool);
        am.g3(new xb2(this, (byte) 2), 1000L);
        if (!this.s) {
            finishFragment();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.v6));
        hashSet.add(Integer.valueOf(jwb.u6));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.g9));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    public final void b0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void c0(ce[] ceVarArr, TLRPC.Chat chat, ji5 ji5Var) {
        ce ceVar = ceVarArr[0];
        if (ceVar != null) {
            try {
                ceVar.dismiss();
            } catch (Throwable unused) {
            }
            ceVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        ru7 f = ru7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ru7.V, this.h, 0, bool, bool);
        am.g3(new xb2(this, (byte) 1), 1000L);
        if (ji5Var != null) {
            removeSelfFromStack();
            ji5Var.finishFragment();
            return;
        }
        finishFragment();
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.O = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(jh6.M0(2131751348, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 26));
        xta a = this.simpleActionBar.D().a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        this.e = new jc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l54 l54Var = new l54(context, null);
        this.d = l54Var;
        l54Var.b();
        this.d.setText(jh6.M0(2131747829, null));
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new pa6(1, false));
        ye9 ye9Var2 = this.b;
        hc2 hc2Var = new hc2(this, context);
        this.a = hc2Var;
        ye9Var2.setAdapter(hc2Var);
        ye9 ye9Var3 = this.b;
        if (!jh6.a0) {
            i = 2;
        }
        ye9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        frameLayout.addView(this.d, b1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        h0();
        return this.fragmentView;
    }

    public final void d0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gc2 gc2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == ru7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            if (j == this.F) {
                this.h = chatFull;
                f0();
                h0();
                return;
            }
            TLRPC.Chat chat2 = this.n;
            if (chat2 != null && chat2.id == j) {
                try {
                    this.r.dismiss();
                } catch (Throwable unused) {
                }
                this.r = null;
                g0(this.n, false);
                this.n = null;
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = li7.w5;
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
                if (chat != null && (gc2Var = this.E) != null) {
                    if (!this.Q) {
                        gc2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.P) {
                        this.E.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == ru7.A1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                iq5 iq5Var = this.parentLayout;
                if (iq5Var != null && iq5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void e0(TLRPC.Chat chat, ji5 ji5Var) {
        if (chat == null) {
            return;
        }
        if (!ve2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new l92(this, ji5Var, (byte) 3), null);
            return;
        }
        ce ceVar = null;
        if (ji5Var == null) {
            ceVar = new ce(3, null, getParentActivity());
        }
        ce[] ceVarArr = {ceVar};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = li7.i1(this.f);
        tL_channels_setDiscussionGroup.group = li7.i1(chat);
        am.g3(new yb2(this, ceVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new jv0(this, ceVarArr, chat, ji5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void f0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.h.linked_chat_id));
            if (M0 != null) {
                this.w.add(M0);
            }
            xta xtaVar = this.c;
            if (xtaVar != null) {
                xtaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new sf(this, (byte) 13));
        }
    }

    public final void g0(TLRPC.Chat chat, boolean z) {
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
                this.r = new ce(3, null, getParentActivity());
                am.g3(new xb2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        hxb.X(textView, jwb.j5, null);
        textView.setTextSize(1, 16.0f);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!ve2.t0(chat)) {
            a0 = jh6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751335, chat.title, this.f.title);
        } else {
            boolean t0 = ve2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = jh6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751337, str, chat2.title);
            } else {
                a0 = jh6.a0("DiscussionLinkGroupPublicAlert", null, 2131751336, str, chat2.title);
            }
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = j10.l(a0, "\n\n");
            l.append(jh6.M0(2131751338, null));
            a0 = l.toString();
        }
        textView.setText(am.V2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.s(am.M(12.0f));
        lf0 lf0Var = new lf0(getParentActivity());
        lf0Var.setRoundRadius(am.M(20.0f));
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(lf0Var, b1f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        ah4.w(textView2, jwb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = jh6.a0;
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
        frameLayout.addView(textView2, b1f.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (jh6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, b1f.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        zc0Var.p(chat);
        lf0Var.g(chat, zc0Var);
        alertDialog$Builder.j(jh6.M0(2131751339, null), new bf(this, N0, chat, (byte) 28));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        showDialog(alertDialog$Builder.a);
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ac2 ac2Var = new ac2(this, (byte) 0);
        arrayList.add(new jxb(this.b, 0, new Class[]{ip6.class}, new String[]{"statusColor"}, (Drawable[]) null, ac2Var, jwb.y6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ip6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ac2Var, jwb.n6));
        return arrayList;
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc2.h0():void");
    }

    public final void i0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.b != null) {
                int x0 = jwb.x0(null, jwb.y6, false);
                int x02 = jwb.x0(null, jwb.n6, false);
                if (!this.R || x0 != this.S || x02 != this.T) {
                    this.R = true;
                    this.S = x0;
                    this.T = x02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            ye9 ye9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = ye9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = ye9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = ye9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.b.getChildAt(i2);
                            } else {
                                ye9 ye9Var2 = this.b;
                                if (i == 1) {
                                    P = ye9Var2.X(i2);
                                } else if (i == 2) {
                                    P = ye9Var2.Q(i2);
                                } else {
                                    P = ye9Var2.P(i2);
                                }
                            }
                            if (P instanceof ip6) {
                                ip6 ip6Var = (ip6) P;
                                ip6Var.P = true;
                                ip6Var.I = x0;
                                ip6Var.J = x02;
                                if (i != 0) {
                                    ((ip6) P).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ru7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ru7.A1);
        f0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ru7.A1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        hc2 hc2Var = this.a;
        if (hc2Var != null) {
            hc2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
