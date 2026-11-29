package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class dmc implements pmf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public dmc() {
        this.a = -1L;
        this.f = new cmc(this);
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
            ((bmc) obj).b();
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
            bmc bmcVar = (bmc) obj;
            long j = this.a;
            if (j >= 0) {
                bmcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) bmcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((fmc) this.e) != null) {
                bmcVar.d((cmc) this.f);
            }
            View view2 = (View) bmcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override
    public final ry zza() {
        long j = this.a;
        boolean z = this.b;
        snf snfVar = (snf) this.f;
        hn2 hn2Var = new hn2((byte) 22, false);
        dvd dvdVar = new dvd((byte) 10);
        dvdVar.b = Long.valueOf(j & Long.MAX_VALUE);
        dvdVar.c = (mdf) this.d;
        dvdVar.d = Boolean.valueOf(z);
        hn2Var.b = new acf(dvdVar);
        vue.l.getClass();
        Bitmap bitmap = ((es5) this.e).a;
        hze.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        nmb nmbVar = new nmb((byte) 21, false);
        nmbVar.b = mbf.BITMAP;
        nmbVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        hn2Var.c = new pbf(nmbVar);
        hn2Var.d = ((vue) this.c).e.a();
        if (snfVar != null) {
            ArrayList arrayList = snfVar.d;
            mhd mhdVar = cid.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            l8f.a(length, array);
            hn2Var.f = cid.m(length, array);
            ArrayList arrayList2 = snfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    qnf qnfVar = (qnf) obj;
                    t1d t1dVar = new t1d((byte) 20, false);
                    t1dVar.b = Integer.valueOf(qnfVar.c & Integer.MAX_VALUE);
                    t1dVar.c = Integer.valueOf(qnfVar.d & Integer.MAX_VALUE);
                    t1dVar.d = Integer.valueOf(qnfVar.e & Integer.MAX_VALUE);
                    t1dVar.e = Integer.valueOf(qnfVar.f & Integer.MAX_VALUE);
                    kkf kkfVar = new kkf(t1dVar);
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
                    objArr[i] = kkfVar;
                    i = i3;
                }
                hn2Var.e = cid.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = vcf.TYPE_THIN;
        obj2.f = new ijf(hn2Var);
        return new ry((q0c) obj2, 0);
    }

    public dmc(vue vueVar, long j, mdf mdfVar, boolean z, es5 es5Var, snf snfVar) {
        this.c = vueVar;
        this.a = j;
        this.d = mdfVar;
        this.b = z;
        this.e = es5Var;
        this.f = snfVar;
    }
}
