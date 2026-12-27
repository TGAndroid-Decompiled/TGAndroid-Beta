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
public final class ix9 extends o04 implements hrd {
    public final d72 A2;
    public TL_iv.PageBlock B2;
    public long C2;
    public int D2;
    public final fx9 E2;
    public int F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public int J2;
    public final fx9 K2;
    public float L2;
    public float M2;
    public long N2;
    public int O2;
    public i0a P2;
    public boolean Q2;
    public final dx9 R2;
    public hx9 i2;
    public gx9 j2;
    public final krd k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public boolean p2;
    public boolean q2;
    public boolean r2;
    public boolean s2;
    public boolean t2;
    public boolean u2;
    public fj6 v2;
    public Paint w2;
    public Layout x2;
    public int y2;
    public boolean z2;

    public ix9(Context context, krd krdVar) {
        super(context, krdVar);
        boolean z;
        this.l2 = mfe.w0;
        this.y2 = -1;
        this.z2 = true;
        this.A2 = new d72(this, (byte) 1);
        this.D2 = -1;
        this.E2 = new fx9(this, (byte) 0);
        this.F2 = ord.A6;
        this.K2 = new fx9(this, (byte) 1);
        this.R2 = new dx9(this, (byte) 0);
        this.k2 = krdVar;
        this.g2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        gf8 gf8Var = new gf8((byte) 3);
        vo2 vo2Var = new vo2(this, (byte) 1);
        setCustomSelectionActionModeCallback(gf8Var);
        setCustomInsertionActionModeCallback(vo2Var);
        setOnLongClickListener(new yu(this, (byte) 13));
        if (length() == 0) {
            z = true;
        } else {
            z = false;
        }
        setLongClickable(z);
        setOnEditorActionListener(new t6(this, (byte) 23));
        addTextChangedListener(new ex9(this));
        this.G2 = false;
        this.H2 = true;
        updateColors();
    }

    @Override
    public final rce C(String str) {
        return r3a.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            i0a[] i0aVarArr = (i0a[]) text.getSpans(0, text.length(), i0a.class);
            for (i0a i0aVar : i0aVarArr) {
                i0aVar.d(text);
            }
            for (i0a i0aVar2 : i0aVarArr) {
                i0aVar2.a(this.l2, this.k2, this);
            }
        }
    }

    public final void L() {
        rt4 rt4Var = this.c1;
        if (rt4Var != null) {
            try {
                rt4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final i0a M(float f, float f2) {
        int totalPaddingTop;
        i0a[] i0aVarArr;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (i0a i0aVar : (i0a[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), i0a.class)) {
                int spanStart = text.getSpanStart(i0aVar);
                int spanEnd = text.getSpanEnd(i0aVar);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - an.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + an.M(2.0f)) {
                        return i0aVar;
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
        this.n2 = true;
        getText().replace(max, max2, "\n");
        this.n2 = false;
        setSelection(max + 1);
    }

    public final void O() {
        if (!this.s2) {
            return;
        }
        this.t2 = true;
        int M = an.M(2.0f);
        CharSequence hint = getHint();
        if (length() == 0 && getWidth() > 0 && !TextUtils.isEmpty(hint)) {
            int max = Math.max(0, Math.round(((getWidth() - (M << 1)) - getPaint().measureText(hint.toString())) / 2.0f));
            super.setGravity(51);
            setPadding(max + M, getPaddingTop(), M, getPaddingBottom());
        } else {
            super.setGravity(17);
            setPadding(M, getPaddingTop(), M, getPaddingBottom());
        }
        this.t2 = false;
    }

    public final void P() {
        hx9 hx9Var = this.i2;
        if (hx9Var != null) {
            hx9Var.e(this);
        }
        requestFocus();
        an.J3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new dx9(this, (byte) 1));
    }

    @Override
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            r3a.o(text, i2, min, i, true, this.B2);
            if ((i & 256) != 0) {
                h();
            }
            m04 m04Var = this.X1;
            if (m04Var != null) {
                m04Var.h();
            }
            this.z2 = true;
            invalidate();
        }
    }

    @Override
    public final void b(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            if ((i & 1) != 0) {
                this.u2 = false;
            }
            r3a.o(text, i2, min, i, false, this.B2);
            if ((i & 256) != 0) {
                h();
            }
            m04 m04Var = this.X1;
            if (m04Var != null) {
                m04Var.h();
            }
            this.z2 = true;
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
        return r3a.q(max, min, text);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        hx9 hx9Var;
        if (keyEvent.getKeyCode() == 61) {
            if (keyEvent.getAction() == 0 && (hx9Var = this.i2) != null) {
                hx9Var.Q1(keyEvent.isShiftPressed());
                return true;
            }
        } else {
            int keyCode = keyEvent.getKeyCode();
            if ((keyCode == 66 || keyCode == 160) && this.i2 != null && !this.r2) {
                if (keyEvent.getAction() == 0) {
                    if ((keyEvent.getFlags() & 2) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.o2 && (z || keyEvent.isShiftPressed())) {
                        N();
                        return true;
                    }
                    this.i2.I1(this);
                }
            } else {
                return super.dispatchKeyEvent(keyEvent);
            }
        }
        return true;
    }

    @Override
    public krd getResourcesProvider() {
        return this.k2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override
    public final void onDetachedFromWindow() {
        i0a[] i0aVarArr;
        an.r(this.R2);
        this.P2 = null;
        this.Q2 = false;
        Editable text = getText();
        if (text != null) {
            for (i0a i0aVar : (i0a[]) text.getSpans(0, text.length(), i0a.class)) {
                l1a l1aVar = i0aVar.b;
                if (l1aVar != null && i0aVar.c == this) {
                    l1aVar.h = null;
                    l1aVar.a.a.h(this);
                    i0aVar.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hqd[] hqdVarArr;
        int i;
        int i2;
        float f;
        Layout layout = getLayout();
        fj6 fj6Var = null;
        if (layout == null) {
            this.v2 = null;
            this.x2 = null;
            this.y2 = -1;
        } else {
            CharSequence text = layout.getText();
            if (this.z2 || layout != this.x2 || text.length() != this.y2) {
                this.z2 = false;
                this.x2 = layout;
                this.y2 = text.length();
                this.v2 = null;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    for (hqd hqdVar : (hqd[]) spanned.getSpans(0, spanned.length(), hqd.class)) {
                        int i3 = hqdVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(hqdVar);
                            int spanEnd = spanned.getSpanEnd(hqdVar);
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (fj6Var == null) {
                                    fj6Var = new fj6(true);
                                    fj6Var.n = false;
                                }
                                fj6Var.d(layout, spanStart, 0.0f);
                                if ((32768 & i3) != 0) {
                                    i = -an.M(6.0f);
                                } else if ((i3 & 16384) != 0) {
                                    i = an.M(2.0f);
                                } else {
                                    i = 0;
                                }
                                if (i != 0) {
                                    if (i > 0) {
                                        f = 5.0f;
                                    } else {
                                        f = -2.0f;
                                    }
                                    i2 = an.M(f) + i;
                                } else {
                                    i2 = 0;
                                }
                                fj6Var.o = i2;
                                layout.getSelectionPath(spanStart, spanEnd, fj6Var);
                            }
                        }
                    }
                    if (fj6Var != null) {
                        fj6Var.n = true;
                    }
                    this.v2 = fj6Var;
                }
            }
        }
        if (this.v2 != null) {
            if (this.w2 == null) {
                Paint paint = new Paint(1);
                this.w2 = paint;
                paint.setPathEffect(fj6.c());
            }
            this.w2.setColor(ord.u0(ord.E6, this.k2) & 872415231);
            canvas.save();
            canvas.translate(getPaddingLeft(), this.S);
            canvas.drawPath(this.v2, this.w2);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67 && this.i2 != null) {
            this.C2 = SystemClock.uptimeMillis();
            if (length() == 0) {
                this.i2.x0();
                return true;
            } else if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.i2.w0(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        hx9 hx9Var = this.i2;
        if (hx9Var != null) {
            hx9Var.G(this, i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        hx9 hx9Var;
        hx9 hx9Var2;
        if (i != 16908319 || (hx9Var2 = this.i2) == null || !hx9Var2.p()) {
            if (i == 16908322 && (hx9Var = this.i2) != null && hx9Var.M(this)) {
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
        if (motionEvent.getAction() == 0 && this.i2 != null && isEnabled() && isFocusable()) {
            this.i2.e(this);
        }
        if (!this.q2) {
            int action = motionEvent.getAction();
            fz6 fz6Var = null;
            dx9 dx9Var = this.R2;
            int i = 0;
            if (action == 0) {
                this.L2 = motionEvent.getX();
                this.M2 = motionEvent.getY();
                this.N2 = motionEvent.getEventTime();
                i0a M = M(motionEvent.getX(), motionEvent.getY());
                this.P2 = M;
                if (M != null && this.j2 != null) {
                    this.Q2 = false;
                    M.b().a.m(true);
                    an.r(dx9Var);
                    an.i3(dx9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.P2 = null;
            } else {
                i0a i0aVar = this.P2;
                if (i0aVar != null) {
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == i0aVar) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || z) {
                        i0aVar.b().a.m(false);
                        an.r(dx9Var);
                    }
                    if (z) {
                        this.P2 = null;
                        if (!this.Q2 && z2 && motionEvent.getAction() == 1) {
                            ((uy9) this.j2).a(this, i0aVar, false);
                        }
                        this.Q2 = false;
                    }
                    return true;
                } else if (motionEvent.getAction() == 1) {
                    if (this.O2 == 0) {
                        this.O2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                    }
                    float x = motionEvent.getX() - this.L2;
                    float y = motionEvent.getY() - this.M2;
                    float f2 = (y * y) + (x * x);
                    int i2 = this.O2;
                    if (f2 <= i2 * i2 && motionEvent.getEventTime() - this.N2 < ViewConfiguration.getLongPressTimeout()) {
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        Layout layout = getLayout();
                        Editable text = getText();
                        if (layout != null && text != null && text.length() != 0) {
                            int lineForVertical = layout.getLineForVertical((int) ((y2 - getTotalPaddingTop()) + getScrollY()));
                            float totalPaddingLeft = (x2 - getTotalPaddingLeft()) + getScrollX();
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - an.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + an.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                fz6[] fz6VarArr = (fz6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), fz6.class);
                                int length = fz6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    fz6 fz6Var2 = fz6VarArr[i];
                                    int spanStart = text.getSpanStart(fz6Var2);
                                    int spanEnd = text.getSpanEnd(fz6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        if (spanEnd <= text.length()) {
                                            f = layout.getPrimaryHorizontal(spanEnd);
                                        } else {
                                            f = primaryHorizontal;
                                        }
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, f) - an.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, f) + an.M(2.0f)) {
                                            fz6Var = fz6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (fz6Var != null) {
                            ib2.p0(getContext(), fz6Var.a, new pu9(this, fz6Var, (byte) 2), this.k2);
                            return true;
                        }
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentHint(boolean z) {
        if (this.p2 == z) {
            return;
        }
        this.p2 = z;
        this.H2 = true;
        updateColors();
    }

    public void setAllowNewlines(boolean z) {
        this.r2 = z;
    }

    public void setAutoBold(boolean z) {
        this.u2 = z;
    }

    public void setBlock(TL_iv.PageBlock pageBlock) {
        this.B2 = pageBlock;
    }

    public void setCenterEmptyHint(boolean z) {
        if (this.s2 == z) {
            return;
        }
        this.s2 = z;
        if (z) {
            O();
            return;
        }
        int M = an.M(2.0f);
        setPadding(M, getPaddingTop(), M, getPaddingBottom());
    }

    @Override
    public void setGravity(int i) {
        if (!this.t2) {
            this.s2 = false;
        }
        super.setGravity(i);
    }

    public void setInlineButtonClickListener(gx9 gx9Var) {
        this.j2 = gx9Var;
    }

    public void setInlineButtonContext(int i) {
        this.l2 = i;
        K();
    }

    @Override
    public void setInputType(int i) {
        InputMethodManager inputMethodManager;
        if (getInputType() == i) {
            this.D2 = -1;
        } else if (isFocused() && SystemClock.uptimeMillis() - this.C2 < 500) {
            if (this.D2 < 0) {
                postDelayed(this.E2, 500L);
            }
            this.D2 = i;
        } else {
            this.D2 = -1;
            super.setInputType(i);
            if (isFocused() && (inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method")) != null) {
                inputMethodManager.restartInput(this);
            }
        }
    }

    public void setListener(hx9 hx9Var) {
        this.i2 = hx9Var;
    }

    public void setLocked(boolean z) {
        d72 d72Var;
        boolean z2;
        if (this.q2 == z) {
            return;
        }
        this.q2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            d72Var = this.A2;
            if (i < length) {
                if (filters[i] == d72Var) {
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
            inputFilterArr[filters.length] = d72Var;
            setFilters(inputFilterArr);
        }
        boolean z3 = !z;
        setAllowDrawCursor(z3);
        setCursorVisible(z3);
    }

    public void setSoftEnterNewline(boolean z) {
        this.o2 = z;
    }

    @Override
    public void setTextColor(int i) {
        super.setTextColor(i);
        if (!this.I2) {
            this.G2 = true;
        }
    }

    public void setTextColorKey(int i) {
        this.F2 = i;
        this.G2 = false;
        updateColors();
    }

    public void setTextSilently(CharSequence charSequence) {
        this.m2 = true;
        setText(charSequence);
        K();
        setSelection(length());
        this.m2 = false;
    }

    @Override
    public final void updateColors() {
        int u0;
        int u02;
        this.I2 = true;
        try {
            boolean z = this.G2;
            krd krdVar = this.k2;
            if (!z && getCurrentTextColor() != (u02 = ord.u0(this.F2, krdVar))) {
                setTextColor(u02);
            }
            if (this.H2 || getCurrentHintTextColor() == this.J2) {
                this.H2 = false;
                if (this.p2) {
                    u0 = ord.q1(0.5f, ord.u0(ord.xi, krdVar));
                } else {
                    u0 = ord.u0(ord.B6, krdVar);
                }
                this.J2 = u0;
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.J2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.I2 = false;
            int u03 = ord.u0(ord.Rc, krdVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != u03) {
                setLinkTextColor(u03);
            }
            setCursorColor(ord.u0(ord.A6, krdVar));
            setHandlesColor(ord.u0(ord.f6, krdVar));
            boolean g1 = ord.g1();
            fx9 fx9Var = this.K2;
            if (!g1) {
                removeCallbacks(fx9Var);
                K();
                return;
            }
            removeCallbacks(fx9Var);
            postDelayed(fx9Var, 100L);
        } catch (Throwable th) {
            this.I2 = false;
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
