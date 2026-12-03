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
public final class b9a extends FrameLayout {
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
    public final hg9 w;
    public ValueAnimator x;
    public final j9a y;

    public b9a(j9a j9aVar, Context context) {
        super(context);
        this.y = j9aVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = wtb.i6;
        w73 w73Var = j9aVar.s;
        paint.setColor(wtb.v0(i, w73Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(of6.M0(2131754271, null));
        int i2 = wtb.j5;
        uub.X(textView, i2, w73Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setPadding(ol.M(12.0f), ol.M(4.0f), ol.M(12.0f), ol.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(of6.M0(2131751737, null));
        uub.X(textView2, i2, w73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setPadding(ol.M(12.0f), ol.M(4.0f), ol.M(12.0f), ol.M(4.0f));
        linearLayout.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
        linearLayout.addView(textView, sye.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, sye.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(ol.M(6.0f), 0, ol.M(6.0f), 0);
        ShapeDrawable b0 = wtb.b0(ol.M(26.0f), wtb.v0(i, w73Var));
        qub M = uub.M(i);
        linearLayout2.setBackground(b0);
        uub.j(linearLayout2, b0, M, null, w73Var);
        linearLayout2.setOrientation(0);
        hg9 hg9Var = new hg9(getContext());
        this.w = hg9Var;
        hg9Var.r = true;
        hg9Var.a(2131231925, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(hg9Var);
        imageView.setPadding(ol.M(1.0f), ol.M(1.0f), ol.M(1.0f), ol.M(1.0f));
        linearLayout2.addView(imageView, sye.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, sye.o(16, 26));
        addView(linearLayout, sye.c(-2.0f, -2));
        addView(linearLayout2, sye.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final b9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b9a b9aVar = this.b;
                switch (b) {
                    case 0:
                        j9a j9aVar2 = b9aVar.y;
                        x8a x8aVar = j9aVar2.P;
                        if (x8aVar.b) {
                            x8aVar.b = false;
                            j9aVar2.g(true);
                            j9aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        j9a j9aVar3 = b9aVar.y;
                        x8a x8aVar2 = j9aVar3.P;
                        if (!x8aVar2.b) {
                            x8aVar2.b = true;
                            j9aVar3.g(true);
                            j9aVar3.e();
                            return;
                        }
                        return;
                    default:
                        j9a j9aVar4 = b9aVar.y;
                        a9a a9aVar = new a9a(b9aVar, b9aVar.getContext(), j9aVar4.s);
                        j9aVar4.f = a9aVar;
                        LinearLayout linearLayout3 = b9aVar.a;
                        a9aVar.a = true;
                        ((m8) a9aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - ol.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final b9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b9a b9aVar = this.b;
                switch (b) {
                    case 0:
                        j9a j9aVar2 = b9aVar.y;
                        x8a x8aVar = j9aVar2.P;
                        if (x8aVar.b) {
                            x8aVar.b = false;
                            j9aVar2.g(true);
                            j9aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        j9a j9aVar3 = b9aVar.y;
                        x8a x8aVar2 = j9aVar3.P;
                        if (!x8aVar2.b) {
                            x8aVar2.b = true;
                            j9aVar3.g(true);
                            j9aVar3.e();
                            return;
                        }
                        return;
                    default:
                        j9a j9aVar4 = b9aVar.y;
                        a9a a9aVar = new a9a(b9aVar, b9aVar.getContext(), j9aVar4.s);
                        j9aVar4.f = a9aVar;
                        LinearLayout linearLayout3 = b9aVar.a;
                        a9aVar.a = true;
                        ((m8) a9aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - ol.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final b9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b9a b9aVar = this.b;
                switch (b) {
                    case 0:
                        j9a j9aVar2 = b9aVar.y;
                        x8a x8aVar = j9aVar2.P;
                        if (x8aVar.b) {
                            x8aVar.b = false;
                            j9aVar2.g(true);
                            j9aVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        j9a j9aVar3 = b9aVar.y;
                        x8a x8aVar2 = j9aVar3.P;
                        if (!x8aVar2.b) {
                            x8aVar2.b = true;
                            j9aVar3.g(true);
                            j9aVar3.e();
                            return;
                        }
                        return;
                    default:
                        j9a j9aVar4 = b9aVar.y;
                        a9a a9aVar = new a9a(b9aVar, b9aVar.getContext(), j9aVar4.s);
                        j9aVar4.f = a9aVar;
                        LinearLayout linearLayout3 = b9aVar.a;
                        a9aVar.a = true;
                        ((m8) a9aVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - ol.M(8.0f));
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
                rect = ol.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = ol.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = ol.S1(this.f, f2, f3);
                f = ol.S1(this.h, f, this.r);
                ol.W1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
