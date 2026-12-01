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
public abstract class sf0 extends FrameLayout {
    public final atb a;
    public final bc0 b;
    public final ne0 c;
    public final pf0 d;
    public final era e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public sf0(Context context, atb atbVar) {
        super(context);
        int i;
        bc0 bc0Var = new bc0((atb) null);
        this.b = bc0Var;
        this.h = new Paint(1);
        this.a = atbVar;
        View view = new View(context);
        this.r = view;
        addView(view, vxe.o(-1, -1));
        cub.h(etb.h5, atbVar, view);
        bc0Var.r = gl.M(40.0f);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(20.0f));
        addView(ne0Var);
        pf0 pf0Var = new pf0(context, (byte) 0);
        this.d = pf0Var;
        or7.i(pf0Var);
        or7.i(ne0Var);
        pf0Var.setTextSize(16);
        int i2 = etb.j5;
        cub.W(pf0Var, i2, atbVar);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        pf0Var.setGravity(i);
        addView(pf0Var);
        era eraVar = new era(context);
        this.e = eraVar;
        eraVar.setTextSize(14);
        cub.W(eraVar, i2, atbVar);
        eraVar.setGravity(ue6.a0 ? 5 : 3);
        addView(eraVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(gl.M(20.0f));
        cub.O(radioButton, etb.j7, etb.E5, atbVar);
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
        if (ue6.a0) {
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
        this.c.setLayoutParams(vxe.d(40, 40.0f, i8, f, 0.0f, f2, 0.0f));
        boolean z = ue6.a0;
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
        if (ue6.a0) {
            if (b()) {
                i6 = 105;
            } else {
                i6 = 70;
            }
            f4 = i6;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(vxe.d(-1, -2.0f, i9, f3, 0.0f, f4, 0.0f));
        boolean z2 = ue6.a0;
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
        if (ue6.a0) {
            if (b()) {
                i10 = 105;
            }
            f6 = i10;
        } else {
            f6 = 20.0f;
        }
        this.e.setLayoutParams(vxe.d(-1, -2.0f, i11, f5, 0.0f, f6, 0.0f));
        boolean z3 = ue6.a0;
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
        this.f.setLayoutParams(vxe.d(22, 22.0f, i12, f7, 0.0f, f8, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.n) {
            int v0 = etb.v0(etb.d7, this.a);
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
            if (ue6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - gl.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(gl.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        zn2 zn2Var = new zn2(2, drawable);
        drawable.setBounds(0, gl.M(1.0f), gl.M(11.0f), gl.M(12.0f));
        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(getFullHeight()), 1073741824));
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
        era eraVar = this.e;
        pf0 pf0Var = this.d;
        if (isEmpty) {
            pf0Var.setTranslationY(0.0f);
            eraVar.setVisibility(8);
        } else {
            pf0Var.setTranslationY(gl.M(-9.0f));
            eraVar.setTranslationY(gl.M(12.0f));
            eraVar.l(charSequence, false);
            eraVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (ue6.a0) {
                pf0Var.setTranslationX(gl.M(40.0f));
                eraVar.setTranslationX(gl.M(40.0f));
                return;
            }
            pf0Var.setTranslationX(gl.M(-40.0f));
            eraVar.setTranslationX(gl.M(-40.0f));
        }
    }

    public void setSubtitleColorKey(int i) {
        cub.W(this.e, i, this.a);
    }
}
