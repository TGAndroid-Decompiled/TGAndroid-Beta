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
    public final yxb a;
    public final ad0 b;
    public final mf0 c;
    public final og0 d;
    public final vva e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public qg0(Context context, yxb yxbVar) {
        super(context);
        int i;
        ad0 ad0Var = new ad0((yxb) null);
        this.b = ad0Var;
        this.h = new Paint(1);
        this.a = yxbVar;
        View view = new View(context);
        this.r = view;
        addView(view, h3f.o(-1, -1));
        ezb.h(cyb.b5, yxbVar, view);
        ad0Var.r = bm.M(40.0f);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(20.0f));
        addView(mf0Var);
        og0 og0Var = new og0(context, (byte) 0);
        this.d = og0Var;
        rv7.i(og0Var);
        rv7.i(mf0Var);
        og0Var.setTextSize(16);
        int i2 = cyb.d5;
        ezb.W(og0Var, i2, yxbVar);
        if (hi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        og0Var.setGravity(i);
        addView(og0Var);
        vva vvaVar = new vva(context);
        this.e = vvaVar;
        vvaVar.setTextSize(14);
        ezb.W(vvaVar, i2, yxbVar);
        vvaVar.setGravity(hi6.a0 ? 5 : 3);
        addView(vvaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(bm.M(20.0f));
        ezb.O(radioButton, cyb.d7, cyb.y5, yxbVar);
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
        if (hi6.a0) {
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
        this.c.setLayoutParams(h3f.d(40, 40.0f, i8, f, 0.0f, f2, 0.0f));
        boolean z = hi6.a0;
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
        if (hi6.a0) {
            if (b()) {
                i6 = 105;
            } else {
                i6 = 70;
            }
            f4 = i6;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(h3f.d(-1, -2.0f, i9, f3, 0.0f, f4, 0.0f));
        boolean z2 = hi6.a0;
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
        if (hi6.a0) {
            if (b()) {
                i10 = 105;
            }
            f6 = i10;
        } else {
            f6 = 20.0f;
        }
        this.e.setLayoutParams(h3f.d(-1, -2.0f, i11, f5, 0.0f, f6, 0.0f));
        boolean z3 = hi6.a0;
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
        this.f.setLayoutParams(h3f.d(22, 22.0f, i12, f7, 0.0f, f8, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = cyb.u0(cyb.X6, this.a);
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
            if (hi6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(bm.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        ip2 ip2Var = new ip2(2, drawable);
        drawable.setBounds(0, bm.M(1.0f), bm.M(11.0f), bm.M(12.0f));
        spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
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
        vva vvaVar = this.e;
        og0 og0Var = this.d;
        if (isEmpty) {
            og0Var.setTranslationY(0.0f);
            vvaVar.setVisibility(8);
        } else {
            og0Var.setTranslationY(bm.M(-9.0f));
            vvaVar.setTranslationY(bm.M(12.0f));
            vvaVar.l(charSequence, false);
            vvaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (hi6.a0) {
                og0Var.setTranslationX(bm.M(40.0f));
                vvaVar.setTranslationX(bm.M(40.0f));
                return;
            }
            og0Var.setTranslationX(bm.M(-40.0f));
            vvaVar.setTranslationX(bm.M(-40.0f));
        }
    }

    public void setSubtitleColorKey(int i) {
        ezb.W(this.e, i, this.a);
    }
}
