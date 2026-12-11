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
public abstract class t73 extends hw3 implements bwb {
    public final ewb f2;
    public final dd3 g2;
    public Runnable h2;
    public int i2;

    public t73(int i, ewb ewbVar, Context context) {
        super(context, ewbVar);
        this.f2 = ewbVar;
        this.g2 = new dd3(getContext(), new GestureDetector.SimpleOnGestureListener());
        setBackground(null);
        setIncludeFontPadding(true);
        setShowSoftInputOnFocus(false);
        setSingleLine(false);
        setMaxLines(50);
        this.i2 = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setTextSize(1, 22.0f);
        setGravity(80);
        setPadding(am.M(18.0f), am.M(4.0f), am.M(18.0f), am.M(12.0f));
        hxb.X(this, jwb.Le, ewbVar);
        hxb.G(this, jwb.Yc, ewbVar);
        hxb.C(this, jwb.lg, ewbVar);
        int i2 = jwb.Me;
        hxb.l(this, 34, i2, ewbVar);
        hxb.D(this, i2, ewbVar);
        hxb.l(this, 30, jwb.Ne, ewbVar);
        hxb.l(this, 36, jwb.mg, ewbVar);
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
        setOnFocusChangeListener(new cu0((la2) this, (byte) 4));
        setTextIsSelectable(true);
        setLongClickable(false);
        setFocusableInTouchMode(false);
    }

    public final void K() {
        setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        if (((sa[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), sa.class)).length == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
            sa saVar = new sa(this.f2);
            ValueAnimator ofInt = ValueAnimator.ofInt(saVar.f, 255);
            ofInt.addUpdateListener(new ra(saVar, this, (byte) 0));
            ofInt.setDuration(200L);
            ofInt.start();
            spannableStringBuilder2.setSpan(saVar, 0, spannableStringBuilder2.length(), 33);
            setText(getText().append((CharSequence) spannableStringBuilder2));
        }
    }

    public final void L(boolean z) {
        sa[] saVarArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        for (sa saVar : (sa[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), sa.class)) {
            gx2 gx2Var = new gx2(this, saVar, (byte) 23);
            if (z) {
                setCursorVisible(false);
                ValueAnimator ofInt = ValueAnimator.ofInt(saVar.f, 0);
                ofInt.addUpdateListener(new ra(saVar, this, (byte) 1));
                ofInt.addListener(new h0(gx2Var, (byte) 4));
                ofInt.setDuration(200L);
                ofInt.start();
            } else {
                gx2Var.run();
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
        menu.add(2131296496, 2131296496, 0, jh6.M0(2131751557, null));
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (hasSelection() && ((sa[]) getText().getSpans(i, i2, sa.class)).length != 0) {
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
        ewb ewbVar = this.f2;
        try {
            setHintColor(jwb.w0(jwb.Me, ewbVar));
            setCursorColor(jwb.w0(jwb.Ne, ewbVar));
            setHandlesColor(jwb.w0(jwb.mg, ewbVar));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
