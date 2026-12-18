package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class nz3 extends FrameLayout implements c6c {
    public boolean H;
    public final f6c a;
    public int b;
    public boolean c;
    public final mz3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final gm w;
    public int x;
    public final jo y;

    public nz3(Context context, String str, boolean z, boolean z2, int i, f6c f6cVar) {
        super(context);
        int i2;
        int i3;
        this.h = -1;
        this.w = new gm(this);
        jo joVar = new jo(false, true, true);
        this.y = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.b = 5;
        this.e = i;
        mz3 mz3Var = new mz3(this, context, f6cVar, i, f6cVar, z2);
        this.d = mz3Var;
        joVar.setCallback(mz3Var);
        mz3Var.setTextSize(1, 17.0f);
        m7c.D(mz3Var, j6c.B6, f6cVar);
        int i4 = j6c.A6;
        m7c.X(mz3Var, i4, f6cVar);
        mz3Var.setBackground(null);
        if (z) {
            mz3Var.setMaxLines(5);
            mz3Var.setSingleLine(false);
        } else {
            mz3Var.setMaxLines(1);
            mz3Var.setSingleLine(true);
        }
        int M = cm.M(21.0f);
        int M2 = cm.M(15.0f);
        if (i > 0) {
            i2 = 42;
        } else {
            i2 = 0;
        }
        mz3Var.setPadding(M, M2, cm.M(i2 + 21), cm.M(15.0f));
        mz3Var.setGravity((on6.a0 ? 5 : 3) | 48);
        if (z) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        mz3Var.setInputType(i3 | 573441);
        mz3Var.setRawInputType((z ? 131072 : 0) | 573441);
        mz3Var.setHint(str);
        this.a = f6cVar;
        int u0 = j6c.u0(i4, f6cVar);
        this.b = u0;
        mz3Var.setCursorColor(u0);
        mz3Var.setCursorSize(cm.M(19.0f));
        mz3Var.setCursorWidth(1.5f);
        mz3Var.addTextChangedListener(new bj(this, i, z));
        mz3Var.setOnFocusChangeListener(new bz3(this, (byte) 1));
        addView(mz3Var, zdf.e(-1, -1, 48));
        c();
    }

    public final void c() {
        int i;
        String valueOf;
        if (this.d == null) {
            return;
        }
        this.x = this.e - getText().length();
        if ((TextUtils.isEmpty(getText()) && !this.f) || ((this.n && (!this.s || this.r)) || ((i = this.h) != -1 && this.x > i))) {
            valueOf = "";
        } else {
            valueOf = String.valueOf(this.x);
        }
        this.y.t(valueOf, true, true);
    }

    public final void d(Runnable runnable) {
        mz3 mz3Var = this.d;
        mz3Var.setImeOptions(6);
        mz3Var.setOnEditorActionListener(new a02(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = l47.d0(ztc.w0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.H) {
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z);
    }

    public void setShowLimitOnFocus(boolean z) {
        this.n = z;
    }

    public void setShowLimitWhenEmpty(boolean z) {
        this.f = z;
        if (z) {
            c();
        }
    }

    public void setShowLimitWhenNear(int i) {
        this.h = i;
        c();
    }

    public void setText(TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.c = true;
        CharSequence h0 = ug7.h0(tL_textWithEntities, false);
        mz3 mz3Var = this.d;
        mz3Var.setText(h0);
        mz3Var.setSelection(mz3Var.getText().length());
        this.c = false;
    }

    @Override
    public final void updateColors() {
        mz3 mz3Var = this.d;
        if (mz3Var != null) {
            try {
                int u0 = j6c.u0(j6c.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    mz3Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        mz3 mz3Var = this.d;
        mz3Var.setText(charSequence);
        mz3Var.setSelection(mz3Var.getText().length());
        this.c = false;
    }
}
