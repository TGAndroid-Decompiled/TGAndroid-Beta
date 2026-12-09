package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class mub implements Runnable {
    public final byte a;
    public final bvb b;

    public mub(bvb bvbVar, byte b) {
        this.a = b;
        this.b = bvbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        bvb bvbVar = this.b;
        switch (b) {
            case 0:
                if (bvbVar.N && bvbVar.E != null) {
                    if (bvbVar.Z && bvbVar.W == null) {
                        l = bm.M(8.0f);
                    } else if (bvbVar.W != null) {
                        l = bvbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!bvbVar.Z && !bvbVar.j0) {
                        boolean z = bvbVar.O;
                        wub wubVar = bvbVar.W;
                        if (z) {
                            if (wubVar.getBottom() - l < bvbVar.F.getMeasuredHeight() - bvbVar.n()) {
                                i = bvbVar.W.getBottom() - bvbVar.F.getMeasuredHeight();
                                o = bvbVar.n();
                                l = i + o;
                            }
                        } else if (wubVar.getTop() + l > bvbVar.o()) {
                            i = -bvbVar.W.getTop();
                            o = bvbVar.o();
                            l = i + o;
                        }
                    }
                    hf9 hf9Var = bvbVar.E;
                    if (hf9Var != null) {
                        if (!bvbVar.O) {
                            l = -l;
                        }
                        hf9Var.scrollBy(0, l);
                    }
                    bm.f3(this);
                    return;
                }
                return;
            case 1:
                bvb bvbVar2 = this.b;
                psb psbVar = bvbVar2.m0;
                Rect rect = bvbVar2.B;
                bl2 bl2Var = bvbVar2.a0;
                wub wubVar2 = bvbVar2.X;
                if (wubVar2 != null && bvbVar2.C != null) {
                    wub wubVar3 = bvbVar2.W;
                    CharSequence r = bvbVar2.r(wubVar2, true);
                    hf9 hf9Var2 = bvbVar2.E;
                    if (hf9Var2 != null) {
                        hf9Var2.N0(false);
                    }
                    int i2 = bvbVar2.s;
                    int i3 = bvbVar2.t;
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
                    int j = bvbVar2.j(i2, i3, bvbVar2.c, bvbVar2.d, wubVar2, true);
                    if (j >= r.length()) {
                        bvbVar2.h(j, bl2Var, true);
                        Layout layout = (Layout) bl2Var.d;
                        if (layout == null) {
                            bvbVar2.v = -1;
                            bvbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - bvbVar2.c;
                        if (f < ((Layout) bl2Var.d).getLineRight(lineCount) + bm.M(4.0f) && f > ((Layout) bl2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = bvbVar2.c;
                        int i9 = bvbVar2.d;
                        bvbVar2.e(false);
                        bvbVar2.C.setVisibility(0);
                        bvbVar2.K(wubVar2, wubVar3);
                        bvbVar2.u = j;
                        bvbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            ay3[] ay3VarArr = (ay3[]) spanned.getSpans(0, r.length(), ay3.class);
                            int length = ay3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    ay3 ay3Var = ay3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(ay3Var);
                                    int spanEnd = spanned.getSpanEnd(ay3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        bvbVar2.u = spanStart;
                                        bvbVar2.v = spanEnd;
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
                                                bvbVar2.u = spanStart2;
                                                bvbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (bvbVar2.u == bvbVar2.v) {
                            while (true) {
                                int i12 = bvbVar2.u;
                                if (i12 > 0 && bvb.x(r.charAt(i12 - 1))) {
                                    bvbVar2.u--;
                                }
                            }
                            while (bvbVar2.v < r.length() && bvb.x(r.charAt(bvbVar2.v))) {
                                bvbVar2.v++;
                            }
                        }
                        bvbVar2.a = i8;
                        bvbVar2.b = i9;
                        bvbVar2.W = wubVar2;
                        try {
                            bvbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        bm.r(psbVar);
                        bm.f3(psbVar);
                        bvbVar2.S();
                        bvbVar2.v();
                        if (wubVar3 != null) {
                            wubVar3.invalidate();
                        }
                        q9f q9fVar = bvbVar2.D;
                        if (q9fVar != null) {
                            q9fVar.a(true);
                        }
                        bvbVar2.i = true;
                        bvbVar2.R = true;
                        bvbVar2.k = true;
                        bvbVar2.g = 0.0f;
                        bvbVar2.f = 0.0f;
                        bvbVar2.E();
                    }
                    bvbVar2.z = false;
                    bvbVar2.e = false;
                    return;
                }
                return;
            default:
                ko4 ko4Var = bvbVar.Y;
                if (ko4Var != null && !bvbVar.P) {
                    ko4Var.hide(Long.MAX_VALUE);
                    bm.g3(bvbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
