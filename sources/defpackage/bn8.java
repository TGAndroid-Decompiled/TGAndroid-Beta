package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class bn8 extends FrameLayout {
    public final qoa a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public xn8 f;
    public tl h;
    public Drawable n;

    public bn8(Context context, kqb kqbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        qoaVar.setTypeface(gl.o());
        qoaVar.setTextSize(15);
        nrb.W(qoaVar, pqb.G6, kqbVar);
        linearLayout.addView(qoaVar, que.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        nrb.X(textView, pqb.y6, kqbVar);
        textView.setLineSpacing(gl.M(2.0f), 1.0f);
        linearLayout.addView(textView, que.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, que.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, que.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232067);
        nrb.s(imageView2, pqb.M6, kqbVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, que.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(xn8 xn8Var, boolean z) {
        long longValue;
        boolean p = pdc.h(pdc.t0).p();
        ImageView imageView = this.d;
        if (p && xn8Var.a == 12 && xn8Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new tl(gl.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = cec.i(pdc.h(pdc.t0).f());
            if (i == null) {
                longValue = 0;
            } else {
                longValue = i.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            tl tlVar = this.h;
            if (tlVar != null) {
                tlVar.b();
                this.h = null;
            }
        }
        this.f = xn8Var;
        this.a.l(xn8Var.c, false);
        this.b.setText(xn8Var.d);
        this.c.setImageResource(xn8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new tl(gl.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j == 0) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232318).mutate();
                this.n = mutate;
                nrb.x(this, mutate, pqb.v6, null, PorterDuff.Mode.SRC_IN);
            }
            this.h.g(this.n, z);
            return;
        }
        this.h.j(j, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - gl.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - gl.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(pqb.w0(null, pqb.v6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(gl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), pqb.j0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        tl tlVar = this.h;
        if (tlVar != null) {
            tlVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        tl tlVar = this.h;
        if (tlVar != null) {
            tlVar.b();
        }
        super.onDetachedFromWindow();
    }
}
