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
public final class ul8 extends e {
    public final long a;
    public xpa b;
    public g76 c;
    public scc d;
    public hoa e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public da2 s;
    public boolean w;

    public ul8(long j) {
        super(null);
        TLRPC.Chat chat = null;
        boolean z = true;
        this.w = true;
        this.a = j;
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j));
        if (N0 != null && N0.linked_monoforum_id != 0) {
            chat = getMessagesController().N0(Long.valueOf(N0.linked_monoforum_id));
        }
        long j2 = chat != null ? chat.send_paid_messages_stars : 0L;
        z = (N0 == null || !N0.broadcast_messages_allowed) ? false : false;
        this.f = z;
        long k = Utilities.k(z ? j2 : getMessagesController().m4.c.f(), getMessagesController().m4.P1.f(), 0L);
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
        int f = getMessagesController().m4.Q1.f();
        return nd6.a0(null, null, 2131746770, cc.J0(f), String.valueOf(((int) (((((float) this.r) * (f / 1000.0f)) / 1000.0d) * getMessagesController().m4.A3.i)) / 100.0d));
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
            d41.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().d4(updates.chats, false);
        getMessagesController().Z3(updates, false);
        if (!this.isFinished && !this.finishing) {
            da2 da2Var = this.s;
            if (da2Var != null) {
                if (updatepaidmessagesprice.suggestions_allowed) {
                    j = updatepaidmessagesprice.send_paid_messages_stars;
                } else {
                    j = -1;
                }
                da2Var.run(j);
            }
            finishFragment();
        }
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131746791, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 26));
        this.e = this.simpleActionBar.u(nd6.M0(2131745642, null));
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        asb.h(brb.a7, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        xpa xpaVar = new xpa(context, this.resourceProvider);
        this.b = xpaVar;
        int i = brb.d6;
        asb.h(i, getResourceProvider(), xpaVar);
        g76 g76Var = new g76(context, this, null, true, true);
        this.c = g76Var;
        g76Var.setPadding(hm.L(16.0f), hm.L(12.0f), hm.L(16.0f), 0);
        asb.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.d(0, null, false);
        scc sccVar = new scc(context, this.currentAccount, this.classGuid, false, new tl8(this, (byte) 0), new sl8(this, (byte) 2), null, this.resourceProvider);
        this.d = sccVar;
        sccVar.t1();
        frameLayout2.addView(this.d, dve.e(-1, -1, 51));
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
            ye7 messagesController = getMessagesController();
            long j3 = this.a;
            updatepaidmessagesprice.channel = messagesController.i1(j3);
            boolean z = this.n;
            if (z) {
                j = this.r;
            } else {
                j = 0;
            }
            updatepaidmessagesprice.send_paid_messages_stars = j;
            updatepaidmessagesprice.suggestions_allowed = z;
            getConnectionsManager().sendRequest(updatepaidmessagesprice, new un7(this, updatepaidmessagesprice, (byte) 9));
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j3));
            if (N0 != null) {
                boolean z2 = this.n;
                int i = N0.flags2;
                if (z2) {
                    N0.flags2 = i | 65536;
                    N0.broadcast_messages_allowed = true;
                } else {
                    N0.flags2 = i & (-65537);
                    N0.broadcast_messages_allowed = false;
                }
                getMessagesController().b4(N0, true);
                TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(N0.linked_monoforum_id));
                if (N02 != null) {
                    boolean z3 = this.n;
                    int i2 = N02.flags2;
                    if (z3) {
                        N02.flags2 = i2 | 16384;
                        N02.send_paid_messages_stars = this.r;
                    } else {
                        N02.flags2 = i2 & (-16385);
                        N02.send_paid_messages_stars = 0L;
                    }
                    getMessagesController().b4(N02, true);
                }
            }
            da2 da2Var = this.s;
            if (da2Var != null) {
                if (this.n) {
                    j2 = this.r;
                } else {
                    j2 = -1;
                }
                da2Var.run(j2);
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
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
                String M0 = nd6.M0(2131743458, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131748192, null);
                alertDialog$Builder.j(nd6.M0(2131754177, null), new sl8(this, (byte) 0));
                alertDialog$Builder.g(nd6.M0(2131751339, null), new sl8(this, (byte) 1));
                showDialog(ieVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        ncc nccVar;
        super.onFragmentCreate();
        scc sccVar = this.d;
        if (sccVar != null && (nccVar = sccVar.g3) != null) {
            nccVar.O(false);
            return true;
        }
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
