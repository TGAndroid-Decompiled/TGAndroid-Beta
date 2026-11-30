package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class dg8 extends nta {
    public final hqb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public dm c0;
    public boolean d0;
    public dd6 e0;
    public Layout f0;
    private Path g0;

    public dg8(Context context, bg8 bg8Var, hqb hqbVar, final ggc ggcVar, final igc igcVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new u86(this) {
            public final dg8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = ggcVar;
                dg8 dg8Var = this.b;
                switch (b) {
                    case 0:
                        ((ggc) obj).a(clickableSpan, dg8Var);
                        return;
                    default:
                        ((igc) obj).a(clickableSpan, dg8Var, new a68(dg8Var, (byte) 19));
                        return;
                }
            }
        };
        this.H = new u86(this) {
            public final dg8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = igcVar;
                dg8 dg8Var = this.b;
                switch (b) {
                    case 0:
                        ((ggc) obj).a(clickableSpan, dg8Var);
                        return;
                    default:
                        ((igc) obj).a(clickableSpan, dg8Var, new a68(dg8Var, (byte) 19));
                        return;
                }
            }
        };
        this.V = hqbVar;
        d7f.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(rwe.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new tt7(bg8Var, (byte) 15));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm.release(this, this.c0);
        this.W = f59.g(null, this.W);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hqb hqbVar = this.V;
        if (hqbVar != null && hqbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && hqbVar.p0 == this) {
                hqbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.c0 = hm.update(0, this, this.c0, getLayout());
            this.W = f59.g(getLayout(), this.W);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((e59[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), e59.class)).length <= 0) {
                z = false;
            }
            this.a0 = z;
            if (z) {
                i = 32;
            }
            d7f.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = hm.update(0, this, this.c0, getLayout());
        this.W = f59.g(getLayout(), this.W);
    }

    public void setLoading(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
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
        if (drawable != this.e0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
