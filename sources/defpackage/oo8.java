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
public final class oo8 extends e {
    public final long a;
    public usa b;
    public g96 c;
    public qfc d;
    public era e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public oa2 s;
    public boolean w;

    public oo8(long j) {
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

    public final void Z(boolean z) {
        boolean b0;
        if (this.e == null || this.w == (b0 = b0())) {
            return;
        }
        this.w = b0;
        this.e.a(b0, z);
    }

    public final String a0() {
        int f = getMessagesController().l4.R1.f();
        return pf6.a0(null, null, 2131746789, cc.J0(f), String.valueOf(((int) (((((float) this.r) * (f / 1000.0f)) / 1000.0d) * getMessagesController().l4.B3.i)) / 100.0d));
    }

    public final boolean b0() {
        if (this.r == this.h && this.n == this.f) {
            return false;
        }
        return true;
    }

    public final void c0(TLRPC.TL_error tL_error, TLObject tLObject, TL_stars.updatePaidMessagesPrice updatepaidmessagesprice) {
        long j;
        if (tL_error != null) {
            this.e.b(false);
            b41.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().b4(updates.chats, false);
        getMessagesController().X3(updates, false);
        if (!this.isFinished && !this.finishing) {
            oa2 oa2Var = this.s;
            if (oa2Var != null) {
                if (updatepaidmessagesprice.suggestions_allowed) {
                    j = updatepaidmessagesprice.send_paid_messages_stars;
                } else {
                    j = -1;
                }
                oa2Var.run(j);
            }
            finishFragment();
        }
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(pf6.M0(2131746810, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yv5(this, (byte) 25));
        this.e = this.simpleActionBar.B(1, pf6.M0(2131745661, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        vub.h(xtb.a7, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        usa usaVar = new usa(context, this.resourceProvider);
        this.b = usaVar;
        int i = xtb.d6;
        vub.h(i, getResourceProvider(), usaVar);
        g96 g96Var = new g96(context, this, null, true, true);
        this.c = g96Var;
        g96Var.setPadding(ol.M(16.0f), ol.M(12.0f), ol.M(16.0f), 0);
        vub.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.d(0, null, false);
        qfc qfcVar = new qfc(context, this.currentAccount, this.classGuid, false, new rn8(this, (byte) 1), new no8(this, (byte) 2), null, this.resourceProvider);
        this.d = qfcVar;
        qfcVar.y1();
        frameLayout2.addView(this.d, tye.e(-1, -1, 51));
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
            TL_stars.updatePaidMessagesPrice updatepaidmessagesprice = new TL_stars.updatePaidMessagesPrice();
            zg7 messagesController = getMessagesController();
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
            getConnectionsManager().sendRequest(updatepaidmessagesprice, new rp7(this, updatepaidmessagesprice, (byte) 9));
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
                getMessagesController().Z3(M0, true);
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
                    getMessagesController().Z3(M02, true);
                }
            }
            oa2 oa2Var = this.s;
            if (oa2Var != null) {
                if (this.n) {
                    j2 = this.r;
                } else {
                    j2 = -1;
                }
                oa2Var.run(j2);
            }
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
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
                String M0 = pf6.M0(2131743476, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131748213, null);
                alertDialog$Builder.j(pf6.M0(2131754201, null), new no8(this, (byte) 0));
                alertDialog$Builder.g(pf6.M0(2131751363, null), new no8(this, (byte) 1));
                showDialog(pdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        lfc lfcVar;
        super.onFragmentCreate();
        qfc qfcVar = this.d;
        if (qfcVar != null && (lfcVar = qfcVar.g3) != null) {
            lfcVar.O(false);
            return true;
        }
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
