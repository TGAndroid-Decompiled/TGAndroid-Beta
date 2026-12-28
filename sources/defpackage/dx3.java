package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class dx3 extends FrameLayout implements tie {
    public boolean H;
    public boolean a;
    public final ax3 b;
    public final wie c;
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

    public dx3(Context context, zua zuaVar, String str, boolean z, int i, wie wieVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        uo uoVar = new uo(false, true, true);
        this.y = uoVar;
        uoVar.n(0.2f, 160L, h63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        this.d = i;
        ax3 ax3Var = new ax3(this, context, zuaVar, wieVar, z);
        this.b = ax3Var;
        nx3 editText = ax3Var.getEditText();
        editText.setDelegate(new v37(this, editText, false, (byte) 26));
        ax3Var.setWillNotDraw(false);
        this.w = new rm(ax3Var);
        uoVar.setCallback(ax3Var);
        editText.setTextSize(1, 17.0f);
        cke.D(editText, aje.B6, wieVar);
        int i3 = aje.A6;
        cke.X(editText, i3, wieVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), nm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((ki6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        cke.l(editText, 30, i3, wieVar);
        this.c = wieVar;
        editText.setCursorSize(nm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new bx3(this, i, editText, z));
        editText.setOnFocusChangeListener(new cx3(this, (byte) 0));
        addView(ax3Var, nqh.e(-1, -1, 48));
        c();
    }

    public int a() {
        return cn.f();
    }

    public final void c() {
        int i;
        String valueOf;
        ax3 ax3Var = this.b;
        if (ax3Var != null && ax3Var.getEditText() != null) {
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
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = nm.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, aje.h0);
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
        ax3 ax3Var = this.b;
        ax3Var.setText(charSequence);
        ax3Var.setSelection(ax3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        ax3 ax3Var = this.b;
        if (ax3Var != null) {
            try {
                if (ax3Var.getEditText() != null) {
                    ax3Var.getEditText().setCursorColor(aje.u0(aje.A6, this.c));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
