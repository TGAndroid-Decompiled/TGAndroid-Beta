package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
public abstract class kha extends bn9 {
    public final SparseArray j3;
    public final ArrayList k3;
    public final jha l3;
    public boolean m3;
    public final LongSparseArray n3;
    public final iia o3;

    public kha(iia iiaVar, Context context) {
        super(context, null);
        this.o3 = iiaVar;
        this.j3 = new SparseArray();
        this.k3 = new ArrayList();
        this.l3 = new jha(this);
        this.n3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(cm.M(4.0f));
        m7c.l(this, 20, j6c.c6, this.r2);
    }

    @Override
    public final boolean N0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kha.N0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kha.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        if (vt5.b(this) || this.m3) {
            return;
        }
        this.m3 = true;
        super.invalidate();
    }

    @Override
    public final void m1() {
        if (vt5.b(this)) {
            return;
        }
        super.m1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        iia iiaVar = this.o3;
        if (this == iiaVar.l0) {
            iiaVar.Z0.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        iia iiaVar = this.o3;
        if (this == iiaVar.l0) {
            iiaVar.Z0.J();
        }
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vt5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
