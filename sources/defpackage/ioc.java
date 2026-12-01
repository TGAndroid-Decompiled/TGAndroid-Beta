package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class ioc implements yof {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public ioc() {
        this.a = -1L;
        this.f = new hoc(this);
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
            ((goc) obj).b();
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
            goc gocVar = (goc) obj;
            long j = this.a;
            if (j >= 0) {
                gocVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) gocVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((koc) this.e) != null) {
                gocVar.d((hoc) this.f);
            }
            View view2 = (View) gocVar.a.get();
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
        bqf bqfVar = (bqf) this.f;
        dn2 dn2Var = new dn2((byte) 21, false);
        nxd nxdVar = new nxd((byte) 10);
        nxdVar.b = Long.valueOf(j & Long.MAX_VALUE);
        nxdVar.c = (vff) this.d;
        nxdVar.d = Boolean.valueOf(z);
        dn2Var.b = new jef(nxdVar);
        fxe.l.getClass();
        Bitmap bitmap = ((it5) this.e).a;
        x1f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        qob qobVar = new qob((byte) 21, false);
        qobVar.b = wdf.BITMAP;
        qobVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        dn2Var.c = new zdf(qobVar);
        dn2Var.d = ((fxe) this.c).e.a();
        if (bqfVar != null) {
            ArrayList arrayList = bqfVar.d;
            wjd wjdVar = mkd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            waf.a(length, array);
            dn2Var.f = mkd.m(length, array);
            ArrayList arrayList2 = bqfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    zpf zpfVar = (zpf) obj;
                    e4d e4dVar = new e4d((byte) 20, false);
                    e4dVar.b = Integer.valueOf(zpfVar.c & Integer.MAX_VALUE);
                    e4dVar.c = Integer.valueOf(zpfVar.d & Integer.MAX_VALUE);
                    e4dVar.d = Integer.valueOf(zpfVar.e & Integer.MAX_VALUE);
                    e4dVar.e = Integer.valueOf(zpfVar.f & Integer.MAX_VALUE);
                    tmf tmfVar = new tmf(e4dVar);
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
                    objArr[i] = tmfVar;
                    i = i3;
                }
                dn2Var.e = mkd.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = eff.TYPE_THIN;
        obj2.f = new rlf(dn2Var);
        return new px((df4) obj2, 0);
    }

    public ioc(fxe fxeVar, long j, vff vffVar, boolean z, it5 it5Var, bqf bqfVar) {
        this.c = fxeVar;
        this.a = j;
        this.d = vffVar;
        this.b = z;
        this.e = it5Var;
        this.f = bqfVar;
    }
}
