package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class gb9 extends FrameLayout {
    public final e a;
    public final View b;
    public final boolean c;
    public final e97 d;
    public final bw1 e;
    public final int f;
    public final int h;
    public final boolean n;
    public final float r;
    public final float s;
    public final float w;
    public final nb9 x;
    public final jb9 y;

    public gb9(jb9 jb9Var, Context context, e eVar, View view, boolean z, e97 e97Var, bw1 bw1Var, int i, int i2, boolean z2, float f, float f2, float f3, nb9 nb9Var) {
        super(context);
        this.y = jb9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = e97Var;
        this.e = bw1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = nb9Var;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gb9.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((ib9) arrayList.get(i)).a.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((ib9) arrayList.get(i)).a.K();
        }
    }
}
