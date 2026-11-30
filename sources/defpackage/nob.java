package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class nob implements Runnable {
    public final byte a;
    public final cpb b;

    public nob(cpb cpbVar, byte b) {
        this.a = b;
        this.b = cpbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        cpb cpbVar = this.b;
        switch (b) {
            case 0:
                if (cpbVar.N && cpbVar.E != null) {
                    if (cpbVar.Z && cpbVar.W == null) {
                        l = gl.M(8.0f);
                    } else if (cpbVar.W != null) {
                        l = cpbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!cpbVar.Z && !cpbVar.j0) {
                        boolean z = cpbVar.O;
                        xob xobVar = cpbVar.W;
                        if (z) {
                            if (xobVar.getBottom() - l < cpbVar.F.getMeasuredHeight() - cpbVar.n()) {
                                i = cpbVar.W.getBottom() - cpbVar.F.getMeasuredHeight();
                                o = cpbVar.n();
                                l = i + o;
                            }
                        } else if (xobVar.getTop() + l > cpbVar.o()) {
                            i = -cpbVar.W.getTop();
                            o = cpbVar.o();
                            l = i + o;
                        }
                    }
                    l99 l99Var = cpbVar.E;
                    if (l99Var != null) {
                        if (!cpbVar.O) {
                            l = -l;
                        }
                        l99Var.scrollBy(0, l);
                    }
                    gl.d3(this);
                    return;
                }
                return;
            case 1:
                cpb cpbVar2 = this.b;
                ibb ibbVar = cpbVar2.m0;
                Rect rect = cpbVar2.B;
                lj2 lj2Var = cpbVar2.a0;
                xob xobVar2 = cpbVar2.X;
                if (xobVar2 != null && cpbVar2.C != null) {
                    xob xobVar3 = cpbVar2.W;
                    CharSequence r = cpbVar2.r(xobVar2, true);
                    l99 l99Var2 = cpbVar2.E;
                    if (l99Var2 != null) {
                        l99Var2.L0(false);
                    }
                    int i2 = cpbVar2.s;
                    int i3 = cpbVar2.t;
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
                    int j = cpbVar2.j(i2, i3, cpbVar2.c, cpbVar2.d, xobVar2, true);
                    if (j >= r.length()) {
                        cpbVar2.h(j, lj2Var, true);
                        Layout layout = (Layout) lj2Var.d;
                        if (layout == null) {
                            cpbVar2.v = -1;
                            cpbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - cpbVar2.c;
                        if (f < ((Layout) lj2Var.d).getLineRight(lineCount) + gl.M(4.0f) && f > ((Layout) lj2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = cpbVar2.c;
                        int i9 = cpbVar2.d;
                        cpbVar2.e(false);
                        cpbVar2.C.setVisibility(0);
                        cpbVar2.K(xobVar2, xobVar3);
                        cpbVar2.u = j;
                        cpbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            vv3[] vv3VarArr = (vv3[]) spanned.getSpans(0, r.length(), vv3.class);
                            int length = vv3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    vv3 vv3Var = vv3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(vv3Var);
                                    int spanEnd = spanned.getSpanEnd(vv3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        cpbVar2.u = spanStart;
                                        cpbVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    gm[] gmVarArr = (gm[]) spanned.getSpans(0, r.length(), gm.class);
                                    int length2 = gmVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            gm gmVar = gmVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(gmVar);
                                            int spanEnd2 = spanned.getSpanEnd(gmVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                cpbVar2.u = spanStart2;
                                                cpbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (cpbVar2.u == cpbVar2.v) {
                            while (true) {
                                int i12 = cpbVar2.u;
                                if (i12 > 0 && cpb.x(r.charAt(i12 - 1))) {
                                    cpbVar2.u--;
                                }
                            }
                            while (cpbVar2.v < r.length() && cpb.x(r.charAt(cpbVar2.v))) {
                                cpbVar2.v++;
                            }
                        }
                        cpbVar2.a = i8;
                        cpbVar2.b = i9;
                        cpbVar2.W = xobVar2;
                        try {
                            cpbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        gl.r(ibbVar);
                        gl.d3(ibbVar);
                        cpbVar2.S();
                        cpbVar2.v();
                        if (xobVar3 != null) {
                            xobVar3.invalidate();
                        }
                        z2f z2fVar = cpbVar2.D;
                        if (z2fVar != null) {
                            z2fVar.a(true);
                        }
                        cpbVar2.i = true;
                        cpbVar2.R = true;
                        cpbVar2.k = true;
                        cpbVar2.g = 0.0f;
                        cpbVar2.f = 0.0f;
                        cpbVar2.E();
                    }
                    cpbVar2.z = false;
                    cpbVar2.e = false;
                    return;
                }
                return;
            default:
                yl4 yl4Var = cpbVar.Y;
                if (yl4Var != null && !cpbVar.P) {
                    yl4Var.hide(Long.MAX_VALUE);
                    gl.e3(cpbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
