package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class i04 extends FrameLayout implements w6c {
    public boolean H;
    public boolean a;
    public final f04 b;
    public final z6c c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final gn w;
    public int x;
    public final jp y;

    public i04(Context context, j5b j5bVar, String str, boolean z, int i, z6c z6cVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        jp jpVar = new jp(false, true, true);
        this.y = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.b = 5;
        this.d = i;
        f04 f04Var = new f04(this, context, j5bVar, z6cVar, z);
        this.b = f04Var;
        r04 editText = f04Var.getEditText();
        editText.setDelegate(new zl2(this, editText, (byte) 24));
        f04Var.setWillNotDraw(false);
        this.w = new gn(f04Var);
        jpVar.setCallback(f04Var);
        editText.setTextSize(1, 17.0f);
        f8c.D(editText, d7c.B6, z6cVar);
        int i3 = d7c.A6;
        f8c.X(editText, i3, z6cVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), cn.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((uo6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        f8c.l(editText, 30, i3, z6cVar);
        this.c = z6cVar;
        editText.setCursorSize(cn.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new g04(this, i, editText, z));
        editText.setOnFocusChangeListener(new h04(this, (byte) 0));
        addView(f04Var, eff.e(-1, -1, 48));
        c();
    }

    public int a() {
        return rn.f();
    }

    public final void c() {
        int i;
        String valueOf;
        f04 f04Var = this.b;
        if (f04Var != null && f04Var.getEditText() != null) {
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
            if (uo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                i = cn.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, d7c.h0);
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
        f04 f04Var = this.b;
        f04Var.setText(charSequence);
        f04Var.setSelection(f04Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        f04 f04Var = this.b;
        if (f04Var != null) {
            try {
                if (f04Var.getEditText() != null) {
                    f04Var.getEditText().setCursorColor(d7c.u0(d7c.A6, this.c));
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
