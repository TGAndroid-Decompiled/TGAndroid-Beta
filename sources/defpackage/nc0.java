package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class nc0 extends ce9 {
    public final ArrayList g3;
    public final int h3;
    public int i3;
    public final bs j3;
    public mc0 k3;
    public final rc0 l3;

    public nc0(rc0 rc0Var, Activity activity) {
        super(activity, null);
        this.l3 = rc0Var;
        this.g3 = new ArrayList();
        this.h3 = 200;
        this.i3 = -1;
        l96 l96Var = new l96();
        l96Var.i1(0);
        setLayoutManager(l96Var);
        for (int i = 0; i < 7; i++) {
            ?? obj = new Object();
            int i2 = this.h3;
            this.h3 = i2 + 1;
            obj.a = i2;
            int[] iArr = rc0.d0[i];
            obj.c = iArr[0];
            obj.d = iArr[1];
            obj.e = iArr[2];
            obj.f = iArr[3];
            this.g3.add(obj);
        }
        for (int i3 = 0; i3 < 30; i3++) {
            ?? obj2 = new Object();
            int i4 = this.h3;
            this.h3 = i4 + 1;
            obj2.a = i4;
            int[] iArr2 = rc0.e0[i3];
            obj2.c = iArr2[0];
            obj2.d = iArr2[1];
            obj2.e = 0;
            obj2.f = 0;
            obj2.b = true;
            this.g3.add(obj2);
        }
        setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, (byte) 6));
        bs bsVar = new bs(this, (byte) 1);
        this.j3 = bsVar;
        setAdapter(bsVar);
        setOverScrollMode(1);
    }

    public final void G1(mc0 mc0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g3;
            if (i < arrayList.size()) {
                if (((mc0) arrayList.get(i)).equals(mc0Var)) {
                    this.i3 = ((mc0) arrayList.get(i)).a;
                    break;
                }
                i++;
            } else {
                this.k3 = mc0Var;
                this.i3 = 1;
                break;
            }
        }
        this.j3.f();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.j3.b();
        rc0 rc0Var = this.l3;
        rc0Var.Q = size;
        if (size < ul.M(39.0f)) {
            rc0Var.Q = ul.M(39.0f);
        } else if (rc0Var.Q > ul.M(150.0f)) {
            rc0Var.Q = ul.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}
