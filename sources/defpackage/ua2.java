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
public final class ua2 extends e implements ap7 {
    public qa2 E;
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
    public ra2 a;
    public l99 b;
    public doa c;
    public k34 d;
    public ta2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public hd r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final void X(hd[] hdVarArr) {
        try {
            hdVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        hdVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        ep7 f = ep7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ep7.T, this.h, 0, bool, bool);
        gl.e3(new ha2(this, (byte) 2), 1000L);
        if (!this.s) {
            finishFragment();
        }
    }

    public final void Y(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void Z(hd[] hdVarArr, TLRPC.Chat chat, vd5 vd5Var) {
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            try {
                hdVar.dismiss();
            } catch (Throwable unused) {
            }
            hdVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        ep7 f = ep7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ep7.T, this.h, 0, bool, bool);
        gl.e3(new ha2(this, (byte) 1), 1000L);
        if (vd5Var != null) {
            removeSelfFromStack();
            vd5Var.finishFragment();
            return;
        }
        finishFragment();
    }

    public final void a0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.v6));
        hashSet.add(Integer.valueOf(pqb.u6));
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.g9));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final void b0(TLRPC.Chat chat, vd5 vd5Var) {
        if (chat == null) {
            return;
        }
        if (!fd2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new w72(this, vd5Var, (byte) 3), null);
            return;
        }
        hd hdVar = null;
        if (vd5Var == null) {
            hdVar = new hd(3, null, getParentActivity());
        }
        hd[] hdVarArr = {hdVar};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = ce7.i1(this.f);
        tL_channels_setDiscussionGroup.group = ce7.i1(chat);
        gl.e3(new ia2(this, hdVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new au0(this, hdVarArr, chat, vd5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void c0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.h.linked_chat_id));
            if (M0 != null) {
                this.w.add(M0);
            }
            doa doaVar = this.c;
            if (doaVar != null) {
                doaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new xe(this, (byte) 13));
        }
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.O = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(sc6.M0(2131751346, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 26));
        doa a = this.simpleActionBar.v().a(0, 2131232505);
        a.N();
        a.C0 = new q10(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        this.e = new ta2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k34 k34Var = new k34(context, null);
        this.d = k34Var;
        k34Var.b();
        this.d.setText(sc6.M0(2131747890, null));
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new a66(1, false));
        l99 l99Var2 = this.b;
        ra2 ra2Var = new ra2(this, context);
        this.a = ra2Var;
        l99Var2.setAdapter(ra2Var);
        l99 l99Var3 = this.b;
        if (!sc6.a0) {
            i = 2;
        }
        l99Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        frameLayout.addView(this.d, que.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        e0();
        return this.fragmentView;
    }

    public final void d0(TLRPC.Chat chat, boolean z) {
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
                gl.e3(new ha2(this, (byte) 0), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        nrb.X(textView, pqb.j5, null);
        textView.setTextSize(1, 16.0f);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!fd2.t0(chat)) {
            a0 = sc6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751333, chat.title, this.f.title);
        } else {
            boolean t0 = fd2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            if (!t0) {
                a0 = sc6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751335, str, chat2.title);
            } else {
                a0 = sc6.a0("DiscussionLinkGroupPublicAlert", null, 2131751334, str, chat2.title);
            }
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = b00.l(a0, "\n\n");
            l.append(sc6.M0(2131751336, null));
            a0 = l.toString();
        }
        textView.setText(gl.T2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.s(gl.M(12.0f));
        de0 de0Var = new de0(getParentActivity());
        de0Var.setRoundRadius(gl.M(20.0f));
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(de0Var, que.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        me4.w(textView2, pqb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = sc6.a0;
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
        frameLayout.addView(textView2, que.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (sc6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, que.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        rb0Var.p(chat);
        de0Var.g(chat, rb0Var);
        alertDialog$Builder.j(sc6.M0(2131751337, null), new he(this, N0, chat, (byte) 28));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        showDialog(alertDialog$Builder.a);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qa2 qa2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == ep7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            if (j == this.F) {
                this.h = chatFull;
                c0();
                e0();
                return;
            }
            TLRPC.Chat chat2 = this.n;
            if (chat2 != null && chat2.id == j) {
                try {
                    this.r.dismiss();
                } catch (Throwable unused) {
                }
                this.r = null;
                d0(this.n, false);
                this.n = null;
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ce7.s5;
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
                if (chat != null && (qa2Var = this.E) != null) {
                    if (!this.Q) {
                        qa2Var.setJoinRequest(chat.join_request);
                    }
                    if (!this.P) {
                        this.E.setJoinToSend(chat.join_to_send);
                    }
                }
            }
        } else if (i == ep7.y1) {
            if ((-this.F) == ((Long) objArr[0]).longValue()) {
                vl5 vl5Var = this.parentLayout;
                if (vl5Var != null && vl5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void e0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua2.e0():void");
    }

    public final void f0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.b != null) {
                int w0 = pqb.w0(null, pqb.y6, false);
                int w02 = pqb.w0(null, pqb.n6, false);
                if (!this.R || w0 != this.S || w02 != this.T) {
                    this.R = true;
                    this.S = w0;
                    this.T = w02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            l99 l99Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = l99Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = l99Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = l99Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.b.getChildAt(i2);
                            } else {
                                l99 l99Var2 = this.b;
                                if (i == 1) {
                                    P = l99Var2.X(i2);
                                } else if (i == 2) {
                                    P = l99Var2.Q(i2);
                                } else {
                                    P = l99Var2.P(i2);
                                }
                            }
                            if (P instanceof qk6) {
                                qk6 qk6Var = (qk6) P;
                                qk6Var.P = true;
                                qk6Var.I = w0;
                                qk6Var.J = w02;
                                if (i != 0) {
                                    ((qk6) P).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ka2 ka2Var = new ka2(this, (byte) 0);
        arrayList.add(new prb(this.b, 0, new Class[]{qk6.class}, new String[]{"statusColor"}, (Drawable[]) null, ka2Var, pqb.y6));
        arrayList.add(new prb(this.b, 0, new Class[]{qk6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ka2Var, pqb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ep7.T);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ep7.y1);
        c0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ep7.T);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ep7.y1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ra2 ra2Var = this.a;
        if (ra2Var != null) {
            ra2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
