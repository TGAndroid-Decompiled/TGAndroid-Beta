package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class vrb implements Runnable {
    public final byte a;
    public final ksb b;

    public vrb(ksb ksbVar, byte b) {
        this.a = b;
        this.b = ksbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        ksb ksbVar = this.b;
        switch (b) {
            case 0:
                if (ksbVar.N && ksbVar.E != null) {
                    if (ksbVar.Z && ksbVar.W == null) {
                        l = ol.M(8.0f);
                    } else if (ksbVar.W != null) {
                        l = ksbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!ksbVar.Z && !ksbVar.j0) {
                        boolean z = ksbVar.O;
                        fsb fsbVar = ksbVar.W;
                        if (z) {
                            if (fsbVar.getBottom() - l < ksbVar.F.getMeasuredHeight() - ksbVar.n()) {
                                i = ksbVar.W.getBottom() - ksbVar.F.getMeasuredHeight();
                                o = ksbVar.n();
                                l = i + o;
                            }
                        } else if (fsbVar.getTop() + l > ksbVar.o()) {
                            i = -ksbVar.W.getTop();
                            o = ksbVar.o();
                            l = i + o;
                        }
                    }
                    lc9 lc9Var = ksbVar.E;
                    if (lc9Var != null) {
                        if (!ksbVar.O) {
                            l = -l;
                        }
                        lc9Var.scrollBy(0, l);
                    }
                    ol.d3(this);
                    return;
                }
                return;
            case 1:
                ksb ksbVar2 = this.b;
                ncb ncbVar = ksbVar2.m0;
                Rect rect = ksbVar2.B;
                sk2 sk2Var = ksbVar2.a0;
                fsb fsbVar2 = ksbVar2.X;
                if (fsbVar2 != null && ksbVar2.C != null) {
                    fsb fsbVar3 = ksbVar2.W;
                    CharSequence r = ksbVar2.r(fsbVar2, true);
                    lc9 lc9Var2 = ksbVar2.E;
                    if (lc9Var2 != null) {
                        lc9Var2.M0(false);
                    }
                    int i2 = ksbVar2.s;
                    int i3 = ksbVar2.t;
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
                    int j = ksbVar2.j(i2, i3, ksbVar2.c, ksbVar2.d, fsbVar2, true);
                    if (j >= r.length()) {
                        ksbVar2.h(j, sk2Var, true);
                        Layout layout = (Layout) sk2Var.d;
                        if (layout == null) {
                            ksbVar2.v = -1;
                            ksbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - ksbVar2.c;
                        if (f < ((Layout) sk2Var.d).getLineRight(lineCount) + ol.M(4.0f) && f > ((Layout) sk2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = ksbVar2.c;
                        int i9 = ksbVar2.d;
                        ksbVar2.e(false);
                        ksbVar2.C.setVisibility(0);
                        ksbVar2.K(fsbVar2, fsbVar3);
                        ksbVar2.u = j;
                        ksbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            px3[] px3VarArr = (px3[]) spanned.getSpans(0, r.length(), px3.class);
                            int length = px3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    px3 px3Var = px3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(px3Var);
                                    int spanEnd = spanned.getSpanEnd(px3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        ksbVar2.u = spanStart;
                                        ksbVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    om[] omVarArr = (om[]) spanned.getSpans(0, r.length(), om.class);
                                    int length2 = omVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            om omVar = omVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(omVar);
                                            int spanEnd2 = spanned.getSpanEnd(omVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                ksbVar2.u = spanStart2;
                                                ksbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (ksbVar2.u == ksbVar2.v) {
                            while (true) {
                                int i12 = ksbVar2.u;
                                if (i12 > 0 && ksb.x(r.charAt(i12 - 1))) {
                                    ksbVar2.u--;
                                }
                            }
                            while (ksbVar2.v < r.length() && ksb.x(r.charAt(ksbVar2.v))) {
                                ksbVar2.v++;
                            }
                        }
                        ksbVar2.a = i8;
                        ksbVar2.b = i9;
                        ksbVar2.W = fsbVar2;
                        try {
                            ksbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        ol.r(ncbVar);
                        ol.d3(ncbVar);
                        ksbVar2.S();
                        ksbVar2.v();
                        if (fsbVar3 != null) {
                            fsbVar3.invalidate();
                        }
                        u6f u6fVar = ksbVar2.D;
                        if (u6fVar != null) {
                            u6fVar.a(true);
                        }
                        ksbVar2.i = true;
                        ksbVar2.R = true;
                        ksbVar2.k = true;
                        ksbVar2.g = 0.0f;
                        ksbVar2.f = 0.0f;
                        ksbVar2.E();
                    }
                    ksbVar2.z = false;
                    ksbVar2.e = false;
                    return;
                }
                return;
            default:
                tn4 tn4Var = ksbVar.Y;
                if (tn4Var != null && !ksbVar.P) {
                    tn4Var.hide(Long.MAX_VALUE);
                    ol.e3(ksbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
