package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class h04 extends g14 {
    public final h8c g0;
    public final boolean h0;
    public final k04 i0;

    public h04(k04 k04Var, Context context, i6b i6bVar, h8c h8cVar, boolean z) {
        super(context, i6bVar, null, 4, true, null);
        this.i0 = k04Var;
        this.g0 = h8cVar;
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
        menu.add(2131296498, 2131296510, 6, xo6.M0(2131744712, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131748726, null));
        spannableStringBuilder2.setSpan(new etc(cn.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(xo6.M0(2131743883, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new d7c(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, xo6.M0(2131745898, null));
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
        k04 k04Var = this.i0;
        jp jpVar = k04Var.y;
        gn gnVar = k04Var.w;
        if (gnVar != null) {
            if (k04Var.x <= 0) {
                i = l8c.j7;
            } else {
                i = l8c.J5;
            }
            jpVar.u(gnVar.a(l8c.u0(i, this.g0), false));
        }
        int min = Math.min(cn.M(48.0f), getHeight());
        boolean z = this.h0;
        if (z) {
            f = 0.0f;
        } else {
            f = -cn.M(1.0f);
        }
        float scrollX = getScrollX();
        float height = (getHeight() + f) - min;
        int width = getWidth() + getScrollX();
        if (!z) {
            i2 = 44;
        }
        jpVar.o(scrollX, height, width - cn.M(i2 + 12), f + getHeight());
        jpVar.draw(canvas);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.i0.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
