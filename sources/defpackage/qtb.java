package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class qtb implements Runnable {
    public final byte a;
    public final fub b;

    public qtb(fub fubVar, byte b) {
        this.a = b;
        this.b = fubVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        fub fubVar = this.b;
        switch (b) {
            case 0:
                if (fubVar.N && fubVar.E != null) {
                    if (fubVar.Z && fubVar.W == null) {
                        l = ul.M(8.0f);
                    } else if (fubVar.W != null) {
                        l = fubVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!fubVar.Z && !fubVar.j0) {
                        boolean z = fubVar.O;
                        aub aubVar = fubVar.W;
                        if (z) {
                            if (aubVar.getBottom() - l < fubVar.F.getMeasuredHeight() - fubVar.n()) {
                                i = fubVar.W.getBottom() - fubVar.F.getMeasuredHeight();
                                o = fubVar.n();
                                l = i + o;
                            }
                        } else if (aubVar.getTop() + l > fubVar.o()) {
                            i = -fubVar.W.getTop();
                            o = fubVar.o();
                            l = i + o;
                        }
                    }
                    ce9 ce9Var = fubVar.E;
                    if (ce9Var != null) {
                        if (!fubVar.O) {
                            l = -l;
                        }
                        ce9Var.scrollBy(0, l);
                    }
                    ul.e3(this);
                    return;
                }
                return;
            case 1:
                fub fubVar2 = this.b;
                rcb rcbVar = fubVar2.m0;
                Rect rect = fubVar2.B;
                xk2 xk2Var = fubVar2.a0;
                aub aubVar2 = fubVar2.X;
                if (aubVar2 != null && fubVar2.C != null) {
                    aub aubVar3 = fubVar2.W;
                    CharSequence r = fubVar2.r(aubVar2, true);
                    ce9 ce9Var2 = fubVar2.E;
                    if (ce9Var2 != null) {
                        ce9Var2.N0(false);
                    }
                    int i2 = fubVar2.s;
                    int i3 = fubVar2.t;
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
                    int j = fubVar2.j(i2, i3, fubVar2.c, fubVar2.d, aubVar2, true);
                    if (j >= r.length()) {
                        fubVar2.h(j, xk2Var, true);
                        Layout layout = (Layout) xk2Var.d;
                        if (layout == null) {
                            fubVar2.v = -1;
                            fubVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - fubVar2.c;
                        if (f < ((Layout) xk2Var.d).getLineRight(lineCount) + ul.M(4.0f) && f > ((Layout) xk2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = fubVar2.c;
                        int i9 = fubVar2.d;
                        fubVar2.e(false);
                        fubVar2.C.setVisibility(0);
                        fubVar2.K(aubVar2, aubVar3);
                        fubVar2.u = j;
                        fubVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            vx3[] vx3VarArr = (vx3[]) spanned.getSpans(0, r.length(), vx3.class);
                            int length = vx3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    vx3 vx3Var = vx3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(vx3Var);
                                    int spanEnd = spanned.getSpanEnd(vx3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        fubVar2.u = spanStart;
                                        fubVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    um[] umVarArr = (um[]) spanned.getSpans(0, r.length(), um.class);
                                    int length2 = umVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            um umVar = umVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(umVar);
                                            int spanEnd2 = spanned.getSpanEnd(umVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                fubVar2.u = spanStart2;
                                                fubVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (fubVar2.u == fubVar2.v) {
                            while (true) {
                                int i12 = fubVar2.u;
                                if (i12 > 0 && fub.x(r.charAt(i12 - 1))) {
                                    fubVar2.u--;
                                }
                            }
                            while (fubVar2.v < r.length() && fub.x(r.charAt(fubVar2.v))) {
                                fubVar2.v++;
                            }
                        }
                        fubVar2.a = i8;
                        fubVar2.b = i9;
                        fubVar2.W = aubVar2;
                        try {
                            fubVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        ul.r(rcbVar);
                        ul.e3(rcbVar);
                        fubVar2.S();
                        fubVar2.v();
                        if (aubVar3 != null) {
                            aubVar3.invalidate();
                        }
                        t8f t8fVar = fubVar2.D;
                        if (t8fVar != null) {
                            t8fVar.a(true);
                        }
                        fubVar2.i = true;
                        fubVar2.R = true;
                        fubVar2.k = true;
                        fubVar2.g = 0.0f;
                        fubVar2.f = 0.0f;
                        fubVar2.E();
                    }
                    fubVar2.z = false;
                    fubVar2.e = false;
                    return;
                }
                return;
            default:
                fo4 fo4Var = fubVar.Y;
                if (fo4Var != null && !fubVar.P) {
                    fo4Var.hide(Long.MAX_VALUE);
                    ul.f3(fubVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
