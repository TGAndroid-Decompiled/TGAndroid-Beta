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
public class rtb extends FrameLayout implements bwb {
    public final cg1 a;
    public final ec6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final ewb s;
    public int w;

    public rtb(int i, ewb ewbVar, Context context) {
        super(context);
        int i2;
        this.c = jwb.J6;
        this.e = 10;
        this.f = 17;
        this.s = ewbVar;
        ec6 ec6Var = new ec6(this);
        this.b = ec6Var;
        cg1 cg1Var = new cg1(this, context, ec6Var, ewbVar);
        this.a = cg1Var;
        cg1Var.setTextSize(1, 14.0f);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        cg1Var.setGravity(i2);
        cg1Var.setPadding(0, am.M(10.0f), 0, am.M(17.0f));
        cg1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i3 = jwb.B6;
        hxb.X(cg1Var, i3, ewbVar);
        int w0 = jwb.w0(i3, ewbVar);
        this.w = w0;
        cg1Var.setEmojiColor(w0);
        hxb.G(cg1Var, this.c, ewbVar);
        cg1Var.setImportantForAccessibility(2);
        float f = i;
        addView(cg1Var, b1f.d(-1, -2.0f, (jh6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = jh6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        float f = 0.5f;
        cg1 cg1Var = this.a;
        if (arrayList != null) {
            if (z) {
                f = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(cg1Var, View.ALPHA, f));
            return;
        }
        if (z) {
            f = 1.0f;
        }
        cg1Var.setAlpha(f);
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public hc6 getTextView() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ec6 ec6Var = this.b;
        if (ec6Var != null) {
            canvas.save();
            cg1 cg1Var = this.a;
            canvas.translate(cg1Var.getLeft(), cg1Var.getTop());
            if (ec6Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(this.h), 1073741824));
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
            cg1 cg1Var = this.a;
            if (charSequence == null) {
                cg1Var.setPadding(0, am.M(2.0f), 0, 0);
            } else {
                cg1Var.setPadding(0, am.M(this.e), 0, am.M(this.f));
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
            cg1Var.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        cg1 cg1Var = this.a;
        ColorStateList linkTextColors = cg1Var.getLinkTextColors();
        gxb gxbVar = hxb.a;
        cg1Var.setTag(2131296711, null);
        hxb.G(cg1Var, this.c, this.s);
        if (linkTextColors != null) {
            cg1Var.setLinkTextColor(linkTextColors);
        }
        cg1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        ewb ewbVar = this.s;
        cg1 cg1Var = this.a;
        hxb.X(cg1Var, i, ewbVar);
        cg1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int w0 = jwb.w0(jwb.B6, this.s);
            cg1 cg1Var = this.a;
            if (cg1Var != null && w0 != this.w) {
                this.w = w0;
                cg1Var.setEmojiColor(w0);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public void a() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b() {
    }

    public rtb(Context context, ewb ewbVar) {
        this(24, ewbVar, context);
    }

    public rtb(Context context) {
        this(24, null, context);
    }
}
