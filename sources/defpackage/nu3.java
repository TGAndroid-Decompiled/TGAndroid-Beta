package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class nu3 extends FrameLayout implements qrb {
    public boolean E;
    public final trb a;
    public int b;
    public boolean c;
    public final mu3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final ll w;
    public int x;
    public final hn y;

    public nu3(Context context, String str, boolean z, boolean z2, int i, trb trbVar) {
        super(context);
        int i2;
        int i3;
        this.h = -1;
        this.w = new ll(this);
        hn hnVar = new hn(false, true, true);
        this.y = hnVar;
        hnVar.n(0.2f, 160L, v43.h);
        hnVar.w(hl.M(15.33f));
        hnVar.b = 5;
        this.e = i;
        mu3 mu3Var = new mu3(this, context, trbVar, i, trbVar, z2);
        this.d = mu3Var;
        hnVar.setCallback(mu3Var);
        mu3Var.setTextSize(1, 17.0f);
        vsb.D(mu3Var, xrb.H6, trbVar);
        int i4 = xrb.G6;
        vsb.X(mu3Var, i4, trbVar);
        mu3Var.setBackground(null);
        if (z) {
            mu3Var.setMaxLines(5);
            mu3Var.setSingleLine(false);
        } else {
            mu3Var.setMaxLines(1);
            mu3Var.setSingleLine(true);
        }
        int M = hl.M(21.0f);
        int M2 = hl.M(15.0f);
        if (i > 0) {
            i2 = 42;
        } else {
            i2 = 0;
        }
        mu3Var.setPadding(M, M2, hl.M(i2 + 21), hl.M(15.0f));
        mu3Var.setGravity((xd6.a0 ? 5 : 3) | 48);
        if (z) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        mu3Var.setInputType(i3 | 573441);
        mu3Var.setRawInputType((z ? 131072 : 0) | 573441);
        mu3Var.setHint(str);
        this.a = trbVar;
        int v0 = xrb.v0(i4, trbVar);
        this.b = v0;
        mu3Var.setCursorColor(v0);
        mu3Var.setCursorSize(hl.M(19.0f));
        mu3Var.setCursorWidth(1.5f);
        mu3Var.addTextChangedListener(new gi(this, i, z));
        mu3Var.setOnFocusChangeListener(new bu3(this, (byte) 1));
        addView(mu3Var, rwe.e(-1, -1, 48));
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
        tL_textWithEntities.entities = qu6.d0(wec.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (xd6.a0) {
                M = 0.0f;
            } else {
                M = hl.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i = hl.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xrb.j0);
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
        CharSequence h0 = a77.h0(tL_textWithEntities, false);
        mu3 mu3Var = this.d;
        mu3Var.setText(h0);
        mu3Var.setSelection(mu3Var.getText().length());
        this.c = false;
    }

    @Override
    public final void updateColors() {
        mu3 mu3Var = this.d;
        if (mu3Var != null) {
            try {
                int v0 = xrb.v0(xrb.G6, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    mu3Var.setCursorColor(v0);
                }
            } catch (Exception e) {
                ed4.g(e, true);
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
        mu3 mu3Var = this.d;
        mu3Var.setText(charSequence);
        mu3Var.setSelection(mu3Var.getText().length());
        this.c = false;
    }
}
