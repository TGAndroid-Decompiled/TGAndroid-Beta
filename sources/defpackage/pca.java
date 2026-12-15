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
public final class pca extends FrameLayout {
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
    public final xj9 w;
    public ValueAnimator x;
    public final xca y;

    public pca(xca xcaVar, Context context) {
        super(context);
        this.y = xcaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = cyb.c6;
        s83 s83Var = xcaVar.s;
        paint.setColor(cyb.u0(i, s83Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(hi6.M0(2131754271, null));
        int i2 = cyb.d5;
        ezb.X(textView, i2, s83Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(hi6.M0(2131751739, null));
        ezb.X(textView2, i2, s83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        linearLayout.addView(textView, h3f.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, h3f.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        ShapeDrawable Y = cyb.Y(bm.M(26.0f), cyb.u0(i, s83Var));
        azb M = ezb.M(i);
        linearLayout2.setBackground(Y);
        ezb.j(linearLayout2, Y, M, null, s83Var);
        linearLayout2.setOrientation(0);
        xj9 xj9Var = new xj9(getContext());
        this.w = xj9Var;
        xj9Var.r = true;
        xj9Var.a(2131231926, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(xj9Var);
        imageView.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        linearLayout2.addView(imageView, h3f.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, h3f.o(16, 26));
        addView(linearLayout, h3f.c(-2.0f, -2));
        addView(linearLayout2, h3f.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final pca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pca pcaVar = this.b;
                switch (b) {
                    case 0:
                        xca xcaVar2 = pcaVar.y;
                        lca lcaVar = xcaVar2.P;
                        if (lcaVar.b) {
                            lcaVar.b = false;
                            xcaVar2.g(true);
                            xcaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        xca xcaVar3 = pcaVar.y;
                        lca lcaVar2 = xcaVar3.P;
                        if (!lcaVar2.b) {
                            lcaVar2.b = true;
                            xcaVar3.g(true);
                            xcaVar3.e();
                            return;
                        }
                        return;
                    default:
                        xca xcaVar4 = pcaVar.y;
                        oca ocaVar = new oca(pcaVar, pcaVar.getContext(), xcaVar4.s);
                        xcaVar4.f = ocaVar;
                        LinearLayout linearLayout3 = pcaVar.a;
                        ocaVar.a = true;
                        ((o8) ocaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final pca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pca pcaVar = this.b;
                switch (b) {
                    case 0:
                        xca xcaVar2 = pcaVar.y;
                        lca lcaVar = xcaVar2.P;
                        if (lcaVar.b) {
                            lcaVar.b = false;
                            xcaVar2.g(true);
                            xcaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        xca xcaVar3 = pcaVar.y;
                        lca lcaVar2 = xcaVar3.P;
                        if (!lcaVar2.b) {
                            lcaVar2.b = true;
                            xcaVar3.g(true);
                            xcaVar3.e();
                            return;
                        }
                        return;
                    default:
                        xca xcaVar4 = pcaVar.y;
                        oca ocaVar = new oca(pcaVar, pcaVar.getContext(), xcaVar4.s);
                        xcaVar4.f = ocaVar;
                        LinearLayout linearLayout3 = pcaVar.a;
                        ocaVar.a = true;
                        ((o8) ocaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final pca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pca pcaVar = this.b;
                switch (b) {
                    case 0:
                        xca xcaVar2 = pcaVar.y;
                        lca lcaVar = xcaVar2.P;
                        if (lcaVar.b) {
                            lcaVar.b = false;
                            xcaVar2.g(true);
                            xcaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        xca xcaVar3 = pcaVar.y;
                        lca lcaVar2 = xcaVar3.P;
                        if (!lcaVar2.b) {
                            lcaVar2.b = true;
                            xcaVar3.g(true);
                            xcaVar3.e();
                            return;
                        }
                        return;
                    default:
                        xca xcaVar4 = pcaVar.y;
                        oca ocaVar = new oca(pcaVar, pcaVar.getContext(), xcaVar4.s);
                        xcaVar4.f = ocaVar;
                        LinearLayout linearLayout3 = pcaVar.a;
                        ocaVar.a = true;
                        ((o8) ocaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f));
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
