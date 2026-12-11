package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class jw3 extends FrameLayout implements bwb {
    public boolean E;
    public final ewb a;
    public int b;
    public boolean c;
    public final iw3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final em w;
    public int x;
    public final ho y;

    public jw3(Context context, String str, boolean z, boolean z2, int i, ewb ewbVar) {
        super(context);
        int i2;
        int i3;
        this.h = -1;
        this.w = new em(this);
        ho hoVar = new ho(false, true, true);
        this.y = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.b = 5;
        this.e = i;
        iw3 iw3Var = new iw3(this, context, ewbVar, i, ewbVar, z2);
        this.d = iw3Var;
        hoVar.setCallback(iw3Var);
        iw3Var.setTextSize(1, 17.0f);
        hxb.D(iw3Var, jwb.H6, ewbVar);
        int i4 = jwb.G6;
        hxb.X(iw3Var, i4, ewbVar);
        iw3Var.setBackground(null);
        if (z) {
            iw3Var.setMaxLines(5);
            iw3Var.setSingleLine(false);
        } else {
            iw3Var.setMaxLines(1);
            iw3Var.setSingleLine(true);
        }
        int M = am.M(21.0f);
        int M2 = am.M(15.0f);
        if (i > 0) {
            i2 = 42;
        } else {
            i2 = 0;
        }
        iw3Var.setPadding(M, M2, am.M(i2 + 21), am.M(15.0f));
        iw3Var.setGravity((jh6.a0 ? 5 : 3) | 48);
        if (z) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        iw3Var.setInputType(i3 | 573441);
        iw3Var.setRawInputType((z ? 131072 : 0) | 573441);
        iw3Var.setHint(str);
        this.a = ewbVar;
        int w0 = jwb.w0(i4, ewbVar);
        this.b = w0;
        iw3Var.setCursorColor(w0);
        iw3Var.setCursorSize(am.M(19.0f));
        iw3Var.setCursorWidth(1.5f);
        iw3Var.addTextChangedListener(new zi(this, i, z));
        iw3Var.setOnFocusChangeListener(new xv3(this, (byte) 1));
        addView(iw3Var, b1f.e(-1, -1, 48));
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
        iw3 iw3Var = this.d;
        iw3Var.setImeOptions(6);
        iw3Var.setOnEditorActionListener(new cz1(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = rx6.d0(djc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                i = am.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, jwb.j0);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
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
        CharSequence h0 = ca7.h0(tL_textWithEntities, false);
        iw3 iw3Var = this.d;
        iw3Var.setText(h0);
        iw3Var.setSelection(iw3Var.getText().length());
        this.c = false;
    }

    @Override
    public final void updateColors() {
        iw3 iw3Var = this.d;
        if (iw3Var != null) {
            try {
                int w0 = jwb.w0(jwb.G6, this.a);
                if (w0 != this.b) {
                    this.b = w0;
                    iw3Var.setCursorColor(w0);
                }
            } catch (Exception e) {
                lf4.g(e, true);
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
        iw3 iw3Var = this.d;
        iw3Var.setText(charSequence);
        iw3Var.setSelection(iw3Var.getText().length());
        this.c = false;
    }
}
