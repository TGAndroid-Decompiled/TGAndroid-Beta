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
public final class j6a extends FrameLayout {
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
    public final qd9 w;
    public ValueAnimator x;
    public final r6a y;

    public j6a(r6a r6aVar, Context context) {
        super(context);
        this.y = r6aVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = brb.i6;
        f73 f73Var = r6aVar.s;
        paint.setColor(brb.v0(i, f73Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(nd6.M0(2131754247, null));
        int i2 = brb.j5;
        asb.X(textView, i2, f73Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        textView.setPadding(hm.L(12.0f), hm.L(4.0f), hm.L(12.0f), hm.L(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(nd6.M0(2131751713, null));
        asb.X(textView2, i2, f73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.o());
        textView2.setPadding(hm.L(12.0f), hm.L(4.0f), hm.L(12.0f), hm.L(4.0f));
        linearLayout.setPadding(0, hm.L(6.0f), 0, hm.L(6.0f));
        linearLayout.addView(textView, dve.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, dve.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(hm.L(6.0f), 0, hm.L(6.0f), 0);
        ShapeDrawable b0 = brb.b0(hm.L(26.0f), brb.v0(i, f73Var));
        wrb M = asb.M(i);
        linearLayout2.setBackground(b0);
        asb.j(linearLayout2, b0, M, null, f73Var);
        linearLayout2.setOrientation(0);
        qd9 qd9Var = new qd9(getContext());
        this.w = qd9Var;
        qd9Var.r = true;
        qd9Var.a(2131231923, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(qd9Var);
        imageView.setPadding(hm.L(1.0f), hm.L(1.0f), hm.L(1.0f), hm.L(1.0f));
        linearLayout2.addView(imageView, dve.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230872);
        linearLayout2.addView(imageView2, dve.o(16, 26));
        addView(linearLayout, dve.c(-2.0f, -2));
        addView(linearLayout2, dve.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final j6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j6a j6aVar = this.b;
                switch (b) {
                    case 0:
                        r6a r6aVar2 = j6aVar.y;
                        f6a f6aVar = r6aVar2.P;
                        if (f6aVar.b) {
                            f6aVar.b = false;
                            r6aVar2.g(true);
                            r6aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        r6a r6aVar3 = j6aVar.y;
                        f6a f6aVar2 = r6aVar3.P;
                        if (!f6aVar2.b) {
                            f6aVar2.b = true;
                            r6aVar3.g(true);
                            r6aVar3.e();
                            return;
                        }
                        return;
                    default:
                        r6a r6aVar4 = j6aVar.y;
                        i6a i6aVar = new i6a(j6aVar, j6aVar.getContext(), r6aVar4.s);
                        r6aVar4.f = i6aVar;
                        LinearLayout linearLayout3 = j6aVar.a;
                        i6aVar.a = true;
                        ((m8) i6aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - hm.L(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final j6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j6a j6aVar = this.b;
                switch (b) {
                    case 0:
                        r6a r6aVar2 = j6aVar.y;
                        f6a f6aVar = r6aVar2.P;
                        if (f6aVar.b) {
                            f6aVar.b = false;
                            r6aVar2.g(true);
                            r6aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        r6a r6aVar3 = j6aVar.y;
                        f6a f6aVar2 = r6aVar3.P;
                        if (!f6aVar2.b) {
                            f6aVar2.b = true;
                            r6aVar3.g(true);
                            r6aVar3.e();
                            return;
                        }
                        return;
                    default:
                        r6a r6aVar4 = j6aVar.y;
                        i6a i6aVar = new i6a(j6aVar, j6aVar.getContext(), r6aVar4.s);
                        r6aVar4.f = i6aVar;
                        LinearLayout linearLayout3 = j6aVar.a;
                        i6aVar.a = true;
                        ((m8) i6aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - hm.L(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final j6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j6a j6aVar = this.b;
                switch (b) {
                    case 0:
                        r6a r6aVar2 = j6aVar.y;
                        f6a f6aVar = r6aVar2.P;
                        if (f6aVar.b) {
                            f6aVar.b = false;
                            r6aVar2.g(true);
                            r6aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        r6a r6aVar3 = j6aVar.y;
                        f6a f6aVar2 = r6aVar3.P;
                        if (!f6aVar2.b) {
                            f6aVar2.b = true;
                            r6aVar3.g(true);
                            r6aVar3.e();
                            return;
                        }
                        return;
                    default:
                        r6a r6aVar4 = j6aVar.y;
                        i6a i6aVar = new i6a(j6aVar, j6aVar.getContext(), r6aVar4.s);
                        r6aVar4.f = i6aVar;
                        LinearLayout linearLayout3 = j6aVar.a;
                        i6aVar.a = true;
                        ((m8) i6aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - hm.L(8.0f));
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
                rect = hm.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = hm.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = hm.R1(this.f, f2, f3);
                f = hm.R1(this.h, f, this.r);
                hm.X1(this.e, rectF, this.r, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
