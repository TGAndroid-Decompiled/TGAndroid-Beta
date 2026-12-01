package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class pf2 extends pb9 {
    public final vsb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public pf2(int i, long j, vsb vsbVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = vsbVar;
        this.h = i;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return false;
    }

    public final void E(int i) {
        zvb zvbVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                zvbVar = null;
            } else {
                zvbVar = (zvb) weakReference.get();
            }
            if (zvbVar != null) {
                zvbVar.setSelected(false);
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
    public final void t(defpackage.vc9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf2.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new vc9(new zvb(this.h, this.n ? 1 : 0, this.c, context));
    }
}
