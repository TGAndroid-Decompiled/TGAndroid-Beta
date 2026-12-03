package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class j9 extends lz0 implements uy4 {
    public final bec O1;
    public final LongSparseArray P1;
    public ArrayList Q1;
    public boolean R1;
    public kfc S1;
    public int T1;

    public j9(Context context) {
        super(context, null, false, false, 2, null);
        this.P1 = new LongSparseArray();
        this.Q1 = new ArrayList();
        int i = 0;
        int w0 = wtb.w0(null, wtb.a7, false);
        this.T1 = w0;
        o0(w0);
        wy4.c(this.a).f.add(this);
        this.B1 = false;
        this.A1 = ol.M(12.0f);
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.O1 = bec.j(-1, linearLayout);
        this.j1.setPadding(this.s0, ol.M(9.0f), this.s0, ol.M(9.0f));
        this.j1.setOverScrollMode(2);
        this.S1.O(false);
        ArrayList arrayList = wy4.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sy4 sy4Var = (sy4) obj;
            i9 i9Var = new i9(context, sy4Var);
            i9Var.a.setOnClickListener(new c0(this, context, sy4Var, (byte) 1));
            linearLayout.addView(i9Var, sye.o(-1, -2));
            this.P1.put(sy4Var.b, i9Var);
        }
        c(arrayList);
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.H0);
        this.S1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        ArrayList arrayList = this.Q1;
        if (arrayList == null) {
            return null;
        }
        return of6.a0(null, null, 2131750371, Integer.valueOf(arrayList.size()));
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
            sy4 sy4Var = (sy4) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = sy4Var.f;
            if (tL_starGiftAuctionState != null) {
                i = tL_starGiftAuctionState.next_round_at;
            } else {
                i = 0;
            }
            i9 i9Var = (i9) this.P1.get(sy4Var.b);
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
        wy4.c(this.a).f.remove(this);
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
            int w0 = wtb.w0(null, wtb.a7, false);
            if (w0 != this.T1) {
                this.T1 = w0;
                o0(w0);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
