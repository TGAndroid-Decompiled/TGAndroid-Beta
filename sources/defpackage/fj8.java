package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class fj8 extends ywa {
    public final vtb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public lm c0;
    public boolean d0;
    public gf6 e0;
    public Layout f0;
    private Path g0;

    public fj8(Context context, dj8 dj8Var, vtb vtbVar, final yjc yjcVar, final akc akcVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new xa6(this) {
            public final fj8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = yjcVar;
                fj8 fj8Var = this.b;
                switch (b) {
                    case 0:
                        ((yjc) obj).a(clickableSpan, fj8Var);
                        return;
                    default:
                        ((akc) obj).a(clickableSpan, fj8Var, new s58(fj8Var, (byte) 26));
                        return;
                }
            }
        };
        this.H = new xa6(this) {
            public final fj8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = akcVar;
                fj8 fj8Var = this.b;
                switch (b) {
                    case 0:
                        ((yjc) obj).a(clickableSpan, fj8Var);
                        return;
                    default:
                        ((akc) obj).a(clickableSpan, fj8Var, new s58(fj8Var, (byte) 26));
                        return;
                }
            }
        };
        this.V = vtbVar;
        abf.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(j0f.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new is7(dj8Var, (byte) 16));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.release(this, this.c0);
        this.W = k89.g(null, this.W);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        vtb vtbVar = this.V;
        if (vtbVar != null && vtbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && vtbVar.p0 == this) {
                vtbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.c0 = pm.update(0, this, this.c0, getLayout());
            this.W = k89.g(getLayout(), this.W);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((j89[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), j89.class)).length <= 0) {
                z = false;
            }
            this.a0 = z;
            if (z) {
                i = 32;
            }
            abf.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = pm.update(0, this, this.c0, getLayout());
        this.W = k89.g(getLayout(), this.W);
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
