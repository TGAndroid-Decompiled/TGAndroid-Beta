package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class dpc implements ypf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public dpc() {
        this.a = -1L;
        this.f = new cpc(this);
        this.c = new ArrayList();
    }

    public final void a() {
        if (!this.b) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bpc) obj).b();
        }
        this.b = false;
    }

    public final void b() {
        View view;
        if (this.b) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bpc bpcVar = (bpc) obj;
            long j = this.a;
            if (j >= 0) {
                bpcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) bpcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((fpc) this.e) != null) {
                bpcVar.d((cpc) this.f);
            }
            View view2 = (View) bpcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override
    public final dy zza() {
        long j = this.a;
        boolean z = this.b;
        brf brfVar = (brf) this.f;
        rn2 rn2Var = new rn2((byte) 21, false);
        nyd nydVar = new nyd((byte) 10);
        nydVar.b = Long.valueOf(j & Long.MAX_VALUE);
        nydVar.c = (vgf) this.d;
        nydVar.d = Boolean.valueOf(z);
        rn2Var.b = new jff(nydVar);
        dye.x.getClass();
        Bitmap bitmap = ((du5) this.e).a;
        v2f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        qib qibVar = new qib((byte) 23, false);
        qibVar.b = wef.BITMAP;
        qibVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        rn2Var.c = new zef(qibVar);
        rn2Var.d = ((dye) this.c).e.a();
        if (brfVar != null) {
            ArrayList arrayList = brfVar.d;
            wkd wkdVar = mld.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            wbf.a(length, array);
            rn2Var.f = mld.m(length, array);
            ArrayList arrayList2 = brfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    zqf zqfVar = (zqf) obj;
                    d5d d5dVar = new d5d((byte) 20, false);
                    d5dVar.b = Integer.valueOf(zqfVar.c & Integer.MAX_VALUE);
                    d5dVar.c = Integer.valueOf(zqfVar.d & Integer.MAX_VALUE);
                    d5dVar.d = Integer.valueOf(zqfVar.e & Integer.MAX_VALUE);
                    d5dVar.e = Integer.valueOf(zqfVar.f & Integer.MAX_VALUE);
                    tnf tnfVar = new tnf(d5dVar);
                    int i3 = i + 1;
                    int length2 = objArr.length;
                    if (length2 < i3) {
                        int i4 = length2 + (length2 >> 1) + 1;
                        if (i4 < i3) {
                            i4 = Integer.highestOneBit(i) << 1;
                        }
                        if (i4 < 0) {
                            i4 = Integer.MAX_VALUE;
                        }
                        objArr = Arrays.copyOf(objArr, i4);
                    }
                    objArr[i] = tnfVar;
                    i = i3;
                }
                rn2Var.e = mld.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = egf.TYPE_THIN;
        obj2.f = new rmf(rn2Var);
        return new dy((zf4) obj2, 0);
    }

    public dpc(dye dyeVar, long j, vgf vgfVar, boolean z, du5 du5Var, brf brfVar) {
        this.c = dyeVar;
        this.a = j;
        this.d = vgfVar;
        this.b = z;
        this.e = du5Var;
        this.f = brfVar;
    }
}
