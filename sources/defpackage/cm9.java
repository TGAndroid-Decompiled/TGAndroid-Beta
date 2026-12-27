package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class cm9 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final vh7 d;
    public final rx1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final jm9 x;
    public final fm9 y;

    public cm9(fm9 fm9Var, Context context, e eVar, View view, boolean z, vh7 vh7Var, rx1 rx1Var, int i, int i2, boolean z2, float f, float f2, float f3, jm9 jm9Var) {
        super(context);
        this.y = fm9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = vh7Var;
        this.e = rx1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = jm9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((em9) arrayList.get(i)).a.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((em9) arrayList.get(i)).a.J();
        }
    }
}
