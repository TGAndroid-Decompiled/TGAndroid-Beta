package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class ur8 extends FrameLayout {
    public final tta a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public ps8 f;
    public hm h;
    public Drawable n;

    public ur8(Context context, nvb nvbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        ttaVar.setTypeface(ul.o());
        ttaVar.setTextSize(15);
        qwb.W(ttaVar, svb.G6, nvbVar);
        linearLayout.addView(ttaVar, n0f.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        qwb.X(textView, svb.y6, nvbVar);
        textView.setLineSpacing(ul.M(2.0f), 1.0f);
        linearLayout.addView(textView, n0f.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, n0f.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, n0f.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232067);
        qwb.s(imageView2, svb.M6, nvbVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(ps8 ps8Var, boolean z) {
        long longValue;
        boolean p = uic.h(uic.t0).p();
        ImageView imageView = this.d;
        if (p && ps8Var.a == 12 && ps8Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new hm(ul.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = ijc.i(uic.h(uic.t0).f());
            if (i == null) {
                longValue = 0;
            } else {
                longValue = i.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            hm hmVar = this.h;
            if (hmVar != null) {
                hmVar.b();
                this.h = null;
            }
        }
        this.f = ps8Var;
        this.a.l(ps8Var.c, false);
        this.b.setText(ps8Var.d);
        this.c.setImageResource(ps8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new hm(ul.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j == 0) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232318).mutate();
                this.n = mutate;
                qwb.x(this, mutate, svb.v6, null, PorterDuff.Mode.SRC_IN);
            }
            this.h.g(this.n, z);
            return;
        }
        this.h.j(j, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - ul.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - ul.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(svb.x0(null, svb.v6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(ul.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), svb.j0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        hm hmVar = this.h;
        if (hmVar != null) {
            hmVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        hm hmVar = this.h;
        if (hmVar != null) {
            hmVar.b();
        }
        super.onDetachedFromWindow();
    }
}
