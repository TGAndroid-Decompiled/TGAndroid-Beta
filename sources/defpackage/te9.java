package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class te9 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final dc7 d;
    public final yv1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final af9 x;
    public final we9 y;

    public te9(we9 we9Var, Context context, e eVar, View view, boolean z, dc7 dc7Var, yv1 yv1Var, int i, int i2, boolean z2, float f, float f2, float f3, af9 af9Var) {
        super(context);
        this.y = we9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = dc7Var;
        this.e = yv1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = af9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((ve9) arrayList.get(i)).a.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((ve9) arrayList.get(i)).a.J();
        }
    }
}
