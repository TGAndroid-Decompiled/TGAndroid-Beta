package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class slc implements dmf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public slc() {
        this.a = -1L;
        this.f = new rlc(this);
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
            ((qlc) obj).b();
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
            qlc qlcVar = (qlc) obj;
            long j = this.a;
            if (j >= 0) {
                qlcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) qlcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((ulc) this.e) != null) {
                qlcVar.d((rlc) this.f);
            }
            View view2 = (View) qlcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override
    public final qx zza() {
        long j = this.a;
        boolean z = this.b;
        gnf gnfVar = (gnf) this.f;
        jm2 jm2Var = new jm2((byte) 21, false);
        ewd ewdVar = new ewd((byte) 9);
        ewdVar.b = Long.valueOf(j & Long.MAX_VALUE);
        ewdVar.c = (adf) this.d;
        ewdVar.d = Boolean.valueOf(z);
        jm2Var.b = new obf(ewdVar);
        jue.l.getClass();
        Bitmap bitmap = ((ir5) this.e).a;
        vye.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        qkc qkcVar = new qkc((byte) 19, false);
        qkcVar.b = abf.BITMAP;
        qkcVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        jm2Var.c = new dbf(qkcVar);
        jm2Var.d = ((jue) this.c).e.a();
        if (gnfVar != null) {
            ArrayList arrayList = gnfVar.d;
            ahd ahdVar = qhd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            z7f.a(length, array);
            jm2Var.f = qhd.m(length, array);
            ArrayList arrayList2 = gnfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    enf enfVar = (enf) obj;
                    i1d i1dVar = new i1d((byte) 20, false);
                    i1dVar.b = Integer.valueOf(enfVar.c & Integer.MAX_VALUE);
                    i1dVar.c = Integer.valueOf(enfVar.d & Integer.MAX_VALUE);
                    i1dVar.d = Integer.valueOf(enfVar.e & Integer.MAX_VALUE);
                    i1dVar.e = Integer.valueOf(enfVar.f & Integer.MAX_VALUE);
                    yjf yjfVar = new yjf(i1dVar);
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
                    objArr[i] = yjfVar;
                    i = i3;
                }
                jm2Var.e = qhd.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = jcf.TYPE_THIN;
        obj2.f = new wif(jm2Var);
        return new qx((f0c) obj2, 0);
    }

    public slc(jue jueVar, long j, adf adfVar, boolean z, ir5 ir5Var, gnf gnfVar) {
        this.c = jueVar;
        this.a = j;
        this.d = adfVar;
        this.b = z;
        this.e = ir5Var;
        this.f = gnfVar;
    }
}
