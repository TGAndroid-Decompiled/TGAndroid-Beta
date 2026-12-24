package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class t1a extends p1a {
    public final s2a c0;
    public final s2a d0;
    public final boolean e0;
    public final w6c[] f0;

    public t1a(t2a t2aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(t2aVar, rect, i);
        s2a s2aVar;
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            s2aVar = new s2a(t2aVar, spannableStringBuilder, this.c);
        } else {
            s2aVar = null;
        }
        this.c0 = s2aVar;
        s2a s2aVar2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new s2a(t2aVar, spannableStringBuilder2, this.c);
        this.d0 = s2aVar2;
        this.e0 = t2aVar.H();
        ArrayList arrayList = new ArrayList(2);
        if (s2aVar != null) {
            arrayList.add(s2aVar);
        }
        if (s2aVar2 != null) {
            arrayList.add(s2aVar2);
        }
        this.f0 = (w6c[]) arrayList.toArray(new w6c[0]);
    }

    @Override
    public final int J() {
        int i;
        Rect rect = this.b;
        int i2 = rect.top;
        int i3 = 0;
        s2a s2aVar = this.c0;
        if (s2aVar != null) {
            i = s2aVar.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0() + i + i2;
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            i3 = s2aVar2.b.getHeight();
        }
        return k0 + i3 + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        s2a s2aVar = this.d0;
        if (s2aVar != null) {
            i = s2aVar.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            s2a s2aVar2 = this.c0;
            if (s2aVar2 != null) {
                return s2aVar2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override
    public final int L() {
        int i = 0;
        s2a s2aVar = this.c0;
        if (s2aVar != null) {
            i = Math.max(0, s2aVar.r());
        }
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            i = Math.max(i, s2aVar2.r());
        }
        Rect rect = this.b;
        return rect.left + i + rect.right;
    }

    @Override
    public final w6c[] M() {
        return this.f0;
    }

    @Override
    public final void U() {
        s2a s2aVar = this.c0;
        if (s2aVar != null) {
            s2aVar.k(this.b0);
        }
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            s2aVar2.k(this.b0);
        }
    }

    @Override
    public final void W() {
        s2a s2aVar = this.c0;
        if (s2aVar != null) {
            s2aVar.h(this.b0);
        }
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            s2aVar2.h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        s2a s2aVar = this.c0;
        if (s2aVar != null) {
            s2aVar.d(canvas, s2aVar.W);
        }
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            canvas.save();
            float j0 = j0();
            if (s2aVar != null) {
                i = s2aVar.b.getHeight();
            } else {
                i = 0;
            }
            canvas.translate(j0, k0() + i);
            s2aVar2.d(canvas, s2aVar2.W);
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        Rect rect;
        int i2;
        s2a s2aVar = this.c0;
        if (s2aVar != null) {
            i = s2aVar.b.getHeight();
        } else {
            i = 0;
        }
        int k0 = k0();
        float y = motionEvent.getY();
        int i3 = this.b.top;
        float f = y - i3;
        if (s2aVar != null && f >= 0.0f && f < i) {
            motionEvent.offsetLocation(0.0f, -i3);
            boolean t = s2aVar.t(motionEvent);
            motionEvent.offsetLocation(0.0f, rect.top);
            return t;
        }
        s2a s2aVar2 = this.d0;
        if (s2aVar2 == null || f < i + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -i2);
        boolean t2 = s2aVar2.t(motionEvent);
        motionEvent.offsetLocation(j0, i3 + i + k0);
        return t2;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        int i4;
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        s2a s2aVar = this.c0;
        if (s2aVar != null) {
            s2aVar.c = i - s2aVar.f;
            s2aVar.d = i2;
            s2aVar.e = i3;
        }
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            s2aVar2.c = (j0() + i) - s2aVar2.f;
            if (s2aVar != null) {
                i4 = s2aVar.b.getHeight();
            } else {
                i4 = 0;
            }
            s2aVar2.d = k0() + i4 + i2;
            s2aVar2.e = i3;
        }
    }

    public final int j0() {
        s2a s2aVar = this.d0;
        if (s2aVar == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - s2aVar.r());
    }

    public final int k0() {
        if (this.c0 != null && this.d0 != null) {
            return cn.M(4.0f);
        }
        return 0;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        p1a.m(spannableStringBuilder, this.c0, null);
        s2a s2aVar = this.d0;
        if (s2aVar != null && (staticLayout = s2aVar.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
