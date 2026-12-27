package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class b04 extends b14 {
    public final krd g0;
    public final boolean h0;
    public final e04 i0;

    public b04(e04 e04Var, Context context, b6b b6bVar, krd krdVar, boolean z) {
        super(context, b6bVar, null, 4, true, null);
        this.i0 = e04Var;
        this.g0 = krdVar;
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
        menu.add(2131296498, 2131296510, 6, qo6.M0(2131744715, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new ice(an.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(qo6.M0(2131743886, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new hqd(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, qo6.M0(2131745901, null));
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
        e04 e04Var = this.i0;
        hp hpVar = e04Var.y;
        en enVar = e04Var.w;
        if (enVar != null) {
            if (e04Var.x <= 0) {
                i = ord.j7;
            } else {
                i = ord.J5;
            }
            hpVar.u(enVar.a(ord.u0(i, this.g0), false));
        }
        int min = Math.min(an.M(48.0f), getHeight());
        boolean z = this.h0;
        if (z) {
            f = 0.0f;
        } else {
            f = -an.M(1.0f);
        }
        float scrollX = getScrollX();
        float height = (getHeight() + f) - min;
        int width = getWidth() + getScrollX();
        if (!z) {
            i2 = 44;
        }
        hpVar.o(scrollX, height, width - an.M(i2 + 12), f + getHeight());
        hpVar.draw(canvas);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.i0.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
