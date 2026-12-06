package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class pb9 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final k97 d;
    public final gw1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final wb9 x;
    public final sb9 y;

    public pb9(sb9 sb9Var, Context context, e eVar, View view, boolean z, k97 k97Var, gw1 gw1Var, int i, int i2, boolean z2, float f, float f2, float f3, wb9 wb9Var) {
        super(context);
        this.y = sb9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = k97Var;
        this.e = gw1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = wb9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((rb9) arrayList.get(i)).a.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((rb9) arrayList.get(i)).a.K();
        }
    }
}
