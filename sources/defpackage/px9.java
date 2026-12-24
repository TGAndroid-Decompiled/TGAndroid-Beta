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
public final class px9 extends t04 implements e8c {
    public final k72 A2;
    public TL_iv.PageBlock B2;
    public long C2;
    public int D2;
    public final mx9 E2;
    public int F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public int J2;
    public final mx9 K2;
    public float L2;
    public float M2;
    public long N2;
    public int O2;
    public p0a P2;
    public boolean Q2;
    public final kx9 R2;
    public ox9 i2;
    public nx9 j2;
    public final h8c k2;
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
    public lj6 v2;
    public Paint w2;
    public Layout x2;
    public int y2;
    public boolean z2;

    public px9(Context context, h8c h8cVar) {
        super(context, h8cVar);
        boolean z;
        this.l2 = hwc.w0;
        this.y2 = -1;
        this.z2 = true;
        this.A2 = new k72(this, (byte) 1);
        this.D2 = -1;
        this.E2 = new mx9(this, (byte) 0);
        this.F2 = l8c.A6;
        this.K2 = new mx9(this, (byte) 1);
        this.R2 = new kx9(this, (byte) 0);
        this.k2 = h8cVar;
        this.g2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        lf8 lf8Var = new lf8((byte) 3);
        dp2 dp2Var = new dp2(this, (byte) 1);
        setCustomSelectionActionModeCallback(lf8Var);
        setCustomInsertionActionModeCallback(dp2Var);
        setOnLongClickListener(new av(this, (byte) 13));
        if (length() == 0) {
            z = true;
        } else {
            z = false;
        }
        setLongClickable(z);
        setOnEditorActionListener(new t6(this, (byte) 23));
        addTextChangedListener(new lx9(this));
        this.G2 = false;
        this.H2 = true;
        updateColors();
    }

    @Override
    public final ntc C(String str) {
        return y3a.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            p0a[] p0aVarArr = (p0a[]) text.getSpans(0, text.length(), p0a.class);
            for (p0a p0aVar : p0aVarArr) {
                p0aVar.d(text);
            }
            for (p0a p0aVar2 : p0aVarArr) {
                p0aVar2.a(this.l2, this.k2, this);
            }
        }
    }

    public final void L() {
        yt4 yt4Var = this.c1;
        if (yt4Var != null) {
            try {
                yt4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final p0a M(float f, float f2) {
        int totalPaddingTop;
        p0a[] p0aVarArr;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (p0a p0aVar : (p0a[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), p0a.class)) {
                int spanStart = text.getSpanStart(p0aVar);
                int spanEnd = text.getSpanEnd(p0aVar);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - cn.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + cn.M(2.0f)) {
                        return p0aVar;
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
        int M = cn.M(2.0f);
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
        ox9 ox9Var = this.i2;
        if (ox9Var != null) {
            ox9Var.a(this);
        }
        requestFocus();
        cn.I3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new kx9(this, (byte) 1));
    }

    @Override
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            y3a.o(text, i2, min, i, true, this.B2);
            if ((i & 256) != 0) {
                h();
            }
            r04 r04Var = this.X1;
            if (r04Var != null) {
                r04Var.u();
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
            y3a.o(text, i2, min, i, false, this.B2);
            if ((i & 256) != 0) {
                h();
            }
            r04 r04Var = this.X1;
            if (r04Var != null) {
                r04Var.u();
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
        return y3a.q(max, min, text);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        ox9 ox9Var;
        if (keyEvent.getKeyCode() == 61) {
            if (keyEvent.getAction() == 0 && (ox9Var = this.i2) != null) {
                ox9Var.N1(keyEvent.isShiftPressed());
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
                    this.i2.F1(this);
                }
            } else {
                return super.dispatchKeyEvent(keyEvent);
            }
        }
        return true;
    }

    @Override
    public h8c getResourcesProvider() {
        return this.k2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override
    public final void onDetachedFromWindow() {
        p0a[] p0aVarArr;
        cn.r(this.R2);
        this.P2 = null;
        this.Q2 = false;
        Editable text = getText();
        if (text != null) {
            for (p0a p0aVar : (p0a[]) text.getSpans(0, text.length(), p0a.class)) {
                s1a s1aVar = p0aVar.b;
                if (s1aVar != null && p0aVar.c == this) {
                    s1aVar.h = null;
                    s1aVar.a.a.h(this);
                    p0aVar.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        d7c[] d7cVarArr;
        int i;
        int i2;
        float f;
        Layout layout = getLayout();
        lj6 lj6Var = null;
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
                    for (d7c d7cVar : (d7c[]) spanned.getSpans(0, spanned.length(), d7c.class)) {
                        int i3 = d7cVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(d7cVar);
                            int spanEnd = spanned.getSpanEnd(d7cVar);
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (lj6Var == null) {
                                    lj6Var = new lj6(true);
                                    lj6Var.n = false;
                                }
                                lj6Var.d(layout, spanStart, 0.0f);
                                if ((32768 & i3) != 0) {
                                    i = -cn.M(6.0f);
                                } else if ((i3 & 16384) != 0) {
                                    i = cn.M(2.0f);
                                } else {
                                    i = 0;
                                }
                                if (i != 0) {
                                    if (i > 0) {
                                        f = 5.0f;
                                    } else {
                                        f = -2.0f;
                                    }
                                    i2 = cn.M(f) + i;
                                } else {
                                    i2 = 0;
                                }
                                lj6Var.o = i2;
                                layout.getSelectionPath(spanStart, spanEnd, lj6Var);
                            }
                        }
                    }
                    if (lj6Var != null) {
                        lj6Var.n = true;
                    }
                    this.v2 = lj6Var;
                }
            }
        }
        if (this.v2 != null) {
            if (this.w2 == null) {
                Paint paint = new Paint(1);
                this.w2 = paint;
                paint.setPathEffect(lj6.c());
            }
            this.w2.setColor(l8c.u0(l8c.E6, this.k2) & 872415231);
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
                this.i2.w0();
                return true;
            } else if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.i2.v0(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        ox9 ox9Var = this.i2;
        if (ox9Var != null) {
            ox9Var.x(this, i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        ox9 ox9Var;
        ox9 ox9Var2;
        if (i != 16908319 || (ox9Var2 = this.i2) == null || !ox9Var2.g()) {
            if (i == 16908322 && (ox9Var = this.i2) != null && ox9Var.L(this)) {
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
            nz6 nz6Var = null;
            kx9 kx9Var = this.R2;
            int i = 0;
            if (action == 0) {
                this.L2 = motionEvent.getX();
                this.M2 = motionEvent.getY();
                this.N2 = motionEvent.getEventTime();
                p0a M = M(motionEvent.getX(), motionEvent.getY());
                this.P2 = M;
                if (M != null && this.j2 != null) {
                    this.Q2 = false;
                    M.b().a.m(true);
                    cn.r(kx9Var);
                    cn.h3(kx9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.P2 = null;
            } else {
                p0a p0aVar = this.P2;
                if (p0aVar != null) {
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == p0aVar) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || z) {
                        p0aVar.b().a.m(false);
                        cn.r(kx9Var);
                    }
                    if (z) {
                        this.P2 = null;
                        if (!this.Q2 && z2 && motionEvent.getAction() == 1) {
                            ((bz9) this.j2).a(this, p0aVar, false);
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
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - cn.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + cn.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                nz6[] nz6VarArr = (nz6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), nz6.class);
                                int length = nz6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    nz6 nz6Var2 = nz6VarArr[i];
                                    int spanStart = text.getSpanStart(nz6Var2);
                                    int spanEnd = text.getSpanEnd(nz6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        if (spanEnd <= text.length()) {
                                            f = layout.getPrimaryHorizontal(spanEnd);
                                        } else {
                                            f = primaryHorizontal;
                                        }
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, f) - cn.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, f) + cn.M(2.0f)) {
                                            nz6Var = nz6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (nz6Var != null) {
                            qb2.o0(getContext(), nz6Var.a, new vh9(this, nz6Var, (byte) 3), this.k2);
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
        int M = cn.M(2.0f);
        setPadding(M, getPaddingTop(), M, getPaddingBottom());
    }

    @Override
    public void setGravity(int i) {
        if (!this.t2) {
            this.s2 = false;
        }
        super.setGravity(i);
    }

    public void setInlineButtonClickListener(nx9 nx9Var) {
        this.j2 = nx9Var;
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

    public void setListener(ox9 ox9Var) {
        this.i2 = ox9Var;
    }

    public void setLocked(boolean z) {
        k72 k72Var;
        boolean z2;
        if (this.q2 == z) {
            return;
        }
        this.q2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            k72Var = this.A2;
            if (i < length) {
                if (filters[i] == k72Var) {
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
            inputFilterArr[filters.length] = k72Var;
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
            h8c h8cVar = this.k2;
            if (!z && getCurrentTextColor() != (u02 = l8c.u0(this.F2, h8cVar))) {
                setTextColor(u02);
            }
            if (this.H2 || getCurrentHintTextColor() == this.J2) {
                this.H2 = false;
                if (this.p2) {
                    u0 = l8c.q1(0.5f, l8c.u0(l8c.xi, h8cVar));
                } else {
                    u0 = l8c.u0(l8c.B6, h8cVar);
                }
                this.J2 = u0;
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.J2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.I2 = false;
            int u03 = l8c.u0(l8c.Rc, h8cVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != u03) {
                setLinkTextColor(u03);
            }
            setCursorColor(l8c.u0(l8c.A6, h8cVar));
            setHandlesColor(l8c.u0(l8c.f6, h8cVar));
            boolean g1 = l8c.g1();
            mx9 mx9Var = this.K2;
            if (!g1) {
                removeCallbacks(mx9Var);
                K();
                return;
            }
            removeCallbacks(mx9Var);
            postDelayed(mx9Var, 100L);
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
