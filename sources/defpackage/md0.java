package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class md0 extends kf9 {
    public final ArrayList i3;
    public final int j3;
    public int k3;
    public final vs l3;
    public ld0 m3;
    public final qd0 n3;

    public md0(qd0 qd0Var, Activity activity) {
        super(activity, null);
        this.n3 = qd0Var;
        this.i3 = new ArrayList();
        this.j3 = 200;
        this.k3 = -1;
        tb6 tb6Var = new tb6();
        tb6Var.i1(0);
        setLayoutManager(tb6Var);
        for (int i = 0; i < 7; i++) {
            ?? obj = new Object();
            int i2 = this.j3;
            this.j3 = i2 + 1;
            obj.a = i2;
            int[] iArr = qd0.i0[i];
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
            int[] iArr2 = qd0.j0[i3];
            obj2.c = iArr2[0];
            obj2.d = iArr2[1];
            obj2.e = 0;
            obj2.f = 0;
            obj2.b = true;
            this.i3.add(obj2);
        }
        setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        setClipToPadding(false);
        this.j1 = true;
        setOnItemClickListener(new t(this, (byte) 7));
        vs vsVar = new vs(this, (byte) 1);
        this.l3 = vsVar;
        setAdapter(vsVar);
        setOverScrollMode(1);
    }

    public final void I1(ld0 ld0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i3;
            if (i < arrayList.size()) {
                if (((ld0) arrayList.get(i)).equals(ld0Var)) {
                    this.k3 = ((ld0) arrayList.get(i)).a;
                    break;
                }
                i++;
            } else {
                this.m3 = ld0Var;
                this.k3 = 1;
                break;
            }
        }
        this.l3.f();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.l3.b();
        qd0 qd0Var = this.n3;
        qd0Var.S = size;
        if (size < nm.M(39.0f)) {
            qd0Var.S = nm.M(39.0f);
        } else if (qd0Var.S > nm.M(150.0f)) {
            qd0Var.S = nm.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}
