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
public abstract class ah0 extends FrameLayout {
    public final wue a;
    public final nd0 b;
    public final wf0 c;
    public final yg0 d;
    public final kpa e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public ah0(Context context, wue wueVar) {
        super(context);
        int i;
        nd0 nd0Var = new nd0((wue) null);
        this.b = nd0Var;
        this.h = new Paint(1);
        this.a = wueVar;
        View view = new View(context);
        this.r = view;
        addView(view, g2i.o(-1, -1));
        bwe.h(ave.b5, wueVar, view);
        nd0Var.r = pm.M(40.0f);
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(20.0f));
        addView(wf0Var);
        yg0 yg0Var = new yg0(context, (byte) 0);
        this.d = yg0Var;
        ws7.i(yg0Var);
        ws7.i(wf0Var);
        yg0Var.setTextSize(16);
        int i2 = ave.d5;
        bwe.W(yg0Var, i2, wueVar);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        yg0Var.setGravity(i);
        addView(yg0Var);
        kpa kpaVar = new kpa(context);
        this.e = kpaVar;
        kpaVar.setTextSize(14);
        bwe.W(kpaVar, i2, wueVar);
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        addView(kpaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(pm.M(20.0f));
        bwe.O(radioButton, ave.d7, ave.y5, wueVar);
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
        if (rf6.a0) {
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
        this.c.setLayoutParams(g2i.d(40, 40.0f, i8, f, 0.0f, f2, 0.0f));
        boolean z = rf6.a0;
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
        if (rf6.a0) {
            if (b()) {
                i6 = 105;
            } else {
                i6 = 70;
            }
            f4 = i6;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(g2i.d(-1, -2.0f, i9, f3, 0.0f, f4, 0.0f));
        boolean z2 = rf6.a0;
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
        if (rf6.a0) {
            if (b()) {
                i10 = 105;
            }
            f6 = i10;
        } else {
            f6 = 20.0f;
        }
        this.e.setLayoutParams(g2i.d(-1, -2.0f, i11, f5, 0.0f, f6, 0.0f));
        boolean z3 = rf6.a0;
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
        this.f.setLayoutParams(g2i.d(22, 22.0f, i12, f7, 0.0f, f8, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = ave.u0(ave.X6, this.a);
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
            if (rf6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - pm.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(pm.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230879);
        fn2 fn2Var = new fn2(2, drawable);
        drawable.setBounds(0, pm.M(1.0f), pm.M(11.0f), pm.M(12.0f));
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(getFullHeight()), 1073741824));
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
        kpa kpaVar = this.e;
        yg0 yg0Var = this.d;
        if (isEmpty) {
            yg0Var.setTranslationY(0.0f);
            kpaVar.setVisibility(8);
        } else {
            yg0Var.setTranslationY(pm.M(-9.0f));
            kpaVar.setTranslationY(pm.M(12.0f));
            kpaVar.l(charSequence, false);
            kpaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (rf6.a0) {
                yg0Var.setTranslationX(pm.M(40.0f));
                kpaVar.setTranslationX(pm.M(40.0f));
                return;
            }
            yg0Var.setTranslationX(pm.M(-40.0f));
            kpaVar.setTranslationX(pm.M(-40.0f));
        }
    }

    public void setSubtitleColorKey(int i) {
        bwe.W(this.e, i, this.a);
    }
}
