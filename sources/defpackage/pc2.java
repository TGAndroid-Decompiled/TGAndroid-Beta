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
public final class pc2 extends e implements ov7 {
    public lc2 E;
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
    public mc2 a;
    public eg9 b;
    public jva c;
    public c64 d;
    public oc2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public de r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final void a0(de[] deVarArr) {
        try {
            deVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        deVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        sv7 f = sv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(sv7.V, this.h, 0, bool, bool);
        bm.g3(new cc2(this, (byte) 2), 1000L);
        if (!this.s) {
            finishFragment();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.p6));
        hashSet.add(Integer.valueOf(eyb.o6));
        hashSet.add(Integer.valueOf(eyb.g6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.a9));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    public final void b0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void c0(de[] deVarArr, TLRPC.Chat chat, hj5 hj5Var) {
        de deVar = deVarArr[0];
        if (deVar != null) {
            try {
                deVar.dismiss();
            } catch (Throwable unused) {
            }
            deVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        sv7 f = sv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(sv7.V, this.h, 0, bool, bool);
        bm.g3(new cc2(this, (byte) 1), 1000L);
        if (hj5Var != null) {
            removeSelfFromStack();
            hj5Var.finishFragment();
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
        this.simpleActionBar.setTitle(ii6.M0(2131751348, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 26));
        jva a = this.simpleActionBar.D().a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(ii6.M0(2131745476, null));
        this.e = new oc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.d = c64Var;
        c64Var.b();
        this.d.setText(ii6.M0(2131747813, null));
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new ob6(1, false));
        eg9 eg9Var2 = this.b;
        mc2 mc2Var = new mc2(this, context);
        this.a = mc2Var;
        eg9Var2.setAdapter(mc2Var);
        eg9 eg9Var3 = this.b;
        if (!ii6.a0) {
            i = 2;
        }
        eg9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, j3f.c(-1.0f, -1));
        frameLayout.addView(this.d, j3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        h0();
        return this.fragmentView;
    }

    public final void d0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lc2 lc2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == sv7.V) {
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
            int i3 = mj7.w5;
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
                if (chat != null && (lc2Var = this.E) != null) {
                    if (!this.Q) {
                        lc2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.P) {
                        this.E.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == sv7.A1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                gr5 gr5Var = this.parentLayout;
                if (gr5Var != null && gr5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void e0(TLRPC.Chat chat, hj5 hj5Var) {
        if (chat == null) {
            return;
        }
        if (!bf2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new l92(this, hj5Var, (byte) 3), null);
            return;
        }
        de deVar = null;
        if (hj5Var == null) {
            deVar = new de(3, null, getParentActivity());
        }
        de[] deVarArr = {deVar};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = mj7.i1(this.f);
        tL_channels_setDiscussionGroup.group = mj7.i1(chat);
        bm.g3(new dc2(this, deVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new jv0(this, deVarArr, chat, hj5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void f0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.h.linked_chat_id));
            if (M0 != null) {
                this.w.add(M0);
            }
            jva jvaVar = this.c;
            if (jvaVar != null) {
                jvaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new tf(this, (byte) 13));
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
                this.r = new de(3, null, getParentActivity());
                bm.g3(new cc2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        gzb.X(textView, eyb.d5, null);
        textView.setTextSize(1, 16.0f);
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!bf2.t0(chat)) {
            a0 = ii6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751335, chat.title, this.f.title);
        } else {
            boolean t0 = bf2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = ii6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751337, str, chat2.title);
            } else {
                a0 = ii6.a0("DiscussionLinkGroupPublicAlert", null, 2131751336, str, chat2.title);
            }
        }
        if (N0.hidden_prehistory) {
            StringBuilder m = o40.m(a0, "\n\n");
            m.append(ii6.M0(2131751338, null));
            a0 = m.toString();
        }
        textView.setText(bm.V2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.s(bm.M(12.0f));
        mf0 mf0Var = new mf0(getParentActivity());
        mf0Var.setRoundRadius(bm.M(20.0f));
        if (ii6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(mf0Var, j3f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        zu2.s(textView2, eyb.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (ii6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = ii6.a0;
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
        frameLayout.addView(textView2, j3f.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (ii6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, j3f.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        ad0Var.p(chat);
        mf0Var.g(chat, ad0Var);
        alertDialog$Builder.j(ii6.M0(2131751339, null), new cf(this, N0, chat, (byte) 28));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        showDialog(alertDialog$Builder.a);
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 0);
        arrayList.add(new izb(this.b, 0, new Class[]{fq6.class}, new String[]{"statusColor"}, (Drawable[]) null, fc2Var, eyb.s6));
        arrayList.add(new izb(this.b, 0, new Class[]{fq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, eyb.h6));
        return arrayList;
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc2.h0():void");
    }

    public final void i0() {
        int attachedScrapChildCount;
        View Q;
        try {
            if (this.b != null) {
                int v0 = eyb.v0(null, eyb.s6, false);
                int v02 = eyb.v0(null, eyb.h6, false);
                if (!this.R || v0 != this.S || v02 != this.T) {
                    this.R = true;
                    this.S = v0;
                    this.T = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            eg9 eg9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = eg9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = eg9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = eg9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                Q = this.b.getChildAt(i2);
                            } else {
                                eg9 eg9Var2 = this.b;
                                if (i == 1) {
                                    Q = eg9Var2.Y(i2);
                                } else if (i == 2) {
                                    Q = eg9Var2.R(i2);
                                } else {
                                    Q = eg9Var2.Q(i2);
                                }
                            }
                            if (Q instanceof fq6) {
                                fq6 fq6Var = (fq6) Q;
                                fq6Var.P = true;
                                fq6Var.I = v0;
                                fq6Var.J = v02;
                                if (i != 0) {
                                    ((fq6) Q).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, sv7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, sv7.A1);
        f0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, sv7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, sv7.A1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        mc2 mc2Var = this.a;
        if (mc2Var != null) {
            mc2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
