package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class q04 extends FrameLayout implements hrd {
    public boolean H;
    public final krd a;
    public int b;
    public boolean c;
    public final p04 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final en w;
    public int x;
    public final hp y;

    public q04(Context context, String str, boolean z, boolean z2, int i, krd krdVar) {
        super(context);
        int i2;
        int i3;
        this.h = -1;
        this.w = new en(this);
        hp hpVar = new hp(false, true, true);
        this.y = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        this.e = i;
        p04 p04Var = new p04(this, context, krdVar, i, krdVar, z2);
        this.d = p04Var;
        hpVar.setCallback(p04Var);
        p04Var.setTextSize(1, 17.0f);
        qsd.D(p04Var, ord.B6, krdVar);
        int i4 = ord.A6;
        qsd.X(p04Var, i4, krdVar);
        p04Var.setBackground(null);
        if (z) {
            p04Var.setMaxLines(5);
            p04Var.setSingleLine(false);
        } else {
            p04Var.setMaxLines(1);
            p04Var.setSingleLine(true);
        }
        int M = an.M(21.0f);
        int M2 = an.M(15.0f);
        if (i > 0) {
            i2 = 42;
        } else {
            i2 = 0;
        }
        p04Var.setPadding(M, M2, an.M(i2 + 21), an.M(15.0f));
        p04Var.setGravity((qo6.a0 ? 5 : 3) | 48);
        if (z) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        p04Var.setInputType(i3 | 573441);
        p04Var.setRawInputType((z ? 131072 : 0) | 573441);
        p04Var.setHint(str);
        this.a = krdVar;
        int u0 = ord.u0(i4, krdVar);
        this.b = u0;
        p04Var.setCursorColor(u0);
        p04Var.setCursorSize(an.M(19.0f));
        p04Var.setCursorWidth(1.5f);
        p04Var.addTextChangedListener(new ak(this, i, z));
        p04Var.setOnFocusChangeListener(new d04(this, (byte) 1));
        addView(p04Var, tzg.e(-1, -1, 48));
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
        p04 p04Var = this.d;
        p04Var.setImeOptions(6);
        p04Var.setOnEditorActionListener(new r02(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = q57.e0(mfe.w0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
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
        CharSequence i0 = vh7.i0(tL_textWithEntities, false);
        p04 p04Var = this.d;
        p04Var.setText(i0);
        p04Var.setSelection(p04Var.getText().length());
        this.c = false;
    }

    @Override
    public final void updateColors() {
        p04 p04Var = this.d;
        if (p04Var != null) {
            try {
                int u0 = ord.u0(ord.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    p04Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                mk4.g(e, true);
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
        p04 p04Var = this.d;
        p04Var.setText(charSequence);
        p04Var.setSelection(p04Var.getText().length());
        this.c = false;
    }
}
