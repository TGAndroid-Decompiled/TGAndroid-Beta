package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class a29 extends FrameLayout {
    public final p5b a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public w29 f;
    public pn h;
    public Drawable n;

    public a29(Context context, h8c h8cVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        p5bVar.setTypeface(cn.o());
        p5bVar.setTextSize(15);
        n9c.W(p5bVar, l8c.A6, h8cVar);
        linearLayout.addView(p5bVar, mgf.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, l8c.s6, h8cVar);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        linearLayout.addView(textView, mgf.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, mgf.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, mgf.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232074);
        n9c.s(imageView2, l8c.G6, h8cVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, mgf.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(w29 w29Var, boolean z) {
        long longValue;
        boolean p = hwc.h(hwc.w0).p();
        ImageView imageView = this.d;
        if (p && w29Var.a == 12 && w29Var.b == 2131231156) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new pn(cn.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = uwc.i(hwc.h(hwc.w0).f());
            if (i == null) {
                longValue = 0;
            } else {
                longValue = i.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            pn pnVar = this.h;
            if (pnVar != null) {
                pnVar.b();
                this.h = null;
            }
        }
        this.f = w29Var;
        this.a.l(w29Var.c, false);
        this.b.setText(w29Var.d);
        this.c.setImageResource(w29Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new pn(cn.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j == 0) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232325).mutate();
                this.n = mutate;
                n9c.x(this, mutate, l8c.p6, null, PorterDuff.Mode.SRC_IN);
            }
            this.h.g(this.n, z);
            return;
        }
        this.h.j(j, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - cn.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - cn.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(l8c.v0(null, l8c.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(cn.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), l8c.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        pn pnVar = this.h;
        if (pnVar != null) {
            pnVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        pn pnVar = this.h;
        if (pnVar != null) {
            pnVar.b();
        }
        super.onDetachedFromWindow();
    }
}
