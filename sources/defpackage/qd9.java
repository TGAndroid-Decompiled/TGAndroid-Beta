package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class qd9 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final ab7 d;
    public final gw1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final xd9 x;
    public final td9 y;

    public qd9(td9 td9Var, Context context, e eVar, View view, boolean z, ab7 ab7Var, gw1 gw1Var, int i, int i2, boolean z2, float f, float f2, float f3, xd9 xd9Var) {
        super(context);
        this.y = td9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = ab7Var;
        this.e = gw1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = xd9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((sd9) arrayList.get(i)).a.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((sd9) arrayList.get(i)).a.K();
        }
    }
}
