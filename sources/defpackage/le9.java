package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class le9 extends wz0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final e75 R1;
    public ke9 S1;
    public ge9 T1;

    public le9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
        gzb.h(eyb.b5, this.H0, ms0Var);
        e75 e75Var = new e75(getContext(), this.H0);
        this.R1 = e75Var;
        e75Var.k();
        e75Var.setCounterColor(-6785796);
        e75Var.setOnClickListener(new ly8(this, chat, (byte) 6));
        ms0Var.addView(e75Var, j3f.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(ms0Var, j3f.f(-2.0f, -1, 87, i2, 0, i2, 0));
        eg9 eg9Var = this.j1;
        int i3 = this.s0;
        eg9Var.setPadding(i3, 0, i3, bm.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        G();
        R0();
        T0(false);
        e41.a(this.c, new Object());
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        return new he9(this);
    }

    @Override
    public final CharSequence E0() {
        return ii6.M0(2131753308, null);
    }

    public final void T0(boolean z) {
        e75 e75Var = this.R1;
        boolean z2 = false;
        e75Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            e75Var.i(ii6.M0(2131753303, null), z, true);
        } else {
            e75Var.i(ii6.M0(2131753308, null), z, true);
        }
        e75Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        e75Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.T1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = new ge9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
