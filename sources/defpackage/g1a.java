package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class g1a extends kgf {
    public final int T;
    public final int U;
    public final ArrayList V;
    public final ArrayList W;
    public final ArrayList X;
    public final ArrayList Y;
    public boolean Z;
    public boolean a0;
    public final ArrayList b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public int g0;
    public String h0;
    public final qb3 i0;
    public final jl3 j0;
    public final sk3 k0;

    public g1a(sk3 sk3Var, rb9 rb9Var, Activity activity, int i, int i2, jl3 jl3Var) {
        super(rb9Var, activity, i, 0, false, null, null);
        this.k0 = sk3Var;
        this.j0 = jl3Var;
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.b0 = new ArrayList();
        this.i0 = new qb3(this, (byte) 16);
        this.w = new z82(this, (byte) 20);
        this.T = i;
        this.U = i2;
        O(false);
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        y0a y0aVar = this.k0.m0;
        if (!this.c0 && !this.d0 && (arrayList = this.V) != null && arrayList.isEmpty() && (arrayList2 = this.W) != null && arrayList2.isEmpty() && (arrayList3 = this.Y) != null && arrayList3.isEmpty() && (arrayList4 = this.X) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        y0aVar.e(z2, z);
        if (TextUtils.isEmpty(this.h0)) {
            y0aVar.d.setText(rf6.M0(2131747767, null));
            y0aVar.e.setVisibility(0);
            y0aVar.e.setText(rf6.M0(2131747768, null));
            return;
        }
        y0aVar.d.setText(rf6.M0(2131747703, null));
        y0aVar.e.setVisibility(8);
    }

    public final void W(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g1a.W(boolean):void");
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        ArrayList arrayList2 = gg7.w1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-((qub) obj).id));
            if (O0 != null && gd2.V(O0) && gd2.t0(O0) && !gd2.r0(O0)) {
                arrayList.add(O0);
                if (arrayList.size() >= 100) {
                    break;
                }
            }
        }
        ArrayList arrayList3 = this.b0;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
    }
}
