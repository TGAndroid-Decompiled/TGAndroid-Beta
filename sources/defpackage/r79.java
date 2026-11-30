package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class r79 extends oy0 {
    public final ArrayList S1;
    public final ArrayList T1;
    public final TLRPC.Chat U1;
    public final f25 V1;
    public q79 W1;
    public m79 X1;

    public r79(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
        super(eVar, false);
        this.S1 = new ArrayList();
        this.T1 = new ArrayList();
        this.u1 = 0.3f;
        this.U1 = chat;
        ArrayList<TL_stories.TL_myBoost> arrayList = tL_premium_myBoosts.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stories.TL_myBoost tL_myBoost = arrayList.get(i);
            i++;
            TL_stories.TL_myBoost tL_myBoost2 = tL_myBoost;
            TLRPC.Peer peer = tL_myBoost2.peer;
            if (peer != null && fg3.n(peer) != (-chat.id)) {
                this.T1.add(tL_myBoost2);
            }
        }
        dr0 dr0Var = new dr0(getContext(), this.J0, this.n1);
        dr0Var.setClickable(true);
        dr0Var.setOrientation(1);
        dr0Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        nrb.h(pqb.h5, this.J0, dr0Var);
        f25 f25Var = new f25(getContext(), this.J0);
        this.V1 = f25Var;
        f25Var.k();
        f25Var.setCounterColor(-6785796);
        f25Var.setOnClickListener(new sz8(this, chat, (byte) 3));
        dr0Var.addView(f25Var, que.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.addView(dr0Var, que.f(-2.0f, -1, 87, i2, 0, i2, 0));
        l99 l99Var = this.n1;
        int i3 = this.u0;
        l99Var.setPadding(i3, 0, i3, gl.M(64.0f));
        this.n1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        J();
        X0();
        Z0(false);
        w21.a(this.c, new Object());
    }

    @Override
    public final k99 H0(l99 l99Var) {
        return new n79(this);
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131753306, null);
    }

    public final void Z0(boolean z) {
        f25 f25Var = this.V1;
        boolean z2 = false;
        f25Var.setShowZero(false);
        ArrayList arrayList = this.S1;
        if (arrayList.size() > 1) {
            f25Var.i(sc6.M0(2131753301, null), z, true);
        } else {
            f25Var.i(sc6.M0(2131753306, null), z, true);
        }
        f25Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        f25Var.setEnabled(z2);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.X1 = new m79(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.X1.cancel();
    }

    @Override
    public final void x() {
        this.X1.start();
    }
}
