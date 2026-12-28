package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class fg2 extends jf9 {
    public final wie c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public fg2(int i, long j, wie wieVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = wieVar;
        this.h = i;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    public final void E(int i) {
        bme bmeVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                bmeVar = null;
            } else {
                bmeVar = (bme) weakReference.get();
            }
            if (bmeVar != null) {
                bmeVar.setSelected(false);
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
    public final void t(defpackage.kg9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg2.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new kg9(new bme(this.h, this.n ? 1 : 0, this.c, context));
    }
}
