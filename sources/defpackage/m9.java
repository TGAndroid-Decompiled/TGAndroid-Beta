package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class m9 extends k01 implements g45 {
    public final zqc R1;
    public final LongSparseArray S1;
    public ArrayList T1;
    public boolean U1;
    public ksc V1;
    public int W1;

    public m9(Context context) {
        super(context, null, false, false, 2, null);
        this.S1 = new LongSparseArray();
        this.T1 = new ArrayList();
        int i = 0;
        int v0 = j6c.v0(null, j6c.U6, false);
        this.W1 = v0;
        n0(v0);
        i45.c(this.a).f.add(this);
        this.E1 = false;
        this.D1 = cm.M(12.0f);
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.R1 = zqc.j(-1, linearLayout);
        this.m1.setPadding(this.v0, cm.M(9.0f), this.v0, cm.M(9.0f));
        this.m1.setOverScrollMode(2);
        this.V1.O(false);
        ArrayList arrayList = i45.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e45 e45Var = (e45) obj;
            l9 l9Var = new l9(context, e45Var);
            l9Var.a.setOnClickListener(new b0(this, context, e45Var, (byte) 1));
            linearLayout.addView(l9Var, zdf.o(-1, -2));
            this.S1.put(e45Var.b, l9Var);
        }
        c(arrayList);
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.K0);
        this.V1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        ArrayList arrayList = this.T1;
        if (arrayList == null) {
            return null;
        }
        return on6.a0(null, null, 2131750345, Integer.valueOf(arrayList.size()));
    }

    @Override
    public final void c(ArrayList arrayList) {
        int i;
        this.T1 = new ArrayList(arrayList);
        this.n1.setTitle(E0());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            e45 e45Var = (e45) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = e45Var.f;
            if (tL_starGiftAuctionState != null) {
                i = tL_starGiftAuctionState.next_round_at;
            } else {
                i = 0;
            }
            l9 l9Var = (l9) this.S1.get(e45Var.b);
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
        i45.c(this.a).f.remove(this);
        super.dismiss();
    }

    @Override
    public final void h0() {
        this.U1 = true;
    }

    @Override
    public final void k0() {
        try {
            super.k0();
            int v0 = j6c.v0(null, j6c.U6, false);
            if (v0 != this.W1) {
                this.W1 = v0;
                n0(v0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
