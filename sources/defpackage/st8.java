package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class st8 extends FrameLayout {
    public final vva a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public nu8 f;
    public om h;
    public Drawable n;

    public st8(Context context, yxb yxbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        vva vvaVar = new vva(context);
        this.a = vvaVar;
        vvaVar.setTypeface(bm.o());
        vvaVar.setTextSize(15);
        ezb.W(vvaVar, cyb.A6, yxbVar);
        linearLayout.addView(vvaVar, h3f.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        ezb.X(textView, cyb.s6, yxbVar);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(textView, h3f.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, h3f.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, h3f.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232069);
        ezb.s(imageView2, cyb.G6, yxbVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, h3f.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(nu8 nu8Var, boolean z) {
        long longValue;
        boolean p = dlc.h(dlc.t0).p();
        ImageView imageView = this.d;
        if (p && nu8Var.a == 12 && nu8Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new om(bm.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = rlc.i(dlc.h(dlc.t0).f());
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
        this.f = nu8Var;
        this.a.l(nu8Var.c, false);
        this.b.setText(nu8Var.d);
        this.c.setImageResource(nu8Var.b);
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
                ezb.x(this, mutate, cyb.p6, null, PorterDuff.Mode.SRC_IN);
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
            this.h.k(Integer.valueOf(cyb.v0(null, cyb.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), cyb.h0);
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
