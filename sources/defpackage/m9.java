package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class m9 extends sz0 implements j05 {
    public final ykc O1;
    public final LongSparseArray P1;
    public ArrayList Q1;
    public boolean R1;
    public jmc S1;
    public int T1;

    public m9(Context context) {
        super(context, null, false, false, 2, null);
        this.P1 = new LongSparseArray();
        this.Q1 = new ArrayList();
        int i = 0;
        int v0 = p0c.v0(null, p0c.U6, false);
        this.T1 = v0;
        p0(v0);
        l05.c(this.a).f.add(this);
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.O1 = ykc.j(-1, linearLayout);
        this.j1.setPadding(this.s0, bm.M(9.0f), this.s0, bm.M(9.0f));
        this.j1.setOverScrollMode(2);
        this.S1.O(false);
        ArrayList arrayList = l05.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h05 h05Var = (h05) obj;
            l9 l9Var = new l9(context, h05Var);
            l9Var.a.setOnClickListener(new c0(this, context, h05Var, (byte) 1));
            linearLayout.addView(l9Var, o6f.o(-1, -2));
            this.P1.put(h05Var.b, l9Var);
        }
        c(arrayList);
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.H0);
        this.S1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        ArrayList arrayList = this.Q1;
        if (arrayList == null) {
            return null;
        }
        return wi6.a0(null, null, 2131750332, Integer.valueOf(arrayList.size()));
    }

    @Override
    public final void c(ArrayList arrayList) {
        int i;
        this.Q1 = new ArrayList(arrayList);
        this.k1.setTitle(F0());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            h05 h05Var = (h05) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = h05Var.f;
            if (tL_starGiftAuctionState != null) {
                i = tL_starGiftAuctionState.next_round_at;
            } else {
                i = 0;
            }
            l9 l9Var = (l9) this.P1.get(h05Var.b);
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
        l05.c(this.a).f.remove(this);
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
            int v0 = p0c.v0(null, p0c.U6, false);
            if (v0 != this.T1) {
                this.T1 = v0;
                p0(v0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
