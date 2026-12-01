package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class drb implements Runnable {
    public final byte a;
    public final srb b;

    public drb(srb srbVar, byte b) {
        this.a = b;
        this.b = srbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        srb srbVar = this.b;
        switch (b) {
            case 0:
                if (srbVar.N && srbVar.E != null) {
                    if (srbVar.Z && srbVar.W == null) {
                        l = gl.M(8.0f);
                    } else if (srbVar.W != null) {
                        l = srbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!srbVar.Z && !srbVar.j0) {
                        boolean z = srbVar.O;
                        nrb nrbVar = srbVar.W;
                        if (z) {
                            if (nrbVar.getBottom() - l < srbVar.F.getMeasuredHeight() - srbVar.n()) {
                                i = srbVar.W.getBottom() - srbVar.F.getMeasuredHeight();
                                o = srbVar.n();
                                l = i + o;
                            }
                        } else if (nrbVar.getTop() + l > srbVar.o()) {
                            i = -srbVar.W.getTop();
                            o = srbVar.o();
                            l = i + o;
                        }
                    }
                    ub9 ub9Var = srbVar.E;
                    if (ub9Var != null) {
                        if (!srbVar.O) {
                            l = -l;
                        }
                        ub9Var.scrollBy(0, l);
                    }
                    gl.d3(this);
                    return;
                }
                return;
            case 1:
                srb srbVar2 = this.b;
                pbb pbbVar = srbVar2.m0;
                Rect rect = srbVar2.B;
                fk2 fk2Var = srbVar2.a0;
                nrb nrbVar2 = srbVar2.X;
                if (nrbVar2 != null && srbVar2.C != null) {
                    nrb nrbVar3 = srbVar2.W;
                    CharSequence r = srbVar2.r(nrbVar2, true);
                    ub9 ub9Var2 = srbVar2.E;
                    if (ub9Var2 != null) {
                        ub9Var2.M0(false);
                    }
                    int i2 = srbVar2.s;
                    int i3 = srbVar2.t;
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
                    int j = srbVar2.j(i2, i3, srbVar2.c, srbVar2.d, nrbVar2, true);
                    if (j >= r.length()) {
                        srbVar2.h(j, fk2Var, true);
                        Layout layout = (Layout) fk2Var.d;
                        if (layout == null) {
                            srbVar2.v = -1;
                            srbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - srbVar2.c;
                        if (f < ((Layout) fk2Var.d).getLineRight(lineCount) + gl.M(4.0f) && f > ((Layout) fk2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = srbVar2.c;
                        int i9 = srbVar2.d;
                        srbVar2.e(false);
                        srbVar2.C.setVisibility(0);
                        srbVar2.K(nrbVar2, nrbVar3);
                        srbVar2.u = j;
                        srbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            vw3[] vw3VarArr = (vw3[]) spanned.getSpans(0, r.length(), vw3.class);
                            int length = vw3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    vw3 vw3Var = vw3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(vw3Var);
                                    int spanEnd = spanned.getSpanEnd(vw3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        srbVar2.u = spanStart;
                                        srbVar2.v = spanEnd;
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
                                                srbVar2.u = spanStart2;
                                                srbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (srbVar2.u == srbVar2.v) {
                            while (true) {
                                int i12 = srbVar2.u;
                                if (i12 > 0 && srb.x(r.charAt(i12 - 1))) {
                                    srbVar2.u--;
                                }
                            }
                            while (srbVar2.v < r.length() && srb.x(r.charAt(srbVar2.v))) {
                                srbVar2.v++;
                            }
                        }
                        srbVar2.a = i8;
                        srbVar2.b = i9;
                        srbVar2.W = nrbVar2;
                        try {
                            srbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        gl.r(pbbVar);
                        gl.d3(pbbVar);
                        srbVar2.S();
                        srbVar2.v();
                        if (nrbVar3 != null) {
                            nrbVar3.invalidate();
                        }
                        w5f w5fVar = srbVar2.D;
                        if (w5fVar != null) {
                            w5fVar.a(true);
                        }
                        srbVar2.i = true;
                        srbVar2.R = true;
                        srbVar2.k = true;
                        srbVar2.g = 0.0f;
                        srbVar2.f = 0.0f;
                        srbVar2.E();
                    }
                    srbVar2.z = false;
                    srbVar2.e = false;
                    return;
                }
                return;
            default:
                an4 an4Var = srbVar.Y;
                if (an4Var != null && !srbVar.P) {
                    an4Var.hide(Long.MAX_VALUE);
                    gl.e3(srbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
