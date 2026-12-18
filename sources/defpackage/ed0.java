package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
public final class ed0 extends bn9 {
    public final ArrayList j3;
    public final int k3;
    public int l3;
    public final ks m3;
    public dd0 n3;
    public final id0 o3;

    public ed0(id0 id0Var, Activity activity) {
        super(activity, null);
        this.o3 = id0Var;
        this.j3 = new ArrayList();
        this.k3 = 200;
        this.l3 = -1;
        ug6 ug6Var = new ug6();
        ug6Var.i1(0);
        setLayoutManager(ug6Var);
        for (int i = 0; i < 7; i++) {
            ?? obj = new Object();
            int i2 = this.k3;
            this.k3 = i2 + 1;
            obj.a = i2;
            int[] iArr = id0.i0[i];
            obj.c = iArr[0];
            obj.d = iArr[1];
            obj.e = iArr[2];
            obj.f = iArr[3];
            this.j3.add(obj);
        }
        for (int i3 = 0; i3 < 30; i3++) {
            ?? obj2 = new Object();
            int i4 = this.k3;
            this.k3 = i4 + 1;
            obj2.a = i4;
            int[] iArr2 = id0.j0[i3];
            obj2.c = iArr2[0];
            obj2.d = iArr2[1];
            obj2.e = 0;
            obj2.f = 0;
            obj2.b = true;
            this.j3.add(obj2);
        }
        setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        setClipToPadding(false);
        this.j1 = true;
        setOnItemClickListener(new t(this, (byte) 6));
        ks ksVar = new ks(this, (byte) 1);
        this.m3 = ksVar;
        setAdapter(ksVar);
        setOverScrollMode(1);
    }

    public final void G1(dd0 dd0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j3;
            if (i < arrayList.size()) {
                if (((dd0) arrayList.get(i)).equals(dd0Var)) {
                    this.l3 = ((dd0) arrayList.get(i)).a;
                    break;
                }
                i++;
            } else {
                this.n3 = dd0Var;
                this.l3 = 1;
                break;
            }
        }
        this.m3.f();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.m3.b();
        id0 id0Var = this.o3;
        id0Var.S = size;
        if (size < cm.M(39.0f)) {
            id0Var.S = cm.M(39.0f);
        } else if (id0Var.S > cm.M(150.0f)) {
            id0Var.S = cm.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}
