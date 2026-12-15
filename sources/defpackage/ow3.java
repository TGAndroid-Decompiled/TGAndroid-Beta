package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class ow3 extends FrameLayout implements vxb {
    public boolean E;
    public boolean a;
    public final lw3 b;
    public final yxb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final fm w;
    public int x;
    public final io y;

    public ow3(Context context, mwa mwaVar, String str, boolean z, int i, yxb yxbVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        io ioVar = new io(false, true, true);
        this.y = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        this.d = i;
        lw3 lw3Var = new lw3(this, context, mwaVar, yxbVar, z);
        this.b = lw3Var;
        xw3 editText = lw3Var.getEditText();
        editText.setDelegate(new u37(this, editText, (byte) 22));
        lw3Var.setWillNotDraw(false);
        this.w = new fm(lw3Var);
        ioVar.setCallback(lw3Var);
        editText.setTextSize(1, 17.0f);
        ezb.D(editText, cyb.B6, yxbVar);
        int i3 = cyb.A6;
        ezb.X(editText, i3, yxbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), bm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((hi6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        ezb.l(editText, 30, i3, yxbVar);
        this.c = yxbVar;
        editText.setCursorSize(bm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new mw3(this, i, editText, z));
        editText.setOnFocusChangeListener(new nw3(this, (byte) 0));
        addView(lw3Var, h3f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return qm.f();
    }

    public final void c() {
        int i;
        String valueOf;
        lw3 lw3Var = this.b;
        if (lw3Var != null && lw3Var.getEditText() != null) {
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
            if (hi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (hi6.a0) {
                i = bm.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, cyb.h0);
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
        lw3 lw3Var = this.b;
        lw3Var.setText(charSequence);
        lw3Var.setSelection(lw3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        lw3 lw3Var = this.b;
        if (lw3Var != null) {
            try {
                if (lw3Var.getEditText() != null) {
                    lw3Var.getEditText().setCursorColor(cyb.u0(cyb.A6, this.c));
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
