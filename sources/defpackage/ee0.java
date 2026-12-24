package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class ee0 extends uo9 {
    public final ArrayList i3;
    public final int j3;
    public int k3;
    public final lt l3;
    public de0 m3;
    public final ie0 n3;

    public ee0(ie0 ie0Var, Activity activity) {
        super(activity, null);
        this.n3 = ie0Var;
        this.i3 = new ArrayList();
        this.j3 = 200;
        this.k3 = -1;
        di6 di6Var = new di6();
        di6Var.i1(0);
        setLayoutManager(di6Var);
        for (int i = 0; i < 7; i++) {
            ?? obj = new Object();
            int i2 = this.j3;
            this.j3 = i2 + 1;
            obj.a = i2;
            int[] iArr = ie0.i0[i];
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
            int[] iArr2 = ie0.j0[i3];
            obj2.c = iArr2[0];
            obj2.d = iArr2[1];
            obj2.e = 0;
            obj2.f = 0;
            obj2.b = true;
            this.i3.add(obj2);
        }
        setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        setClipToPadding(false);
        this.j1 = true;
        setOnItemClickListener(new t(this, (byte) 7));
        lt ltVar = new lt(this, (byte) 1);
        this.l3 = ltVar;
        setAdapter(ltVar);
        setOverScrollMode(1);
    }

    public final void H1(de0 de0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i3;
            if (i < arrayList.size()) {
                if (((de0) arrayList.get(i)).equals(de0Var)) {
                    this.k3 = ((de0) arrayList.get(i)).a;
                    break;
                }
                i++;
            } else {
                this.m3 = de0Var;
                this.k3 = 1;
                break;
            }
        }
        this.l3.f();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.l3.b();
        ie0 ie0Var = this.n3;
        ie0Var.S = size;
        if (size < cn.M(39.0f)) {
            ie0Var.S = cn.M(39.0f);
        } else if (ie0Var.S > cn.M(150.0f)) {
            ie0Var.S = cn.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}
