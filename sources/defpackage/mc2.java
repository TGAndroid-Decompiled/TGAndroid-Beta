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
public final class mc2 extends e implements zu7 {
    public ic2 E;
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
    public jc2 a;
    public hf9 b;
    public eua c;
    public n54 d;
    public lc2 e;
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
        dv7 f = dv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(dv7.V, this.h, 0, bool, bool);
        bm.g3(new zb2(this, (byte) 2), 1000L);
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
        hashSet.add(Integer.valueOf(nwb.v6));
        hashSet.add(Integer.valueOf(nwb.u6));
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.g9));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final void b0(de[] deVarArr, TLRPC.Chat chat, ki5 ki5Var) {
        de deVar = deVarArr[0];
        if (deVar != null) {
            try {
                deVar.dismiss();
            } catch (Throwable unused) {
            }
            deVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        dv7 f = dv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(dv7.V, this.h, 0, bool, bool);
        bm.g3(new zb2(this, (byte) 1), 1000L);
        if (ki5Var != null) {
            removeSelfFromStack();
            ki5Var.finishFragment();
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
        this.simpleActionBar.setTitle(kh6.M0(2131751347, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 25));
        eua a = this.simpleActionBar.E().a(0, 2131232512);
        a.N();
        a.E0 = new z20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        this.e = new lc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n54 n54Var = new n54(context, null);
        this.d = n54Var;
        n54Var.b();
        this.d.setText(kh6.M0(2131747837, null));
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new ra6(1, false));
        hf9 hf9Var2 = this.b;
        jc2 jc2Var = new jc2(this, context);
        this.a = jc2Var;
        hf9Var2.setAdapter(jc2Var);
        hf9 hf9Var3 = this.b;
        if (!kh6.a0) {
            i = 2;
        }
        hf9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        frameLayout.addView(this.d, k1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, ki5 ki5Var) {
        if (chat == null) {
            return;
        }
        if (!we2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new n92(this, ki5Var, (byte) 3), null);
            return;
        }
        de deVar = null;
        if (ki5Var == null) {
            deVar = new de(3, null, getParentActivity());
        }
        de[] deVarArr = {deVar};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = xi7.i1(this.f);
        tL_channels_setDiscussionGroup.group = xi7.i1(chat);
        bm.g3(new ac2(this, deVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new jv0(this, deVarArr, chat, ki5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ic2 ic2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == dv7.V) {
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
            int i3 = xi7.w5;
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
                if (chat != null && (ic2Var = this.E) != null) {
                    if (!this.Q) {
                        ic2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.P) {
                        this.E.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == dv7.A1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                jq5 jq5Var = this.parentLayout;
                if (jq5Var != null && jq5Var.getLastFragment() == this) {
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
            eua euaVar = this.c;
            if (euaVar != null) {
                euaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new tf(this, (byte) 13));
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
                this.r = new de(3, null, getParentActivity());
                bm.g3(new zb2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        lxb.X(textView, nwb.j5, null);
        textView.setTextSize(1, 16.0f);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!we2.t0(chat)) {
            a0 = kh6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751334, chat.title, this.f.title);
        } else {
            boolean t0 = we2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = kh6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751336, str, chat2.title);
            } else {
                a0 = kh6.a0("DiscussionLinkGroupPublicAlert", null, 2131751335, str, chat2.title);
            }
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = k10.l(a0, "\n\n");
            l.append(kh6.M0(2131751337, null));
            a0 = l.toString();
        }
        textView.setText(bm.V2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.s(bm.M(12.0f));
        lf0 lf0Var = new lf0(getParentActivity());
        lf0Var.setRoundRadius(bm.M(20.0f));
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(lf0Var, k1f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        bh4.w(textView2, nwb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = kh6.a0;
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
        frameLayout.addView(textView2, k1f.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (kh6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, k1f.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        zc0Var.p(chat);
        lf0Var.g(chat, zc0Var);
        alertDialog$Builder.j(kh6.M0(2131751338, null), new cf(this, N0, chat, (byte) 28));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc2.g0():void");
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cc2 cc2Var = new cc2(this, (byte) 0);
        arrayList.add(new nxb(this.b, 0, new Class[]{jp6.class}, new String[]{"statusColor"}, (Drawable[]) null, cc2Var, nwb.y6));
        arrayList.add(new nxb(this.b, 0, new Class[]{jp6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, cc2Var, nwb.n6));
        return arrayList;
    }

    public final void h0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.b != null) {
                int x0 = nwb.x0(null, nwb.y6, false);
                int x02 = nwb.x0(null, nwb.n6, false);
                if (!this.R || x0 != this.S || x02 != this.T) {
                    this.R = true;
                    this.S = x0;
                    this.T = x02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            hf9 hf9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = hf9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = hf9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = hf9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.b.getChildAt(i2);
                            } else {
                                hf9 hf9Var2 = this.b;
                                if (i == 1) {
                                    P = hf9Var2.X(i2);
                                } else if (i == 2) {
                                    P = hf9Var2.Q(i2);
                                } else {
                                    P = hf9Var2.P(i2);
                                }
                            }
                            if (P instanceof jp6) {
                                jp6 jp6Var = (jp6) P;
                                jp6Var.P = true;
                                jp6Var.I = x0;
                                jp6Var.J = x02;
                                if (i != 0) {
                                    ((jp6) P).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, dv7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, dv7.A1);
        e0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.A1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        jc2 jc2Var = this.a;
        if (jc2Var != null) {
            jc2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
