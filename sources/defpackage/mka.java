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
public final class mka extends FrameLayout {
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
    public final xq9 w;
    public ValueAnimator x;
    public final uka y;

    public mka(uka ukaVar, Context context) {
        super(context);
        this.y = ukaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = j6c.c6;
        y93 y93Var = ukaVar.s;
        paint.setColor(j6c.u0(i, y93Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(on6.M0(2131754271, null));
        int i2 = j6c.d5;
        m7c.X(textView, i2, y93Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        textView.setPadding(cm.M(12.0f), cm.M(4.0f), cm.M(12.0f), cm.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(on6.M0(2131751739, null));
        m7c.X(textView2, i2, y93Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setPadding(cm.M(12.0f), cm.M(4.0f), cm.M(12.0f), cm.M(4.0f));
        linearLayout.setPadding(0, cm.M(6.0f), 0, cm.M(6.0f));
        linearLayout.addView(textView, zdf.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, zdf.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(cm.M(6.0f), 0, cm.M(6.0f), 0);
        ShapeDrawable Y = j6c.Y(cm.M(26.0f), j6c.u0(i, y93Var));
        i7c M = m7c.M(i);
        linearLayout2.setBackground(Y);
        m7c.j(linearLayout2, Y, M, null, y93Var);
        linearLayout2.setOrientation(0);
        xq9 xq9Var = new xq9(getContext());
        this.w = xq9Var;
        xq9Var.r = true;
        xq9Var.a(2131231930, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(xq9Var);
        imageView.setPadding(cm.M(1.0f), cm.M(1.0f), cm.M(1.0f), cm.M(1.0f));
        linearLayout2.addView(imageView, zdf.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, zdf.o(16, 26));
        addView(linearLayout, zdf.c(-2.0f, -2));
        addView(linearLayout2, zdf.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final mka b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mka mkaVar = this.b;
                switch (b) {
                    case 0:
                        uka ukaVar2 = mkaVar.y;
                        ika ikaVar = ukaVar2.S;
                        if (ikaVar.b) {
                            ikaVar.b = false;
                            ukaVar2.g(true);
                            ukaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        uka ukaVar3 = mkaVar.y;
                        ika ikaVar2 = ukaVar3.S;
                        if (!ikaVar2.b) {
                            ikaVar2.b = true;
                            ukaVar3.g(true);
                            ukaVar3.e();
                            return;
                        }
                        return;
                    default:
                        uka ukaVar4 = mkaVar.y;
                        lka lkaVar = new lka(mkaVar, mkaVar.getContext(), ukaVar4.s);
                        ukaVar4.f = lkaVar;
                        LinearLayout linearLayout3 = mkaVar.a;
                        lkaVar.a = true;
                        ((o8) lkaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - cm.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final mka b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mka mkaVar = this.b;
                switch (b) {
                    case 0:
                        uka ukaVar2 = mkaVar.y;
                        ika ikaVar = ukaVar2.S;
                        if (ikaVar.b) {
                            ikaVar.b = false;
                            ukaVar2.g(true);
                            ukaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        uka ukaVar3 = mkaVar.y;
                        ika ikaVar2 = ukaVar3.S;
                        if (!ikaVar2.b) {
                            ikaVar2.b = true;
                            ukaVar3.g(true);
                            ukaVar3.e();
                            return;
                        }
                        return;
                    default:
                        uka ukaVar4 = mkaVar.y;
                        lka lkaVar = new lka(mkaVar, mkaVar.getContext(), ukaVar4.s);
                        ukaVar4.f = lkaVar;
                        LinearLayout linearLayout3 = mkaVar.a;
                        lkaVar.a = true;
                        ((o8) lkaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - cm.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final mka b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mka mkaVar = this.b;
                switch (b) {
                    case 0:
                        uka ukaVar2 = mkaVar.y;
                        ika ikaVar = ukaVar2.S;
                        if (ikaVar.b) {
                            ikaVar.b = false;
                            ukaVar2.g(true);
                            ukaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        uka ukaVar3 = mkaVar.y;
                        ika ikaVar2 = ukaVar3.S;
                        if (!ikaVar2.b) {
                            ikaVar2.b = true;
                            ukaVar3.g(true);
                            ukaVar3.e();
                            return;
                        }
                        return;
                    default:
                        uka ukaVar4 = mkaVar.y;
                        lka lkaVar = new lka(mkaVar, mkaVar.getContext(), ukaVar4.s);
                        ukaVar4.f = lkaVar;
                        LinearLayout linearLayout3 = mkaVar.a;
                        lkaVar.a = true;
                        ((o8) lkaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - cm.M(8.0f));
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
                rect = cm.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = cm.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = cm.U1(this.f, f2, f3);
                f = cm.U1(this.h, f, this.r);
                cm.Y1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
