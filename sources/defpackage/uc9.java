package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class uc9 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final pa7 d;
    public final kw1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final bd9 x;
    public final xc9 y;

    public uc9(xc9 xc9Var, Context context, e eVar, View view, boolean z, pa7 pa7Var, kw1 kw1Var, int i, int i2, boolean z2, float f, float f2, float f3, bd9 bd9Var) {
        super(context);
        this.y = xc9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = pa7Var;
        this.e = kw1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = bd9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((wc9) arrayList.get(i)).a.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((wc9) arrayList.get(i)).a.K();
        }
    }
}
