package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class ne9 extends wz0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final g75 R1;
    public me9 S1;
    public ie9 T1;

    public ne9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
            if (peer != null && si3.n(peer) != (-chat.id)) {
                this.P1.add(tL_myBoost2);
            }
        }
        ms0 ms0Var = new ms0(getContext(), this.H0, this.j1);
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        izb.h(gyb.b5, this.H0, ms0Var);
        g75 g75Var = new g75(getContext(), this.H0);
        this.R1 = g75Var;
        g75Var.k();
        g75Var.setCounterColor(-6785796);
        g75Var.setOnClickListener(new ny8(this, chat, (byte) 6));
        ms0Var.addView(g75Var, l3f.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(ms0Var, l3f.f(-2.0f, -1, 87, i2, 0, i2, 0));
        gg9 gg9Var = this.j1;
        int i3 = this.s0;
        gg9Var.setPadding(i3, 0, i3, bm.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        G();
        R0();
        T0(false);
        e41.a(this.c, new Object());
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        return new je9(this);
    }

    @Override
    public final CharSequence E0() {
        return ki6.M0(2131753308, null);
    }

    public final void T0(boolean z) {
        g75 g75Var = this.R1;
        boolean z2 = false;
        g75Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            g75Var.i(ki6.M0(2131753303, null), z, true);
        } else {
            g75Var.i(ki6.M0(2131753308, null), z, true);
        }
        g75Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        g75Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.T1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = new ie9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
