package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class f87 extends FrameLayout {
    public final sd0 a;
    public final cg0 b;
    public final bwa c;
    public final bwa d;
    public myb e;
    public boolean f;

    public f87(Context context, final e87 e87Var, boolean z) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        int i6;
        float f5;
        float f6;
        int i7;
        int M;
        this.a = new sd0((ule) null);
        cg0 cg0Var = new cg0(getContext());
        this.b = cg0Var;
        bwa bwaVar = new bwa(getContext());
        this.c = bwaVar;
        bwa bwaVar2 = new bwa(getContext());
        this.d = bwaVar2;
        cg0Var.setRoundRadius(nm.M(23.0f));
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(cg0Var, euh.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        bwaVar.setGravity(i2);
        bwaVar.setMaxLines(1);
        ane.W(bwaVar, yle.A6, null);
        bwaVar.setTextSize(17);
        bwaVar.setTypeface(nm.o());
        boolean z2 = fj6.a0;
        if (z2) {
            f = 12.0f;
        } else {
            f = 74.0f;
        }
        if (z2) {
            f2 = 74.0f;
        } else {
            f2 = 12.0f;
        }
        addView(bwaVar, euh.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        bwaVar2.setGravity(i3);
        bwaVar2.setMaxLines(1);
        ane.W(bwaVar2, yle.s6, null);
        bwaVar2.setTextSize(14);
        boolean z3 = fj6.a0;
        if (z3) {
            f3 = 12.0f;
        } else {
            f3 = 74.0f;
        }
        if (z3) {
            f4 = 74.0f;
        } else {
            f4 = 12.0f;
        }
        addView(bwaVar2, euh.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = nm.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(qle.f(yle.xi, 16.0f));
        if (fj6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setMaxLines(1);
        textView.setPadding(M2, 0, M2, 0);
        if (z) {
            i5 = 2131754371;
        } else {
            i5 = 2131754366;
        }
        textView.setText(fj6.M0(i5, null));
        ane.X(textView, yle.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(nm.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final f87 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e87 e87Var2 = e87Var;
                f87 f87Var = this.b;
                switch (b) {
                    case 0:
                        myb mybVar = f87Var.e;
                        if (mybVar != null) {
                            ((q87) e87Var2).d(mybVar, true);
                            return;
                        }
                        return;
                    default:
                        myb mybVar2 = f87Var.e;
                        if (mybVar2 != null) {
                            ((q87) e87Var2).d(mybVar2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = fj6.a0;
        if (z4) {
            i6 = 5;
            f5 = 0.0f;
        } else {
            i6 = 3;
            f5 = 73.0f;
        }
        if (z4) {
            f6 = 73.0f;
        } else {
            f6 = 0.0f;
        }
        addView(textView, euh.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float e = nu8.e(textView, textView.getPaint()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = nm.M(16.0f);
        textView2.setBackground(yle.h0(M3, M3, M3, M3, 0, yle.v0(null, yle.c6, false), -16777216));
        if (fj6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(fj6.M0(2131751292, null));
        ane.X(textView2, yle.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(nm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final f87 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e87 e87Var2 = e87Var;
                f87 f87Var = this.b;
                switch (b) {
                    case 0:
                        myb mybVar = f87Var.e;
                        if (mybVar != null) {
                            ((q87) e87Var2).d(mybVar, true);
                            return;
                        }
                        return;
                    default:
                        myb mybVar2 = f87Var.e;
                        if (mybVar2 != null) {
                            ((q87) e87Var2).d(mybVar2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, nm.M(32.0f), fj6.a0 ? 5 : 3);
        layoutParams.topMargin = nm.M(62.0f);
        if (fj6.a0) {
            M = 0;
        } else {
            M = (int) (nm.M(79.0f) + e);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = fj6.a0 ? (int) (e + nm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public cg0 getAvatarImageView() {
        return this.b;
    }

    public myb getImporter() {
        return this.e;
    }

    public String getStatus() {
        return this.d.getText().toString();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.f) {
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i = nm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, yle.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(107.0f), 1073741824));
    }
}
