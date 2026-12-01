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
public final class vn8 extends e {
    public final long a;
    public xra b;
    public l86 c;
    public qec d;
    public kqa e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public ba2 s;
    public boolean w;

    public vn8(long j) {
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
        long k = Utilities.k(z ? j2 : getMessagesController().l4.c.f(), getMessagesController().l4.Q1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    public final void Y(boolean z) {
        boolean a0;
        if (this.e == null || this.w == (a0 = a0())) {
            return;
        }
        this.w = a0;
        this.e.a(a0, z);
    }

    public final String Z() {
        int f = getMessagesController().l4.R1.f();
        return ue6.a0(null, null, 2131746794, bc.I0(f), String.valueOf(((int) (((((float) this.r) * (f / 1000.0f)) / 1000.0d) * getMessagesController().l4.B3.i)) / 100.0d));
    }

    public final boolean a0() {
        if (this.r == this.h && this.n == this.f) {
            return false;
        }
        return true;
    }

    public final void b0(TLRPC.TL_error tL_error, TLObject tLObject, TL_stars.updatePaidMessagesPrice updatepaidmessagesprice) {
        long j;
        if (tL_error != null) {
            this.e.b(false);
            p31.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().c4(updates.chats, false);
        getMessagesController().Y3(updates, false);
        if (!this.isFinished && !this.finishing) {
            ba2 ba2Var = this.s;
            if (ba2Var != null) {
                if (updatepaidmessagesprice.suggestions_allowed) {
                    j = updatepaidmessagesprice.send_paid_messages_stars;
                } else {
                    j = -1;
                }
                ba2Var.run(j);
            }
            finishFragment();
        }
    }

    public final void c0() {
        long j;
        long j2;
        if (!this.e.y.f) {
            if (!a0()) {
                finishFragment();
                return;
            }
            this.e.b(true);
            TL_stars.updatePaidMessagesPrice updatepaidmessagesprice = new TL_stars.updatePaidMessagesPrice();
            fg7 messagesController = getMessagesController();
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
            getConnectionsManager().sendRequest(updatepaidmessagesprice, new ap7(this, updatepaidmessagesprice, (byte) 9));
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
                getMessagesController().a4(M0, true);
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
                    getMessagesController().a4(M02, true);
                }
            }
            ba2 ba2Var = this.s;
            if (ba2Var != null) {
                if (this.n) {
                    j2 = this.r;
                } else {
                    j2 = -1;
                }
                ba2Var.run(j2);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131746815, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 25));
        this.e = this.simpleActionBar.C(1, ue6.M0(2131745666, null), null, null);
        Y(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        xtb.h(zsb.a7, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        xra xraVar = new xra(context, this.resourceProvider);
        this.b = xraVar;
        int i = zsb.d6;
        xtb.h(i, getResourceProvider(), xraVar);
        l86 l86Var = new l86(context, this, null, true, true);
        this.c = l86Var;
        l86Var.setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), 0);
        xtb.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.d(0, null, false);
        qec qecVar = new qec(context, this.currentAccount, this.classGuid, false, new ym8(this, (byte) 1), new un8(this, (byte) 2), null, this.resourceProvider);
        this.d = qecVar;
        qecVar.x1();
        frameLayout2.addView(this.d, rxe.e(-1, -1, 51));
        return this.fragmentView;
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !a0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (a0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ue6.M0(2131743482, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131748216, null);
                alertDialog$Builder.j(ue6.M0(2131754201, null), new un8(this, (byte) 0));
                alertDialog$Builder.g(ue6.M0(2131751363, null), new un8(this, (byte) 1));
                showDialog(hdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        lec lecVar;
        super.onFragmentCreate();
        qec qecVar = this.d;
        if (qecVar != null && (lecVar = qecVar.g3) != null) {
            lecVar.O(false);
            return true;
        }
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
