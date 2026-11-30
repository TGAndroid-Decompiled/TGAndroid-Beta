package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class ju3 extends FrameLayout implements hqb {
    public boolean E;
    public final kqb a;
    public int b;
    public boolean c;
    public final iu3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final kl w;
    public int x;
    public final gn y;

    public ju3(Context context, String str, boolean z, boolean z2, int i, kqb kqbVar) {
        super(context);
        int i2;
        int i3;
        this.h = -1;
        this.w = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.y = gnVar;
        gnVar.n(0.2f, 160L, t43.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        this.e = i;
        iu3 iu3Var = new iu3(this, context, kqbVar, i, kqbVar, z2);
        this.d = iu3Var;
        gnVar.setCallback(iu3Var);
        iu3Var.setTextSize(1, 17.0f);
        nrb.D(iu3Var, pqb.H6, kqbVar);
        int i4 = pqb.G6;
        nrb.X(iu3Var, i4, kqbVar);
        iu3Var.setBackground(null);
        if (z) {
            iu3Var.setMaxLines(5);
            iu3Var.setSingleLine(false);
        } else {
            iu3Var.setMaxLines(1);
            iu3Var.setSingleLine(true);
        }
        int M = gl.M(21.0f);
        int M2 = gl.M(15.0f);
        if (i > 0) {
            i2 = 42;
        } else {
            i2 = 0;
        }
        iu3Var.setPadding(M, M2, gl.M(i2 + 21), gl.M(15.0f));
        iu3Var.setGravity((sc6.a0 ? 5 : 3) | 48);
        if (z) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        iu3Var.setInputType(i3 | 573441);
        iu3Var.setRawInputType((z ? 131072 : 0) | 573441);
        iu3Var.setHint(str);
        this.a = kqbVar;
        int v0 = pqb.v0(i4, kqbVar);
        this.b = v0;
        iu3Var.setCursorColor(v0);
        iu3Var.setCursorSize(gl.M(19.0f));
        iu3Var.setCursorWidth(1.5f);
        iu3Var.addTextChangedListener(new fi(this, i, z));
        iu3Var.setOnFocusChangeListener(new xt3(this, (byte) 1));
        addView(iu3Var, que.e(-1, -1, 48));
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

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = ot6.d0(pdc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (sc6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (sc6.a0) {
                i = gl.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, pqb.j0);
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
        CharSequence h0 = y57.h0(tL_textWithEntities, false);
        iu3 iu3Var = this.d;
        iu3Var.setText(h0);
        iu3Var.setSelection(iu3Var.getText().length());
        this.c = false;
    }

    @Override
    public final void updateColors() {
        iu3 iu3Var = this.d;
        if (iu3Var != null) {
            try {
                int v0 = pqb.v0(pqb.G6, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    iu3Var.setCursorColor(v0);
                }
            } catch (Exception e) {
                yc4.g(e, true);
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
        iu3 iu3Var = this.d;
        iu3Var.setText(charSequence);
        iu3Var.setSelection(iu3Var.getText().length());
        this.c = false;
    }
}
