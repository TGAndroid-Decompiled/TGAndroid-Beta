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
public class s5c extends FrameLayout implements e8c {
    public final yh1 a;
    public final sj6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final h8c s;
    public int w;

    public s5c(int i, h8c h8cVar, Context context) {
        super(context);
        int i2;
        this.c = l8c.D6;
        this.e = 10;
        this.f = 17;
        this.s = h8cVar;
        sj6 sj6Var = new sj6(this);
        this.b = sj6Var;
        yh1 yh1Var = new yh1(this, context, sj6Var, h8cVar);
        this.a = yh1Var;
        yh1Var.setTextSize(1, 14.0f);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        yh1Var.setGravity(i2);
        yh1Var.setPadding(0, cn.M(10.0f), 0, cn.M(17.0f));
        yh1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i3 = l8c.v6;
        n9c.X(yh1Var, i3, h8cVar);
        int u0 = l8c.u0(i3, h8cVar);
        this.w = u0;
        yh1Var.setEmojiColor(u0);
        n9c.G(yh1Var, this.c, h8cVar);
        yh1Var.setImportantForAccessibility(2);
        float f = i;
        addView(yh1Var, mgf.d(-1, -2.0f, (xo6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = xo6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        float f = 0.5f;
        yh1 yh1Var = this.a;
        if (arrayList != null) {
            if (z) {
                f = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(yh1Var, View.ALPHA, f));
            return;
        }
        if (z) {
            f = 1.0f;
        }
        yh1Var.setAlpha(f);
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public vj6 getTextView() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        sj6 sj6Var = this.b;
        if (sj6Var != null) {
            canvas.save();
            yh1 yh1Var = this.a;
            canvas.translate(yh1Var.getLeft(), yh1Var.getTop());
            if (sj6Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(this.h), 1073741824));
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
            yh1 yh1Var = this.a;
            if (charSequence == null) {
                yh1Var.setPadding(0, cn.M(2.0f), 0, 0);
            } else {
                yh1Var.setPadding(0, cn.M(this.e), 0, cn.M(this.f));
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
            yh1Var.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        yh1 yh1Var = this.a;
        ColorStateList linkTextColors = yh1Var.getLinkTextColors();
        m9c m9cVar = n9c.a;
        yh1Var.setTag(2131296711, null);
        n9c.G(yh1Var, this.c, this.s);
        if (linkTextColors != null) {
            yh1Var.setLinkTextColor(linkTextColors);
        }
        yh1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        h8c h8cVar = this.s;
        yh1 yh1Var = this.a;
        n9c.X(yh1Var, i, h8cVar);
        yh1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = l8c.u0(l8c.v6, this.s);
            yh1 yh1Var = this.a;
            if (yh1Var != null && u0 != this.w) {
                this.w = u0;
                yh1Var.setEmojiColor(u0);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public s5c(Context context, h8c h8cVar) {
        this(24, h8cVar, context);
    }

    public s5c(Context context) {
        this(24, null, context);
    }
}
