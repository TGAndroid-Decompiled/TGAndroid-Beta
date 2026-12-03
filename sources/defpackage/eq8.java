package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class eq8 extends FrameLayout {
    public final ura a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public zq8 f;
    public cm h;
    public Drawable n;

    public eq8(Context context, stb stbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        ura uraVar = new ura(context);
        this.a = uraVar;
        uraVar.setTypeface(pl.o());
        uraVar.setTextSize(15);
        uub.W(uraVar, wtb.G6, stbVar);
        linearLayout.addView(uraVar, sye.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        uub.X(textView, wtb.y6, stbVar);
        textView.setLineSpacing(pl.M(2.0f), 1.0f);
        linearLayout.addView(textView, sye.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, sye.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, sye.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232067);
        uub.s(imageView2, wtb.M6, stbVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(zq8 zq8Var, boolean z) {
        long longValue;
        boolean p = ygc.h(ygc.t0).p();
        ImageView imageView = this.d;
        if (p && zq8Var.a == 12 && zq8Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new cm(pl.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = mhc.i(ygc.h(ygc.t0).f());
            if (i == null) {
                longValue = 0;
            } else {
                longValue = i.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            cm cmVar = this.h;
            if (cmVar != null) {
                cmVar.b();
                this.h = null;
            }
        }
        this.f = zq8Var;
        this.a.l(zq8Var.c, false);
        this.b.setText(zq8Var.d);
        this.c.setImageResource(zq8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new cm(pl.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j == 0) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232318).mutate();
                this.n = mutate;
                uub.x(this, mutate, wtb.v6, null, PorterDuff.Mode.SRC_IN);
            }
            this.h.g(this.n, z);
            return;
        }
        this.h.j(j, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - pl.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - pl.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(wtb.w0(null, wtb.v6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(pl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), wtb.j0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        cm cmVar = this.h;
        if (cmVar != null) {
            cmVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        cm cmVar = this.h;
        if (cmVar != null) {
            cmVar.b();
        }
        super.onDetachedFromWindow();
    }
}
