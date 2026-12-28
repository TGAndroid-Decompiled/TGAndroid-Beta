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
public final class do9 extends nx3 implements tie {
    public final e52 A2;
    public TL_iv.PageBlock B2;
    public long C2;
    public int D2;
    public final ao9 E2;
    public int F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public int J2;
    public final ao9 K2;
    public float L2;
    public float M2;
    public long N2;
    public int O2;
    public ar9 P2;
    public boolean Q2;
    public final yn9 R2;
    public co9 i2;
    public bo9 j2;
    public final wie k2;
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
    public ad6 v2;
    public Paint w2;
    public Layout x2;
    public int y2;
    public boolean z2;

    public do9(Context context, wie wieVar) {
        super(context, wieVar);
        boolean z;
        this.l2 = b6f.w0;
        this.y2 = -1;
        this.z2 = true;
        this.A2 = new e52(this, (byte) 1);
        this.D2 = -1;
        this.E2 = new ao9(this, (byte) 0);
        this.F2 = aje.A6;
        this.K2 = new ao9(this, (byte) 1);
        this.R2 = new yn9(this, (byte) 0);
        this.k2 = wieVar;
        this.g2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        l78 l78Var = new l78((byte) 3);
        gm2 gm2Var = new gm2(this, (byte) 1);
        setCustomSelectionActionModeCallback(l78Var);
        setCustomInsertionActionModeCallback(gm2Var);
        setOnLongClickListener(new ku(this, (byte) 13));
        if (length() == 0) {
            z = true;
        } else {
            z = false;
        }
        setLongClickable(z);
        setOnEditorActionListener(new s6(this, (byte) 23));
        addTextChangedListener(new zn9(this));
        this.G2 = false;
        this.H2 = true;
        updateColors();
    }

    @Override
    public final j3f C(String str) {
        return ju9.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            ar9[] ar9VarArr = (ar9[]) text.getSpans(0, text.length(), ar9.class);
            for (ar9 ar9Var : ar9VarArr) {
                ar9Var.d(text);
            }
            for (ar9 ar9Var2 : ar9VarArr) {
                ar9Var2.a(this.l2, this.k2, this);
            }
        }
    }

    public final void L() {
        tp4 tp4Var = this.c1;
        if (tp4Var != null) {
            try {
                tp4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final ar9 M(float f, float f2) {
        int totalPaddingTop;
        ar9[] ar9VarArr;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (ar9 ar9Var : (ar9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), ar9.class)) {
                int spanStart = text.getSpanStart(ar9Var);
                int spanEnd = text.getSpanEnd(ar9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - nm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + nm.M(2.0f)) {
                        return ar9Var;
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
        int M = nm.M(2.0f);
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
        co9 co9Var = this.i2;
        if (co9Var != null) {
            co9Var.a(this);
        }
        requestFocus();
        nm.J3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new yn9(this, (byte) 1));
    }

    @Override
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ju9.o(text, i2, min, i, true, this.B2);
            if ((i & 256) != 0) {
                h();
            }
            lx3 lx3Var = this.X1;
            if (lx3Var != null) {
                lx3Var.l();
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
            ju9.o(text, i2, min, i, false, this.B2);
            if ((i & 256) != 0) {
                h();
            }
            lx3 lx3Var = this.X1;
            if (lx3Var != null) {
                lx3Var.l();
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
        return ju9.q(max, min, text);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        co9 co9Var;
        if (keyEvent.getKeyCode() == 61) {
            if (keyEvent.getAction() == 0 && (co9Var = this.i2) != null) {
                co9Var.C1(keyEvent.isShiftPressed());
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
                    this.i2.w1(this);
                }
            } else {
                return super.dispatchKeyEvent(keyEvent);
            }
        }
        return true;
    }

    @Override
    public wie getResourcesProvider() {
        return this.k2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override
    public final void onDetachedFromWindow() {
        ar9[] ar9VarArr;
        nm.r(this.R2);
        this.P2 = null;
        this.Q2 = false;
        Editable text = getText();
        if (text != null) {
            for (ar9 ar9Var : (ar9[]) text.getSpans(0, text.length(), ar9.class)) {
                es9 es9Var = ar9Var.b;
                if (es9Var != null && ar9Var.c == this) {
                    es9Var.h = null;
                    es9Var.a.a.h(this);
                    ar9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        the[] theVarArr;
        int i;
        int i2;
        float f;
        Layout layout = getLayout();
        ad6 ad6Var = null;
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
                    for (the theVar : (the[]) spanned.getSpans(0, spanned.length(), the.class)) {
                        int i3 = theVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(theVar);
                            int spanEnd = spanned.getSpanEnd(theVar);
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (ad6Var == null) {
                                    ad6Var = new ad6(true);
                                    ad6Var.n = false;
                                }
                                ad6Var.d(layout, spanStart, 0.0f);
                                if ((32768 & i3) != 0) {
                                    i = -nm.M(6.0f);
                                } else if ((i3 & 16384) != 0) {
                                    i = nm.M(2.0f);
                                } else {
                                    i = 0;
                                }
                                if (i != 0) {
                                    if (i > 0) {
                                        f = 5.0f;
                                    } else {
                                        f = -2.0f;
                                    }
                                    i2 = nm.M(f) + i;
                                } else {
                                    i2 = 0;
                                }
                                ad6Var.o = i2;
                                layout.getSelectionPath(spanStart, spanEnd, ad6Var);
                            }
                        }
                    }
                    if (ad6Var != null) {
                        ad6Var.n = true;
                    }
                    this.v2 = ad6Var;
                }
            }
        }
        if (this.v2 != null) {
            if (this.w2 == null) {
                Paint paint = new Paint(1);
                this.w2 = paint;
                paint.setPathEffect(ad6.c());
            }
            this.w2.setColor(aje.u0(aje.E6, this.k2) & 872415231);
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
                this.i2.q0();
                return true;
            } else if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.i2.S(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        co9 co9Var = this.i2;
        if (co9Var != null) {
            co9Var.D(this, i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        co9 co9Var;
        co9 co9Var2;
        if (i != 16908319 || (co9Var2 = this.i2) == null || !co9Var2.h()) {
            if (i == 16908322 && (co9Var = this.i2) != null && co9Var.M(this)) {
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
            this.i2.a(this);
        }
        if (!this.q2) {
            int action = motionEvent.getAction();
            hs6 hs6Var = null;
            yn9 yn9Var = this.R2;
            int i = 0;
            if (action == 0) {
                this.L2 = motionEvent.getX();
                this.M2 = motionEvent.getY();
                this.N2 = motionEvent.getEventTime();
                ar9 M = M(motionEvent.getX(), motionEvent.getY());
                this.P2 = M;
                if (M != null && this.j2 != null) {
                    this.Q2 = false;
                    M.b().a.m(true);
                    nm.r(yn9Var);
                    nm.i3(yn9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.P2 = null;
            } else {
                ar9 ar9Var = this.P2;
                if (ar9Var != null) {
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == ar9Var) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || z) {
                        ar9Var.b().a.m(false);
                        nm.r(yn9Var);
                    }
                    if (z) {
                        this.P2 = null;
                        if (!this.Q2 && z2 && motionEvent.getAction() == 1) {
                            ((np9) this.j2).a(this, ar9Var, false);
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
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - nm.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + nm.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                hs6[] hs6VarArr = (hs6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), hs6.class);
                                int length = hs6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    hs6 hs6Var2 = hs6VarArr[i];
                                    int spanStart = text.getSpanStart(hs6Var2);
                                    int spanEnd = text.getSpanEnd(hs6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        if (spanEnd <= text.length()) {
                                            f = layout.getPrimaryHorizontal(spanEnd);
                                        } else {
                                            f = primaryHorizontal;
                                        }
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, f) - nm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, f) + nm.M(2.0f)) {
                                            hs6Var = hs6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (hs6Var != null) {
                            h92.p0(getContext(), hs6Var.a, new jl9(this, hs6Var, (byte) 2), this.k2);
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
        int M = nm.M(2.0f);
        setPadding(M, getPaddingTop(), M, getPaddingBottom());
    }

    @Override
    public void setGravity(int i) {
        if (!this.t2) {
            this.s2 = false;
        }
        super.setGravity(i);
    }

    public void setInlineButtonClickListener(bo9 bo9Var) {
        this.j2 = bo9Var;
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

    public void setListener(co9 co9Var) {
        this.i2 = co9Var;
    }

    public void setLocked(boolean z) {
        e52 e52Var;
        boolean z2;
        if (this.q2 == z) {
            return;
        }
        this.q2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            e52Var = this.A2;
            if (i < length) {
                if (filters[i] == e52Var) {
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
            inputFilterArr[filters.length] = e52Var;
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
            wie wieVar = this.k2;
            if (!z && getCurrentTextColor() != (u02 = aje.u0(this.F2, wieVar))) {
                setTextColor(u02);
            }
            if (this.H2 || getCurrentHintTextColor() == this.J2) {
                this.H2 = false;
                if (this.p2) {
                    u0 = aje.q1(0.5f, aje.u0(aje.xi, wieVar));
                } else {
                    u0 = aje.u0(aje.B6, wieVar);
                }
                this.J2 = u0;
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.J2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.I2 = false;
            int u03 = aje.u0(aje.Rc, wieVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != u03) {
                setLinkTextColor(u03);
            }
            setCursorColor(aje.u0(aje.A6, wieVar));
            setHandlesColor(aje.u0(aje.f6, wieVar));
            boolean g1 = aje.g1();
            ao9 ao9Var = this.K2;
            if (!g1) {
                removeCallbacks(ao9Var);
                K();
                return;
            }
            removeCallbacks(ao9Var);
            postDelayed(ao9Var, 100L);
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
