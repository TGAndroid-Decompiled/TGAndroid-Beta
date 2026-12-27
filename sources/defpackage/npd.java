package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class npd implements Runnable {
    public final byte a;
    public final cqd b;

    public npd(cqd cqdVar, byte b) {
        this.a = b;
        this.b = cqdVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        cqd cqdVar = this.b;
        switch (b) {
            case 0:
                if (cqdVar.N && cqdVar.E != null) {
                    if (cqdVar.Z && cqdVar.W == null) {
                        l = an.M(8.0f);
                    } else if (cqdVar.W != null) {
                        l = cqdVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!cqdVar.Z && !cqdVar.j0) {
                        boolean z = cqdVar.O;
                        xpd xpdVar = cqdVar.W;
                        if (z) {
                            if (xpdVar.getBottom() - l < cqdVar.F.getMeasuredHeight() - cqdVar.n()) {
                                i = cqdVar.W.getBottom() - cqdVar.F.getMeasuredHeight();
                                o = cqdVar.n();
                                l = i + o;
                            }
                        } else if (xpdVar.getTop() + l > cqdVar.o()) {
                            i = -cqdVar.W.getTop();
                            o = cqdVar.o();
                            l = i + o;
                        }
                    }
                    oo9 oo9Var = cqdVar.E;
                    if (oo9Var != null) {
                        if (!cqdVar.O) {
                            l = -l;
                        }
                        oo9Var.scrollBy(0, l);
                    }
                    an.h3(this);
                    return;
                }
                return;
            case 1:
                cqd cqdVar2 = this.b;
                oub oubVar = cqdVar2.m0;
                Rect rect = cqdVar2.B;
                ln2 ln2Var = cqdVar2.a0;
                xpd xpdVar2 = cqdVar2.X;
                if (xpdVar2 != null && cqdVar2.C != null) {
                    xpd xpdVar3 = cqdVar2.W;
                    CharSequence r = cqdVar2.r(xpdVar2, true);
                    oo9 oo9Var2 = cqdVar2.E;
                    if (oo9Var2 != null) {
                        oo9Var2.P0(false);
                    }
                    int i2 = cqdVar2.s;
                    int i3 = cqdVar2.t;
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
                    int j = cqdVar2.j(i2, i3, cqdVar2.c, cqdVar2.d, xpdVar2, true);
                    if (j >= r.length()) {
                        cqdVar2.h(j, ln2Var, true);
                        Layout layout = (Layout) ln2Var.d;
                        if (layout == null) {
                            cqdVar2.v = -1;
                            cqdVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - cqdVar2.c;
                        if (f < ((Layout) ln2Var.d).getLineRight(lineCount) + an.M(4.0f) && f > ((Layout) ln2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = cqdVar2.c;
                        int i9 = cqdVar2.d;
                        cqdVar2.e(false);
                        cqdVar2.C.setVisibility(0);
                        cqdVar2.K(xpdVar2, xpdVar3);
                        cqdVar2.u = j;
                        cqdVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            m24[] m24VarArr = (m24[]) spanned.getSpans(0, r.length(), m24.class);
                            int length = m24VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    m24 m24Var = m24VarArr[i10];
                                    int spanStart = spanned.getSpanStart(m24Var);
                                    int spanEnd = spanned.getSpanEnd(m24Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        cqdVar2.u = spanStart;
                                        cqdVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    ao[] aoVarArr = (ao[]) spanned.getSpans(0, r.length(), ao.class);
                                    int length2 = aoVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            ao aoVar = aoVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(aoVar);
                                            int spanEnd2 = spanned.getSpanEnd(aoVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                cqdVar2.u = spanStart2;
                                                cqdVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (cqdVar2.u == cqdVar2.v) {
                            while (true) {
                                int i12 = cqdVar2.u;
                                if (i12 > 0 && cqd.x(r.charAt(i12 - 1))) {
                                    cqdVar2.u--;
                                }
                            }
                            while (cqdVar2.v < r.length() && cqd.x(r.charAt(cqdVar2.v))) {
                                cqdVar2.v++;
                            }
                        }
                        cqdVar2.a = i8;
                        cqdVar2.b = i9;
                        cqdVar2.W = xpdVar2;
                        try {
                            cqdVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        an.r(oubVar);
                        an.h3(oubVar);
                        cqdVar2.S();
                        cqdVar2.v();
                        if (xpdVar3 != null) {
                            xpdVar3.invalidate();
                        }
                        f9h f9hVar = cqdVar2.D;
                        if (f9hVar != null) {
                            f9hVar.a(true);
                        }
                        cqdVar2.i = true;
                        cqdVar2.R = true;
                        cqdVar2.k = true;
                        cqdVar2.g = 0.0f;
                        cqdVar2.f = 0.0f;
                        cqdVar2.E();
                    }
                    cqdVar2.z = false;
                    cqdVar2.e = false;
                    return;
                }
                return;
            default:
                rt4 rt4Var = cqdVar.Y;
                if (rt4Var != null && !cqdVar.P) {
                    rt4Var.hide(Long.MAX_VALUE);
                    an.i3(cqdVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
