package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class fl8 extends vxa {
    public final lhe b0;
    public ArrayList c0;
    public boolean d0;
    public Layout e0;
    public jn f0;
    public boolean g0;
    public qh6 h0;
    public Layout i0;
    private Path j0;

    public fl8(Context context, dl8 dl8Var, lhe lheVar, final w7f w7fVar, final y7f y7fVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.J = new jd6(this) {
            public final fl8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = w7fVar;
                fl8 fl8Var = this.b;
                switch (b) {
                    case 0:
                        ((w7f) obj).a(clickableSpan, fl8Var);
                        return;
                    default:
                        ((y7f) obj).a(clickableSpan, fl8Var, new hh8(fl8Var, (byte) 11));
                        return;
                }
            }
        };
        this.K = new jd6(this) {
            public final fl8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = y7fVar;
                fl8 fl8Var = this.b;
                switch (b) {
                    case 0:
                        ((w7f) obj).a(clickableSpan, fl8Var);
                        return;
                    default:
                        ((y7f) obj).a(clickableSpan, fl8Var, new hh8(fl8Var, (byte) 11));
                        return;
                }
            }
        };
        this.b0 = lheVar;
        t1i.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(nqh.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new hq6(dl8Var, (byte) 22));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nn.release(this, this.f0);
        this.c0 = fa9.g(null, this.c0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        lhe lheVar = this.b0;
        if (lheVar != null && lheVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && lheVar.p0 == this) {
                lheVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.e0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.f0 = nn.update(0, this, this.f0, getLayout());
            this.c0 = fa9.g(getLayout(), this.c0);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((ea9[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), ea9.class)).length <= 0) {
                z = false;
            }
            this.d0 = z;
            if (z) {
                i = 32;
            }
            t1i.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.e0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.f0 = nn.update(0, this, this.f0, getLayout());
        this.c0 = fa9.g(getLayout(), this.c0);
    }

    public void setLoading(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        invalidate();
    }

    @Override
    public void setPressed(boolean z) {
        boolean z2;
        if (z != isPressed()) {
            z2 = true;
        } else {
            z2 = false;
        }
        super.setPressed(z);
        if (z2) {
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.h0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
