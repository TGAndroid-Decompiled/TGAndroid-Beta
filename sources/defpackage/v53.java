package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.GestureDetector;
import android.view.Menu;
import android.view.MotionEvent;
import java.util.HashSet;
public abstract class v53 extends hu3 implements hqb {
    public final kqb f2;
    public final hk4 g2;
    public Runnable h2;
    public int i2;

    public v53(int i, kqb kqbVar, Context context) {
        super(context, kqbVar);
        this.f2 = kqbVar;
        this.g2 = new hk4(getContext(), new GestureDetector.SimpleOnGestureListener());
        setBackground(null);
        setIncludeFontPadding(true);
        setShowSoftInputOnFocus(false);
        setSingleLine(false);
        setMaxLines(50);
        this.i2 = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setTextSize(1, 22.0f);
        setGravity(80);
        setPadding(gl.M(18.0f), gl.M(4.0f), gl.M(18.0f), gl.M(12.0f));
        nrb.X(this, pqb.Le, kqbVar);
        nrb.G(this, pqb.Yc, kqbVar);
        nrb.C(this, pqb.lg, kqbVar);
        int i2 = pqb.Me;
        nrb.l(this, 34, i2, kqbVar);
        nrb.D(this, i2, kqbVar);
        nrb.l(this, 30, pqb.Ne, kqbVar);
        nrb.l(this, 36, pqb.mg, kqbVar);
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
        setOnFocusChangeListener(new ts0((w82) this, (byte) 4));
        setTextIsSelectable(true);
        setLongClickable(false);
        setFocusableInTouchMode(false);
    }

    public final void J() {
        setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        if (((pa[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pa.class)).length == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
            pa paVar = new pa(this.f2);
            ValueAnimator ofInt = ValueAnimator.ofInt(paVar.f, 255);
            ofInt.addUpdateListener(new oa(paVar, this, (byte) 0));
            ofInt.setDuration(200L);
            ofInt.start();
            spannableStringBuilder2.setSpan(paVar, 0, spannableStringBuilder2.length(), 33);
            setText(getText().append((CharSequence) spannableStringBuilder2));
        }
    }

    public final void K(boolean z) {
        pa[] paVarArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        for (pa paVar : (pa[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pa.class)) {
            kv2 kv2Var = new kv2(this, paVar, (byte) 23);
            if (z) {
                setCursorVisible(false);
                ValueAnimator ofInt = ValueAnimator.ofInt(paVar.f, 0);
                ofInt.addUpdateListener(new oa(paVar, this, (byte) 1));
                ofInt.addListener(new h0(kv2Var, (byte) 4));
                ofInt.setDuration(200L);
                ofInt.start();
            } else {
                kv2Var.run();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((GestureDetector) this.g2.b).onTouchEvent(motionEvent) && !isLongClickable()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getEditTextSelectionEnd() {
        int selectionEnd = getSelectionEnd();
        if (selectionEnd < 0) {
            return 0;
        }
        return selectionEnd;
    }

    public int getEditTextSelectionStart() {
        int selectionStart = getSelectionStart();
        if (selectionStart < 0) {
            return 0;
        }
        return selectionStart;
    }

    public Paint.FontMetricsInt getFontMetricsInt() {
        return getPaint().getFontMetricsInt();
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        menu.clear();
        menu.add(2131296496, 2131296496, 0, sc6.M0(2131751555, null));
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (hasSelection() && ((pa[]) getText().getSpans(i, i2, pa.class)).length != 0) {
            setSelection(i, i2 - 1);
        }
    }

    public void setMaxLength(int i) {
        if (this.i2 != i) {
            this.i2 = i;
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        }
    }

    public void setOnFocused(Runnable runnable) {
        this.h2 = runnable;
    }

    @Override
    public final void updateColors() {
        kqb kqbVar = this.f2;
        try {
            setHintColor(pqb.v0(pqb.Me, kqbVar));
            setCursorColor(pqb.v0(pqb.Ne, kqbVar));
            setHandlesColor(pqb.v0(pqb.mg, kqbVar));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
