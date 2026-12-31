package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class qo8 extends e {
    public final long a;
    public hqa b;
    public w86 c;
    public pgf d;
    public soa e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public m92 s;
    public boolean w;

    public qo8(long j) {
        super(null);
        iqb iqbVar = null;
        boolean z = true;
        this.w = true;
        this.a = j;
        iqb O0 = getMessagesController().O0(Long.valueOf(j));
        if (O0 != null && O0.linked_monoforum_id != 0) {
            iqbVar = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
        }
        long j2 = iqbVar != null ? iqbVar.send_paid_messages_stars : 0L;
        z = (O0 == null || !O0.broadcast_messages_allowed) ? false : false;
        this.f = z;
        long k = Utilities.k(z ? j2 : getMessagesController().r4.c.f(), getMessagesController().r4.Z1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131746627, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 0));
        this.e = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        e0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bwe.h(ave.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        hqa hqaVar = new hqa(context, this.resourceProvider);
        this.b = hqaVar;
        int i = ave.X5;
        bwe.h(i, getResourceProvider(), hqaVar);
        w86 w86Var = new w86(context, this, null, true, true);
        this.c = w86Var;
        w86Var.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), 0);
        bwe.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        pgf pgfVar = new pgf(context, this.currentAccount, this.classGuid, false, new un8(this, (byte) 2), new oo8(this, (byte) 2), null, this.resourceProvider);
        this.d = pgfVar;
        pgfVar.z1();
        frameLayout2.addView(this.d, g2i.e(-1, -1, 51));
        return this.fragmentView;
    }

    public final void e0(boolean z) {
        boolean i0;
        if (this.e == null || this.w == (i0 = i0())) {
            return;
        }
        this.w = i0;
        this.e.a(i0, z);
    }

    public final String f0() {
        int f = getMessagesController().r4.a2.f();
        return rf6.a0(null, null, 2131746606, fc.R0(f), String.valueOf(((int) (((((float) this.r) * (f / 1000.0f)) / 1000.0d) * getMessagesController().r4.K3.i)) / 100.0d));
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.d;
    }

    public final boolean i0() {
        if (this.r == this.h && this.n == this.f) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !i0();
    }

    public final void j0(jxb jxbVar, TLObject tLObject, a4e a4eVar) {
        long j;
        if (jxbVar != null) {
            this.e.b(false);
            j41.c0(jxbVar);
            return;
        }
        g8d g8dVar = (g8d) tLObject;
        getMessagesController().h4(g8dVar.chats, false);
        getMessagesController().d4(g8dVar, false);
        if (!this.isFinished && !this.finishing) {
            m92 m92Var = this.s;
            if (m92Var != null) {
                if (a4eVar.broadcast_messages_allowed) {
                    j = a4eVar.send_paid_messages_stars;
                } else {
                    j = -1;
                }
                m92Var.run(j);
            }
            finishFragment();
        }
    }

    public final void k0() {
        long j;
        long j2;
        if (!this.e.y.f) {
            if (!i0()) {
                finishFragment();
                return;
            }
            this.e.b(true);
            ?? tLMethod = new TLMethod();
            gg7 messagesController = getMessagesController();
            long j3 = this.a;
            tLMethod.channel = messagesController.j1(j3);
            boolean z = this.n;
            if (z) {
                j = this.r;
            } else {
                j = 0;
            }
            tLMethod.send_paid_messages_stars = j;
            tLMethod.broadcast_messages_allowed = z;
            getConnectionsManager().sendRequest(tLMethod, new pa7(this, tLMethod, (byte) 12));
            iqb O0 = getMessagesController().O0(Long.valueOf(j3));
            if (O0 != null) {
                boolean z2 = this.n;
                int i = O0.flags2;
                if (z2) {
                    O0.flags2 = i | 65536;
                    O0.broadcast_messages_allowed = true;
                } else {
                    O0.flags2 = i & (-65537);
                    O0.broadcast_messages_allowed = false;
                }
                getMessagesController().f4(true, O0);
                iqb O02 = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
                if (O02 != null) {
                    boolean z3 = this.n;
                    int i2 = O02.flags2;
                    if (z3) {
                        O02.flags2 = i2 | 16384;
                        O02.send_paid_messages_stars = this.r;
                    } else {
                        O02.flags2 = i2 & (-16385);
                        O02.send_paid_messages_stars = 0L;
                    }
                    getMessagesController().f4(true, O02);
                }
            }
            m92 m92Var = this.s;
            if (m92Var != null) {
                if (this.n) {
                    j2 = this.r;
                } else {
                    j2 = -1;
                }
                m92Var.run(j2);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (i0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131743248, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131748071, null);
                alertDialog$Builder.j(rf6.M0(2131754169, null), new oo8(this, (byte) 0));
                alertDialog$Builder.g(rf6.M0(2131751329, null), new oo8(this, (byte) 1));
                showDialog(bfVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        kgf kgfVar;
        super.onFragmentCreate();
        pgf pgfVar = this.d;
        if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
            kgfVar.O(false);
            return true;
        }
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
