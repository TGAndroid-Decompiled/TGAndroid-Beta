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
public final class se2 extends e implements r28 {
    public oe2 H;
    public long I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public pe2 a;
    public un9 b;
    public c4b c;
    public aa4 d;
    public re2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public ef r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.p6));
        hashSet.add(Integer.valueOf(d7c.o6));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.a9));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131751312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 26));
        c4b a = this.simpleActionBar.F().a(0, 2131232517);
        a.N();
        a.H0 = new j40(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        this.e = new re2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        aa4 aa4Var = new aa4(context, null);
        this.d = aa4Var;
        aa4Var.b();
        this.d.setText(uo6.M0(2131747736, null));
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new bi6(1, false));
        un9 un9Var2 = this.b;
        pe2 pe2Var = new pe2(this, context);
        this.a = pe2Var;
        un9Var2.setAdapter(pe2Var);
        un9 un9Var3 = this.b;
        if (!uo6.a0) {
            i = 2;
        }
        un9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        frameLayout.addView(this.d, eff.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 11));
        n0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oe2 oe2Var;
        TLRPC.Chat O0;
        TLRPC.Chat chat = null;
        if (i == v28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            if (j == this.I) {
                this.h = chatFull;
                l0();
                n0();
                return;
            }
            TLRPC.Chat chat2 = this.n;
            if (chat2 != null && chat2.id == j) {
                try {
                    this.r.dismiss();
                } catch (Throwable unused) {
                }
                this.r = null;
                m0(this.n, false);
                this.n = null;
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = cq7.A5;
            if ((intValue & 8192) != 0 && this.f != null) {
                TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(this.f.id));
                if (O02 != null) {
                    this.f = O02;
                }
                if (this.w.size() > 0 && (O0 = getMessagesController().O0(Long.valueOf(((TLRPC.Chat) this.w.get(0)).id))) != null) {
                    this.w.set(0, O0);
                }
                if (this.s) {
                    if (this.w.size() > 0) {
                        chat = (TLRPC.Chat) this.w.get(0);
                    }
                } else {
                    chat = this.f;
                }
                if (chat != null && (oe2Var = this.H) != null) {
                    if (!this.T) {
                        oe2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.S) {
                        this.H.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == v28.A1) {
            if ((-this.I) == ((Long) objArr[0]).longValue()) {
                dx5 dx5Var = this.parentLayout;
                if (dx5Var != null && dx5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void g0(ef[] efVarArr) {
        try {
            efVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        efVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        v28 f = v28.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(v28.V, this.h, 0, bool, bool);
        cn.h3(new fe2(this, (byte) 2), 1000L);
        if (!this.s) {
            finishFragment();
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ie2 ie2Var = new ie2(this, (byte) 0);
        arrayList.add(new h8c(this.b, 0, new Class[]{ww6.class}, new String[]{"statusColor"}, (Drawable[]) null, ie2Var, d7c.s6));
        arrayList.add(new h8c(this.b, 0, new Class[]{ww6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ie2Var, d7c.h6));
        return arrayList;
    }

    public final void h0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void i0(ef[] efVarArr, TLRPC.Chat chat, fp5 fp5Var) {
        ef efVar = efVarArr[0];
        if (efVar != null) {
            try {
                efVar.dismiss();
            } catch (Throwable unused) {
            }
            efVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        v28 f = v28.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(v28.V, this.h, 0, bool, bool);
        cn.h3(new fe2(this, (byte) 1), 1000L);
        if (fp5Var != null) {
            removeSelfFromStack();
            fp5Var.finishFragment();
            return;
        }
        finishFragment();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void k0(TLRPC.Chat chat, fp5 fp5Var) {
        if (chat == null) {
            return;
        }
        if (!fh2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new jb2(this, fp5Var, (byte) 3), null);
            return;
        }
        ef efVar = null;
        if (fp5Var == null) {
            efVar = new ef(3, null, getParentActivity());
        }
        ef[] efVarArr = {efVar};
        TLMethod_channels_setDiscussionGroup tLMethod_channels_setDiscussionGroup = new TLMethod_channels_setDiscussionGroup();
        tLMethod_channels_setDiscussionGroup.broadcast = cq7.k1(this.f);
        tLMethod_channels_setDiscussionGroup.group = cq7.k1(chat);
        cn.h3(new ge2(this, efVarArr, getConnectionsManager().sendRequest(tLMethod_channels_setDiscussionGroup, new vw0(this, efVarArr, chat, fp5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void l0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.h.linked_chat_id));
            if (O0 != null) {
                this.w.add(O0);
            }
            c4b c4bVar = this.c;
            if (c4bVar != null) {
                c4bVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLMethod_channels_getGroupsForDiscussion(), new ug(this, (byte) 13));
        }
    }

    public final void m0(TLRPC.Chat chat, boolean z) {
        int i;
        String a0;
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.ChatFull P0 = getMessagesController().P0(chat.id);
        int i6 = 3;
        if (P0 == null) {
            if (z) {
                getMessagesController().j3(0, chat.id, true);
                this.n = chat;
                this.r = new ef(3, null, getParentActivity());
                cn.h3(new fe2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        f8c.X(textView, d7c.d5, null);
        textView.setTextSize(1, 16.0f);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!fh2.t0(chat)) {
            a0 = uo6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751299, chat.title, this.f.title);
        } else {
            boolean t0 = fh2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = uo6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751301, str, chat2.title);
            } else {
                a0 = uo6.a0("DiscussionLinkGroupPublicAlert", null, 2131751300, str, chat2.title);
            }
        }
        if (P0.hidden_prehistory) {
            StringBuilder l = y50.l(a0, "\n\n");
            l.append(uo6.M0(2131751302, null));
            a0 = l.toString();
        }
        textView.setText(cn.W2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        le0 le0Var = new le0((z6c) null);
        le0Var.s(cn.M(12.0f));
        yg0 yg0Var = new yg0(getParentActivity());
        yg0Var.setRoundRadius(cn.M(20.0f));
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(yg0Var, eff.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        pl4.w(textView2, d7c.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = uo6.a0;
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
        frameLayout.addView(textView2, eff.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (uo6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, eff.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        le0Var.p(chat);
        yg0Var.g(chat, le0Var);
        alertDialog$Builder.j(uo6.M0(2131751303, null), new eg(this, P0, chat, (byte) 28));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void n0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se2.n0():void");
    }

    public final void o0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.b != null) {
                int v0 = d7c.v0(null, d7c.s6, false);
                int v02 = d7c.v0(null, d7c.h6, false);
                if (!this.U || v0 != this.V || v02 != this.W) {
                    this.U = true;
                    this.V = v0;
                    this.W = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            un9 un9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = un9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = un9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = un9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.b.getChildAt(i2);
                            } else {
                                un9 un9Var2 = this.b;
                                if (i == 1) {
                                    R = un9Var2.Z(i2);
                                } else if (i == 2) {
                                    R = un9Var2.S(i2);
                                } else {
                                    R = un9Var2.R(i2);
                                }
                            }
                            if (R instanceof ww6) {
                                ww6 ww6Var = (ww6) R;
                                ww6Var.S = true;
                                ww6Var.L = v0;
                                ww6Var.M = v02;
                                if (i != 0) {
                                    ((ww6) R).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, v28.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v28.A1);
        l0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v28.A1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        pe2 pe2Var = this.a;
        if (pe2Var != null) {
            pe2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            o0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
