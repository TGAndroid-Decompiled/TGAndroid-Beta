package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class vt3 extends su3 {
    public final kqb W;
    public final boolean a0;
    public final yt3 b0;

    public vt3(yt3 yt3Var, Context context, jpa jpaVar, kqb kqbVar, boolean z) {
        super(context, jpaVar, null, 4, true, null);
        this.b0 = yt3Var;
        this.W = kqbVar;
        this.a0 = z;
    }

    @Override
    public final boolean a() {
        if (this.b0.r && super.a()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return this.b0.s;
    }

    @Override
    public final int h() {
        return this.b0.a();
    }

    @Override
    public final void i(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        menu.add(2131296498, 2131296510, 6, sc6.M0(2131744911, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new qac(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(sc6.M0(2131744082, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new ipb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, sc6.M0(2131746056, null));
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
        yt3 yt3Var = this.b0;
        gn gnVar = yt3Var.y;
        kl klVar = yt3Var.w;
        if (klVar != null) {
            if (yt3Var.x <= 0) {
                i = pqb.p7;
            } else {
                i = pqb.P5;
            }
            gnVar.u(klVar.a(pqb.v0(i, this.W), false));
        }
        int min = Math.min(gl.M(48.0f), getHeight());
        boolean z = this.a0;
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
        if (drawable != this.b0.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
