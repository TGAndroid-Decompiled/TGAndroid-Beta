package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class e04 extends FrameLayout implements hrd {
    public boolean H;
    public boolean a;
    public final b04 b;
    public final krd c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final en w;
    public int x;
    public final hp y;

    public e04(Context context, b6b b6bVar, String str, boolean z, int i, krd krdVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        hp hpVar = new hp(false, true, true);
        this.y = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        this.d = i;
        b04 b04Var = new b04(this, context, b6bVar, krdVar, z);
        this.b = b04Var;
        o04 editText = b04Var.getEditText();
        editText.setDelegate(new sl2(this, editText, (byte) 24));
        b04Var.setWillNotDraw(false);
        this.w = new en(b04Var);
        hpVar.setCallback(b04Var);
        editText.setTextSize(1, 17.0f);
        qsd.D(editText, ord.B6, krdVar);
        int i3 = ord.A6;
        qsd.X(editText, i3, krdVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), an.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((qo6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        qsd.l(editText, 30, i3, krdVar);
        this.c = krdVar;
        editText.setCursorSize(an.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new c04(this, i, editText, z));
        editText.setOnFocusChangeListener(new d04(this, (byte) 0));
        addView(b04Var, tzg.e(-1, -1, 48));
        c();
    }

    public int a() {
        return pn.f();
    }

    public final void c() {
        int i;
        String valueOf;
        b04 b04Var = this.b;
        if (b04Var != null && b04Var.getEditText() != null) {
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
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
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
        b04 b04Var = this.b;
        b04Var.setText(charSequence);
        b04Var.setSelection(b04Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        b04 b04Var = this.b;
        if (b04Var != null) {
            try {
                if (b04Var.getEditText() != null) {
                    b04Var.getEditText().setCursorColor(ord.u0(ord.A6, this.c));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
