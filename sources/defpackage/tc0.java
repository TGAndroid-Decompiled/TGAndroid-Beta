package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class tc0 extends bi9 {
    public final ArrayList f3;
    public final int g3;
    public int h3;
    public final js i3;
    public sc0 j3;
    public final xc0 k3;

    public tc0(xc0 xc0Var, Activity activity) {
        super(activity, null);
        this.k3 = xc0Var;
        this.f3 = new ArrayList();
        this.g3 = 200;
        this.h3 = -1;
        cc6 cc6Var = new cc6();
        cc6Var.i1(0);
        setLayoutManager(cc6Var);
        for (int i = 0; i < 7; i++) {
            ?? obj = new Object();
            int i2 = this.g3;
            this.g3 = i2 + 1;
            obj.a = i2;
            int[] iArr = xc0.f0[i];
            obj.c = iArr[0];
            obj.d = iArr[1];
            obj.e = iArr[2];
            obj.f = iArr[3];
            this.f3.add(obj);
        }
        for (int i3 = 0; i3 < 30; i3++) {
            ?? obj2 = new Object();
            int i4 = this.g3;
            this.g3 = i4 + 1;
            obj2.a = i4;
            int[] iArr2 = xc0.g0[i3];
            obj2.c = iArr2[0];
            obj2.d = iArr2[1];
            obj2.e = 0;
            obj2.f = 0;
            obj2.b = true;
            this.f3.add(obj2);
        }
        setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, (byte) 6));
        js jsVar = new js(this, (byte) 1);
        this.i3 = jsVar;
        setAdapter(jsVar);
        setOverScrollMode(1);
    }

    public final void H1(sc0 sc0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3;
            if (i < arrayList.size()) {
                if (((sc0) arrayList.get(i)).equals(sc0Var)) {
                    this.h3 = ((sc0) arrayList.get(i)).a;
                    break;
                }
                i++;
            } else {
                this.j3 = sc0Var;
                this.h3 = 1;
                break;
            }
        }
        this.i3.f();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.i3.b();
        xc0 xc0Var = this.k3;
        xc0Var.P = size;
        if (size < bm.M(39.0f)) {
            xc0Var.P = bm.M(39.0f);
        } else if (xc0Var.P > bm.M(150.0f)) {
            xc0Var.P = bm.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}
