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
public class atb extends FrameLayout implements kvb {
    public final ag1 a;
    public final ab6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final nvb s;
    public int w;

    public atb(int i, nvb nvbVar, Context context) {
        super(context);
        int i2;
        this.c = svb.J6;
        this.e = 10;
        this.f = 17;
        this.s = nvbVar;
        ab6 ab6Var = new ab6(this);
        this.b = ab6Var;
        ag1 ag1Var = new ag1(this, context, ab6Var, nvbVar);
        this.a = ag1Var;
        ag1Var.setTextSize(1, 14.0f);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ag1Var.setGravity(i2);
        ag1Var.setPadding(0, ul.M(10.0f), 0, ul.M(17.0f));
        ag1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i3 = svb.B6;
        qwb.X(ag1Var, i3, nvbVar);
        int w0 = svb.w0(i3, nvbVar);
        this.w = w0;
        ag1Var.setEmojiColor(w0);
        qwb.G(ag1Var, this.c, nvbVar);
        ag1Var.setImportantForAccessibility(2);
        float f = i;
        addView(ag1Var, n0f.d(-1, -2.0f, (fg6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = fg6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        float f = 0.5f;
        ag1 ag1Var = this.a;
        if (arrayList != null) {
            if (z) {
                f = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(ag1Var, View.ALPHA, f));
            return;
        }
        if (z) {
            f = 1.0f;
        }
        ag1Var.setAlpha(f);
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public db6 getTextView() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ab6 ab6Var = this.b;
        if (ab6Var != null) {
            canvas.save();
            ag1 ag1Var = this.a;
            canvas.translate(ag1Var.getLeft(), ag1Var.getTop());
            if (ab6Var.g(canvas)) {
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
    public final void onMeasure(int i, int i2) {
        int i3 = this.h;
        if (i3 == -1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 1073741824);
        } else if (i3 != 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(this.h), 1073741824));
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
            ag1 ag1Var = this.a;
            if (charSequence == null) {
                ag1Var.setPadding(0, ul.M(2.0f), 0, 0);
            } else {
                ag1Var.setPadding(0, ul.M(this.e), 0, ul.M(this.f));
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
            ag1Var.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        ag1 ag1Var = this.a;
        ColorStateList linkTextColors = ag1Var.getLinkTextColors();
        pwb pwbVar = qwb.a;
        ag1Var.setTag(2131296711, null);
        qwb.G(ag1Var, this.c, this.s);
        if (linkTextColors != null) {
            ag1Var.setLinkTextColor(linkTextColors);
        }
        ag1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        nvb nvbVar = this.s;
        ag1 ag1Var = this.a;
        qwb.X(ag1Var, i, nvbVar);
        ag1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    @Override
    public void updateColors() {
        try {
            int w0 = svb.w0(svb.B6, this.s);
            ag1 ag1Var = this.a;
            if (ag1Var != null && w0 != this.w) {
                this.w = w0;
                ag1Var.setEmojiColor(w0);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public void a() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b() {
    }

    public atb(Context context, nvb nvbVar) {
        this(24, nvbVar, context);
    }

    public atb(Context context) {
        this(24, null, context);
    }
}
