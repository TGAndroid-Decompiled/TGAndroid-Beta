package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class asf implements vri {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public asf() {
        this.a = -1L;
        this.f = new zrf(this);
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
            ((yrf) obj).b();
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
            yrf yrfVar = (yrf) obj;
            long j = this.a;
            if (j >= 0) {
                yrfVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) yrfVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((csf) this.e) != null) {
                yrfVar.d((zrf) this.f);
            }
            View view2 = (View) yrfVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override
    public final yy zza() {
        long j = this.a;
        boolean z = this.b;
        ysi ysiVar = (ysi) this.f;
        hm2 hm2Var = new hm2((byte) 26, false);
        qqf qqfVar = new qqf((byte) 25);
        qqfVar.b = Long.valueOf(j & Long.MAX_VALUE);
        qqfVar.c = (uii) this.d;
        qqfVar.d = Boolean.valueOf(z);
        hm2Var.b = new ihi(qqfVar);
        e0i.x.getClass();
        Bitmap bitmap = ((rt5) this.e).a;
        z6i.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        ?? obj = new Object();
        obj.a = ugi.BITMAP;
        obj.b = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        hm2Var.c = new xgi(obj);
        hm2Var.d = ((e0i) this.c).e.a();
        if (ysiVar != null) {
            ArrayList arrayList = ysiVar.d;
            cng cngVar = sng.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            ngi.a(length, array);
            hm2Var.f = sng.m(length, array);
            ArrayList arrayList2 = ysiVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    wsi wsiVar = (wsi) obj2;
                    sca scaVar = new sca((byte) 25, false);
                    scaVar.b = Integer.valueOf(wsiVar.c & Integer.MAX_VALUE);
                    scaVar.c = Integer.valueOf(wsiVar.d & Integer.MAX_VALUE);
                    scaVar.d = Integer.valueOf(wsiVar.e & Integer.MAX_VALUE);
                    scaVar.e = Integer.valueOf(wsiVar.f & Integer.MAX_VALUE);
                    qpi qpiVar = new qpi(scaVar);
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
                    objArr[i] = qpiVar;
                    i = i3;
                }
                hm2Var.e = sng.m(i, objArr);
            }
        }
        o4f o4fVar = new o4f((byte) 4);
        o4fVar.d = dii.TYPE_THIN;
        o4fVar.g = new ooi(hm2Var);
        return new yy(o4fVar, 0);
    }

    public asf(e0i e0iVar, long j, uii uiiVar, boolean z, rt5 rt5Var, ysi ysiVar) {
        this.c = e0iVar;
        this.a = j;
        this.d = uiiVar;
        this.b = z;
        this.e = rt5Var;
        this.f = ysiVar;
    }
}
