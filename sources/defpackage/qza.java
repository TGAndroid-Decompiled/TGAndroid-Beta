package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Stack;
public class qza extends TextView implements gke {
    public static Field V;
    public static Class W;
    public static Method a0;
    public final ule H;
    public CharacterStyle I;
    public nd6 J;
    public nd6 K;
    public pd6 L;
    public PorterDuffColorFilter M;
    public final boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public Layout R;
    public int S;
    public boolean T;
    public Object U;
    public final om0 a;
    public final ArrayList b;
    public final Stack c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int h;
    private Path n;
    public boolean r;
    public byte s;
    public jn w;
    public boolean x;
    public final ld6 y;

    public qza(ule uleVar, Context context, boolean z) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = new Stack();
        this.n = new Path();
        this.r = true;
        this.s = (byte) 0;
        this.x = true;
        this.N = true;
        this.R = null;
        this.y = new ld6(this);
        this.H = uleVar;
        this.a = new om0(this, arrayList, new k61(this, z, (byte) 14));
    }

    public ClickableSpan a(int i, int i2) {
        Layout layout = getLayout();
        if (layout == null) {
            return null;
        }
        int paddingTop = i2 - getPaddingTop();
        int lineForVertical = layout.getLineForVertical(paddingTop);
        float paddingLeft = i - getPaddingLeft();
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, paddingLeft);
        float lineLeft = layout.getLineLeft(lineForVertical);
        if (lineLeft <= paddingLeft && layout.getLineWidth(lineForVertical) + lineLeft >= paddingLeft && paddingTop >= 0 && paddingTop <= layout.getHeight()) {
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) new SpannableString(layout.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0 && !nm.E1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    public final void b() {
        qza qzaVar;
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return;
        }
        Stack stack = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (this.d) {
            invalidate();
            return;
        }
        if (getLayout() != null && (getText() instanceof Spanned)) {
            short s = kza.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i = measuredWidth;
            qzaVar = this;
            kza.a(qzaVar, layout, 0, i, (Spanned) getText(), stack, arrayList, null);
        } else {
            qzaVar = this;
        }
        qzaVar.invalidate();
    }

    public final void c(float f, float f2) {
        this.e = false;
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            this.d = true;
            b();
            return;
        }
        this.f = true;
        int i = this.h + 1;
        this.h = i;
        ((kza) arrayList.get(0)).q = new pza(this, i, (byte) 0);
        float hypot = (float) Math.hypot(getWidth(), getHeight());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((kza) obj).j(f, f2, hypot, false);
        }
    }

    public final void d(boolean z) {
        int i;
        if (getLayout() != null && getLayout().getText() != null) {
            i = getLayout().getText().length();
        } else {
            i = 0;
        }
        if (!z && this.R == getLayout() && this.S == i) {
            return;
        }
        this.w = nn.update(this.s, this, this.w, getLayout());
        this.R = getLayout();
        this.S = i;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        float paddingTop;
        ld6 ld6Var = this.y;
        if (ld6Var != null) {
            Layout layout = getLayout();
            ClickableSpan a = a((int) motionEvent.getX(), (int) motionEvent.getY());
            if (a != null && motionEvent.getAction() == 0) {
                pd6 pd6Var = new pd6(a, this.H, motionEvent.getX(), motionEvent.getY(), 0);
                pd6Var.d(yle.u0(yle.we, this.H));
                this.L = pd6Var;
                ld6Var.a(pd6Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.L.i);
                int spanEnd = spannableString.getSpanEnd(this.L.i);
                ed6 b = this.L.b();
                if (this.N) {
                    paddingTop = 0.0f;
                } else {
                    paddingTop = getPaddingTop();
                }
                b.d(layout, spanStart, paddingTop);
                layout.getSelectionPath(spanStart, spanEnd, b);
                nm.i3(new uka(this, pd6Var, a, (byte) 11), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                ld6Var.e(true);
                pd6 pd6Var2 = this.L;
                if (pd6Var2 != null && (characterStyle = pd6Var2.i) == a) {
                    nd6 nd6Var = this.J;
                    if (nd6Var != null) {
                        nd6Var.a((ClickableSpan) characterStyle);
                    } else if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.L = null;
                    return true;
                }
                this.L = null;
            }
            if (motionEvent.getAction() == 3) {
                ld6Var.e(true);
                this.L = null;
            }
        }
        if (this.L != null || (this.r && ((GestureDetector) ((cf3) this.a.d).b).onTouchEvent(motionEvent))) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public Layout getStaticTextLayout() {
        return getLayout();
    }

    @Override
    public final void invalidate() {
        if (!this.T) {
            this.T = true;
            try {
                if (W == null) {
                    Field declaredField = TextView.class.getDeclaredField("mEditor");
                    V = declaredField;
                    declaredField.setAccessible(true);
                    Class<?> cls = Class.forName("android.widget.Editor");
                    W = cls;
                    try {
                        Method declaredMethod = cls.getDeclaredMethod("invalidateTextDisplayList", null);
                        a0 = declaredMethod;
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
                if (a0 != null) {
                    Object obj = this.U;
                    if (obj == null) {
                        obj = V.get(this);
                        this.U = obj;
                    }
                    if (obj != null) {
                        a0.invoke(obj, null);
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d(true);
    }

    @Override
    public void onDraw(Canvas canvas) {
        ArrayList arrayList;
        Canvas canvas2;
        float f;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        canvas.save();
        if (!this.O) {
            float f2 = 0.0f;
            if (this.P) {
                f = 0.0f;
            } else {
                f = paddingLeft;
            }
            if (!this.Q) {
                f2 = paddingTop;
            }
            canvas.translate(f, f2);
        }
        ld6 ld6Var = this.y;
        if (ld6Var != null && ld6Var.g(canvas)) {
            invalidate();
        }
        canvas.restore();
        ArrayList arrayList2 = this.b;
        boolean z = true;
        if (arrayList2.isEmpty()) {
            super.onDraw(canvas);
        } else {
            canvas.save();
            this.n.rewind();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                Rect bounds = ((kza) obj).getBounds();
                this.n.addRect(bounds.left + paddingLeft, bounds.top + paddingTop, bounds.right + paddingLeft, bounds.bottom + paddingTop, Path.Direction.CW);
            }
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
            oz3.n = this.x;
            super.onDraw(canvas);
            oz3.n = true;
            canvas.restore();
            if (((kza) arrayList2.get(0)).f()) {
                canvas.save();
                canvas.clipPath(this.n);
                this.n.rewind();
                ((kza) arrayList2.get(0)).e(this.n);
                canvas.clipPath(this.n);
                super.onDraw(canvas);
                canvas.restore();
            }
        }
        d(false);
        if (this.w != null) {
            canvas.save();
            canvas.translate(paddingLeft, paddingTop);
            nn.drawAnimatedEmojis(canvas, getLayout(), this.w, 0.0f, arrayList2, 0.0f, getHeight(), 0.0f, 1.0f, this.M);
            arrayList = arrayList2;
            canvas.restore();
        } else {
            arrayList = arrayList2;
        }
        if (!arrayList.isEmpty()) {
            if (((kza) arrayList.get(0)).n == -1.0f) {
                z = false;
            }
            if (z) {
                canvas2 = canvas;
                canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null, 31);
            } else {
                canvas2 = canvas;
                canvas2.save();
            }
            canvas2.translate(paddingLeft, nm.M(2.0f) + paddingTop);
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                kza kzaVar = (kza) obj2;
                kzaVar.h(getPaint().getColor());
                kzaVar.draw(canvas2);
            }
            if (z) {
                this.n.rewind();
                ((kza) arrayList.get(0)).e(this.n);
                canvas2.drawPath(this.n, yle.ym);
            }
            canvas2.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
        if (this.e) {
            c((getWidth() / 2.0f) - getPaddingLeft(), ((getHeight() / 2.0f) - getPaddingTop()) + getScrollY());
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    @Override
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        b();
        d(true);
    }

    public void setDisablePaddingsOffset(boolean z) {
        this.O = z;
    }

    public void setDisablePaddingsOffsetX(boolean z) {
        this.P = z;
    }

    public void setDisablePaddingsOffsetY(boolean z) {
        this.Q = z;
    }

    public void setLoading(CharacterStyle characterStyle) {
        if (this.I != characterStyle) {
            ld6 ld6Var = this.y;
            ld6Var.f();
            this.I = characterStyle;
            uh6 j = ld6.j(getLayout(), characterStyle, getPaddingTop());
            if (j != null) {
                int u0 = yle.u0(yle.we, this.H);
                j.g(yle.q1(0.8f, u0), yle.q1(1.3f, u0), yle.q1(1.0f, u0), yle.q1(4.0f, u0));
                j.x.setStrokeWidth(nm.O(1.25f));
                ld6Var.b(j, null);
            }
        }
    }

    public void setOnLinkLongPressListener(nd6 nd6Var) {
        this.K = nd6Var;
    }

    public void setOnLinkPressListener(nd6 nd6Var) {
        this.J = nd6Var;
    }

    @Override
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.h++;
        this.e = false;
        this.f = false;
        this.d = false;
        super.setText(charSequence, bufferType);
    }

    @Override
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.M = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    public void setUseAlphaForEmoji(boolean z) {
        this.x = z;
    }

    public void setClearLinkOnLongPress(boolean z) {
    }

    public qza(Context context) {
        this(null, context, true);
    }
}
