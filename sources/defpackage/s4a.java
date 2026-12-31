package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
public abstract class s4a extends rb9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final r4a k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final q5a n3;

    public s4a(q5a q5aVar, Context context) {
        super(context, null);
        this.n3 = q5aVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new r4a(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(pm.M(4.0f));
        bwe.l(this, 20, ave.c6, this.r2);
    }

    @Override
    public final boolean O0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4a.O0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4a.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        if (cm5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override
    public final void n1() {
        if (cm5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q5a q5aVar = this.n3;
        if (this == q5aVar.l0) {
            q5aVar.Z0.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q5a q5aVar = this.n3;
        if (this == q5aVar.l0) {
            q5aVar.Z0.J();
        }
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
