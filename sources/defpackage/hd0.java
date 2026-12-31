package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class hd0 extends rb9 {
    public final ArrayList i3;
    public final int j3;
    public int k3;
    public final xs l3;
    public gd0 m3;
    public final ld0 n3;

    public hd0(ld0 ld0Var, Activity activity) {
        super(activity, null);
        this.n3 = ld0Var;
        this.i3 = new ArrayList();
        this.j3 = 200;
        this.k3 = -1;
        l86 l86Var = new l86();
        l86Var.i1(0);
        setLayoutManager(l86Var);
        for (int i = 0; i < 7; i++) {
            ?? obj = new Object();
            int i2 = this.j3;
            this.j3 = i2 + 1;
            obj.a = i2;
            int[] iArr = ld0.i0[i];
            obj.c = iArr[0];
            obj.d = iArr[1];
            obj.e = iArr[2];
            obj.f = iArr[3];
            this.i3.add(obj);
        }
        for (int i3 = 0; i3 < 30; i3++) {
            ?? obj2 = new Object();
            int i4 = this.j3;
            this.j3 = i4 + 1;
            obj2.a = i4;
            int[] iArr2 = ld0.j0[i3];
            obj2.c = iArr2[0];
            obj2.d = iArr2[1];
            obj2.e = 0;
            obj2.f = 0;
            obj2.b = true;
            this.i3.add(obj2);
        }
        setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        setClipToPadding(false);
        this.j1 = true;
        setOnItemClickListener(new t(this, (byte) 7));
        xs xsVar = new xs(this, (byte) 2);
        this.l3 = xsVar;
        setAdapter(xsVar);
        setOverScrollMode(1);
    }

    public final void I1(gd0 gd0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i3;
            if (i < arrayList.size()) {
                if (((gd0) arrayList.get(i)).equals(gd0Var)) {
                    this.k3 = ((gd0) arrayList.get(i)).a;
                    break;
                }
                i++;
            } else {
                this.m3 = gd0Var;
                this.k3 = 1;
                break;
            }
        }
        this.l3.f();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.l3.b();
        ld0 ld0Var = this.n3;
        ld0Var.S = size;
        if (size < pm.M(39.0f)) {
            ld0Var.S = pm.M(39.0f);
        } else if (ld0Var.S > pm.M(150.0f)) {
            ld0Var.S = pm.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}
