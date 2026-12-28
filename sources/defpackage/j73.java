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
public abstract class j73 extends nx3 implements tie {
    public final wie i2;
    public final bf3 j2;
    public Runnable k2;
    public int l2;

    public j73(int i, wie wieVar, Context context) {
        super(context, wieVar);
        this.i2 = wieVar;
        this.j2 = new bf3(getContext(), new GestureDetector.SimpleOnGestureListener());
        setBackground(null);
        setIncludeFontPadding(true);
        setShowSoftInputOnFocus(false);
        setSingleLine(false);
        setMaxLines(50);
        this.l2 = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setTextSize(1, 22.0f);
        setGravity(80);
        setPadding(nm.M(18.0f), nm.M(4.0f), nm.M(18.0f), nm.M(12.0f));
        cke.X(this, aje.Fe, wieVar);
        cke.G(this, aje.Sc, wieVar);
        cke.C(this, aje.fg, wieVar);
        int i2 = aje.Ge;
        cke.l(this, 34, i2, wieVar);
        cke.D(this, i2, wieVar);
        cke.l(this, 30, aje.He, wieVar);
        cke.l(this, 36, aje.gg, wieVar);
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
        setOnFocusChangeListener(new lu0((ia2) this, (byte) 4));
        setTextIsSelectable(true);
        setLongClickable(false);
        setFocusableInTouchMode(false);
    }

    public final void K() {
        setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        if (((ra[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ra.class)).length == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
            ra raVar = new ra(this.i2);
            ValueAnimator ofInt = ValueAnimator.ofInt(raVar.f, 255);
            ofInt.addUpdateListener(new qa(raVar, this, (byte) 0));
            ofInt.setDuration(200L);
            ofInt.start();
            spannableStringBuilder2.setSpan(raVar, 0, spannableStringBuilder2.length(), 33);
            setText(getText().append((CharSequence) spannableStringBuilder2));
        }
    }

    public final void L(boolean z) {
        ra[] raVarArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        for (ra raVar : (ra[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ra.class)) {
            yw2 yw2Var = new yw2(this, raVar, (byte) 23);
            if (z) {
                setCursorVisible(false);
                ValueAnimator ofInt = ValueAnimator.ofInt(raVar.f, 0);
                ofInt.addUpdateListener(new qa(raVar, this, (byte) 1));
                ofInt.addListener(new g0(yw2Var, (byte) 4));
                ofInt.setDuration(200L);
                ofInt.start();
            } else {
                yw2Var.run();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((GestureDetector) this.j2.b).onTouchEvent(motionEvent) && !isLongClickable()) {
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
        menu.add(2131296496, 2131296496, 0, ki6.M0(2131751521, null));
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (hasSelection() && ((ra[]) getText().getSpans(i, i2, ra.class)).length != 0) {
            setSelection(i, i2 - 1);
        }
    }

    public void setMaxLength(int i) {
        if (this.l2 != i) {
            this.l2 = i;
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        }
    }

    public void setOnFocused(Runnable runnable) {
        this.k2 = runnable;
    }

    @Override
    public final void updateColors() {
        wie wieVar = this.i2;
        try {
            setHintColor(aje.u0(aje.Ge, wieVar));
            setCursorColor(aje.u0(aje.He, wieVar));
            setHandlesColor(aje.u0(aje.gg, wieVar));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
