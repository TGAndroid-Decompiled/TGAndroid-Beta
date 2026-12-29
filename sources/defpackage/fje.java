package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public class fje extends FrameLayout implements rle {
    public final lg1 a;
    public final ld6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final ule s;
    public int w;

    public fje(int i, ule uleVar, Context context) {
        super(context);
        int i2;
        this.c = yle.D6;
        this.e = 10;
        this.f = 17;
        this.s = uleVar;
        ld6 ld6Var = new ld6(this);
        this.b = ld6Var;
        lg1 lg1Var = new lg1(this, context, ld6Var, uleVar);
        this.a = lg1Var;
        lg1Var.setTextSize(1, 14.0f);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        lg1Var.setGravity(i2);
        lg1Var.setPadding(0, nm.M(10.0f), 0, nm.M(17.0f));
        lg1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i3 = yle.v6;
        ane.X(lg1Var, i3, uleVar);
        int u0 = yle.u0(i3, uleVar);
        this.w = u0;
        lg1Var.setEmojiColor(u0);
        ane.G(lg1Var, this.c, uleVar);
        lg1Var.setImportantForAccessibility(2);
        float f = i;
        addView(lg1Var, euh.d(-1, -2.0f, (fj6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = fj6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        float f = 0.5f;
        lg1 lg1Var = this.a;
        if (arrayList != null) {
            if (z) {
                f = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(lg1Var, View.ALPHA, f));
            return;
        }
        if (z) {
            f = 1.0f;
        }
        lg1Var.setAlpha(f);
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public od6 getTextView() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ld6 ld6Var = this.b;
        if (ld6Var != null) {
            canvas.save();
            lg1 lg1Var = this.a;
            canvas.translate(lg1Var.getLeft(), lg1Var.getTop());
            if (ld6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(TextView.class.getName());
        accessibilityNodeInfo.setText(this.r);
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3 = this.h;
        if (i3 == -1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 1073741824);
        } else if (i3 != 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(this.h), 1073741824));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 0);
        }
    }

    public void setBottomPadding(int i) {
        this.f = i;
    }

    public void setFixedSize(int i) {
        this.h = i;
    }

    public void setLinkTextColorKey(int i) {
        this.c = i;
    }

    public void setLinkTextRippleColor(Integer num) {
        this.d = num;
    }

    public void setText(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.r)) {
            this.r = charSequence;
            lg1 lg1Var = this.a;
            if (charSequence == null) {
                lg1Var.setPadding(0, nm.M(2.0f), 0, 0);
            } else {
                lg1Var.setPadding(0, nm.M(this.e), 0, nm.M(this.f));
            }
            SpannableString spannableString = null;
            if (charSequence != null) {
                int length = charSequence.length();
                for (int i = 0; i < length - 1; i++) {
                    if (charSequence.charAt(i) == '\n') {
                        int i2 = i + 1;
                        if (charSequence.charAt(i2) == '\n') {
                            if (spannableString == null) {
                                spannableString = new SpannableString(charSequence);
                            }
                            spannableString.setSpan(new AbsoluteSizeSpan(10, true), i2, i + 2, 33);
                        }
                    }
                }
            }
            if (spannableString != null) {
                charSequence = spannableString;
            }
            lg1Var.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        lg1 lg1Var = this.a;
        ColorStateList linkTextColors = lg1Var.getLinkTextColors();
        zme zmeVar = ane.a;
        lg1Var.setTag(2131296711, null);
        ane.G(lg1Var, this.c, this.s);
        if (linkTextColors != null) {
            lg1Var.setLinkTextColor(linkTextColors);
        }
        lg1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        ule uleVar = this.s;
        lg1 lg1Var = this.a;
        ane.X(lg1Var, i, uleVar);
        lg1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = yle.u0(yle.v6, this.s);
            lg1 lg1Var = this.a;
            if (lg1Var != null && u0 != this.w) {
                this.w = u0;
                lg1Var.setEmojiColor(u0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public fje(Context context, ule uleVar) {
        this(24, uleVar, context);
    }

    public fje(Context context) {
        this(24, null, context);
    }
}
