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
public final class j09 extends e {
    public final long a;
    public n6b b;
    public pi6 c;
    public yuc d;
    public y4b e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public cd2 s;
    public boolean w;

    public j09(long j) {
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
        long k = Utilities.k(z ? j2 : getMessagesController().r4.c.f(), getMessagesController().r4.W1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131746657, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 26));
        this.e = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n9c.h(l8c.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        n6b n6bVar = new n6b(context, this.resourceProvider);
        this.b = n6bVar;
        int i = l8c.X5;
        n9c.h(i, getResourceProvider(), n6bVar);
        pi6 pi6Var = new pi6(context, this, null, true, true);
        this.c = pi6Var;
        pi6Var.setPadding(cn.M(16.0f), cn.M(12.0f), cn.M(16.0f), 0);
        n9c.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        yuc yucVar = new yuc(context, this.currentAccount, this.classGuid, false, new mz8(this, (byte) 2), new i09(this, (byte) 2), null, this.resourceProvider);
        this.d = yucVar;
        yucVar.z1();
        frameLayout2.addView(this.d, mgf.e(-1, -1, 51));
        return this.fragmentView;
    }

    public final void g0(boolean z) {
        boolean i0;
        if (this.e == null || this.w == (i0 = i0())) {
            return;
        }
        this.w = i0;
        this.e.a(i0, z);
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.d;
    }

    public final String h0() {
        int f = getMessagesController().r4.X1.f();
        return xo6.a0(null, null, 2131746636, fc.R0(f), String.valueOf(((int) (((((float) this.r) * (f / 1000.0f)) / 1000.0d) * getMessagesController().r4.H3.i)) / 100.0d));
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

    public final void j0(TLRPC.TL_error tL_error, TLObject tLObject, TLMethod_channels_updatePaidMessagesPrice tLMethod_channels_updatePaidMessagesPrice) {
        long j;
        if (tL_error != null) {
            this.e.b(false);
            d61.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().h4(updates.chats, false);
        getMessagesController().d4(updates, false);
        if (!this.isFinished && !this.finishing) {
            cd2 cd2Var = this.s;
            if (cd2Var != null) {
                if (tLMethod_channels_updatePaidMessagesPrice.broadcast_messages_allowed) {
                    j = tLMethod_channels_updatePaidMessagesPrice.send_paid_messages_stars;
                } else {
                    j = -1;
                }
                cd2Var.run(j);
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
            TLMethod_channels_updatePaidMessagesPrice tLMethod_channels_updatePaidMessagesPrice = new TLMethod_channels_updatePaidMessagesPrice();
            pq7 messagesController = getMessagesController();
            long j3 = this.a;
            tLMethod_channels_updatePaidMessagesPrice.channel = messagesController.i1(j3);
            boolean z = this.n;
            if (z) {
                j = this.r;
            } else {
                j = 0;
            }
            tLMethod_channels_updatePaidMessagesPrice.send_paid_messages_stars = j;
            tLMethod_channels_updatePaidMessagesPrice.broadcast_messages_allowed = z;
            getConnectionsManager().sendRequest(tLMethod_channels_updatePaidMessagesPrice, new al7(this, tLMethod_channels_updatePaidMessagesPrice, (byte) 12));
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
                getMessagesController().f4(N0, true);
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
                    getMessagesController().f4(N02, true);
                }
            }
            cd2 cd2Var = this.s;
            if (cd2Var != null) {
                if (this.n) {
                    j2 = this.r;
                } else {
                    j2 = -1;
                }
                cd2Var.run(j2);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (i0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = xo6.M0(2131743281, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131748101, null);
                alertDialog$Builder.j(xo6.M0(2131754169, null), new i09(this, (byte) 0));
                alertDialog$Builder.g(xo6.M0(2131751329, null), new i09(this, (byte) 1));
                showDialog(efVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        suc sucVar;
        super.onFragmentCreate();
        yuc yucVar = this.d;
        if (yucVar != null && (sucVar = yucVar.j3) != null) {
            sucVar.O(false);
            return true;
        }
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
