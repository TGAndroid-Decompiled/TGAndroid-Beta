package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class rl8 extends nza {
    public final swb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public xm c0;
    public boolean d0;
    public qh6 e0;
    public Layout f0;
    private Path g0;

    public rl8(Context context, pl8 pl8Var, swb swbVar, final vmc vmcVar, final xmc xmcVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new hd6(this) {
            public final rl8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = vmcVar;
                rl8 rl8Var = this.b;
                switch (b) {
                    case 0:
                        ((vmc) obj).a(clickableSpan, rl8Var);
                        return;
                    default:
                        ((xmc) obj).a(clickableSpan, rl8Var, new il8(rl8Var, (byte) 2));
                        return;
                }
            }
        };
        this.H = new hd6(this) {
            public final rl8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = xmcVar;
                rl8 rl8Var = this.b;
                switch (b) {
                    case 0:
                        ((vmc) obj).a(clickableSpan, rl8Var);
                        return;
                    default:
                        ((xmc) obj).a(clickableSpan, rl8Var, new il8(rl8Var, (byte) 2));
                        return;
                }
            }
        };
        this.V = swbVar;
        aef.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(l3f.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new gc7(pl8Var, (byte) 19));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bn.release(this, this.c0);
        this.W = wa9.g(null, this.W);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        swb swbVar = this.V;
        if (swbVar != null && swbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && swbVar.p0 == this) {
                swbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.c0 = bn.update(0, this, this.c0, getLayout());
            this.W = wa9.g(getLayout(), this.W);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((va9[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), va9.class)).length <= 0) {
                z = false;
            }
            this.a0 = z;
            if (z) {
                i = 32;
            }
            aef.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = bn.update(0, this, this.c0, getLayout());
        this.W = wa9.g(getLayout(), this.W);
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
