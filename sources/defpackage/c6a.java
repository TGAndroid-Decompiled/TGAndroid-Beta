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
public final class c6a extends FrameLayout {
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
    public final gd9 w;
    public ValueAnimator x;
    public final k6a y;

    public c6a(k6a k6aVar, Context context) {
        super(context);
        this.y = k6aVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = pqb.i6;
        g63 g63Var = k6aVar.s;
        paint.setColor(pqb.v0(i, g63Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(sc6.M0(2131754271, null));
        int i2 = pqb.j5;
        nrb.X(textView, i2, g63Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(sc6.M0(2131751737, null));
        nrb.X(textView2, i2, g63Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        linearLayout.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        linearLayout.addView(textView, que.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, que.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
        ShapeDrawable b0 = pqb.b0(gl.M(26.0f), pqb.v0(i, g63Var));
        jrb M = nrb.M(i);
        linearLayout2.setBackground(b0);
        nrb.j(linearLayout2, b0, M, null, g63Var);
        linearLayout2.setOrientation(0);
        gd9 gd9Var = new gd9(getContext());
        this.w = gd9Var;
        gd9Var.r = true;
        gd9Var.a(2131231925, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(gd9Var);
        imageView.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        linearLayout2.addView(imageView, que.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, que.o(16, 26));
        addView(linearLayout, que.c(-2.0f, -2));
        addView(linearLayout2, que.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final c6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c6a c6aVar = this.b;
                switch (b) {
                    case 0:
                        k6a k6aVar2 = c6aVar.y;
                        y5a y5aVar = k6aVar2.P;
                        if (y5aVar.b) {
                            y5aVar.b = false;
                            k6aVar2.g(true);
                            k6aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        k6a k6aVar3 = c6aVar.y;
                        y5a y5aVar2 = k6aVar3.P;
                        if (!y5aVar2.b) {
                            y5aVar2.b = true;
                            k6aVar3.g(true);
                            k6aVar3.e();
                            return;
                        }
                        return;
                    default:
                        k6a k6aVar4 = c6aVar.y;
                        b6a b6aVar = new b6a(c6aVar, c6aVar.getContext(), k6aVar4.s);
                        k6aVar4.f = b6aVar;
                        LinearLayout linearLayout3 = c6aVar.a;
                        b6aVar.a = true;
                        ((m8) b6aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - gl.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final c6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c6a c6aVar = this.b;
                switch (b) {
                    case 0:
                        k6a k6aVar2 = c6aVar.y;
                        y5a y5aVar = k6aVar2.P;
                        if (y5aVar.b) {
                            y5aVar.b = false;
                            k6aVar2.g(true);
                            k6aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        k6a k6aVar3 = c6aVar.y;
                        y5a y5aVar2 = k6aVar3.P;
                        if (!y5aVar2.b) {
                            y5aVar2.b = true;
                            k6aVar3.g(true);
                            k6aVar3.e();
                            return;
                        }
                        return;
                    default:
                        k6a k6aVar4 = c6aVar.y;
                        b6a b6aVar = new b6a(c6aVar, c6aVar.getContext(), k6aVar4.s);
                        k6aVar4.f = b6aVar;
                        LinearLayout linearLayout3 = c6aVar.a;
                        b6aVar.a = true;
                        ((m8) b6aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - gl.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final c6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c6a c6aVar = this.b;
                switch (b) {
                    case 0:
                        k6a k6aVar2 = c6aVar.y;
                        y5a y5aVar = k6aVar2.P;
                        if (y5aVar.b) {
                            y5aVar.b = false;
                            k6aVar2.g(true);
                            k6aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        k6a k6aVar3 = c6aVar.y;
                        y5a y5aVar2 = k6aVar3.P;
                        if (!y5aVar2.b) {
                            y5aVar2.b = true;
                            k6aVar3.g(true);
                            k6aVar3.e();
                            return;
                        }
                        return;
                    default:
                        k6a k6aVar4 = c6aVar.y;
                        b6a b6aVar = new b6a(c6aVar, c6aVar.getContext(), k6aVar4.s);
                        k6aVar4.f = b6aVar;
                        LinearLayout linearLayout3 = c6aVar.a;
                        b6aVar.a = true;
                        ((m8) b6aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - gl.M(8.0f));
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
                rect = gl.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = gl.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = gl.S1(this.f, f2, f3);
                f = gl.S1(this.h, f, this.r);
                gl.W1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
