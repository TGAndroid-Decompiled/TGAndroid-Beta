package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class m9 extends wz0 implements c05 {
    public final gic O1;
    public final LongSparseArray P1;
    public ArrayList Q1;
    public boolean R1;
    public rjc S1;
    public int T1;

    public m9(Context context) {
        super(context, null, false, false, 2, null);
        this.P1 = new LongSparseArray();
        this.Q1 = new ArrayList();
        int i = 0;
        int v0 = cyb.v0(null, cyb.U6, false);
        this.T1 = v0;
        o0(v0);
        e05.c(this.a).f.add(this);
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.O1 = gic.j(-1, linearLayout);
        this.j1.setPadding(this.s0, bm.M(9.0f), this.s0, bm.M(9.0f));
        this.j1.setOverScrollMode(2);
        this.S1.O(false);
        ArrayList arrayList = e05.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a05 a05Var = (a05) obj;
            l9 l9Var = new l9(context, a05Var);
            l9Var.a.setOnClickListener(new c0(this, context, a05Var, (byte) 1));
            linearLayout.addView(l9Var, h3f.o(-1, -2));
            this.P1.put(a05Var.b, l9Var);
        }
        c(arrayList);
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.H0);
        this.S1 = rjcVar;
        rjcVar.r = false;
        return rjcVar;
    }

    @Override
    public final CharSequence E0() {
        ArrayList arrayList = this.Q1;
        if (arrayList == null) {
            return null;
        }
        return hi6.a0(null, null, 2131750369, Integer.valueOf(arrayList.size()));
    }

    @Override
    public final void c(ArrayList arrayList) {
        int i;
        this.Q1 = new ArrayList(arrayList);
        this.k1.setTitle(E0());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            a05 a05Var = (a05) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = a05Var.f;
            if (tL_starGiftAuctionState != null) {
                i = tL_starGiftAuctionState.next_round_at;
            } else {
                i = 0;
            }
            l9 l9Var = (l9) this.P1.get(a05Var.b);
            if (l9Var != null) {
                l9Var.b(this.R1);
                long max = Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
                l9Var.a(max, this.R1);
                l9Var.f.a(max);
            }
        }
    }

    @Override
    public final void dismiss() {
        e05.c(this.a).f.remove(this);
        super.dismiss();
    }

    @Override
    public final void i0() {
        this.R1 = true;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = cyb.v0(null, cyb.U6, false);
            if (v0 != this.T1) {
                this.T1 = v0;
                o0(v0);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
