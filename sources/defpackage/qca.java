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
public final class qca extends FrameLayout {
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
    public final yj9 w;
    public ValueAnimator x;
    public final yca y;

    public qca(yca ycaVar, Context context) {
        super(context);
        this.y = ycaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = eyb.c6;
        s83 s83Var = ycaVar.s;
        paint.setColor(eyb.u0(i, s83Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(ii6.M0(2131754271, null));
        int i2 = eyb.d5;
        gzb.X(textView, i2, s83Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(ii6.M0(2131751739, null));
        gzb.X(textView2, i2, s83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        linearLayout.addView(textView, j3f.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, j3f.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        ShapeDrawable Y = eyb.Y(bm.M(26.0f), eyb.u0(i, s83Var));
        czb M = gzb.M(i);
        linearLayout2.setBackground(Y);
        gzb.j(linearLayout2, Y, M, null, s83Var);
        linearLayout2.setOrientation(0);
        yj9 yj9Var = new yj9(getContext());
        this.w = yj9Var;
        yj9Var.r = true;
        yj9Var.a(2131231926, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(yj9Var);
        imageView.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        linearLayout2.addView(imageView, j3f.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, j3f.o(16, 26));
        addView(linearLayout, j3f.c(-2.0f, -2));
        addView(linearLayout2, j3f.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final qca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qca qcaVar = this.b;
                switch (b) {
                    case 0:
                        yca ycaVar2 = qcaVar.y;
                        mca mcaVar = ycaVar2.P;
                        if (mcaVar.b) {
                            mcaVar.b = false;
                            ycaVar2.g(true);
                            ycaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        yca ycaVar3 = qcaVar.y;
                        mca mcaVar2 = ycaVar3.P;
                        if (!mcaVar2.b) {
                            mcaVar2.b = true;
                            ycaVar3.g(true);
                            ycaVar3.e();
                            return;
                        }
                        return;
                    default:
                        yca ycaVar4 = qcaVar.y;
                        pca pcaVar = new pca(qcaVar, qcaVar.getContext(), ycaVar4.s);
                        ycaVar4.f = pcaVar;
                        LinearLayout linearLayout3 = qcaVar.a;
                        pcaVar.a = true;
                        ((o8) pcaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final qca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qca qcaVar = this.b;
                switch (b) {
                    case 0:
                        yca ycaVar2 = qcaVar.y;
                        mca mcaVar = ycaVar2.P;
                        if (mcaVar.b) {
                            mcaVar.b = false;
                            ycaVar2.g(true);
                            ycaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        yca ycaVar3 = qcaVar.y;
                        mca mcaVar2 = ycaVar3.P;
                        if (!mcaVar2.b) {
                            mcaVar2.b = true;
                            ycaVar3.g(true);
                            ycaVar3.e();
                            return;
                        }
                        return;
                    default:
                        yca ycaVar4 = qcaVar.y;
                        pca pcaVar = new pca(qcaVar, qcaVar.getContext(), ycaVar4.s);
                        ycaVar4.f = pcaVar;
                        LinearLayout linearLayout3 = qcaVar.a;
                        pcaVar.a = true;
                        ((o8) pcaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final qca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qca qcaVar = this.b;
                switch (b) {
                    case 0:
                        yca ycaVar2 = qcaVar.y;
                        mca mcaVar = ycaVar2.P;
                        if (mcaVar.b) {
                            mcaVar.b = false;
                            ycaVar2.g(true);
                            ycaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        yca ycaVar3 = qcaVar.y;
                        mca mcaVar2 = ycaVar3.P;
                        if (!mcaVar2.b) {
                            mcaVar2.b = true;
                            ycaVar3.g(true);
                            ycaVar3.e();
                            return;
                        }
                        return;
                    default:
                        yca ycaVar4 = qcaVar.y;
                        pca pcaVar = new pca(qcaVar, qcaVar.getContext(), ycaVar4.s);
                        ycaVar4.f = pcaVar;
                        LinearLayout linearLayout3 = qcaVar.a;
                        pcaVar.a = true;
                        ((o8) pcaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f));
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
                rect = bm.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = bm.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = bm.U1(this.f, f2, f3);
                f = bm.U1(this.h, f, this.r);
                bm.Y1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
