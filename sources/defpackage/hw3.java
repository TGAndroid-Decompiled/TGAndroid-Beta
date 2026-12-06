package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class hw3 extends FrameLayout implements kvb {
    public boolean E;
    public final nvb a;
    public int b;
    public boolean c;
    public final gw3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final yl w;
    public int x;
    public final zn y;

    public hw3(Context context, String str, boolean z, boolean z2, int i, nvb nvbVar) {
        super(context);
        int i2;
        int i3;
        this.h = -1;
        this.w = new yl(this);
        zn znVar = new zn(false, true, true);
        this.y = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.b = 5;
        this.e = i;
        gw3 gw3Var = new gw3(this, context, nvbVar, i, nvbVar, z2);
        this.d = gw3Var;
        znVar.setCallback(gw3Var);
        gw3Var.setTextSize(1, 17.0f);
        qwb.D(gw3Var, svb.H6, nvbVar);
        int i4 = svb.G6;
        qwb.X(gw3Var, i4, nvbVar);
        gw3Var.setBackground(null);
        if (z) {
            gw3Var.setMaxLines(5);
            gw3Var.setSingleLine(false);
        } else {
            gw3Var.setMaxLines(1);
            gw3Var.setSingleLine(true);
        }
        int M = ul.M(21.0f);
        int M2 = ul.M(15.0f);
        if (i > 0) {
            i2 = 42;
        } else {
            i2 = 0;
        }
        gw3Var.setPadding(M, M2, ul.M(i2 + 21), ul.M(15.0f));
        gw3Var.setGravity((fg6.a0 ? 5 : 3) | 48);
        if (z) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        gw3Var.setInputType(i3 | 573441);
        gw3Var.setRawInputType((z ? 131072 : 0) | 573441);
        gw3Var.setHint(str);
        this.a = nvbVar;
        int w0 = svb.w0(i4, nvbVar);
        this.b = w0;
        gw3Var.setCursorColor(w0);
        gw3Var.setCursorSize(ul.M(19.0f));
        gw3Var.setCursorWidth(1.5f);
        gw3Var.addTextChangedListener(new ui(this, i, z));
        gw3Var.setOnFocusChangeListener(new vv3(this, (byte) 1));
        addView(gw3Var, n0f.e(-1, -1, 48));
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
        tL_textWithEntities.entities = yw6.d0(uic.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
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
        CharSequence h0 = k97.h0(tL_textWithEntities, false);
        gw3 gw3Var = this.d;
        gw3Var.setText(h0);
        gw3Var.setSelection(gw3Var.getText().length());
        this.c = false;
    }

    @Override
    public final void updateColors() {
        gw3 gw3Var = this.d;
        if (gw3Var != null) {
            try {
                int w0 = svb.w0(svb.G6, this.a);
                if (w0 != this.b) {
                    this.b = w0;
                    gw3Var.setCursorColor(w0);
                }
            } catch (Exception e) {
                if4.g(e, true);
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
        gw3 gw3Var = this.d;
        gw3Var.setText(charSequence);
        gw3Var.setSelection(gw3Var.getText().length());
        this.c = false;
    }
}
