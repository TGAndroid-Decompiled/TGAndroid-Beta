package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class cg2 extends lc9 {
    public final stb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public cg2(int i, long j, stb stbVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = stbVar;
        this.h = i;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final void E(int i) {
        xwb xwbVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                xwbVar = null;
            } else {
                xwbVar = (xwb) weakReference.get();
            }
            if (xwbVar != null) {
                xwbVar.setSelected(false);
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
    public final void t(defpackage.pd9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg2.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new pd9(new xwb(this.h, this.n ? 1 : 0, this.c, context));
    }
}
