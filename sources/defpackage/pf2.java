package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class pf2 extends sb9 {
    public final ysb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public pf2(int i, long j, ysb ysbVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = ysbVar;
        this.h = i;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    public final void E(int i) {
        cwb cwbVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                cwbVar = null;
            } else {
                cwbVar = (cwb) weakReference.get();
            }
            if (cwbVar != null) {
                cwbVar.setSelected(false);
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
    public final void t(defpackage.yc9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf2.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new yc9(new cwb(this.h, this.n ? 1 : 0, this.c, context));
    }
}
