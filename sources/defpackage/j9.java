package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class j9 extends nz0 implements ex4 {
    public final ebc S1;
    public final LongSparseArray T1;
    public ArrayList U1;
    public boolean V1;
    public ncc W1;
    public int X1;

    public j9(Context context) {
        super(context, null, false, false, 2, null);
        this.T1 = new LongSparseArray();
        this.U1 = new ArrayList();
        int i = 0;
        int w0 = brb.w0(null, brb.a7, false);
        this.X1 = w0;
        t0(w0);
        gx4.c(this.a).f.add(this);
        this.F1 = false;
        this.E1 = hm.L(12.0f);
        J();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.S1 = ebc.j(-1, linearLayout);
        this.n1.setPadding(this.u0, hm.L(9.0f), this.u0, hm.L(9.0f));
        this.n1.setOverScrollMode(2);
        this.W1.O(false);
        ArrayList arrayList = gx4.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cx4 cx4Var = (cx4) obj;
            i9 i9Var = new i9(context, cx4Var);
            i9Var.a.setOnClickListener(new c0(this, context, cx4Var, (byte) 1));
            linearLayout.addView(i9Var, dve.o(-1, -2));
            this.T1.put(cx4Var.b, i9Var);
        }
        c(arrayList);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.J0);
        this.W1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        ArrayList arrayList = this.U1;
        if (arrayList == null) {
            return null;
        }
        return nd6.a0(null, null, 2131750347, Integer.valueOf(arrayList.size()));
    }

    @Override
    public final void c(ArrayList arrayList) {
        int i;
        this.U1 = new ArrayList(arrayList);
        this.o1.setTitle(K0());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cx4 cx4Var = (cx4) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var.f;
            if (tL_starGiftAuctionState != null) {
                i = tL_starGiftAuctionState.next_round_at;
            } else {
                i = 0;
            }
            i9 i9Var = (i9) this.T1.get(cx4Var.b);
            if (i9Var != null) {
                i9Var.b(this.V1);
                long max = Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
                i9Var.a(max, this.V1);
                i9Var.f.a(max);
            }
        }
    }

    @Override
    public final void dismiss() {
        gx4.c(this.a).f.remove(this);
        super.dismiss();
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            int w0 = brb.w0(null, brb.a7, false);
            if (w0 != this.X1) {
                this.X1 = w0;
                t0(w0);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void w() {
        this.V1 = true;
    }
}
