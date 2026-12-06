package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class jc9 extends rz0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final h55 R1;
    public ic9 S1;
    public ec9 T1;

    public jc9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
            if (peer != null && ai3.n(peer) != (-chat.id)) {
                this.P1.add(tL_myBoost2);
            }
        }
        gs0 gs0Var = new gs0(getContext(), this.H0, this.j1);
        gs0Var.setClickable(true);
        gs0Var.setOrientation(1);
        gs0Var.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        qwb.h(svb.h5, this.H0, gs0Var);
        h55 h55Var = new h55(getContext(), this.H0);
        this.R1 = h55Var;
        h55Var.k();
        h55Var.setCounterColor(-6785796);
        h55Var.setOnClickListener(new x39(this, chat, (byte) 4));
        gs0Var.addView(h55Var, n0f.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(gs0Var, n0f.f(-2.0f, -1, 87, i2, 0, i2, 0));
        ce9 ce9Var = this.j1;
        int i3 = this.s0;
        ce9Var.setPadding(i3, 0, i3, ul.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        F();
        R0();
        T0(false);
        z31.a(this.c, new Object());
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        return new fc9(this);
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131753307, null);
    }

    public final void T0(boolean z) {
        h55 h55Var = this.R1;
        boolean z2 = false;
        h55Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            h55Var.i(fg6.M0(2131753302, null), z, true);
        } else {
            h55Var.i(fg6.M0(2131753307, null), z, true);
        }
        h55Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        h55Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.T1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = new ec9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
