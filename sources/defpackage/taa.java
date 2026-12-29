package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
public abstract class taa extends ch9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final saa k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final qba n3;

    public taa(qba qbaVar, Context context) {
        super(context, null);
        this.n3 = qbaVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new saa(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(nm.M(4.0f));
        ane.l(this, 20, yle.c6, this.r2);
    }

    @Override
    public final boolean O0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.taa.O0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.taa.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        if (gp5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override
    public final void n1() {
        if (gp5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qba qbaVar = this.n3;
        if (this == qbaVar.l0) {
            qbaVar.Z0.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qba qbaVar = this.n3;
        if (this == qbaVar.l0) {
            qbaVar.Z0.J();
        }
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (gp5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
