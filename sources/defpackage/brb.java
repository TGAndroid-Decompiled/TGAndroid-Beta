package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class brb implements Runnable {
    public final byte a;
    public final qrb b;

    public brb(qrb qrbVar, byte b) {
        this.a = b;
        this.b = qrbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        qrb qrbVar = this.b;
        switch (b) {
            case 0:
                if (qrbVar.N && qrbVar.E != null) {
                    if (qrbVar.Z && qrbVar.W == null) {
                        l = gl.M(8.0f);
                    } else if (qrbVar.W != null) {
                        l = qrbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!qrbVar.Z && !qrbVar.j0) {
                        boolean z = qrbVar.O;
                        lrb lrbVar = qrbVar.W;
                        if (z) {
                            if (lrbVar.getBottom() - l < qrbVar.F.getMeasuredHeight() - qrbVar.n()) {
                                i = qrbVar.W.getBottom() - qrbVar.F.getMeasuredHeight();
                                o = qrbVar.n();
                                l = i + o;
                            }
                        } else if (lrbVar.getTop() + l > qrbVar.o()) {
                            i = -qrbVar.W.getTop();
                            o = qrbVar.o();
                            l = i + o;
                        }
                    }
                    tb9 tb9Var = qrbVar.E;
                    if (tb9Var != null) {
                        if (!qrbVar.O) {
                            l = -l;
                        }
                        tb9Var.scrollBy(0, l);
                    }
                    gl.d3(this);
                    return;
                }
                return;
            case 1:
                qrb qrbVar2 = this.b;
                ubb ubbVar = qrbVar2.m0;
                Rect rect = qrbVar2.B;
                fk2 fk2Var = qrbVar2.a0;
                lrb lrbVar2 = qrbVar2.X;
                if (lrbVar2 != null && qrbVar2.C != null) {
                    lrb lrbVar3 = qrbVar2.W;
                    CharSequence r = qrbVar2.r(lrbVar2, true);
                    tb9 tb9Var2 = qrbVar2.E;
                    if (tb9Var2 != null) {
                        tb9Var2.M0(false);
                    }
                    int i2 = qrbVar2.s;
                    int i3 = qrbVar2.t;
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
                    int j = qrbVar2.j(i2, i3, qrbVar2.c, qrbVar2.d, lrbVar2, true);
                    if (j >= r.length()) {
                        qrbVar2.h(j, fk2Var, true);
                        Layout layout = (Layout) fk2Var.d;
                        if (layout == null) {
                            qrbVar2.v = -1;
                            qrbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - qrbVar2.c;
                        if (f < ((Layout) fk2Var.d).getLineRight(lineCount) + gl.M(4.0f) && f > ((Layout) fk2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = qrbVar2.c;
                        int i9 = qrbVar2.d;
                        qrbVar2.e(false);
                        qrbVar2.C.setVisibility(0);
                        qrbVar2.K(lrbVar2, lrbVar3);
                        qrbVar2.u = j;
                        qrbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            ww3[] ww3VarArr = (ww3[]) spanned.getSpans(0, r.length(), ww3.class);
                            int length = ww3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    ww3 ww3Var = ww3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(ww3Var);
                                    int spanEnd = spanned.getSpanEnd(ww3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        qrbVar2.u = spanStart;
                                        qrbVar2.v = spanEnd;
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
                                                qrbVar2.u = spanStart2;
                                                qrbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (qrbVar2.u == qrbVar2.v) {
                            while (true) {
                                int i12 = qrbVar2.u;
                                if (i12 > 0 && qrb.x(r.charAt(i12 - 1))) {
                                    qrbVar2.u--;
                                }
                            }
                            while (qrbVar2.v < r.length() && qrb.x(r.charAt(qrbVar2.v))) {
                                qrbVar2.v++;
                            }
                        }
                        qrbVar2.a = i8;
                        qrbVar2.b = i9;
                        qrbVar2.W = lrbVar2;
                        try {
                            qrbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        gl.r(ubbVar);
                        gl.d3(ubbVar);
                        qrbVar2.S();
                        qrbVar2.v();
                        if (lrbVar3 != null) {
                            lrbVar3.invalidate();
                        }
                        v5f v5fVar = qrbVar2.D;
                        if (v5fVar != null) {
                            v5fVar.a(true);
                        }
                        qrbVar2.i = true;
                        qrbVar2.R = true;
                        qrbVar2.k = true;
                        qrbVar2.g = 0.0f;
                        qrbVar2.f = 0.0f;
                        qrbVar2.E();
                    }
                    qrbVar2.z = false;
                    qrbVar2.e = false;
                    return;
                }
                return;
            default:
                bn4 bn4Var = qrbVar.Y;
                if (bn4Var != null && !qrbVar.P) {
                    bn4Var.hide(Long.MAX_VALUE);
                    gl.e3(qrbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
