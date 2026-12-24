package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class hn8 extends j1b {
    public final zyb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public xm c0;
    public boolean d0;
    public ci6 e0;
    public Layout f0;
    private Path g0;

    public hn8(Context context, fn8 fn8Var, zyb zybVar, final vpc vpcVar, final xpc xpcVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new td6(this) {
            public final hn8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = vpcVar;
                hn8 hn8Var = this.b;
                switch (b) {
                    case 0:
                        ((vpc) obj).a(clickableSpan, hn8Var);
                        return;
                    default:
                        ((xpc) obj).a(clickableSpan, hn8Var, new zm8(hn8Var, (byte) 1));
                        return;
                }
            }
        };
        this.H = new td6(this) {
            public final hn8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = xpcVar;
                hn8 hn8Var = this.b;
                switch (b) {
                    case 0:
                        ((vpc) obj).a(clickableSpan, hn8Var);
                        return;
                    default:
                        ((xpc) obj).a(clickableSpan, hn8Var, new zm8(hn8Var, (byte) 1));
                        return;
                }
            }
        };
        this.V = zybVar;
        fhf.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(n6f.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new v17(fn8Var, (byte) 20));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bn.release(this, this.c0);
        this.W = rc9.g(null, this.W);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zyb zybVar = this.V;
        if (zybVar != null && zybVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && zybVar.p0 == this) {
                zybVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.c0 = bn.update(0, this, this.c0, getLayout());
            this.W = rc9.g(getLayout(), this.W);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((qc9[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), qc9.class)).length <= 0) {
                z = false;
            }
            this.a0 = z;
            if (z) {
                i = 32;
            }
            fhf.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = bn.update(0, this, this.c0, getLayout());
        this.W = rc9.g(getLayout(), this.W);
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
