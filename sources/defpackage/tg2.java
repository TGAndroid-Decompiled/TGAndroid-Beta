package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class tg2 extends fg9 {
    public final cyb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public tg2(int i, long j, cyb cybVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = cybVar;
        this.h = i;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    public final void E(int i) {
        l1c l1cVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                l1cVar = null;
            } else {
                l1cVar = (l1c) weakReference.get();
            }
            if (l1cVar != null) {
                l1cVar.setSelected(false);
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
    public final void t(defpackage.hh9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg2.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new hh9(new l1c(this.h, this.n ? 1 : 0, this.c, context));
    }
}
