package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public class od6 extends TextView {
    public static Field M;
    public static Class N;
    public static Method O;
    public Object H;
    public boolean I;
    public boolean J;
    public PorterDuffColorFilter K;
    public int L;
    public final boolean a;
    public final ld6 b;
    public final ule c;
    public jn d;
    public pd6 e;
    public nd6 f;
    public nd6 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public CharacterStyle w;
    public int x;
    public boolean y;

    public od6(Context context, ule uleVar) {
        super(context);
        this.I = false;
        this.J = true;
        this.a = false;
        this.b = new ld6(this);
        this.c = uleVar;
    }

    public int a() {
        return 0;
    }

    public final ClickableSpan b(int i, int i2) {
        Layout layout = getLayout();
        if (layout == null) {
            return null;
        }
        int textPaddingTop = i2 - getTextPaddingTop();
        int lineForVertical = layout.getLineForVertical(textPaddingTop);
        float paddingLeft = i - getPaddingLeft();
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, paddingLeft);
        float lineLeft = layout.getLineLeft(lineForVertical);
        if (lineLeft <= paddingLeft && layout.getLineWidth(lineForVertical) + lineLeft >= paddingLeft && textPaddingTop >= 0 && textPaddingTop <= layout.getHeight()) {
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) new SpannableString(layout.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0 && !nm.E1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    public int c() {
        return yle.u0(yle.we, this.c);
    }

    public final void e() {
        this.J = false;
        this.K = null;
        invalidate();
    }

    public int getTextPaddingTop() {
        int paddingTop = getPaddingTop();
        if (getGravity() == 17 && getLayout() != null) {
            return Math.max(0, (((getHeight() - getPaddingTop()) - getPaddingBottom()) - getLayout().getHeight()) / 2) + paddingTop;
        }
        return paddingTop;
    }

    @Override
    public final void invalidate() {
        if (!this.y) {
            this.y = true;
            try {
                if (N == null) {
                    Field declaredField = TextView.class.getDeclaredField("mEditor");
                    M = declaredField;
                    declaredField.setAccessible(true);
                    Class<?> cls = Class.forName("android.widget.Editor");
                    N = cls;
                    try {
                        Method declaredMethod = cls.getDeclaredMethod("invalidateTextDisplayList", null);
                        O = declaredMethod;
                        declaredMethod.setAccessible(true);
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        super.invalidate();
        if (isHardwareAccelerated()) {
            try {
                if (O != null) {
                    Object obj = this.H;
                    if (obj == null) {
                        obj = M.get(this);
                        this.H = obj;
                    }
                    if (obj != null) {
                        O.invoke(obj, null);
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = nn.update(a(), this, this.d, getLayout());
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nn.release(this, this.d);
    }

    @Override
    public void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od6.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3 = this.x;
        if (i3 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getMode(i));
        }
        super.onMeasure(i, i2);
        this.d = nn.update(a(), this, this.d, getLayout());
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        ld6 ld6Var = this.b;
        if (ld6Var != null) {
            Layout layout = getLayout();
            ClickableSpan b = b((int) motionEvent.getX(), (int) motionEvent.getY());
            if (b != null && motionEvent.getAction() == 0) {
                pd6 pd6Var = new pd6(b, this.c, motionEvent.getX(), motionEvent.getY(), 0);
                pd6Var.d(c());
                this.e = pd6Var;
                ld6Var.a(pd6Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.e.i);
                int spanEnd = spannableString.getSpanEnd(this.e.i);
                ed6 b2 = this.e.b();
                b2.d(layout, spanStart, getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b2);
                nm.i3(new hz5(this, pd6Var, b, (byte) 19), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                ld6Var.e(true);
                pd6 pd6Var2 = this.e;
                if (pd6Var2 != null && (characterStyle = pd6Var2.i) == b) {
                    nd6 nd6Var = this.f;
                    if (nd6Var != null) {
                        nd6Var.a((ClickableSpan) characterStyle);
                    } else if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.e = null;
                    return true;
                }
                this.e = null;
            }
            if (motionEvent.getAction() == 3) {
                ld6Var.e(true);
                this.e = null;
            }
        }
        if (this.e != null || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public void setDisablePaddingsOffset(boolean z) {
        this.n = z;
    }

    public void setDisablePaddingsOffsetX(boolean z) {
        this.r = z;
    }

    public void setDisablePaddingsOffsetY(boolean z) {
        this.s = z;
    }

    public void setEmojiColor(int i) {
        this.J = false;
        this.K = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        invalidate();
    }

    public void setLoading(CharacterStyle characterStyle) {
        if (this.w != characterStyle) {
            ld6 ld6Var = this.b;
            ld6Var.f();
            this.w = characterStyle;
            uh6 j = ld6.j(getLayout(), characterStyle, getPaddingTop());
            if (j != null) {
                int d = d(yle.u0(yle.we, this.c));
                j.g(yle.q1(0.8f, d), yle.q1(1.3f, d), yle.q1(1.0f, d), yle.q1(4.0f, d));
                j.x.setStrokeWidth(nm.O(1.25f));
                ld6Var.b(j, null);
            }
        }
    }

    @Override
    public void setMaxWidth(int i) {
        this.x = i;
    }

    public void setOnLinkLongPressListener(nd6 nd6Var) {
        this.h = nd6Var;
    }

    public void setOnLinkPressListener(nd6 nd6Var) {
        this.f = nd6Var;
    }

    @Override
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.d = nn.update(a(), this, this.d, getLayout());
    }

    public od6(Context context) {
        this(context, null);
    }

    public od6(Context context, ld6 ld6Var, ule uleVar) {
        super(context);
        this.I = false;
        this.J = true;
        this.a = true;
        this.b = ld6Var;
        this.c = uleVar;
    }

    public int d(int i) {
        return i;
    }
}
