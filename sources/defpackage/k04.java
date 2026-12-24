package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class k04 extends FrameLayout implements e8c {
    public boolean H;
    public boolean a;
    public final h04 b;
    public final h8c c;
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

    public k04(Context context, i6b i6bVar, String str, boolean z, int i, h8c h8cVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        jp jpVar = new jp(false, true, true);
        this.y = jpVar;
        jpVar.n(0.2f, 160L, m93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.b = 5;
        this.d = i;
        h04 h04Var = new h04(this, context, i6bVar, h8cVar, z);
        this.b = h04Var;
        t04 editText = h04Var.getEditText();
        editText.setDelegate(new bm2(this, editText, (byte) 24));
        h04Var.setWillNotDraw(false);
        this.w = new gn(h04Var);
        jpVar.setCallback(h04Var);
        editText.setTextSize(1, 17.0f);
        n9c.D(editText, l8c.B6, h8cVar);
        int i3 = l8c.A6;
        n9c.X(editText, i3, h8cVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), cn.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((xo6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        n9c.l(editText, 30, i3, h8cVar);
        this.c = h8cVar;
        editText.setCursorSize(cn.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new i04(this, i, editText, z));
        editText.setOnFocusChangeListener(new j04(this, (byte) 0));
        addView(h04Var, mgf.e(-1, -1, 48));
        c();
    }

    public int a() {
        return rn.f();
    }

    public final void c() {
        int i;
        String valueOf;
        h04 h04Var = this.b;
        if (h04Var != null && h04Var.getEditText() != null) {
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
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                i = cn.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, l8c.h0);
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
        h04 h04Var = this.b;
        h04Var.setText(charSequence);
        h04Var.setSelection(h04Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        h04 h04Var = this.b;
        if (h04Var != null) {
            try {
                if (h04Var.getEditText() != null) {
                    h04Var.getEditText().setCursorColor(l8c.u0(l8c.A6, this.c));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
