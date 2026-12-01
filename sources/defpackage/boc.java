package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class boc implements uof {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public boc() {
        this.a = -1L;
        this.f = new aoc(this);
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
            ((znc) obj).b();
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
            znc zncVar = (znc) obj;
            long j = this.a;
            if (j >= 0) {
                zncVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) zncVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((doc) this.e) != null) {
                zncVar.d((aoc) this.f);
            }
            View view2 = (View) zncVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override
    public final px zza() {
        long j = this.a;
        boolean z = this.b;
        xpf xpfVar = (xpf) this.f;
        dn2 dn2Var = new dn2((byte) 21, false);
        jxd jxdVar = new jxd((byte) 10);
        jxdVar.b = Long.valueOf(j & Long.MAX_VALUE);
        jxdVar.c = (rff) this.d;
        jxdVar.d = Boolean.valueOf(z);
        dn2Var.b = new fef(jxdVar);
        bxe.l.getClass();
        Bitmap bitmap = ((it5) this.e).a;
        t1f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        mob mobVar = new mob((byte) 21, false);
        mobVar.b = sdf.BITMAP;
        mobVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        dn2Var.c = new vdf(mobVar);
        dn2Var.d = ((bxe) this.c).e.a();
        if (xpfVar != null) {
            ArrayList arrayList = xpfVar.d;
            sjd sjdVar = ikd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            saf.a(length, array);
            dn2Var.f = ikd.m(length, array);
            ArrayList arrayList2 = xpfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    vpf vpfVar = (vpf) obj;
                    a4d a4dVar = new a4d((byte) 20, false);
                    a4dVar.b = Integer.valueOf(vpfVar.c & Integer.MAX_VALUE);
                    a4dVar.c = Integer.valueOf(vpfVar.d & Integer.MAX_VALUE);
                    a4dVar.d = Integer.valueOf(vpfVar.e & Integer.MAX_VALUE);
                    a4dVar.e = Integer.valueOf(vpfVar.f & Integer.MAX_VALUE);
                    pmf pmfVar = new pmf(a4dVar);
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
                    objArr[i] = pmfVar;
                    i = i3;
                }
                dn2Var.e = ikd.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = aff.TYPE_THIN;
        obj2.f = new nlf(dn2Var);
        return new px((df4) obj2, 0);
    }

    public boc(bxe bxeVar, long j, rff rffVar, boolean z, it5 it5Var, xpf xpfVar) {
        this.c = bxeVar;
        this.a = j;
        this.d = rffVar;
        this.b = z;
        this.e = it5Var;
        this.f = xpfVar;
    }
}
