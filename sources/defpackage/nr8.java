package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class nr8 extends FrameLayout {
    public final gta a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public is8 f;
    public cm h;
    public Drawable n;

    public nr8(Context context, hvb hvbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        gtaVar.setTypeface(pl.o());
        gtaVar.setTextSize(15);
        jwb.W(gtaVar, lvb.G6, hvbVar);
        linearLayout.addView(gtaVar, j0f.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        jwb.X(textView, lvb.y6, hvbVar);
        textView.setLineSpacing(pl.M(2.0f), 1.0f);
        linearLayout.addView(textView, j0f.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, j0f.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, j0f.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232067);
        jwb.s(imageView2, lvb.M6, hvbVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, j0f.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(is8 is8Var, boolean z) {
        long longValue;
        boolean p = nic.h(nic.t0).p();
        ImageView imageView = this.d;
        if (p && is8Var.a == 12 && is8Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new cm(pl.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = bjc.i(nic.h(nic.t0).f());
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
        this.f = is8Var;
        this.a.l(is8Var.c, false);
        this.b.setText(is8Var.d);
        this.c.setImageResource(is8Var.b);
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
                jwb.x(this, mutate, lvb.v6, null, PorterDuff.Mode.SRC_IN);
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
            this.h.k(Integer.valueOf(lvb.w0(null, lvb.v6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(pl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), lvb.j0);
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
