package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class bx3 extends FrameLayout implements h0c {
    public boolean E;
    public final k0c a;
    public int b;
    public boolean c;
    public final ax3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final fm w;
    public int x;
    public final io y;

    public bx3(Context context, String str, boolean z, boolean z2, int i, k0c k0cVar) {
        super(context);
        int i2;
        int i3;
        this.h = -1;
        this.w = new fm(this);
        io ioVar = new io(false, true, true);
        this.y = ioVar;
        ioVar.n(0.2f, 160L, a73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        this.e = i;
        ax3 ax3Var = new ax3(this, context, k0cVar, i, k0cVar, z2);
        this.d = ax3Var;
        ioVar.setCallback(ax3Var);
        ax3Var.setTextSize(1, 17.0f);
        r1c.D(ax3Var, p0c.B6, k0cVar);
        int i4 = p0c.A6;
        r1c.X(ax3Var, i4, k0cVar);
        ax3Var.setBackground(null);
        if (z) {
            ax3Var.setMaxLines(5);
            ax3Var.setSingleLine(false);
        } else {
            ax3Var.setMaxLines(1);
            ax3Var.setSingleLine(true);
        }
        int M = bm.M(21.0f);
        int M2 = bm.M(15.0f);
        if (i > 0) {
            i2 = 42;
        } else {
            i2 = 0;
        }
        ax3Var.setPadding(M, M2, bm.M(i2 + 21), bm.M(15.0f));
        ax3Var.setGravity((wi6.a0 ? 5 : 3) | 48);
        if (z) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        ax3Var.setInputType(i3 | 573441);
        ax3Var.setRawInputType((z ? 131072 : 0) | 573441);
        ax3Var.setHint(str);
        this.a = k0cVar;
        int u0 = p0c.u0(i4, k0cVar);
        this.b = u0;
        ax3Var.setCursorColor(u0);
        ax3Var.setCursorSize(bm.M(19.0f));
        ax3Var.setCursorWidth(1.5f);
        ax3Var.addTextChangedListener(new aj(this, i, z));
        ax3Var.setOnFocusChangeListener(new pw3(this, (byte) 1));
        addView(ax3Var, o6f.e(-1, -1, 48));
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
        ax3 ax3Var = this.d;
        ax3Var.setImeOptions(6);
        ax3Var.setOnEditorActionListener(new vy1(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = uz6.e0(znc.t0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (wi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                i = bm.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, p0c.h0);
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
        CharSequence i0 = fc7.i0(tL_textWithEntities, false);
        ax3 ax3Var = this.d;
        ax3Var.setText(i0);
        ax3Var.setSelection(ax3Var.getText().length());
        this.c = false;
    }

    @Override
    public final void updateColors() {
        ax3 ax3Var = this.d;
        if (ax3Var != null) {
            try {
                int u0 = p0c.u0(p0c.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    ax3Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                zf4.g(e, true);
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
        ax3 ax3Var = this.d;
        ax3Var.setText(charSequence);
        ax3Var.setSelection(ax3Var.getText().length());
        this.c = false;
    }
}
