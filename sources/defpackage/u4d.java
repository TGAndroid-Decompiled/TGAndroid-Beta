package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class u4d implements t5g {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public u4d() {
        this.a = -1L;
        this.f = new t4d(this);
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
            ((s4d) obj).b();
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
            s4d s4dVar = (s4d) obj;
            long j = this.a;
            if (j >= 0) {
                s4dVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) s4dVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((w4d) this.e) != null) {
                s4dVar.d((t4d) this.f);
            }
            View view2 = (View) s4dVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override
    public final tz zza() {
        long j = this.a;
        boolean z = this.b;
        w6g w6gVar = (w6g) this.f;
        pq2 pq2Var = new pq2((byte) 23, false);
        x3e x3eVar = new x3e((byte) 16);
        x3eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        x3eVar.c = (rwf) this.d;
        x3eVar.d = Boolean.valueOf(z);
        pq2Var.b = new fvf(x3eVar);
        aef.x.getClass();
        Bitmap bitmap = ((t26) this.e).a;
        rjf.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        t7b t7bVar = new t7b((byte) 26, false);
        t7bVar.b = ruf.BITMAP;
        t7bVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        pq2Var.c = new uuf(t7bVar);
        pq2Var.d = ((aef) this.c).e.a();
        if (w6gVar != null) {
            ArrayList arrayList = w6gVar.d;
            v0e v0eVar = l1e.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            msf.a(length, array);
            pq2Var.f = l1e.m(length, array);
            ArrayList arrayList2 = w6gVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    u6g u6gVar = (u6g) obj;
                    qqa qqaVar = new qqa((byte) 22, false);
                    qqaVar.b = Integer.valueOf(u6gVar.c & Integer.MAX_VALUE);
                    qqaVar.c = Integer.valueOf(u6gVar.d & Integer.MAX_VALUE);
                    qqaVar.d = Integer.valueOf(u6gVar.e & Integer.MAX_VALUE);
                    qqaVar.e = Integer.valueOf(u6gVar.f & Integer.MAX_VALUE);
                    o3g o3gVar = new o3g(qqaVar);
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
                    objArr[i] = o3gVar;
                    i = i3;
                }
                pq2Var.e = l1e.m(i, objArr);
            }
        }
        ehc ehcVar = new ehc((byte) 4);
        ehcVar.d = awf.TYPE_THIN;
        ehcVar.g = new m2g(pq2Var);
        return new tz(ehcVar, 0);
    }

    public u4d(aef aefVar, long j, rwf rwfVar, boolean z, t26 t26Var, w6g w6gVar) {
        this.c = aefVar;
        this.a = j;
        this.d = rwfVar;
        this.b = z;
        this.e = t26Var;
        this.f = w6gVar;
    }
}
