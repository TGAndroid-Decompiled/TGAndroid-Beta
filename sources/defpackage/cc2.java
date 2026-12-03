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
public final class cc2 extends e implements zr7 {
    public yb2 E;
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
    public zb2 a;
    public lc9 b;
    public hra c;
    public e54 d;
    public bc2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public pd r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final void Z(pd[] pdVarArr) {
        try {
            pdVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        pdVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        ds7 f = ds7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ds7.T, this.h, 0, bool, bool);
        ol.e3(new pb2(this, (byte) 2), 1000L);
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
        hashSet.add(Integer.valueOf(wtb.v6));
        hashSet.add(Integer.valueOf(wtb.u6));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.g9));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    public final void b0(pd[] pdVarArr, TLRPC.Chat chat, rg5 rg5Var) {
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            try {
                pdVar.dismiss();
            } catch (Throwable unused) {
            }
            pdVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        ds7 f = ds7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ds7.T, this.h, 0, bool, bool);
        ol.e3(new pb2(this, (byte) 1), 1000L);
        if (rg5Var != null) {
            removeSelfFromStack();
            rg5Var.finishFragment();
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
        this.simpleActionBar.setTitle(of6.M0(2131751346, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 25));
        hra a = this.simpleActionBar.E().a(0, 2131232506);
        a.N();
        a.E0 = new o20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(of6.M0(2131745551, null));
        this.e = new bc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        e54 e54Var = new e54(context, null);
        this.d = e54Var;
        e54Var.b();
        this.d.setText(of6.M0(2131747885, null));
        lc9 lc9Var = new lc9(context, null);
        this.b = lc9Var;
        lc9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new u86(1, false));
        lc9 lc9Var2 = this.b;
        zb2 zb2Var = new zb2(this, context);
        this.a = zb2Var;
        lc9Var2.setAdapter(zb2Var);
        lc9 lc9Var3 = this.b;
        if (!of6.a0) {
            i = 2;
        }
        lc9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        frameLayout.addView(this.d, sye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, rg5 rg5Var) {
        if (chat == null) {
            return;
        }
        if (!ne2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new e92(this, rg5Var, (byte) 3), null);
            return;
        }
        pd pdVar = null;
        if (rg5Var == null) {
            pdVar = new pd(3, null, getParentActivity());
        }
        pd[] pdVarArr = {pdVar};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = yg7.i1(this.f);
        tL_channels_setDiscussionGroup.group = yg7.i1(chat);
        ol.e3(new qb2(this, pdVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new yu0(this, pdVarArr, chat, rg5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yb2 yb2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == ds7.T) {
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
            int i3 = yg7.s5;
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
                if (chat != null && (yb2Var = this.E) != null) {
                    if (!this.Q) {
                        yb2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.P) {
                        this.E.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == ds7.y1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                qo5 qo5Var = this.parentLayout;
                if (qo5Var != null && qo5Var.getLastFragment() == this) {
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
            hra hraVar = this.c;
            if (hraVar != null) {
                hraVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new ff(this, (byte) 13));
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
                getMessagesController().d3(0, chat.id, true);
                this.n = chat;
                this.r = new pd(3, null, getParentActivity());
                ol.e3(new pb2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        uub.X(textView, wtb.j5, null);
        textView.setTextSize(1, 16.0f);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!ne2.t0(chat)) {
            a0 = of6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751333, chat.title, this.f.title);
        } else {
            boolean t0 = ne2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = of6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751335, str, chat2.title);
            } else {
                a0 = of6.a0("DiscussionLinkGroupPublicAlert", null, 2131751334, str, chat2.title);
            }
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = z00.l(a0, "\n\n");
            l.append(of6.M0(2131751336, null));
            a0 = l.toString();
        }
        textView.setText(ol.T2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.s(ol.M(12.0f));
        af0 af0Var = new af0(getParentActivity());
        af0Var.setRoundRadius(ol.M(20.0f));
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(af0Var, sye.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        ig4.w(textView2, wtb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (of6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = of6.a0;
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
        frameLayout.addView(textView2, sye.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (of6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, sye.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        oc0Var.p(chat);
        af0Var.g(chat, oc0Var);
        alertDialog$Builder.j(of6.M0(2131751337, null), new pe(this, N0, chat, (byte) 28));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc2.g0():void");
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 0);
        arrayList.add(new wub(this.b, 0, new Class[]{kn6.class}, new String[]{"statusColor"}, (Drawable[]) null, sb2Var, wtb.y6));
        arrayList.add(new wub(this.b, 0, new Class[]{kn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, wtb.n6));
        return arrayList;
    }

    public final void h0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.b != null) {
                int w0 = wtb.w0(null, wtb.y6, false);
                int w02 = wtb.w0(null, wtb.n6, false);
                if (!this.R || w0 != this.S || w02 != this.T) {
                    this.R = true;
                    this.S = w0;
                    this.T = w02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            lc9 lc9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = lc9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = lc9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = lc9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.b.getChildAt(i2);
                            } else {
                                lc9 lc9Var2 = this.b;
                                if (i == 1) {
                                    P = lc9Var2.X(i2);
                                } else if (i == 2) {
                                    P = lc9Var2.Q(i2);
                                } else {
                                    P = lc9Var2.P(i2);
                                }
                            }
                            if (P instanceof kn6) {
                                kn6 kn6Var = (kn6) P;
                                kn6Var.P = true;
                                kn6Var.I = w0;
                                kn6Var.J = w02;
                                if (i != 0) {
                                    ((kn6) P).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ds7.T);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ds7.y1);
        e0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ds7.T);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ds7.y1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        zb2 zb2Var = this.a;
        if (zb2Var != null) {
            zb2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
