package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class tt8 extends e9b {
    public final v6c b0;
    public ArrayList c0;
    public boolean d0;
    public Layout e0;
    public yn f0;
    public boolean g0;
    public do6 h0;
    public Layout i0;
    private Path j0;

    public tt8(Context context, rt8 rt8Var, v6c v6cVar, final dyc dycVar, final fyc fycVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.J = new uj6(this) {
            public final tt8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = dycVar;
                tt8 tt8Var = this.b;
                switch (b) {
                    case 0:
                        ((dyc) obj).a(clickableSpan, tt8Var);
                        return;
                    default:
                        ((fyc) obj).a(clickableSpan, tt8Var, new aq8(tt8Var, (byte) 9));
                        return;
                }
            }
        };
        this.K = new uj6(this) {
            public final tt8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = fycVar;
                tt8 tt8Var = this.b;
                switch (b) {
                    case 0:
                        ((dyc) obj).a(clickableSpan, tt8Var);
                        return;
                    default:
                        ((fyc) obj).a(clickableSpan, tt8Var, new aq8(tt8Var, (byte) 9));
                        return;
                }
            }
        };
        this.b0 = v6cVar;
        jrf.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(mgf.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new jx6(rt8Var, (byte) 21));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        co.release(this, this.f0);
        this.c0 = lj9.g(null, this.c0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        v6c v6cVar = this.b0;
        if (v6cVar != null && v6cVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && v6cVar.p0 == this) {
                v6cVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.e0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.f0 = co.update(0, this, this.f0, getLayout());
            this.c0 = lj9.g(getLayout(), this.c0);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((kj9[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), kj9.class)).length <= 0) {
                z = false;
            }
            this.d0 = z;
            if (z) {
                i = 32;
            }
            jrf.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.e0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.f0 = co.update(0, this, this.f0, getLayout());
        this.c0 = lj9.g(getLayout(), this.c0);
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
