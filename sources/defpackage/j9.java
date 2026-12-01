package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class j9 extends zy0 implements ay4 {
    public final hdc O1;
    public final LongSparseArray P1;
    public ArrayList Q1;
    public boolean R1;
    public qec S1;
    public int T1;

    public j9(Context context) {
        super(context, null, false, false, 2, null);
        this.P1 = new LongSparseArray();
        this.Q1 = new ArrayList();
        int i = 0;
        int w0 = etb.w0(null, etb.a7, false);
        this.T1 = w0;
        o0(w0);
        cy4.c(this.a).f.add(this);
        this.B1 = false;
        this.A1 = gl.M(12.0f);
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.O1 = hdc.j(-1, linearLayout);
        this.j1.setPadding(this.s0, gl.M(9.0f), this.s0, gl.M(9.0f));
        this.j1.setOverScrollMode(2);
        this.S1.O(false);
        ArrayList arrayList = cy4.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yx4 yx4Var = (yx4) obj;
            i9 i9Var = new i9(context, yx4Var);
            i9Var.a.setOnClickListener(new c0(this, context, yx4Var, (byte) 1));
            linearLayout.addView(i9Var, vxe.o(-1, -2));
            this.P1.put(yx4Var.b, i9Var);
        }
        c(arrayList);
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.H0);
        this.S1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        ArrayList arrayList = this.Q1;
        if (arrayList == null) {
            return null;
        }
        return ue6.a0(null, null, 2131750371, Integer.valueOf(arrayList.size()));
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
            yx4 yx4Var = (yx4) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = yx4Var.f;
            if (tL_starGiftAuctionState != null) {
                i = tL_starGiftAuctionState.next_round_at;
            } else {
                i = 0;
            }
            i9 i9Var = (i9) this.P1.get(yx4Var.b);
            if (i9Var != null) {
                i9Var.b(this.R1);
                long max = Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
                i9Var.a(max, this.R1);
                i9Var.f.a(max);
            }
        }
    }

    @Override
    public final void dismiss() {
        cy4.c(this.a).f.remove(this);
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
            int w0 = etb.w0(null, etb.a7, false);
            if (w0 != this.T1) {
                this.T1 = w0;
                o0(w0);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
