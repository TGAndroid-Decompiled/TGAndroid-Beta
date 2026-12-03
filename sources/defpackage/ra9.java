package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class ra9 extends lz0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final r45 R1;
    public qa9 S1;
    public ma9 T1;

    public ra9(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
        as0 as0Var = new as0(getContext(), this.H0, this.j1);
        as0Var.setClickable(true);
        as0Var.setOrientation(1);
        as0Var.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        uub.h(wtb.h5, this.H0, as0Var);
        r45 r45Var = new r45(getContext(), this.H0);
        this.R1 = r45Var;
        r45Var.k();
        r45Var.setCounterColor(-6785796);
        r45Var.setOnClickListener(new v29(this, chat, (byte) 3));
        as0Var.addView(r45Var, sye.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(as0Var, sye.f(-2.0f, -1, 87, i2, 0, i2, 0));
        lc9 lc9Var = this.j1;
        int i3 = this.s0;
        lc9Var.setPadding(i3, 0, i3, ol.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        F();
        R0();
        T0(false);
        t31.a(this.c, new Object());
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        return new na9(this);
    }

    @Override
    public final CharSequence E0() {
        return of6.M0(2131753306, null);
    }

    public final void T0(boolean z) {
        r45 r45Var = this.R1;
        boolean z2 = false;
        r45Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            r45Var.i(of6.M0(2131753301, null), z, true);
        } else {
            r45Var.i(of6.M0(2131753306, null), z, true);
        }
        r45Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        r45Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.T1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = new ma9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
