package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ema extends FrameLayout {
    public final LinearLayout a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final RectF e;
    public float f;
    public float h;
    public final RectF n;
    public float r;
    public boolean s;
    public final ps9 w;
    public ValueAnimator x;
    public final mma y;

    public ema(mma mmaVar, Context context) {
        super(context);
        this.y = mmaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = l8c.c6;
        cb3 cb3Var = mmaVar.s;
        paint.setColor(l8c.u0(i, cb3Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(xo6.M0(2131754239, null));
        int i2 = l8c.d5;
        n9c.X(textView, i2, cb3Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), cn.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(xo6.M0(2131751703, null));
        n9c.X(textView2, i2, cb3Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), cn.M(4.0f));
        linearLayout.setPadding(0, cn.M(6.0f), 0, cn.M(6.0f));
        linearLayout.addView(textView, mgf.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, mgf.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(cn.M(6.0f), 0, cn.M(6.0f), 0);
        ShapeDrawable Z = l8c.Z(cn.M(26.0f), l8c.u0(i, cb3Var));
        j9c M = n9c.M(i);
        linearLayout2.setBackground(Z);
        n9c.j(linearLayout2, Z, M, null, cb3Var);
        linearLayout2.setOrientation(0);
        ps9 ps9Var = new ps9(getContext());
        this.w = ps9Var;
        ps9Var.r = true;
        ps9Var.a(2131231931, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(ps9Var);
        imageView.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
        linearLayout2.addView(imageView, mgf.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230875);
        linearLayout2.addView(imageView2, mgf.o(16, 26));
        addView(linearLayout, mgf.c(-2.0f, -2));
        addView(linearLayout2, mgf.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final ema b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ema emaVar = this.b;
                switch (b) {
                    case 0:
                        mma mmaVar2 = emaVar.y;
                        ama amaVar = mmaVar2.S;
                        if (amaVar.b) {
                            amaVar.b = false;
                            mmaVar2.g(true);
                            mmaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        mma mmaVar3 = emaVar.y;
                        ama amaVar2 = mmaVar3.S;
                        if (!amaVar2.b) {
                            amaVar2.b = true;
                            mmaVar3.g(true);
                            mmaVar3.e();
                            return;
                        }
                        return;
                    default:
                        mma mmaVar4 = emaVar.y;
                        dma dmaVar = new dma(emaVar, emaVar.getContext(), mmaVar4.s);
                        mmaVar4.f = dmaVar;
                        LinearLayout linearLayout3 = emaVar.a;
                        dmaVar.a = true;
                        ((o8) dmaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - cn.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ema b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ema emaVar = this.b;
                switch (b) {
                    case 0:
                        mma mmaVar2 = emaVar.y;
                        ama amaVar = mmaVar2.S;
                        if (amaVar.b) {
                            amaVar.b = false;
                            mmaVar2.g(true);
                            mmaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        mma mmaVar3 = emaVar.y;
                        ama amaVar2 = mmaVar3.S;
                        if (!amaVar2.b) {
                            amaVar2.b = true;
                            mmaVar3.g(true);
                            mmaVar3.e();
                            return;
                        }
                        return;
                    default:
                        mma mmaVar4 = emaVar.y;
                        dma dmaVar = new dma(emaVar, emaVar.getContext(), mmaVar4.s);
                        mmaVar4.f = dmaVar;
                        LinearLayout linearLayout3 = emaVar.a;
                        dmaVar.a = true;
                        ((o8) dmaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - cn.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final ema b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ema emaVar = this.b;
                switch (b) {
                    case 0:
                        mma mmaVar2 = emaVar.y;
                        ama amaVar = mmaVar2.S;
                        if (amaVar.b) {
                            amaVar.b = false;
                            mmaVar2.g(true);
                            mmaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        mma mmaVar3 = emaVar.y;
                        ama amaVar2 = mmaVar3.S;
                        if (!amaVar2.b) {
                            amaVar2.b = true;
                            mmaVar3.g(true);
                            mmaVar3.e();
                            return;
                        }
                        return;
                    default:
                        mma mmaVar4 = emaVar.y;
                        dma dmaVar = new dma(emaVar, emaVar.getContext(), mmaVar4.s);
                        mmaVar4.f = dmaVar;
                        LinearLayout linearLayout3 = emaVar.a;
                        dmaVar.a = true;
                        ((o8) dmaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - cn.M(8.0f));
                        return;
                }
            }
        });
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Rect rect;
        float f;
        if (this.y.a0) {
            boolean z = this.s;
            TextView textView = this.d;
            float f2 = 0.5f;
            TextView textView2 = this.c;
            if (!z) {
                rect = cn.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = cn.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = cn.V1(this.f, f2, f3);
                f = cn.V1(this.h, f, this.r);
                cn.Z1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
