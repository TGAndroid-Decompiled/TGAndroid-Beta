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
public final class g09 extends e {
    public final long a;
    public g6b b;
    public ji6 c;
    public cee d;
    public q4b e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public uc2 s;
    public boolean w;

    public g09(long j) {
        super(null);
        TLRPC.Chat chat = null;
        boolean z = true;
        this.w = true;
        this.a = j;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
        if (O0 != null && O0.linked_monoforum_id != 0) {
            chat = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
        }
        long j2 = chat != null ? chat.send_paid_messages_stars : 0L;
        z = (O0 == null || !O0.broadcast_messages_allowed) ? false : false;
        this.f = z;
        long k = Utilities.k(z ? j2 : getMessagesController().r4.c.f(), getMessagesController().r4.Y1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131746660, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 26));
        this.e = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        qsd.h(ord.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        g6b g6bVar = new g6b(context, this.resourceProvider);
        this.b = g6bVar;
        int i = ord.X5;
        qsd.h(i, getResourceProvider(), g6bVar);
        ji6 ji6Var = new ji6(context, this, null, true, true);
        this.c = ji6Var;
        ji6Var.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), 0);
        qsd.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        cee ceeVar = new cee(context, this.currentAccount, this.classGuid, false, new hz8(this, (byte) 2), new f09(this, (byte) 2), null, this.resourceProvider);
        this.d = ceeVar;
        ceeVar.z1();
        frameLayout2.addView(this.d, tzg.e(-1, -1, 51));
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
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
        int f = getMessagesController().r4.Z1.f();
        return qo6.a0(null, null, 2131746639, fc.R0(f), String.valueOf(((int) (((((float) this.r) * (f / 1000.0f)) / 1000.0d) * getMessagesController().r4.J3.i)) / 100.0d));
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

    public final void k0(TLRPC.TL_error tL_error, TLObject tLObject, a0d a0dVar) {
        long j;
        if (tL_error != null) {
            this.e.b(false);
            x51.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().j4(updates.chats, false);
        getMessagesController().f4(updates, false);
        if (!this.isFinished && !this.finishing) {
            uc2 uc2Var = this.s;
            if (uc2Var != null) {
                if (a0dVar.broadcast_messages_allowed) {
                    j = a0dVar.send_paid_messages_stars;
                } else {
                    j = -1;
                }
                uc2Var.run(j);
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
            kq7 messagesController = getMessagesController();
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
            getConnectionsManager().sendRequest(tLMethod, new pk7(this, tLMethod, (byte) 12));
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j3));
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
                getMessagesController().h4(O0, true);
                TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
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
                    getMessagesController().h4(O02, true);
                }
            }
            uc2 uc2Var = this.s;
            if (uc2Var != null) {
                if (this.n) {
                    j2 = this.r;
                } else {
                    j2 = -1;
                }
                uc2Var.run(j2);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (j0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qo6.M0(2131743284, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131748104, null);
                alertDialog$Builder.j(qo6.M0(2131754169, null), new f09(this, (byte) 0));
                alertDialog$Builder.g(qo6.M0(2131751329, null), new f09(this, (byte) 1));
                showDialog(dfVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        wde wdeVar;
        super.onFragmentCreate();
        cee ceeVar = this.d;
        if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
            wdeVar.O(false);
            return true;
        }
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
