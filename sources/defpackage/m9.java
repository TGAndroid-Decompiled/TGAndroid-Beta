package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class m9 extends sz0 implements py4 {
    public final aff R1;
    public final LongSparseArray S1;
    public ArrayList T1;
    public boolean U1;
    public kgf V1;
    public int W1;

    public m9(Context context) {
        super(context, null, false, false, 2, null);
        this.S1 = new LongSparseArray();
        this.T1 = new ArrayList();
        int i = 0;
        int v0 = ave.v0(null, ave.U6, false);
        this.W1 = v0;
        o0(v0);
        ry4.c(this.a).f.add(this);
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.R1 = aff.j(-1, linearLayout);
        this.m1.setPadding(this.v0, pm.M(9.0f), this.v0, pm.M(9.0f));
        this.m1.setOverScrollMode(2);
        this.V1.O(false);
        ArrayList arrayList = ry4.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ny4 ny4Var = (ny4) obj;
            l9 l9Var = new l9(context, ny4Var);
            l9Var.a.setOnClickListener(new b0(this, context, ny4Var, (byte) 1));
            linearLayout.addView(l9Var, g2i.o(-1, -2));
            this.S1.put(ny4Var.b, l9Var);
        }
        c(arrayList);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 4), this.K0);
        this.V1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        ArrayList arrayList = this.T1;
        if (arrayList == null) {
            return null;
        }
        return rf6.a0(null, null, 2131750298, Integer.valueOf(arrayList.size()));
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
            ny4 ny4Var = (ny4) obj;
            fxc fxcVar = ny4Var.f;
            if (fxcVar != null) {
                i = fxcVar.next_round_at;
            } else {
                i = 0;
            }
            l9 l9Var = (l9) this.S1.get(ny4Var.b);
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
        ry4.c(this.a).f.remove(this);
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
            int v0 = ave.v0(null, ave.U6, false);
            if (v0 != this.W1) {
                this.W1 = v0;
                o0(v0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
