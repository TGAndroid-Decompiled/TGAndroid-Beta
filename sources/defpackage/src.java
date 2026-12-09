package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class src implements lsf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public src() {
        this.a = -1L;
        this.f = new rrc(this);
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
            ((qrc) obj).b();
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
            qrc qrcVar = (qrc) obj;
            long j = this.a;
            if (j >= 0) {
                qrcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) qrcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((urc) this.e) != null) {
                qrcVar.d((rrc) this.f);
            }
            View view2 = (View) qrcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override
    public final oy zza() {
        long j = this.a;
        boolean z = this.b;
        otf otfVar = (otf) this.f;
        ao2 ao2Var = new ao2((byte) 21, false);
        z0e z0eVar = new z0e((byte) 10);
        z0eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        z0eVar.c = (ijf) this.d;
        z0eVar.d = Boolean.valueOf(z);
        ao2Var.b = new xhf(z0eVar);
        r0f.x.getClass();
        Bitmap bitmap = ((wv5) this.e).a;
        o5f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        vec vecVar = new vec((byte) 21, false);
        vecVar.b = jhf.BITMAP;
        vecVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        ao2Var.c = new mhf(vecVar);
        ao2Var.d = ((r0f) this.c).e.a();
        if (otfVar != null) {
            ArrayList arrayList = otfVar.d;
            jnd jndVar = znd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            oef.a(length, array);
            ao2Var.f = znd.m(length, array);
            ArrayList arrayList2 = otfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    mtf mtfVar = (mtf) obj;
                    uga ugaVar = new uga((byte) 21, false);
                    ugaVar.b = Integer.valueOf(mtfVar.c & Integer.MAX_VALUE);
                    ugaVar.c = Integer.valueOf(mtfVar.d & Integer.MAX_VALUE);
                    ugaVar.d = Integer.valueOf(mtfVar.e & Integer.MAX_VALUE);
                    ugaVar.e = Integer.valueOf(mtfVar.f & Integer.MAX_VALUE);
                    gqf gqfVar = new gqf(ugaVar);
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
                    objArr[i] = gqfVar;
                    i = i3;
                }
                ao2Var.e = znd.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = rif.TYPE_THIN;
        obj2.f = new epf(ao2Var);
        return new oy((rg4) obj2, 0);
    }

    public src(r0f r0fVar, long j, ijf ijfVar, boolean z, wv5 wv5Var, otf otfVar) {
        this.c = r0fVar;
        this.a = j;
        this.d = ijfVar;
        this.b = z;
        this.e = wv5Var;
        this.f = otfVar;
    }
}
