package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class tg2 extends zf9 {
    public final rxb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public tg2(int i, long j, rxb rxbVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = rxbVar;
        this.h = i;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    public final void E(int i) {
        a1c a1cVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                a1cVar = null;
            } else {
                a1cVar = (a1c) weakReference.get();
            }
            if (a1cVar != null) {
                a1cVar.setSelected(false);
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
    public final void t(defpackage.bh9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg2.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new bh9(new a1c(this.h, this.n ? 1 : 0, this.c, context));
    }
}
