package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class h4c implements Runnable {
    public final byte a;
    public final w4c b;

    public h4c(w4c w4cVar, byte b) {
        this.a = b;
        this.b = w4cVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        w4c w4cVar = this.b;
        switch (b) {
            case 0:
                if (w4cVar.N && w4cVar.E != null) {
                    if (w4cVar.Z && w4cVar.W == null) {
                        l = cm.M(8.0f);
                    } else if (w4cVar.W != null) {
                        l = w4cVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!w4cVar.Z && !w4cVar.j0) {
                        boolean z = w4cVar.O;
                        r4c r4cVar = w4cVar.W;
                        if (z) {
                            if (r4cVar.getBottom() - l < w4cVar.F.getMeasuredHeight() - w4cVar.n()) {
                                i = w4cVar.W.getBottom() - w4cVar.F.getMeasuredHeight();
                                o = w4cVar.n();
                                l = i + o;
                            }
                        } else if (r4cVar.getTop() + l > w4cVar.o()) {
                            i = -w4cVar.W.getTop();
                            o = w4cVar.o();
                            l = i + o;
                        }
                    }
                    bn9 bn9Var = w4cVar.E;
                    if (bn9Var != null) {
                        if (!w4cVar.O) {
                            l = -l;
                        }
                        bn9Var.scrollBy(0, l);
                    }
                    cm.f3(this);
                    return;
                }
                return;
            case 1:
                w4c w4cVar2 = this.b;
                stb stbVar = w4cVar2.m0;
                Rect rect = w4cVar2.B;
                qm2 qm2Var = w4cVar2.a0;
                r4c r4cVar2 = w4cVar2.X;
                if (r4cVar2 != null && w4cVar2.C != null) {
                    r4c r4cVar3 = w4cVar2.W;
                    CharSequence r = w4cVar2.r(r4cVar2, true);
                    bn9 bn9Var2 = w4cVar2.E;
                    if (bn9Var2 != null) {
                        bn9Var2.O0(false);
                    }
                    int i2 = w4cVar2.s;
                    int i3 = w4cVar2.t;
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
                    int j = w4cVar2.j(i2, i3, w4cVar2.c, w4cVar2.d, r4cVar2, true);
                    if (j >= r.length()) {
                        w4cVar2.h(j, qm2Var, true);
                        Layout layout = (Layout) qm2Var.d;
                        if (layout == null) {
                            w4cVar2.v = -1;
                            w4cVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - w4cVar2.c;
                        if (f < ((Layout) qm2Var.d).getLineRight(lineCount) + cm.M(4.0f) && f > ((Layout) qm2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = w4cVar2.c;
                        int i9 = w4cVar2.d;
                        w4cVar2.e(false);
                        w4cVar2.C.setVisibility(0);
                        w4cVar2.K(r4cVar2, r4cVar3);
                        w4cVar2.u = j;
                        w4cVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            j14[] j14VarArr = (j14[]) spanned.getSpans(0, r.length(), j14.class);
                            int length = j14VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    j14 j14Var = j14VarArr[i10];
                                    int spanStart = spanned.getSpanStart(j14Var);
                                    int spanEnd = spanned.getSpanEnd(j14Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        w4cVar2.u = spanStart;
                                        w4cVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    cn[] cnVarArr = (cn[]) spanned.getSpans(0, r.length(), cn.class);
                                    int length2 = cnVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            cn cnVar = cnVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(cnVar);
                                            int spanEnd2 = spanned.getSpanEnd(cnVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                w4cVar2.u = spanStart2;
                                                w4cVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (w4cVar2.u == w4cVar2.v) {
                            while (true) {
                                int i12 = w4cVar2.u;
                                if (i12 > 0 && w4c.x(r.charAt(i12 - 1))) {
                                    w4cVar2.u--;
                                }
                            }
                            while (w4cVar2.v < r.length() && w4c.x(r.charAt(w4cVar2.v))) {
                                w4cVar2.v++;
                            }
                        }
                        w4cVar2.a = i8;
                        w4cVar2.b = i9;
                        w4cVar2.W = r4cVar2;
                        try {
                            w4cVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        cm.r(stbVar);
                        cm.f3(stbVar);
                        w4cVar2.S();
                        w4cVar2.v();
                        if (r4cVar3 != null) {
                            r4cVar3.invalidate();
                        }
                        anf anfVar = w4cVar2.D;
                        if (anfVar != null) {
                            anfVar.a(true);
                        }
                        w4cVar2.i = true;
                        w4cVar2.R = true;
                        w4cVar2.k = true;
                        w4cVar2.g = 0.0f;
                        w4cVar2.f = 0.0f;
                        w4cVar2.E();
                    }
                    w4cVar2.z = false;
                    w4cVar2.e = false;
                    return;
                }
                return;
            default:
                ss4 ss4Var = w4cVar.Y;
                if (ss4Var != null && !w4cVar.P) {
                    ss4Var.hide(Long.MAX_VALUE);
                    cm.g3(w4cVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
