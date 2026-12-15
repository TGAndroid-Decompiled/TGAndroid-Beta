package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class gwb implements Runnable {
    public final byte a;
    public final vwb b;

    public gwb(vwb vwbVar, byte b) {
        this.a = b;
        this.b = vwbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        vwb vwbVar = this.b;
        switch (b) {
            case 0:
                if (vwbVar.N && vwbVar.E != null) {
                    if (vwbVar.Z && vwbVar.W == null) {
                        l = bm.M(8.0f);
                    } else if (vwbVar.W != null) {
                        l = vwbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!vwbVar.Z && !vwbVar.j0) {
                        boolean z = vwbVar.O;
                        qwb qwbVar = vwbVar.W;
                        if (z) {
                            if (qwbVar.getBottom() - l < vwbVar.F.getMeasuredHeight() - vwbVar.n()) {
                                i = vwbVar.W.getBottom() - vwbVar.F.getMeasuredHeight();
                                o = vwbVar.n();
                                l = i + o;
                            }
                        } else if (qwbVar.getTop() + l > vwbVar.o()) {
                            i = -vwbVar.W.getTop();
                            o = vwbVar.o();
                            l = i + o;
                        }
                    }
                    gg9 gg9Var = vwbVar.E;
                    if (gg9Var != null) {
                        if (!vwbVar.O) {
                            l = -l;
                        }
                        gg9Var.scrollBy(0, l);
                    }
                    bm.f3(this);
                    return;
                }
                return;
            case 1:
                vwb vwbVar2 = this.b;
                wrb wrbVar = vwbVar2.m0;
                Rect rect = vwbVar2.B;
                nl2 nl2Var = vwbVar2.a0;
                qwb qwbVar2 = vwbVar2.X;
                if (qwbVar2 != null && vwbVar2.C != null) {
                    qwb qwbVar3 = vwbVar2.W;
                    CharSequence r = vwbVar2.r(qwbVar2, true);
                    gg9 gg9Var2 = vwbVar2.E;
                    if (gg9Var2 != null) {
                        gg9Var2.O0(false);
                    }
                    int i2 = vwbVar2.s;
                    int i3 = vwbVar2.t;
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
                    int j = vwbVar2.j(i2, i3, vwbVar2.c, vwbVar2.d, qwbVar2, true);
                    if (j >= r.length()) {
                        vwbVar2.h(j, nl2Var, true);
                        Layout layout = (Layout) nl2Var.d;
                        if (layout == null) {
                            vwbVar2.v = -1;
                            vwbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - vwbVar2.c;
                        if (f < ((Layout) nl2Var.d).getLineRight(lineCount) + bm.M(4.0f) && f > ((Layout) nl2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = vwbVar2.c;
                        int i9 = vwbVar2.d;
                        vwbVar2.e(false);
                        vwbVar2.C.setVisibility(0);
                        vwbVar2.K(qwbVar2, qwbVar3);
                        vwbVar2.u = j;
                        vwbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            oy3[] oy3VarArr = (oy3[]) spanned.getSpans(0, r.length(), oy3.class);
                            int length = oy3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    oy3 oy3Var = oy3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(oy3Var);
                                    int spanEnd = spanned.getSpanEnd(oy3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        vwbVar2.u = spanStart;
                                        vwbVar2.v = spanEnd;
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
                                                vwbVar2.u = spanStart2;
                                                vwbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (vwbVar2.u == vwbVar2.v) {
                            while (true) {
                                int i12 = vwbVar2.u;
                                if (i12 > 0 && vwb.x(r.charAt(i12 - 1))) {
                                    vwbVar2.u--;
                                }
                            }
                            while (vwbVar2.v < r.length() && vwb.x(r.charAt(vwbVar2.v))) {
                                vwbVar2.v++;
                            }
                        }
                        vwbVar2.a = i8;
                        vwbVar2.b = i9;
                        vwbVar2.W = qwbVar2;
                        try {
                            vwbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        bm.r(wrbVar);
                        bm.f3(wrbVar);
                        vwbVar2.S();
                        vwbVar2.v();
                        if (qwbVar3 != null) {
                            qwbVar3.invalidate();
                        }
                        pbf pbfVar = vwbVar2.D;
                        if (pbfVar != null) {
                            pbfVar.a(true);
                        }
                        vwbVar2.i = true;
                        vwbVar2.R = true;
                        vwbVar2.k = true;
                        vwbVar2.g = 0.0f;
                        vwbVar2.f = 0.0f;
                        vwbVar2.E();
                    }
                    vwbVar2.z = false;
                    vwbVar2.e = false;
                    return;
                }
                return;
            default:
                ap4 ap4Var = vwbVar.Y;
                if (ap4Var != null && !vwbVar.P) {
                    ap4Var.hide(Long.MAX_VALUE);
                    bm.g3(vwbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
