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
public abstract class jw3 extends EditText {
    public static Boolean a0;
    public int E;
    public qm F;
    public PorterDuffColorFilter G;
    public boolean H;
    public Layout I;
    public int J;
    public final iw3 K;
    public final Rect L;
    public boolean M;
    public int N;
    public Integer O;
    public float P;
    public final boolean Q;
    public ct7 R;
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
    public final rl0 f;
    public boolean h;
    private Path n;
    public int r;
    public int s;
    public float w;
    public float x;
    public boolean y;

    public jw3(Context context) {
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
        this.K = new iw3(this, (byte) 2);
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
            this.f = new rl0(this, arrayList, new yv2(this, (byte) 29));
        }
    }

    public final void d() {
        CharSequence charSequence;
        kub[] kubVarArr;
        int i;
        int i2;
        if (getLayout() != null) {
            charSequence = getLayout().getText();
        } else {
            charSequence = null;
        }
        boolean z = charSequence instanceof Spannable;
        iw3 iw3Var = this.K;
        boolean z2 = false;
        if (z) {
            Spannable spannable = (Spannable) charSequence;
            for (kub kubVar : (kub[]) spannable.getSpans(0, spannable.length(), kub.class)) {
                int spanStart = spannable.getSpanStart(kubVar);
                int spanEnd = spannable.getSpanEnd(kubVar);
                if (kubVar.b() && ((spanStart > (i = this.r) && spanEnd < this.s) || ((i > spanStart && i < spanEnd) || ((i2 = this.s) > spanStart && i2 < spanEnd)))) {
                    removeCallbacks(iw3Var);
                    this.y = false;
                    z2 = true;
                    break;
                }
            }
        }
        if (this.d && !z2 && !this.y) {
            this.y = true;
            postDelayed(iw3Var, 10000L);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        t89 t89Var;
        boolean z3;
        rl0 rl0Var;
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
                p89 p89Var = (p89) obj;
                ff4 ff4Var = p89Var.e.K;
                if (p89Var.b() && p89Var.g.contains(motionEvent.getX(), motionEvent.getY() - paddingTop)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (ff4Var != null) {
                        ff4Var.d(z2);
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (ff4Var != null && ff4Var.c && z2) {
                        p89Var.e.e = !t89Var.e;
                        g(true);
                        z = true;
                    }
                    if (ff4Var != null) {
                        ff4Var.d(false);
                    }
                } else if (motionEvent.getAction() == 3 && ff4Var != null) {
                    ff4Var.d(false);
                }
                if ((ff4Var != null && ff4Var.c) || z) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        if (!z) {
            if (this.e && (rl0Var = this.f) != null && ((GestureDetector) ((ad3) rl0Var.d).b).onTouchEvent(motionEvent)) {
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
        return jm.f();
    }

    public final void f() {
        kub[] kubVarArr;
        Editable text = getText();
        if (text != null) {
            for (kub kubVar : (kub[]) text.getSpans(0, text.length(), kub.class)) {
                if (kubVar.b()) {
                    boolean z = this.d;
                    jub jubVar = kubVar.b;
                    if (z) {
                        jubVar.a |= 512;
                    } else {
                        jubVar.a &= -513;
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
            this.c = t89.f(this, getLayout(), this.c, this.U);
            if (this.W) {
                this.c = t89.f(this, getLayout(), this.c, this.U);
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
        r89[] r89VarArr = (r89[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), r89.class);
        for (int length = r89VarArr.length - 1; length >= 0; length--) {
            r89 r89Var = r89VarArr[length];
            int spanStart = spannableStringBuilder.getSpanStart(r89Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(r89Var);
            spannableStringBuilder.removeSpan(r89Var);
            spannableStringBuilder.delete(spanStart, spanEnd);
        }
        return spannableStringBuilder;
    }

    public final void h() {
        jw3 jw3Var;
        qm qmVar;
        qm qmVar2;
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
            if (this.H && (qmVar2 = this.F) != null) {
                ArrayList arrayList2 = qmVar2.a;
                for (int i = 0; i < arrayList2.size(); i++) {
                    ((pm) arrayList2.get(i)).d.recordPositions = false;
                }
            }
            ArrayList arrayList3 = this.c;
            short s = axa.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout2 = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i2 = measuredWidth;
            jw3Var = this;
            axa.a(jw3Var, layout2, 0, i2, (Spanned) getText(), stack, arrayList, arrayList3);
            if (jw3Var.H && (qmVar = jw3Var.F) != null) {
                ArrayList arrayList4 = qmVar.a;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ((pm) arrayList4.get(i3)).d.recordPositions = true;
                }
            }
        } else {
            jw3Var = this;
        }
        jw3Var.invalidate();
    }

    public final void i(axa axaVar, float f, float f2) {
        if (!this.d) {
            this.w = f;
            this.x = f2;
            this.y = false;
            removeCallbacks(this.K);
            j(true, false);
            axaVar.q = new iw3(this, (byte) 0);
            float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((axa) obj).j(f, f2, sqrt, false);
            }
        }
    }

    public final void j(boolean z, boolean z2) {
        kub[] kubVarArr;
        this.d = z;
        Editable text = getText();
        if (text != null) {
            for (kub kubVar : (kub[]) text.getSpans(0, text.length(), kub.class)) {
                if (kubVar.b()) {
                    jub jubVar = kubVar.b;
                    if (z) {
                        jubVar.a |= 512;
                    } else {
                        jubVar.a &= -513;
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
            this.F = um.update(e(), this, this.F, getLayout());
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
        um.release(this, this.F);
    }

    @Override
    public void onDraw(Canvas canvas) {
        int color;
        canvas.save();
        if (this.M && getScrollY() != 0) {
            canvas.clipRect(-ul.M(3.0f), (getScrollY() - super.getExtendedPaddingTop()) - this.P, getMeasuredWidth(), ((getScrollY() + getMeasuredHeight()) + super.getExtendedPaddingBottom()) - this.P);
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
                Rect bounds = ((axa) obj).getBounds();
                this.n.addRect(bounds.left + paddingLeft, bounds.top, bounds.right + paddingLeft, bounds.bottom, Path.Direction.CW);
            }
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
        }
        g(false);
        for (int i3 = 0; i3 < this.c.size(); i3++) {
            int width = getWidth();
            int i4 = this.E;
            getPaint();
            ((p89) this.c.get(i3)).a(canvas, width, i4);
        }
        k(false);
        boolean z = this.Q;
        if (z) {
            ct7 ct7Var = this.R;
            ct7 ct7Var2 = ct7Var;
            if (ct7Var == null) {
                ?? canvas2 = new Canvas();
                this.R = canvas2;
                ct7Var2 = canvas2;
            }
            ct7Var2.a = canvas;
            super.onDraw(ct7Var2);
        } else {
            super.onDraw(canvas);
        }
        if (this.H && this.F != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), 0.0f);
            um.drawAnimatedEmojis(canvas, getLayout(), this.F, 0.0f, arrayList, computeVerticalScrollOffset() - ul.M(6.0f), computeVerticalScrollOffset() + computeVerticalScrollExtent(), 0.0f, 1.0f, this.G);
            canvas.restore();
        }
        canvas.restore();
        if (!arrayList.isEmpty()) {
            if (((axa) arrayList.get(0)).f()) {
                canvas.save();
                canvas.clipPath(this.n);
                this.n.rewind();
                ((axa) arrayList.get(0)).e(this.n);
                canvas.clipPath(this.n);
                canvas.translate(0.0f, -getPaddingTop());
                if (z) {
                    ct7 ct7Var3 = this.R;
                    ct7 ct7Var4 = ct7Var3;
                    if (ct7Var3 == null) {
                        ?? canvas3 = new Canvas();
                        this.R = canvas3;
                        ct7Var4 = canvas3;
                    }
                    ct7Var4.a = canvas;
                    super.onDraw(ct7Var4);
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
                axa axaVar = (axa) obj2;
                Rect bounds2 = axaVar.getBounds();
                int i5 = rect.top;
                int i6 = bounds2.bottom;
                if ((i5 <= i6 && rect.bottom >= bounds2.top) || (bounds2.top <= rect.bottom && i6 >= i5)) {
                    if (axaVar.y) {
                        color = this.E;
                    } else {
                        color = getPaint().getColor();
                    }
                    axaVar.h(color);
                    axaVar.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw3.onTextChanged(java.lang.CharSequence, int, int, int):void");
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
