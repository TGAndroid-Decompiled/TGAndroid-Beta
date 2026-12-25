package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class ts8 extends f8b {
    public final o5c b0;
    public ArrayList c0;
    public boolean d0;
    public Layout e0;
    public yn f0;
    public boolean g0;
    public ao6 h0;
    public Layout i0;
    private Path j0;

    public ts8(Context context, rs8 rs8Var, o5c o5cVar, final vwc vwcVar, final xwc xwcVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.J = new sj6(this) {
            public final ts8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = vwcVar;
                ts8 ts8Var = this.b;
                switch (b) {
                    case 0:
                        ((vwc) obj).a(clickableSpan, ts8Var);
                        return;
                    default:
                        ((xwc) obj).a(clickableSpan, ts8Var, new uo8(ts8Var, (byte) 11));
                        return;
                }
            }
        };
        this.K = new sj6(this) {
            public final ts8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = xwcVar;
                ts8 ts8Var = this.b;
                switch (b) {
                    case 0:
                        ((vwc) obj).a(clickableSpan, ts8Var);
                        return;
                    default:
                        ((xwc) obj).a(clickableSpan, ts8Var, new uo8(ts8Var, (byte) 11));
                        return;
                }
            }
        };
        this.b0 = o5cVar;
        cqf.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(eff.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new tw6(rs8Var, (byte) 22));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        co.release(this, this.f0);
        this.c0 = li9.g(null, this.c0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        o5c o5cVar = this.b0;
        if (o5cVar != null && o5cVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && o5cVar.p0 == this) {
                o5cVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.e0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.f0 = co.update(0, this, this.f0, getLayout());
            this.c0 = li9.g(getLayout(), this.c0);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((ki9[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), ki9.class)).length <= 0) {
                z = false;
            }
            this.d0 = z;
            if (z) {
                i = 32;
            }
            cqf.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.e0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.f0 = co.update(0, this, this.f0, getLayout());
        this.c0 = li9.g(getLayout(), this.c0);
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
