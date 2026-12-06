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
public final class uaa extends FrameLayout {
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
    public final yh9 w;
    public ValueAnimator x;
    public final cba y;

    public uaa(cba cbaVar, Context context) {
        super(context);
        this.y = cbaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = svb.i6;
        b83 b83Var = cbaVar.s;
        paint.setColor(svb.w0(i, b83Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(fg6.M0(2131754271, null));
        int i2 = svb.j5;
        qwb.X(textView, i2, b83Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        textView.setPadding(ul.M(12.0f), ul.M(4.0f), ul.M(12.0f), ul.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(fg6.M0(2131751738, null));
        qwb.X(textView2, i2, b83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        textView2.setPadding(ul.M(12.0f), ul.M(4.0f), ul.M(12.0f), ul.M(4.0f));
        linearLayout.setPadding(0, ul.M(6.0f), 0, ul.M(6.0f));
        linearLayout.addView(textView, n0f.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, n0f.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(ul.M(6.0f), 0, ul.M(6.0f), 0);
        ShapeDrawable b0 = svb.b0(ul.M(26.0f), svb.w0(i, b83Var));
        mwb M = qwb.M(i);
        linearLayout2.setBackground(b0);
        qwb.j(linearLayout2, b0, M, null, b83Var);
        linearLayout2.setOrientation(0);
        yh9 yh9Var = new yh9(getContext());
        this.w = yh9Var;
        yh9Var.r = true;
        yh9Var.a(2131231925, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(yh9Var);
        imageView.setPadding(ul.M(1.0f), ul.M(1.0f), ul.M(1.0f), ul.M(1.0f));
        linearLayout2.addView(imageView, n0f.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, n0f.o(16, 26));
        addView(linearLayout, n0f.c(-2.0f, -2));
        addView(linearLayout2, n0f.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final uaa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uaa uaaVar = this.b;
                switch (b) {
                    case 0:
                        cba cbaVar2 = uaaVar.y;
                        qaa qaaVar = cbaVar2.P;
                        if (qaaVar.b) {
                            qaaVar.b = false;
                            cbaVar2.g(true);
                            cbaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        cba cbaVar3 = uaaVar.y;
                        qaa qaaVar2 = cbaVar3.P;
                        if (!qaaVar2.b) {
                            qaaVar2.b = true;
                            cbaVar3.g(true);
                            cbaVar3.e();
                            return;
                        }
                        return;
                    default:
                        cba cbaVar4 = uaaVar.y;
                        taa taaVar = new taa(uaaVar, uaaVar.getContext(), cbaVar4.s);
                        cbaVar4.f = taaVar;
                        LinearLayout linearLayout3 = uaaVar.a;
                        taaVar.a = true;
                        ((o8) taaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - ul.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final uaa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uaa uaaVar = this.b;
                switch (b) {
                    case 0:
                        cba cbaVar2 = uaaVar.y;
                        qaa qaaVar = cbaVar2.P;
                        if (qaaVar.b) {
                            qaaVar.b = false;
                            cbaVar2.g(true);
                            cbaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        cba cbaVar3 = uaaVar.y;
                        qaa qaaVar2 = cbaVar3.P;
                        if (!qaaVar2.b) {
                            qaaVar2.b = true;
                            cbaVar3.g(true);
                            cbaVar3.e();
                            return;
                        }
                        return;
                    default:
                        cba cbaVar4 = uaaVar.y;
                        taa taaVar = new taa(uaaVar, uaaVar.getContext(), cbaVar4.s);
                        cbaVar4.f = taaVar;
                        LinearLayout linearLayout3 = uaaVar.a;
                        taaVar.a = true;
                        ((o8) taaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - ul.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final uaa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uaa uaaVar = this.b;
                switch (b) {
                    case 0:
                        cba cbaVar2 = uaaVar.y;
                        qaa qaaVar = cbaVar2.P;
                        if (qaaVar.b) {
                            qaaVar.b = false;
                            cbaVar2.g(true);
                            cbaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        cba cbaVar3 = uaaVar.y;
                        qaa qaaVar2 = cbaVar3.P;
                        if (!qaaVar2.b) {
                            qaaVar2.b = true;
                            cbaVar3.g(true);
                            cbaVar3.e();
                            return;
                        }
                        return;
                    default:
                        cba cbaVar4 = uaaVar.y;
                        taa taaVar = new taa(uaaVar, uaaVar.getContext(), cbaVar4.s);
                        cbaVar4.f = taaVar;
                        LinearLayout linearLayout3 = uaaVar.a;
                        taaVar.a = true;
                        ((o8) taaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - ul.M(8.0f));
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
                rect = ul.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = ul.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = ul.T1(this.f, f2, f3);
                f = ul.T1(this.h, f, this.r);
                ul.X1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
