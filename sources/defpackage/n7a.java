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
public final class n7a extends FrameLayout {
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
    public final mf9 w;
    public ValueAnimator x;
    public final u7a y;

    public n7a(u7a u7aVar, Context context) {
        super(context);
        this.y = u7aVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = ave.c6;
        j63 j63Var = u7aVar.s;
        paint.setColor(ave.u0(i, j63Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(rf6.M0(2131754239, null));
        int i2 = ave.d5;
        bwe.X(textView, i2, j63Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(rf6.M0(2131751703, null));
        bwe.X(textView2, i2, j63Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(4.0f));
        linearLayout.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
        linearLayout.addView(textView, g2i.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, g2i.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
        ShapeDrawable Z = ave.Z(pm.M(26.0f), ave.u0(i, j63Var));
        xve M = bwe.M(i);
        linearLayout2.setBackground(Z);
        bwe.j(linearLayout2, Z, M, null, j63Var);
        linearLayout2.setOrientation(0);
        mf9 mf9Var = new mf9(getContext());
        this.w = mf9Var;
        mf9Var.r = true;
        mf9Var.a(2131231931, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(mf9Var);
        imageView.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
        linearLayout2.addView(imageView, g2i.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230875);
        linearLayout2.addView(imageView2, g2i.o(16, 26));
        addView(linearLayout, g2i.c(-2.0f, -2));
        addView(linearLayout2, g2i.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final n7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n7a n7aVar = this.b;
                switch (b) {
                    case 0:
                        u7a u7aVar2 = n7aVar.y;
                        j7a j7aVar = u7aVar2.S;
                        if (j7aVar.b) {
                            j7aVar.b = false;
                            u7aVar2.g(true);
                            u7aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        u7a u7aVar3 = n7aVar.y;
                        j7a j7aVar2 = u7aVar3.S;
                        if (!j7aVar2.b) {
                            j7aVar2.b = true;
                            u7aVar3.g(true);
                            u7aVar3.e();
                            return;
                        }
                        return;
                    default:
                        u7a u7aVar4 = n7aVar.y;
                        m7a m7aVar = new m7a(n7aVar, n7aVar.getContext(), u7aVar4.s);
                        u7aVar4.f = m7aVar;
                        LinearLayout linearLayout3 = n7aVar.a;
                        m7aVar.a = true;
                        ((o8) m7aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - pm.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final n7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n7a n7aVar = this.b;
                switch (b) {
                    case 0:
                        u7a u7aVar2 = n7aVar.y;
                        j7a j7aVar = u7aVar2.S;
                        if (j7aVar.b) {
                            j7aVar.b = false;
                            u7aVar2.g(true);
                            u7aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        u7a u7aVar3 = n7aVar.y;
                        j7a j7aVar2 = u7aVar3.S;
                        if (!j7aVar2.b) {
                            j7aVar2.b = true;
                            u7aVar3.g(true);
                            u7aVar3.e();
                            return;
                        }
                        return;
                    default:
                        u7a u7aVar4 = n7aVar.y;
                        m7a m7aVar = new m7a(n7aVar, n7aVar.getContext(), u7aVar4.s);
                        u7aVar4.f = m7aVar;
                        LinearLayout linearLayout3 = n7aVar.a;
                        m7aVar.a = true;
                        ((o8) m7aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - pm.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final n7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n7a n7aVar = this.b;
                switch (b) {
                    case 0:
                        u7a u7aVar2 = n7aVar.y;
                        j7a j7aVar = u7aVar2.S;
                        if (j7aVar.b) {
                            j7aVar.b = false;
                            u7aVar2.g(true);
                            u7aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        u7a u7aVar3 = n7aVar.y;
                        j7a j7aVar2 = u7aVar3.S;
                        if (!j7aVar2.b) {
                            j7aVar2.b = true;
                            u7aVar3.g(true);
                            u7aVar3.e();
                            return;
                        }
                        return;
                    default:
                        u7a u7aVar4 = n7aVar.y;
                        m7a m7aVar = new m7a(n7aVar, n7aVar.getContext(), u7aVar4.s);
                        u7aVar4.f = m7aVar;
                        LinearLayout linearLayout3 = n7aVar.a;
                        m7aVar.a = true;
                        ((o8) m7aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - pm.M(8.0f));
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
                rect = pm.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = pm.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = pm.V1(this.f, f2, f3);
                f = pm.V1(this.h, f, this.r);
                pm.Z1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
