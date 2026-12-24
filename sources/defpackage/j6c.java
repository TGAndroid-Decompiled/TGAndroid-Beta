package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class j6c implements Runnable {
    public final byte a;
    public final y6c b;

    public j6c(y6c y6cVar, byte b) {
        this.a = b;
        this.b = y6cVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        y6c y6cVar = this.b;
        switch (b) {
            case 0:
                if (y6cVar.N && y6cVar.E != null) {
                    if (y6cVar.Z && y6cVar.W == null) {
                        l = cn.M(8.0f);
                    } else if (y6cVar.W != null) {
                        l = y6cVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!y6cVar.Z && !y6cVar.j0) {
                        boolean z = y6cVar.O;
                        t6c t6cVar = y6cVar.W;
                        if (z) {
                            if (t6cVar.getBottom() - l < y6cVar.F.getMeasuredHeight() - y6cVar.n()) {
                                i = y6cVar.W.getBottom() - y6cVar.F.getMeasuredHeight();
                                o = y6cVar.n();
                                l = i + o;
                            }
                        } else if (t6cVar.getTop() + l > y6cVar.o()) {
                            i = -y6cVar.W.getTop();
                            o = y6cVar.o();
                            l = i + o;
                        }
                    }
                    uo9 uo9Var = y6cVar.E;
                    if (uo9Var != null) {
                        if (!y6cVar.O) {
                            l = -l;
                        }
                        uo9Var.scrollBy(0, l);
                    }
                    cn.g3(this);
                    return;
                }
                return;
            case 1:
                y6c y6cVar2 = this.b;
                vub vubVar = y6cVar2.m0;
                Rect rect = y6cVar2.B;
                tn2 tn2Var = y6cVar2.a0;
                t6c t6cVar2 = y6cVar2.X;
                if (t6cVar2 != null && y6cVar2.C != null) {
                    t6c t6cVar3 = y6cVar2.W;
                    CharSequence r = y6cVar2.r(t6cVar2, true);
                    uo9 uo9Var2 = y6cVar2.E;
                    if (uo9Var2 != null) {
                        uo9Var2.P0(false);
                    }
                    int i2 = y6cVar2.s;
                    int i3 = y6cVar2.t;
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
                    int j = y6cVar2.j(i2, i3, y6cVar2.c, y6cVar2.d, t6cVar2, true);
                    if (j >= r.length()) {
                        y6cVar2.h(j, tn2Var, true);
                        Layout layout = (Layout) tn2Var.d;
                        if (layout == null) {
                            y6cVar2.v = -1;
                            y6cVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - y6cVar2.c;
                        if (f < ((Layout) tn2Var.d).getLineRight(lineCount) + cn.M(4.0f) && f > ((Layout) tn2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = y6cVar2.c;
                        int i9 = y6cVar2.d;
                        y6cVar2.e(false);
                        y6cVar2.C.setVisibility(0);
                        y6cVar2.K(t6cVar2, t6cVar3);
                        y6cVar2.u = j;
                        y6cVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            r24[] r24VarArr = (r24[]) spanned.getSpans(0, r.length(), r24.class);
                            int length = r24VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    r24 r24Var = r24VarArr[i10];
                                    int spanStart = spanned.getSpanStart(r24Var);
                                    int spanEnd = spanned.getSpanEnd(r24Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        y6cVar2.u = spanStart;
                                        y6cVar2.v = spanEnd;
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
                                                y6cVar2.u = spanStart2;
                                                y6cVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (y6cVar2.u == y6cVar2.v) {
                            while (true) {
                                int i12 = y6cVar2.u;
                                if (i12 > 0 && y6c.x(r.charAt(i12 - 1))) {
                                    y6cVar2.u--;
                                }
                            }
                            while (y6cVar2.v < r.length() && y6c.x(r.charAt(y6cVar2.v))) {
                                y6cVar2.v++;
                            }
                        }
                        y6cVar2.a = i8;
                        y6cVar2.b = i9;
                        y6cVar2.W = t6cVar2;
                        try {
                            y6cVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        cn.r(vubVar);
                        cn.g3(vubVar);
                        y6cVar2.S();
                        y6cVar2.v();
                        if (t6cVar3 != null) {
                            t6cVar3.invalidate();
                        }
                        npf npfVar = y6cVar2.D;
                        if (npfVar != null) {
                            npfVar.a(true);
                        }
                        y6cVar2.i = true;
                        y6cVar2.R = true;
                        y6cVar2.k = true;
                        y6cVar2.g = 0.0f;
                        y6cVar2.f = 0.0f;
                        y6cVar2.E();
                    }
                    y6cVar2.z = false;
                    y6cVar2.e = false;
                    return;
                }
                return;
            default:
                yt4 yt4Var = y6cVar.Y;
                if (yt4Var != null && !y6cVar.P) {
                    yt4Var.hide(Long.MAX_VALUE);
                    cn.h3(y6cVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
