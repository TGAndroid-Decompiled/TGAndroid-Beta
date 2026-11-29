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
public abstract class kv3 extends EditText {
    public static Boolean a0;
    public int E;
    public dn F;
    public PorterDuffColorFilter G;
    public boolean H;
    public Layout I;
    public int J;
    public final jv3 K;
    public final Rect L;
    public boolean M;
    public int N;
    public Integer O;
    public float P;
    public final boolean Q;
    public so7 R;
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
    public final nl0 f;
    public boolean h;
    private Path n;
    public int r;
    public int s;
    public float w;
    public float x;
    public boolean y;

    public kv3(Context context) {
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
        this.K = new jv3(this, (byte) 2);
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
            this.f = new nl0(this, arrayList, new ks3(this, (byte) 1));
        }
    }

    public final void d() {
        CharSequence charSequence;
        tpb[] tpbVarArr;
        int i;
        int i2;
        if (getLayout() != null) {
            charSequence = getLayout().getText();
        } else {
            charSequence = null;
        }
        boolean z = charSequence instanceof Spannable;
        jv3 jv3Var = this.K;
        boolean z2 = false;
        if (z) {
            Spannable spannable = (Spannable) charSequence;
            for (tpb tpbVar : (tpb[]) spannable.getSpans(0, spannable.length(), tpb.class)) {
                int spanStart = spannable.getSpanStart(tpbVar);
                int spanEnd = spannable.getSpanEnd(tpbVar);
                if (tpbVar.b() && ((spanStart > (i = this.r) && spanEnd < this.s) || ((i > spanStart && i < spanEnd) || ((i2 = this.s) > spanStart && i2 < spanEnd)))) {
                    removeCallbacks(jv3Var);
                    this.y = false;
                    z2 = true;
                    break;
                }
            }
        }
        if (this.d && !z2 && !this.y) {
            this.y = true;
            postDelayed(jv3Var, 10000L);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        g49 g49Var;
        boolean z3;
        nl0 nl0Var;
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
                c49 c49Var = (c49) obj;
                cd4 cd4Var = c49Var.e.K;
                if (c49Var.b() && c49Var.g.contains(motionEvent.getX(), motionEvent.getY() - paddingTop)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (cd4Var != null) {
                        cd4Var.d(z2);
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (cd4Var != null && cd4Var.c && z2) {
                        c49Var.e.e = !g49Var.e;
                        g(true);
                        z = true;
                    }
                    if (cd4Var != null) {
                        cd4Var.d(false);
                    }
                } else if (motionEvent.getAction() == 3 && cd4Var != null) {
                    cd4Var.d(false);
                }
                if ((cd4Var != null && cd4Var.c) || z) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        if (!z) {
            if (this.e && (nl0Var = this.f) != null && ((GestureDetector) ((dj4) nl0Var.d).b).onTouchEvent(motionEvent)) {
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
        return wm.f();
    }

    public final void f() {
        tpb[] tpbVarArr;
        Editable text = getText();
        if (text != null) {
            for (tpb tpbVar : (tpb[]) text.getSpans(0, text.length(), tpb.class)) {
                if (tpbVar.b()) {
                    boolean z = this.d;
                    spb spbVar = tpbVar.b;
                    if (z) {
                        spbVar.a |= 512;
                    } else {
                        spbVar.a &= -513;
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
            this.c = g49.f(this, getLayout(), this.c, this.U);
            if (this.W) {
                this.c = g49.f(this, getLayout(), this.c, this.U);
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
        e49[] e49VarArr = (e49[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), e49.class);
        for (int length = e49VarArr.length - 1; length >= 0; length--) {
            e49 e49Var = e49VarArr[length];
            int spanStart = spannableStringBuilder.getSpanStart(e49Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(e49Var);
            spannableStringBuilder.removeSpan(e49Var);
            spannableStringBuilder.delete(spanStart, spanEnd);
        }
        return spannableStringBuilder;
    }

    public final void h() {
        kv3 kv3Var;
        dn dnVar;
        dn dnVar2;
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
            if (this.H && (dnVar2 = this.F) != null) {
                ArrayList arrayList2 = dnVar2.a;
                for (int i = 0; i < arrayList2.size(); i++) {
                    ((cn) arrayList2.get(i)).d.recordPositions = false;
                }
            }
            ArrayList arrayList3 = this.c;
            short s = isa.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout2 = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i2 = measuredWidth;
            kv3Var = this;
            isa.a(kv3Var, layout2, 0, i2, (Spanned) getText(), stack, arrayList, arrayList3);
            if (kv3Var.H && (dnVar = kv3Var.F) != null) {
                ArrayList arrayList4 = dnVar.a;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ((cn) arrayList4.get(i3)).d.recordPositions = true;
                }
            }
        } else {
            kv3Var = this;
        }
        kv3Var.invalidate();
    }

    public final void i(isa isaVar, float f, float f2) {
        if (!this.d) {
            this.w = f;
            this.x = f2;
            this.y = false;
            removeCallbacks(this.K);
            j(true, false);
            isaVar.q = new jv3(this, (byte) 0);
            float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((isa) obj).j(f, f2, sqrt, false);
            }
        }
    }

    public final void j(boolean z, boolean z2) {
        tpb[] tpbVarArr;
        this.d = z;
        Editable text = getText();
        if (text != null) {
            for (tpb tpbVar : (tpb[]) text.getSpans(0, text.length(), tpb.class)) {
                if (tpbVar.b()) {
                    spb spbVar = tpbVar.b;
                    if (z) {
                        spbVar.a |= 512;
                    } else {
                        spbVar.a &= -513;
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
            this.F = hn.update(e(), this, this.F, getLayout());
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
        hn.release(this, this.F);
    }

    @Override
    public void onDraw(Canvas canvas) {
        int color;
        canvas.save();
        if (this.M && getScrollY() != 0) {
            canvas.clipRect(-hm.L(3.0f), (getScrollY() - super.getExtendedPaddingTop()) - this.P, getMeasuredWidth(), ((getScrollY() + getMeasuredHeight()) + super.getExtendedPaddingBottom()) - this.P);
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
                Rect bounds = ((isa) obj).getBounds();
                this.n.addRect(bounds.left + paddingLeft, bounds.top, bounds.right + paddingLeft, bounds.bottom, Path.Direction.CW);
            }
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
        }
        g(false);
        for (int i3 = 0; i3 < this.c.size(); i3++) {
            int width = getWidth();
            int i4 = this.E;
            getPaint();
            ((c49) this.c.get(i3)).a(canvas, width, i4);
        }
        k(false);
        boolean z = this.Q;
        if (z) {
            so7 so7Var = this.R;
            so7 so7Var2 = so7Var;
            if (so7Var == null) {
                ?? canvas2 = new Canvas();
                this.R = canvas2;
                so7Var2 = canvas2;
            }
            so7Var2.a = canvas;
            super.onDraw(so7Var2);
        } else {
            super.onDraw(canvas);
        }
        if (this.H && this.F != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), 0.0f);
            hn.drawAnimatedEmojis(canvas, getLayout(), this.F, 0.0f, arrayList, computeVerticalScrollOffset() - hm.L(6.0f), computeVerticalScrollOffset() + computeVerticalScrollExtent(), 0.0f, 1.0f, this.G);
            canvas.restore();
        }
        canvas.restore();
        if (!arrayList.isEmpty()) {
            isa isaVar = (isa) arrayList.get(0);
            if (isaVar.m > 0.0f && isaVar.n > 0.0f) {
                canvas.save();
                canvas.clipPath(this.n);
                this.n.rewind();
                ((isa) arrayList.get(0)).e(this.n);
                canvas.clipPath(this.n);
                canvas.translate(0.0f, -getPaddingTop());
                if (z) {
                    so7 so7Var3 = this.R;
                    so7 so7Var4 = so7Var3;
                    if (so7Var3 == null) {
                        ?? canvas3 = new Canvas();
                        this.R = canvas3;
                        so7Var4 = canvas3;
                    }
                    so7Var4.a = canvas;
                    super.onDraw(so7Var4);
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
                isa isaVar2 = (isa) obj2;
                Rect bounds2 = isaVar2.getBounds();
                int i5 = rect.top;
                int i6 = bounds2.bottom;
                if ((i5 <= i6 && rect.bottom >= bounds2.top) || (bounds2.top <= rect.bottom && i6 >= i5)) {
                    if (isaVar2.y) {
                        color = this.E;
                    } else {
                        color = getPaint().getColor();
                    }
                    isaVar2.h(color);
                    isaVar2.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv3.onTextChanged(java.lang.CharSequence, int, int, int):void");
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
