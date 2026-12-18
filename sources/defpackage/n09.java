package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class n09 extends FrameLayout {
    public final t3b a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public j19 f;
    public pm h;
    public Drawable n;

    public n09(Context context, f6c f6cVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        t3bVar.setTypeface(cm.o());
        t3bVar.setTextSize(15);
        m7c.W(t3bVar, j6c.A6, f6cVar);
        linearLayout.addView(t3bVar, zdf.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        m7c.X(textView, j6c.s6, f6cVar);
        textView.setLineSpacing(cm.M(2.0f), 1.0f);
        linearLayout.addView(textView, zdf.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, zdf.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, zdf.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232073);
        m7c.s(imageView2, j6c.G6, f6cVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, zdf.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(j19 j19Var, boolean z) {
        long longValue;
        boolean p = ztc.h(ztc.w0).p();
        ImageView imageView = this.d;
        if (p && j19Var.a == 12 && j19Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new pm(cm.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = muc.i(ztc.h(ztc.w0).f());
            if (i == null) {
                longValue = 0;
            } else {
                longValue = i.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            pm pmVar = this.h;
            if (pmVar != null) {
                pmVar.b();
                this.h = null;
            }
        }
        this.f = j19Var;
        this.a.l(j19Var.c, false);
        this.b.setText(j19Var.d);
        this.c.setImageResource(j19Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new pm(cm.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j == 0) {
            if (this.n == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232324).mutate();
                this.n = mutate;
                m7c.x(this, mutate, j6c.p6, null, PorterDuff.Mode.SRC_IN);
            }
            this.h.g(this.n, z);
            return;
        }
        this.h.j(j, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - cm.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - cm.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(j6c.v0(null, j6c.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(cm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), j6c.h0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        pm pmVar = this.h;
        if (pmVar != null) {
            pmVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        pm pmVar = this.h;
        if (pmVar != null) {
            pmVar.b();
        }
        super.onDetachedFromWindow();
    }
}
