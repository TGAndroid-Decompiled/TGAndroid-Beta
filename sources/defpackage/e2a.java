package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class e2a extends i1a {
    public final l2a c0;
    public final l2a d0;
    public final l2a[] e0;
    public final boolean f0;

    public e2a(m2a m2aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(m2aVar, rect, i);
        boolean z;
        l2a l2aVar;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        l2a l2aVar2 = new l2a(m2aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = l2aVar2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            l2aVar = new l2a(m2aVar, spannableStringBuilder2, this.c, alignment);
        } else {
            l2aVar = null;
        }
        this.d0 = l2aVar;
        this.e0 = l2aVar == null ? new l2a[]{l2aVar2} : new l2a[]{l2aVar2, l2aVar};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        l2a l2aVar = this.d0;
        if (l2aVar != null) {
            i = l2aVar.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        l2a l2aVar = this.d0;
        if (l2aVar == null) {
            l2aVar = this.c0;
        }
        Rect rect = this.b;
        return l2aVar.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.c0.r();
        l2a l2aVar = this.d0;
        if (l2aVar != null) {
            i = l2aVar.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final aqd[] M() {
        return this.e0;
    }

    @Override
    public final void U() {
        this.c0.k(this.b0);
        l2a l2aVar = this.d0;
        if (l2aVar != null) {
            l2aVar.k(this.b0);
        }
    }

    @Override
    public final void W() {
        this.c0.h(this.b0);
        l2a l2aVar = this.d0;
        if (l2aVar != null) {
            l2aVar.h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        l2a l2aVar = this.c0;
        canvas.translate(k0(l2aVar), 0.0f);
        l2aVar.d(canvas, l2aVar.W);
        canvas.restore();
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            canvas.save();
            canvas.translate(k0(l2aVar2), j0() + l2aVar.b.getHeight());
            l2aVar2.d(canvas, l2aVar2.W);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        l2a l2aVar = this.c0;
        int height = l2aVar.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(l2aVar);
        } else {
            l2aVar = this.d0;
            if (l2aVar == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(l2aVar);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = l2aVar.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.c0.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        l2a l2aVar = this.c0;
        l2aVar.c = (k0(l2aVar) + i) - l2aVar.f;
        l2aVar.d = i2;
        l2aVar.e = i3;
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            l2aVar2.c = (k0(l2aVar2) + i) - l2aVar2.f;
            l2aVar2.d = j0() + l2aVar.b.getHeight() + i2;
            l2aVar2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return an.M(2.0f);
        }
        return 0;
    }

    public final int k0(l2a l2aVar) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        m2a m2aVar = this.a;
        if (z) {
            M = (((m2aVar.C + m2aVar.T) - m2aVar.S) - l2aVar.r()) / 2;
            r = rect.left;
        } else if (!m2aVar.H()) {
            return 0;
        } else {
            M = (((m2aVar.C + m2aVar.T) - an.M(14.0f)) - rect.right) - rect.left;
            r = l2aVar.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        i1a.m(spannableStringBuilder, null, this.e0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, a1a a1aVar) {
        l2a l2aVar = this.c0;
        boolean o = l2aVar.o(characterStyle, a1aVar);
        Rect rect = this.b;
        if (o) {
            a1aVar.e = (k0(l2aVar) + rect.left) - l2aVar.f;
            a1aVar.f = i + rect.top;
            return true;
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null && l2aVar2.o(characterStyle, a1aVar)) {
            a1aVar.e = (k0(l2aVar2) + rect.left) - l2aVar2.f;
            int i2 = i + rect.top;
            a1aVar.f = j0() + l2aVar.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.f0;
    }
}
