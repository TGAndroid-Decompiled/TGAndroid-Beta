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
public final class va2 extends e implements hq7 {
    public ra2 E;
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
    public sa2 a;
    public ra9 b;
    public kpa c;
    public n34 d;
    public ua2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public id r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final void Y(id[] idVarArr) {
        try {
            idVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        idVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        lq7 f = lq7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(lq7.T, this.h, 0, bool, bool);
        hl.e3(new ia2(this, (byte) 2), 1000L);
        if (!this.s) {
            finishFragment();
        }
    }

    public final void Z(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void a0(id[] idVarArr, TLRPC.Chat chat, ze5 ze5Var) {
        id idVar = idVarArr[0];
        if (idVar != null) {
            try {
                idVar.dismiss();
            } catch (Throwable unused) {
            }
            idVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        lq7 f = lq7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(lq7.T, this.h, 0, bool, bool);
        hl.e3(new ia2(this, (byte) 1), 1000L);
        if (ze5Var != null) {
            removeSelfFromStack();
            ze5Var.finishFragment();
            return;
        }
        finishFragment();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.v6));
        hashSet.add(Integer.valueOf(xrb.u6));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.g9));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    public final void b0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void c0(TLRPC.Chat chat, ze5 ze5Var) {
        if (chat == null) {
            return;
        }
        if (!gd2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new x72(this, ze5Var, (byte) 3), null);
            return;
        }
        id idVar = null;
        if (ze5Var == null) {
            idVar = new id(3, null, getParentActivity());
        }
        id[] idVarArr = {idVar};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = ef7.i1(this.f);
        tL_channels_setDiscussionGroup.group = ef7.i1(chat);
        hl.e3(new ja2(this, idVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new au0(this, idVarArr, chat, ze5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.O = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(xd6.M0(2131751346, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 26));
        kpa a = this.simpleActionBar.u().a(0, 2131232505);
        a.N();
        a.C0 = new q10(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        this.e = new ua2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n34 n34Var = new n34(context, null);
        this.d = n34Var;
        n34Var.b();
        this.d.setText(xd6.M0(2131747890, null));
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new e76(1, false));
        ra9 ra9Var2 = this.b;
        sa2 sa2Var = new sa2(this, context);
        this.a = sa2Var;
        ra9Var2.setAdapter(sa2Var);
        ra9 ra9Var3 = this.b;
        if (!xd6.a0) {
            i = 2;
        }
        ra9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        frameLayout.addView(this.d, rwe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        f0();
        return this.fragmentView;
    }

    public final void d0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.h.linked_chat_id));
            if (M0 != null) {
                this.w.add(M0);
            }
            kpa kpaVar = this.c;
            if (kpaVar != null) {
                kpaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new ye(this, (byte) 13));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ra2 ra2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == lq7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            if (j == this.F) {
                this.h = chatFull;
                d0();
                f0();
                return;
            }
            TLRPC.Chat chat2 = this.n;
            if (chat2 != null && chat2.id == j) {
                try {
                    this.r.dismiss();
                } catch (Throwable unused) {
                }
                this.r = null;
                e0(this.n, false);
                this.n = null;
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ef7.s5;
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
                if (chat != null && (ra2Var = this.E) != null) {
                    if (!this.Q) {
                        ra2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.P) {
                        this.E.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == lq7.y1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                zm5 zm5Var = this.parentLayout;
                if (zm5Var != null && zm5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void e0(TLRPC.Chat chat, boolean z) {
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
                this.r = new id(3, null, getParentActivity());
                hl.e3(new ia2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        vsb.X(textView, xrb.j5, null);
        textView.setTextSize(1, 16.0f);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!gd2.t0(chat)) {
            a0 = xd6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751333, chat.title, this.f.title);
        } else {
            boolean t0 = gd2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = xd6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751335, str, chat2.title);
            } else {
                a0 = xd6.a0("DiscussionLinkGroupPublicAlert", null, 2131751334, str, chat2.title);
            }
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = b00.l(a0, "\n\n");
            l.append(xd6.M0(2131751336, null));
            a0 = l.toString();
        }
        textView.setText(hl.T2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.s(hl.M(12.0f));
        de0 de0Var = new de0(getParentActivity());
        de0Var.setRoundRadius(hl.M(20.0f));
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(de0Var, rwe.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        se4.x(textView2, xrb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = xd6.a0;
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
        frameLayout.addView(textView2, rwe.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (xd6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, rwe.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        rb0Var.p(chat);
        de0Var.g(chat, rb0Var);
        alertDialog$Builder.j(xd6.M0(2131751337, null), new ie(this, N0, chat, (byte) 28));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void f0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va2.f0():void");
    }

    public final void g0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.b != null) {
                int w0 = xrb.w0(null, xrb.y6, false);
                int w02 = xrb.w0(null, xrb.n6, false);
                if (!this.R || w0 != this.S || w02 != this.T) {
                    this.R = true;
                    this.S = w0;
                    this.T = w02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            ra9 ra9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = ra9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = ra9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = ra9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.b.getChildAt(i2);
                            } else {
                                ra9 ra9Var2 = this.b;
                                if (i == 1) {
                                    P = ra9Var2.X(i2);
                                } else if (i == 2) {
                                    P = ra9Var2.Q(i2);
                                } else {
                                    P = ra9Var2.P(i2);
                                }
                            }
                            if (P instanceof ul6) {
                                ul6 ul6Var = (ul6) P;
                                ul6Var.P = true;
                                ul6Var.I = w0;
                                ul6Var.J = w02;
                                if (i != 0) {
                                    ((ul6) P).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        la2 la2Var = new la2(this, (byte) 0);
        arrayList.add(new xsb(this.b, 0, new Class[]{ul6.class}, new String[]{"statusColor"}, (Drawable[]) null, la2Var, xrb.y6));
        arrayList.add(new xsb(this.b, 0, new Class[]{ul6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, la2Var, xrb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, lq7.T);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, lq7.y1);
        d0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.T);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, lq7.y1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        sa2 sa2Var = this.a;
        if (sa2Var != null) {
            sa2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
