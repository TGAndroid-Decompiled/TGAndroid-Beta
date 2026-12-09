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
public abstract class qg0 extends FrameLayout {
    public final iwb a;
    public final zc0 b;
    public final lf0 c;
    public final ng0 d;
    public final qua e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public qg0(Context context, iwb iwbVar) {
        super(context);
        int i;
        zc0 zc0Var = new zc0((iwb) null);
        this.b = zc0Var;
        this.h = new Paint(1);
        this.a = iwbVar;
        View view = new View(context);
        this.r = view;
        addView(view, k1f.o(-1, -1));
        lxb.h(nwb.h5, iwbVar, view);
        zc0Var.r = bm.M(40.0f);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(20.0f));
        addView(lf0Var);
        ng0 ng0Var = new ng0(context, (byte) 0);
        this.d = ng0Var;
        dv7.i(ng0Var);
        dv7.i(lf0Var);
        ng0Var.setTextSize(16);
        int i2 = nwb.j5;
        lxb.W(ng0Var, i2, iwbVar);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ng0Var.setGravity(i);
        addView(ng0Var);
        qua quaVar = new qua(context);
        this.e = quaVar;
        quaVar.setTextSize(14);
        lxb.W(quaVar, i2, iwbVar);
        quaVar.setGravity(kh6.a0 ? 5 : 3);
        addView(quaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(bm.M(20.0f));
        lxb.O(radioButton, nwb.j7, nwb.E5, iwbVar);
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
        if (kh6.a0) {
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
        this.c.setLayoutParams(k1f.d(40, 40.0f, i8, f, 0.0f, f2, 0.0f));
        boolean z = kh6.a0;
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
        if (kh6.a0) {
            if (b()) {
                i6 = 105;
            } else {
                i6 = 70;
            }
            f4 = i6;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(k1f.d(-1, -2.0f, i9, f3, 0.0f, f4, 0.0f));
        boolean z2 = kh6.a0;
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
        if (kh6.a0) {
            if (b()) {
                i10 = 105;
            }
            f6 = i10;
        } else {
            f6 = 20.0f;
        }
        this.e.setLayoutParams(k1f.d(-1, -2.0f, i11, f5, 0.0f, f6, 0.0f));
        boolean z3 = kh6.a0;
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
        this.f.setLayoutParams(k1f.d(22, 22.0f, i12, f7, 0.0f, f8, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.n) {
            int w0 = nwb.w0(nwb.d7, this.a);
            Paint paint = this.h;
            paint.setColor(w0);
            if (b()) {
                i = 105;
            } else {
                i = 70;
            }
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (kh6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(bm.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        wo2 wo2Var = new wo2(2, drawable);
        drawable.setBounds(0, bm.M(1.0f), bm.M(11.0f), bm.M(12.0f));
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(getFullHeight()), 1073741824));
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
        qua quaVar = this.e;
        ng0 ng0Var = this.d;
        if (isEmpty) {
            ng0Var.setTranslationY(0.0f);
            quaVar.setVisibility(8);
        } else {
            ng0Var.setTranslationY(bm.M(-9.0f));
            quaVar.setTranslationY(bm.M(12.0f));
            quaVar.l(charSequence, false);
            quaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (kh6.a0) {
                ng0Var.setTranslationX(bm.M(40.0f));
                quaVar.setTranslationX(bm.M(40.0f));
                return;
            }
            ng0Var.setTranslationX(bm.M(-40.0f));
            quaVar.setTranslationX(bm.M(-40.0f));
        }
    }

    public void setSubtitleColorKey(int i) {
        lxb.W(this.e, i, this.a);
    }
}
