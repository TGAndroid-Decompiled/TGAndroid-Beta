package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class cw3 extends FrameLayout implements ptb {
    public boolean E;
    public final stb a;
    public int b;
    public boolean c;
    public final bw3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final tl w;
    public int x;
    public final un y;

    public cw3(Context context, String str, boolean z, boolean z2, int i, stb stbVar) {
        super(context);
        int i2;
        int i3;
        this.h = -1;
        this.w = new tl(this);
        un unVar = new un(false, true, true);
        this.y = unVar;
        unVar.n(0.2f, 160L, k63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        this.e = i;
        bw3 bw3Var = new bw3(this, context, stbVar, i, stbVar, z2);
        this.d = bw3Var;
        unVar.setCallback(bw3Var);
        bw3Var.setTextSize(1, 17.0f);
        uub.D(bw3Var, wtb.H6, stbVar);
        int i4 = wtb.G6;
        uub.X(bw3Var, i4, stbVar);
        bw3Var.setBackground(null);
        if (z) {
            bw3Var.setMaxLines(5);
            bw3Var.setSingleLine(false);
        } else {
            bw3Var.setMaxLines(1);
            bw3Var.setSingleLine(true);
        }
        int M = pl.M(21.0f);
        int M2 = pl.M(15.0f);
        if (i > 0) {
            i2 = 42;
        } else {
            i2 = 0;
        }
        bw3Var.setPadding(M, M2, pl.M(i2 + 21), pl.M(15.0f));
        bw3Var.setGravity((qf6.a0 ? 5 : 3) | 48);
        if (z) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        bw3Var.setInputType(i3 | 573441);
        bw3Var.setRawInputType((z ? 131072 : 0) | 573441);
        bw3Var.setHint(str);
        this.a = stbVar;
        int v0 = wtb.v0(i4, stbVar);
        this.b = v0;
        bw3Var.setCursorColor(v0);
        bw3Var.setCursorSize(pl.M(19.0f));
        bw3Var.setCursorWidth(1.5f);
        bw3Var.addTextChangedListener(new oi(this, i, z));
        bw3Var.setOnFocusChangeListener(new qv3(this, (byte) 1));
        addView(bw3Var, sye.e(-1, -1, 48));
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
        tL_textWithEntities.entities = iw6.d0(ygc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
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
        CharSequence h0 = u87.h0(tL_textWithEntities, false);
        bw3 bw3Var = this.d;
        bw3Var.setText(h0);
        bw3Var.setSelection(bw3Var.getText().length());
        this.c = false;
    }

    @Override
    public final void updateColors() {
        bw3 bw3Var = this.d;
        if (bw3Var != null) {
            try {
                int v0 = wtb.v0(wtb.G6, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    bw3Var.setCursorColor(v0);
                }
            } catch (Exception e) {
                ve4.g(e, true);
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
        bw3 bw3Var = this.d;
        bw3Var.setText(charSequence);
        bw3Var.setSelection(bw3Var.getText().length());
        this.c = false;
    }
}
