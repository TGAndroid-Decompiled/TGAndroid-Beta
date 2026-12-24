package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class ig9 extends sz0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final o75 R1;
    public hg9 S1;
    public dg9 T1;

    public ig9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
            if (peer != null && qi3.n(peer) != (-chat.id)) {
                this.P1.add(tL_myBoost2);
            }
        }
        is0 is0Var = new is0(getContext(), this.H0, this.j1);
        is0Var.setClickable(true);
        is0Var.setOrientation(1);
        is0Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        r1c.h(p0c.b5, this.H0, is0Var);
        o75 o75Var = new o75(getContext(), this.H0);
        this.R1 = o75Var;
        o75Var.k();
        o75Var.setCounterColor(-6785796);
        o75Var.setOnClickListener(new b09(this, chat, (byte) 6));
        is0Var.addView(o75Var, n6f.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(is0Var, n6f.f(-2.0f, -1, 87, i2, 0, i2, 0));
        bi9 bi9Var = this.j1;
        int i3 = this.s0;
        bi9Var.setPadding(i3, 0, i3, bm.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        F();
        S0();
        U0(false);
        b41.a(this.c, new Object());
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        return new eg9(this);
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131753308, null);
    }

    public final void U0(boolean z) {
        o75 o75Var = this.R1;
        boolean z2 = false;
        o75Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            o75Var.i(wi6.M0(2131753303, null), z, true);
        } else {
            o75Var.i(wi6.M0(2131753308, null), z, true);
        }
        o75Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        o75Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.T1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = new dg9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
