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
public class hse extends FrameLayout implements tue {
    public final wf1 a;
    public final x96 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final wue s;
    public int w;

    public hse(int i, wue wueVar, Context context) {
        super(context);
        int i2;
        this.c = ave.D6;
        this.e = 10;
        this.f = 17;
        this.s = wueVar;
        x96 x96Var = new x96(this);
        this.b = x96Var;
        wf1 wf1Var = new wf1(this, context, x96Var, wueVar);
        this.a = wf1Var;
        wf1Var.setTextSize(1, 14.0f);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        wf1Var.setGravity(i2);
        wf1Var.setPadding(0, pm.M(10.0f), 0, pm.M(17.0f));
        wf1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i3 = ave.v6;
        bwe.X(wf1Var, i3, wueVar);
        int u0 = ave.u0(i3, wueVar);
        this.w = u0;
        wf1Var.setEmojiColor(u0);
        bwe.G(wf1Var, this.c, wueVar);
        wf1Var.setImportantForAccessibility(2);
        float f = i;
        addView(wf1Var, g2i.d(-1, -2.0f, (rf6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = rf6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        float f = 0.5f;
        wf1 wf1Var = this.a;
        if (arrayList != null) {
            if (z) {
                f = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(wf1Var, View.ALPHA, f));
            return;
        }
        if (z) {
            f = 1.0f;
        }
        wf1Var.setAlpha(f);
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public aa6 getTextView() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        x96 x96Var = this.b;
        if (x96Var != null) {
            canvas.save();
            wf1 wf1Var = this.a;
            canvas.translate(wf1Var.getLeft(), wf1Var.getTop());
            if (x96Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(this.h), 1073741824));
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
            wf1 wf1Var = this.a;
            if (charSequence == null) {
                wf1Var.setPadding(0, pm.M(2.0f), 0, 0);
            } else {
                wf1Var.setPadding(0, pm.M(this.e), 0, pm.M(this.f));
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
            wf1Var.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        wf1 wf1Var = this.a;
        ColorStateList linkTextColors = wf1Var.getLinkTextColors();
        awe aweVar = bwe.a;
        wf1Var.setTag(2131296711, null);
        bwe.G(wf1Var, this.c, this.s);
        if (linkTextColors != null) {
            wf1Var.setLinkTextColor(linkTextColors);
        }
        wf1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        wue wueVar = this.s;
        wf1 wf1Var = this.a;
        bwe.X(wf1Var, i, wueVar);
        wf1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = ave.u0(ave.v6, this.s);
            wf1 wf1Var = this.a;
            if (wf1Var != null && u0 != this.w) {
                this.w = u0;
                wf1Var.setEmojiColor(u0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public hse(Context context, wue wueVar) {
        this(24, wueVar, context);
    }

    public hse(Context context) {
        this(24, null, context);
    }
}
