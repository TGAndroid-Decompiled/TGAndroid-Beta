package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class ac9 extends mz0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final b55 R1;
    public zb9 S1;
    public vb9 T1;

    public ac9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
            if (peer != null && uh3.n(peer) != (-chat.id)) {
                this.P1.add(tL_myBoost2);
            }
        }
        bs0 bs0Var = new bs0(getContext(), this.H0, this.j1);
        bs0Var.setClickable(true);
        bs0Var.setOrientation(1);
        bs0Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        jwb.h(lvb.h5, this.H0, bs0Var);
        b55 b55Var = new b55(getContext(), this.H0);
        this.R1 = b55Var;
        b55Var.k();
        b55Var.setCounterColor(-6785796);
        b55Var.setOnClickListener(new o39(this, chat, (byte) 4));
        bs0Var.addView(b55Var, j0f.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(bs0Var, j0f.f(-2.0f, -1, 87, i2, 0, i2, 0));
        td9 td9Var = this.j1;
        int i3 = this.s0;
        td9Var.setPadding(i3, 0, i3, pl.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        F();
        R0();
        T0(false);
        u31.a(this.c, new Object());
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        return new wb9(this);
    }

    @Override
    public final CharSequence E0() {
        return ag6.M0(2131753306, null);
    }

    public final void T0(boolean z) {
        b55 b55Var = this.R1;
        boolean z2 = false;
        b55Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            b55Var.i(ag6.M0(2131753301, null), z, true);
        } else {
            b55Var.i(ag6.M0(2131753306, null), z, true);
        }
        b55Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        b55Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.T1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = new vb9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
