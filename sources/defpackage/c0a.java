package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class c0a extends yz9 {
    public final c1a c0;
    public final c1a d0;
    public final boolean e0;
    public final u4c[] f0;

    public c0a(d1a d1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(d1aVar, rect, i);
        c1a c1aVar;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            c1aVar = new c1a(d1aVar, spannableStringBuilder, this.c);
        } else {
            c1aVar = null;
        }
        this.c0 = c1aVar;
        c1a c1aVar2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new c1a(d1aVar, spannableStringBuilder2, this.c);
        this.d0 = c1aVar2;
        this.e0 = d1aVar.H();
        ArrayList arrayList = new ArrayList(2);
        if (c1aVar != null) {
            arrayList.add(c1aVar);
        }
        if (c1aVar2 != null) {
            arrayList.add(c1aVar2);
        }
        this.f0 = (u4c[]) arrayList.toArray(new u4c[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        c1a c1aVar = this.c0;
        if (c1aVar != null) {
            i = c1aVar.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            i3 = c1aVar2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        c1a c1aVar = this.d0;
        if (c1aVar != null) {
            i = c1aVar.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            c1a c1aVar2 = this.c0;
            if (c1aVar2 != null) {
                return c1aVar2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        c1a c1aVar = this.c0;
        if (c1aVar != null) {
            i = Math.max(0, c1aVar.r());
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            i = Math.max(i, c1aVar2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final u4c[] M() {
        return this.f0;
    }

    @Override
    public final void U() {
        c1a c1aVar = this.c0;
        if (c1aVar != null) {
            c1aVar.k(this.b0);
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            c1aVar2.k(this.b0);
        }
    }

    @Override
    public final void W() {
        c1a c1aVar = this.c0;
        if (c1aVar != null) {
            c1aVar.h(this.b0);
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            c1aVar2.h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        c1a c1aVar = this.c0;
        if (c1aVar != null) {
            c1aVar.d(canvas, c1aVar.W);
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            canvas.save();
            float j0 = j0();
            if (c1aVar != null) {
                i = c1aVar.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            c1aVar2.d(canvas, c1aVar2.W);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        c1a c1aVar = this.c0;
        if (c1aVar != null) {
            i = c1aVar.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (c1aVar != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = c1aVar.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = c1aVar2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        c1a c1aVar = this.c0;
        if (c1aVar != null) {
            c1aVar.c = i - c1aVar.f;
            c1aVar.d = i2;
            c1aVar.e = i3;
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            c1aVar2.c = (j0() + i) - c1aVar2.f;
            if (c1aVar != null) {
                i4 = c1aVar.b.getHeight();
            } else {
                i4 = 0;
            }
            c1aVar2.d = k0() + i4 + i2;
            c1aVar2.e = i3;
        }
    }

    public final int j0() {
        c1a c1aVar = this.d0;
        if (c1aVar == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - c1aVar.r());
    }

    public final int k0() {
        if (this.c0 != null && this.d0 != null) {
            return cm.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        yz9.m(spannableStringBuilder, this.c0, null);
        c1a c1aVar = this.d0;
        if (c1aVar != null && (staticLayout = c1aVar.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(staticLayout.getText());
        }
    }

    @Override
    public final boolean w() {
        return false;
    }
}
