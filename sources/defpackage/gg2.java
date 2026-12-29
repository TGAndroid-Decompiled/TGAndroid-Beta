package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class gg2 extends bh9 {
    public final ule c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public gg2(int i, long j, ule uleVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = uleVar;
        this.h = i;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    public final void E(int i) {
        zoe zoeVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                zoeVar = null;
            } else {
                zoeVar = (zoe) weakReference.get();
            }
            if (zoeVar != null) {
                zoeVar.setSelected(false);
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
    public final void t(defpackage.ci9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg2.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new ci9(new zoe(this.h, this.n ? 1 : 0, this.c, context));
    }
}
