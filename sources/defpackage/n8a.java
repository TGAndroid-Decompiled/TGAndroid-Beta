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
public final class n8a extends FrameLayout {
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
    public final sf9 w;
    public ValueAnimator x;
    public final v8a y;

    public n8a(v8a v8aVar, Context context) {
        super(context);
        this.y = v8aVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = etb.i6;
        d73 d73Var = v8aVar.s;
        paint.setColor(etb.v0(i, d73Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(ue6.M0(2131754271, null));
        int i2 = etb.j5;
        cub.X(textView, i2, d73Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(ue6.M0(2131751737, null));
        cub.X(textView2, i2, d73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        linearLayout.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        linearLayout.addView(textView, vxe.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, vxe.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
        ShapeDrawable b0 = etb.b0(gl.M(26.0f), etb.v0(i, d73Var));
        ytb M = cub.M(i);
        linearLayout2.setBackground(b0);
        cub.j(linearLayout2, b0, M, null, d73Var);
        linearLayout2.setOrientation(0);
        sf9 sf9Var = new sf9(getContext());
        this.w = sf9Var;
        sf9Var.r = true;
        sf9Var.a(2131231925, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(sf9Var);
        imageView.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        linearLayout2.addView(imageView, vxe.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, vxe.o(16, 26));
        addView(linearLayout, vxe.c(-2.0f, -2));
        addView(linearLayout2, vxe.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final n8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n8a n8aVar = this.b;
                switch (b) {
                    case 0:
                        v8a v8aVar2 = n8aVar.y;
                        j8a j8aVar = v8aVar2.P;
                        if (j8aVar.b) {
                            j8aVar.b = false;
                            v8aVar2.g(true);
                            v8aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        v8a v8aVar3 = n8aVar.y;
                        j8a j8aVar2 = v8aVar3.P;
                        if (!j8aVar2.b) {
                            j8aVar2.b = true;
                            v8aVar3.g(true);
                            v8aVar3.e();
                            return;
                        }
                        return;
                    default:
                        v8a v8aVar4 = n8aVar.y;
                        m8a m8aVar = new m8a(n8aVar, n8aVar.getContext(), v8aVar4.s);
                        v8aVar4.f = m8aVar;
                        LinearLayout linearLayout3 = n8aVar.a;
                        m8aVar.a = true;
                        ((m8) m8aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - gl.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final n8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n8a n8aVar = this.b;
                switch (b) {
                    case 0:
                        v8a v8aVar2 = n8aVar.y;
                        j8a j8aVar = v8aVar2.P;
                        if (j8aVar.b) {
                            j8aVar.b = false;
                            v8aVar2.g(true);
                            v8aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        v8a v8aVar3 = n8aVar.y;
                        j8a j8aVar2 = v8aVar3.P;
                        if (!j8aVar2.b) {
                            j8aVar2.b = true;
                            v8aVar3.g(true);
                            v8aVar3.e();
                            return;
                        }
                        return;
                    default:
                        v8a v8aVar4 = n8aVar.y;
                        m8a m8aVar = new m8a(n8aVar, n8aVar.getContext(), v8aVar4.s);
                        v8aVar4.f = m8aVar;
                        LinearLayout linearLayout3 = n8aVar.a;
                        m8aVar.a = true;
                        ((m8) m8aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - gl.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final n8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n8a n8aVar = this.b;
                switch (b) {
                    case 0:
                        v8a v8aVar2 = n8aVar.y;
                        j8a j8aVar = v8aVar2.P;
                        if (j8aVar.b) {
                            j8aVar.b = false;
                            v8aVar2.g(true);
                            v8aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        v8a v8aVar3 = n8aVar.y;
                        j8a j8aVar2 = v8aVar3.P;
                        if (!j8aVar2.b) {
                            j8aVar2.b = true;
                            v8aVar3.g(true);
                            v8aVar3.e();
                            return;
                        }
                        return;
                    default:
                        v8a v8aVar4 = n8aVar.y;
                        m8a m8aVar = new m8a(n8aVar, n8aVar.getContext(), v8aVar4.s);
                        v8aVar4.f = m8aVar;
                        LinearLayout linearLayout3 = n8aVar.a;
                        m8aVar.a = true;
                        ((m8) m8aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - gl.M(8.0f));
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
