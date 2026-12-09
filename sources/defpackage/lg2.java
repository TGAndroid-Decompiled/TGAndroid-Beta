package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class lg2 extends gf9 {
    public final iwb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public lg2(int i, long j, iwb iwbVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = iwbVar;
        this.h = i;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    public final void E(int i) {
        ozb ozbVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                ozbVar = null;
            } else {
                ozbVar = (ozb) weakReference.get();
            }
            if (ozbVar != null) {
                ozbVar.setSelected(false);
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
    public final void t(defpackage.ig9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg2.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new ig9(new ozb(this.h, this.n ? 1 : 0, this.c, context));
    }
}
