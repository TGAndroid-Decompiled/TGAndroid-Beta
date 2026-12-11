package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class fd9 extends wz0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final l65 R1;
    public ed9 S1;
    public ad9 T1;

    public fd9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
        super(eVar, false);
        this.O1 = new ArrayList();
        this.P1 = new ArrayList();
        this.q1 = 0.3f;
        this.Q1 = chat;
        ArrayList<TL_stories.TL_myBoost> arrayList = tL_premium_myBoosts.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stories.TL_myBoost tL_myBoost = arrayList.get(i);
            i++;
            TL_stories.TL_myBoost tL_myBoost2 = tL_myBoost;
            TLRPC.Peer peer = tL_myBoost2.peer;
            if (peer != null && fi3.n(peer) != (-chat.id)) {
                this.P1.add(tL_myBoost2);
            }
        }
        ms0 ms0Var = new ms0(getContext(), this.H0, this.j1);
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        hxb.h(jwb.h5, this.H0, ms0Var);
        l65 l65Var = new l65(getContext(), this.H0);
        this.R1 = l65Var;
        l65Var.k();
        l65Var.setCounterColor(-6785796);
        l65Var.setOnClickListener(new gx8(this, chat, (byte) 6));
        ms0Var.addView(l65Var, b1f.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(ms0Var, b1f.f(-2.0f, -1, 87, i2, 0, i2, 0));
        ye9 ye9Var = this.j1;
        int i3 = this.s0;
        ye9Var.setPadding(i3, 0, i3, am.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        F();
        R0();
        T0(false);
        e41.a(this.c, new Object());
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        return new bd9(this);
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131753308, null);
    }

    public final void T0(boolean z) {
        l65 l65Var = this.R1;
        boolean z2 = false;
        l65Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            l65Var.i(jh6.M0(2131753303, null), z, true);
        } else {
            l65Var.i(jh6.M0(2131753308, null), z, true);
        }
        l65Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        l65Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.T1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = new ad9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
