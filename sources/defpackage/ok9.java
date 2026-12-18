package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ok9 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final ug7 d;
    public final zw1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final vk9 x;
    public final rk9 y;

    public ok9(rk9 rk9Var, Context context, e eVar, View view, boolean z, ug7 ug7Var, zw1 zw1Var, int i, int i2, boolean z2, float f, float f2, float f3, vk9 vk9Var) {
        super(context);
        this.y = rk9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = ug7Var;
        this.e = zw1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = vk9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((qk9) arrayList.get(i)).a.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((qk9) arrayList.get(i)).a.J();
        }
    }
}
