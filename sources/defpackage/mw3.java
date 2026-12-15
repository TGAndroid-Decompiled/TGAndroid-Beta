package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class mw3 extends mx3 {
    public final cyb d0;
    public final boolean e0;
    public final pw3 f0;

    public mw3(pw3 pw3Var, Context context, pwa pwaVar, cyb cybVar, boolean z) {
        super(context, pwaVar, null, 4, true, null);
        this.f0 = pw3Var;
        this.d0 = cybVar;
        this.e0 = z;
    }

    @Override
    public final boolean a() {
        if (this.f0.r && super.a()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return this.f0.s;
    }

    @Override
    public final int i() {
        return this.f0.a();
    }

    @Override
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        menu.add(2131296498, 2131296510, 6, ki6.M0(2131744822, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new hic(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131748808, null));
        spannableStringBuilder2.setSpan(new hic(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ki6.M0(2131743993, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new axb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, ki6.M0(2131745979, null));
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
        pw3 pw3Var = this.f0;
        io ioVar = pw3Var.y;
        fm fmVar = pw3Var.w;
        if (fmVar != null) {
            if (pw3Var.x <= 0) {
                i = gyb.j7;
            } else {
                i = gyb.J5;
            }
            ioVar.u(fmVar.a(gyb.u0(i, this.d0), false));
        }
        int min = Math.min(bm.M(48.0f), getHeight());
        boolean z = this.e0;
        if (z) {
            f = 0.0f;
        } else {
            f = -bm.M(1.0f);
        }
        float scrollX = getScrollX();
        float height = (getHeight() + f) - min;
        int width = getWidth() + getScrollX();
        if (!z) {
            i2 = 44;
        }
        ioVar.o(scrollX, height, width - bm.M(i2 + 12), f + getHeight());
        ioVar.draw(canvas);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f0.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
