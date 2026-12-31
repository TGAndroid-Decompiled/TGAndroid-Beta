package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class lv3 extends jw3 {
    public final wue g0;
    public final boolean h0;
    public final nv3 i0;

    public lv3(nv3 nv3Var, Context context, cqa cqaVar, wue wueVar, boolean z) {
        super(context, cqaVar, null, 4, true, null);
        this.i0 = nv3Var;
        this.g0 = wueVar;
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
        menu.add(2131296498, 2131296510, 6, rf6.M0(2131744680, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new xef(pm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(rf6.M0(2131743850, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new rte(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, rf6.M0(2131745868, null));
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
        nv3 nv3Var = this.i0;
        wo woVar = nv3Var.y;
        tm tmVar = nv3Var.w;
        if (tmVar != null) {
            if (nv3Var.x <= 0) {
                i = ave.j7;
            } else {
                i = ave.J5;
            }
            woVar.u(tmVar.a(ave.u0(i, this.g0), false));
        }
        int min = Math.min(pm.M(48.0f), getHeight());
        boolean z = this.h0;
        if (z) {
            f = 0.0f;
        } else {
            f = -pm.M(1.0f);
        }
        float scrollX = getScrollX();
        float height = (getHeight() + f) - min;
        int width = getWidth() + getScrollX();
        if (!z) {
            i2 = 44;
        }
        woVar.o(scrollX, height, width - pm.M(i2 + 12), f + getHeight());
        woVar.draw(canvas);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.i0.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
