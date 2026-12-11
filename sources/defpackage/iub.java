package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class iub implements Runnable {
    public final byte a;
    public final xub b;

    public iub(xub xubVar, byte b) {
        this.a = b;
        this.b = xubVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        xub xubVar = this.b;
        switch (b) {
            case 0:
                if (xubVar.N && xubVar.E != null) {
                    if (xubVar.Z && xubVar.W == null) {
                        l = am.M(8.0f);
                    } else if (xubVar.W != null) {
                        l = xubVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!xubVar.Z && !xubVar.j0) {
                        boolean z = xubVar.O;
                        sub subVar = xubVar.W;
                        if (z) {
                            if (subVar.getBottom() - l < xubVar.F.getMeasuredHeight() - xubVar.n()) {
                                i = xubVar.W.getBottom() - xubVar.F.getMeasuredHeight();
                                o = xubVar.n();
                                l = i + o;
                            }
                        } else if (subVar.getTop() + l > xubVar.o()) {
                            i = -xubVar.W.getTop();
                            o = xubVar.o();
                            l = i + o;
                        }
                    }
                    ye9 ye9Var = xubVar.E;
                    if (ye9Var != null) {
                        if (!xubVar.O) {
                            l = -l;
                        }
                        ye9Var.scrollBy(0, l);
                    }
                    am.f3(this);
                    return;
                }
                return;
            case 1:
                xub xubVar2 = this.b;
                hub hubVar = xubVar2.m0;
                Rect rect = xubVar2.B;
                bl2 bl2Var = xubVar2.a0;
                sub subVar2 = xubVar2.X;
                if (subVar2 != null && xubVar2.C != null) {
                    sub subVar3 = xubVar2.W;
                    CharSequence r = xubVar2.r(subVar2, true);
                    ye9 ye9Var2 = xubVar2.E;
                    if (ye9Var2 != null) {
                        ye9Var2.N0(false);
                    }
                    int i2 = xubVar2.s;
                    int i3 = xubVar2.t;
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
                    int j = xubVar2.j(i2, i3, xubVar2.c, xubVar2.d, subVar2, true);
                    if (j >= r.length()) {
                        xubVar2.h(j, bl2Var, true);
                        Layout layout = (Layout) bl2Var.d;
                        if (layout == null) {
                            xubVar2.v = -1;
                            xubVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - xubVar2.c;
                        if (f < ((Layout) bl2Var.d).getLineRight(lineCount) + am.M(4.0f) && f > ((Layout) bl2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = xubVar2.c;
                        int i9 = xubVar2.d;
                        xubVar2.e(false);
                        xubVar2.C.setVisibility(0);
                        xubVar2.K(subVar2, subVar3);
                        xubVar2.u = j;
                        xubVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            xx3[] xx3VarArr = (xx3[]) spanned.getSpans(0, r.length(), xx3.class);
                            int length = xx3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    xx3 xx3Var = xx3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(xx3Var);
                                    int spanEnd = spanned.getSpanEnd(xx3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        xubVar2.u = spanStart;
                                        xubVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    an[] anVarArr = (an[]) spanned.getSpans(0, r.length(), an.class);
                                    int length2 = anVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            an anVar = anVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(anVar);
                                            int spanEnd2 = spanned.getSpanEnd(anVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                xubVar2.u = spanStart2;
                                                xubVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (xubVar2.u == xubVar2.v) {
                            while (true) {
                                int i12 = xubVar2.u;
                                if (i12 > 0 && xub.x(r.charAt(i12 - 1))) {
                                    xubVar2.u--;
                                }
                            }
                            while (xubVar2.v < r.length() && xub.x(r.charAt(xubVar2.v))) {
                                xubVar2.v++;
                            }
                        }
                        xubVar2.a = i8;
                        xubVar2.b = i9;
                        xubVar2.W = subVar2;
                        try {
                            xubVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        am.r(hubVar);
                        am.f3(hubVar);
                        xubVar2.S();
                        xubVar2.v();
                        if (subVar3 != null) {
                            subVar3.invalidate();
                        }
                        h9f h9fVar = xubVar2.D;
                        if (h9fVar != null) {
                            h9fVar.a(true);
                        }
                        xubVar2.i = true;
                        xubVar2.R = true;
                        xubVar2.k = true;
                        xubVar2.g = 0.0f;
                        xubVar2.f = 0.0f;
                        xubVar2.E();
                    }
                    xubVar2.z = false;
                    xubVar2.e = false;
                    return;
                }
                return;
            default:
                jo4 jo4Var = xubVar.Y;
                if (jo4Var != null && !xubVar.P) {
                    jo4Var.hide(Long.MAX_VALUE);
                    am.g3(xubVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
