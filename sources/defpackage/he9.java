package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class he9 extends wz0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final b75 R1;
    public ge9 S1;
    public ce9 T1;

    public he9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
            if (peer != null && ri3.n(peer) != (-chat.id)) {
                this.P1.add(tL_myBoost2);
            }
        }
        ms0 ms0Var = new ms0(getContext(), this.H0, this.j1);
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        xyb.h(vxb.b5, this.H0, ms0Var);
        b75 b75Var = new b75(getContext(), this.H0);
        this.R1 = b75Var;
        b75Var.k();
        b75Var.setCounterColor(-6785796);
        b75Var.setOnClickListener(new gy8(this, chat, (byte) 6));
        ms0Var.addView(b75Var, x2f.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(ms0Var, x2f.f(-2.0f, -1, 87, i2, 0, i2, 0));
        ag9 ag9Var = this.j1;
        int i3 = this.s0;
        ag9Var.setPadding(i3, 0, i3, bm.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        G();
        R0();
        T0(false);
        e41.a(this.c, new Object());
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        return new de9(this);
    }

    @Override
    public final CharSequence E0() {
        return fi6.M0(2131753308, null);
    }

    public final void T0(boolean z) {
        b75 b75Var = this.R1;
        boolean z2 = false;
        b75Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            b75Var.i(fi6.M0(2131753303, null), z, true);
        } else {
            b75Var.i(fi6.M0(2131753308, null), z, true);
        }
        b75Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        b75Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.T1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = new ce9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
