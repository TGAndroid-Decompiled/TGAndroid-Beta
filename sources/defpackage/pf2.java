package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class pf2 extends tb9 {
    public final atb c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public pf2(int i, long j, atb atbVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = atbVar;
        this.h = i;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    public final void E(int i) {
        ewb ewbVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                ewbVar = null;
            } else {
                ewbVar = (ewb) weakReference.get();
            }
            if (ewbVar != null) {
                ewbVar.setSelected(false);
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
    public final void t(defpackage.zc9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf2.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new zc9(new ewb(this.h, this.n ? 1 : 0, this.c, context));
    }
}
