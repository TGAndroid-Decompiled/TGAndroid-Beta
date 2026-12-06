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
public abstract class lg0 extends FrameLayout {
    public final nvb a;
    public final uc0 b;
    public final gf0 c;
    public final ig0 d;
    public final tta e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public lg0(Context context, nvb nvbVar) {
        super(context);
        int i;
        uc0 uc0Var = new uc0((nvb) null);
        this.b = uc0Var;
        this.h = new Paint(1);
        this.a = nvbVar;
        View view = new View(context);
        this.r = view;
        addView(view, n0f.o(-1, -1));
        qwb.h(svb.h5, nvbVar, view);
        uc0Var.r = ul.M(40.0f);
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(20.0f));
        addView(gf0Var);
        ig0 ig0Var = new ig0(context, (byte) 0);
        this.d = ig0Var;
        yt7.i(ig0Var);
        yt7.i(gf0Var);
        ig0Var.setTextSize(16);
        int i2 = svb.j5;
        qwb.W(ig0Var, i2, nvbVar);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ig0Var.setGravity(i);
        addView(ig0Var);
        tta ttaVar = new tta(context);
        this.e = ttaVar;
        ttaVar.setTextSize(14);
        qwb.W(ttaVar, i2, nvbVar);
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        addView(ttaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(ul.M(20.0f));
        qwb.O(radioButton, svb.j7, svb.E5, nvbVar);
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
        if (fg6.a0) {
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
        this.c.setLayoutParams(n0f.d(40, 40.0f, i8, f, 0.0f, f2, 0.0f));
        boolean z = fg6.a0;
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
        if (fg6.a0) {
            if (b()) {
                i6 = 105;
            } else {
                i6 = 70;
            }
            f4 = i6;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(n0f.d(-1, -2.0f, i9, f3, 0.0f, f4, 0.0f));
        boolean z2 = fg6.a0;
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
        if (fg6.a0) {
            if (b()) {
                i10 = 105;
            }
            f6 = i10;
        } else {
            f6 = 20.0f;
        }
        this.e.setLayoutParams(n0f.d(-1, -2.0f, i11, f5, 0.0f, f6, 0.0f));
        boolean z3 = fg6.a0;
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
        this.f.setLayoutParams(n0f.d(22, 22.0f, i12, f7, 0.0f, f8, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.n) {
            int w0 = svb.w0(svb.d7, this.a);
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
            if (fg6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - ul.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(ul.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        ro2 ro2Var = new ro2(2, drawable);
        drawable.setBounds(0, ul.M(1.0f), ul.M(11.0f), ul.M(12.0f));
        spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(getFullHeight()), 1073741824));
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
        tta ttaVar = this.e;
        ig0 ig0Var = this.d;
        if (isEmpty) {
            ig0Var.setTranslationY(0.0f);
            ttaVar.setVisibility(8);
        } else {
            ig0Var.setTranslationY(ul.M(-9.0f));
            ttaVar.setTranslationY(ul.M(12.0f));
            ttaVar.l(charSequence, false);
            ttaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (fg6.a0) {
                ig0Var.setTranslationX(ul.M(40.0f));
                ttaVar.setTranslationX(ul.M(40.0f));
                return;
            }
            ig0Var.setTranslationX(ul.M(-40.0f));
            ttaVar.setTranslationX(ul.M(-40.0f));
        }
    }

    public void setSubtitleColorKey(int i) {
        qwb.W(this.e, i, this.a);
    }
}
