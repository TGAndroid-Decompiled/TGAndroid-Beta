package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class mt8 extends FrameLayout {
    public final hua a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public gu8 f;
    public an h;
    public Drawable n;

    public mt8(Context context, wie wieVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        hua huaVar = new hua(context);
        this.a = huaVar;
        huaVar.setTypeface(nm.o());
        huaVar.setTextSize(15);
        cke.W(huaVar, aje.A6, wieVar);
        linearLayout.addView(huaVar, nqh.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        cke.X(textView, aje.s6, wieVar);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        linearLayout.addView(textView, nqh.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, nqh.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, nqh.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232074);
        cke.s(imageView2, aje.G6, wieVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, nqh.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(gu8 gu8Var, boolean z) {
        long longValue;
        boolean p = b6f.h(b6f.w0).p();
        ImageView imageView = this.d;
        if (p && gu8Var.a == 12 && gu8Var.b == 2131231156) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new an(nm.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long h = n6f.h(b6f.h(b6f.w0).f());
            if (h == null) {
                longValue = 0;
            } else {
                longValue = h.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            an anVar = this.h;
            if (anVar != null) {
                anVar.b();
                this.h = null;
            }
        }
        this.f = gu8Var;
        this.a.l(gu8Var.c, false);
        this.b.setText(gu8Var.d);
        this.c.setImageResource(gu8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new an(nm.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j == 0) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232325).mutate();
                this.n = mutate;
                cke.x(this, mutate, aje.p6, null, PorterDuff.Mode.SRC_IN);
            }
            this.h.g(this.n, z);
            return;
        }
        this.h.j(j, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - nm.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - nm.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(aje.v0(null, aje.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(nm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), aje.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        an anVar = this.h;
        if (anVar != null) {
            anVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        an anVar = this.h;
        if (anVar != null) {
            anVar.b();
        }
        super.onDetachedFromWindow();
    }
}
