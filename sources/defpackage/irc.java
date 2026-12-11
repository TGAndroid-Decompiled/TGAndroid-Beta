package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class irc implements dsf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public irc() {
        this.a = -1L;
        this.f = new hrc(this);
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
            ((grc) obj).b();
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
            grc grcVar = (grc) obj;
            long j = this.a;
            if (j >= 0) {
                grcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) grcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((krc) this.e) != null) {
                grcVar.d((hrc) this.f);
            }
            View view2 = (View) grcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override
    public final ny zza() {
        long j = this.a;
        boolean z = this.b;
        gtf gtfVar = (gtf) this.f;
        ao2 ao2Var = new ao2((byte) 21, false);
        r0e r0eVar = new r0e((byte) 11);
        r0eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        r0eVar.c = (ajf) this.d;
        r0eVar.d = Boolean.valueOf(z);
        ao2Var.b = new phf(r0eVar);
        i0f.x.getClass();
        Bitmap bitmap = ((vv5) this.e).a;
        f5f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        qec qecVar = new qec((byte) 21, false);
        qecVar.b = bhf.BITMAP;
        qecVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        ao2Var.c = new ehf(qecVar);
        ao2Var.d = ((i0f) this.c).e.a();
        if (gtfVar != null) {
            ArrayList arrayList = gtfVar.d;
            cnd cndVar = snd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            gef.a(length, array);
            ao2Var.f = snd.m(length, array);
            ArrayList arrayList2 = gtfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    etf etfVar = (etf) obj;
                    mga mgaVar = new mga((byte) 21, false);
                    mgaVar.b = Integer.valueOf(etfVar.c & Integer.MAX_VALUE);
                    mgaVar.c = Integer.valueOf(etfVar.d & Integer.MAX_VALUE);
                    mgaVar.d = Integer.valueOf(etfVar.e & Integer.MAX_VALUE);
                    mgaVar.e = Integer.valueOf(etfVar.f & Integer.MAX_VALUE);
                    ypf ypfVar = new ypf(mgaVar);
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
                    objArr[i] = ypfVar;
                    i = i3;
                }
                ao2Var.e = snd.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = jif.TYPE_THIN;
        obj2.f = new wof(ao2Var);
        return new ny((qg4) obj2, 0);
    }

    public irc(i0f i0fVar, long j, ajf ajfVar, boolean z, vv5 vv5Var, gtf gtfVar) {
        this.c = i0fVar;
        this.a = j;
        this.d = ajfVar;
        this.b = z;
        this.e = vv5Var;
        this.f = gtfVar;
    }
}
