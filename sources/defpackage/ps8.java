package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class ps8 extends FrameLayout {
    public final kua a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public kt8 f;
    public nm h;
    public Drawable n;

    public ps8(Context context, ewb ewbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        kuaVar.setTypeface(am.o());
        kuaVar.setTextSize(15);
        hxb.W(kuaVar, jwb.G6, ewbVar);
        linearLayout.addView(kuaVar, b1f.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        hxb.X(textView, jwb.y6, ewbVar);
        textView.setLineSpacing(am.M(2.0f), 1.0f);
        linearLayout.addView(textView, b1f.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, b1f.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, b1f.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232069);
        hxb.s(imageView2, jwb.M6, ewbVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, b1f.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(kt8 kt8Var, boolean z) {
        long longValue;
        boolean p = djc.h(djc.t0).p();
        ImageView imageView = this.d;
        if (p && kt8Var.a == 12 && kt8Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new nm(am.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = rjc.i(djc.h(djc.t0).f());
            if (i == null) {
                longValue = 0;
            } else {
                longValue = i.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            nm nmVar = this.h;
            if (nmVar != null) {
                nmVar.b();
                this.h = null;
            }
        }
        this.f = kt8Var;
        this.a.l(kt8Var.c, false);
        this.b.setText(kt8Var.d);
        this.c.setImageResource(kt8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new nm(am.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j == 0) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232320).mutate();
                this.n = mutate;
                hxb.x(this, mutate, jwb.v6, null, PorterDuff.Mode.SRC_IN);
            }
            this.h.g(this.n, z);
            return;
        }
        this.h.j(j, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - am.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - am.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(jwb.x0(null, jwb.v6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(am.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), jwb.j0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        nm nmVar = this.h;
        if (nmVar != null) {
            nmVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        nm nmVar = this.h;
        if (nmVar != null) {
            nmVar.b();
        }
        super.onDetachedFromWindow();
    }
}
