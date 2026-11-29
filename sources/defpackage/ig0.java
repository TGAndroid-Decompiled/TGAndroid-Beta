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
public abstract class ig0 extends FrameLayout {
    public final wqb a;
    public final rc0 b;
    public final df0 c;
    public final fg0 d;
    public final yoa e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public ig0(Context context, wqb wqbVar) {
        super(context);
        int i;
        rc0 rc0Var = new rc0((wqb) null);
        this.b = rc0Var;
        this.h = new Paint(1);
        this.a = wqbVar;
        View view = new View(context);
        this.r = view;
        addView(view, dve.o(-1, -1));
        asb.h(brb.h5, wqbVar, view);
        rc0Var.r = hm.L(40.0f);
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(20.0f));
        addView(df0Var);
        fg0 fg0Var = new fg0(context, (byte) 0);
        this.d = fg0Var;
        op7.i(fg0Var);
        op7.i(df0Var);
        fg0Var.setTextSize(16);
        int i2 = brb.j5;
        asb.W(fg0Var, i2, wqbVar);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        fg0Var.setGravity(i);
        addView(fg0Var);
        yoa yoaVar = new yoa(context);
        this.e = yoaVar;
        yoaVar.setTextSize(14);
        asb.W(yoaVar, i2, wqbVar);
        yoaVar.setGravity(nd6.a0 ? 5 : 3);
        addView(yoaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(hm.L(20.0f));
        asb.O(radioButton, brb.j7, brb.E5, wqbVar);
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
        if (nd6.a0) {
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
        this.c.setLayoutParams(dve.d(40, 40.0f, i8, f, 0.0f, f2, 0.0f));
        boolean z = nd6.a0;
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
        if (nd6.a0) {
            if (b()) {
                i6 = 105;
            } else {
                i6 = 70;
            }
            f4 = i6;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(dve.d(-1, -2.0f, i9, f3, 0.0f, f4, 0.0f));
        boolean z2 = nd6.a0;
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
        if (nd6.a0) {
            if (b()) {
                i10 = 105;
            }
            f6 = i10;
        } else {
            f6 = 20.0f;
        }
        this.e.setLayoutParams(dve.d(-1, -2.0f, i11, f5, 0.0f, f6, 0.0f));
        boolean z3 = nd6.a0;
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
        this.f.setLayoutParams(dve.d(22, 22.0f, i12, f7, 0.0f, f8, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.n) {
            int v0 = brb.v0(brb.d7, this.a);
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
            if (nd6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - hm.L(a), getHeight(), paint);
            } else {
                canvas.drawRect(hm.L(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230876);
        do2 do2Var = new do2(2, drawable);
        drawable.setBounds(0, hm.L(1.0f), hm.L(11.0f), hm.L(12.0f));
        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(getFullHeight()), 1073741824));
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
        yoa yoaVar = this.e;
        fg0 fg0Var = this.d;
        if (isEmpty) {
            fg0Var.setTranslationY(0.0f);
            yoaVar.setVisibility(8);
        } else {
            fg0Var.setTranslationY(hm.L(-9.0f));
            yoaVar.setTranslationY(hm.L(12.0f));
            yoaVar.l(charSequence, false);
            yoaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (nd6.a0) {
                fg0Var.setTranslationX(hm.L(40.0f));
                yoaVar.setTranslationX(hm.L(40.0f));
                return;
            }
            fg0Var.setTranslationX(hm.L(-40.0f));
            yoaVar.setTranslationX(hm.L(-40.0f));
        }
    }

    public void setSubtitleColorKey(int i) {
        asb.W(this.e, i, this.a);
    }
}
