package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class tg2 extends dg9 {
    public final ayb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public tg2(int i, long j, ayb aybVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = aybVar;
        this.h = i;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    public final void E(int i) {
        j1c j1cVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                j1cVar = null;
            } else {
                j1cVar = (j1c) weakReference.get();
            }
            if (j1cVar != null) {
                j1cVar.setSelected(false);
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
    public final void t(defpackage.fh9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg2.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new fh9(new j1c(this.h, this.n ? 1 : 0, this.c, context));
    }
}
