package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.RadioButton;
public abstract class fg0 extends FrameLayout {
    public final rtb a;
    public final oc0 b;
    public final af0 c;
    public final cg0 d;
    public final tra e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public fg0(Context context, rtb rtbVar) {
        super(context);
        int i;
        oc0 oc0Var = new oc0((rtb) null);
        this.b = oc0Var;
        this.h = new Paint(1);
        this.a = rtbVar;
        View view = new View(context);
        this.r = view;
        addView(view, sye.o(-1, -1));
        uub.h(wtb.h5, rtbVar, view);
        oc0Var.r = ol.M(40.0f);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(20.0f));
        addView(af0Var);
        cg0 cg0Var = new cg0(context, (byte) 0);
        this.d = cg0Var;
        ds7.i(cg0Var);
        ds7.i(af0Var);
        cg0Var.setTextSize(16);
        int i2 = wtb.j5;
        uub.W(cg0Var, i2, rtbVar);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        cg0Var.setGravity(i);
        addView(cg0Var);
        tra traVar = new tra(context);
        this.e = traVar;
        traVar.setTextSize(14);
        uub.W(traVar, i2, rtbVar);
        traVar.setGravity(of6.a0 ? 5 : 3);
        addView(traVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(ol.M(20.0f));
        uub.O(radioButton, wtb.j7, wtb.E5, rtbVar);
        addView(radioButton);
        d();
        if (!b()) {
            radioButton.setVisibility(8);
        }
    }

    public int a() {
        return 0;
    }

    public boolean b() {
        return false;
    }

    public void c(boolean z, boolean z2) {
        RadioButton radioButton = this.f;
        if (radioButton.getVisibility() == 0) {
            radioButton.a(z, true);
        }
    }

    public void d() {
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        float f5;
        float f6;
        float f7;
        float f8;
        int i6;
        int i7 = 3;
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        int i8 = i | 16;
        if (b()) {
            f = 53.0f;
        } else {
            f = 16.0f;
        }
        if (b()) {
            f2 = 53.0f;
        } else {
            f2 = 16.0f;
        }
        this.c.setLayoutParams(sye.d(40, 40.0f, i8, f, 0.0f, f2, 0.0f));
        boolean z = of6.a0;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i9 = i2 | 16;
        int i10 = 70;
        if (z) {
            f3 = 20.0f;
        } else {
            if (b()) {
                i3 = 105;
            } else {
                i3 = 70;
            }
            f3 = i3;
        }
        if (of6.a0) {
            if (b()) {
                i6 = 105;
            } else {
                i6 = 70;
            }
            f4 = i6;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(sye.d(-1, -2.0f, i9, f3, 0.0f, f4, 0.0f));
        boolean z2 = of6.a0;
        if (z2) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i11 = i4 | 16;
        if (z2) {
            f5 = 20.0f;
        } else {
            if (b()) {
                i5 = 105;
            } else {
                i5 = 70;
            }
            f5 = i5;
        }
        if (of6.a0) {
            if (b()) {
                i10 = 105;
            }
            f6 = i10;
        } else {
            f6 = 20.0f;
        }
        this.e.setLayoutParams(sye.d(-1, -2.0f, i11, f5, 0.0f, f6, 0.0f));
        boolean z3 = of6.a0;
        if (z3) {
            i7 = 5;
        }
        int i12 = i7 | 16;
        if (z3) {
            f7 = 15.0f;
        } else {
            f7 = 20.0f;
        }
        if (z3) {
            f8 = 20.0f;
        } else {
            f8 = 15.0f;
        }
        this.f.setLayoutParams(sye.d(22, 22.0f, i12, f7, 0.0f, f8, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.n) {
            int v0 = wtb.v0(wtb.d7, this.a);
            Paint paint = this.h;
            paint.setColor(v0);
            if (b()) {
                i = 105;
            } else {
                i = 70;
            }
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (of6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - ol.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(ol.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        mo2 mo2Var = new mo2(2, drawable);
        drawable.setBounds(0, ol.M(1.0f), ol.M(11.0f), ol.M(12.0f));
        spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(getFullHeight()), 1073741824));
    }

    public void setCellBackgroundVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.r.setVisibility(i);
    }

    public void setDivider(boolean z) {
        this.n = z;
        invalidate();
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        tra traVar = this.e;
        cg0 cg0Var = this.d;
        if (isEmpty) {
            cg0Var.setTranslationY(0.0f);
            traVar.setVisibility(8);
        } else {
            cg0Var.setTranslationY(ol.M(-9.0f));
            traVar.setTranslationY(ol.M(12.0f));
            traVar.l(charSequence, false);
            traVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (of6.a0) {
                cg0Var.setTranslationX(ol.M(40.0f));
                traVar.setTranslationX(ol.M(40.0f));
                return;
            }
            cg0Var.setTranslationX(ol.M(-40.0f));
            traVar.setTranslationX(ol.M(-40.0f));
        }
    }

    public void setSubtitleColorKey(int i) {
        uub.W(this.e, i, this.a);
    }
}
