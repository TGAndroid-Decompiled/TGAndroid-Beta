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
public abstract class dw3 extends EditText {
    public static Boolean a0;
    public int E;
    public km F;
    public PorterDuffColorFilter G;
    public boolean H;
    public Layout I;
    public int J;
    public final cw3 K;
    public final Rect L;
    public boolean M;
    public int N;
    public Integer O;
    public float P;
    public final boolean Q;
    public hr7 R;
    public int S;
    public int T;
    public boolean[] U;
    public boolean V;
    public boolean W;
    public final ArrayList a;
    public final Stack b;
    public ArrayList c;
    public boolean d;
    public boolean e;
    public final kl0 f;
    public boolean h;
    private Path n;
    public int r;
    public int s;
    public float w;
    public float x;
    public boolean y;

    public dw3(Context context) {
        super(context, null, 0, 2131755179);
        String str;
        boolean z = false;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = new Stack();
        this.c = new ArrayList();
        this.e = true;
        this.n = new Path();
        this.H = true;
        this.I = null;
        this.K = new cw3(this, (byte) 2);
        this.L = new Rect();
        Boolean bool = a0;
        if (bool == null) {
            String str2 = Build.MANUFACTURER;
            if ((str2 == null || (!str2.toLowerCase().contains("honor") && !str2.toLowerCase().contains("huawei") && !str2.toLowerCase().contains("alps") && !str2.toLowerCase().contains("vivo") && !str2.toLowerCase().contains("oppo") && !str2.toLowerCase().contains("oneplus") && !str2.toLowerCase().contains("realme"))) && ((str = Build.MODEL) == null || !str.toLowerCase().contains("mediapad"))) {
                z = true;
            }
            bool = Boolean.valueOf(z);
            a0 = bool;
        }
        this.Q = bool.booleanValue();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            this.f = new kl0(this, arrayList, new dv2(this, (byte) 29));
        }
    }

    public final void d() {
        CharSequence charSequence;
        psb[] psbVarArr;
        int i;
        int i2;
        if (getLayout() != null) {
            charSequence = getLayout().getText();
        } else {
            charSequence = null;
        }
        boolean z = charSequence instanceof Spannable;
        cw3 cw3Var = this.K;
        boolean z2 = false;
        if (z) {
            Spannable spannable = (Spannable) charSequence;
            for (psb psbVar : (psb[]) spannable.getSpans(0, spannable.length(), psb.class)) {
                int spanStart = spannable.getSpanStart(psbVar);
                int spanEnd = spannable.getSpanEnd(psbVar);
                if (psbVar.b() && ((spanStart > (i = this.r) && spanEnd < this.s) || ((i > spanStart && i < spanEnd) || ((i2 = this.s) > spanStart && i2 < spanEnd)))) {
                    removeCallbacks(cw3Var);
                    this.y = false;
                    z2 = true;
                    break;
                }
            }
        }
        if (this.d && !z2 && !this.y) {
            this.y = true;
            postDelayed(cw3Var, 10000L);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        a79 a79Var;
        boolean z3;
        kl0 kl0Var;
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
                w69 w69Var = (w69) obj;
                re4 re4Var = w69Var.e.K;
                if (w69Var.b() && w69Var.g.contains(motionEvent.getX(), motionEvent.getY() - paddingTop)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (re4Var != null) {
                        re4Var.d(z2);
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (re4Var != null && re4Var.c && z2) {
                        w69Var.e.e = !a79Var.e;
                        g(true);
                        z = true;
                    }
                    if (re4Var != null) {
                        re4Var.d(false);
                    }
                } else if (motionEvent.getAction() == 3 && re4Var != null) {
                    re4Var.d(false);
                }
                if ((re4Var != null && re4Var.c) || z) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        if (!z) {
            if (this.e && (kl0Var = this.f) != null && ((GestureDetector) ((nz3) kl0Var.d).b).onTouchEvent(motionEvent)) {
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
        return dm.f();
    }

    public final void f() {
        psb[] psbVarArr;
        Editable text = getText();
        if (text != null) {
            for (psb psbVar : (psb[]) text.getSpans(0, text.length(), psb.class)) {
                if (psbVar.b()) {
                    boolean z = this.d;
                    osb osbVar = psbVar.b;
                    if (z) {
                        osbVar.a |= 512;
                    } else {
                        osbVar.a &= -513;
                    }
                }
            }
        }
        h();
    }

    public final void g(boolean z) {
        int i;
        if (this.V) {
            this.W = true;
            return;
        }
        int i2 = 0;
        if (getLayout() != null && getLayout().getText() != null) {
            i = getLayout().getText().length();
        } else {
            i = 0;
        }
        if (z || this.S != i) {
            this.T = 2;
            this.S = i;
        }
        if (this.T > 0) {
            boolean[] zArr = this.U;
            if (zArr == null) {
                zArr = new boolean[1];
                this.U = zArr;
            }
            zArr[0] = false;
            this.W = false;
            this.V = true;
            this.c = a79.f(this, getLayout(), this.c, this.U);
            if (this.W) {
                this.c = a79.f(this, getLayout(), this.c, this.U);
            }
            this.V = false;
            this.W = false;
            if (this.U[0]) {
                float textSize = getTextSize();
                setTextSize(0, 1.0f + textSize);
                setTextSize(0, textSize);
            }
            this.T--;
            if (getLayout() != null && getLayout().getText() != null) {
                i2 = getLayout().getText().length();
            }
            this.S = i2;
        }
    }

    public float getOffsetY() {
        return this.P;
    }

    public CharSequence getTextToUse() {
        Editable text = getText();
        if (text == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        y69[] y69VarArr = (y69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), y69.class);
        for (int length = y69VarArr.length - 1; length >= 0; length--) {
            y69 y69Var = y69VarArr[length];
            int spanStart = spannableStringBuilder.getSpanStart(y69Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(y69Var);
            spannableStringBuilder.removeSpan(y69Var);
            spannableStringBuilder.delete(spanStart, spanEnd);
        }
        return spannableStringBuilder;
    }

    public final void h() {
        dw3 dw3Var;
        km kmVar;
        km kmVar2;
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
            if (this.H && (kmVar2 = this.F) != null) {
                ArrayList arrayList2 = kmVar2.a;
                for (int i = 0; i < arrayList2.size(); i++) {
                    ((jm) arrayList2.get(i)).d.recordPositions = false;
                }
            }
            ArrayList arrayList3 = this.c;
            short s = eva.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout2 = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i2 = measuredWidth;
            dw3Var = this;
            eva.a(dw3Var, layout2, 0, i2, (Spanned) getText(), stack, arrayList, arrayList3);
            if (dw3Var.H && (kmVar = dw3Var.F) != null) {
                ArrayList arrayList4 = kmVar.a;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ((jm) arrayList4.get(i3)).d.recordPositions = true;
                }
            }
        } else {
            dw3Var = this;
        }
        dw3Var.invalidate();
    }

    public final void i(eva evaVar, float f, float f2) {
        if (!this.d) {
            this.w = f;
            this.x = f2;
            this.y = false;
            removeCallbacks(this.K);
            j(true, false);
            evaVar.q = new cw3(this, (byte) 0);
            float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((eva) obj).k(f, f2, sqrt, false);
            }
        }
    }

    public final void j(boolean z, boolean z2) {
        psb[] psbVarArr;
        this.d = z;
        Editable text = getText();
        if (text != null) {
            for (psb psbVar : (psb[]) text.getSpans(0, text.length(), psb.class)) {
                if (psbVar.b()) {
                    osb osbVar = psbVar.b;
                    if (z) {
                        osbVar.a |= 512;
                    } else {
                        osbVar.a &= -513;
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
        if (this.H) {
            if (getLayout() != null && getLayout().getText() != null) {
                i = getLayout().getText().length();
            } else {
                i = 0;
            }
            if (!z && this.I == getLayout() && this.J == i) {
                return;
            }
            this.F = om.update(e(), this, this.F, getLayout());
            this.I = getLayout();
            this.J = i;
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
        removeCallbacks(this.K);
        om.release(this, this.F);
    }

    @Override
    public void onDraw(Canvas canvas) {
        int color;
        canvas.save();
        if (this.M && getScrollY() != 0) {
            canvas.clipRect(-ol.M(3.0f), (getScrollY() - super.getExtendedPaddingTop()) - this.P, getMeasuredWidth(), ((getScrollY() + getMeasuredHeight()) + super.getExtendedPaddingBottom()) - this.P);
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
                Rect bounds = ((eva) obj).getBounds();
                this.n.addRect(bounds.left + paddingLeft, bounds.top, bounds.right + paddingLeft, bounds.bottom, Path.Direction.CW);
            }
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
        }
        g(false);
        for (int i3 = 0; i3 < this.c.size(); i3++) {
            int width = getWidth();
            int i4 = this.E;
            getPaint();
            ((w69) this.c.get(i3)).a(canvas, width, i4);
        }
        k(false);
        boolean z = this.Q;
        if (z) {
            hr7 hr7Var = this.R;
            hr7 hr7Var2 = hr7Var;
            if (hr7Var == null) {
                ?? canvas2 = new Canvas();
                this.R = canvas2;
                hr7Var2 = canvas2;
            }
            hr7Var2.a = canvas;
            super.onDraw(hr7Var2);
        } else {
            super.onDraw(canvas);
        }
        if (this.H && this.F != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), 0.0f);
            om.drawAnimatedEmojis(canvas, getLayout(), this.F, 0.0f, arrayList, computeVerticalScrollOffset() - ol.M(6.0f), computeVerticalScrollOffset() + computeVerticalScrollExtent(), 0.0f, 1.0f, this.G);
            canvas.restore();
        }
        canvas.restore();
        if (!arrayList.isEmpty()) {
            if (((eva) arrayList.get(0)).f()) {
                canvas.save();
                canvas.clipPath(this.n);
                this.n.rewind();
                ((eva) arrayList.get(0)).e(this.n);
                canvas.clipPath(this.n);
                canvas.translate(0.0f, -getPaddingTop());
                if (z) {
                    hr7 hr7Var3 = this.R;
                    hr7 hr7Var4 = hr7Var3;
                    if (hr7Var3 == null) {
                        ?? canvas3 = new Canvas();
                        this.R = canvas3;
                        hr7Var4 = canvas3;
                    }
                    hr7Var4.a = canvas;
                    super.onDraw(hr7Var4);
                } else {
                    super.onDraw(canvas);
                }
                canvas.restore();
            }
            int width2 = getWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.L;
            rect.set(0, (int) ((getScrollY() - super.getExtendedPaddingTop()) - this.P), width2, (int) (((getScrollY() + measuredHeight) + super.getExtendedPaddingBottom()) - this.P));
            canvas.save();
            canvas.clipRect(rect);
            canvas.translate(paddingLeft, 0.0f);
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                eva evaVar = (eva) obj2;
                Rect bounds2 = evaVar.getBounds();
                int i5 = rect.top;
                int i6 = bounds2.bottom;
                if ((i5 <= i6 && rect.bottom >= bounds2.top) || (bounds2.top <= rect.bottom && i6 >= i5)) {
                    if (evaVar.y) {
                        color = this.E;
                    } else {
                        color = getPaint().getColor();
                    }
                    evaVar.i(color);
                    evaVar.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw3.onTextChanged(java.lang.CharSequence, int, int, int):void");
    }

    public void setClipToPadding(boolean z) {
        this.M = z;
    }

    public void setEmojiColor(Integer num) {
        int intValue;
        this.O = num;
        if (num == null) {
            intValue = this.N;
        } else {
            intValue = num.intValue();
        }
        this.G = new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
        invalidate();
    }

    public void setOffsetY(float f) {
        this.P = f;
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
        this.N = i;
        super.setTextColor(i);
        Integer num = this.O;
        if (num != null) {
            i = num.intValue();
        }
        this.G = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
    }
}
