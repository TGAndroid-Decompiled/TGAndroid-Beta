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
public final class qx6 extends e implements f38 {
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
    public px6 a;
    public boolean a0;
    public uo9 b;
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
    public zn9 l0;
    public final ArrayList m0;
    public final long n;
    public final ArrayList n0;
    public final HashMap o0;
    public a66 p0;
    public final ArrayList q0;
    public int r;
    public long r0;
    public int s;
    public boolean s0;
    public final boolean t0;
    public final fx6 u0;
    public boolean v0;
    public int w;
    public final gx6 w0;
    public int x;
    public final rp x0;
    public int y;

    public qx6(long j, int i, long j2) {
        super(null);
        boolean z;
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new HashMap();
        this.q0 = new ArrayList();
        this.u0 = new fx6(this);
        boolean z2 = false;
        this.v0 = false;
        this.w0 = new gx6(this);
        this.x0 = new rp((int[]) null);
        this.n = j;
        this.j0 = i;
        TLRPC.Chat N0 = pq7.v1(this.currentAccount).N0(Long.valueOf(j));
        this.c = N0;
        if (hh2.T(N0) && !this.c.megagroup) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (j2 == 0) {
            j2 = hwc.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j2));
        if (j2 == hwc.h(getAccountInstance().a).n || (a2 != null && !a2.bot)) {
            z2 = true;
        }
        this.t0 = z2;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.Di));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.i6));
        hashSet.add(Integer.valueOf(l8c.p6));
        hashSet.add(Integer.valueOf(l8c.o6));
        hashSet.add(Integer.valueOf(l8c.P8));
        hashSet.add(Integer.valueOf(l8c.a9));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131748779, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 7));
        if6 if6Var = new if6((byte) 3, context, this);
        this.fragmentView = if6Var;
        if6Var.setTag(Integer.valueOf(l8c.U6));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        au auVar = new au((byte) 8, 1, false);
        this.b.setLayoutManager(auVar);
        uo9 uo9Var2 = this.b;
        px6 px6Var = new px6(this, context);
        this.a = px6Var;
        uo9Var2.setAdapter(px6Var);
        this.b.setOnScrollListener(new im1(this, auVar, (byte) 4));
        this.l0 = new zn9(this.b, false);
        th3 th3Var = new th3();
        th3Var.n(420L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.b.setItemAnimator(th3Var);
        uo9 uo9Var3 = this.b;
        if (xo6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        uo9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, mgf.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new dx6(this));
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
        if (i == j38.A1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            hx5 hx5Var = this.parentLayout;
            if (hx5Var != null && hx5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 10);
        arrayList.add(new p9c(this.b, 0, new Class[]{yw6.class}, new String[]{"statusColor"}, (Drawable[]) null, m30Var, l8c.s6));
        arrayList.add(new p9c(this.b, 0, new Class[]{yw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, m30Var, l8c.h6));
        arrayList.add(new p9c(this.b, 32, new Class[]{g73.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.H6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g73.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.e7));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0() {
        uo9 uo9Var = this.b;
        if (uo9Var != null) {
            int childCount = uo9Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof pi6) {
                    ((pi6) childAt).h();
                }
            }
        }
        a66 a66Var = this.p0;
        if (a66Var != null) {
            a66Var.updateColors();
        }
    }

    public final void l0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        TLMethod_messages_deleteExportedChatInvite tLMethod_messages_deleteExportedChatInvite = new TLMethod_messages_deleteExportedChatInvite();
        tLMethod_messages_deleteExportedChatInvite.link = tL_chatInviteExported.link;
        tLMethod_messages_deleteExportedChatInvite.peer = getMessagesController().m1(-this.n);
        getConnectionsManager().sendRequest(tLMethod_messages_deleteExportedChatInvite, new bx6(this, tL_chatInviteExported, (byte) 2));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx6.n0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(org.telegram.tgnet.TLRPC.TL_chatInviteExported r10, org.telegram.tgnet.TLRPC.TL_error r11, org.telegram.tgnet.TLObject r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx6.o0(org.telegram.tgnet.TLRPC$TL_chatInviteExported, org.telegram.tgnet.TLRPC$TL_error, org.telegram.tgnet.TLObject, boolean):void");
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.A1);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        px6 px6Var = this.a;
        if (px6Var != null) {
            px6Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            k0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        a66 a66Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.k0 = true;
            if (z2 && (a66Var = this.p0) != null && a66Var.e2) {
                a66Var.show();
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
            tLMethod_messages_getAdminsWithInvites.peer = getMessagesController().m1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getAdminsWithInvites, new ax6(this, (byte) 1)), getClassGuid());
        } else {
            TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
            tLMethod_messages_getExportedChatInvites.peer = getMessagesController().m1(-j);
            long e = getUserConfig().e();
            long j2 = this.f;
            if (j2 == e) {
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().t1(getUserConfig().f());
            } else {
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().r1(j2);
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
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvites, new cm1(this, tL_chatInviteExported, z3, (byte) 5)), getClassGuid());
        }
        if (z) {
            w0(true);
        }
    }

    public final void q0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        TLMethod_messages_editExportedChatInvite tLMethod_messages_editExportedChatInvite = new TLMethod_messages_editExportedChatInvite();
        tLMethod_messages_editExportedChatInvite.link = tL_chatInviteExported.link;
        tLMethod_messages_editExportedChatInvite.revoked = true;
        tLMethod_messages_editExportedChatInvite.peer = getMessagesController().m1(-this.n);
        getConnectionsManager().sendRequest(tLMethod_messages_editExportedChatInvite, new bx6(this, tL_chatInviteExported, (byte) 1));
    }

    public final void r0() {
        if (this.f == hwc.h(getAccountInstance().a).n) {
            TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
            tLMethod_messages_exportChatInvite.peer = getMessagesController().m1(-this.n);
            tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e;
            this.e = null;
            this.d.exported_invite = null;
            int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_exportChatInvite, new bx6(this, tL_chatInviteExported, (byte) 0));
            cn.Z3(this.b);
            getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
            return;
        }
        q0(this.e);
    }

    public final hx6 s0() {
        hx6 hx6Var = new hx6(this);
        hx6Var.e(hx6Var.h);
        hx6Var.b = this.H;
        hx6Var.c = this.I;
        hx6Var.d = this.L;
        hx6Var.e = this.M;
        hx6Var.f = this.Y;
        hx6Var.g = this.Z;
        hx6Var.a = this.b0;
        hx6Var.j.clear();
        hx6Var.j.addAll(this.m0);
        hx6Var.k.clear();
        hx6Var.k.addAll(this.n0);
        return hx6Var;
    }

    public final void t0(TLRPC.ChatFull chatFull, TLRPC.ExportedChatInvite exportedChatInvite) {
        this.d = chatFull;
        this.e = (TLRPC.TL_chatInviteExported) exportedChatInvite;
        this.s0 = hh2.t0(this.c);
        p0(true);
    }

    public final void u0(hx6 hx6Var) {
        if (!this.isPaused && this.a != null && this.b != null) {
            w0(false);
            hx6Var.e(hx6Var.i);
            v28.a(hx6Var, true).c(this.a);
            cn.Z3(this.b);
            return;
        }
        w0(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(boolean z) {
        int i;
        px6 px6Var;
        TLRPC.Chat N0 = pq7.v1(this.currentAccount).N0(Long.valueOf(this.n));
        this.c = N0;
        if (N0 != null) {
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
            if (this.f != hwc.h(getAccountInstance().a).n) {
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
                    px6Var = this.a;
                    if (px6Var == null && z) {
                        px6Var.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.b0;
                this.b0 = i19 + 1;
                this.O = i19;
            }
            px6Var = this.a;
            if (px6Var == null) {
            }
        }
    }
}
