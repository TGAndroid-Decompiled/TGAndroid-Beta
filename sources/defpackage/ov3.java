package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class ov3 extends ow3 {
    public final stb d0;
    public final boolean e0;
    public final rv3 f0;

    public ov3(rv3 rv3Var, Context context, psa psaVar, stb stbVar, boolean z) {
        super(context, psaVar, null, 4, true, null);
        this.f0 = rv3Var;
        this.d0 = stbVar;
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
        menu.add(2131296498, 2131296510, 6, qf6.M0(2131744903, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qf6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new zdc(pl.p1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(qf6.M0(2131744074, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new qsb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, qf6.M0(2131746051, null));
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
        rv3 rv3Var = this.f0;
        un unVar = rv3Var.y;
        tl tlVar = rv3Var.w;
        if (tlVar != null) {
            if (rv3Var.x <= 0) {
                i = wtb.p7;
            } else {
                i = wtb.P5;
            }
            unVar.u(tlVar.a(wtb.v0(i, this.d0), false));
        }
        int min = Math.min(pl.M(48.0f), getHeight());
        boolean z = this.e0;
        if (z) {
            f = 0.0f;
        } else {
            f = -pl.M(1.0f);
        }
        float scrollX = getScrollX();
        float height = (getHeight() + f) - min;
        int width = getWidth() + getScrollX();
        if (!z) {
            i2 = 44;
        }
        unVar.o(scrollX, height, width - pl.M(i2 + 12), f + getHeight());
        unVar.draw(canvas);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f0.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
