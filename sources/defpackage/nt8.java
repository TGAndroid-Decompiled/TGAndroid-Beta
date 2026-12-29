package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class nt8 extends e {
    public final long a;
    public zwa b;
    public jc6 c;
    public l8f d;
    public jva e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public ta2 s;
    public boolean w;

    public nt8(long j) {
        super(null);
        bxb bxbVar = null;
        boolean z = true;
        this.w = true;
        this.a = j;
        bxb O0 = getMessagesController().O0(Long.valueOf(j));
        if (O0 != null && O0.linked_monoforum_id != 0) {
            bxbVar = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
        }
        long j2 = bxbVar != null ? bxbVar.send_paid_messages_stars : 0L;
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
        this.simpleActionBar.setTitle(fj6.M0(2131746627, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 28));
        this.e = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ane.h(yle.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        zwa zwaVar = new zwa(context, this.resourceProvider);
        this.b = zwaVar;
        int i = yle.X5;
        ane.h(i, getResourceProvider(), zwaVar);
        jc6 jc6Var = new jc6(context, this, null, true, true);
        this.c = jc6Var;
        jc6Var.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), 0);
        ane.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        l8f l8fVar = new l8f(context, this.currentAccount, this.classGuid, false, new ps8(this, (byte) 2), new mt8(this, (byte) 2), null, this.resourceProvider);
        this.d = l8fVar;
        l8fVar.z1();
        frameLayout2.addView(this.d, euh.e(-1, -1, 51));
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.d;
    }

    public final void h0(boolean z) {
        boolean j0;
        if (this.e == null || this.w == (j0 = j0())) {
            return;
        }
        this.w = j0;
        this.e.a(j0, z);
    }

    public final String i0() {
        int f = getMessagesController().r4.a2.f();
        return fj6.a0(null, null, 2131746606, dc.R0(f), String.valueOf(((int) (((((float) this.r) * (f / 1000.0f)) / 1000.0d) * getMessagesController().r4.K3.i)) / 100.0d));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !j0();
    }

    public final boolean j0() {
        if (this.r == this.h && this.n == this.f) {
            return false;
        }
        return true;
    }

    public final void k0(TLRPC.TL_error tL_error, TLObject tLObject, yud yudVar) {
        long j;
        if (tL_error != null) {
            this.e.b(false);
            v41.e0(tL_error);
            return;
        }
        y1d y1dVar = (y1d) tLObject;
        getMessagesController().h4(y1dVar.chats, false);
        getMessagesController().d4(y1dVar, false);
        if (!this.isFinished && !this.finishing) {
            ta2 ta2Var = this.s;
            if (ta2Var != null) {
                if (yudVar.broadcast_messages_allowed) {
                    j = yudVar.send_paid_messages_stars;
                } else {
                    j = -1;
                }
                ta2Var.run(j);
            }
            finishFragment();
        }
    }

    public final void l0() {
        long j;
        long j2;
        if (!this.e.y.f) {
            if (!j0()) {
                finishFragment();
                return;
            }
            this.e.b(true);
            ?? tLMethod = new TLMethod();
            mk7 messagesController = getMessagesController();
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
            getConnectionsManager().sendRequest(tLMethod, new se7(this, tLMethod, (byte) 12));
            bxb O0 = getMessagesController().O0(Long.valueOf(j3));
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
                getMessagesController().f4(O0, true);
                bxb O02 = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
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
                    getMessagesController().f4(O02, true);
                }
            }
            ta2 ta2Var = this.s;
            if (ta2Var != null) {
                if (this.n) {
                    j2 = this.r;
                } else {
                    j2 = -1;
                }
                ta2Var.run(j2);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (j0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fj6.M0(2131743250, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131748071, null);
                alertDialog$Builder.j(fj6.M0(2131754169, null), new mt8(this, (byte) 0));
                alertDialog$Builder.g(fj6.M0(2131751329, null), new mt8(this, (byte) 1));
                showDialog(zeVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        f8f f8fVar;
        super.onFragmentCreate();
        l8f l8fVar = this.d;
        if (l8fVar != null && (f8fVar = l8fVar.j3) != null) {
            f8fVar.O(false);
            return true;
        }
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
