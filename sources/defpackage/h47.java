package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class h47 extends FrameLayout {
    public final nd0 a;
    public final wf0 b;
    public final kpa c;
    public final kpa d;
    public csb e;
    public boolean f;

    public h47(Context context, final i47 i47Var, boolean z) {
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
        this.a = new nd0((wue) null);
        wf0 wf0Var = new wf0(getContext());
        this.b = wf0Var;
        kpa kpaVar = new kpa(getContext());
        this.c = kpaVar;
        kpa kpaVar2 = new kpa(getContext());
        this.d = kpaVar2;
        wf0Var.setRoundRadius(pm.M(23.0f));
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(wf0Var, g2i.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        kpaVar.setGravity(i2);
        kpaVar.setMaxLines(1);
        bwe.W(kpaVar, ave.A6, null);
        kpaVar.setTextSize(17);
        kpaVar.setTypeface(pm.o());
        boolean z2 = rf6.a0;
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
        addView(kpaVar, g2i.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kpaVar2.setGravity(i3);
        kpaVar2.setMaxLines(1);
        bwe.W(kpaVar2, ave.s6, null);
        kpaVar2.setTextSize(14);
        boolean z3 = rf6.a0;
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
        addView(kpaVar2, g2i.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = pm.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(sue.f(ave.xi, 16.0f));
        if (rf6.a0) {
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
        textView.setText(rf6.M0(i5, null));
        bwe.X(textView, ave.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(pm.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final h47 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                i47 i47Var2 = i47Var;
                h47 h47Var = this.b;
                switch (b) {
                    case 0:
                        csb csbVar = h47Var.e;
                        if (csbVar != null) {
                            i47Var2.d(csbVar, true);
                            return;
                        }
                        return;
                    default:
                        csb csbVar2 = h47Var.e;
                        if (csbVar2 != null) {
                            i47Var2.d(csbVar2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = rf6.a0;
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
        addView(textView, g2i.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float e = qp8.e(textView, textView.getPaint()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = pm.M(16.0f);
        textView2.setBackground(ave.h0(M3, M3, M3, M3, 0, ave.v0(null, ave.c6, false), -16777216));
        if (rf6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(rf6.M0(2131751292, null));
        bwe.X(textView2, ave.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(pm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final h47 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                i47 i47Var2 = i47Var;
                h47 h47Var = this.b;
                switch (b) {
                    case 0:
                        csb csbVar = h47Var.e;
                        if (csbVar != null) {
                            i47Var2.d(csbVar, true);
                            return;
                        }
                        return;
                    default:
                        csb csbVar2 = h47Var.e;
                        if (csbVar2 != null) {
                            i47Var2.d(csbVar2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, pm.M(32.0f), rf6.a0 ? 5 : 3);
        layoutParams.topMargin = pm.M(62.0f);
        if (rf6.a0) {
            M = 0;
        } else {
            M = (int) (pm.M(79.0f) + e);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = rf6.a0 ? (int) (e + pm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public wf0 getAvatarImageView() {
        return this.b;
    }

    public csb getImporter() {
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
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(107.0f), 1073741824));
    }
}
