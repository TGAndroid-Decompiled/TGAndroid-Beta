package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
public abstract class lba extends bi9 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final kba h3;
    public boolean i3;
    public final LongSparseArray j3;
    public final jca k3;

    public lba(jca jcaVar, Context context) {
        super(context, null);
        this.k3 = jcaVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new kba(this);
        this.j3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(bm.M(4.0f));
        r1c.l(this, 20, p0c.c6, this.o2);
    }

    @Override
    public final boolean O0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lba.O0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lba.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        if (op5.b(this) || this.i3) {
            return;
        }
        this.i3 = true;
        super.invalidate();
    }

    @Override
    public final void n1() {
        if (op5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jca jcaVar = this.k3;
        if (this == jcaVar.i0) {
            jcaVar.W0.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jca jcaVar = this.k3;
        if (this == jcaVar.i0) {
            jcaVar.W0.J();
        }
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (op5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
