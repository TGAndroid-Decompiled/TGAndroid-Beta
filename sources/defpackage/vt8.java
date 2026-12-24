package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_updatePaidMessagesPrice;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class vt8 extends e {
    public final long a;
    public tya b;
    public oc6 c;
    public pmc d;
    public gxa e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public xa2 s;
    public boolean w;

    public vt8(long j) {
        super(null);
        TLRPC.Chat chat = null;
        boolean z = true;
        this.w = true;
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (M0 != null && M0.linked_monoforum_id != 0) {
            chat = getMessagesController().M0(Long.valueOf(M0.linked_monoforum_id));
        }
        long j2 = chat != null ? chat.send_paid_messages_stars : 0L;
        z = (M0 == null || !M0.broadcast_messages_allowed) ? false : false;
        this.f = z;
        long k = Utilities.k(z ? j2 : getMessagesController().n4.c.f(), getMessagesController().n4.W1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    public final void Z(boolean z) {
        boolean b0;
        if (this.e == null || this.w == (b0 = b0())) {
            return;
        }
        this.w = b0;
        this.e.a(b0, z);
    }

    public final String a0() {
        int f = getMessagesController().n4.X1.f();
        return wi6.a0(null, null, 2131746667, fc.K0(f), String.valueOf(((int) (((((float) this.r) * (f / 1000.0f)) / 1000.0d) * getMessagesController().n4.H3.i)) / 100.0d));
    }

    public final boolean b0() {
        if (this.r == this.h && this.n == this.f) {
            return false;
        }
        return true;
    }

    public final void c0(TLRPC.TL_error tL_error, TLObject tLObject, TLMethod_channels_updatePaidMessagesPrice tLMethod_channels_updatePaidMessagesPrice) {
        long j;
        if (tL_error != null) {
            this.e.b(false);
            j41.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().f4(updates.chats, false);
        getMessagesController().b4(updates, false);
        if (!this.isFinished && !this.finishing) {
            xa2 xa2Var = this.s;
            if (xa2Var != null) {
                if (tLMethod_channels_updatePaidMessagesPrice.broadcast_messages_allowed) {
                    j = tLMethod_channels_updatePaidMessagesPrice.send_paid_messages_stars;
                } else {
                    j = -1;
                }
                xa2Var.run(j);
            }
            finishFragment();
        }
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131746688, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 26));
        this.e = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        r1c.h(p0c.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        tya tyaVar = new tya(context, this.resourceProvider);
        this.b = tyaVar;
        int i = p0c.X5;
        r1c.h(i, getResourceProvider(), tyaVar);
        oc6 oc6Var = new oc6(context, this, null, true, true);
        this.c = oc6Var;
        oc6Var.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), 0);
        r1c.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        pmc pmcVar = new pmc(context, this.currentAccount, this.classGuid, false, new ys8(this, (byte) 2), new ut8(this, (byte) 2), null, this.resourceProvider);
        this.d = pmcVar;
        pmcVar.z1();
        frameLayout2.addView(this.d, n6f.e(-1, -1, 51));
        return this.fragmentView;
    }

    public final void d0() {
        long j;
        long j2;
        if (!this.e.y.f) {
            if (!b0()) {
                finishFragment();
                return;
            }
            this.e.b(true);
            TLMethod_channels_updatePaidMessagesPrice tLMethod_channels_updatePaidMessagesPrice = new TLMethod_channels_updatePaidMessagesPrice();
            pk7 messagesController = getMessagesController();
            long j3 = this.a;
            tLMethod_channels_updatePaidMessagesPrice.channel = messagesController.h1(j3);
            boolean z = this.n;
            if (z) {
                j = this.r;
            } else {
                j = 0;
            }
            tLMethod_channels_updatePaidMessagesPrice.send_paid_messages_stars = j;
            tLMethod_channels_updatePaidMessagesPrice.broadcast_messages_allowed = z;
            getConnectionsManager().sendRequest(tLMethod_channels_updatePaidMessagesPrice, new ze7(this, tLMethod_channels_updatePaidMessagesPrice, (byte) 12));
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j3));
            if (M0 != null) {
                boolean z2 = this.n;
                int i = M0.flags2;
                if (z2) {
                    M0.flags2 = i | 65536;
                    M0.broadcast_messages_allowed = true;
                } else {
                    M0.flags2 = i & (-65537);
                    M0.broadcast_messages_allowed = false;
                }
                getMessagesController().d4(M0, true);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(M0.linked_monoforum_id));
                if (M02 != null) {
                    boolean z3 = this.n;
                    int i2 = M02.flags2;
                    if (z3) {
                        M02.flags2 = i2 | 16384;
                        M02.send_paid_messages_stars = this.r;
                    } else {
                        M02.flags2 = i2 & (-16385);
                        M02.send_paid_messages_stars = 0L;
                    }
                    getMessagesController().d4(M02, true);
                }
            }
            xa2 xa2Var = this.s;
            if (xa2Var != null) {
                if (this.n) {
                    j2 = this.r;
                } else {
                    j2 = -1;
                }
                xa2Var.run(j2);
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !b0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (b0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = wi6.M0(2131743312, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131748132, null);
                alertDialog$Builder.j(wi6.M0(2131754201, null), new ut8(this, (byte) 0));
                alertDialog$Builder.g(wi6.M0(2131751362, null), new ut8(this, (byte) 1));
                showDialog(deVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        jmc jmcVar;
        super.onFragmentCreate();
        pmc pmcVar = this.d;
        if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
            jmcVar.O(false);
            return true;
        }
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
