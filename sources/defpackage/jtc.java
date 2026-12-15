package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class jtc implements guf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public jtc() {
        this.a = -1L;
        this.f = new itc(this);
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
            ((htc) obj).b();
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
            htc htcVar = (htc) obj;
            long j = this.a;
            if (j >= 0) {
                htcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) htcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((ltc) this.e) != null) {
                htcVar.d((itc) this.f);
            }
            View view2 = (View) htcVar.a.get();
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
        jvf jvfVar = (jvf) this.f;
        mo2 mo2Var = new mo2((byte) 21, false);
        zxd zxdVar = new zxd((byte) 12);
        zxdVar.b = Long.valueOf(j & Long.MAX_VALUE);
        zxdVar.c = (clf) this.d;
        zxdVar.d = Boolean.valueOf(z);
        mo2Var.b = new rjf(zxdVar);
        l2f.x.getClass();
        Bitmap bitmap = ((sw5) this.e).a;
        j7f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        qgc qgcVar = new qgc((byte) 21, false);
        qgcVar.b = djf.BITMAP;
        qgcVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        mo2Var.c = new gjf(qgcVar);
        mo2Var.d = ((l2f) this.c).e.a();
        if (jvfVar != null) {
            ArrayList arrayList = jvfVar.d;
            epd epdVar = upd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            jgf.a(length, array);
            mo2Var.f = upd.m(length, array);
            ArrayList arrayList2 = jvfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    hvf hvfVar = (hvf) obj;
                    zha zhaVar = new zha((byte) 21, false);
                    zhaVar.b = Integer.valueOf(hvfVar.c & Integer.MAX_VALUE);
                    zhaVar.c = Integer.valueOf(hvfVar.d & Integer.MAX_VALUE);
                    zhaVar.d = Integer.valueOf(hvfVar.e & Integer.MAX_VALUE);
                    zhaVar.e = Integer.valueOf(hvfVar.f & Integer.MAX_VALUE);
                    bsf bsfVar = new bsf(zhaVar);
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
                    objArr[i] = bsfVar;
                    i = i3;
                }
                mo2Var.e = upd.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = lkf.TYPE_THIN;
        obj2.f = new zqf(mo2Var);
        return new oy((gh4) obj2, 0);
    }

    public jtc(l2f l2fVar, long j, clf clfVar, boolean z, sw5 sw5Var, jvf jvfVar) {
        this.c = l2fVar;
        this.a = j;
        this.d = clfVar;
        this.b = z;
        this.e = sw5Var;
        this.f = jvfVar;
    }
}
