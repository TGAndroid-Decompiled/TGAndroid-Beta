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
public class tsb extends FrameLayout implements evb {
    public final uf1 a;
    public final va6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final hvb s;
    public int w;

    public tsb(int i, hvb hvbVar, Context context) {
        super(context);
        int i2;
        this.c = lvb.J6;
        this.e = 10;
        this.f = 17;
        this.s = hvbVar;
        va6 va6Var = new va6(this);
        this.b = va6Var;
        uf1 uf1Var = new uf1(this, context, va6Var, hvbVar);
        this.a = uf1Var;
        uf1Var.setTextSize(1, 14.0f);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        uf1Var.setGravity(i2);
        uf1Var.setPadding(0, pl.M(10.0f), 0, pl.M(17.0f));
        uf1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i3 = lvb.B6;
        jwb.X(uf1Var, i3, hvbVar);
        int v0 = lvb.v0(i3, hvbVar);
        this.w = v0;
        uf1Var.setEmojiColor(v0);
        jwb.G(uf1Var, this.c, hvbVar);
        uf1Var.setImportantForAccessibility(2);
        float f = i;
        addView(uf1Var, j0f.d(-1, -2.0f, (ag6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = ag6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        float f = 0.5f;
        uf1 uf1Var = this.a;
        if (arrayList != null) {
            if (z) {
                f = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(uf1Var, View.ALPHA, f));
            return;
        }
        if (z) {
            f = 1.0f;
        }
        uf1Var.setAlpha(f);
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public ya6 getTextView() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        va6 va6Var = this.b;
        if (va6Var != null) {
            canvas.save();
            uf1 uf1Var = this.a;
            canvas.translate(uf1Var.getLeft(), uf1Var.getTop());
            if (va6Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(this.h), 1073741824));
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
            uf1 uf1Var = this.a;
            if (charSequence == null) {
                uf1Var.setPadding(0, pl.M(2.0f), 0, 0);
            } else {
                uf1Var.setPadding(0, pl.M(this.e), 0, pl.M(this.f));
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
            uf1Var.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        uf1 uf1Var = this.a;
        ColorStateList linkTextColors = uf1Var.getLinkTextColors();
        iwb iwbVar = jwb.a;
        uf1Var.setTag(2131296711, null);
        jwb.G(uf1Var, this.c, this.s);
        if (linkTextColors != null) {
            uf1Var.setLinkTextColor(linkTextColors);
        }
        uf1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        hvb hvbVar = this.s;
        uf1 uf1Var = this.a;
        jwb.X(uf1Var, i, hvbVar);
        uf1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int v0 = lvb.v0(lvb.B6, this.s);
            uf1 uf1Var = this.a;
            if (uf1Var != null && v0 != this.w) {
                this.w = v0;
                uf1Var.setEmojiColor(v0);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public void a() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b() {
    }

    public tsb(Context context, hvb hvbVar) {
        this(24, hvbVar, context);
    }

    public tsb(Context context) {
        this(24, null, context);
    }
}
