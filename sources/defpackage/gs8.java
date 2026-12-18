package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class gs8 extends h7b {
    public final t4c b0;
    public ArrayList c0;
    public boolean d0;
    public Layout e0;
    public ym f0;
    public boolean g0;
    public um6 h0;
    public Layout i0;
    private Path j0;

    public gs8(Context context, es8 es8Var, t4c t4cVar, final rvc rvcVar, final tvc tvcVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.J = new li6(this) {
            public final gs8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = rvcVar;
                gs8 gs8Var = this.b;
                switch (b) {
                    case 0:
                        ((rvc) obj).a(clickableSpan, gs8Var);
                        return;
                    default:
                        ((tvc) obj).a(clickableSpan, gs8Var, new pr8(gs8Var, (byte) 3));
                        return;
                }
            }
        };
        this.K = new li6(this) {
            public final gs8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = tvcVar;
                gs8 gs8Var = this.b;
                switch (b) {
                    case 0:
                        ((rvc) obj).a(clickableSpan, gs8Var);
                        return;
                    default:
                        ((tvc) obj).a(clickableSpan, gs8Var, new pr8(gs8Var, (byte) 3));
                        return;
                }
            }
        };
        this.b0 = t4cVar;
        wof.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(zdf.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new k67(es8Var, (byte) 20));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.release(this, this.f0);
        this.c0 = rh9.g(null, this.c0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        t4c t4cVar = this.b0;
        if (t4cVar != null && t4cVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && t4cVar.p0 == this) {
                t4cVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.e0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.f0 = cn.update(0, this, this.f0, getLayout());
            this.c0 = rh9.g(getLayout(), this.c0);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((qh9[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), qh9.class)).length <= 0) {
                z = false;
            }
            this.d0 = z;
            if (z) {
                i = 32;
            }
            wof.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.e0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.f0 = cn.update(0, this, this.f0, getLayout());
        this.c0 = rh9.g(getLayout(), this.c0);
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
