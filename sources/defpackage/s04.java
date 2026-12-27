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
public abstract class s04 extends EditText {
    public static Boolean d0;
    public int H;
    public wn I;
    public PorterDuffColorFilter J;
    public boolean K;
    public Layout L;
    public int M;
    public final r04 N;
    public final Rect O;
    public boolean P;
    public int Q;
    public Integer R;
    public float S;
    public final boolean T;
    public g28 U;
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
    public final kn0 f;
    public boolean h;
    private Path n;
    public int r;
    public int s;
    public float w;
    public float x;
    public boolean y;

    public s04(Context context) {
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
        this.N = new r04(this, (byte) 2);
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
            this.f = new kn0(this, arrayList, new ux3(this, (byte) 1));
        }
    }

    public final void d() {
        CharSequence charSequence;
        hqd[] hqdVarArr;
        int i;
        int i2;
        if (getLayout() != null) {
            charSequence = getLayout().getText();
        } else {
            charSequence = null;
        }
        boolean z = charSequence instanceof Spannable;
        r04 r04Var = this.N;
        boolean z2 = false;
        if (z) {
            Spannable spannable = (Spannable) charSequence;
            for (hqd hqdVar : (hqd[]) spannable.getSpans(0, spannable.length(), hqd.class)) {
                int spanStart = spannable.getSpanStart(hqdVar);
                int spanEnd = spannable.getSpanEnd(hqdVar);
                if (hqdVar.b() && ((spanStart > (i = this.r) && spanEnd < this.s) || ((i > spanStart && i < spanEnd) || ((i2 = this.s) > spanStart && i2 < spanEnd)))) {
                    removeCallbacks(r04Var);
                    this.y = false;
                    z2 = true;
                    break;
                }
            }
        }
        if (this.d && !z2 && !this.y) {
            this.y = true;
            postDelayed(r04Var, 10000L);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        gj9 gj9Var;
        boolean z3;
        kn0 kn0Var;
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
                cj9 cj9Var = (cj9) obj;
                jk4 jk4Var = cj9Var.e.N;
                if (cj9Var.b() && cj9Var.g.contains(motionEvent.getX(), motionEvent.getY() - paddingTop)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (jk4Var != null) {
                        jk4Var.d(z2);
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (jk4Var != null && jk4Var.c && z2) {
                        cj9Var.e.e = !gj9Var.e;
                        g(true);
                        z = true;
                    }
                    if (jk4Var != null) {
                        jk4Var.d(false);
                    }
                } else if (motionEvent.getAction() == 3 && jk4Var != null) {
                    jk4Var.d(false);
                }
                if ((jk4Var != null && jk4Var.c) || z) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        if (!z) {
            if (this.e && (kn0Var = this.f) != null && ((GestureDetector) ((hk3) kn0Var.d).b).onTouchEvent(motionEvent)) {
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
        return pn.f();
    }

    public final void f() {
        hqd[] hqdVarArr;
        Editable text = getText();
        if (text != null) {
            for (hqd hqdVar : (hqd[]) text.getSpans(0, text.length(), hqd.class)) {
                if (hqdVar.b()) {
                    boolean z = this.d;
                    gqd gqdVar = hqdVar.b;
                    if (z) {
                        gqdVar.a |= 512;
                    } else {
                        gqdVar.a &= -513;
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
            this.c = gj9.f(this, getLayout(), this.c, this.a0);
            if (this.c0) {
                this.c = gj9.f(this, getLayout(), this.c, this.a0);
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
        ej9[] ej9VarArr = (ej9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ej9.class);
        for (int length = ej9VarArr.length - 1; length >= 0; length--) {
            ej9 ej9Var = ej9VarArr[length];
            int spanStart = spannableStringBuilder.getSpanStart(ej9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(ej9Var);
            spannableStringBuilder.removeSpan(ej9Var);
            spannableStringBuilder.delete(spanStart, spanEnd);
        }
        return spannableStringBuilder;
    }

    public final void h() {
        s04 s04Var;
        wn wnVar;
        wn wnVar2;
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
            if (this.K && (wnVar2 = this.I) != null) {
                ArrayList arrayList2 = wnVar2.a;
                for (int i = 0; i < arrayList2.size(); i++) {
                    ((vn) arrayList2.get(i)).d.recordPositions = false;
                }
            }
            ArrayList arrayList3 = this.c;
            short s = r8b.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout2 = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i2 = measuredWidth;
            s04Var = this;
            r8b.a(s04Var, layout2, 0, i2, (Spanned) getText(), stack, arrayList, arrayList3);
            if (s04Var.K && (wnVar = s04Var.I) != null) {
                ArrayList arrayList4 = wnVar.a;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ((vn) arrayList4.get(i3)).d.recordPositions = true;
                }
            }
        } else {
            s04Var = this;
        }
        s04Var.invalidate();
    }

    public final void i(r8b r8bVar, float f, float f2) {
        if (!this.d) {
            this.w = f;
            this.x = f2;
            this.y = false;
            removeCallbacks(this.N);
            j(true, false);
            r8bVar.q = new r04(this, (byte) 0);
            float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((r8b) obj).j(f, f2, sqrt, false);
            }
        }
    }

    public final void j(boolean z, boolean z2) {
        hqd[] hqdVarArr;
        this.d = z;
        Editable text = getText();
        if (text != null) {
            for (hqd hqdVar : (hqd[]) text.getSpans(0, text.length(), hqd.class)) {
                if (hqdVar.b()) {
                    gqd gqdVar = hqdVar.b;
                    if (z) {
                        gqdVar.a |= 512;
                    } else {
                        gqdVar.a &= -513;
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
            this.I = ao.update(e(), this, this.I, getLayout());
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
        ao.release(this, this.I);
    }

    @Override
    public void onDraw(Canvas canvas) {
        int color;
        canvas.save();
        if (this.P && getScrollY() != 0) {
            canvas.clipRect(-an.M(3.0f), (getScrollY() - super.getExtendedPaddingTop()) - this.S, getMeasuredWidth(), ((getScrollY() + getMeasuredHeight()) + super.getExtendedPaddingBottom()) - this.S);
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
                Rect bounds = ((r8b) obj).getBounds();
                this.n.addRect(bounds.left + paddingLeft, bounds.top, bounds.right + paddingLeft, bounds.bottom, Path.Direction.CW);
            }
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
        }
        g(false);
        for (int i3 = 0; i3 < this.c.size(); i3++) {
            int width = getWidth();
            int i4 = this.H;
            getPaint();
            ((cj9) this.c.get(i3)).a(canvas, width, i4);
        }
        k(false);
        boolean z = this.T;
        if (z) {
            g28 g28Var = this.U;
            g28 g28Var2 = g28Var;
            if (g28Var == null) {
                ?? canvas2 = new Canvas();
                this.U = canvas2;
                g28Var2 = canvas2;
            }
            g28Var2.a = canvas;
            super.onDraw(g28Var2);
        } else {
            super.onDraw(canvas);
        }
        if (this.K && this.I != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), 0.0f);
            ao.drawAnimatedEmojis(canvas, getLayout(), this.I, 0.0f, arrayList, computeVerticalScrollOffset() - an.M(6.0f), computeVerticalScrollOffset() + computeVerticalScrollExtent(), 0.0f, 1.0f, this.J);
            canvas.restore();
        }
        canvas.restore();
        if (!arrayList.isEmpty()) {
            if (((r8b) arrayList.get(0)).f()) {
                canvas.save();
                canvas.clipPath(this.n);
                this.n.rewind();
                ((r8b) arrayList.get(0)).e(this.n);
                canvas.clipPath(this.n);
                canvas.translate(0.0f, -getPaddingTop());
                if (z) {
                    g28 g28Var3 = this.U;
                    g28 g28Var4 = g28Var3;
                    if (g28Var3 == null) {
                        ?? canvas3 = new Canvas();
                        this.U = canvas3;
                        g28Var4 = canvas3;
                    }
                    g28Var4.a = canvas;
                    super.onDraw(g28Var4);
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
                r8b r8bVar = (r8b) obj2;
                Rect bounds2 = r8bVar.getBounds();
                int i5 = rect.top;
                int i6 = bounds2.bottom;
                if ((i5 <= i6 && rect.bottom >= bounds2.top) || (bounds2.top <= rect.bottom && i6 >= i5)) {
                    if (r8bVar.y) {
                        color = this.H;
                    } else {
                        color = getPaint().getColor();
                    }
                    r8bVar.h(color);
                    r8bVar.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s04.onTextChanged(java.lang.CharSequence, int, int, int):void");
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
