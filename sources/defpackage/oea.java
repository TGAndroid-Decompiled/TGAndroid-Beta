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
public final class oea extends FrameLayout {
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
    public final vl9 w;
    public ValueAnimator x;
    public final wea y;

    public oea(wea weaVar, Context context) {
        super(context);
        this.y = weaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = p0c.c6;
        n83 n83Var = weaVar.s;
        paint.setColor(p0c.u0(i, n83Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(wi6.M0(2131754271, null));
        int i2 = p0c.d5;
        r1c.X(textView, i2, n83Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(wi6.M0(2131751736, null));
        r1c.X(textView2, i2, n83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        linearLayout.addView(textView, n6f.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, n6f.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        ShapeDrawable Z = p0c.Z(bm.M(26.0f), p0c.u0(i, n83Var));
        n1c M = r1c.M(i);
        linearLayout2.setBackground(Z);
        r1c.j(linearLayout2, Z, M, null, n83Var);
        linearLayout2.setOrientation(0);
        vl9 vl9Var = new vl9(getContext());
        this.w = vl9Var;
        vl9Var.r = true;
        vl9Var.a(2131231930, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(vl9Var);
        imageView.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        linearLayout2.addView(imageView, n6f.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, n6f.o(16, 26));
        addView(linearLayout, n6f.c(-2.0f, -2));
        addView(linearLayout2, n6f.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final oea b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oea oeaVar = this.b;
                switch (b) {
                    case 0:
                        wea weaVar2 = oeaVar.y;
                        kea keaVar = weaVar2.P;
                        if (keaVar.b) {
                            keaVar.b = false;
                            weaVar2.g(true);
                            weaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        wea weaVar3 = oeaVar.y;
                        kea keaVar2 = weaVar3.P;
                        if (!keaVar2.b) {
                            keaVar2.b = true;
                            weaVar3.g(true);
                            weaVar3.e();
                            return;
                        }
                        return;
                    default:
                        wea weaVar4 = oeaVar.y;
                        nea neaVar = new nea(oeaVar, oeaVar.getContext(), weaVar4.s);
                        weaVar4.f = neaVar;
                        LinearLayout linearLayout3 = oeaVar.a;
                        neaVar.a = true;
                        ((o8) neaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final oea b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oea oeaVar = this.b;
                switch (b) {
                    case 0:
                        wea weaVar2 = oeaVar.y;
                        kea keaVar = weaVar2.P;
                        if (keaVar.b) {
                            keaVar.b = false;
                            weaVar2.g(true);
                            weaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        wea weaVar3 = oeaVar.y;
                        kea keaVar2 = weaVar3.P;
                        if (!keaVar2.b) {
                            keaVar2.b = true;
                            weaVar3.g(true);
                            weaVar3.e();
                            return;
                        }
                        return;
                    default:
                        wea weaVar4 = oeaVar.y;
                        nea neaVar = new nea(oeaVar, oeaVar.getContext(), weaVar4.s);
                        weaVar4.f = neaVar;
                        LinearLayout linearLayout3 = oeaVar.a;
                        neaVar.a = true;
                        ((o8) neaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final oea b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oea oeaVar = this.b;
                switch (b) {
                    case 0:
                        wea weaVar2 = oeaVar.y;
                        kea keaVar = weaVar2.P;
                        if (keaVar.b) {
                            keaVar.b = false;
                            weaVar2.g(true);
                            weaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        wea weaVar3 = oeaVar.y;
                        kea keaVar2 = weaVar3.P;
                        if (!keaVar2.b) {
                            keaVar2.b = true;
                            weaVar3.g(true);
                            weaVar3.e();
                            return;
                        }
                        return;
                    default:
                        wea weaVar4 = oeaVar.y;
                        nea neaVar = new nea(oeaVar, oeaVar.getContext(), weaVar4.s);
                        weaVar4.f = neaVar;
                        LinearLayout linearLayout3 = oeaVar.a;
                        neaVar.a = true;
                        ((o8) neaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - bm.M(8.0f));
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
                f2 = bm.V1(this.f, f2, f3);
                f = bm.V1(this.h, f, this.r);
                bm.Z1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
