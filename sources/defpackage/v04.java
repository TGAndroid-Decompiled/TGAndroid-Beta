package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Looper;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Stack;
public abstract class v04 extends EditText {
    public static Boolean d0;
    public int H;
    public yn I;
    public PorterDuffColorFilter J;
    public boolean K;
    public Layout L;
    public int M;
    public final u04 N;
    public final Rect O;
    public boolean P;
    public int Q;
    public Integer R;
    public float S;
    public final boolean T;
    public y18 U;
    public int V;
    public int W;
    public final ArrayList a;
    public boolean[] a0;
    public final Stack b;
    public boolean b0;
    public ArrayList c;
    public boolean c0;
    public boolean d;
    public boolean e;
    public final nn0 f;
    public boolean h;
    private Path n;
    public int r;
    public int s;
    public float w;
    public float x;
    public boolean y;

    public v04(Context context) {
        super(context, null, 0, 2131755179);
        String str;
        boolean z = false;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = new Stack();
        this.c = new ArrayList();
        this.e = true;
        this.n = new Path();
        this.K = true;
        this.L = null;
        this.N = new u04(this, (byte) 2);
        this.O = new Rect();
        Boolean bool = d0;
        if (bool == null) {
            String str2 = Build.MANUFACTURER;
            if ((str2 == null || (!str2.toLowerCase().contains("honor") && !str2.toLowerCase().contains("huawei") && !str2.toLowerCase().contains("alps") && !str2.toLowerCase().contains("vivo") && !str2.toLowerCase().contains("oppo") && !str2.toLowerCase().contains("oneplus") && !str2.toLowerCase().contains("realme"))) && ((str = Build.MODEL) == null || !str.toLowerCase().contains("mediapad"))) {
                z = true;
            }
            bool = Boolean.valueOf(z);
            d0 = bool;
        }
        this.T = bool.booleanValue();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            this.f = new nn0(this, arrayList, new yx3(this, (byte) 1));
        }
    }

    public final void d() {
        CharSequence charSequence;
        w5c[] w5cVarArr;
        int i;
        int i2;
        if (getLayout() != null) {
            charSequence = getLayout().getText();
        } else {
            charSequence = null;
        }
        boolean z = charSequence instanceof Spannable;
        u04 u04Var = this.N;
        boolean z2 = false;
        if (z) {
            Spannable spannable = (Spannable) charSequence;
            for (w5c w5cVar : (w5c[]) spannable.getSpans(0, spannable.length(), w5c.class)) {
                int spanStart = spannable.getSpanStart(w5cVar);
                int spanEnd = spannable.getSpanEnd(w5cVar);
                if (w5cVar.b() && ((spanStart > (i = this.r) && spanEnd < this.s) || ((i > spanStart && i < spanEnd) || ((i2 = this.s) > spanStart && i2 < spanEnd)))) {
                    removeCallbacks(u04Var);
                    this.y = false;
                    z2 = true;
                    break;
                }
            }
        }
        if (this.d && !z2 && !this.y) {
            this.y = true;
            postDelayed(u04Var, 10000L);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        li9 li9Var;
        boolean z3;
        nn0 nn0Var;
        int paddingTop = getPaddingTop() - getScrollY();
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            z = false;
        } else {
            int size = arrayList.size();
            z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hi9 hi9Var = (hi9) obj;
                ok4 ok4Var = hi9Var.e.N;
                if (hi9Var.b() && hi9Var.g.contains(motionEvent.getX(), motionEvent.getY() - paddingTop)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (ok4Var != null) {
                        ok4Var.d(z2);
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (ok4Var != null && ok4Var.c && z2) {
                        hi9Var.e.e = !li9Var.e;
                        g(true);
                        z = true;
                    }
                    if (ok4Var != null) {
                        ok4Var.d(false);
                    }
                } else if (motionEvent.getAction() == 3 && ok4Var != null) {
                    ok4Var.d(false);
                }
                if ((ok4Var != null && ok4Var.c) || z) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        if (!z) {
            if (this.e && (nn0Var = this.f) != null && ((GestureDetector) ((jo4) nn0Var.d).b).onTouchEvent(motionEvent)) {
                if (motionEvent.getActionMasked() == 1) {
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.dispatchTouchEvent(obtain);
                    obtain.recycle();
                }
                z3 = true;
            } else {
                z3 = false;
            }
            if (!super.dispatchTouchEvent(motionEvent) && !z3) {
                return false;
            }
        }
        return true;
    }

    public int e() {
        return rn.f();
    }

    public final void f() {
        w5c[] w5cVarArr;
        Editable text = getText();
        if (text != null) {
            for (w5c w5cVar : (w5c[]) text.getSpans(0, text.length(), w5c.class)) {
                if (w5cVar.b()) {
                    boolean z = this.d;
                    v5c v5cVar = w5cVar.b;
                    if (z) {
                        v5cVar.a |= 512;
                    } else {
                        v5cVar.a &= -513;
                    }
                }
            }
        }
        h();
    }

    public final void g(boolean z) {
        int i;
        if (this.b0) {
            this.c0 = true;
            return;
        }
        int i2 = 0;
        if (getLayout() != null && getLayout().getText() != null) {
            i = getLayout().getText().length();
        } else {
            i = 0;
        }
        if (z || this.V != i) {
            this.W = 2;
            this.V = i;
        }
        if (this.W > 0) {
            boolean[] zArr = this.a0;
            if (zArr == null) {
                zArr = new boolean[1];
                this.a0 = zArr;
            }
            zArr[0] = false;
            this.c0 = false;
            this.b0 = true;
            this.c = li9.f(this, getLayout(), this.c, this.a0);
            if (this.c0) {
                this.c = li9.f(this, getLayout(), this.c, this.a0);
            }
            this.b0 = false;
            this.c0 = false;
            if (this.a0[0]) {
                float textSize = getTextSize();
                setTextSize(0, 1.0f + textSize);
                setTextSize(0, textSize);
            }
            this.W--;
            if (getLayout() != null && getLayout().getText() != null) {
                i2 = getLayout().getText().length();
            }
            this.V = i2;
        }
    }

    public float getOffsetY() {
        return this.S;
    }

    public CharSequence getTextToUse() {
        Editable text = getText();
        if (text == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        ji9[] ji9VarArr = (ji9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ji9.class);
        for (int length = ji9VarArr.length - 1; length >= 0; length--) {
            ji9 ji9Var = ji9VarArr[length];
            int spanStart = spannableStringBuilder.getSpanStart(ji9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(ji9Var);
            spannableStringBuilder.removeSpan(ji9Var);
            spannableStringBuilder.delete(spanStart, spanEnd);
        }
        return spannableStringBuilder;
    }

    public final void h() {
        v04 v04Var;
        yn ynVar;
        yn ynVar2;
        ArrayList arrayList = this.a;
        if (arrayList == null) {
            return;
        }
        Stack stack = this.b;
        stack.addAll(arrayList);
        arrayList.clear();
        if (this.d) {
            invalidate();
            return;
        }
        Layout layout = getLayout();
        if (layout != null && (layout.getText() instanceof Spannable)) {
            if (this.K && (ynVar2 = this.I) != null) {
                ArrayList arrayList2 = ynVar2.a;
                for (int i = 0; i < arrayList2.size(); i++) {
                    ((xn) arrayList2.get(i)).d.recordPositions = false;
                }
            }
            ArrayList arrayList3 = this.c;
            short s = z7b.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout2 = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i2 = measuredWidth;
            v04Var = this;
            z7b.a(v04Var, layout2, 0, i2, (Spanned) getText(), stack, arrayList, arrayList3);
            if (v04Var.K && (ynVar = v04Var.I) != null) {
                ArrayList arrayList4 = ynVar.a;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ((xn) arrayList4.get(i3)).d.recordPositions = true;
                }
            }
        } else {
            v04Var = this;
        }
        v04Var.invalidate();
    }

    public final void i(z7b z7bVar, float f, float f2) {
        if (!this.d) {
            this.w = f;
            this.x = f2;
            this.y = false;
            removeCallbacks(this.N);
            j(true, false);
            z7bVar.q = new u04(this, (byte) 0);
            float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((z7b) obj).j(f, f2, sqrt, false);
            }
        }
    }

    public final void j(boolean z, boolean z2) {
        w5c[] w5cVarArr;
        this.d = z;
        Editable text = getText();
        if (text != null) {
            for (w5c w5cVar : (w5c[]) text.getSpans(0, text.length(), w5c.class)) {
                if (w5cVar.b()) {
                    v5c v5cVar = w5cVar.b;
                    if (z) {
                        v5cVar.a |= 512;
                    } else {
                        v5cVar.a &= -513;
                    }
                }
            }
        }
        this.h = true;
        setText(text, TextView.BufferType.EDITABLE);
        setSelection(this.r, this.s);
        this.h = false;
        if (z2) {
            h();
        }
    }

    public final void k(boolean z) {
        int i;
        if (this.K) {
            if (getLayout() != null && getLayout().getText() != null) {
                i = getLayout().getText().length();
            } else {
                i = 0;
            }
            if (!z && this.L == getLayout() && this.M == i) {
                return;
            }
            this.I = co.update(e(), this, this.I, getLayout());
            this.L = getLayout();
            this.M = i;
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k(true);
        g(false);
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.N);
        co.release(this, this.I);
    }

    @Override
    public void onDraw(Canvas canvas) {
        int color;
        canvas.save();
        if (this.P && getScrollY() != 0) {
            canvas.clipRect(-cn.M(3.0f), (getScrollY() - super.getExtendedPaddingTop()) - this.S, getMeasuredWidth(), ((getScrollY() + getMeasuredHeight()) + super.getExtendedPaddingBottom()) - this.S);
        }
        int paddingLeft = getPaddingLeft();
        ArrayList arrayList = this.a;
        int i = 0;
        if (!arrayList.isEmpty()) {
            this.n.rewind();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Rect bounds = ((z7b) obj).getBounds();
                this.n.addRect(bounds.left + paddingLeft, bounds.top, bounds.right + paddingLeft, bounds.bottom, Path.Direction.CW);
            }
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
        }
        g(false);
        for (int i3 = 0; i3 < this.c.size(); i3++) {
            int width = getWidth();
            int i4 = this.H;
            getPaint();
            ((hi9) this.c.get(i3)).a(canvas, width, i4);
        }
        k(false);
        boolean z = this.T;
        if (z) {
            y18 y18Var = this.U;
            y18 y18Var2 = y18Var;
            if (y18Var == null) {
                ?? canvas2 = new Canvas();
                this.U = canvas2;
                y18Var2 = canvas2;
            }
            y18Var2.a = canvas;
            super.onDraw(y18Var2);
        } else {
            super.onDraw(canvas);
        }
        if (this.K && this.I != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), 0.0f);
            co.drawAnimatedEmojis(canvas, getLayout(), this.I, 0.0f, arrayList, computeVerticalScrollOffset() - cn.M(6.0f), computeVerticalScrollOffset() + computeVerticalScrollExtent(), 0.0f, 1.0f, this.J);
            canvas.restore();
        }
        canvas.restore();
        if (!arrayList.isEmpty()) {
            if (((z7b) arrayList.get(0)).f()) {
                canvas.save();
                canvas.clipPath(this.n);
                this.n.rewind();
                ((z7b) arrayList.get(0)).e(this.n);
                canvas.clipPath(this.n);
                canvas.translate(0.0f, -getPaddingTop());
                if (z) {
                    y18 y18Var3 = this.U;
                    y18 y18Var4 = y18Var3;
                    if (y18Var3 == null) {
                        ?? canvas3 = new Canvas();
                        this.U = canvas3;
                        y18Var4 = canvas3;
                    }
                    y18Var4.a = canvas;
                    super.onDraw(y18Var4);
                } else {
                    super.onDraw(canvas);
                }
                canvas.restore();
            }
            int width2 = getWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.O;
            rect.set(0, (int) ((getScrollY() - super.getExtendedPaddingTop()) - this.S), width2, (int) (((getScrollY() + measuredHeight) + super.getExtendedPaddingBottom()) - this.S));
            canvas.save();
            canvas.clipRect(rect);
            canvas.translate(paddingLeft, 0.0f);
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                z7b z7bVar = (z7b) obj2;
                Rect bounds2 = z7bVar.getBounds();
                int i5 = rect.top;
                int i6 = bounds2.bottom;
                if ((i5 <= i6 && rect.bottom >= bounds2.top) || (bounds2.top <= rect.bottom && i6 >= i5)) {
                    if (z7bVar.y) {
                        color = this.H;
                    } else {
                        color = getPaint().getColor();
                    }
                    z7bVar.h(color);
                    z7bVar.draw(canvas);
                }
            }
            canvas.restore();
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g(false);
    }

    @Override
    public void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (this.h) {
            return;
        }
        this.r = i;
        this.s = i2;
        d();
    }

    @Override
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f();
    }

    @Override
    public void onTextChanged(java.lang.CharSequence r7, int r8, int r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v04.onTextChanged(java.lang.CharSequence, int, int, int):void");
    }

    public void setClipToPadding(boolean z) {
        this.P = z;
    }

    public void setEmojiColor(Integer num) {
        int intValue;
        this.R = num;
        if (num == null) {
            intValue = this.Q;
        } else {
            intValue = num.intValue();
        }
        this.J = new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
        invalidate();
    }

    public void setOffsetY(float f) {
        this.S = f;
        invalidate();
    }

    public void setShouldRevealSpoilersByTouch(boolean z) {
        this.e = z;
    }

    @Override
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (!this.h) {
            this.d = false;
            Stack stack = this.b;
            if (stack != null) {
                stack.clear();
            }
        }
        super.setText(charSequence, bufferType);
    }

    @Override
    public void setTextColor(int i) {
        this.Q = i;
        super.setTextColor(i);
        Integer num = this.R;
        if (num != null) {
            i = num.intValue();
        }
        this.J = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
    }
}
