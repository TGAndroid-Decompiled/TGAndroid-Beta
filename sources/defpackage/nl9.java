package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.inputmethod.InputMethodManager;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class nl9 extends zv3 implements ptb {
    public int A2;
    public final kl9 B2;
    public int C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public int G2;
    public final kl9 H2;
    public float I2;
    public float J2;
    public long K2;
    public int L2;
    public mo9 M2;
    public boolean N2;
    public final il9 O2;
    public ml9 f2;
    public ll9 g2;
    public final stb h2;
    public int i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public boolean p2;
    public boolean q2;
    public boolean r2;
    public da6 s2;
    public Paint t2;
    public Layout u2;
    public int v2;
    public boolean w2;
    public final g52 x2;
    public TL_iv.PageBlock y2;
    public long z2;

    public nl9(Context context, stb stbVar) {
        super(context, stbVar);
        boolean z;
        this.i2 = ygc.t0;
        this.v2 = -1;
        this.w2 = true;
        this.x2 = new g52(this, (byte) 1);
        this.A2 = -1;
        this.B2 = new kl9(this, (byte) 0);
        this.C2 = xtb.G6;
        this.H2 = new kl9(this, (byte) 1);
        this.O2 = new il9(this, (byte) 0);
        this.h2 = stbVar;
        this.d2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        q38 q38Var = new q38((byte) 3);
        dm2 dm2Var = new dm2(this, (byte) 1);
        setCustomSelectionActionModeCallback(q38Var);
        setCustomInsertionActionModeCallback(dm2Var);
        setOnLongClickListener(new lt(this, (byte) 12));
        if (length() == 0) {
            z = true;
        } else {
            z = false;
        }
        setLongClickable(z);
        setOnEditorActionListener(new j(this, (byte) 21));
        addTextChangedListener(new jl9(this));
        this.D2 = false;
        this.E2 = true;
        updateColors();
    }

    @Override
    public final iec C(String str) {
        return wr9.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            mo9[] mo9VarArr = (mo9[]) text.getSpans(0, text.length(), mo9.class);
            for (mo9 mo9Var : mo9VarArr) {
                mo9Var.d(text);
            }
            for (mo9 mo9Var2 : mo9VarArr) {
                mo9Var2.a(this.i2, this.h2, this);
            }
        }
    }

    public final void L() {
        un4 un4Var = this.Z0;
        if (un4Var != null) {
            try {
                un4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final mo9 M(float f, float f2) {
        int totalPaddingTop;
        mo9[] mo9VarArr;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (mo9 mo9Var : (mo9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), mo9.class)) {
                int spanStart = text.getSpanStart(mo9Var);
                int spanEnd = text.getSpanEnd(mo9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - ol.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + ol.M(2.0f)) {
                        return mo9Var;
                    }
                }
            }
        }
        return null;
    }

    public final void N() {
        int max = Math.max(0, getSelectionStart());
        int max2 = Math.max(0, getSelectionEnd());
        if (max > max2) {
            max2 = max;
            max = max2;
        }
        this.k2 = true;
        getText().replace(max, max2, "\n");
        this.k2 = false;
        setSelection(max + 1);
    }

    public final void O() {
        if (!this.p2) {
            return;
        }
        this.q2 = true;
        int M = ol.M(2.0f);
        CharSequence hint = getHint();
        if (length() == 0 && getWidth() > 0 && !TextUtils.isEmpty(hint)) {
            int max = Math.max(0, Math.round(((getWidth() - (M << 1)) - getPaint().measureText(hint.toString())) / 2.0f));
            super.setGravity(51);
            setPadding(max + M, getPaddingTop(), M, getPaddingBottom());
        } else {
            super.setGravity(17);
            setPadding(M, getPaddingTop(), M, getPaddingBottom());
        }
        this.q2 = false;
    }

    public final void P() {
        ml9 ml9Var = this.f2;
        if (ml9Var != null) {
            ml9Var.e(this);
        }
        requestFocus();
        ol.F3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new il9(this, (byte) 1));
    }

    @Override
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            wr9.o(text, i2, min, i, true, this.y2);
            if ((i & 256) != 0) {
                h();
            }
            xv3 xv3Var = this.U1;
            if (xv3Var != null) {
                xv3Var.o();
            }
            this.w2 = true;
            invalidate();
        }
    }

    @Override
    public final void b(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            if ((i & 1) != 0) {
                this.r2 = false;
            }
            wr9.o(text, i2, min, i, false, this.y2);
            if ((i & 256) != 0) {
                h();
            }
            xv3 xv3Var = this.U1;
            if (xv3Var != null) {
                xv3Var.o();
            }
            this.w2 = true;
            invalidate();
        }
    }

    @Override
    public final int c(int i, int i2) {
        int max;
        int min;
        Editable text = getText();
        if (text == null || (max = Math.max(0, i)) >= (min = Math.min(i2, text.length()))) {
            return 0;
        }
        return wr9.q(max, min, text);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        ml9 ml9Var;
        if (keyEvent.getKeyCode() == 61) {
            if (keyEvent.getAction() == 0 && (ml9Var = this.f2) != null) {
                ml9Var.S(keyEvent.isShiftPressed());
                return true;
            }
        } else {
            int keyCode = keyEvent.getKeyCode();
            if ((keyCode == 66 || keyCode == 160) && this.f2 != null && !this.o2) {
                if (keyEvent.getAction() == 0) {
                    if ((keyEvent.getFlags() & 2) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.l2 && (z || keyEvent.isShiftPressed())) {
                        N();
                        return true;
                    }
                    this.f2.P(this);
                }
            } else {
                return super.dispatchKeyEvent(keyEvent);
            }
        }
        return true;
    }

    @Override
    public stb getResourcesProvider() {
        return this.h2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override
    public final void onDetachedFromWindow() {
        mo9[] mo9VarArr;
        ol.r(this.O2);
        this.M2 = null;
        this.N2 = false;
        Editable text = getText();
        if (text != null) {
            for (mo9 mo9Var : (mo9[]) text.getSpans(0, text.length(), mo9.class)) {
                qp9 qp9Var = mo9Var.b;
                if (qp9Var != null && mo9Var.c == this) {
                    qp9Var.h = null;
                    qp9Var.a.a.h(this);
                    mo9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        qsb[] qsbVarArr;
        int i;
        int i2;
        float f;
        Layout layout = getLayout();
        da6 da6Var = null;
        if (layout == null) {
            this.s2 = null;
            this.u2 = null;
            this.v2 = -1;
        } else {
            CharSequence text = layout.getText();
            if (this.w2 || layout != this.u2 || text.length() != this.v2) {
                this.w2 = false;
                this.u2 = layout;
                this.v2 = text.length();
                this.s2 = null;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    for (qsb qsbVar : (qsb[]) spanned.getSpans(0, spanned.length(), qsb.class)) {
                        int i3 = qsbVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(qsbVar);
                            int spanEnd = spanned.getSpanEnd(qsbVar);
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (da6Var == null) {
                                    da6Var = new da6(true);
                                    da6Var.n = false;
                                }
                                da6Var.d(layout, spanStart, 0.0f);
                                if ((32768 & i3) != 0) {
                                    i = -ol.M(6.0f);
                                } else if ((i3 & 16384) != 0) {
                                    i = ol.M(2.0f);
                                } else {
                                    i = 0;
                                }
                                if (i != 0) {
                                    if (i > 0) {
                                        f = 5.0f;
                                    } else {
                                        f = -2.0f;
                                    }
                                    i2 = ol.M(f) + i;
                                } else {
                                    i2 = 0;
                                }
                                da6Var.o = i2;
                                layout.getSelectionPath(spanStart, spanEnd, da6Var);
                            }
                        }
                    }
                    if (da6Var != null) {
                        da6Var.n = true;
                    }
                    this.s2 = da6Var;
                }
            }
        }
        if (this.s2 != null) {
            if (this.t2 == null) {
                Paint paint = new Paint(1);
                this.t2 = paint;
                paint.setPathEffect(da6.c());
            }
            this.t2.setColor(xtb.v0(xtb.K6, this.h2) & 872415231);
            canvas.save();
            canvas.translate(getPaddingLeft(), this.P);
            canvas.drawPath(this.s2, this.t2);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67 && this.f2 != null) {
            this.z2 = SystemClock.uptimeMillis();
            if (length() == 0) {
                this.f2.G();
                return true;
            } else if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.f2.F(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        ml9 ml9Var = this.f2;
        if (ml9Var != null) {
            ml9Var.s(this, i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        ml9 ml9Var;
        ml9 ml9Var2;
        if (i != 16908319 || (ml9Var2 = this.f2) == null || !ml9Var2.h()) {
            if (i == 16908322 && (ml9Var = this.f2) != null && ml9Var.z(this)) {
                return true;
            }
            return super.onTextContextMenuItem(i);
        }
        return true;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        boolean z;
        boolean z2;
        if (motionEvent.getAction() == 0 && this.f2 != null && isEnabled() && isFocusable()) {
            this.f2.e(this);
        }
        if (!this.n2) {
            int action = motionEvent.getAction();
            mp6 mp6Var = null;
            il9 il9Var = this.O2;
            int i = 0;
            if (action == 0) {
                this.I2 = motionEvent.getX();
                this.J2 = motionEvent.getY();
                this.K2 = motionEvent.getEventTime();
                mo9 M = M(motionEvent.getX(), motionEvent.getY());
                this.M2 = M;
                if (M != null && this.g2 != null) {
                    this.N2 = false;
                    M.b().a.m(true);
                    ol.r(il9Var);
                    ol.e3(il9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.M2 = null;
            } else {
                mo9 mo9Var = this.M2;
                if (mo9Var != null) {
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == mo9Var) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || z) {
                        mo9Var.b().a.m(false);
                        ol.r(il9Var);
                    }
                    if (z) {
                        this.M2 = null;
                        if (!this.N2 && z2 && motionEvent.getAction() == 1) {
                            ((xm9) this.g2).a(this, mo9Var, false);
                        }
                        this.N2 = false;
                    }
                    return true;
                } else if (motionEvent.getAction() == 1) {
                    if (this.L2 == 0) {
                        this.L2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                    }
                    float x = motionEvent.getX() - this.I2;
                    float y = motionEvent.getY() - this.J2;
                    float f2 = (y * y) + (x * x);
                    int i2 = this.L2;
                    if (f2 <= i2 * i2 && motionEvent.getEventTime() - this.K2 < ViewConfiguration.getLongPressTimeout()) {
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        Layout layout = getLayout();
                        Editable text = getText();
                        if (layout != null && text != null && text.length() != 0) {
                            int lineForVertical = layout.getLineForVertical((int) ((y2 - getTotalPaddingTop()) + getScrollY()));
                            float totalPaddingLeft = (x2 - getTotalPaddingLeft()) + getScrollX();
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - ol.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + ol.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                mp6[] mp6VarArr = (mp6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), mp6.class);
                                int length = mp6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    mp6 mp6Var2 = mp6VarArr[i];
                                    int spanStart = text.getSpanStart(mp6Var2);
                                    int spanEnd = text.getSpanEnd(mp6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        if (spanEnd <= text.length()) {
                                            f = layout.getPrimaryHorizontal(spanEnd);
                                        } else {
                                            f = primaryHorizontal;
                                        }
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, f) - ol.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, f) + ol.M(2.0f)) {
                                            mp6Var = mp6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (mp6Var != null) {
                            j92.o0(getContext(), mp6Var.a, new u65(this, mp6Var, (byte) 27), this.h2);
                            return true;
                        }
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentHint(boolean z) {
        if (this.m2 == z) {
            return;
        }
        this.m2 = z;
        this.E2 = true;
        updateColors();
    }

    public void setAllowNewlines(boolean z) {
        this.o2 = z;
    }

    public void setAutoBold(boolean z) {
        this.r2 = z;
    }

    public void setBlock(TL_iv.PageBlock pageBlock) {
        this.y2 = pageBlock;
    }

    public void setCenterEmptyHint(boolean z) {
        if (this.p2 == z) {
            return;
        }
        this.p2 = z;
        if (z) {
            O();
            return;
        }
        int M = ol.M(2.0f);
        setPadding(M, getPaddingTop(), M, getPaddingBottom());
    }

    @Override
    public void setGravity(int i) {
        if (!this.q2) {
            this.p2 = false;
        }
        super.setGravity(i);
    }

    public void setInlineButtonClickListener(ll9 ll9Var) {
        this.g2 = ll9Var;
    }

    public void setInlineButtonContext(int i) {
        this.i2 = i;
        K();
    }

    @Override
    public void setInputType(int i) {
        InputMethodManager inputMethodManager;
        if (getInputType() == i) {
            this.A2 = -1;
        } else if (isFocused() && SystemClock.uptimeMillis() - this.z2 < 500) {
            if (this.A2 < 0) {
                postDelayed(this.B2, 500L);
            }
            this.A2 = i;
        } else {
            this.A2 = -1;
            super.setInputType(i);
            if (isFocused() && (inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method")) != null) {
                inputMethodManager.restartInput(this);
            }
        }
    }

    public void setListener(ml9 ml9Var) {
        this.f2 = ml9Var;
    }

    public void setLocked(boolean z) {
        g52 g52Var;
        boolean z2;
        if (this.n2 == z) {
            return;
        }
        this.n2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            g52Var = this.x2;
            if (i < length) {
                if (filters[i] == g52Var) {
                    z2 = true;
                    break;
                }
                i++;
            } else {
                z2 = false;
                break;
            }
        }
        if (z && !z2) {
            InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
            System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
            inputFilterArr[filters.length] = g52Var;
            setFilters(inputFilterArr);
        }
        boolean z3 = !z;
        setAllowDrawCursor(z3);
        setCursorVisible(z3);
    }

    public void setSoftEnterNewline(boolean z) {
        this.l2 = z;
    }

    @Override
    public void setTextColor(int i) {
        super.setTextColor(i);
        if (!this.F2) {
            this.D2 = true;
        }
    }

    public void setTextColorKey(int i) {
        this.C2 = i;
        this.D2 = false;
        updateColors();
    }

    public void setTextSilently(CharSequence charSequence) {
        this.j2 = true;
        setText(charSequence);
        K();
        setSelection(length());
        this.j2 = false;
    }

    @Override
    public final void updateColors() {
        int v0;
        int v02;
        this.F2 = true;
        try {
            boolean z = this.D2;
            stb stbVar = this.h2;
            if (!z && getCurrentTextColor() != (v02 = xtb.v0(this.C2, stbVar))) {
                setTextColor(v02);
            }
            if (this.E2 || getCurrentHintTextColor() == this.G2) {
                this.E2 = false;
                if (this.m2) {
                    v0 = xtb.p1(0.5f, xtb.v0(xtb.Fi, stbVar));
                } else {
                    v0 = xtb.v0(xtb.H6, stbVar);
                }
                this.G2 = v0;
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.G2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.F2 = false;
            int v03 = xtb.v0(xtb.Xc, stbVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != v03) {
                setLinkTextColor(v03);
            }
            setCursorColor(xtb.v0(xtb.G6, stbVar));
            setHandlesColor(xtb.v0(xtb.l6, stbVar));
            boolean f1 = xtb.f1();
            kl9 kl9Var = this.H2;
            if (!f1) {
                removeCallbacks(kl9Var);
                K();
                return;
            }
            removeCallbacks(kl9Var);
            postDelayed(kl9Var, 100L);
        } catch (Throwable th) {
            this.F2 = false;
            throw th;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
    }
}
