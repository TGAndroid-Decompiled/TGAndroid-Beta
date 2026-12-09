package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class od9 extends wz0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final l65 R1;
    public nd9 S1;
    public jd9 T1;

    public od9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
            if (peer != null && gi3.n(peer) != (-chat.id)) {
                this.P1.add(tL_myBoost2);
            }
        }
        ls0 ls0Var = new ls0(getContext(), this.H0, this.j1);
        ls0Var.setClickable(true);
        ls0Var.setOrientation(1);
        ls0Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        lxb.h(nwb.h5, this.H0, ls0Var);
        l65 l65Var = new l65(getContext(), this.H0);
        this.R1 = l65Var;
        l65Var.k();
        l65Var.setCounterColor(-6785796);
        l65Var.setOnClickListener(new px8(this, chat, (byte) 6));
        ls0Var.addView(l65Var, k1f.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(ls0Var, k1f.f(-2.0f, -1, 87, i2, 0, i2, 0));
        hf9 hf9Var = this.j1;
        int i3 = this.s0;
        hf9Var.setPadding(i3, 0, i3, bm.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        G();
        R0();
        T0(false);
        e41.a(this.c, new Object());
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        return new kd9(this);
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131753307, null);
    }

    public final void T0(boolean z) {
        l65 l65Var = this.R1;
        boolean z2 = false;
        l65Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            l65Var.i(kh6.M0(2131753302, null), z, true);
        } else {
            l65Var.i(kh6.M0(2131753307, null), z, true);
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
        this.T1 = new jd9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
