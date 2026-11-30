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
public final class j7a extends FrameLayout {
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
    public final ne9 w;
    public ValueAnimator x;
    public final r7a y;

    public j7a(r7a r7aVar, Context context) {
        super(context);
        this.y = r7aVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = xrb.i6;
        j63 j63Var = r7aVar.s;
        paint.setColor(xrb.v0(i, j63Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(xd6.M0(2131754271, null));
        int i2 = xrb.j5;
        vsb.X(textView, i2, j63Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        textView.setPadding(hl.M(12.0f), hl.M(4.0f), hl.M(12.0f), hl.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(xd6.M0(2131751737, null));
        vsb.X(textView2, i2, j63Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        textView2.setPadding(hl.M(12.0f), hl.M(4.0f), hl.M(12.0f), hl.M(4.0f));
        linearLayout.setPadding(0, hl.M(6.0f), 0, hl.M(6.0f));
        linearLayout.addView(textView, rwe.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, rwe.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(hl.M(6.0f), 0, hl.M(6.0f), 0);
        ShapeDrawable b0 = xrb.b0(hl.M(26.0f), xrb.v0(i, j63Var));
        rsb M = vsb.M(i);
        linearLayout2.setBackground(b0);
        vsb.j(linearLayout2, b0, M, null, j63Var);
        linearLayout2.setOrientation(0);
        ne9 ne9Var = new ne9(getContext());
        this.w = ne9Var;
        ne9Var.r = true;
        ne9Var.a(2131231925, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(ne9Var);
        imageView.setPadding(hl.M(1.0f), hl.M(1.0f), hl.M(1.0f), hl.M(1.0f));
        linearLayout2.addView(imageView, rwe.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, rwe.o(16, 26));
        addView(linearLayout, rwe.c(-2.0f, -2));
        addView(linearLayout2, rwe.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final j7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j7a j7aVar = this.b;
                switch (b) {
                    case 0:
                        r7a r7aVar2 = j7aVar.y;
                        f7a f7aVar = r7aVar2.P;
                        if (f7aVar.b) {
                            f7aVar.b = false;
                            r7aVar2.g(true);
                            r7aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        r7a r7aVar3 = j7aVar.y;
                        f7a f7aVar2 = r7aVar3.P;
                        if (!f7aVar2.b) {
                            f7aVar2.b = true;
                            r7aVar3.g(true);
                            r7aVar3.e();
                            return;
                        }
                        return;
                    default:
                        r7a r7aVar4 = j7aVar.y;
                        i7a i7aVar = new i7a(j7aVar, j7aVar.getContext(), r7aVar4.s);
                        r7aVar4.f = i7aVar;
                        LinearLayout linearLayout3 = j7aVar.a;
                        i7aVar.a = true;
                        ((m8) i7aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - hl.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final j7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j7a j7aVar = this.b;
                switch (b) {
                    case 0:
                        r7a r7aVar2 = j7aVar.y;
                        f7a f7aVar = r7aVar2.P;
                        if (f7aVar.b) {
                            f7aVar.b = false;
                            r7aVar2.g(true);
                            r7aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        r7a r7aVar3 = j7aVar.y;
                        f7a f7aVar2 = r7aVar3.P;
                        if (!f7aVar2.b) {
                            f7aVar2.b = true;
                            r7aVar3.g(true);
                            r7aVar3.e();
                            return;
                        }
                        return;
                    default:
                        r7a r7aVar4 = j7aVar.y;
                        i7a i7aVar = new i7a(j7aVar, j7aVar.getContext(), r7aVar4.s);
                        r7aVar4.f = i7aVar;
                        LinearLayout linearLayout3 = j7aVar.a;
                        i7aVar.a = true;
                        ((m8) i7aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - hl.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final j7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j7a j7aVar = this.b;
                switch (b) {
                    case 0:
                        r7a r7aVar2 = j7aVar.y;
                        f7a f7aVar = r7aVar2.P;
                        if (f7aVar.b) {
                            f7aVar.b = false;
                            r7aVar2.g(true);
                            r7aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        r7a r7aVar3 = j7aVar.y;
                        f7a f7aVar2 = r7aVar3.P;
                        if (!f7aVar2.b) {
                            f7aVar2.b = true;
                            r7aVar3.g(true);
                            r7aVar3.e();
                            return;
                        }
                        return;
                    default:
                        r7a r7aVar4 = j7aVar.y;
                        i7a i7aVar = new i7a(j7aVar, j7aVar.getContext(), r7aVar4.s);
                        r7aVar4.f = i7aVar;
                        LinearLayout linearLayout3 = j7aVar.a;
                        i7aVar.a = true;
                        ((m8) i7aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - hl.M(8.0f));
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
                rect = hl.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = hl.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = hl.S1(this.f, f2, f3);
                f = hl.S1(this.h, f, this.r);
                hl.W1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
