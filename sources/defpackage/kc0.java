package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class kc0 extends u99 {
    public final ArrayList f3;
    public final int g3;
    public int h3;
    public final js i3;
    public jc0 j3;
    public final oc0 k3;

    public kc0(oc0 oc0Var, Activity activity) {
        super(activity, null);
        this.k3 = oc0Var;
        this.f3 = new ArrayList();
        this.g3 = 200;
        this.h3 = -1;
        v66 v66Var = new v66();
        v66Var.i1(0);
        setLayoutManager(v66Var);
        for (int i = 0; i < 7; i++) {
            ?? obj = new Object();
            int i2 = this.g3;
            this.g3 = i2 + 1;
            obj.a = i2;
            int[] iArr = oc0.d0[i];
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
            int[] iArr2 = oc0.e0[i3];
            obj2.c = iArr2[0];
            obj2.d = iArr2[1];
            obj2.e = 0;
            obj2.f = 0;
            obj2.b = true;
            this.f3.add(obj2);
        }
        setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, (byte) 7));
        js jsVar = new js(this, (byte) 1);
        this.i3 = jsVar;
        setAdapter(jsVar);
        setOverScrollMode(1);
    }

    public final void B1(jc0 jc0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3;
            if (i < arrayList.size()) {
                if (((jc0) arrayList.get(i)).equals(jc0Var)) {
                    this.h3 = ((jc0) arrayList.get(i)).a;
                    break;
                }
                i++;
            } else {
                this.j3 = jc0Var;
                this.h3 = 1;
                break;
            }
        }
        this.i3.f();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.i3.b();
        oc0 oc0Var = this.k3;
        oc0Var.Q = size;
        if (size < hm.L(39.0f)) {
            oc0Var.Q = hm.L(39.0f);
        } else if (oc0Var.Q > hm.L(150.0f)) {
            oc0Var.Q = hm.L(48.0f);
        }
        super.onMeasure(i, i2);
    }
}
