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
public final class jaa extends FrameLayout {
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
    public final nh9 w;
    public ValueAnimator x;
    public final raa y;

    public jaa(raa raaVar, Context context) {
        super(context);
        this.y = raaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = lvb.i6;
        w73 w73Var = raaVar.s;
        paint.setColor(lvb.v0(i, w73Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(ag6.M0(2131754271, null));
        int i2 = lvb.j5;
        jwb.X(textView, i2, w73Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setPadding(pl.M(12.0f), pl.M(4.0f), pl.M(12.0f), pl.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(ag6.M0(2131751737, null));
        jwb.X(textView2, i2, w73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setPadding(pl.M(12.0f), pl.M(4.0f), pl.M(12.0f), pl.M(4.0f));
        linearLayout.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
        linearLayout.addView(textView, j0f.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, j0f.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(pl.M(6.0f), 0, pl.M(6.0f), 0);
        ShapeDrawable b0 = lvb.b0(pl.M(26.0f), lvb.v0(i, w73Var));
        fwb M = jwb.M(i);
        linearLayout2.setBackground(b0);
        jwb.j(linearLayout2, b0, M, null, w73Var);
        linearLayout2.setOrientation(0);
        nh9 nh9Var = new nh9(getContext());
        this.w = nh9Var;
        nh9Var.r = true;
        nh9Var.a(2131231925, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(nh9Var);
        imageView.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
        linearLayout2.addView(imageView, j0f.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, j0f.o(16, 26));
        addView(linearLayout, j0f.c(-2.0f, -2));
        addView(linearLayout2, j0f.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final jaa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jaa jaaVar = this.b;
                switch (b) {
                    case 0:
                        raa raaVar2 = jaaVar.y;
                        faa faaVar = raaVar2.P;
                        if (faaVar.b) {
                            faaVar.b = false;
                            raaVar2.g(true);
                            raaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        raa raaVar3 = jaaVar.y;
                        faa faaVar2 = raaVar3.P;
                        if (!faaVar2.b) {
                            faaVar2.b = true;
                            raaVar3.g(true);
                            raaVar3.e();
                            return;
                        }
                        return;
                    default:
                        raa raaVar4 = jaaVar.y;
                        iaa iaaVar = new iaa(jaaVar, jaaVar.getContext(), raaVar4.s);
                        raaVar4.f = iaaVar;
                        LinearLayout linearLayout3 = jaaVar.a;
                        iaaVar.a = true;
                        ((n8) iaaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - pl.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final jaa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jaa jaaVar = this.b;
                switch (b) {
                    case 0:
                        raa raaVar2 = jaaVar.y;
                        faa faaVar = raaVar2.P;
                        if (faaVar.b) {
                            faaVar.b = false;
                            raaVar2.g(true);
                            raaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        raa raaVar3 = jaaVar.y;
                        faa faaVar2 = raaVar3.P;
                        if (!faaVar2.b) {
                            faaVar2.b = true;
                            raaVar3.g(true);
                            raaVar3.e();
                            return;
                        }
                        return;
                    default:
                        raa raaVar4 = jaaVar.y;
                        iaa iaaVar = new iaa(jaaVar, jaaVar.getContext(), raaVar4.s);
                        raaVar4.f = iaaVar;
                        LinearLayout linearLayout3 = jaaVar.a;
                        iaaVar.a = true;
                        ((n8) iaaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - pl.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final jaa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                jaa jaaVar = this.b;
                switch (b) {
                    case 0:
                        raa raaVar2 = jaaVar.y;
                        faa faaVar = raaVar2.P;
                        if (faaVar.b) {
                            faaVar.b = false;
                            raaVar2.g(true);
                            raaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        raa raaVar3 = jaaVar.y;
                        faa faaVar2 = raaVar3.P;
                        if (!faaVar2.b) {
                            faaVar2.b = true;
                            raaVar3.g(true);
                            raaVar3.e();
                            return;
                        }
                        return;
                    default:
                        raa raaVar4 = jaaVar.y;
                        iaa iaaVar = new iaa(jaaVar, jaaVar.getContext(), raaVar4.s);
                        raaVar4.f = iaaVar;
                        LinearLayout linearLayout3 = jaaVar.a;
                        iaaVar.a = true;
                        ((n8) iaaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - pl.M(8.0f));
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
