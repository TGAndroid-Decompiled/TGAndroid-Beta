package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class pt8 extends FrameLayout {
    public final sva a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public ku8 f;
    public om h;
    public Drawable n;

    public pt8(Context context, rxb rxbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        sva svaVar = new sva(context);
        this.a = svaVar;
        svaVar.setTypeface(bm.o());
        svaVar.setTextSize(15);
        xyb.W(svaVar, vxb.A6, rxbVar);
        linearLayout.addView(svaVar, x2f.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        xyb.X(textView, vxb.s6, rxbVar);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(textView, x2f.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, x2f.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, x2f.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232069);
        xyb.s(imageView2, vxb.G6, rxbVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, x2f.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(ku8 ku8Var, boolean z) {
        long longValue;
        boolean p = wkc.h(wkc.t0).p();
        ImageView imageView = this.d;
        if (p && ku8Var.a == 12 && ku8Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new om(bm.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = klc.i(wkc.h(wkc.t0).f());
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
        this.f = ku8Var;
        this.a.l(ku8Var.c, false);
        this.b.setText(ku8Var.d);
        this.c.setImageResource(ku8Var.b);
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
                Drawable mutate = getContext().getResources().getDrawable(2131232320).mutate();
                this.n = mutate;
                xyb.x(this, mutate, vxb.p6, null, PorterDuff.Mode.SRC_IN);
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
            this.h.k(Integer.valueOf(vxb.v0(null, vxb.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), vxb.h0);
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
