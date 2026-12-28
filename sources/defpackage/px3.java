package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class px3 extends FrameLayout implements tie {
    public boolean H;
    public final wie a;
    public int b;
    public boolean c;
    public final ox3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final rm w;
    public int x;
    public final uo y;

    public px3(Context context, String str, boolean z, boolean z2, int i, wie wieVar) {
        super(context);
        int i2;
        int i3;
        this.h = -1;
        this.w = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.y = uoVar;
        uoVar.n(0.2f, 160L, h63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        this.e = i;
        ox3 ox3Var = new ox3(this, context, wieVar, i, wieVar, z2);
        this.d = ox3Var;
        uoVar.setCallback(ox3Var);
        ox3Var.setTextSize(1, 17.0f);
        cke.D(ox3Var, aje.B6, wieVar);
        int i4 = aje.A6;
        cke.X(ox3Var, i4, wieVar);
        ox3Var.setBackground(null);
        if (z) {
            ox3Var.setMaxLines(5);
            ox3Var.setSingleLine(false);
        } else {
            ox3Var.setMaxLines(1);
            ox3Var.setSingleLine(true);
        }
        int M = nm.M(21.0f);
        int M2 = nm.M(15.0f);
        if (i > 0) {
            i2 = 42;
        } else {
            i2 = 0;
        }
        ox3Var.setPadding(M, M2, nm.M(i2 + 21), nm.M(15.0f));
        ox3Var.setGravity((ki6.a0 ? 5 : 3) | 48);
        if (z) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        ox3Var.setInputType(i3 | 573441);
        ox3Var.setRawInputType((z ? 131072 : 0) | 573441);
        ox3Var.setHint(str);
        this.a = wieVar;
        int u0 = aje.u0(i4, wieVar);
        this.b = u0;
        ox3Var.setCursorColor(u0);
        ox3Var.setCursorSize(nm.M(19.0f));
        ox3Var.setCursorWidth(1.5f);
        ox3Var.addTextChangedListener(new rj(this, i, z));
        ox3Var.setOnFocusChangeListener(new cx3(this, (byte) 1));
        addView(ox3Var, nqh.e(-1, -1, 48));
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
        ox3 ox3Var = this.d;
        ox3Var.setImeOptions(6);
        ox3Var.setOnEditorActionListener(new wy1(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = sy6.e0(b6f.w0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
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
        CharSequence i0 = xa7.i0(tL_textWithEntities, false);
        ox3 ox3Var = this.d;
        ox3Var.setText(i0);
        ox3Var.setSelection(ox3Var.getText().length());
        this.c = false;
    }

    @Override
    public final void updateColors() {
        ox3 ox3Var = this.d;
        if (ox3Var != null) {
            try {
                int u0 = aje.u0(aje.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    ox3Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                tg4.g(e, true);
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
        ox3 ox3Var = this.d;
        ox3Var.setText(charSequence);
        ox3Var.setSelection(ox3Var.getText().length());
        this.c = false;
    }
}
