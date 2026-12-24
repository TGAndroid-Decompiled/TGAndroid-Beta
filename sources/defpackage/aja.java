package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
public abstract class aja extends uo9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final zia k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final xja n3;

    public aja(xja xjaVar, Context context) {
        super(context, null);
        this.n3 = xjaVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new zia(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(cn.M(4.0f));
        n9c.l(this, 20, l8c.c6, this.r2);
    }

    @Override
    public final boolean O0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aja.O0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aja.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        if (cv5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override
    public final void n1() {
        if (cv5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xja xjaVar = this.n3;
        if (this == xjaVar.l0) {
            xjaVar.Z0.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xja xjaVar = this.n3;
        if (this == xjaVar.l0) {
            xjaVar.Z0.J();
        }
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cv5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
