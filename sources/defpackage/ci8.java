package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class ci8 extends ysa {
    public final jte b0;
    public ArrayList c0;
    public boolean d0;
    public Layout e0;
    public ln f0;
    public boolean g0;
    public ge6 h0;
    public Layout i0;
    private Path j0;

    public ci8(Context context, ai8 ai8Var, jte jteVar, final rjf rjfVar, final tjf tjfVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.J = new z96(this) {
            public final ci8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = rjfVar;
                ci8 ci8Var = this.b;
                switch (b) {
                    case 0:
                        ((rjf) obj).a(clickableSpan, ci8Var);
                        return;
                    default:
                        ((tjf) obj).a(clickableSpan, ci8Var, new ke8(ci8Var, (byte) 10));
                        return;
                }
            }
        };
        this.K = new z96(this) {
            public final ci8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = tjfVar;
                ci8 ci8Var = this.b;
                switch (b) {
                    case 0:
                        ((rjf) obj).a(clickableSpan, ci8Var);
                        return;
                    default:
                        ((tjf) obj).a(clickableSpan, ci8Var, new ke8(ci8Var, (byte) 10));
                        return;
                }
            }
        };
        this.b0 = jteVar;
        mei.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(g2i.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new ln6(ai8Var, (byte) 22));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pn.release(this, this.f0);
        this.c0 = q69.g(null, this.c0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        jte jteVar = this.b0;
        if (jteVar != null && jteVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && jteVar.p0 == this) {
                jteVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.e0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.f0 = pn.update(0, this, this.f0, getLayout());
            this.c0 = q69.g(getLayout(), this.c0);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((p69[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), p69.class)).length <= 0) {
                z = false;
            }
            this.d0 = z;
            if (z) {
                i = 32;
            }
            mei.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.e0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.f0 = pn.update(0, this, this.f0, getLayout());
        this.c0 = q69.g(getLayout(), this.c0);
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
