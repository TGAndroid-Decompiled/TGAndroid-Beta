package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public class dq8 extends FrameLayout {
    public final tra a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public yq8 f;
    public bm h;
    public Drawable n;

    public dq8(Context context, rtb rtbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        tra traVar = new tra(context);
        this.a = traVar;
        traVar.setTypeface(ol.o());
        traVar.setTextSize(15);
        uub.W(traVar, wtb.G6, rtbVar);
        linearLayout.addView(traVar, sye.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        uub.X(textView, wtb.y6, rtbVar);
        textView.setLineSpacing(ol.M(2.0f), 1.0f);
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
        uub.s(imageView2, wtb.M6, rtbVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(yq8 yq8Var, boolean z) {
        long longValue;
        boolean p = xgc.h(xgc.t0).p();
        ImageView imageView = this.d;
        if (p && yq8Var.a == 12 && yq8Var.b == 2131231155) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new bm(ol.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = lhc.i(xgc.h(xgc.t0).f());
            if (i == null) {
                longValue = 0;
            } else {
                longValue = i.longValue();
            }
            b(longValue, false);
        } else {
            imageView.setVisibility(0);
            bm bmVar = this.h;
            if (bmVar != null) {
                bmVar.b();
                this.h = null;
            }
        }
        this.f = yq8Var;
        this.a.l(yq8Var.c, false);
        this.b.setText(yq8Var.d);
        this.c.setImageResource(yq8Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new bm(ol.M(24.0f), 13, this, false);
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
        this.h.setBounds((getWidth() - this.h.s) - ol.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - ol.M(21.0f), (getHeight() + this.h.s) / 2);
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
            canvas.drawRect(ol.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), wtb.j0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        bm bmVar = this.h;
        if (bmVar != null) {
            bmVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        bm bmVar = this.h;
        if (bmVar != null) {
            bmVar.b();
        }
        super.onDetachedFromWindow();
    }
}
