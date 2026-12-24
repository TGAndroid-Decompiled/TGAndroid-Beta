package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class cn9 extends k11 {
    public final ArrayList R1;
    public final ArrayList S1;
    public final TLRPC.Chat T1;
    public final dd5 U1;
    public bn9 V1;
    public xm9 W1;

    public cn9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
            if (peer != null && km3.n(peer) != (-chat.id)) {
                this.S1.add(tL_myBoost2);
            }
        }
        au0 au0Var = new au0(getContext(), this.K0, this.m1);
        au0Var.setClickable(true);
        au0Var.setOrientation(1);
        au0Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        n9c.h(l8c.b5, this.K0, au0Var);
        dd5 dd5Var = new dd5(getContext(), this.K0);
        this.U1 = dd5Var;
        dd5Var.k();
        dd5Var.setCounterColor(-6785796);
        dd5Var.setOnClickListener(new s69(this, chat, (byte) 6));
        au0Var.addView(dd5Var, mgf.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(au0Var, mgf.f(-2.0f, -1, 87, i2, 0, i2, 0));
        uo9 uo9Var = this.m1;
        int i3 = this.v0;
        uo9Var.setPadding(i3, 0, i3, cn.M(64.0f));
        this.m1.setOnItemClickListener(new k0(this, chat, (byte) 20));
        E();
        S0();
        U0(false);
        w51.a(this.c, new Object());
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        return new ym9(this);
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131753276, null);
    }

    public final void U0(boolean z) {
        dd5 dd5Var = this.U1;
        boolean z2 = false;
        dd5Var.setShowZero(false);
        ArrayList arrayList = this.R1;
        if (arrayList.size() > 1) {
            dd5Var.i(xo6.M0(2131753271, null), z, true);
        } else {
            dd5Var.i(xo6.M0(2131753276, null), z, true);
        }
        dd5Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        dd5Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.W1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = new xm9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.W1.cancel();
    }
}
