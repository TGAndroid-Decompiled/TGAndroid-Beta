package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class v3d implements q4g {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public v3d() {
        this.a = -1L;
        this.f = new u3d(this);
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
            ((t3d) obj).b();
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
            t3d t3dVar = (t3d) obj;
            long j = this.a;
            if (j >= 0) {
                t3dVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) t3dVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((x3d) this.e) != null) {
                t3dVar.d((u3d) this.f);
            }
            View view2 = (View) t3dVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override
    public final ty zza() {
        long j = this.a;
        boolean z = this.b;
        t5g t5gVar = (t5g) this.f;
        pp2 pp2Var = new pp2((byte) 23, false);
        r2e r2eVar = new r2e((byte) 16);
        r2eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        r2eVar.c = (nvf) this.d;
        r2eVar.d = Boolean.valueOf(z);
        pp2Var.b = new buf(r2eVar);
        wcf.x.getClass();
        Bitmap bitmap = ((q16) this.e).a;
        mif.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        iga igaVar = new iga((byte) 29, false);
        igaVar.b = ntf.BITMAP;
        igaVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        pp2Var.c = new qtf(igaVar);
        pp2Var.d = ((wcf) this.c).e.a();
        if (t5gVar != null) {
            ArrayList arrayList = t5gVar.d;
            qzd qzdVar = g0e.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            hrf.a(length, array);
            pp2Var.f = g0e.m(length, array);
            ArrayList arrayList2 = t5gVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    r5g r5gVar = (r5g) obj;
                    zpa zpaVar = new zpa((byte) 22, false);
                    zpaVar.b = Integer.valueOf(r5gVar.c & Integer.MAX_VALUE);
                    zpaVar.c = Integer.valueOf(r5gVar.d & Integer.MAX_VALUE);
                    zpaVar.d = Integer.valueOf(r5gVar.e & Integer.MAX_VALUE);
                    zpaVar.e = Integer.valueOf(r5gVar.f & Integer.MAX_VALUE);
                    l2g l2gVar = new l2g(zpaVar);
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
                    objArr[i] = l2gVar;
                    i = i3;
                }
                pp2Var.e = g0e.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = wuf.TYPE_THIN;
        obj2.f = new j1g(pp2Var);
        return new ty((wk4) obj2, 0);
    }

    public v3d(wcf wcfVar, long j, nvf nvfVar, boolean z, q16 q16Var, t5g t5gVar) {
        this.c = wcfVar;
        this.a = j;
        this.d = nvfVar;
        this.b = z;
        this.e = q16Var;
        this.f = t5gVar;
    }
}
