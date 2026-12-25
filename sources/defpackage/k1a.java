package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
public abstract class k1a extends o0a {
    public final r1a c0;
    public final r1a d0;
    public final r1a[] e0;
    public final boolean f0;

    public k1a(s1a s1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(s1aVar, rect, i);
        boolean z;
        r1a r1aVar;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        r1a r1aVar2 = new r1a(s1aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = r1aVar2;
        if (!TextUtils.isEmpty(spannableStringBuilder2)) {
            r1aVar = new r1a(s1aVar, spannableStringBuilder2, this.c, alignment);
        } else {
            r1aVar = null;
        }
        this.d0 = r1aVar;
        this.e0 = r1aVar == null ? new r1a[]{r1aVar2} : new r1a[]{r1aVar2, r1aVar};
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        r1a r1aVar = this.d0;
        if (r1aVar != null) {
            i = r1aVar.b.getHeight();
        } else {
            i = 0;
        }
        return j0 + i + rect.bottom;
    }

    @Override
    public final int K() {
        r1a r1aVar = this.d0;
        if (r1aVar == null) {
            r1aVar = this.c0;
        }
        Rect rect = this.b;
        return r1aVar.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        int i;
        Rect rect = this.b;
        int i2 = rect.left;
        int r = this.c0.r();
        r1a r1aVar = this.d0;
        if (r1aVar != null) {
            i = r1aVar.r();
        } else {
            i = 0;
        }
        return Math.max(r, i) + i2 + rect.right;
    }

    @Override
    public final p5c[] M() {
        return this.e0;
    }

    @Override
    public final void U() {
        this.c0.k(this.b0);
        r1a r1aVar = this.d0;
        if (r1aVar != null) {
            r1aVar.k(this.b0);
        }
    }

    @Override
    public final void W() {
        this.c0.h(this.b0);
        r1a r1aVar = this.d0;
        if (r1aVar != null) {
            r1aVar.h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        r1a r1aVar = this.c0;
        canvas.translate(k0(r1aVar), 0.0f);
        r1aVar.d(canvas, r1aVar.W);
        canvas.restore();
        r1a r1aVar2 = this.d0;
        if (r1aVar2 != null) {
            canvas.save();
            canvas.translate(k0(r1aVar2), j0() + r1aVar.b.getHeight());
            r1aVar2.d(canvas, r1aVar2.W);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        r1a r1aVar = this.c0;
        int height = r1aVar.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y >= 0.0f && y < height) {
            i = k0(r1aVar);
        } else {
            r1aVar = this.d0;
            if (r1aVar == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(r1aVar);
            i2 = j0() + height;
            i = k0;
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = r1aVar.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override
    public final Layout a() {
        return this.c0.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        r1a r1aVar = this.c0;
        r1aVar.c = (k0(r1aVar) + i) - r1aVar.f;
        r1aVar.d = i2;
        r1aVar.e = i3;
        r1a r1aVar2 = this.d0;
        if (r1aVar2 != null) {
            r1aVar2.c = (k0(r1aVar2) + i) - r1aVar2.f;
            r1aVar2.d = j0() + r1aVar.b.getHeight() + i2;
            r1aVar2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return cn.M(2.0f);
        }
        return 0;
    }

    public final int k0(r1a r1aVar) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        s1a s1aVar = this.a;
        if (z) {
            M = (((s1aVar.C + s1aVar.T) - s1aVar.S) - r1aVar.r()) / 2;
            r = rect.left;
        } else if (!s1aVar.H()) {
            return 0;
        } else {
            M = (((s1aVar.C + s1aVar.T) - cn.M(14.0f)) - rect.right) - rect.left;
            r = r1aVar.r();
        }
        return M - r;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        o0a.m(spannableStringBuilder, null, this.e0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, g0a g0aVar) {
        r1a r1aVar = this.c0;
        boolean o = r1aVar.o(characterStyle, g0aVar);
        Rect rect = this.b;
        if (o) {
            g0aVar.e = (k0(r1aVar) + rect.left) - r1aVar.f;
            g0aVar.f = i + rect.top;
            return true;
        }
        r1a r1aVar2 = this.d0;
        if (r1aVar2 != null && r1aVar2.o(characterStyle, g0aVar)) {
            g0aVar.e = (k0(r1aVar2) + rect.left) - r1aVar2.f;
            int i2 = i + rect.top;
            g0aVar.f = j0() + r1aVar.b.getHeight() + i2;
            return true;
        }
        return false;
    }

    @Override
    public final boolean w() {
        return this.f0;
    }
}
