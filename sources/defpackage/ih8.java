package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
public final class ih8 extends sua {
    public final prb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public cm c0;
    public boolean d0;
    public ae6 e0;
    public Layout f0;
    private Path g0;

    public ih8(Context context, gh8 gh8Var, prb prbVar, final ohc ohcVar, final qhc qhcVar) {
        super(context);
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new s96(this) {
            public final ih8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = ohcVar;
                ih8 ih8Var = this.b;
                switch (b) {
                    case 0:
                        ((ohc) obj).a(clickableSpan, ih8Var);
                        return;
                    default:
                        ((qhc) obj).a(clickableSpan, ih8Var, new f58(ih8Var, (byte) 23));
                        return;
                }
            }
        };
        this.H = new s96(this) {
            public final ih8 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r3;
                Object obj = qhcVar;
                ih8 ih8Var = this.b;
                switch (b) {
                    case 0:
                        ((ohc) obj).a(clickableSpan, ih8Var);
                        return;
                    default:
                        ((qhc) obj).a(clickableSpan, ih8Var, new f58(ih8Var, (byte) 23));
                        return;
                }
            }
        };
        this.V = prbVar;
        j8f.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(vxe.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new yu7(gh8Var, (byte) 15));
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih8.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gm.release(this, this.c0);
        this.W = j69.g(null, this.W);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        prb prbVar = this.V;
        if (prbVar != null && prbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && prbVar.p0 == this) {
                prbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            boolean z = true;
            int i = 0;
            this.c0 = gm.update(0, this, this.c0, getLayout());
            this.W = j69.g(getLayout(), this.W);
            if (getLayout() == null || !(getLayout().getText() instanceof Spanned) || ((i69[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), i69.class)).length <= 0) {
                z = false;
            }
            this.a0 = z;
            if (z) {
                i = 32;
            }
            j8f.a(this, 16.0f, 8.0f, i + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = gm.update(0, this, this.c0, getLayout());
        this.W = j69.g(getLayout(), this.W);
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
