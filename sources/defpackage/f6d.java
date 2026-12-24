package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class f6d implements c7g {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public f6d() {
        this.a = -1L;
        this.f = new e6d(this);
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
            ((d6d) obj).b();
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
            d6d d6dVar = (d6d) obj;
            long j = this.a;
            if (j >= 0) {
                d6dVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) d6dVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((h6d) this.e) != null) {
                d6dVar.d((e6d) this.f);
            }
            View view2 = (View) d6dVar.a.get();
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
        f8g f8gVar = (f8g) this.f;
        rq2 rq2Var = new rq2((byte) 23, false);
        g5e g5eVar = new g5e((byte) 16);
        g5eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        g5eVar.c = (ayf) this.d;
        g5eVar.d = Boolean.valueOf(z);
        rq2Var.b = new owf(g5eVar);
        jff.x.getClass();
        Bitmap bitmap = ((x26) this.e).a;
        zkf.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        s8b s8bVar = new s8b((byte) 26, false);
        s8bVar.b = awf.BITMAP;
        s8bVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        rq2Var.c = new dwf(s8bVar);
        rq2Var.d = ((jff) this.c).e.a();
        if (f8gVar != null) {
            ArrayList arrayList = f8gVar.d;
            e2e e2eVar = u2e.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            utf.a(length, array);
            rq2Var.f = u2e.m(length, array);
            ArrayList arrayList2 = f8gVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    d8g d8gVar = (d8g) obj;
                    qra qraVar = new qra((byte) 22, false);
                    qraVar.b = Integer.valueOf(d8gVar.c & Integer.MAX_VALUE);
                    qraVar.c = Integer.valueOf(d8gVar.d & Integer.MAX_VALUE);
                    qraVar.d = Integer.valueOf(d8gVar.e & Integer.MAX_VALUE);
                    qraVar.e = Integer.valueOf(d8gVar.f & Integer.MAX_VALUE);
                    x4g x4gVar = new x4g(qraVar);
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
                    objArr[i] = x4gVar;
                    i = i3;
                }
                rq2Var.e = u2e.m(i, objArr);
            }
        }
        oic oicVar = new oic((byte) 4);
        oicVar.d = jxf.TYPE_THIN;
        oicVar.g = new v3g(rq2Var);
        return new tz(oicVar, 0);
    }

    public f6d(jff jffVar, long j, ayf ayfVar, boolean z, x26 x26Var, f8g f8gVar) {
        this.c = jffVar;
        this.a = j;
        this.d = ayfVar;
        this.b = z;
        this.e = x26Var;
        this.f = f8gVar;
    }
}
