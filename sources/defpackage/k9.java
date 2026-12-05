package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class k9 extends mz0 implements ez4 {
    public final rfc O1;
    public final LongSparseArray P1;
    public ArrayList Q1;
    public boolean R1;
    public ahc S1;
    public int T1;

    public k9(Context context) {
        super(context, null, false, false, 2, null);
        this.P1 = new LongSparseArray();
        this.Q1 = new ArrayList();
        int i = 0;
        int w0 = lvb.w0(null, lvb.a7, false);
        this.T1 = w0;
        o0(w0);
        gz4.c(this.a).f.add(this);
        this.B1 = false;
        this.A1 = pl.M(12.0f);
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.O1 = rfc.j(-1, linearLayout);
        this.j1.setPadding(this.s0, pl.M(9.0f), this.s0, pl.M(9.0f));
        this.j1.setOverScrollMode(2);
        this.S1.O(false);
        ArrayList arrayList = gz4.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cz4 cz4Var = (cz4) obj;
            j9 j9Var = new j9(context, cz4Var);
            j9Var.a.setOnClickListener(new c0(this, context, cz4Var, (byte) 1));
            linearLayout.addView(j9Var, j0f.o(-1, -2));
            this.P1.put(cz4Var.b, j9Var);
        }
        c(arrayList);
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.H0);
        this.S1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        ArrayList arrayList = this.Q1;
        if (arrayList == null) {
            return null;
        }
        return ag6.a0(null, null, 2131750371, Integer.valueOf(arrayList.size()));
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
            cz4 cz4Var = (cz4) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cz4Var.f;
            if (tL_starGiftAuctionState != null) {
                i = tL_starGiftAuctionState.next_round_at;
            } else {
                i = 0;
            }
            j9 j9Var = (j9) this.P1.get(cz4Var.b);
            if (j9Var != null) {
                j9Var.b(this.R1);
                long max = Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
                j9Var.a(max, this.R1);
                j9Var.f.a(max);
            }
        }
    }

    @Override
    public final void dismiss() {
        gz4.c(this.a).f.remove(this);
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
            int w0 = lvb.w0(null, lvb.a7, false);
            if (w0 != this.T1) {
                this.T1 = w0;
                o0(w0);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
