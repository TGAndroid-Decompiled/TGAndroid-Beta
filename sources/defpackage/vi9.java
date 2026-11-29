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
public final class vi9 extends gv3 implements tqb {
    public int A2;
    public final si9 B2;
    public int C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public int G2;
    public final si9 H2;
    public float I2;
    public float J2;
    public long K2;
    public int L2;
    public vl9 M2;
    public boolean N2;
    public final qi9 O2;
    public ui9 f2;
    public ti9 g2;
    public final wqb h2;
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
    public d86 s2;
    public Paint t2;
    public Layout u2;
    public int v2;
    public boolean w2;
    public final y42 x2;
    public TL_iv.PageBlock y2;
    public long z2;

    public vi9(Context context, wqb wqbVar) {
        super(context, wqbVar);
        boolean z;
        this.i2 = aec.t0;
        this.v2 = -1;
        this.w2 = true;
        this.x2 = new y42(this, (byte) 1);
        this.A2 = -1;
        this.B2 = new si9(this, (byte) 0);
        this.C2 = brb.G6;
        this.H2 = new si9(this, (byte) 1);
        this.O2 = new qi9(this, (byte) 0);
        this.h2 = wqbVar;
        this.d2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        a18 a18Var = new a18((byte) 3);
        ul2 ul2Var = new ul2(this, (byte) 1);
        setCustomSelectionActionModeCallback(a18Var);
        setCustomInsertionActionModeCallback(ul2Var);
        setOnLongClickListener(new zt(this, (byte) 12));
        if (length() == 0) {
            z = true;
        } else {
            z = false;
        }
        setLongClickable(z);
        setOnEditorActionListener(new j(this, (byte) 22));
        addTextChangedListener(new ri9(this));
        this.D2 = false;
        this.E2 = true;
        updateColors();
    }

    @Override
    public final kbc B(String str) {
        return ep9.k(str);
    }

    public final void J() {
        Editable text = getText();
        if (text != null) {
            vl9[] vl9VarArr = (vl9[]) text.getSpans(0, text.length(), vl9.class);
            for (vl9 vl9Var : vl9VarArr) {
                vl9Var.d(text);
            }
            for (vl9 vl9Var2 : vl9VarArr) {
                vl9Var2.a(this.i2, this.h2, this);
            }
        }
    }

    public final void K() {
        gm4 gm4Var = this.Z0;
        if (gm4Var != null) {
            try {
                gm4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final vl9 L(float f, float f2) {
        int totalPaddingTop;
        vl9[] vl9VarArr;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (vl9 vl9Var : (vl9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), vl9.class)) {
                int spanStart = text.getSpanStart(vl9Var);
                int spanEnd = text.getSpanEnd(vl9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - hm.L(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + hm.L(2.0f)) {
                        return vl9Var;
                    }
                }
            }
        }
        return null;
    }

    public final void M() {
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

    public final void N() {
        if (!this.p2) {
            return;
        }
        this.q2 = true;
        int L = hm.L(2.0f);
        CharSequence hint = getHint();
        if (length() == 0 && getWidth() > 0 && !TextUtils.isEmpty(hint)) {
            int max = Math.max(0, Math.round(((getWidth() - (L << 1)) - getPaint().measureText(hint.toString())) / 2.0f));
            super.setGravity(51);
            setPadding(max + L, getPaddingTop(), L, getPaddingBottom());
        } else {
            super.setGravity(17);
            setPadding(L, getPaddingTop(), L, getPaddingBottom());
        }
        this.q2 = false;
    }

    public final void O() {
        ui9 ui9Var = this.f2;
        if (ui9Var != null) {
            ui9Var.e(this);
        }
        requestFocus();
        hm.E3(this);
    }

    public final void P() {
        K();
        if (isFocused()) {
            clearFocus();
        }
        O();
        K();
        post(new qi9(this, (byte) 1));
    }

    @Override
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ep9.o(text, i2, min, i, true, this.y2);
            if ((i & 256) != 0) {
                h();
            }
            ev3 ev3Var = this.U1;
            if (ev3Var != null) {
                ev3Var.c();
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
            ep9.o(text, i2, min, i, false, this.y2);
            if ((i & 256) != 0) {
                h();
            }
            ev3 ev3Var = this.U1;
            if (ev3Var != null) {
                ev3Var.c();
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
        return ep9.q(max, min, text);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        ui9 ui9Var;
        if (keyEvent.getKeyCode() == 61) {
            if (keyEvent.getAction() == 0 && (ui9Var = this.f2) != null) {
                ui9Var.S(keyEvent.isShiftPressed());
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
                        M();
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
    public wqb getResourcesProvider() {
        return this.h2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        J();
    }

    @Override
    public final void onDetachedFromWindow() {
        vl9[] vl9VarArr;
        hm.r(this.O2);
        this.M2 = null;
        this.N2 = false;
        Editable text = getText();
        if (text != null) {
            for (vl9 vl9Var : (vl9[]) text.getSpans(0, text.length(), vl9.class)) {
                ym9 ym9Var = vl9Var.b;
                if (ym9Var != null && vl9Var.c == this) {
                    ym9Var.h = null;
                    ym9Var.a.a.f(this);
                    vl9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        tpb[] tpbVarArr;
        int i;
        int i2;
        float f;
        Layout layout = getLayout();
        d86 d86Var = null;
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
                    for (tpb tpbVar : (tpb[]) spanned.getSpans(0, spanned.length(), tpb.class)) {
                        int i3 = tpbVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(tpbVar);
                            int spanEnd = spanned.getSpanEnd(tpbVar);
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (d86Var == null) {
                                    d86Var = new d86(true);
                                    d86Var.n = false;
                                }
                                d86Var.d(layout, spanStart, 0.0f);
                                if ((32768 & i3) != 0) {
                                    i = -hm.L(6.0f);
                                } else if ((i3 & 16384) != 0) {
                                    i = hm.L(2.0f);
                                } else {
                                    i = 0;
                                }
                                if (i != 0) {
                                    if (i > 0) {
                                        f = 5.0f;
                                    } else {
                                        f = -2.0f;
                                    }
                                    i2 = hm.L(f) + i;
                                } else {
                                    i2 = 0;
                                }
                                d86Var.o = i2;
                                layout.getSelectionPath(spanStart, spanEnd, d86Var);
                            }
                        }
                    }
                    if (d86Var != null) {
                        d86Var.n = true;
                    }
                    this.s2 = d86Var;
                }
            }
        }
        if (this.s2 != null) {
            if (this.t2 == null) {
                Paint paint = new Paint(1);
                this.t2 = paint;
                paint.setPathEffect(d86.c());
            }
            this.t2.setColor(brb.v0(brb.K6, this.h2) & 872415231);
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
                this.f2.F();
                return true;
            } else if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.f2.E(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        ui9 ui9Var = this.f2;
        if (ui9Var != null) {
            ui9Var.q(this, i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        N();
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        ui9 ui9Var;
        ui9 ui9Var2;
        if (i != 16908319 || (ui9Var2 = this.f2) == null || !ui9Var2.h()) {
            if (i == 16908322 && (ui9Var = this.f2) != null && ui9Var.v(this)) {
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
            mn6 mn6Var = null;
            qi9 qi9Var = this.O2;
            int i = 0;
            if (action == 0) {
                this.I2 = motionEvent.getX();
                this.J2 = motionEvent.getY();
                this.K2 = motionEvent.getEventTime();
                vl9 L = L(motionEvent.getX(), motionEvent.getY());
                this.M2 = L;
                if (L != null && this.g2 != null) {
                    this.N2 = false;
                    L.b().a.n(true);
                    hm.r(qi9Var);
                    hm.d3(qi9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.M2 = null;
            } else {
                vl9 vl9Var = this.M2;
                if (vl9Var != null) {
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (motionEvent.getAction() != 3 && L(motionEvent.getX(), motionEvent.getY()) == vl9Var) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || z) {
                        vl9Var.b().a.n(false);
                        hm.r(qi9Var);
                    }
                    if (z) {
                        this.M2 = null;
                        if (!this.N2 && z2 && motionEvent.getAction() == 1) {
                            ((gk9) this.g2).a(this, vl9Var, false);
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
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - hm.L(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + hm.L(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                mn6[] mn6VarArr = (mn6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), mn6.class);
                                int length = mn6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    mn6 mn6Var2 = mn6VarArr[i];
                                    int spanStart = text.getSpanStart(mn6Var2);
                                    int spanEnd = text.getSpanEnd(mn6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        if (spanEnd <= text.length()) {
                                            f = layout.getPrimaryHorizontal(spanEnd);
                                        } else {
                                            f = primaryHorizontal;
                                        }
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, f) - hm.L(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, f) + hm.L(2.0f)) {
                                            mn6Var = mn6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (mn6Var != null) {
                            y82.W(getContext(), mn6Var.a, new i45(this, mn6Var, (byte) 27), this.h2);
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
            N();
            return;
        }
        int L = hm.L(2.0f);
        setPadding(L, getPaddingTop(), L, getPaddingBottom());
    }

    @Override
    public void setGravity(int i) {
        if (!this.q2) {
            this.p2 = false;
        }
        super.setGravity(i);
    }

    public void setInlineButtonClickListener(ti9 ti9Var) {
        this.g2 = ti9Var;
    }

    public void setInlineButtonContext(int i) {
        this.i2 = i;
        J();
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

    public void setListener(ui9 ui9Var) {
        this.f2 = ui9Var;
    }

    public void setLocked(boolean z) {
        y42 y42Var;
        boolean z2;
        if (this.n2 == z) {
            return;
        }
        this.n2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            y42Var = this.x2;
            if (i < length) {
                if (filters[i] == y42Var) {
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
            inputFilterArr[filters.length] = y42Var;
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
        J();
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
            wqb wqbVar = this.h2;
            if (!z && getCurrentTextColor() != (v02 = brb.v0(this.C2, wqbVar))) {
                setTextColor(v02);
            }
            if (this.E2 || getCurrentHintTextColor() == this.G2) {
                this.E2 = false;
                if (this.m2) {
                    v0 = brb.p1(0.5f, brb.v0(brb.Fi, wqbVar));
                } else {
                    v0 = brb.v0(brb.H6, wqbVar);
                }
                this.G2 = v0;
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.G2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.F2 = false;
            int v03 = brb.v0(brb.Xc, wqbVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != v03) {
                setLinkTextColor(v03);
            }
            setCursorColor(brb.v0(brb.G6, wqbVar));
            setHandlesColor(brb.v0(brb.l6, wqbVar));
            boolean f1 = brb.f1();
            si9 si9Var = this.H2;
            if (!f1) {
                removeCallbacks(si9Var);
                J();
                return;
            }
            removeCallbacks(si9Var);
            postDelayed(si9Var, 100L);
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
