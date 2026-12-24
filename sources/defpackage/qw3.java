package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class qw3 extends FrameLayout implements h0c {
    public boolean E;
    public boolean a;
    public final nw3 b;
    public final k0c c;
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

    public qw3(Context context, oya oyaVar, String str, boolean z, int i, k0c k0cVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        io ioVar = new io(false, true, true);
        this.y = ioVar;
        ioVar.n(0.2f, 160L, a73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        this.d = i;
        nw3 nw3Var = new nw3(this, context, oyaVar, k0cVar, z);
        this.b = nw3Var;
        zw3 editText = nw3Var.getEditText();
        editText.setDelegate(new vj2(this, editText, false, (byte) 24));
        nw3Var.setWillNotDraw(false);
        this.w = new fm(nw3Var);
        ioVar.setCallback(nw3Var);
        editText.setTextSize(1, 17.0f);
        r1c.D(editText, p0c.B6, k0cVar);
        int i3 = p0c.A6;
        r1c.X(editText, i3, k0cVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), bm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((wi6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        r1c.l(editText, 30, i3, k0cVar);
        this.c = k0cVar;
        editText.setCursorSize(bm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new ow3(this, i, editText, z));
        editText.setOnFocusChangeListener(new pw3(this, (byte) 0));
        addView(nw3Var, o6f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return qm.f();
    }

    public final void c() {
        int i;
        String valueOf;
        nw3 nw3Var = this.b;
        if (nw3Var != null && nw3Var.getEditText() != null) {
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
            if (wi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                i = bm.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, p0c.h0);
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
        nw3 nw3Var = this.b;
        nw3Var.setText(charSequence);
        nw3Var.setSelection(nw3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        nw3 nw3Var = this.b;
        if (nw3Var != null) {
            try {
                if (nw3Var.getEditText() != null) {
                    nw3Var.getEditText().setCursorColor(p0c.u0(p0c.A6, this.c));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
