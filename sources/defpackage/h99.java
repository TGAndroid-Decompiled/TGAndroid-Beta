package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class h99 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final z77 d;
    public final ov1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final o99 x;
    public final k99 y;

    public h99(k99 k99Var, Context context, e eVar, View view, boolean z, z77 z77Var, ov1 ov1Var, int i, int i2, boolean z2, float f, float f2, float f3, o99 o99Var) {
        super(context);
        this.y = k99Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = z77Var;
        this.e = ov1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = o99Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h99.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((j99) arrayList.get(i)).a.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((j99) arrayList.get(i)).a.K();
        }
    }
}
