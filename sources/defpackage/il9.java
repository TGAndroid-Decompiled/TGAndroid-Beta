package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class il9 extends k01 {
    public final ArrayList R1;
    public final ArrayList S1;
    public final TLRPC.Chat T1;
    public final ub5 U1;
    public hl9 V1;
    public dl9 W1;

    public il9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
        super(eVar, false);
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.t1 = 0.3f;
        this.T1 = chat;
        ArrayList<TL_stories.TL_myBoost> arrayList = tL_premium_myBoosts.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stories.TL_myBoost tL_myBoost = arrayList.get(i);
            i++;
            TL_stories.TL_myBoost tL_myBoost2 = tL_myBoost;
            TLRPC.Peer peer = tL_myBoost2.peer;
            if (peer != null && gl3.n(peer) != (-chat.id)) {
                this.S1.add(tL_myBoost2);
            }
        }
        at0 at0Var = new at0(getContext(), this.K0, this.m1);
        at0Var.setClickable(true);
        at0Var.setOrientation(1);
        at0Var.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        m7c.h(j6c.b5, this.K0, at0Var);
        ub5 ub5Var = new ub5(getContext(), this.K0);
        this.U1 = ub5Var;
        ub5Var.k();
        ub5Var.setCounterColor(-6785796);
        ub5Var.setOnClickListener(new g59(this, chat, (byte) 6));
        at0Var.addView(ub5Var, zdf.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(at0Var, zdf.f(-2.0f, -1, 87, i2, 0, i2, 0));
        bn9 bn9Var = this.m1;
        int i3 = this.v0;
        bn9Var.setPadding(i3, 0, i3, cm.M(64.0f));
        this.m1.setOnItemClickListener(new k0(this, chat, (byte) 20));
        D();
        R0();
        T0(false);
        w41.a(this.c, new Object());
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        return new el9(this);
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131753308, null);
    }

    public final void T0(boolean z) {
        ub5 ub5Var = this.U1;
        boolean z2 = false;
        ub5Var.setShowZero(false);
        ArrayList arrayList = this.R1;
        if (arrayList.size() > 1) {
            ub5Var.i(on6.M0(2131753303, null), z, true);
        } else {
            ub5Var.i(on6.M0(2131753308, null), z, true);
        }
        ub5Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        ub5Var.setEnabled(z2);
    }

    @Override
    public final void h0() {
        this.W1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = new dl9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.W1.cancel();
    }
}
