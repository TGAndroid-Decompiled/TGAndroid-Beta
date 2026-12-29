package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class ev8 extends FrameLayout {
    public final bwa a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public zv8 f;
    public an h;
    public Drawable n;

    public ev8(Context context, ule uleVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        bwaVar.setTypeface(nm.o());
        bwaVar.setTextSize(15);
        ane.W(bwaVar, yle.A6, uleVar);
        linearLayout.addView(bwaVar, euh.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        ane.X(textView, yle.s6, uleVar);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        linearLayout.addView(textView, euh.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, euh.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, euh.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232074);
        ane.s(imageView2, yle.G6, uleVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, euh.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(zv8 zv8Var, boolean z) {
        long longValue;
        boolean p = t9f.h(t9f.w0).p();
        ImageView imageView = this.d;
        if (p && zv8Var.a == 12 && zv8Var.b == 2131231156) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new an(nm.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long h = faf.h(t9f.h(t9f.w0).f());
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
        this.f = zv8Var;
        this.a.l(zv8Var.c, false);
        this.b.setText(zv8Var.d);
        this.c.setImageResource(zv8Var.b);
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
                ane.x(this, mutate, yle.p6, null, PorterDuff.Mode.SRC_IN);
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
            this.h.k(Integer.valueOf(yle.v0(null, yle.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(nm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), yle.h0);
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
