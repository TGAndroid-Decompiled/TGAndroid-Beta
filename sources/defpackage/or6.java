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
public final class or6 extends e implements tw7 {
    public int E;
    public int F;
    public int G;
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
    public boolean X;
    public int Y;
    public Drawable Z;
    public nr6 a;
    public Drawable a0;
    public bi9 b;
    public Drawable b0;
    public TLRPC.Chat c;
    public boolean c0;
    public TLRPC.ChatFull d;
    public boolean d0;
    public TLRPC.TL_chatInviteExported e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final int g0;
    public final boolean h;
    public boolean h0;
    public fh9 i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public final HashMap l0;
    public a06 m0;
    public final long n;
    public final ArrayList n0;
    public long o0;
    public boolean p0;
    public final boolean q0;
    public int r;
    public final er6 r0;
    public int s;
    public boolean s0;
    public final fr6 t0;
    public final qo u0;
    public int w;
    public int x;
    public int y;

    public or6(long j, int i, long j2) {
        super(null);
        boolean z;
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = new HashMap();
        this.n0 = new ArrayList();
        this.r0 = new er6(this);
        boolean z2 = false;
        this.s0 = false;
        this.t0 = new fr6(this);
        this.u0 = new qo((int[]) null);
        this.n = j;
        this.g0 = i;
        TLRPC.Chat M0 = pk7.u1(this.currentAccount).M0(Long.valueOf(j));
        this.c = M0;
        if (bf2.T(M0) && !this.c.megagroup) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (j2 == 0) {
            j2 = znc.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j2));
        if (j2 == znc.h(getAccountInstance().a).n || (Z1 != null && !Z1.bot)) {
            z2 = true;
        }
        this.q0 = z2;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.Di));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.i6));
        hashSet.add(Integer.valueOf(p0c.p6));
        hashSet.add(Integer.valueOf(p0c.o6));
        hashSet.add(Integer.valueOf(p0c.P8));
        hashSet.add(Integer.valueOf(p0c.a9));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131748812, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 7));
        int i = 2;
        bm6 bm6Var = new bm6((byte) 2, context, this);
        this.fragmentView = bm6Var;
        bm6Var.setTag(Integer.valueOf(p0c.U6));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setSectionsDrawBackground(true);
        ys ysVar = new ys((byte) 8, 1, false);
        this.b.setLayoutManager(ysVar);
        bi9 bi9Var2 = this.b;
        nr6 nr6Var = new nr6(this, context);
        this.a = nr6Var;
        bi9Var2.setAdapter(nr6Var);
        this.b.setOnScrollListener(new lk1(this, ysVar, (byte) 4));
        this.i0 = new fh9(this.b, false);
        qe3 qe3Var = new qe3();
        qe3Var.n(420L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        bi9 bi9Var3 = this.b;
        if (wi6.a0) {
            i = 1;
        }
        bi9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, o6f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new l0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new cr6(this));
        this.Z = context.getDrawable(2131232219);
        this.a0 = context.getDrawable(2131232220);
        this.b0 = context.getDrawable(2131231618);
        this.Z.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        p0(true);
        this.o0 = getConnectionsManager().getCurrentTime() - (System.currentTimeMillis() / 1000);
        return this.fragmentView;
    }

    public final void d0() {
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            int childCount = bi9Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof oc6) {
                    ((oc6) childAt).h();
                }
            }
        }
        a06 a06Var = this.m0;
        if (a06Var != null) {
            a06Var.updateColors();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.A1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            tr5 tr5Var = this.parentLayout;
            if (tr5Var != null && tr5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final void e0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        TLMethod_messages_deleteExportedChatInvite tLMethod_messages_deleteExportedChatInvite = new TLMethod_messages_deleteExportedChatInvite();
        tLMethod_messages_deleteExportedChatInvite.link = tL_chatInviteExported.link;
        tLMethod_messages_deleteExportedChatInvite.peer = getMessagesController().l1(-this.n);
        getConnectionsManager().sendRequest(tLMethod_messages_deleteExportedChatInvite, new ar6(this, tL_chatInviteExported, (byte) 2));
    }

    public final void f0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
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

    public final void g0(org.telegram.tgnet.TLObject r8, org.telegram.tgnet.TLRPC.TL_error r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or6.g0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 10);
        arrayList.add(new t1c(this.b, 0, new Class[]{xq6.class}, new String[]{"statusColor"}, (Drawable[]) null, b20Var, p0c.s6));
        arrayList.add(new t1c(this.b, 0, new Class[]{xq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, b20Var, p0c.h6));
        arrayList.add(new t1c(this.b, 32, new Class[]{u43.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.H6));
        arrayList.add(new t1c(this.b, 0, new Class[]{u43.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.e7));
        return arrayList;
    }

    public final void h0(org.telegram.tgnet.TLRPC.TL_chatInviteExported r10, org.telegram.tgnet.TLRPC.TL_error r11, org.telegram.tgnet.TLObject r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or6.h0(org.telegram.tgnet.TLRPC$TL_chatInviteExported, org.telegram.tgnet.TLRPC$TL_error, org.telegram.tgnet.TLObject, boolean):void");
    }

    public final void i0(boolean z) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        boolean z2 = this.e0;
        long j = this.n;
        if (z2 && !this.f0) {
            this.X = true;
            TLMethod_messages_getAdminsWithInvites tLMethod_messages_getAdminsWithInvites = new TLMethod_messages_getAdminsWithInvites();
            tLMethod_messages_getAdminsWithInvites.peer = getMessagesController().l1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getAdminsWithInvites, new zq6(this, (byte) 1)), getClassGuid());
        } else {
            TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
            tLMethod_messages_getExportedChatInvites.peer = getMessagesController().l1(-j);
            long e = getUserConfig().e();
            long j2 = this.f;
            if (j2 == e) {
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().s1(getUserConfig().f());
            } else {
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().q1(j2);
            }
            boolean z3 = this.s0;
            if (z3) {
                tLMethod_messages_getExportedChatInvites.revoked = true;
                ArrayList arrayList = this.k0;
                if (!arrayList.isEmpty()) {
                    tLMethod_messages_getExportedChatInvites.flags |= 4;
                    tLMethod_messages_getExportedChatInvites.offset_link = ((TLRPC.TL_chatInviteExported) o40.h(1, arrayList)).link;
                    tLMethod_messages_getExportedChatInvites.offset_date = ((TLRPC.TL_chatInviteExported) o40.h(1, arrayList)).date;
                }
            } else {
                ArrayList arrayList2 = this.j0;
                if (!arrayList2.isEmpty()) {
                    tLMethod_messages_getExportedChatInvites.flags |= 4;
                    tLMethod_messages_getExportedChatInvites.offset_link = ((TLRPC.TL_chatInviteExported) o40.h(1, arrayList2)).link;
                    tLMethod_messages_getExportedChatInvites.offset_date = ((TLRPC.TL_chatInviteExported) o40.h(1, arrayList2)).date;
                }
            }
            this.X = true;
            if (this.p0) {
                tL_chatInviteExported = null;
            } else {
                tL_chatInviteExported = this.e;
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvites, new fk1(this, tL_chatInviteExported, z3, (byte) 5)), getClassGuid());
        }
        if (z) {
            p0(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        TLMethod_messages_editExportedChatInvite tLMethod_messages_editExportedChatInvite = new TLMethod_messages_editExportedChatInvite();
        tLMethod_messages_editExportedChatInvite.link = tL_chatInviteExported.link;
        tLMethod_messages_editExportedChatInvite.revoked = true;
        tLMethod_messages_editExportedChatInvite.peer = getMessagesController().l1(-this.n);
        getConnectionsManager().sendRequest(tLMethod_messages_editExportedChatInvite, new ar6(this, tL_chatInviteExported, (byte) 1));
    }

    public final void k0() {
        if (this.f == znc.h(getAccountInstance().a).n) {
            TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
            tLMethod_messages_exportChatInvite.peer = getMessagesController().l1(-this.n);
            tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e;
            this.e = null;
            this.d.exported_invite = null;
            int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_exportChatInvite, new ar6(this, tL_chatInviteExported, (byte) 0));
            bm.Z3(this.b);
            getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
            return;
        }
        j0(this.e);
    }

    public final gr6 l0() {
        gr6 gr6Var = new gr6(this);
        gr6Var.e(gr6Var.h);
        gr6Var.b = this.E;
        gr6Var.c = this.F;
        gr6Var.d = this.I;
        gr6Var.e = this.J;
        gr6Var.f = this.V;
        gr6Var.g = this.W;
        gr6Var.a = this.Y;
        gr6Var.j.clear();
        gr6Var.j.addAll(this.j0);
        gr6Var.k.clear();
        gr6Var.k.addAll(this.k0);
        return gr6Var;
    }

    public final void m0(TLRPC.ChatFull chatFull, TLRPC.ExportedChatInvite exportedChatInvite) {
        this.d = chatFull;
        this.e = (TLRPC.TL_chatInviteExported) exportedChatInvite;
        this.p0 = bf2.t0(this.c);
        i0(true);
    }

    public final void n0(gr6 gr6Var) {
        if (!this.isPaused && this.a != null && this.b != null) {
            p0(false);
            gr6Var.e(gr6Var.i);
            kw7.a(gr6Var, true).c(this.a);
            bm.Z3(this.b);
            return;
        }
        p0(true);
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.A1);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        nr6 nr6Var = this.a;
        if (nr6Var != null) {
            nr6Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        a06 a06Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.h0 = true;
            if (z2 && (a06Var = this.m0) != null && a06Var.b2) {
                a06Var.show();
            }
        }
        this.u0.e();
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.u0.d();
    }

    public final void p0(boolean z) {
        int i;
        nr6 nr6Var;
        TLRPC.Chat M0 = pk7.u1(this.currentAccount).M0(Long.valueOf(this.n));
        this.c = M0;
        if (M0 != null) {
            this.R = -1;
            this.S = -1;
            this.E = -1;
            this.F = -1;
            this.G = -1;
            this.I = -1;
            this.J = -1;
            this.M = -1;
            this.K = -1;
            this.L = -1;
            this.O = -1;
            this.N = -1;
            this.P = -1;
            this.r = -1;
            this.y = -1;
            this.W = -1;
            this.V = -1;
            this.U = -1;
            this.T = -1;
            this.Q = -1;
            this.x = -1;
            this.H = -1;
            boolean z2 = false;
            this.Y = 0;
            if (this.f != znc.h(getAccountInstance().a).n) {
                z2 = true;
            }
            int i2 = this.Y;
            int i3 = i2 + 1;
            if (z2) {
                this.R = i2;
                i = i2 + 2;
                this.Y = i;
                this.S = i3;
            } else {
                this.Y = i3;
                this.r = i2;
                i = i3;
            }
            this.s = i;
            int i4 = i + 2;
            this.Y = i4;
            this.w = i + 1;
            ArrayList arrayList = this.j0;
            if (!z2) {
                this.x = i4;
                this.Y = i + 4;
                this.y = i + 3;
            } else if (!arrayList.isEmpty()) {
                int i5 = this.Y;
                this.x = i5;
                this.Y = i5 + 2;
                this.Q = i5 + 1;
            }
            if (!arrayList.isEmpty()) {
                int i6 = this.Y;
                this.E = i6;
                int size = arrayList.size() + i6;
                this.Y = size;
                this.F = size;
            }
            if (!z2 && arrayList.isEmpty() && this.y >= 0 && (!this.X || this.e0 || this.s0)) {
                int i7 = this.Y;
                this.Y = i7 + 1;
                this.P = i7;
            }
            if (!z2) {
                ArrayList arrayList2 = this.n0;
                if (arrayList2.size() > 0) {
                    if ((!arrayList.isEmpty() || this.y >= 0) && this.P == -1) {
                        int i8 = this.Y;
                        this.Y = i8 + 1;
                        this.U = i8;
                    }
                    int i9 = this.Y;
                    int i10 = i9 + 1;
                    this.Y = i10;
                    this.T = i9;
                    this.V = i10;
                    int size2 = arrayList2.size() + i10;
                    this.Y = size2;
                    this.W = size2;
                }
            }
            ArrayList arrayList3 = this.k0;
            if (!arrayList3.isEmpty()) {
                if (this.V >= 0) {
                    int i11 = this.Y;
                    this.Y = i11 + 1;
                    this.K = i11;
                } else if ((!arrayList.isEmpty() || this.y >= 0) && this.P == -1) {
                    int i12 = this.Y;
                    this.Y = i12 + 1;
                    this.K = i12;
                } else if (z2 && this.E == -1) {
                    int i13 = this.Y;
                    this.Y = i13 + 1;
                    this.K = i13;
                }
                int i14 = this.Y;
                int i15 = i14 + 1;
                this.Y = i15;
                this.M = i14;
                this.I = i15;
                int size3 = arrayList3.size() + i15;
                this.J = size3;
                this.N = size3;
                this.Y = size3 + 2;
                this.O = size3 + 1;
            }
            if (!this.e0 && !this.s0 && ((this.X || this.c0) && !z2)) {
                int i16 = this.Y;
                this.Y = i16 + 1;
                this.G = i16;
            }
            if (!arrayList.isEmpty()) {
                int i17 = this.F;
                int i18 = this.Y;
                if (i17 == i18) {
                    this.Y = i18 + 1;
                    this.H = i18;
                    nr6Var = this.a;
                    if (nr6Var == null && z) {
                        nr6Var.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.Y;
                this.Y = i19 + 1;
                this.L = i19;
            }
            nr6Var = this.a;
            if (nr6Var == null) {
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
