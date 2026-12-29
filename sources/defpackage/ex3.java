package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class ex3 extends FrameLayout implements rle {
    public boolean H;
    public boolean a;
    public final bx3 b;
    public final ule c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final rm w;
    public int x;
    public final uo y;

    public ex3(Context context, uwa uwaVar, String str, boolean z, int i, ule uleVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        uo uoVar = new uo(false, true, true);
        this.y = uoVar;
        uoVar.n(0.2f, 160L, i63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        this.d = i;
        bx3 bx3Var = new bx3(this, context, uwaVar, uleVar, z);
        this.b = bx3Var;
        ox3 editText = bx3Var.getEditText();
        editText.setDelegate(new c57(this, editText, false, (byte) 26));
        bx3Var.setWillNotDraw(false);
        this.w = new rm(bx3Var);
        uoVar.setCallback(bx3Var);
        editText.setTextSize(1, 17.0f);
        ane.D(editText, yle.B6, uleVar);
        int i3 = yle.A6;
        ane.X(editText, i3, uleVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), nm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((fj6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        ane.l(editText, 30, i3, uleVar);
        this.c = uleVar;
        editText.setCursorSize(nm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new cx3(this, i, editText, z));
        editText.setOnFocusChangeListener(new dx3(this, (byte) 0));
        addView(bx3Var, euh.e(-1, -1, 48));
        c();
    }

    public int a() {
        return cn.f();
    }

    public final void c() {
        int i;
        String valueOf;
        bx3 bx3Var = this.b;
        if (bx3Var != null && bx3Var.getEditText() != null) {
            this.x = this.d - getText().length();
            if ((TextUtils.isEmpty(getText()) && !this.e) || ((this.h && !this.n) || ((i = this.f) != -1 && this.x > i))) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.x);
            }
            this.y.t(valueOf, true, true);
        }
    }

    public CharSequence getText() {
        return this.b.getText();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.H) {
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i = nm.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, yle.h0);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z);
    }

    public void setEmojiViewCacheType(int i) {
        this.b.setEmojiViewCacheType(i);
    }

    public void setShowLimitOnFocus(boolean z) {
        this.h = z;
    }

    public void setShowLimitWhenEmpty(boolean z) {
        this.e = z;
        if (z) {
            c();
        }
    }

    public void setShowLimitWhenNear(int i) {
        this.f = i;
        c();
    }

    public void setText(CharSequence charSequence) {
        this.a = true;
        bx3 bx3Var = this.b;
        bx3Var.setText(charSequence);
        bx3Var.setSelection(bx3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        bx3 bx3Var = this.b;
        if (bx3Var != null) {
            try {
                if (bx3Var.getEditText() != null) {
                    bx3Var.getEditText().setCursorColor(yle.u0(yle.A6, this.c));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
