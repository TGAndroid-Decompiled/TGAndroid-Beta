package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class iv3 extends FrameLayout implements vsb {
    public boolean E;
    public final ysb a;
    public int b;
    public boolean c;
    public final hv3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final kl w;
    public int x;
    public final gn y;

    public iv3(Context context, String str, boolean z, boolean z2, int i, ysb ysbVar) {
        super(context);
        int i2;
        int i3;
        this.h = -1;
        this.w = new kl(this);
        gn gnVar = new gn(false, true, true);
        this.y = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        this.e = i;
        hv3 hv3Var = new hv3(this, context, ysbVar, i, ysbVar, z2);
        this.d = hv3Var;
        gnVar.setCallback(hv3Var);
        hv3Var.setTextSize(1, 17.0f);
        aub.D(hv3Var, ctb.H6, ysbVar);
        int i4 = ctb.G6;
        aub.X(hv3Var, i4, ysbVar);
        hv3Var.setBackground(null);
        if (z) {
            hv3Var.setMaxLines(5);
            hv3Var.setSingleLine(false);
        } else {
            hv3Var.setMaxLines(1);
            hv3Var.setSingleLine(true);
        }
        int M = gl.M(21.0f);
        int M2 = gl.M(15.0f);
        if (i > 0) {
            i2 = 42;
        } else {
            i2 = 0;
        }
        hv3Var.setPadding(M, M2, gl.M(i2 + 21), gl.M(15.0f));
        hv3Var.setGravity((ve6.a0 ? 5 : 3) | 48);
        if (z) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        hv3Var.setInputType(i3 | 573441);
        hv3Var.setRawInputType((z ? 131072 : 0) | 573441);
        hv3Var.setHint(str);
        this.a = ysbVar;
        int v0 = ctb.v0(i4, ysbVar);
        this.b = v0;
        hv3Var.setCursorColor(v0);
        hv3Var.setCursorSize(gl.M(19.0f));
        hv3Var.setCursorWidth(1.5f);
        hv3Var.addTextChangedListener(new fi(this, i, z));
        hv3Var.setOnFocusChangeListener(new wu3(this, (byte) 1));
        addView(hv3Var, uxe.e(-1, -1, 48));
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
        tL_textWithEntities.entities = ov6.d0(bgc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (ve6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ve6.a0) {
                i = gl.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ctb.j0);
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
        CharSequence h0 = a87.h0(tL_textWithEntities, false);
        hv3 hv3Var = this.d;
        hv3Var.setText(h0);
        hv3Var.setSelection(hv3Var.getText().length());
        this.c = false;
    }

    @Override
    public final void updateColors() {
        hv3 hv3Var = this.d;
        if (hv3Var != null) {
            try {
                int v0 = ctb.v0(ctb.G6, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    hv3Var.setCursorColor(v0);
                }
            } catch (Exception e) {
                ae4.g(e, true);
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
        hv3 hv3Var = this.d;
        hv3Var.setText(charSequence);
        hv3Var.setSelection(hv3Var.getText().length());
        this.c = false;
    }
}
