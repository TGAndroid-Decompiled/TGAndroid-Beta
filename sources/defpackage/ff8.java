package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class ff8 extends osa {
    public final lpb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public dn c0;
    public boolean d0;
    public uc6 e0;
    public Layout f0;
    private Path g0;

    public ff8(Context context, df8 df8Var, lpb lpbVar, final kfc kfcVar, final mfc mfcVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new m86(this) {
            public final ff8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = kfcVar;
                ff8 ff8Var = this.b;
                switch (b) {
                    case 0:
                        ((kfc) obj).a(clickableSpan, ff8Var);
                        return;
                    default:
                        ((mfc) obj).a(clickableSpan, ff8Var, new z48(ff8Var, (byte) 20));
                        return;
                }
            }
        };
        this.H = new m86(this) {
            public final ff8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = mfcVar;
                ff8 ff8Var = this.b;
                switch (b) {
                    case 0:
                        ((kfc) obj).a(clickableSpan, ff8Var);
                        return;
                    default:
                        ((mfc) obj).a(clickableSpan, ff8Var, new z48(ff8Var, (byte) 20));
                        return;
                }
            }
        };
        this.V = lpbVar;
        w5f.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(dve.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new b97(df8Var, (byte) 17));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hn.release(this, this.c0);
        this.W = g49.g(null, this.W);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        lpb lpbVar = this.V;
        if (lpbVar != null && lpbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && lpbVar.p0 == this) {
                lpbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.c0 = hn.update(0, this, this.c0, getLayout());
            this.W = g49.g(getLayout(), this.W);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((f49[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), f49.class)).length <= 0) {
                z = false;
            }
            this.a0 = z;
            if (z) {
                i = 32;
            }
            w5f.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = hn.update(0, this, this.c0, getLayout());
        this.W = g49.g(getLayout(), this.W);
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
