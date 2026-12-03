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
public final class dc2 extends e implements as7 {
    public zb2 E;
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
    public ac2 a;
    public mc9 b;
    public ira c;
    public f54 d;
    public cc2 e;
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
        es7 f = es7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(es7.T, this.h, 0, bool, bool);
        pl.f3(new qb2(this, (byte) 2), 1000L);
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

    public final void b0(qd[] qdVarArr, TLRPC.Chat chat, tg5 tg5Var) {
        qd qdVar = qdVarArr[0];
        if (qdVar != null) {
            try {
                qdVar.dismiss();
            } catch (Throwable unused) {
            }
            qdVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        es7 f = es7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(es7.T, this.h, 0, bool, bool);
        pl.f3(new qb2(this, (byte) 1), 1000L);
        if (tg5Var != null) {
            removeSelfFromStack();
            tg5Var.finishFragment();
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
        this.simpleActionBar.setTitle(qf6.M0(2131751346, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 25));
        ira a = this.simpleActionBar.C().a(0, 2131232506);
        a.N();
        a.E0 = new p20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(qf6.M0(2131745548, null));
        this.e = new cc2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f54 f54Var = new f54(context, null);
        this.d = f54Var;
        f54Var.b();
        this.d.setText(qf6.M0(2131747885, null));
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new w86(1, false));
        mc9 mc9Var2 = this.b;
        ac2 ac2Var = new ac2(this, context);
        this.a = ac2Var;
        mc9Var2.setAdapter(ac2Var);
        mc9 mc9Var3 = this.b;
        if (!qf6.a0) {
            i = 2;
        }
        mc9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        frameLayout.addView(this.d, sye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, tg5 tg5Var) {
        if (chat == null) {
            return;
        }
        if (!oe2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new f92(this, tg5Var, (byte) 3), null);
            return;
        }
        qd qdVar = null;
        if (tg5Var == null) {
            qdVar = new qd(3, null, getParentActivity());
        }
        qd[] qdVarArr = {qdVar};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = ah7.i1(this.f);
        tL_channels_setDiscussionGroup.group = ah7.i1(chat);
        pl.f3(new rb2(this, qdVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new zu0(this, qdVarArr, chat, tg5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb2 zb2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == es7.T) {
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
            int i3 = ah7.u5;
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
                if (chat != null && (zb2Var = this.E) != null) {
                    if (!this.Q) {
                        zb2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.P) {
                        this.E.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == es7.y1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                so5 so5Var = this.parentLayout;
                if (so5Var != null && so5Var.getLastFragment() == this) {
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
            ira iraVar = this.c;
            if (iraVar != null) {
                iraVar.setVisibility(8);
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
                pl.f3(new qb2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        uub.X(textView, wtb.j5, null);
        textView.setTextSize(1, 16.0f);
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!oe2.t0(chat)) {
            a0 = qf6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751333, chat.title, this.f.title);
        } else {
            boolean t0 = oe2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = qf6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751335, str, chat2.title);
            } else {
                a0 = qf6.a0("DiscussionLinkGroupPublicAlert", null, 2131751334, str, chat2.title);
            }
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = a10.l(a0, "\n\n");
            l.append(qf6.M0(2131751336, null));
            a0 = l.toString();
        }
        textView.setText(pl.U2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.s(pl.M(12.0f));
        bf0 bf0Var = new bf0(getParentActivity());
        bf0Var.setRoundRadius(pl.M(20.0f));
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(bf0Var, sye.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        zt2.t(textView2, wtb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (qf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = qf6.a0;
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
        if (qf6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, sye.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        pc0Var.p(chat);
        bf0Var.g(chat, pc0Var);
        alertDialog$Builder.j(qf6.M0(2131751337, null), new qe(this, N0, chat, (byte) 28));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc2.g0():void");
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        tb2 tb2Var = new tb2(this, (byte) 0);
        arrayList.add(new wub(this.b, 0, new Class[]{mn6.class}, new String[]{"statusColor"}, (Drawable[]) null, tb2Var, wtb.y6));
        arrayList.add(new wub(this.b, 0, new Class[]{mn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, tb2Var, wtb.n6));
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
                            mc9 mc9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = mc9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = mc9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = mc9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.b.getChildAt(i2);
                            } else {
                                mc9 mc9Var2 = this.b;
                                if (i == 1) {
                                    P = mc9Var2.X(i2);
                                } else if (i == 2) {
                                    P = mc9Var2.Q(i2);
                                } else {
                                    P = mc9Var2.P(i2);
                                }
                            }
                            if (P instanceof mn6) {
                                mn6 mn6Var = (mn6) P;
                                mn6Var.P = true;
                                mn6Var.I = w0;
                                mn6Var.J = w02;
                                if (i != 0) {
                                    ((mn6) P).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, es7.T);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, es7.y1);
        e0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.T);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.y1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ac2 ac2Var = this.a;
        if (ac2Var != null) {
            ac2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
