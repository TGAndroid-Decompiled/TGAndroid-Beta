package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class anc implements vnf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public anc() {
        this.a = -1L;
        this.f = new zmc(this);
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
            ((ymc) obj).b();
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
            ymc ymcVar = (ymc) obj;
            long j = this.a;
            if (j >= 0) {
                ymcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) ymcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((cnc) this.e) != null) {
                ymcVar.d((zmc) this.f);
            }
            View view2 = (View) ymcVar.a.get();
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
        yof yofVar = (yof) this.f;
        km2 km2Var = new km2((byte) 21, false);
        jwd jwdVar = new jwd((byte) 10);
        jwdVar.b = Long.valueOf(j & Long.MAX_VALUE);
        jwdVar.c = (sef) this.d;
        jwdVar.d = Boolean.valueOf(z);
        km2Var.b = new gdf(jwdVar);
        cwe.l.getClass();
        Bitmap bitmap = ((ms5) this.e).a;
        r0f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        ylc ylcVar = new ylc((byte) 19, false);
        ylcVar.b = tcf.BITMAP;
        ylcVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        km2Var.c = new wcf(ylcVar);
        km2Var.d = ((cwe) this.c).e.a();
        if (yofVar != null) {
            ArrayList arrayList = yofVar.d;
            sid sidVar = ijd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            s9f.a(length, array);
            km2Var.f = ijd.m(length, array);
            ArrayList arrayList2 = yofVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    wof wofVar = (wof) obj;
                    a3d a3dVar = new a3d((byte) 20, false);
                    a3dVar.b = Integer.valueOf(wofVar.c & Integer.MAX_VALUE);
                    a3dVar.c = Integer.valueOf(wofVar.d & Integer.MAX_VALUE);
                    a3dVar.d = Integer.valueOf(wofVar.e & Integer.MAX_VALUE);
                    a3dVar.e = Integer.valueOf(wofVar.f & Integer.MAX_VALUE);
                    qlf qlfVar = new qlf(a3dVar);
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
                    objArr[i] = qlfVar;
                    i = i3;
                }
                km2Var.e = ijd.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = bef.TYPE_THIN;
        obj2.f = new okf(km2Var);
        return new qx((ie4) obj2, 0);
    }

    public anc(cwe cweVar, long j, sef sefVar, boolean z, ms5 ms5Var, yof yofVar) {
        this.c = cweVar;
        this.a = j;
        this.d = sefVar;
        this.b = z;
        this.e = ms5Var;
        this.f = yofVar;
    }
}
