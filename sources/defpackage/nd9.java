package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class nd9 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final xa7 d;
    public final gw1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final ud9 x;
    public final qd9 y;

    public nd9(qd9 qd9Var, Context context, e eVar, View view, boolean z, xa7 xa7Var, gw1 gw1Var, int i, int i2, boolean z2, float f, float f2, float f3, ud9 ud9Var) {
        super(context);
        this.y = qd9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = xa7Var;
        this.e = gw1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = ud9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((pd9) arrayList.get(i)).a.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((pd9) arrayList.get(i)).a.K();
        }
    }
}
