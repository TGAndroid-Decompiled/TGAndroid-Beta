package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class btc implements wtf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public btc() {
        this.a = -1L;
        this.f = new atc(this);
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
            ((zsc) obj).b();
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
            zsc zscVar = (zsc) obj;
            long j = this.a;
            if (j >= 0) {
                zscVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) zscVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((dtc) this.e) != null) {
                zscVar.d((atc) this.f);
            }
            View view2 = (View) zscVar.a.get();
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
        zuf zufVar = (zuf) this.f;
        mo2 mo2Var = new mo2((byte) 21, false);
        pxd pxdVar = new pxd((byte) 12);
        pxdVar.b = Long.valueOf(j & Long.MAX_VALUE);
        pxdVar.c = (skf) this.d;
        pxdVar.d = Boolean.valueOf(z);
        mo2Var.b = new hjf(pxdVar);
        b2f.x.getClass();
        Bitmap bitmap = ((qw5) this.e).a;
        z6f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        bza bzaVar = new bza((byte) 25, false);
        bzaVar.b = tif.BITMAP;
        bzaVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        mo2Var.c = new wif(bzaVar);
        mo2Var.d = ((b2f) this.c).e.a();
        if (zufVar != null) {
            ArrayList arrayList = zufVar.d;
            uod uodVar = kpd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            zff.a(length, array);
            mo2Var.f = kpd.m(length, array);
            ArrayList arrayList2 = zufVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    xuf xufVar = (xuf) obj;
                    wha whaVar = new wha((byte) 21, false);
                    whaVar.b = Integer.valueOf(xufVar.c & Integer.MAX_VALUE);
                    whaVar.c = Integer.valueOf(xufVar.d & Integer.MAX_VALUE);
                    whaVar.d = Integer.valueOf(xufVar.e & Integer.MAX_VALUE);
                    whaVar.e = Integer.valueOf(xufVar.f & Integer.MAX_VALUE);
                    rrf rrfVar = new rrf(whaVar);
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
                    objArr[i] = rrfVar;
                    i = i3;
                }
                mo2Var.e = kpd.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = bkf.TYPE_THIN;
        obj2.f = new pqf(mo2Var);
        return new oy((eh4) obj2, 0);
    }

    public btc(b2f b2fVar, long j, skf skfVar, boolean z, qw5 qw5Var, zuf zufVar) {
        this.c = b2fVar;
        this.a = j;
        this.d = skfVar;
        this.b = z;
        this.e = qw5Var;
        this.f = zufVar;
    }
}
