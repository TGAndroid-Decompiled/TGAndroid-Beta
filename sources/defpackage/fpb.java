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
public class fpb extends FrameLayout implements qrb {
    public final ve1 a;
    public final s86 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final trb s;
    public int w;

    public fpb(int i, trb trbVar, Context context) {
        super(context);
        int i2;
        this.c = xrb.J6;
        this.e = 10;
        this.f = 17;
        this.s = trbVar;
        s86 s86Var = new s86(this);
        this.b = s86Var;
        ve1 ve1Var = new ve1(this, context, s86Var, trbVar);
        this.a = ve1Var;
        ve1Var.setTextSize(1, 14.0f);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ve1Var.setGravity(i2);
        ve1Var.setPadding(0, hl.M(10.0f), 0, hl.M(17.0f));
        ve1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i3 = xrb.B6;
        vsb.X(ve1Var, i3, trbVar);
        int v0 = xrb.v0(i3, trbVar);
        this.w = v0;
        ve1Var.setEmojiColor(v0);
        vsb.G(ve1Var, this.c, trbVar);
        ve1Var.setImportantForAccessibility(2);
        float f = i;
        addView(ve1Var, rwe.d(-1, -2.0f, (xd6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = xd6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        float f = 0.5f;
        ve1 ve1Var = this.a;
        if (arrayList != null) {
            if (z) {
                f = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(ve1Var, View.ALPHA, f));
            return;
        }
        if (z) {
            f = 1.0f;
        }
        ve1Var.setAlpha(f);
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public v86 getTextView() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        s86 s86Var = this.b;
        if (s86Var != null) {
            canvas.save();
            ve1 ve1Var = this.a;
            canvas.translate(ve1Var.getLeft(), ve1Var.getTop());
            if (s86Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(this.h), 1073741824));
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
            ve1 ve1Var = this.a;
            if (charSequence == null) {
                ve1Var.setPadding(0, hl.M(2.0f), 0, 0);
            } else {
                ve1Var.setPadding(0, hl.M(this.e), 0, hl.M(this.f));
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
            ve1Var.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        ve1 ve1Var = this.a;
        ColorStateList linkTextColors = ve1Var.getLinkTextColors();
        usb usbVar = vsb.a;
        ve1Var.setTag(2131296711, null);
        vsb.G(ve1Var, this.c, this.s);
        if (linkTextColors != null) {
            ve1Var.setLinkTextColor(linkTextColors);
        }
        ve1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        trb trbVar = this.s;
        ve1 ve1Var = this.a;
        vsb.X(ve1Var, i, trbVar);
        ve1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int v0 = xrb.v0(xrb.B6, this.s);
            ve1 ve1Var = this.a;
            if (ve1Var != null && v0 != this.w) {
                this.w = v0;
                ve1Var.setEmojiColor(v0);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public void a() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b() {
    }

    public fpb(Context context, trb trbVar) {
        this(24, trbVar, context);
    }

    public fpb(Context context) {
        this(24, null, context);
    }
}
