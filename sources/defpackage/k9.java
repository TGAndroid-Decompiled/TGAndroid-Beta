package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class k9 extends d01 implements e15 {
    public final d3f R1;
    public final LongSparseArray S1;
    public ArrayList T1;
    public boolean U1;
    public o4f V1;
    public int W1;

    public k9(Context context) {
        super(context, null, false, false, 2, null);
        this.S1 = new LongSparseArray();
        this.T1 = new ArrayList();
        int i = 0;
        int v0 = aje.v0(null, aje.U6, false);
        this.W1 = v0;
        p0(v0);
        g15.c(this.a).f.add(this);
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.R1 = d3f.j(-1, linearLayout);
        this.m1.setPadding(this.v0, nm.M(9.0f), this.v0, nm.M(9.0f));
        this.m1.setOverScrollMode(2);
        this.V1.O(false);
        ArrayList arrayList = g15.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c15 c15Var = (c15) obj;
            j9 j9Var = new j9(context, c15Var);
            j9Var.a.setOnClickListener(new b0(this, context, c15Var, (byte) 1));
            linearLayout.addView(j9Var, nqh.o(-1, -2));
            this.S1.put(c15Var.b, j9Var);
        }
        c(arrayList);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 4), this.K0);
        this.V1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        ArrayList arrayList = this.T1;
        if (arrayList == null) {
            return null;
        }
        return ki6.a0(null, null, 2131750298, Integer.valueOf(arrayList.size()));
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
            c15 c15Var = (c15) obj;
            dqc dqcVar = c15Var.f;
            if (dqcVar != null) {
                i = dqcVar.next_round_at;
            } else {
                i = 0;
            }
            j9 j9Var = (j9) this.S1.get(c15Var.b);
            if (j9Var != null) {
                j9Var.b(this.U1);
                long max = Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
                j9Var.a(max, this.U1);
                j9Var.f.a(max);
            }
        }
    }

    @Override
    public final void dismiss() {
        g15.c(this.a).f.remove(this);
        super.dismiss();
    }

    @Override
    public final void j0() {
        this.U1 = true;
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int v0 = aje.v0(null, aje.U6, false);
            if (v0 != this.W1) {
                this.W1 = v0;
                p0(v0);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
