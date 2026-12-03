package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class cpc implements xpf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public cpc() {
        this.a = -1L;
        this.f = new bpc(this);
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
            ((apc) obj).b();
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
            apc apcVar = (apc) obj;
            long j = this.a;
            if (j >= 0) {
                apcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) apcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((epc) this.e) != null) {
                apcVar.d((bpc) this.f);
            }
            View view2 = (View) apcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override
    public final dy zza() {
        long j = this.a;
        boolean z = this.b;
        arf arfVar = (arf) this.f;
        rn2 rn2Var = new rn2((byte) 21, false);
        myd mydVar = new myd((byte) 10);
        mydVar.b = Long.valueOf(j & Long.MAX_VALUE);
        mydVar.c = (ugf) this.d;
        mydVar.d = Boolean.valueOf(z);
        rn2Var.b = new iff(mydVar);
        cye.x.getClass();
        Bitmap bitmap = ((cu5) this.e).a;
        u2f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        pib pibVar = new pib((byte) 23, false);
        pibVar.b = vef.BITMAP;
        pibVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        rn2Var.c = new yef(pibVar);
        rn2Var.d = ((cye) this.c).e.a();
        if (arfVar != null) {
            ArrayList arrayList = arfVar.d;
            vkd vkdVar = lld.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            vbf.a(length, array);
            rn2Var.f = lld.m(length, array);
            ArrayList arrayList2 = arfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    yqf yqfVar = (yqf) obj;
                    c5d c5dVar = new c5d((byte) 20, false);
                    c5dVar.b = Integer.valueOf(yqfVar.c & Integer.MAX_VALUE);
                    c5dVar.c = Integer.valueOf(yqfVar.d & Integer.MAX_VALUE);
                    c5dVar.d = Integer.valueOf(yqfVar.e & Integer.MAX_VALUE);
                    c5dVar.e = Integer.valueOf(yqfVar.f & Integer.MAX_VALUE);
                    snf snfVar = new snf(c5dVar);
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
                    objArr[i] = snfVar;
                    i = i3;
                }
                rn2Var.e = lld.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = dgf.TYPE_THIN;
        obj2.f = new qmf(rn2Var);
        return new dy((yf4) obj2, 0);
    }

    public cpc(cye cyeVar, long j, ugf ugfVar, boolean z, cu5 cu5Var, arf arfVar) {
        this.c = cyeVar;
        this.a = j;
        this.d = ugfVar;
        this.b = z;
        this.e = cu5Var;
        this.f = arfVar;
    }
}
