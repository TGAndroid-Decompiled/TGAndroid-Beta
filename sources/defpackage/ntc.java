package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class ntc implements kuf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public ntc() {
        this.a = -1L;
        this.f = new mtc(this);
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
            ((ltc) obj).b();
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
            ltc ltcVar = (ltc) obj;
            long j = this.a;
            if (j >= 0) {
                ltcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) ltcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((ptc) this.e) != null) {
                ltcVar.d((mtc) this.f);
            }
            View view2 = (View) ltcVar.a.get();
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
        nvf nvfVar = (nvf) this.f;
        mo2 mo2Var = new mo2((byte) 21, false);
        dyd dydVar = new dyd((byte) 12);
        dydVar.b = Long.valueOf(j & Long.MAX_VALUE);
        dydVar.c = (glf) this.d;
        dydVar.d = Boolean.valueOf(z);
        mo2Var.b = new vjf(dydVar);
        p2f.x.getClass();
        Bitmap bitmap = ((vw5) this.e).a;
        n7f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        ugc ugcVar = new ugc((byte) 21, false);
        ugcVar.b = hjf.BITMAP;
        ugcVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        mo2Var.c = new kjf(ugcVar);
        mo2Var.d = ((p2f) this.c).e.a();
        if (nvfVar != null) {
            ArrayList arrayList = nvfVar.d;
            ipd ipdVar = ypd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            ngf.a(length, array);
            mo2Var.f = ypd.m(length, array);
            ArrayList arrayList2 = nvfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    lvf lvfVar = (lvf) obj;
                    cia ciaVar = new cia((byte) 21, false);
                    ciaVar.b = Integer.valueOf(lvfVar.c & Integer.MAX_VALUE);
                    ciaVar.c = Integer.valueOf(lvfVar.d & Integer.MAX_VALUE);
                    ciaVar.d = Integer.valueOf(lvfVar.e & Integer.MAX_VALUE);
                    ciaVar.e = Integer.valueOf(lvfVar.f & Integer.MAX_VALUE);
                    fsf fsfVar = new fsf(ciaVar);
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
                    objArr[i] = fsfVar;
                    i = i3;
                }
                mo2Var.e = ypd.m(i, objArr);
            }
        }
        ?? obj2 = new Object();
        obj2.c = pkf.TYPE_THIN;
        obj2.f = new drf(mo2Var);
        return new oy((hh4) obj2, 0);
    }

    public ntc(p2f p2fVar, long j, glf glfVar, boolean z, vw5 vw5Var, nvf nvfVar) {
        this.c = p2fVar;
        this.a = j;
        this.d = glfVar;
        this.b = z;
        this.e = vw5Var;
        this.f = nvfVar;
    }
}
