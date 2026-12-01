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
public final class m8a extends FrameLayout {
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
    public final rf9 w;
    public ValueAnimator x;
    public final u8a y;

    public m8a(u8a u8aVar, Context context) {
        super(context);
        this.y = u8aVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = ctb.i6;
        d73 d73Var = u8aVar.s;
        paint.setColor(ctb.v0(i, d73Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(ve6.M0(2131754271, null));
        int i2 = ctb.j5;
        aub.X(textView, i2, d73Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(ve6.M0(2131751737, null));
        aub.X(textView2, i2, d73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        linearLayout.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        linearLayout.addView(textView, uxe.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, uxe.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
        ShapeDrawable b0 = ctb.b0(gl.M(26.0f), ctb.v0(i, d73Var));
        wtb M = aub.M(i);
        linearLayout2.setBackground(b0);
        aub.j(linearLayout2, b0, M, null, d73Var);
        linearLayout2.setOrientation(0);
        rf9 rf9Var = new rf9(getContext());
        this.w = rf9Var;
        rf9Var.r = true;
        rf9Var.a(2131231925, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(rf9Var);
        imageView.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        linearLayout2.addView(imageView, uxe.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, uxe.o(16, 26));
        addView(linearLayout, uxe.c(-2.0f, -2));
        addView(linearLayout2, uxe.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final m8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m8a m8aVar = this.b;
                switch (b) {
                    case 0:
                        u8a u8aVar2 = m8aVar.y;
                        i8a i8aVar = u8aVar2.P;
                        if (i8aVar.b) {
                            i8aVar.b = false;
                            u8aVar2.g(true);
                            u8aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        u8a u8aVar3 = m8aVar.y;
                        i8a i8aVar2 = u8aVar3.P;
                        if (!i8aVar2.b) {
                            i8aVar2.b = true;
                            u8aVar3.g(true);
                            u8aVar3.e();
                            return;
                        }
                        return;
                    default:
                        u8a u8aVar4 = m8aVar.y;
                        l8a l8aVar = new l8a(m8aVar, m8aVar.getContext(), u8aVar4.s);
                        u8aVar4.f = l8aVar;
                        LinearLayout linearLayout3 = m8aVar.a;
                        l8aVar.a = true;
                        ((m8) l8aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - gl.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final m8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m8a m8aVar = this.b;
                switch (b) {
                    case 0:
                        u8a u8aVar2 = m8aVar.y;
                        i8a i8aVar = u8aVar2.P;
                        if (i8aVar.b) {
                            i8aVar.b = false;
                            u8aVar2.g(true);
                            u8aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        u8a u8aVar3 = m8aVar.y;
                        i8a i8aVar2 = u8aVar3.P;
                        if (!i8aVar2.b) {
                            i8aVar2.b = true;
                            u8aVar3.g(true);
                            u8aVar3.e();
                            return;
                        }
                        return;
                    default:
                        u8a u8aVar4 = m8aVar.y;
                        l8a l8aVar = new l8a(m8aVar, m8aVar.getContext(), u8aVar4.s);
                        u8aVar4.f = l8aVar;
                        LinearLayout linearLayout3 = m8aVar.a;
                        l8aVar.a = true;
                        ((m8) l8aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - gl.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final m8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m8a m8aVar = this.b;
                switch (b) {
                    case 0:
                        u8a u8aVar2 = m8aVar.y;
                        i8a i8aVar = u8aVar2.P;
                        if (i8aVar.b) {
                            i8aVar.b = false;
                            u8aVar2.g(true);
                            u8aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        u8a u8aVar3 = m8aVar.y;
                        i8a i8aVar2 = u8aVar3.P;
                        if (!i8aVar2.b) {
                            i8aVar2.b = true;
                            u8aVar3.g(true);
                            u8aVar3.e();
                            return;
                        }
                        return;
                    default:
                        u8a u8aVar4 = m8aVar.y;
                        l8a l8aVar = new l8a(m8aVar, m8aVar.getContext(), u8aVar4.s);
                        u8aVar4.f = l8aVar;
                        LinearLayout linearLayout3 = m8aVar.a;
                        l8aVar.a = true;
                        ((m8) l8aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - gl.M(8.0f));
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
