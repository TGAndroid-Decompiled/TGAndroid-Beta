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
public final class uba extends FrameLayout {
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
    public final fj9 w;
    public ValueAnimator x;
    public final cca y;

    public uba(cca ccaVar, Context context) {
        super(context);
        this.y = ccaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = aje.c6;
        x73 x73Var = ccaVar.s;
        paint.setColor(aje.u0(i, x73Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(ki6.M0(2131754239, null));
        int i2 = aje.d5;
        cke.X(textView, i2, x73Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(ki6.M0(2131751703, null));
        cke.X(textView2, i2, x73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
        linearLayout.setPadding(0, nm.M(6.0f), 0, nm.M(6.0f));
        linearLayout.addView(textView, nqh.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, nqh.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        ShapeDrawable Z = aje.Z(nm.M(26.0f), aje.u0(i, x73Var));
        yje M = cke.M(i);
        linearLayout2.setBackground(Z);
        cke.j(linearLayout2, Z, M, null, x73Var);
        linearLayout2.setOrientation(0);
        fj9 fj9Var = new fj9(getContext());
        this.w = fj9Var;
        fj9Var.r = true;
        fj9Var.a(2131231931, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(fj9Var);
        imageView.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
        linearLayout2.addView(imageView, nqh.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230875);
        linearLayout2.addView(imageView2, nqh.o(16, 26));
        addView(linearLayout, nqh.c(-2.0f, -2));
        addView(linearLayout2, nqh.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final uba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uba ubaVar = this.b;
                switch (b) {
                    case 0:
                        cca ccaVar2 = ubaVar.y;
                        qba qbaVar = ccaVar2.S;
                        if (qbaVar.b) {
                            qbaVar.b = false;
                            ccaVar2.g(true);
                            ccaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        cca ccaVar3 = ubaVar.y;
                        qba qbaVar2 = ccaVar3.S;
                        if (!qbaVar2.b) {
                            qbaVar2.b = true;
                            ccaVar3.g(true);
                            ccaVar3.e();
                            return;
                        }
                        return;
                    default:
                        cca ccaVar4 = ubaVar.y;
                        tba tbaVar = new tba(ubaVar, ubaVar.getContext(), ccaVar4.s);
                        ccaVar4.f = tbaVar;
                        LinearLayout linearLayout3 = ubaVar.a;
                        tbaVar.a = true;
                        ((m8) tbaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - nm.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final uba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uba ubaVar = this.b;
                switch (b) {
                    case 0:
                        cca ccaVar2 = ubaVar.y;
                        qba qbaVar = ccaVar2.S;
                        if (qbaVar.b) {
                            qbaVar.b = false;
                            ccaVar2.g(true);
                            ccaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        cca ccaVar3 = ubaVar.y;
                        qba qbaVar2 = ccaVar3.S;
                        if (!qbaVar2.b) {
                            qbaVar2.b = true;
                            ccaVar3.g(true);
                            ccaVar3.e();
                            return;
                        }
                        return;
                    default:
                        cca ccaVar4 = ubaVar.y;
                        tba tbaVar = new tba(ubaVar, ubaVar.getContext(), ccaVar4.s);
                        ccaVar4.f = tbaVar;
                        LinearLayout linearLayout3 = ubaVar.a;
                        tbaVar.a = true;
                        ((m8) tbaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - nm.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final uba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uba ubaVar = this.b;
                switch (b) {
                    case 0:
                        cca ccaVar2 = ubaVar.y;
                        qba qbaVar = ccaVar2.S;
                        if (qbaVar.b) {
                            qbaVar.b = false;
                            ccaVar2.g(true);
                            ccaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        cca ccaVar3 = ubaVar.y;
                        qba qbaVar2 = ccaVar3.S;
                        if (!qbaVar2.b) {
                            qbaVar2.b = true;
                            ccaVar3.g(true);
                            ccaVar3.e();
                            return;
                        }
                        return;
                    default:
                        cca ccaVar4 = ubaVar.y;
                        tba tbaVar = new tba(ubaVar, ubaVar.getContext(), ccaVar4.s);
                        ccaVar4.f = tbaVar;
                        LinearLayout linearLayout3 = ubaVar.a;
                        tbaVar.a = true;
                        ((m8) tbaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - nm.M(8.0f));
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
                rect = nm.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = nm.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = nm.V1(this.f, f2, f3);
                f = nm.V1(this.h, f, this.r);
                nm.Z1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
