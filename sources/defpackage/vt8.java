package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class vt8 extends FrameLayout {
    public final yva a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public qu8 f;
    public om h;
    public Drawable n;

    public vt8(Context context, cyb cybVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        yva yvaVar = new yva(context);
        this.a = yvaVar;
        yvaVar.setTypeface(bm.o());
        yvaVar.setTextSize(15);
        izb.W(yvaVar, gyb.A6, cybVar);
        linearLayout.addView(yvaVar, l3f.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        izb.X(textView, gyb.s6, cybVar);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(textView, l3f.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, l3f.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, l3f.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232069);
        izb.s(imageView2, gyb.G6, cybVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, l3f.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(qu8 qu8Var, boolean z) {
        long longValue;
        boolean p = ilc.h(ilc.t0).p();
        ImageView imageView = this.d;
        if (p && qu8Var.a == 12 && qu8Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new om(bm.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = wlc.i(ilc.h(ilc.t0).f());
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
        this.f = qu8Var;
        this.a.l(qu8Var.c, false);
        this.b.setText(qu8Var.d);
        this.c.setImageResource(qu8Var.b);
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
                izb.x(this, mutate, gyb.p6, null, PorterDuff.Mode.SRC_IN);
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
            this.h.k(Integer.valueOf(gyb.v0(null, gyb.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), gyb.h0);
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
