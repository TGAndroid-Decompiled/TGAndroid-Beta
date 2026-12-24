package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class nyb implements Runnable {
    public final byte a;
    public final czb b;

    public nyb(czb czbVar, byte b) {
        this.a = b;
        this.b = czbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        czb czbVar = this.b;
        switch (b) {
            case 0:
                if (czbVar.N && czbVar.E != null) {
                    if (czbVar.Z && czbVar.W == null) {
                        l = bm.M(8.0f);
                    } else if (czbVar.W != null) {
                        l = czbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!czbVar.Z && !czbVar.j0) {
                        boolean z = czbVar.O;
                        xyb xybVar = czbVar.W;
                        if (z) {
                            if (xybVar.getBottom() - l < czbVar.F.getMeasuredHeight() - czbVar.n()) {
                                i = czbVar.W.getBottom() - czbVar.F.getMeasuredHeight();
                                o = czbVar.n();
                                l = i + o;
                            }
                        } else if (xybVar.getTop() + l > czbVar.o()) {
                            i = -czbVar.W.getTop();
                            o = czbVar.o();
                            l = i + o;
                        }
                    }
                    bi9 bi9Var = czbVar.E;
                    if (bi9Var != null) {
                        if (!czbVar.O) {
                            l = -l;
                        }
                        bi9Var.scrollBy(0, l);
                    }
                    bm.g3(this);
                    return;
                }
                return;
            case 1:
                czb czbVar2 = this.b;
                eyb eybVar = czbVar2.m0;
                Rect rect = czbVar2.B;
                nl2 nl2Var = czbVar2.a0;
                xyb xybVar2 = czbVar2.X;
                if (xybVar2 != null && czbVar2.C != null) {
                    xyb xybVar3 = czbVar2.W;
                    CharSequence r = czbVar2.r(xybVar2, true);
                    bi9 bi9Var2 = czbVar2.E;
                    if (bi9Var2 != null) {
                        bi9Var2.P0(false);
                    }
                    int i2 = czbVar2.s;
                    int i3 = czbVar2.t;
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
                    int j = czbVar2.j(i2, i3, czbVar2.c, czbVar2.d, xybVar2, true);
                    if (j >= r.length()) {
                        czbVar2.h(j, nl2Var, true);
                        Layout layout = (Layout) nl2Var.d;
                        if (layout == null) {
                            czbVar2.v = -1;
                            czbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - czbVar2.c;
                        if (f < ((Layout) nl2Var.d).getLineRight(lineCount) + bm.M(4.0f) && f > ((Layout) nl2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = czbVar2.c;
                        int i9 = czbVar2.d;
                        czbVar2.e(false);
                        czbVar2.C.setVisibility(0);
                        czbVar2.K(xybVar2, xybVar3);
                        czbVar2.u = j;
                        czbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            py3[] py3VarArr = (py3[]) spanned.getSpans(0, r.length(), py3.class);
                            int length = py3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    py3 py3Var = py3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(py3Var);
                                    int spanEnd = spanned.getSpanEnd(py3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        czbVar2.u = spanStart;
                                        czbVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    bn[] bnVarArr = (bn[]) spanned.getSpans(0, r.length(), bn.class);
                                    int length2 = bnVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            bn bnVar = bnVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(bnVar);
                                            int spanEnd2 = spanned.getSpanEnd(bnVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                czbVar2.u = spanStart2;
                                                czbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (czbVar2.u == czbVar2.v) {
                            while (true) {
                                int i12 = czbVar2.u;
                                if (i12 > 0 && czb.x(r.charAt(i12 - 1))) {
                                    czbVar2.u--;
                                }
                            }
                            while (czbVar2.v < r.length() && czb.x(r.charAt(czbVar2.v))) {
                                czbVar2.v++;
                            }
                        }
                        czbVar2.a = i8;
                        czbVar2.b = i9;
                        czbVar2.W = xybVar2;
                        try {
                            czbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        bm.r(eybVar);
                        bm.g3(eybVar);
                        czbVar2.S();
                        czbVar2.v();
                        if (xybVar3 != null) {
                            xybVar3.invalidate();
                        }
                        tef tefVar = czbVar2.D;
                        if (tefVar != null) {
                            tefVar.a(true);
                        }
                        czbVar2.i = true;
                        czbVar2.R = true;
                        czbVar2.k = true;
                        czbVar2.g = 0.0f;
                        czbVar2.f = 0.0f;
                        czbVar2.E();
                    }
                    czbVar2.z = false;
                    czbVar2.e = false;
                    return;
                }
                return;
            default:
                yo4 yo4Var = czbVar.Y;
                if (yo4Var != null && !czbVar.P) {
                    yo4Var.hide(Long.MAX_VALUE);
                    bm.h3(czbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
