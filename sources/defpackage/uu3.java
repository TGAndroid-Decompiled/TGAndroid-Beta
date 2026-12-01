package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class uu3 extends uv3 {
    public final ysb d0;
    public final boolean e0;
    public final xu3 f0;

    public uu3(xu3 xu3Var, Context context, vra vraVar, ysb ysbVar, boolean z) {
        super(context, vraVar, null, 4, true, null);
        this.f0 = xu3Var;
        this.d0 = ysbVar;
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
        menu.add(2131296498, 2131296510, 6, ve6.M0(2131744911, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new cdc(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ve6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new cdc(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ve6.M0(2131744082, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new vrb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, ve6.M0(2131746056, null));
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
        xu3 xu3Var = this.f0;
        gn gnVar = xu3Var.y;
        kl klVar = xu3Var.w;
        if (klVar != null) {
            if (xu3Var.x <= 0) {
                i = ctb.p7;
            } else {
                i = ctb.P5;
            }
            gnVar.u(klVar.a(ctb.v0(i, this.d0), false));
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
