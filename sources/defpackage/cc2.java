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
public final class cc2 extends e implements nt7 {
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
    public td9 b;
    public usa c;
    public f54 d;
    public bc2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public qd r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final void Z(qd[] qdVarArr) {
        try {
            qdVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        qdVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        rt7 f = rt7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(rt7.V, this.h, 0, bool, bool);
        pl.f3(new pb2(this, (byte) 2), 1000L);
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
        hashSet.add(Integer.valueOf(lvb.v6));
        hashSet.add(Integer.valueOf(lvb.u6));
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.g9));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    public final void b0(qd[] qdVarArr, TLRPC.Chat chat, ah5 ah5Var) {
        qd qdVar = qdVarArr[0];
        if (qdVar != null) {
            try {
                qdVar.dismiss();
            } catch (Throwable unused) {
            }
            qdVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        rt7 f = rt7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(rt7.V, this.h, 0, bool, bool);
        pl.f3(new pb2(this, (byte) 1), 1000L);
        if (ah5Var != null) {
            removeSelfFromStack();
            ah5Var.finishFragment();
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
        this.simpleActionBar.setTitle(ag6.M0(2131751346, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 25));
        usa a = this.simpleActionBar.D().a(0, 2131232510);
        a.N();
        a.E0 = new p20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        this.e = new bc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f54 f54Var = new f54(context, null);
        this.d = f54Var;
        f54Var.b();
        this.d.setText(ag6.M0(2131747845, null));
        td9 td9Var = new td9(context, null);
        this.b = td9Var;
        td9Var.x1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new g96(1, false));
        td9 td9Var2 = this.b;
        zb2 zb2Var = new zb2(this, context);
        this.a = zb2Var;
        td9Var2.setAdapter(zb2Var);
        td9 td9Var3 = this.b;
        if (!ag6.a0) {
            i = 2;
        }
        td9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, j0f.c(-1.0f, -1));
        frameLayout.addView(this.d, j0f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, ah5 ah5Var) {
        if (chat == null) {
            return;
        }
        if (!ne2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new e92(this, ah5Var, (byte) 3), null);
            return;
        }
        qd qdVar = null;
        if (ah5Var == null) {
            qdVar = new qd(3, null, getParentActivity());
        }
        qd[] qdVarArr = {qdVar};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = kh7.i1(this.f);
        tL_channels_setDiscussionGroup.group = kh7.i1(chat);
        pl.f3(new qb2(this, qdVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new zu0(this, qdVarArr, chat, ah5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yb2 yb2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == rt7.V) {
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
            int i3 = kh7.u5;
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
        } else if (i == rt7.A1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                zo5 zo5Var = this.parentLayout;
                if (zo5Var != null && zo5Var.getLastFragment() == this) {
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
            usa usaVar = this.c;
            if (usaVar != null) {
                usaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new gf(this, (byte) 13));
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
                this.r = new qd(3, null, getParentActivity());
                pl.f3(new pb2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        jwb.X(textView, lvb.j5, null);
        textView.setTextSize(1, 16.0f);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!ne2.t0(chat)) {
            a0 = ag6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751333, chat.title, this.f.title);
        } else {
            boolean t0 = ne2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = ag6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751335, str, chat2.title);
            } else {
                a0 = ag6.a0("DiscussionLinkGroupPublicAlert", null, 2131751334, str, chat2.title);
            }
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = a10.l(a0, "\n\n");
            l.append(ag6.M0(2131751336, null));
            a0 = l.toString();
        }
        textView.setText(pl.U2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.s(pl.M(12.0f));
        bf0 bf0Var = new bf0(getParentActivity());
        bf0Var.setRoundRadius(pl.M(20.0f));
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(bf0Var, j0f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        tg4.x(textView2, lvb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (ag6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = ag6.a0;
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
        frameLayout.addView(textView2, j0f.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (ag6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, j0f.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        pc0Var.p(chat);
        bf0Var.g(chat, pc0Var);
        alertDialog$Builder.j(ag6.M0(2131751337, null), new qe(this, N0, chat, (byte) 28));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc2.g0():void");
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 0);
        arrayList.add(new lwb(this.b, 0, new Class[]{wn6.class}, new String[]{"statusColor"}, (Drawable[]) null, sb2Var, lvb.y6));
        arrayList.add(new lwb(this.b, 0, new Class[]{wn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, lvb.n6));
        return arrayList;
    }

    public final void h0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.b != null) {
                int w0 = lvb.w0(null, lvb.y6, false);
                int w02 = lvb.w0(null, lvb.n6, false);
                if (!this.R || w0 != this.S || w02 != this.T) {
                    this.R = true;
                    this.S = w0;
                    this.T = w02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            td9 td9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = td9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = td9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = td9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.b.getChildAt(i2);
                            } else {
                                td9 td9Var2 = this.b;
                                if (i == 1) {
                                    P = td9Var2.X(i2);
                                } else if (i == 2) {
                                    P = td9Var2.Q(i2);
                                } else {
                                    P = td9Var2.P(i2);
                                }
                            }
                            if (P instanceof wn6) {
                                wn6 wn6Var = (wn6) P;
                                wn6Var.P = true;
                                wn6Var.I = w0;
                                wn6Var.J = w02;
                                if (i != 0) {
                                    ((wn6) P).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, rt7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, rt7.A1);
        e0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rt7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, rt7.A1);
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
            ef4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
