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
public abstract class t63 extends gv3 implements tqb {
    public final wqb f2;
    public final dj4 g2;
    public Runnable h2;
    public int i2;

    public t63(int i, wqb wqbVar, Context context) {
        super(context, wqbVar);
        this.f2 = wqbVar;
        this.g2 = new dj4(getContext(), new GestureDetector.SimpleOnGestureListener());
        setBackground(null);
        setIncludeFontPadding(true);
        setShowSoftInputOnFocus(false);
        setSingleLine(false);
        setMaxLines(50);
        this.i2 = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setTextSize(1, 22.0f);
        setGravity(80);
        setPadding(hm.L(18.0f), hm.L(4.0f), hm.L(18.0f), hm.L(12.0f));
        asb.X(this, brb.Le, wqbVar);
        asb.G(this, brb.Yc, wqbVar);
        asb.C(this, brb.lg, wqbVar);
        int i2 = brb.Me;
        asb.l(this, 34, i2, wqbVar);
        asb.D(this, i2, wqbVar);
        asb.l(this, 30, brb.Ne, wqbVar);
        asb.l(this, 36, brb.mg, wqbVar);
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
        setOnFocusChangeListener(new ut0((t92) this, (byte) 4));
        setTextIsSelectable(true);
        setLongClickable(false);
        setFocusableInTouchMode(false);
    }

    public final void J() {
        setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        if (((qa[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qa.class)).length == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
            qa qaVar = new qa(this.f2);
            ValueAnimator ofInt = ValueAnimator.ofInt(qaVar.f, 255);
            ofInt.addUpdateListener(new pa(qaVar, this, (byte) 0));
            ofInt.setDuration(200L);
            ofInt.start();
            spannableStringBuilder2.setSpan(qaVar, 0, spannableStringBuilder2.length(), 33);
            setText(getText().append((CharSequence) spannableStringBuilder2));
        }
    }

    public final void K(boolean z) {
        qa[] qaVarArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        for (qa qaVar : (qa[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qa.class)) {
            hw2 hw2Var = new hw2(this, qaVar, (byte) 24);
            if (z) {
                setCursorVisible(false);
                ValueAnimator ofInt = ValueAnimator.ofInt(qaVar.f, 0);
                ofInt.addUpdateListener(new pa(qaVar, this, (byte) 1));
                ofInt.addListener(new h0(hw2Var, (byte) 4));
                ofInt.setDuration(200L);
                ofInt.start();
            } else {
                hw2Var.run();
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
        menu.add(2131296496, 2131296496, 0, nd6.M0(2131751531, null));
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (hasSelection() && ((qa[]) getText().getSpans(i, i2, qa.class)).length != 0) {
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
        wqb wqbVar = this.f2;
        try {
            setHintColor(brb.v0(brb.Me, wqbVar));
            setCursorColor(brb.v0(brb.Ne, wqbVar));
            setHandlesColor(brb.v0(brb.mg, wqbVar));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
