package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class hq8 extends FrameLayout {
    public final kpa a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public ar8 f;
    public cn h;
    public Drawable n;

    public hq8(Context context, wue wueVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        kpaVar.setTypeface(pm.o());
        kpaVar.setTextSize(15);
        bwe.W(kpaVar, ave.A6, wueVar);
        linearLayout.addView(kpaVar, g2i.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, ave.s6, wueVar);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        linearLayout.addView(textView, g2i.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, g2i.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, g2i.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232074);
        bwe.s(imageView2, ave.G6, wueVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, g2i.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(ar8 ar8Var, boolean z) {
        long longValue;
        boolean p = zhf.h(zhf.w0).p();
        ImageView imageView = this.d;
        if (p && ar8Var.a == 12 && ar8Var.b == 2131231156) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new cn(pm.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = iif.i(zhf.h(zhf.w0).f());
            if (i == null) {
                longValue = 0;
            } else {
                longValue = i.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            cn cnVar = this.h;
            if (cnVar != null) {
                cnVar.b();
                this.h = null;
            }
        }
        this.f = ar8Var;
        this.a.l(ar8Var.c, false);
        this.b.setText(ar8Var.d);
        this.c.setImageResource(ar8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new cn(pm.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j == 0) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232325).mutate();
                this.n = mutate;
                bwe.x(this, mutate, ave.p6, null, PorterDuff.Mode.SRC_IN);
            }
            this.h.g(this.n, z);
            return;
        }
        this.h.j(j, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - pm.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - pm.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(ave.v0(null, ave.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(pm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), ave.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        cn cnVar = this.h;
        if (cnVar != null) {
            cnVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        cn cnVar = this.h;
        if (cnVar != null) {
            cnVar.b();
        }
        super.onDetachedFromWindow();
    }
}
