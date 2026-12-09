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
public abstract class v73 extends jw3 implements fwb {
    public final iwb f2;
    public final wr3 g2;
    public Runnable h2;
    public int i2;

    public v73(int i, iwb iwbVar, Context context) {
        super(context, iwbVar);
        this.f2 = iwbVar;
        this.g2 = new wr3(getContext(), new GestureDetector.SimpleOnGestureListener());
        setBackground(null);
        setIncludeFontPadding(true);
        setShowSoftInputOnFocus(false);
        setSingleLine(false);
        setMaxLines(50);
        this.i2 = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setTextSize(1, 22.0f);
        setGravity(80);
        setPadding(bm.M(18.0f), bm.M(4.0f), bm.M(18.0f), bm.M(12.0f));
        lxb.X(this, nwb.Le, iwbVar);
        lxb.G(this, nwb.Yc, iwbVar);
        lxb.C(this, nwb.lg, iwbVar);
        int i2 = nwb.Me;
        lxb.l(this, 34, i2, iwbVar);
        lxb.D(this, i2, iwbVar);
        lxb.l(this, 30, nwb.Ne, iwbVar);
        lxb.l(this, 36, nwb.mg, iwbVar);
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
        setOnFocusChangeListener(new cu0((na2) this, (byte) 4));
        setTextIsSelectable(true);
        setLongClickable(false);
        setFocusableInTouchMode(false);
    }

    public final void K() {
        setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        if (((ta[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ta.class)).length == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
            ta taVar = new ta(this.f2);
            ValueAnimator ofInt = ValueAnimator.ofInt(taVar.f, 255);
            ofInt.addUpdateListener(new sa(taVar, this, (byte) 0));
            ofInt.setDuration(200L);
            ofInt.start();
            spannableStringBuilder2.setSpan(taVar, 0, spannableStringBuilder2.length(), 33);
            setText(getText().append((CharSequence) spannableStringBuilder2));
        }
    }

    public final void L(boolean z) {
        ta[] taVarArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getText());
        for (ta taVar : (ta[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ta.class)) {
            ix2 ix2Var = new ix2(this, taVar, (byte) 23);
            if (z) {
                setCursorVisible(false);
                ValueAnimator ofInt = ValueAnimator.ofInt(taVar.f, 0);
                ofInt.addUpdateListener(new sa(taVar, this, (byte) 1));
                ofInt.addListener(new h0(ix2Var, (byte) 4));
                ofInt.setDuration(200L);
                ofInt.start();
            } else {
                ix2Var.run();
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
        menu.add(2131296496, 2131296496, 0, kh6.M0(2131751556, null));
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (hasSelection() && ((ta[]) getText().getSpans(i, i2, ta.class)).length != 0) {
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
        iwb iwbVar = this.f2;
        try {
            setHintColor(nwb.w0(nwb.Me, iwbVar));
            setCursorColor(nwb.w0(nwb.Ne, iwbVar));
            setHandlesColor(nwb.w0(nwb.mg, iwbVar));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
