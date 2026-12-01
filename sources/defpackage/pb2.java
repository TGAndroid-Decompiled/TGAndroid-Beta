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
public final class pb2 extends e implements kr7 {
    public lb2 E;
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
    public mb2 a;
    public ub9 b;
    public sqa c;
    public j44 d;
    public ob2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public hd r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final void Z(hd[] hdVarArr) {
        try {
            hdVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        hdVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        or7 f = or7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(or7.T, this.h, 0, bool, bool);
        gl.e3(new cb2(this, (byte) 2), 1000L);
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
        hashSet.add(Integer.valueOf(etb.v6));
        hashSet.add(Integer.valueOf(etb.u6));
        hashSet.add(Integer.valueOf(etb.m6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.g9));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    public final void b0(hd[] hdVarArr, TLRPC.Chat chat, xf5 xf5Var) {
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            try {
                hdVar.dismiss();
            } catch (Throwable unused) {
            }
            hdVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        or7 f = or7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(or7.T, this.h, 0, bool, bool);
        gl.e3(new cb2(this, (byte) 1), 1000L);
        if (xf5Var != null) {
            removeSelfFromStack();
            xf5Var.finishFragment();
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
        this.simpleActionBar.setTitle(ue6.M0(2131751346, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 25));
        sqa a = this.simpleActionBar.F().a(0, 2131232506);
        a.N();
        a.E0 = new b20(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(ue6.M0(2131745554, null));
        this.e = new ob2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.d = j44Var;
        j44Var.b();
        this.d.setText(ue6.M0(2131747888, null));
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new a86(1, false));
        ub9 ub9Var2 = this.b;
        mb2 mb2Var = new mb2(this, context);
        this.a = mb2Var;
        ub9Var2.setAdapter(mb2Var);
        ub9 ub9Var3 = this.b;
        if (!ue6.a0) {
            i = 2;
        }
        ub9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, vxe.c(-1.0f, -1));
        frameLayout.addView(this.d, vxe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        g0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, xf5 xf5Var) {
        if (chat == null) {
            return;
        }
        if (!ae2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new r82(this, xf5Var, (byte) 3), null);
            return;
        }
        hd hdVar = null;
        if (xf5Var == null) {
            hdVar = new hd(3, null, getParentActivity());
        }
        hd[] hdVarArr = {hdVar};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = fg7.i1(this.f);
        tL_channels_setDiscussionGroup.group = fg7.i1(chat);
        gl.e3(new db2(this, hdVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new mu0(this, hdVarArr, chat, xf5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lb2 lb2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == or7.T) {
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
            int i3 = fg7.s5;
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
                if (chat != null && (lb2Var = this.E) != null) {
                    if (!this.Q) {
                        lb2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.P) {
                        this.E.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == or7.y1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                wn5 wn5Var = this.parentLayout;
                if (wn5Var != null && wn5Var.getLastFragment() == this) {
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
            sqa sqaVar = this.c;
            if (sqaVar != null) {
                sqaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new xe(this, (byte) 13));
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
                this.r = new hd(3, null, getParentActivity());
                gl.e3(new cb2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        cub.X(textView, etb.j5, null);
        textView.setTextSize(1, 16.0f);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!ae2.t0(chat)) {
            a0 = ue6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751333, chat.title, this.f.title);
        } else {
            boolean t0 = ae2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = ue6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751335, str, chat2.title);
            } else {
                a0 = ue6.a0("DiscussionLinkGroupPublicAlert", null, 2131751334, str, chat2.title);
            }
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = m00.l(a0, "\n\n");
            l.append(ue6.M0(2131751336, null));
            a0 = l.toString();
        }
        textView.setText(gl.T2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.s(gl.M(12.0f));
        ne0 ne0Var = new ne0(getParentActivity());
        ne0Var.setRoundRadius(gl.M(20.0f));
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(ne0Var, vxe.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        nf4.x(textView2, etb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = ue6.a0;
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
        frameLayout.addView(textView2, vxe.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (ue6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, vxe.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        bc0Var.p(chat);
        ne0Var.g(chat, bc0Var);
        alertDialog$Builder.j(ue6.M0(2131751337, null), new he(this, N0, chat, (byte) 28));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb2.g0():void");
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 0);
        arrayList.add(new eub(this.b, 0, new Class[]{rm6.class}, new String[]{"statusColor"}, (Drawable[]) null, fb2Var, etb.y6));
        arrayList.add(new eub(this.b, 0, new Class[]{rm6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, etb.n6));
        return arrayList;
    }

    public final void h0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.b != null) {
                int w0 = etb.w0(null, etb.y6, false);
                int w02 = etb.w0(null, etb.n6, false);
                if (!this.R || w0 != this.S || w02 != this.T) {
                    this.R = true;
                    this.S = w0;
                    this.T = w02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            ub9 ub9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = ub9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = ub9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = ub9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.b.getChildAt(i2);
                            } else {
                                ub9 ub9Var2 = this.b;
                                if (i == 1) {
                                    P = ub9Var2.X(i2);
                                } else if (i == 2) {
                                    P = ub9Var2.Q(i2);
                                } else {
                                    P = ub9Var2.P(i2);
                                }
                            }
                            if (P instanceof rm6) {
                                rm6 rm6Var = (rm6) P;
                                rm6Var.P = true;
                                rm6Var.I = w0;
                                rm6Var.J = w02;
                                if (i != 0) {
                                    ((rm6) P).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, or7.T);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, or7.y1);
        e0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, or7.T);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, or7.y1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        mb2 mb2Var = this.a;
        if (mb2Var != null) {
            mb2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
