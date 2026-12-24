package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class m9 extends k11 implements k55 {
    public final htc R1;
    public final LongSparseArray S1;
    public ArrayList T1;
    public boolean U1;
    public suc V1;
    public int W1;

    public m9(Context context) {
        super(context, null, false, false, 2, null);
        this.S1 = new LongSparseArray();
        this.T1 = new ArrayList();
        int i = 0;
        int v0 = l8c.v0(null, l8c.U6, false);
        this.W1 = v0;
        o0(v0);
        m55.c(this.a).f.add(this);
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        E();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.R1 = htc.j(-1, linearLayout);
        this.m1.setPadding(this.v0, cn.M(9.0f), this.v0, cn.M(9.0f));
        this.m1.setOverScrollMode(2);
        this.V1.O(false);
        ArrayList arrayList = m55.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i55 i55Var = (i55) obj;
            l9 l9Var = new l9(context, i55Var);
            l9Var.a.setOnClickListener(new b0(this, context, i55Var, (byte) 1));
            linearLayout.addView(l9Var, mgf.o(-1, -2));
            this.S1.put(i55Var.b, l9Var);
        }
        c(arrayList);
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.K0);
        this.V1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        ArrayList arrayList = this.T1;
        if (arrayList == null) {
            return null;
        }
        return xo6.a0(null, null, 2131750299, Integer.valueOf(arrayList.size()));
    }

    @Override
    public final void c(ArrayList arrayList) {
        int i;
        this.T1 = new ArrayList(arrayList);
        this.n1.setTitle(F0());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            i55 i55Var = (i55) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = i55Var.f;
            if (tL_starGiftAuctionState != null) {
                i = tL_starGiftAuctionState.next_round_at;
            } else {
                i = 0;
            }
            l9 l9Var = (l9) this.S1.get(i55Var.b);
            if (l9Var != null) {
                l9Var.b(this.U1);
                long max = Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
                l9Var.a(max, this.U1);
                l9Var.f.a(max);
            }
        }
    }

    @Override
    public final void dismiss() {
        m55.c(this.a).f.remove(this);
        super.dismiss();
    }

    @Override
    public final void i0() {
        this.U1 = true;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = l8c.v0(null, l8c.U6, false);
            if (v0 != this.W1) {
                this.W1 = v0;
                o0(v0);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
