package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class u0a extends yz9 {
    public final c1a c0;
    public final c1a d0;
    public final c1a[] e0;
    public final boolean f0;

    public u0a(d1a d1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(d1aVar, rect, i);
        boolean z;
        c1a c1aVar;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        c1a c1aVar2 = new c1a(d1aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = c1aVar2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            c1aVar = new c1a(d1aVar, spannableStringBuilder2, this.c, alignment);
        } else {
            c1aVar = null;
        }
        this.d0 = c1aVar;
        this.e0 = c1aVar == null ? new c1a[]{c1aVar2} : new c1a[]{c1aVar2, c1aVar};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        c1a c1aVar = this.d0;
        if (c1aVar != null) {
            i = c1aVar.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        c1a c1aVar = this.d0;
        if (c1aVar == null) {
            c1aVar = this.c0;
        }
        Rect rect = this.b;
        return c1aVar.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.c0.r();
        c1a c1aVar = this.d0;
        if (c1aVar != null) {
            i = c1aVar.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final u4c[] M() {
        return this.e0;
    }

    @Override
    public final void U() {
        this.c0.k(this.b0);
        c1a c1aVar = this.d0;
        if (c1aVar != null) {
            c1aVar.k(this.b0);
        }
    }

    @Override
    public final void W() {
        this.c0.h(this.b0);
        c1a c1aVar = this.d0;
        if (c1aVar != null) {
            c1aVar.h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        c1a c1aVar = this.c0;
        canvas.translate(k0(c1aVar), 0.0f);
        c1aVar.d(canvas, c1aVar.W);
        canvas.restore();
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            canvas.save();
            canvas.translate(k0(c1aVar2), j0() + c1aVar.b.getHeight());
            c1aVar2.d(canvas, c1aVar2.W);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        c1a c1aVar = this.c0;
        int height = c1aVar.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(c1aVar);
        } else {
            c1aVar = this.d0;
            if (c1aVar == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(c1aVar);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = c1aVar.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.c0.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        c1a c1aVar = this.c0;
        c1aVar.c = (k0(c1aVar) + i) - c1aVar.f;
        c1aVar.d = i2;
        c1aVar.e = i3;
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            c1aVar2.c = (k0(c1aVar2) + i) - c1aVar2.f;
            c1aVar2.d = j0() + c1aVar.b.getHeight() + i2;
            c1aVar2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return cm.M(2.0f);
        }
        return 0;
    }

    public final int k0(c1a c1aVar) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        d1a d1aVar = this.a;
        if (z) {
            M = (((d1aVar.C + d1aVar.T) - d1aVar.S) - c1aVar.r()) / 2;
            r = rect.left;
        } else if (!d1aVar.H()) {
            return 0;
        } else {
            M = (((d1aVar.C + d1aVar.T) - cm.M(14.0f)) - rect.right) - rect.left;
            r = c1aVar.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        yz9.m(spannableStringBuilder, null, this.e0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, qz9 qz9Var) {
        c1a c1aVar = this.c0;
        boolean o = c1aVar.o(characterStyle, qz9Var);
        Rect rect = this.b;
        if (o) {
            qz9Var.e = (k0(c1aVar) + rect.left) - c1aVar.f;
            qz9Var.f = i + rect.top;
            return true;
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null && c1aVar2.o(characterStyle, qz9Var)) {
            qz9Var.e = (k0(c1aVar2) + rect.left) - c1aVar2.f;
            int i2 = i + rect.top;
            qz9Var.f = j0() + c1aVar.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.f0;
    }
}
