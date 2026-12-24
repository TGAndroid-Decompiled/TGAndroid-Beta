package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class tg2 extends ai9 {
    public final k0c c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public tg2(int i, long j, k0c k0cVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = k0cVar;
        this.h = i;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    public final void E(int i) {
        v3c v3cVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                v3cVar = null;
            } else {
                v3cVar = (v3c) weakReference.get();
            }
            if (v3cVar != null) {
                v3cVar.setSelected(false);
            }
        }
        this.f = i;
        g(i);
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override
    public final void t(defpackage.cj9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg2.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new cj9(new v3c(this.h, this.n ? 1 : 0, this.c, context));
    }
}
