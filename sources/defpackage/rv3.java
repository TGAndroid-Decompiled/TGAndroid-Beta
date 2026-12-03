package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class rv3 extends FrameLayout implements ptb {
    public boolean E;
    public boolean a;
    public final ov3 b;
    public final stb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final tl w;
    public int x;
    public final un y;

    public rv3(Context context, psa psaVar, String str, boolean z, int i, stb stbVar) {
        super(context);
        int i2;
        this.f = -1;
        this.r = true;
        un unVar = new un(false, true, true);
        this.y = unVar;
        unVar.n(0.2f, 160L, k63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        this.d = i;
        ov3 ov3Var = new ov3(this, context, psaVar, stbVar, z);
        this.b = ov3Var;
        aw3 editText = ov3Var.getEditText();
        editText.setDelegate(new o17(this, editText, (byte) 23));
        ov3Var.setWillNotDraw(false);
        this.w = new tl(ov3Var);
        unVar.setCallback(ov3Var);
        editText.setTextSize(1, 17.0f);
        uub.D(editText, wtb.H6, stbVar);
        int i3 = wtb.G6;
        uub.X(editText, i3, stbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), pl.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((qf6.a0 ? 5 : 3) | 48);
        if (z) {
            i2 = 131072;
        } else {
            i2 = 0;
        }
        editText.setInputType(i2 | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        uub.l(editText, 30, i3, stbVar);
        this.c = stbVar;
        editText.setCursorSize(pl.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new pv3(this, i, editText, z));
        editText.setOnFocusChangeListener(new qv3(this, (byte) 0));
        addView(ov3Var, sye.e(-1, -1, 48));
        c();
    }

    public int a() {
        return em.f();
    }

    public final void c() {
        int i;
        String valueOf;
        ov3 ov3Var = this.b;
        if (ov3Var != null && ov3Var.getEditText() != null) {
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
            if (qf6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qf6.a0) {
                i = pl.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, wtb.j0);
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
        ov3 ov3Var = this.b;
        ov3Var.setText(charSequence);
        ov3Var.setSelection(ov3Var.getText().length());
        this.a = false;
    }

    @Override
    public final void updateColors() {
        ov3 ov3Var = this.b;
        if (ov3Var != null) {
            try {
                if (ov3Var.getEditText() != null) {
                    ov3Var.getEditText().setCursorColor(wtb.v0(wtb.G6, this.c));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
