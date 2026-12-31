package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public final class ue2 extends qb9 {
    public final wue c;
    public ArrayList d;
    public WeakReference e;
    public final int h;
    public final boolean n;
    public final long r;
    public int f = -1;
    public final HashMap s = new HashMap();
    public final HashMap w = new HashMap();

    public ue2(int i, long j, wue wueVar, int i2) {
        this.n = i2;
        this.r = j;
        this.c = wueVar;
        this.h = i;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public final void E(int i) {
        vxe vxeVar;
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0) {
            g(i2);
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                vxeVar = null;
            } else {
                vxeVar = (vxe) weakReference.get();
            }
            if (vxeVar != null) {
                vxeVar.setSelected(false);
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
    public final void t(defpackage.rc9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue2.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new rc9(new vxe(this.h, this.n ? 1 : 0, this.c, context));
    }
}
