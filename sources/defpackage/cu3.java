package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class cu3 extends FrameLayout implements qrb {
    public boolean E;
    public boolean a;
    public final zt3 b;
    public final trb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final ll w;
    public int x;
    public final hn y;

    public cu3(Context context, rqa rqaVar, String str, boolean z, int i, trb trbVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        hn hnVar = new hn(false, true, true);
        this.y = hnVar;
        hnVar.n(0.2f, 160L, v43.h);
        hnVar.w(hl.M(15.33f));
        hnVar.b = 5;
        this.d = i;
        zt3 zt3Var = new zt3(this, context, rqaVar, trbVar, z);
        this.b = zt3Var;
        lu3 editText = zt3Var.getEditText();
        editText.setDelegate(new uh2(this, editText, false, (byte) 24));
        zt3Var.setWillNotDraw(false);
        this.w = new ll(zt3Var);
        hnVar.setCallback(zt3Var);
        editText.setTextSize(1, 17.0f);
        vsb.D(editText, xrb.H6, trbVar);
        int i3 = xrb.G6;
        vsb.X(editText, i3, trbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), hl.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((xd6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        vsb.l(editText, 30, i3, trbVar);
        this.c = trbVar;
        editText.setCursorSize(hl.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new au3(this, i, editText, z));
        editText.setOnFocusChangeListener(new bu3(this, (byte) 0));
        addView(zt3Var, rwe.e(-1, -1, 48));
        c();
    }

    public int a() {
        return wl.f();
    }

    public final void c() {
        int i;
        String valueOf;
        zt3 zt3Var = this.b;
        if (zt3Var != null && zt3Var.getEditText() != null) {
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
        if (this.E) {
            if (xd6.a0) {
                M = 0.0f;
            } else {
                M = hl.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i = hl.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xrb.j0);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDivider(boolean z) {
        this.E = z;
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
        zt3 zt3Var = this.b;
        zt3Var.setText(charSequence);
        zt3Var.setSelection(zt3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        zt3 zt3Var = this.b;
        if (zt3Var != null) {
            try {
                if (zt3Var.getEditText() != null) {
                    zt3Var.getEditText().setCursorColor(xrb.v0(xrb.G6, this.c));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
