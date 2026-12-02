package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class hc0 extends mc9 {
    public final ArrayList f3;
    public final int g3;
    public int h3;
    public final vr i3;
    public gc0 j3;
    public final lc0 k3;

    public hc0(lc0 lc0Var, Activity activity) {
        super(activity, null);
        this.k3 = lc0Var;
        this.f3 = new ArrayList();
        this.g3 = 200;
        this.h3 = -1;
        v86 v86Var = new v86();
        v86Var.i1(0);
        setLayoutManager(v86Var);
        for (int i = 0; i < 7; i++) {
            ?? obj = new Object();
            int i2 = this.g3;
            this.g3 = i2 + 1;
            obj.a = i2;
            int[] iArr = lc0.d0[i];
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
            int[] iArr2 = lc0.e0[i3];
            obj2.c = iArr2[0];
            obj2.d = iArr2[1];
            obj2.e = 0;
            obj2.f = 0;
            obj2.b = true;
            this.f3.add(obj2);
        }
        setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, (byte) 6));
        vr vrVar = new vr(this, (byte) 1);
        this.i3 = vrVar;
        setAdapter(vrVar);
        setOverScrollMode(1);
    }

    public final void G1(gc0 gc0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3;
            if (i < arrayList.size()) {
                if (((gc0) arrayList.get(i)).equals(gc0Var)) {
                    this.h3 = ((gc0) arrayList.get(i)).a;
                    break;
                }
                i++;
            } else {
                this.j3 = gc0Var;
                this.h3 = 1;
                break;
            }
        }
        this.i3.f();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.i3.b();
        lc0 lc0Var = this.k3;
        lc0Var.Q = size;
        if (size < ol.M(39.0f)) {
            lc0Var.Q = ol.M(39.0f);
        } else if (lc0Var.Q > ol.M(150.0f)) {
            lc0Var.Q = ol.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}
