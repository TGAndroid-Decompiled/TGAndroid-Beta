package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class pw3 extends FrameLayout implements zxb {
    public boolean E;
    public boolean a;
    public final mw3 b;
    public final cyb c;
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

    public pw3(Context context, pwa pwaVar, String str, boolean z, int i, cyb cybVar) {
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
        mw3 mw3Var = new mw3(this, context, pwaVar, cybVar, z);
        this.b = mw3Var;
        yw3 editText = mw3Var.getEditText();
        editText.setDelegate(new x37(this, editText, (byte) 22));
        mw3Var.setWillNotDraw(false);
        this.w = new fm(mw3Var);
        ioVar.setCallback(mw3Var);
        editText.setTextSize(1, 17.0f);
        izb.D(editText, gyb.B6, cybVar);
        int i3 = gyb.A6;
        izb.X(editText, i3, cybVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), bm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((ki6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        izb.l(editText, 30, i3, cybVar);
        this.c = cybVar;
        editText.setCursorSize(bm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new nw3(this, i, editText, z));
        editText.setOnFocusChangeListener(new ow3(this, (byte) 0));
        addView(mw3Var, l3f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return qm.f();
    }

    public final void c() {
        int i;
        String valueOf;
        mw3 mw3Var = this.b;
        if (mw3Var != null && mw3Var.getEditText() != null) {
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
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = bm.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, gyb.h0);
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
        mw3 mw3Var = this.b;
        mw3Var.setText(charSequence);
        mw3Var.setSelection(mw3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        mw3 mw3Var = this.b;
        if (mw3Var != null) {
            try {
                if (mw3Var.getEditText() != null) {
                    mw3Var.getEditText().setCursorColor(gyb.u0(gyb.A6, this.c));
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
