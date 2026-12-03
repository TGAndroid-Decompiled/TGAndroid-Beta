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
public final class c9a extends FrameLayout {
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
    public final ig9 w;
    public ValueAnimator x;
    public final k9a y;

    public c9a(k9a k9aVar, Context context) {
        super(context);
        this.y = k9aVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = wtb.i6;
        x73 x73Var = k9aVar.s;
        paint.setColor(wtb.v0(i, x73Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(qf6.M0(2131754271, null));
        int i2 = wtb.j5;
        uub.X(textView, i2, x73Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setPadding(pl.M(12.0f), pl.M(4.0f), pl.M(12.0f), pl.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(qf6.M0(2131751737, null));
        uub.X(textView2, i2, x73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setPadding(pl.M(12.0f), pl.M(4.0f), pl.M(12.0f), pl.M(4.0f));
        linearLayout.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
        linearLayout.addView(textView, sye.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, sye.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(pl.M(6.0f), 0, pl.M(6.0f), 0);
        ShapeDrawable b0 = wtb.b0(pl.M(26.0f), wtb.v0(i, x73Var));
        qub M = uub.M(i);
        linearLayout2.setBackground(b0);
        uub.j(linearLayout2, b0, M, null, x73Var);
        linearLayout2.setOrientation(0);
        ig9 ig9Var = new ig9(getContext());
        this.w = ig9Var;
        ig9Var.r = true;
        ig9Var.a(2131231925, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(ig9Var);
        imageView.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
        linearLayout2.addView(imageView, sye.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, sye.o(16, 26));
        addView(linearLayout, sye.c(-2.0f, -2));
        addView(linearLayout2, sye.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final c9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c9a c9aVar = this.b;
                switch (b) {
                    case 0:
                        k9a k9aVar2 = c9aVar.y;
                        y8a y8aVar = k9aVar2.P;
                        if (y8aVar.b) {
                            y8aVar.b = false;
                            k9aVar2.g(true);
                            k9aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        k9a k9aVar3 = c9aVar.y;
                        y8a y8aVar2 = k9aVar3.P;
                        if (!y8aVar2.b) {
                            y8aVar2.b = true;
                            k9aVar3.g(true);
                            k9aVar3.e();
                            return;
                        }
                        return;
                    default:
                        k9a k9aVar4 = c9aVar.y;
                        b9a b9aVar = new b9a(c9aVar, c9aVar.getContext(), k9aVar4.s);
                        k9aVar4.f = b9aVar;
                        LinearLayout linearLayout3 = c9aVar.a;
                        b9aVar.a = true;
                        ((m8) b9aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - pl.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final c9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c9a c9aVar = this.b;
                switch (b) {
                    case 0:
                        k9a k9aVar2 = c9aVar.y;
                        y8a y8aVar = k9aVar2.P;
                        if (y8aVar.b) {
                            y8aVar.b = false;
                            k9aVar2.g(true);
                            k9aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        k9a k9aVar3 = c9aVar.y;
                        y8a y8aVar2 = k9aVar3.P;
                        if (!y8aVar2.b) {
                            y8aVar2.b = true;
                            k9aVar3.g(true);
                            k9aVar3.e();
                            return;
                        }
                        return;
                    default:
                        k9a k9aVar4 = c9aVar.y;
                        b9a b9aVar = new b9a(c9aVar, c9aVar.getContext(), k9aVar4.s);
                        k9aVar4.f = b9aVar;
                        LinearLayout linearLayout3 = c9aVar.a;
                        b9aVar.a = true;
                        ((m8) b9aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - pl.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final c9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c9a c9aVar = this.b;
                switch (b) {
                    case 0:
                        k9a k9aVar2 = c9aVar.y;
                        y8a y8aVar = k9aVar2.P;
                        if (y8aVar.b) {
                            y8aVar.b = false;
                            k9aVar2.g(true);
                            k9aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        k9a k9aVar3 = c9aVar.y;
                        y8a y8aVar2 = k9aVar3.P;
                        if (!y8aVar2.b) {
                            y8aVar2.b = true;
                            k9aVar3.g(true);
                            k9aVar3.e();
                            return;
                        }
                        return;
                    default:
                        k9a k9aVar4 = c9aVar.y;
                        b9a b9aVar = new b9a(c9aVar, c9aVar.getContext(), k9aVar4.s);
                        k9aVar4.f = b9aVar;
                        LinearLayout linearLayout3 = c9aVar.a;
                        b9aVar.a = true;
                        ((m8) b9aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - pl.M(8.0f));
                        return;
                }
            }
        });
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Rect rect;
        float f;
        if (this.y.U) {
            boolean z = this.s;
            TextView textView = this.d;
            float f2 = 0.5f;
            TextView textView2 = this.c;
            if (!z) {
                rect = pl.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = pl.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = pl.T1(this.f, f2, f3);
                f = pl.T1(this.h, f, this.r);
                pl.X1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
