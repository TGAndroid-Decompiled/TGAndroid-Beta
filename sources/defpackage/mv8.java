package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class mv8 extends FrameLayout {
    public final xxa a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public iw8 f;
    public om h;
    public Drawable n;

    public mv8(Context context, k0c k0cVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        xxaVar.setTypeface(bm.o());
        xxaVar.setTextSize(15);
        r1c.W(xxaVar, p0c.A6, k0cVar);
        linearLayout.addView(xxaVar, n6f.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        r1c.X(textView, p0c.s6, k0cVar);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(textView, n6f.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, n6f.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, n6f.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232073);
        r1c.s(imageView2, p0c.G6, k0cVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, n6f.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(iw8 iw8Var, boolean z) {
        long longValue;
        boolean p = znc.h(znc.t0).p();
        ImageView imageView = this.d;
        if (p && iw8Var.a == 12 && iw8Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new om(bm.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = moc.i(znc.h(znc.t0).f());
            if (i == null) {
                longValue = 0;
            } else {
                longValue = i.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            om omVar = this.h;
            if (omVar != null) {
                omVar.b();
                this.h = null;
            }
        }
        this.f = iw8Var;
        this.a.l(iw8Var.c, false);
        this.b.setText(iw8Var.d);
        this.c.setImageResource(iw8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new om(bm.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j == 0) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232324).mutate();
                this.n = mutate;
                r1c.x(this, mutate, p0c.p6, null, PorterDuff.Mode.SRC_IN);
            }
            this.h.g(this.n, z);
            return;
        }
        this.h.j(j, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - bm.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - bm.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(p0c.v0(null, p0c.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), p0c.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        om omVar = this.h;
        if (omVar != null) {
            omVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        om omVar = this.h;
        if (omVar != null) {
            omVar.b();
        }
        super.onDetachedFromWindow();
    }
}
