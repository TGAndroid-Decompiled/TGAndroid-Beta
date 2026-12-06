package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class nj8 extends hxa {
    public final cub V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public qm c0;
    public boolean d0;
    public lf6 e0;
    public Layout f0;
    private Path g0;

    public nj8(Context context, lj8 lj8Var, cub cubVar, final fkc fkcVar, final hkc hkcVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new cb6(this) {
            public final nj8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = fkcVar;
                nj8 nj8Var = this.b;
                switch (b) {
                    case 0:
                        ((fkc) obj).a(clickableSpan, nj8Var);
                        return;
                    default:
                        ((hkc) obj).a(clickableSpan, nj8Var, new k58(nj8Var, (byte) 27));
                        return;
                }
            }
        };
        this.H = new cb6(this) {
            public final nj8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = hkcVar;
                nj8 nj8Var = this.b;
                switch (b) {
                    case 0:
                        ((fkc) obj).a(clickableSpan, nj8Var);
                        return;
                    default:
                        ((hkc) obj).a(clickableSpan, nj8Var, new k58(nj8Var, (byte) 27));
                        return;
                }
            }
        };
        this.V = cubVar;
        gbf.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(n0f.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new os7(lj8Var, (byte) 16));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nj8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        um.release(this, this.c0);
        this.W = t89.g(null, this.W);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cub cubVar = this.V;
        if (cubVar != null && cubVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && cubVar.p0 == this) {
                cubVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.c0 = um.update(0, this, this.c0, getLayout());
            this.W = t89.g(getLayout(), this.W);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((s89[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), s89.class)).length <= 0) {
                z = false;
            }
            this.a0 = z;
            if (z) {
                i = 32;
            }
            gbf.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = um.update(0, this, this.c0, getLayout());
        this.W = t89.g(getLayout(), this.W);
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
