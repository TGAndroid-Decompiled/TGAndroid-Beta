package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class bd9 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final xa7 d;
    public final yv1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final id9 x;
    public final ed9 y;

    public bd9(ed9 ed9Var, Context context, e eVar, View view, boolean z, xa7 xa7Var, yv1 yv1Var, int i, int i2, boolean z2, float f, float f2, float f3, id9 id9Var) {
        super(context);
        this.y = ed9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = xa7Var;
        this.e = yv1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = id9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((dd9) arrayList.get(i)).a.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((dd9) arrayList.get(i)).a.J();
        }
    }
}
