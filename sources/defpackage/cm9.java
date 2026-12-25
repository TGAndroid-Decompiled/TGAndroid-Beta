package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class cm9 extends j11 {
    public final ArrayList R1;
    public final ArrayList S1;
    public final TLRPC.Chat T1;
    public final ad5 U1;
    public bm9 V1;
    public xl9 W1;

    public cm9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
            if (peer != null && im3.n(peer) != (-chat.id)) {
                this.S1.add(tL_myBoost2);
            }
        }
        zt0 zt0Var = new zt0(getContext(), this.K0, this.m1);
        zt0Var.setClickable(true);
        zt0Var.setOrientation(1);
        zt0Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        f8c.h(d7c.b5, this.K0, zt0Var);
        ad5 ad5Var = new ad5(getContext(), this.K0);
        this.U1 = ad5Var;
        ad5Var.k();
        ad5Var.setCounterColor(-6785796);
        ad5Var.setOnClickListener(new t59(this, chat, (byte) 6));
        zt0Var.addView(ad5Var, eff.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(zt0Var, eff.f(-2.0f, -1, 87, i2, 0, i2, 0));
        un9 un9Var = this.m1;
        int i3 = this.v0;
        un9Var.setPadding(i3, 0, i3, cn.M(64.0f));
        this.m1.setOnItemClickListener(new k0(this, chat, (byte) 20));
        E();
        S0();
        U0(false);
        u51.a(this.c, new Object());
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        return new yl9(this);
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131753276, null);
    }

    public final void U0(boolean z) {
        ad5 ad5Var = this.U1;
        boolean z2 = false;
        ad5Var.setShowZero(false);
        ArrayList arrayList = this.R1;
        if (arrayList.size() > 1) {
            ad5Var.i(uo6.M0(2131753271, null), z, true);
        } else {
            ad5Var.i(uo6.M0(2131753276, null), z, true);
        }
        ad5Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        ad5Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.W1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = new xl9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.W1.cancel();
    }
}
