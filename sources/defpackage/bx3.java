package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class bx3 extends ay3 {
    public final ule g0;
    public final boolean h0;
    public final ex3 i0;

    public bx3(ex3 ex3Var, Context context, uwa uwaVar, ule uleVar, boolean z) {
        super(context, uwaVar, null, 4, true, null);
        this.i0 = ex3Var;
        this.g0 = uleVar;
        this.h0 = z;
    }

    @Override
    public final boolean a() {
        if (this.i0.r && super.a()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return this.i0.s;
    }

    @Override
    public final int i() {
        return this.i0.a();
    }

    @Override
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        menu.add(2131296498, 2131296510, 6, fj6.M0(2131744682, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new s6f(nm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(fj6.M0(2131743852, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new pke(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, fj6.M0(2131745868, null));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        canvas.save();
        int i2 = 0;
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        ex3 ex3Var = this.i0;
        uo uoVar = ex3Var.y;
        rm rmVar = ex3Var.w;
        if (rmVar != null) {
            if (ex3Var.x <= 0) {
                i = yle.j7;
            } else {
                i = yle.J5;
            }
            uoVar.u(rmVar.a(yle.u0(i, this.g0), false));
        }
        int min = Math.min(nm.M(48.0f), getHeight());
        boolean z = this.h0;
        if (z) {
            f = 0.0f;
        } else {
            f = -nm.M(1.0f);
        }
        float scrollX = getScrollX();
        float height = (getHeight() + f) - min;
        int width = getWidth() + getScrollX();
        if (!z) {
            i2 = 44;
        }
        uoVar.o(scrollX, height, width - nm.M(i2 + 12), f + getHeight());
        uoVar.draw(canvas);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.i0.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
