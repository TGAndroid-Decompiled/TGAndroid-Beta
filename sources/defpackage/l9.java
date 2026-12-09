package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class l9 extends wz0 implements oz4 {
    public final sgc O1;
    public final LongSparseArray P1;
    public ArrayList Q1;
    public boolean R1;
    public bic S1;
    public int T1;

    public l9(Context context) {
        super(context, null, false, false, 2, null);
        this.P1 = new LongSparseArray();
        this.Q1 = new ArrayList();
        int i = 0;
        int x0 = nwb.x0(null, nwb.a7, false);
        this.T1 = x0;
        o0(x0);
        qz4.c(this.a).f.add(this);
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.O1 = sgc.j(-1, linearLayout);
        this.j1.setPadding(this.s0, bm.M(9.0f), this.s0, bm.M(9.0f));
        this.j1.setOverScrollMode(2);
        this.S1.O(false);
        ArrayList arrayList = qz4.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mz4 mz4Var = (mz4) obj;
            k9 k9Var = new k9(context, mz4Var);
            k9Var.a.setOnClickListener(new c0(this, context, mz4Var, (byte) 1));
            linearLayout.addView(k9Var, k1f.o(-1, -2));
            this.P1.put(mz4Var.b, k9Var);
        }
        c(arrayList);
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.H0);
        this.S1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        ArrayList arrayList = this.Q1;
        if (arrayList == null) {
            return null;
        }
        return kh6.a0(null, null, 2131750372, Integer.valueOf(arrayList.size()));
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
            mz4 mz4Var = (mz4) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = mz4Var.f;
            if (tL_starGiftAuctionState != null) {
                i = tL_starGiftAuctionState.next_round_at;
            } else {
                i = 0;
            }
            k9 k9Var = (k9) this.P1.get(mz4Var.b);
            if (k9Var != null) {
                k9Var.b(this.R1);
                long max = Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
                k9Var.a(max, this.R1);
                k9Var.f.a(max);
            }
        }
    }

    @Override
    public final void dismiss() {
        qz4.c(this.a).f.remove(this);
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
            int x0 = nwb.x0(null, nwb.a7, false);
            if (x0 != this.T1) {
                this.T1 = x0;
                o0(x0);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
