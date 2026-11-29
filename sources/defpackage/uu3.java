package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class uu3 extends qv3 {
    public final wqb W;
    public final boolean a0;
    public final xu3 b0;

    public uu3(xu3 xu3Var, Context context, rpa rpaVar, wqb wqbVar, boolean z) {
        super(context, rpaVar, null, 4, true, null);
        this.b0 = xu3Var;
        this.W = wqbVar;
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
        menu.add(2131296498, 2131296510, 6, nd6.M0(2131744887, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131753632, null));
        spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131748809, null));
        spannableStringBuilder2.setSpan(new bbc(hm.n1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(nd6.M0(2131744058, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new tpb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, nd6.M0(2131746032, null));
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
        xu3 xu3Var = this.b0;
        io ioVar = xu3Var.y;
        lm lmVar = xu3Var.w;
        if (lmVar != null) {
            if (xu3Var.x <= 0) {
                i = brb.p7;
            } else {
                i = brb.P5;
            }
            ioVar.u(lmVar.a(brb.v0(i, this.W), false));
        }
        int min = Math.min(hm.L(48.0f), getHeight());
        boolean z = this.a0;
        if (z) {
            f = 0.0f;
        } else {
            f = -hm.L(1.0f);
        }
        float scrollX = getScrollX();
        float height = (getHeight() + f) - min;
        int width = getWidth() + getScrollX();
        if (!z) {
            i2 = 44;
        }
        ioVar.o(scrollX, height, width - hm.L(i2 + 12), f + getHeight());
        ioVar.draw(canvas);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b0.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
