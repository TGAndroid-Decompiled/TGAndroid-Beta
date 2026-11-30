package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class ve8 extends fsa {
    public final zob V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public cm c0;
    public boolean d0;
    public zb6 e0;
    public Layout f0;
    private Path g0;

    public ve8(Context context, te8 te8Var, zob zobVar, final zec zecVar, final bfc bfcVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new r76(this) {
            public final ve8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = zecVar;
                ve8 ve8Var = this.b;
                switch (b) {
                    case 0:
                        ((zec) obj).a(clickableSpan, ve8Var);
                        return;
                    default:
                        ((bfc) obj).a(clickableSpan, ve8Var, new h58(ve8Var, (byte) 18));
                        return;
                }
            }
        };
        this.H = new r76(this) {
            public final ve8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = bfcVar;
                ve8 ve8Var = this.b;
                switch (b) {
                    case 0:
                        ((zec) obj).a(clickableSpan, ve8Var);
                        return;
                    default:
                        ((bfc) obj).a(clickableSpan, ve8Var, new h58(ve8Var, (byte) 18));
                        return;
                }
            }
        };
        this.V = zobVar;
        k5f.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(que.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new ls7(te8Var, (byte) 15));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gm.release(this, this.c0);
        this.W = z39.g(null, this.W);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zob zobVar = this.V;
        if (zobVar != null && zobVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && zobVar.p0 == this) {
                zobVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.c0 = gm.update(0, this, this.c0, getLayout());
            this.W = z39.g(getLayout(), this.W);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((y39[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), y39.class)).length <= 0) {
                z = false;
            }
            this.a0 = z;
            if (z) {
                i = 32;
            }
            k5f.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = gm.update(0, this, this.c0, getLayout());
        this.W = z39.g(getLayout(), this.W);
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
