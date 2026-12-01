package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class tu3 extends tv3 {
    public final atb d0;
    public final boolean e0;
    public final wu3 f0;

    public tu3(wu3 wu3Var, Context context, wra wraVar, atb atbVar, boolean z) {
        super(context, wraVar, null, 4, true, null);
        this.f0 = wu3Var;
        this.d0 = atbVar;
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
        menu.add(2131296498, 2131296510, 6, ue6.M0(2131744909, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new edc(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new edc(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ue6.M0(2131744080, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new xrb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, ue6.M0(2131746054, null));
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
        wu3 wu3Var = this.f0;
        gn gnVar = wu3Var.y;
        kl klVar = wu3Var.w;
        if (klVar != null) {
            if (wu3Var.x <= 0) {
                i = etb.p7;
            } else {
                i = etb.P5;
            }
            gnVar.u(klVar.a(etb.v0(i, this.d0), false));
        }
        int min = Math.min(gl.M(48.0f), getHeight());
        boolean z = this.e0;
        if (z) {
            f = 0.0f;
        } else {
            f = -gl.M(1.0f);
        }
        float scrollX = getScrollX();
        float height = (getHeight() + f) - min;
        int width = getWidth() + getScrollX();
        if (!z) {
            i2 = 44;
        }
        gnVar.o(scrollX, height, width - gl.M(i2 + 12), f + getHeight());
        gnVar.draw(canvas);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f0.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
