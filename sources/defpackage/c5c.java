package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class c5c implements Runnable {
    public final byte a;
    public final r5c b;

    public c5c(r5c r5cVar, byte b) {
        this.a = b;
        this.b = r5cVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        r5c r5cVar = this.b;
        switch (b) {
            case 0:
                if (r5cVar.N && r5cVar.E != null) {
                    if (r5cVar.Z && r5cVar.W == null) {
                        l = cn.M(8.0f);
                    } else if (r5cVar.W != null) {
                        l = r5cVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!r5cVar.Z && !r5cVar.j0) {
                        boolean z = r5cVar.O;
                        m5c m5cVar = r5cVar.W;
                        if (z) {
                            if (m5cVar.getBottom() - l < r5cVar.F.getMeasuredHeight() - r5cVar.n()) {
                                i = r5cVar.W.getBottom() - r5cVar.F.getMeasuredHeight();
                                o = r5cVar.n();
                                l = i + o;
                            }
                        } else if (m5cVar.getTop() + l > r5cVar.o()) {
                            i = -r5cVar.W.getTop();
                            o = r5cVar.o();
                            l = i + o;
                        }
                    }
                    un9 un9Var = r5cVar.E;
                    if (un9Var != null) {
                        if (!r5cVar.O) {
                            l = -l;
                        }
                        un9Var.scrollBy(0, l);
                    }
                    cn.g3(this);
                    return;
                }
                return;
            case 1:
                r5c r5cVar2 = this.b;
                tsb tsbVar = r5cVar2.m0;
                Rect rect = r5cVar2.B;
                rn2 rn2Var = r5cVar2.a0;
                m5c m5cVar2 = r5cVar2.X;
                if (m5cVar2 != null && r5cVar2.C != null) {
                    m5c m5cVar3 = r5cVar2.W;
                    CharSequence r = r5cVar2.r(m5cVar2, true);
                    un9 un9Var2 = r5cVar2.E;
                    if (un9Var2 != null) {
                        un9Var2.P0(false);
                    }
                    int i2 = r5cVar2.s;
                    int i3 = r5cVar2.t;
                    if (!rect.isEmpty()) {
                        int i4 = rect.right;
                        if (i2 > i4) {
                            i2 = i4 - 1;
                        }
                        int i5 = rect.left;
                        if (i2 < i5) {
                            i2 = i5 + 1;
                        }
                        int i6 = rect.top;
                        if (i3 < i6) {
                            i3 = i6 + 1;
                        }
                        int i7 = rect.bottom;
                        if (i3 > i7) {
                            i3 = i7 - 1;
                        }
                    }
                    int j = r5cVar2.j(i2, i3, r5cVar2.c, r5cVar2.d, m5cVar2, true);
                    if (j >= r.length()) {
                        r5cVar2.h(j, rn2Var, true);
                        Layout layout = (Layout) rn2Var.d;
                        if (layout == null) {
                            r5cVar2.v = -1;
                            r5cVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - r5cVar2.c;
                        if (f < ((Layout) rn2Var.d).getLineRight(lineCount) + cn.M(4.0f) && f > ((Layout) rn2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = r5cVar2.c;
                        int i9 = r5cVar2.d;
                        r5cVar2.e(false);
                        r5cVar2.C.setVisibility(0);
                        r5cVar2.K(m5cVar2, m5cVar3);
                        r5cVar2.u = j;
                        r5cVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            p24[] p24VarArr = (p24[]) spanned.getSpans(0, r.length(), p24.class);
                            int length = p24VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    p24 p24Var = p24VarArr[i10];
                                    int spanStart = spanned.getSpanStart(p24Var);
                                    int spanEnd = spanned.getSpanEnd(p24Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        r5cVar2.u = spanStart;
                                        r5cVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    co[] coVarArr = (co[]) spanned.getSpans(0, r.length(), co.class);
                                    int length2 = coVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            co coVar = coVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(coVar);
                                            int spanEnd2 = spanned.getSpanEnd(coVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                r5cVar2.u = spanStart2;
                                                r5cVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (r5cVar2.u == r5cVar2.v) {
                            while (true) {
                                int i12 = r5cVar2.u;
                                if (i12 > 0 && r5c.x(r.charAt(i12 - 1))) {
                                    r5cVar2.u--;
                                }
                            }
                            while (r5cVar2.v < r.length() && r5c.x(r.charAt(r5cVar2.v))) {
                                r5cVar2.v++;
                            }
                        }
                        r5cVar2.a = i8;
                        r5cVar2.b = i9;
                        r5cVar2.W = m5cVar2;
                        try {
                            r5cVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        cn.r(tsbVar);
                        cn.g3(tsbVar);
                        r5cVar2.S();
                        r5cVar2.v();
                        if (m5cVar3 != null) {
                            m5cVar3.invalidate();
                        }
                        hof hofVar = r5cVar2.D;
                        if (hofVar != null) {
                            hofVar.a(true);
                        }
                        r5cVar2.i = true;
                        r5cVar2.R = true;
                        r5cVar2.k = true;
                        r5cVar2.g = 0.0f;
                        r5cVar2.f = 0.0f;
                        r5cVar2.E();
                    }
                    r5cVar2.z = false;
                    r5cVar2.e = false;
                    return;
                }
                return;
            default:
                wt4 wt4Var = r5cVar.Y;
                if (wt4Var != null && !r5cVar.P) {
                    wt4Var.hide(Long.MAX_VALUE);
                    cn.h3(r5cVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
