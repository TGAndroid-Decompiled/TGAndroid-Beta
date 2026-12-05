package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class jtb implements Runnable {
    public final byte a;
    public final ytb b;

    public jtb(ytb ytbVar, byte b) {
        this.a = b;
        this.b = ytbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        ytb ytbVar = this.b;
        switch (b) {
            case 0:
                if (ytbVar.N && ytbVar.E != null) {
                    if (ytbVar.Z && ytbVar.W == null) {
                        l = pl.M(8.0f);
                    } else if (ytbVar.W != null) {
                        l = ytbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!ytbVar.Z && !ytbVar.j0) {
                        boolean z = ytbVar.O;
                        ttb ttbVar = ytbVar.W;
                        if (z) {
                            if (ttbVar.getBottom() - l < ytbVar.F.getMeasuredHeight() - ytbVar.n()) {
                                i = ytbVar.W.getBottom() - ytbVar.F.getMeasuredHeight();
                                o = ytbVar.n();
                                l = i + o;
                            }
                        } else if (ttbVar.getTop() + l > ytbVar.o()) {
                            i = -ytbVar.W.getTop();
                            o = ytbVar.o();
                            l = i + o;
                        }
                    }
                    td9 td9Var = ytbVar.E;
                    if (td9Var != null) {
                        if (!ytbVar.O) {
                            l = -l;
                        }
                        td9Var.scrollBy(0, l);
                    }
                    pl.e3(this);
                    return;
                }
                return;
            case 1:
                ytb ytbVar2 = this.b;
                icb icbVar = ytbVar2.m0;
                Rect rect = ytbVar2.B;
                sk2 sk2Var = ytbVar2.a0;
                ttb ttbVar2 = ytbVar2.X;
                if (ttbVar2 != null && ytbVar2.C != null) {
                    ttb ttbVar3 = ytbVar2.W;
                    CharSequence r = ytbVar2.r(ttbVar2, true);
                    td9 td9Var2 = ytbVar2.E;
                    if (td9Var2 != null) {
                        td9Var2.M0(false);
                    }
                    int i2 = ytbVar2.s;
                    int i3 = ytbVar2.t;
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
                    int j = ytbVar2.j(i2, i3, ytbVar2.c, ytbVar2.d, ttbVar2, true);
                    if (j >= r.length()) {
                        ytbVar2.h(j, sk2Var, true);
                        Layout layout = (Layout) sk2Var.d;
                        if (layout == null) {
                            ytbVar2.v = -1;
                            ytbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - ytbVar2.c;
                        if (f < ((Layout) sk2Var.d).getLineRight(lineCount) + pl.M(4.0f) && f > ((Layout) sk2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = ytbVar2.c;
                        int i9 = ytbVar2.d;
                        ytbVar2.e(false);
                        ytbVar2.C.setVisibility(0);
                        ytbVar2.K(ttbVar2, ttbVar3);
                        ytbVar2.u = j;
                        ytbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            rx3[] rx3VarArr = (rx3[]) spanned.getSpans(0, r.length(), rx3.class);
                            int length = rx3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    rx3 rx3Var = rx3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(rx3Var);
                                    int spanEnd = spanned.getSpanEnd(rx3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        ytbVar2.u = spanStart;
                                        ytbVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    pm[] pmVarArr = (pm[]) spanned.getSpans(0, r.length(), pm.class);
                                    int length2 = pmVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            pm pmVar = pmVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(pmVar);
                                            int spanEnd2 = spanned.getSpanEnd(pmVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                ytbVar2.u = spanStart2;
                                                ytbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (ytbVar2.u == ytbVar2.v) {
                            while (true) {
                                int i12 = ytbVar2.u;
                                if (i12 > 0 && ytb.x(r.charAt(i12 - 1))) {
                                    ytbVar2.u--;
                                }
                            }
                            while (ytbVar2.v < r.length() && ytb.x(r.charAt(ytbVar2.v))) {
                                ytbVar2.v++;
                            }
                        }
                        ytbVar2.a = i8;
                        ytbVar2.b = i9;
                        ytbVar2.W = ttbVar2;
                        try {
                            ytbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        pl.r(icbVar);
                        pl.e3(icbVar);
                        ytbVar2.S();
                        ytbVar2.v();
                        if (ttbVar3 != null) {
                            ttbVar3.invalidate();
                        }
                        o8f o8fVar = ytbVar2.D;
                        if (o8fVar != null) {
                            o8fVar.a(true);
                        }
                        ytbVar2.i = true;
                        ytbVar2.R = true;
                        ytbVar2.k = true;
                        ytbVar2.g = 0.0f;
                        ytbVar2.f = 0.0f;
                        ytbVar2.E();
                    }
                    ytbVar2.z = false;
                    ytbVar2.e = false;
                    return;
                }
                return;
            default:
                eo4 eo4Var = ytbVar.Y;
                if (eo4Var != null && !ytbVar.P) {
                    eo4Var.hide(Long.MAX_VALUE);
                    pl.f3(ytbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
