package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class im9 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final fi7 d;
    public final yx1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final pm9 x;
    public final lm9 y;

    public im9(lm9 lm9Var, Context context, e eVar, View view, boolean z, fi7 fi7Var, yx1 yx1Var, int i, int i2, boolean z2, float f, float f2, float f3, pm9 pm9Var) {
        super(context);
        this.y = lm9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = fi7Var;
        this.e = yx1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = pm9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((km9) arrayList.get(i)).a.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((km9) arrayList.get(i)).a.J();
        }
    }
}
