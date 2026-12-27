package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class m1a extends i1a {
    public final l2a c0;
    public final l2a d0;
    public final boolean e0;
    public final aqd[] f0;

    public m1a(m2a m2aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(m2aVar, rect, i);
        l2a l2aVar;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            l2aVar = new l2a(m2aVar, spannableStringBuilder, this.c);
        } else {
            l2aVar = null;
        }
        this.c0 = l2aVar;
        l2a l2aVar2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new l2a(m2aVar, spannableStringBuilder2, this.c);
        this.d0 = l2aVar2;
        this.e0 = m2aVar.H();
        ArrayList arrayList = new ArrayList(2);
        if (l2aVar != null) {
            arrayList.add(l2aVar);
        }
        if (l2aVar2 != null) {
            arrayList.add(l2aVar2);
        }
        this.f0 = (aqd[]) arrayList.toArray(new aqd[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        l2a l2aVar = this.c0;
        if (l2aVar != null) {
            i = l2aVar.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            i3 = l2aVar2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        l2a l2aVar = this.d0;
        if (l2aVar != null) {
            i = l2aVar.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            l2a l2aVar2 = this.c0;
            if (l2aVar2 != null) {
                return l2aVar2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        l2a l2aVar = this.c0;
        if (l2aVar != null) {
            i = Math.max(0, l2aVar.r());
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            i = Math.max(i, l2aVar2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final aqd[] M() {
        return this.f0;
    }

    @Override
    public final void U() {
        l2a l2aVar = this.c0;
        if (l2aVar != null) {
            l2aVar.k(this.b0);
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            l2aVar2.k(this.b0);
        }
    }

    @Override
    public final void W() {
        l2a l2aVar = this.c0;
        if (l2aVar != null) {
            l2aVar.h(this.b0);
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            l2aVar2.h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        l2a l2aVar = this.c0;
        if (l2aVar != null) {
            l2aVar.d(canvas, l2aVar.W);
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            canvas.save();
            float j0 = j0();
            if (l2aVar != null) {
                i = l2aVar.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            l2aVar2.d(canvas, l2aVar2.W);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        l2a l2aVar = this.c0;
        if (l2aVar != null) {
            i = l2aVar.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (l2aVar != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = l2aVar.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = l2aVar2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        l2a l2aVar = this.c0;
        if (l2aVar != null) {
            l2aVar.c = i - l2aVar.f;
            l2aVar.d = i2;
            l2aVar.e = i3;
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            l2aVar2.c = (j0() + i) - l2aVar2.f;
            if (l2aVar != null) {
                i4 = l2aVar.b.getHeight();
            } else {
                i4 = 0;
            }
            l2aVar2.d = k0() + i4 + i2;
            l2aVar2.e = i3;
        }
    }

    public final int j0() {
        l2a l2aVar = this.d0;
        if (l2aVar == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - l2aVar.r());
    }

    public final int k0() {
        if (this.c0 != null && this.d0 != null) {
            return an.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        i1a.m(spannableStringBuilder, this.c0, null);
        l2a l2aVar = this.d0;
        if (l2aVar != null && (staticLayout = l2aVar.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
