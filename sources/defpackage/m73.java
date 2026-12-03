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
public abstract class m73 extends aw3 implements ptb {
    public final stb f2;
    public final oz3 g2;
    public Runnable h2;
    public int i2;

    public m73(int i, stb stbVar, Context context) {
        super(context, stbVar);
        this.f2 = stbVar;
        this.g2 = new oz3(getContext(), new GestureDetector.SimpleOnGestureListener());
        setBackground(null);
        setIncludeFontPadding(true);
        setShowSoftInputOnFocus(false);
        setSingleLine(false);
        setMaxLines(50);
        this.i2 = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setTextSize(1, 22.0f);
        setGravity(80);
        setPadding(pl.M(18.0f), pl.M(4.0f), pl.M(18.0f), pl.M(12.0f));
        uub.X(this, wtb.Le, stbVar);
        uub.G(this, wtb.Yc, stbVar);
        uub.C(this, wtb.lg, stbVar);
        int i2 = wtb.Me;
        uub.l(this, 34, i2, stbVar);
        uub.D(this, i2, stbVar);
        uub.l(this, 30, wtb.Ne, stbVar);
        uub.l(this, 36, wtb.mg, stbVar);
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
        setOnFocusChangeListener(new st0((fa2) this, (byte) 4));
        setTextIsSelectable(true);
        setLongClickable(false);
        setFocusableInTouchMode(false);
    }

    public final void K() {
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

    public final void L(boolean z) {
        qa[] qaVarArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        for (qa qaVar : (qa[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qa.class)) {
            zw2 zw2Var = new zw2(this, qaVar, (byte) 22);
            if (z) {
                setCursorVisible(false);
                ValueAnimator ofInt = ValueAnimator.ofInt(qaVar.f, 0);
                ofInt.addUpdateListener(new pa(qaVar, this, (byte) 1));
                ofInt.addListener(new h0(zw2Var, (byte) 4));
                ofInt.setDuration(200L);
                ofInt.start();
            } else {
                zw2Var.run();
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
        menu.add(2131296496, 2131296496, 0, qf6.M0(2131751555, null));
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
        stb stbVar = this.f2;
        try {
            setHintColor(wtb.v0(wtb.Me, stbVar));
            setCursorColor(wtb.v0(wtb.Ne, stbVar));
            setHandlesColor(wtb.v0(wtb.mg, stbVar));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
