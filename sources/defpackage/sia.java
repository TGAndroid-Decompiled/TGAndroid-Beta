package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
public abstract class sia extends oo9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final ria k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final pja n3;

    public sia(pja pjaVar, Context context) {
        super(context, null);
        this.n3 = pjaVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new ria(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(an.M(4.0f));
        qsd.l(this, 20, ord.c6, this.r2);
    }

    @Override
    public final boolean O0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sia.O0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sia.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        if (tu5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override
    public final void n1() {
        if (tu5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pja pjaVar = this.n3;
        if (this == pjaVar.l0) {
            pjaVar.Z0.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pja pjaVar = this.n3;
        if (this == pjaVar.l0) {
            pjaVar.Z0.J();
        }
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (tu5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
