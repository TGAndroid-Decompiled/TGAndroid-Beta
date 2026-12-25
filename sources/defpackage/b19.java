package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class b19 extends FrameLayout {
    public final q4b a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public w19 f;
    public pn h;
    public Drawable n;

    public b19(Context context, z6c z6cVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        q4bVar.setTypeface(cn.o());
        q4bVar.setTextSize(15);
        f8c.W(q4bVar, d7c.A6, z6cVar);
        linearLayout.addView(q4bVar, eff.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, d7c.s6, z6cVar);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        linearLayout.addView(textView, eff.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, eff.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, eff.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232074);
        f8c.s(imageView2, d7c.G6, z6cVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, eff.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(w19 w19Var, boolean z) {
        long longValue;
        boolean p = yuc.h(yuc.w0).p();
        ImageView imageView = this.d;
        if (p && w19Var.a == 12 && w19Var.b == 2131231156) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new pn(cn.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = lvc.i(yuc.h(yuc.w0).f());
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
        this.f = w19Var;
        this.a.l(w19Var.c, false);
        this.b.setText(w19Var.d);
        this.c.setImageResource(w19Var.b);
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
                f8c.x(this, mutate, d7c.p6, null, PorterDuff.Mode.SRC_IN);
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
            this.h.k(Integer.valueOf(d7c.v0(null, d7c.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(cn.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), d7c.h0);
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
