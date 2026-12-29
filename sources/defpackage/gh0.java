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
public abstract class gh0 extends FrameLayout {
    public final ule a;
    public final sd0 b;
    public final cg0 c;
    public final eh0 d;
    public final bwa e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public gh0(Context context, ule uleVar) {
        super(context);
        int i;
        sd0 sd0Var = new sd0((ule) null);
        this.b = sd0Var;
        this.h = new Paint(1);
        this.a = uleVar;
        View view = new View(context);
        this.r = view;
        addView(view, euh.o(-1, -1));
        ane.h(yle.b5, uleVar, view);
        sd0Var.r = nm.M(40.0f);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(20.0f));
        addView(cg0Var);
        eh0 eh0Var = new eh0(context, (byte) 0);
        this.d = eh0Var;
        ex7.i(eh0Var);
        ex7.i(cg0Var);
        eh0Var.setTextSize(16);
        int i2 = yle.d5;
        ane.W(eh0Var, i2, uleVar);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        eh0Var.setGravity(i);
        addView(eh0Var);
        bwa bwaVar = new bwa(context);
        this.e = bwaVar;
        bwaVar.setTextSize(14);
        ane.W(bwaVar, i2, uleVar);
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        addView(bwaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(nm.M(20.0f));
        ane.O(radioButton, yle.d7, yle.y5, uleVar);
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
        if (fj6.a0) {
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
        this.c.setLayoutParams(euh.d(40, 40.0f, i8, f, 0.0f, f2, 0.0f));
        boolean z = fj6.a0;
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
        if (fj6.a0) {
            if (b()) {
                i6 = 105;
            } else {
                i6 = 70;
            }
            f4 = i6;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(euh.d(-1, -2.0f, i9, f3, 0.0f, f4, 0.0f));
        boolean z2 = fj6.a0;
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
        if (fj6.a0) {
            if (b()) {
                i10 = 105;
            }
            f6 = i10;
        } else {
            f6 = 20.0f;
        }
        this.e.setLayoutParams(euh.d(-1, -2.0f, i11, f5, 0.0f, f6, 0.0f));
        boolean z3 = fj6.a0;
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
        this.f.setLayoutParams(euh.d(22, 22.0f, i12, f7, 0.0f, f8, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = yle.u0(yle.X6, this.a);
            Paint paint = this.h;
            paint.setColor(u0);
            if (b()) {
                i = 105;
            } else {
                i = 70;
            }
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (fj6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - nm.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(nm.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230879);
        to2 to2Var = new to2(2, drawable);
        drawable.setBounds(0, nm.M(1.0f), nm.M(11.0f), nm.M(12.0f));
        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(getFullHeight()), 1073741824));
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
        bwa bwaVar = this.e;
        eh0 eh0Var = this.d;
        if (isEmpty) {
            eh0Var.setTranslationY(0.0f);
            bwaVar.setVisibility(8);
        } else {
            eh0Var.setTranslationY(nm.M(-9.0f));
            bwaVar.setTranslationY(nm.M(12.0f));
            bwaVar.l(charSequence, false);
            bwaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (fj6.a0) {
                eh0Var.setTranslationX(nm.M(40.0f));
                bwaVar.setTranslationX(nm.M(40.0f));
                return;
            }
            eh0Var.setTranslationX(nm.M(-40.0f));
            bwaVar.setTranslationX(nm.M(-40.0f));
        }
    }

    public void setSubtitleColorKey(int i) {
        ane.W(this.e, i, this.a);
    }
}
