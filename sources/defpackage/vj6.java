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
public class vj6 extends TextView {
    public static Field M;
    public static Class N;
    public static Method O;
    public Object H;
    public boolean I;
    public boolean J;
    public PorterDuffColorFilter K;
    public int L;
    public final boolean a;
    public final sj6 b;
    public final h8c c;
    public yn d;
    public wj6 e;
    public uj6 f;
    public uj6 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public CharacterStyle w;
    public int x;
    public boolean y;

    public vj6(Context context, h8c h8cVar) {
        super(context);
        this.I = false;
        this.J = true;
        this.a = false;
        this.b = new sj6(this);
        this.c = h8cVar;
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
            if (clickableSpanArr.length != 0 && !cn.E1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    public int c() {
        return l8c.u0(l8c.we, this.c);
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
                tk4.g(th, true);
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
        this.d = co.update(a(), this, this.d, getLayout());
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        co.release(this, this.d);
    }

    @Override
    public void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vj6.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3 = this.x;
        if (i3 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getMode(i));
        }
        super.onMeasure(i, i2);
        this.d = co.update(a(), this, this.d, getLayout());
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        sj6 sj6Var = this.b;
        if (sj6Var != null) {
            Layout layout = getLayout();
            ClickableSpan b = b((int) motionEvent.getX(), (int) motionEvent.getY());
            if (b != null && motionEvent.getAction() == 0) {
                wj6 wj6Var = new wj6(b, this.c, motionEvent.getX(), motionEvent.getY(), 0);
                wj6Var.d(c());
                this.e = wj6Var;
                sj6Var.a(wj6Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.e.i);
                int spanEnd = spannableString.getSpanEnd(this.e.i);
                lj6 b2 = this.e.b();
                b2.d(layout, spanStart, getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b2);
                cn.h3(new k56(this, wj6Var, b, (byte) 18), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                sj6Var.e(true);
                wj6 wj6Var2 = this.e;
                if (wj6Var2 != null && (characterStyle = wj6Var2.i) == b) {
                    uj6 uj6Var = this.f;
                    if (uj6Var != null) {
                        uj6Var.a((ClickableSpan) characterStyle);
                    } else if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.e = null;
                    return true;
                }
                this.e = null;
            }
            if (motionEvent.getAction() == 3) {
                sj6Var.e(true);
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
            sj6 sj6Var = this.b;
            sj6Var.f();
            this.w = characterStyle;
            do6 j = sj6.j(getLayout(), characterStyle, getPaddingTop());
            if (j != null) {
                int d = d(l8c.u0(l8c.we, this.c));
                j.h(l8c.q1(0.8f, d), l8c.q1(1.3f, d), l8c.q1(1.0f, d), l8c.q1(4.0f, d));
                j.x.setStrokeWidth(cn.O(1.25f));
                sj6Var.b(j, null);
            }
        }
    }

    @Override
    public void setMaxWidth(int i) {
        this.x = i;
    }

    public void setOnLinkLongPressListener(uj6 uj6Var) {
        this.h = uj6Var;
    }

    public void setOnLinkPressListener(uj6 uj6Var) {
        this.f = uj6Var;
    }

    @Override
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.d = co.update(a(), this, this.d, getLayout());
    }

    public vj6(Context context) {
        this(context, null);
    }

    public vj6(Context context, sj6 sj6Var, h8c h8cVar) {
        super(context);
        this.I = false;
        this.J = true;
        this.a = true;
        this.b = sj6Var;
        this.c = h8cVar;
    }

    public int d(int i) {
        return i;
    }
}
