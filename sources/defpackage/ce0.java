package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class ce0 extends oo9 {
    public final ArrayList i3;
    public final int j3;
    public int k3;
    public final jt l3;
    public be0 m3;
    public final ge0 n3;

    public ce0(ge0 ge0Var, Activity activity) {
        super(activity, null);
        this.n3 = ge0Var;
        this.i3 = new ArrayList();
        this.j3 = 200;
        this.k3 = -1;
        xh6 xh6Var = new xh6();
        xh6Var.i1(0);
        setLayoutManager(xh6Var);
        for (int i = 0; i < 7; i++) {
            ?? obj = new Object();
            int i2 = this.j3;
            this.j3 = i2 + 1;
            obj.a = i2;
            int[] iArr = ge0.i0[i];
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
            int[] iArr2 = ge0.j0[i3];
            obj2.c = iArr2[0];
            obj2.d = iArr2[1];
            obj2.e = 0;
            obj2.f = 0;
            obj2.b = true;
            this.i3.add(obj2);
        }
        setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        setClipToPadding(false);
        this.j1 = true;
        setOnItemClickListener(new t(this, (byte) 7));
        jt jtVar = new jt(this, (byte) 1);
        this.l3 = jtVar;
        setAdapter(jtVar);
        setOverScrollMode(1);
    }

    public final void I1(be0 be0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i3;
            if (i < arrayList.size()) {
                if (((be0) arrayList.get(i)).equals(be0Var)) {
                    this.k3 = ((be0) arrayList.get(i)).a;
                    break;
                }
                i++;
            } else {
                this.m3 = be0Var;
                this.k3 = 1;
                break;
            }
        }
        this.l3.f();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.l3.b();
        ge0 ge0Var = this.n3;
        ge0Var.S = size;
        if (size < an.M(39.0f)) {
            ge0Var.S = an.M(39.0f);
        } else if (ge0Var.S > an.M(150.0f)) {
            ge0Var.S = an.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}
