package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_deleteExportedChatInvite;
import org.telegram.tlgen.TLMethod_messages_editExportedChatInvite;
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.tlgen.TLMethod_messages_getAdminsWithInvites;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvites;
import org.telegram.ui.ActionBar.e;
public final class nx6 extends e implements r28 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public mx6 a;
    public boolean a0;
    public un9 b;
    public int b0;
    public TLRPC.Chat c;
    public Drawable c0;
    public TLRPC.ChatFull d;
    public Drawable d0;
    public TLRPC.TL_chatInviteExported e;
    public Drawable e0;
    public final long f;
    public boolean f0;
    public boolean g0;
    public final boolean h;
    public boolean h0;
    public boolean i0;
    public final int j0;
    public boolean k0;
    public zm9 l0;
    public final ArrayList m0;
    public final long n;
    public final ArrayList n0;
    public final HashMap o0;
    public x56 p0;
    public final ArrayList q0;
    public int r;
    public long r0;
    public int s;
    public boolean s0;
    public final boolean t0;
    public final dx6 u0;
    public boolean v0;
    public int w;
    public final ex6 w0;
    public int x;
    public final rp x0;
    public int y;

    public nx6(long j, int i, long j2) {
        super(null);
        boolean z;
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new HashMap();
        this.q0 = new ArrayList();
        this.u0 = new dx6(this);
        boolean z2 = false;
        this.v0 = false;
        this.w0 = new ex6(this);
        this.x0 = new rp((int[]) null);
        this.n = j;
        this.j0 = i;
        TLRPC.Chat O0 = cq7.w1(this.currentAccount).O0(Long.valueOf(j));
        this.c = O0;
        if (fh2.T(O0) && !this.c.megagroup) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (j2 == 0) {
            j2 = yuc.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
        if (j2 == yuc.h(getAccountInstance().a).n || (b2 != null && !b2.bot)) {
            z2 = true;
        }
        this.t0 = z2;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.Di));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.i6));
        hashSet.add(Integer.valueOf(d7c.p6));
        hashSet.add(Integer.valueOf(d7c.o6));
        hashSet.add(Integer.valueOf(d7c.P8));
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
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131748782, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 7));
        ff6 ff6Var = new ff6((byte) 3, context, this);
        this.fragmentView = ff6Var;
        ff6Var.setTag(Integer.valueOf(d7c.U6));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setSectionsDrawBackground(true);
        au auVar = new au((byte) 8, 1, false);
        this.b.setLayoutManager(auVar);
        un9 un9Var2 = this.b;
        mx6 mx6Var = new mx6(this, context);
        this.a = mx6Var;
        un9Var2.setAdapter(mx6Var);
        this.b.setOnScrollListener(new gm1(this, auVar, (byte) 4));
        this.l0 = new zm9(this.b, false);
        rh3 rh3Var = new rh3();
        rh3Var.n(420L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.b.setItemAnimator(rh3Var);
        un9 un9Var3 = this.b;
        if (uo6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        un9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new bx6(this));
        this.c0 = context.getDrawable(2131232220);
        this.d0 = context.getDrawable(2131232221);
        this.e0 = context.getDrawable(2131231619);
        this.c0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        w0(true);
        this.r0 = getConnectionsManager().getCurrentTime() - (System.currentTimeMillis() / 1000);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.A1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            dx5 dx5Var = this.parentLayout;
            if (dx5Var != null && dx5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 10);
        arrayList.add(new h8c(this.b, 0, new Class[]{ww6.class}, new String[]{"statusColor"}, (Drawable[]) null, m30Var, d7c.s6));
        arrayList.add(new h8c(this.b, 0, new Class[]{ww6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, m30Var, d7c.h6));
        arrayList.add(new h8c(this.b, 32, new Class[]{e73.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.H6));
        arrayList.add(new h8c(this.b, 0, new Class[]{e73.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.e7));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0() {
        un9 un9Var = this.b;
        if (un9Var != null) {
            int childCount = un9Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof ni6) {
                    ((ni6) childAt).h();
                }
            }
        }
        x56 x56Var = this.p0;
        if (x56Var != null) {
            x56Var.updateColors();
        }
    }

    public final void l0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        TLMethod_messages_deleteExportedChatInvite tLMethod_messages_deleteExportedChatInvite = new TLMethod_messages_deleteExportedChatInvite();
        tLMethod_messages_deleteExportedChatInvite.link = tL_chatInviteExported.link;
        tLMethod_messages_deleteExportedChatInvite.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(tLMethod_messages_deleteExportedChatInvite, new zw6(this, tL_chatInviteExported, (byte) 2));
    }

    public final void m0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        boolean z = false;
        if (tL_chatInviteExported.expire_date > 0) {
            if (getConnectionsManager().getCurrentTime() >= tL_chatInviteExported.expire_date) {
                z = true;
            }
            tL_chatInviteExported.expired = z;
            return;
        }
        int i = tL_chatInviteExported.usage_limit;
        if (i > 0) {
            if (tL_chatInviteExported.usage >= i) {
                z = true;
            }
            tL_chatInviteExported.expired = z;
        }
    }

    public final void n0(org.telegram.tgnet.TLObject r8, org.telegram.tgnet.TLRPC.TL_error r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx6.n0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(org.telegram.tgnet.TLRPC.TL_chatInviteExported r10, org.telegram.tgnet.TLRPC.TL_error r11, org.telegram.tgnet.TLObject r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx6.o0(org.telegram.tgnet.TLRPC$TL_chatInviteExported, org.telegram.tgnet.TLRPC$TL_error, org.telegram.tgnet.TLObject, boolean):void");
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.A1);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        mx6 mx6Var = this.a;
        if (mx6Var != null) {
            mx6Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            k0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        x56 x56Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.k0 = true;
            if (z2 && (x56Var = this.p0) != null && x56Var.e2) {
                x56Var.show();
            }
        }
        this.x0.e();
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.x0.d();
    }

    public final void p0(boolean z) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        boolean z2 = this.h0;
        long j = this.n;
        if (z2 && !this.i0) {
            this.a0 = true;
            TLMethod_messages_getAdminsWithInvites tLMethod_messages_getAdminsWithInvites = new TLMethod_messages_getAdminsWithInvites();
            tLMethod_messages_getAdminsWithInvites.peer = getMessagesController().n1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getAdminsWithInvites, new yw6(this, (byte) 1)), getClassGuid());
        } else {
            TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
            tLMethod_messages_getExportedChatInvites.peer = getMessagesController().n1(-j);
            long e = getUserConfig().e();
            long j2 = this.f;
            if (j2 == e) {
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().u1(getUserConfig().f());
            } else {
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().s1(j2);
            }
            boolean z3 = this.v0;
            if (z3) {
                tLMethod_messages_getExportedChatInvites.revoked = true;
                ArrayList arrayList = this.n0;
                if (!arrayList.isEmpty()) {
                    tLMethod_messages_getExportedChatInvites.flags |= 4;
                    tLMethod_messages_getExportedChatInvites.offset_link = ((TLRPC.TL_chatInviteExported) y50.g(1, arrayList)).link;
                    tLMethod_messages_getExportedChatInvites.offset_date = ((TLRPC.TL_chatInviteExported) y50.g(1, arrayList)).date;
                }
            } else {
                ArrayList arrayList2 = this.m0;
                if (!arrayList2.isEmpty()) {
                    tLMethod_messages_getExportedChatInvites.flags |= 4;
                    tLMethod_messages_getExportedChatInvites.offset_link = ((TLRPC.TL_chatInviteExported) y50.g(1, arrayList2)).link;
                    tLMethod_messages_getExportedChatInvites.offset_date = ((TLRPC.TL_chatInviteExported) y50.g(1, arrayList2)).date;
                }
            }
            this.a0 = true;
            if (this.s0) {
                tL_chatInviteExported = null;
            } else {
                tL_chatInviteExported = this.e;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvites, new am1(this, tL_chatInviteExported, z3, (byte) 5)), getClassGuid());
        }
        if (z) {
            w0(true);
        }
    }

    public final void q0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        TLMethod_messages_editExportedChatInvite tLMethod_messages_editExportedChatInvite = new TLMethod_messages_editExportedChatInvite();
        tLMethod_messages_editExportedChatInvite.link = tL_chatInviteExported.link;
        tLMethod_messages_editExportedChatInvite.revoked = true;
        tLMethod_messages_editExportedChatInvite.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(tLMethod_messages_editExportedChatInvite, new zw6(this, tL_chatInviteExported, (byte) 1));
    }

    public final void r0() {
        if (this.f == yuc.h(getAccountInstance().a).n) {
            TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
            tLMethod_messages_exportChatInvite.peer = getMessagesController().n1(-this.n);
            tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e;
            this.e = null;
            this.d.exported_invite = null;
            int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_exportChatInvite, new zw6(this, tL_chatInviteExported, (byte) 0));
            cn.Z3(this.b);
            getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
            return;
        }
        q0(this.e);
    }

    public final fx6 s0() {
        fx6 fx6Var = new fx6(this);
        fx6Var.e(fx6Var.h);
        fx6Var.b = this.H;
        fx6Var.c = this.I;
        fx6Var.d = this.L;
        fx6Var.e = this.M;
        fx6Var.f = this.Y;
        fx6Var.g = this.Z;
        fx6Var.a = this.b0;
        fx6Var.j.clear();
        fx6Var.j.addAll(this.m0);
        fx6Var.k.clear();
        fx6Var.k.addAll(this.n0);
        return fx6Var;
    }

    public final void t0(TLRPC.ChatFull chatFull, TLRPC.ExportedChatInvite exportedChatInvite) {
        this.d = chatFull;
        this.e = (TLRPC.TL_chatInviteExported) exportedChatInvite;
        this.s0 = fh2.t0(this.c);
        p0(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(fx6 fx6Var) {
        if (!this.isPaused && this.a != null && this.b != null) {
            w0(false);
            fx6Var.e(fx6Var.i);
            wd8.a(fx6Var, true).c(this.a);
            cn.Z3(this.b);
            return;
        }
        w0(true);
    }

    public final void w0(boolean z) {
        int i;
        mx6 mx6Var;
        TLRPC.Chat O0 = cq7.w1(this.currentAccount).O0(Long.valueOf(this.n));
        this.c = O0;
        if (O0 != null) {
            this.U = -1;
            this.V = -1;
            this.H = -1;
            this.I = -1;
            this.J = -1;
            this.L = -1;
            this.M = -1;
            this.P = -1;
            this.N = -1;
            this.O = -1;
            this.R = -1;
            this.Q = -1;
            this.S = -1;
            this.r = -1;
            this.y = -1;
            this.Z = -1;
            this.Y = -1;
            this.X = -1;
            this.W = -1;
            this.T = -1;
            this.x = -1;
            this.K = -1;
            boolean z2 = false;
            this.b0 = 0;
            if (this.f != yuc.h(getAccountInstance().a).n) {
                z2 = true;
            }
            int i2 = this.b0;
            int i3 = i2 + 1;
            if (z2) {
                this.U = i2;
                i = i2 + 2;
                this.b0 = i;
                this.V = i3;
            } else {
                this.b0 = i3;
                this.r = i2;
                i = i3;
            }
            this.s = i;
            int i4 = i + 2;
            this.b0 = i4;
            this.w = i + 1;
            ArrayList arrayList = this.m0;
            if (!z2) {
                this.x = i4;
                this.b0 = i + 4;
                this.y = i + 3;
            } else if (!arrayList.isEmpty()) {
                int i5 = this.b0;
                this.x = i5;
                this.b0 = i5 + 2;
                this.T = i5 + 1;
            }
            if (!arrayList.isEmpty()) {
                int i6 = this.b0;
                this.H = i6;
                int size = arrayList.size() + i6;
                this.b0 = size;
                this.I = size;
            }
            if (!z2 && arrayList.isEmpty() && this.y >= 0 && (!this.a0 || this.h0 || this.v0)) {
                int i7 = this.b0;
                this.b0 = i7 + 1;
                this.S = i7;
            }
            if (!z2) {
                ArrayList arrayList2 = this.q0;
                if (arrayList2.size() > 0) {
                    if ((!arrayList.isEmpty() || this.y >= 0) && this.S == -1) {
                        int i8 = this.b0;
                        this.b0 = i8 + 1;
                        this.X = i8;
                    }
                    int i9 = this.b0;
                    int i10 = i9 + 1;
                    this.b0 = i10;
                    this.W = i9;
                    this.Y = i10;
                    int size2 = arrayList2.size() + i10;
                    this.b0 = size2;
                    this.Z = size2;
                }
            }
            ArrayList arrayList3 = this.n0;
            if (!arrayList3.isEmpty()) {
                if (this.Y >= 0) {
                    int i11 = this.b0;
                    this.b0 = i11 + 1;
                    this.N = i11;
                } else if ((!arrayList.isEmpty() || this.y >= 0) && this.S == -1) {
                    int i12 = this.b0;
                    this.b0 = i12 + 1;
                    this.N = i12;
                } else if (z2 && this.H == -1) {
                    int i13 = this.b0;
                    this.b0 = i13 + 1;
                    this.N = i13;
                }
                int i14 = this.b0;
                int i15 = i14 + 1;
                this.b0 = i15;
                this.P = i14;
                this.L = i15;
                int size3 = arrayList3.size() + i15;
                this.M = size3;
                this.Q = size3;
                this.b0 = size3 + 2;
                this.R = size3 + 1;
            }
            if (!this.h0 && !this.v0 && ((this.a0 || this.f0) && !z2)) {
                int i16 = this.b0;
                this.b0 = i16 + 1;
                this.J = i16;
            }
            if (!arrayList.isEmpty()) {
                int i17 = this.I;
                int i18 = this.b0;
                if (i17 == i18) {
                    this.b0 = i18 + 1;
                    this.K = i18;
                    mx6Var = this.a;
                    if (mx6Var == null && z) {
                        mx6Var.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.b0;
                this.b0 = i19 + 1;
                this.O = i19;
            }
            mx6Var = this.a;
            if (mx6Var == null) {
            }
        }
    }
}
