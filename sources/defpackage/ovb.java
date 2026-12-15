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
public class ovb extends FrameLayout implements xxb {
    public final gg1 a;
    public final dd6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final ayb s;
    public int w;

    public ovb(int i, ayb aybVar, Context context) {
        super(context);
        int i2;
        this.c = eyb.D6;
        this.e = 10;
        this.f = 17;
        this.s = aybVar;
        dd6 dd6Var = new dd6(this);
        this.b = dd6Var;
        gg1 gg1Var = new gg1(this, context, dd6Var, aybVar);
        this.a = gg1Var;
        gg1Var.setTextSize(1, 14.0f);
        if (ii6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        gg1Var.setGravity(i2);
        gg1Var.setPadding(0, bm.M(10.0f), 0, bm.M(17.0f));
        gg1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i3 = eyb.v6;
        gzb.X(gg1Var, i3, aybVar);
        int u0 = eyb.u0(i3, aybVar);
        this.w = u0;
        gg1Var.setEmojiColor(u0);
        gzb.G(gg1Var, this.c, aybVar);
        gg1Var.setImportantForAccessibility(2);
        float f = i;
        addView(gg1Var, j3f.d(-1, -2.0f, (ii6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = ii6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        float f = 0.5f;
        gg1 gg1Var = this.a;
        if (arrayList != null) {
            if (z) {
                f = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(gg1Var, View.ALPHA, f));
            return;
        }
        if (z) {
            f = 1.0f;
        }
        gg1Var.setAlpha(f);
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public gd6 getTextView() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        dd6 dd6Var = this.b;
        if (dd6Var != null) {
            canvas.save();
            gg1 gg1Var = this.a;
            canvas.translate(gg1Var.getLeft(), gg1Var.getTop());
            if (dd6Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(this.h), 1073741824));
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
            gg1 gg1Var = this.a;
            if (charSequence == null) {
                gg1Var.setPadding(0, bm.M(2.0f), 0, 0);
            } else {
                gg1Var.setPadding(0, bm.M(this.e), 0, bm.M(this.f));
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
            gg1Var.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        gg1 gg1Var = this.a;
        ColorStateList linkTextColors = gg1Var.getLinkTextColors();
        fzb fzbVar = gzb.a;
        gg1Var.setTag(2131296711, null);
        gzb.G(gg1Var, this.c, this.s);
        if (linkTextColors != null) {
            gg1Var.setLinkTextColor(linkTextColors);
        }
        gg1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        ayb aybVar = this.s;
        gg1 gg1Var = this.a;
        gzb.X(gg1Var, i, aybVar);
        gg1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = eyb.u0(eyb.v6, this.s);
            gg1 gg1Var = this.a;
            if (gg1Var != null && u0 != this.w) {
                this.w = u0;
                gg1Var.setEmojiColor(u0);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public void a() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b() {
    }

    public ovb(Context context, ayb aybVar) {
        this(24, aybVar, context);
    }

    public ovb(Context context) {
        this(24, null, context);
    }
}
