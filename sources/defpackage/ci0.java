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
public abstract class ci0 extends FrameLayout {
    public final z6c a;
    public final le0 b;
    public final yg0 c;
    public final ai0 d;
    public final q4b e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public ci0(Context context, z6c z6cVar) {
        super(context);
        int i;
        le0 le0Var = new le0((z6c) null);
        this.b = le0Var;
        this.h = new Paint(1);
        this.a = z6cVar;
        View view = new View(context);
        this.r = view;
        addView(view, eff.o(-1, -1));
        f8c.h(d7c.b5, z6cVar, view);
        le0Var.r = cn.M(40.0f);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(20.0f));
        addView(yg0Var);
        ai0 ai0Var = new ai0(context, (byte) 0);
        this.d = ai0Var;
        v28.i(ai0Var);
        v28.i(yg0Var);
        ai0Var.setTextSize(16);
        int i2 = d7c.d5;
        f8c.W(ai0Var, i2, z6cVar);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ai0Var.setGravity(i);
        addView(ai0Var);
        q4b q4bVar = new q4b(context);
        this.e = q4bVar;
        q4bVar.setTextSize(14);
        f8c.W(q4bVar, i2, z6cVar);
        q4bVar.setGravity(uo6.a0 ? 5 : 3);
        addView(q4bVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(cn.M(20.0f));
        f8c.O(radioButton, d7c.d7, d7c.y5, z6cVar);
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
        if (uo6.a0) {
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
        this.c.setLayoutParams(eff.d(40, 40.0f, i8, f, 0.0f, f2, 0.0f));
        boolean z = uo6.a0;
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
        if (uo6.a0) {
            if (b()) {
                i6 = 105;
            } else {
                i6 = 70;
            }
            f4 = i6;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(eff.d(-1, -2.0f, i9, f3, 0.0f, f4, 0.0f));
        boolean z2 = uo6.a0;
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
        if (uo6.a0) {
            if (b()) {
                i10 = 105;
            }
            f6 = i10;
        } else {
            f6 = 20.0f;
        }
        this.e.setLayoutParams(eff.d(-1, -2.0f, i11, f5, 0.0f, f6, 0.0f));
        boolean z3 = uo6.a0;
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
        this.f.setLayoutParams(eff.d(22, 22.0f, i12, f7, 0.0f, f8, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = d7c.u0(d7c.X6, this.a);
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
            if (uo6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - cn.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(cn.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230879);
        nr2 nr2Var = new nr2(2, drawable);
        drawable.setBounds(0, cn.M(1.0f), cn.M(11.0f), cn.M(12.0f));
        spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(getFullHeight()), 1073741824));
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
        q4b q4bVar = this.e;
        ai0 ai0Var = this.d;
        if (isEmpty) {
            ai0Var.setTranslationY(0.0f);
            q4bVar.setVisibility(8);
        } else {
            ai0Var.setTranslationY(cn.M(-9.0f));
            q4bVar.setTranslationY(cn.M(12.0f));
            q4bVar.l(charSequence, false);
            q4bVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (uo6.a0) {
                ai0Var.setTranslationX(cn.M(40.0f));
                q4bVar.setTranslationX(cn.M(40.0f));
                return;
            }
            ai0Var.setTranslationX(cn.M(-40.0f));
            q4bVar.setTranslationX(cn.M(-40.0f));
        }
    }

    public void setSubtitleColorKey(int i) {
        f8c.W(this.e, i, this.a);
    }
}
