package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class jo8 extends FrameLayout {
    public final xpa a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public fp8 f;
    public ul h;
    public Drawable n;

    public jo8(Context context, trb trbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        xpaVar.setTypeface(hl.o());
        xpaVar.setTextSize(15);
        vsb.W(xpaVar, xrb.G6, trbVar);
        linearLayout.addView(xpaVar, rwe.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        vsb.X(textView, xrb.y6, trbVar);
        textView.setLineSpacing(hl.M(2.0f), 1.0f);
        linearLayout.addView(textView, rwe.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, rwe.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, rwe.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232067);
        vsb.s(imageView2, xrb.M6, trbVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, rwe.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(fp8 fp8Var, boolean z) {
        long longValue;
        boolean p = wec.h(wec.t0).p();
        ImageView imageView = this.d;
        if (p && fp8Var.a == 12 && fp8Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new ul(hl.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = jfc.i(wec.h(wec.t0).f());
            if (i == null) {
                longValue = 0;
            } else {
                longValue = i.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            ul ulVar = this.h;
            if (ulVar != null) {
                ulVar.b();
                this.h = null;
            }
        }
        this.f = fp8Var;
        this.a.l(fp8Var.c, false);
        this.b.setText(fp8Var.d);
        this.c.setImageResource(fp8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new ul(hl.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j == 0) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232318).mutate();
                this.n = mutate;
                vsb.x(this, mutate, xrb.v6, null, PorterDuff.Mode.SRC_IN);
            }
            this.h.g(this.n, z);
            return;
        }
        this.h.j(j, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - hl.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - hl.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(xrb.w0(null, xrb.v6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(hl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), xrb.j0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        ul ulVar = this.h;
        if (ulVar != null) {
            ulVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        ul ulVar = this.h;
        if (ulVar != null) {
            ulVar.b();
        }
        super.onDetachedFromWindow();
    }
}
