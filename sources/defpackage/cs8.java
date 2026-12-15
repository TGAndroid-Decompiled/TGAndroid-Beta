package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class cs8 extends e {
    public final long a;
    public rwa b;
    public zb6 c;
    public wjc d;
    public eva e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public ya2 s;
    public boolean w;

    public cs8(long j) {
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
        long k = Utilities.k(z ? j2 : getMessagesController().n4.c.f(), getMessagesController().n4.Q1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    public final void a0(boolean z) {
        boolean c0;
        if (this.e == null || this.w == (c0 = c0())) {
            return;
        }
        this.w = c0;
        this.e.a(c0, z);
    }

    public final String b0() {
        int f = getMessagesController().n4.R1.f();
        return hi6.a0(null, null, 2131746717, fc.K0(f), String.valueOf(((int) (((((float) this.r) * (f / 1000.0f)) / 1000.0d) * getMessagesController().n4.B3.i)) / 100.0d));
    }

    public final boolean c0() {
        if (this.r == this.h && this.n == this.f) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(hi6.M0(2131746738, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 25));
        this.e = this.simpleActionBar.C(1, hi6.M0(2131745586, null), null, null);
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ezb.h(cyb.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        rwa rwaVar = new rwa(context, this.resourceProvider);
        this.b = rwaVar;
        int i = cyb.X5;
        ezb.h(i, getResourceProvider(), rwaVar);
        zb6 zb6Var = new zb6(context, this, null, true, true);
        this.c = zb6Var;
        zb6Var.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), 0);
        ezb.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        wjc wjcVar = new wjc(context, this.currentAccount, this.classGuid, false, new fr8(this, (byte) 2), new bs8(this, (byte) 2), null, this.resourceProvider);
        this.d = wjcVar;
        wjcVar.y1();
        frameLayout2.addView(this.d, h3f.e(-1, -1, 51));
        return this.fragmentView;
    }

    public final void d0(TLRPC.TL_error tL_error, TLObject tLObject, TL_stars.updatePaidMessagesPrice updatepaidmessagesprice) {
        long j;
        if (tL_error != null) {
            this.e.b(false);
            m41.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().d4(updates.chats, false);
        getMessagesController().Z3(updates, false);
        if (!this.isFinished && !this.finishing) {
            ya2 ya2Var = this.s;
            if (ya2Var != null) {
                if (updatepaidmessagesprice.suggestions_allowed) {
                    j = updatepaidmessagesprice.send_paid_messages_stars;
                } else {
                    j = -1;
                }
                ya2Var.run(j);
            }
            finishFragment();
        }
    }

    public final void e0() {
        long j;
        long j2;
        if (!this.e.y.f) {
            if (!c0()) {
                finishFragment();
                return;
            }
            this.e.b(true);
            TL_stars.updatePaidMessagesPrice updatepaidmessagesprice = new TL_stars.updatePaidMessagesPrice();
            lj7 messagesController = getMessagesController();
            long j3 = this.a;
            updatepaidmessagesprice.channel = messagesController.h1(j3);
            boolean z = this.n;
            if (z) {
                j = this.r;
            } else {
                j = 0;
            }
            updatepaidmessagesprice.send_paid_messages_stars = j;
            updatepaidmessagesprice.suggestions_allowed = z;
            getConnectionsManager().sendRequest(updatepaidmessagesprice, new cs7(this, updatepaidmessagesprice, (byte) 9));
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
                getMessagesController().b4(M0, true);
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
                    getMessagesController().b4(M02, true);
                }
            }
            ya2 ya2Var = this.s;
            if (ya2Var != null) {
                if (this.n) {
                    j2 = this.r;
                } else {
                    j2 = -1;
                }
                ya2Var.run(j2);
            }
        }
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !c0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (c0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = hi6.M0(2131743393, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.M0(2131748181, null);
                alertDialog$Builder.j(hi6.M0(2131754201, null), new bs8(this, (byte) 0));
                alertDialog$Builder.g(hi6.M0(2131751365, null), new bs8(this, (byte) 1));
                showDialog(deVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        rjc rjcVar;
        super.onFragmentCreate();
        wjc wjcVar = this.d;
        if (wjcVar != null && (rjcVar = wjcVar.h3) != null) {
            rjcVar.O(false);
            return true;
        }
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
