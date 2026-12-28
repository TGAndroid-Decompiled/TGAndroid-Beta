package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class ax3 extends zx3 {
    public final wie g0;
    public final boolean h0;
    public final dx3 i0;

    public ax3(dx3 dx3Var, Context context, zua zuaVar, wie wieVar, boolean z) {
        super(context, zuaVar, null, 4, true, null);
        this.i0 = dx3Var;
        this.g0 = wieVar;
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
        menu.add(2131296498, 2131296510, 6, ki6.M0(2131744715, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new a3f(nm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ki6.M0(2131743886, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new the(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, ki6.M0(2131745901, null));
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
        dx3 dx3Var = this.i0;
        uo uoVar = dx3Var.y;
        rm rmVar = dx3Var.w;
        if (rmVar != null) {
            if (dx3Var.x <= 0) {
                i = aje.j7;
            } else {
                i = aje.J5;
            }
            uoVar.u(rmVar.a(aje.u0(i, this.g0), false));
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
