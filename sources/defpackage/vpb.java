package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class vpb implements Runnable {
    public final byte a;
    public final kqb b;

    public vpb(kqb kqbVar, byte b) {
        this.a = b;
        this.b = kqbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        kqb kqbVar = this.b;
        switch (b) {
            case 0:
                if (kqbVar.N && kqbVar.E != null) {
                    if (kqbVar.Z && kqbVar.W == null) {
                        l = hl.M(8.0f);
                    } else if (kqbVar.W != null) {
                        l = kqbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!kqbVar.Z && !kqbVar.j0) {
                        boolean z = kqbVar.O;
                        fqb fqbVar = kqbVar.W;
                        if (z) {
                            if (fqbVar.getBottom() - l < kqbVar.F.getMeasuredHeight() - kqbVar.n()) {
                                i = kqbVar.W.getBottom() - kqbVar.F.getMeasuredHeight();
                                o = kqbVar.n();
                                l = i + o;
                            }
                        } else if (fqbVar.getTop() + l > kqbVar.o()) {
                            i = -kqbVar.W.getTop();
                            o = kqbVar.o();
                            l = i + o;
                        }
                    }
                    ra9 ra9Var = kqbVar.E;
                    if (ra9Var != null) {
                        if (!kqbVar.O) {
                            l = -l;
                        }
                        ra9Var.scrollBy(0, l);
                    }
                    hl.d3(this);
                    return;
                }
                return;
            case 1:
                kqb kqbVar2 = this.b;
                qbb qbbVar = kqbVar2.m0;
                Rect rect = kqbVar2.B;
                mj2 mj2Var = kqbVar2.a0;
                fqb fqbVar2 = kqbVar2.X;
                if (fqbVar2 != null && kqbVar2.C != null) {
                    fqb fqbVar3 = kqbVar2.W;
                    CharSequence r = kqbVar2.r(fqbVar2, true);
                    ra9 ra9Var2 = kqbVar2.E;
                    if (ra9Var2 != null) {
                        ra9Var2.L0(false);
                    }
                    int i2 = kqbVar2.s;
                    int i3 = kqbVar2.t;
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
                    int j = kqbVar2.j(i2, i3, kqbVar2.c, kqbVar2.d, fqbVar2, true);
                    if (j >= r.length()) {
                        kqbVar2.h(j, mj2Var, true);
                        Layout layout = (Layout) mj2Var.d;
                        if (layout == null) {
                            kqbVar2.v = -1;
                            kqbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - kqbVar2.c;
                        if (f < ((Layout) mj2Var.d).getLineRight(lineCount) + hl.M(4.0f) && f > ((Layout) mj2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = kqbVar2.c;
                        int i9 = kqbVar2.d;
                        kqbVar2.e(false);
                        kqbVar2.C.setVisibility(0);
                        kqbVar2.K(fqbVar2, fqbVar3);
                        kqbVar2.u = j;
                        kqbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            yv3[] yv3VarArr = (yv3[]) spanned.getSpans(0, r.length(), yv3.class);
                            int length = yv3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    yv3 yv3Var = yv3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(yv3Var);
                                    int spanEnd = spanned.getSpanEnd(yv3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        kqbVar2.u = spanStart;
                                        kqbVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    hm[] hmVarArr = (hm[]) spanned.getSpans(0, r.length(), hm.class);
                                    int length2 = hmVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            hm hmVar = hmVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(hmVar);
                                            int spanEnd2 = spanned.getSpanEnd(hmVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                kqbVar2.u = spanStart2;
                                                kqbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (kqbVar2.u == kqbVar2.v) {
                            while (true) {
                                int i12 = kqbVar2.u;
                                if (i12 > 0 && kqb.x(r.charAt(i12 - 1))) {
                                    kqbVar2.u--;
                                }
                            }
                            while (kqbVar2.v < r.length() && kqb.x(r.charAt(kqbVar2.v))) {
                                kqbVar2.v++;
                            }
                        }
                        kqbVar2.a = i8;
                        kqbVar2.b = i9;
                        kqbVar2.W = fqbVar2;
                        try {
                            kqbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        hl.r(qbbVar);
                        hl.d3(qbbVar);
                        kqbVar2.S();
                        kqbVar2.v();
                        if (fqbVar3 != null) {
                            fqbVar3.invalidate();
                        }
                        s4f s4fVar = kqbVar2.D;
                        if (s4fVar != null) {
                            s4fVar.a(true);
                        }
                        kqbVar2.i = true;
                        kqbVar2.R = true;
                        kqbVar2.k = true;
                        kqbVar2.g = 0.0f;
                        kqbVar2.f = 0.0f;
                        kqbVar2.E();
                    }
                    kqbVar2.z = false;
                    kqbVar2.e = false;
                    return;
                }
                return;
            default:
                dm4 dm4Var = kqbVar.Y;
                if (dm4Var != null && !kqbVar.P) {
                    dm4Var.hide(Long.MAX_VALUE);
                    hl.e3(kqbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
