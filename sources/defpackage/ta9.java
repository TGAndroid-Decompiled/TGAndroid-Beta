package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class ta9 extends mz0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final t45 R1;
    public sa9 S1;
    public oa9 T1;

    public ta9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
            if (peer != null && vh3.n(peer) != (-chat.id)) {
                this.P1.add(tL_myBoost2);
            }
        }
        bs0 bs0Var = new bs0(getContext(), this.H0, this.j1);
        bs0Var.setClickable(true);
        bs0Var.setOrientation(1);
        bs0Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        uub.h(wtb.h5, this.H0, bs0Var);
        t45 t45Var = new t45(getContext(), this.H0);
        this.R1 = t45Var;
        t45Var.k();
        t45Var.setCounterColor(-6785796);
        t45Var.setOnClickListener(new w29(this, chat, (byte) 3));
        bs0Var.addView(t45Var, sye.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(bs0Var, sye.f(-2.0f, -1, 87, i2, 0, i2, 0));
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, pl.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        F();
        R0();
        T0(false);
        u31.a(this.c, new Object());
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        return new pa9(this);
    }

    @Override
    public final CharSequence E0() {
        return qf6.M0(2131753306, null);
    }

    public final void T0(boolean z) {
        t45 t45Var = this.R1;
        boolean z2 = false;
        t45Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            t45Var.i(qf6.M0(2131753301, null), z, true);
        } else {
            t45Var.i(qf6.M0(2131753306, null), z, true);
        }
        t45Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        t45Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.T1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = new oa9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
