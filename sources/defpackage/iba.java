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
public final class iba extends FrameLayout {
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
    public final si9 w;
    public ValueAnimator x;
    public final qba y;

    public iba(qba qbaVar, Context context) {
        super(context);
        this.y = qbaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = jwb.i6;
        e83 e83Var = qbaVar.s;
        paint.setColor(jwb.w0(i, e83Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(jh6.M0(2131754271, null));
        int i2 = jwb.j5;
        hxb.X(textView, i2, e83Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        textView.setPadding(am.M(12.0f), am.M(4.0f), am.M(12.0f), am.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(jh6.M0(2131751739, null));
        hxb.X(textView2, i2, e83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        textView2.setPadding(am.M(12.0f), am.M(4.0f), am.M(12.0f), am.M(4.0f));
        linearLayout.setPadding(0, am.M(6.0f), 0, am.M(6.0f));
        linearLayout.addView(textView, b1f.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, b1f.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(am.M(6.0f), 0, am.M(6.0f), 0);
        ShapeDrawable b0 = jwb.b0(am.M(26.0f), jwb.w0(i, e83Var));
        dxb M = hxb.M(i);
        linearLayout2.setBackground(b0);
        hxb.j(linearLayout2, b0, M, null, e83Var);
        linearLayout2.setOrientation(0);
        si9 si9Var = new si9(getContext());
        this.w = si9Var;
        si9Var.r = true;
        si9Var.a(2131231926, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(si9Var);
        imageView.setPadding(am.M(1.0f), am.M(1.0f), am.M(1.0f), am.M(1.0f));
        linearLayout2.addView(imageView, b1f.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230874);
        linearLayout2.addView(imageView2, b1f.o(16, 26));
        addView(linearLayout, b1f.c(-2.0f, -2));
        addView(linearLayout2, b1f.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final iba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iba ibaVar = this.b;
                switch (b) {
                    case 0:
                        qba qbaVar2 = ibaVar.y;
                        eba ebaVar = qbaVar2.P;
                        if (ebaVar.b) {
                            ebaVar.b = false;
                            qbaVar2.g(true);
                            qbaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        qba qbaVar3 = ibaVar.y;
                        eba ebaVar2 = qbaVar3.P;
                        if (!ebaVar2.b) {
                            ebaVar2.b = true;
                            qbaVar3.g(true);
                            qbaVar3.e();
                            return;
                        }
                        return;
                    default:
                        qba qbaVar4 = ibaVar.y;
                        hba hbaVar = new hba(ibaVar, ibaVar.getContext(), qbaVar4.s);
                        qbaVar4.f = hbaVar;
                        LinearLayout linearLayout3 = ibaVar.a;
                        hbaVar.a = true;
                        ((o8) hbaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - am.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final iba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iba ibaVar = this.b;
                switch (b) {
                    case 0:
                        qba qbaVar2 = ibaVar.y;
                        eba ebaVar = qbaVar2.P;
                        if (ebaVar.b) {
                            ebaVar.b = false;
                            qbaVar2.g(true);
                            qbaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        qba qbaVar3 = ibaVar.y;
                        eba ebaVar2 = qbaVar3.P;
                        if (!ebaVar2.b) {
                            ebaVar2.b = true;
                            qbaVar3.g(true);
                            qbaVar3.e();
                            return;
                        }
                        return;
                    default:
                        qba qbaVar4 = ibaVar.y;
                        hba hbaVar = new hba(ibaVar, ibaVar.getContext(), qbaVar4.s);
                        qbaVar4.f = hbaVar;
                        LinearLayout linearLayout3 = ibaVar.a;
                        hbaVar.a = true;
                        ((o8) hbaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - am.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final iba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iba ibaVar = this.b;
                switch (b) {
                    case 0:
                        qba qbaVar2 = ibaVar.y;
                        eba ebaVar = qbaVar2.P;
                        if (ebaVar.b) {
                            ebaVar.b = false;
                            qbaVar2.g(true);
                            qbaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        qba qbaVar3 = ibaVar.y;
                        eba ebaVar2 = qbaVar3.P;
                        if (!ebaVar2.b) {
                            ebaVar2.b = true;
                            qbaVar3.g(true);
                            qbaVar3.e();
                            return;
                        }
                        return;
                    default:
                        qba qbaVar4 = ibaVar.y;
                        hba hbaVar = new hba(ibaVar, ibaVar.getContext(), qbaVar4.s);
                        qbaVar4.f = hbaVar;
                        LinearLayout linearLayout3 = ibaVar.a;
                        hbaVar.a = true;
                        ((o8) hbaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - am.M(8.0f));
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
                rect = am.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = am.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = am.U1(this.f, f2, f3);
                f = am.U1(this.h, f, this.r);
                am.Y1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
