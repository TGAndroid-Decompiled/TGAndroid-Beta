package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class vje implements Runnable {
    public final byte a;
    public final kke b;

    public vje(kke kkeVar, byte b) {
        this.a = b;
        this.b = kkeVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        kke kkeVar = this.b;
        switch (b) {
            case 0:
                if (kkeVar.N && kkeVar.E != null) {
                    if (kkeVar.Z && kkeVar.W == null) {
                        l = nm.M(8.0f);
                    } else if (kkeVar.W != null) {
                        l = kkeVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!kkeVar.Z && !kkeVar.j0) {
                        boolean z = kkeVar.O;
                        fke fkeVar = kkeVar.W;
                        if (z) {
                            if (fkeVar.getBottom() - l < kkeVar.F.getMeasuredHeight() - kkeVar.n()) {
                                i = kkeVar.W.getBottom() - kkeVar.F.getMeasuredHeight();
                                o = kkeVar.n();
                                l = i + o;
                            }
                        } else if (fkeVar.getTop() + l > kkeVar.o()) {
                            i = -kkeVar.W.getTop();
                            o = kkeVar.o();
                            l = i + o;
                        }
                    }
                    ch9 ch9Var = kkeVar.E;
                    if (ch9Var != null) {
                        if (!kkeVar.O) {
                            l = -l;
                        }
                        ch9Var.scrollBy(0, l);
                    }
                    nm.h3(this);
                    return;
                }
                return;
            case 1:
                kke kkeVar2 = this.b;
                vib vibVar = kkeVar2.m0;
                Rect rect = kkeVar2.B;
                wk2 wk2Var = kkeVar2.a0;
                fke fkeVar2 = kkeVar2.X;
                if (fkeVar2 != null && kkeVar2.C != null) {
                    fke fkeVar3 = kkeVar2.W;
                    CharSequence r = kkeVar2.r(fkeVar2, true);
                    ch9 ch9Var2 = kkeVar2.E;
                    if (ch9Var2 != null) {
                        ch9Var2.P0(false);
                    }
                    int i2 = kkeVar2.s;
                    int i3 = kkeVar2.t;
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
                    int j = kkeVar2.j(i2, i3, kkeVar2.c, kkeVar2.d, fkeVar2, true);
                    if (j >= r.length()) {
                        kkeVar2.h(j, wk2Var, true);
                        Layout layout = (Layout) wk2Var.d;
                        if (layout == null) {
                            kkeVar2.v = -1;
                            kkeVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - kkeVar2.c;
                        if (f < ((Layout) wk2Var.d).getLineRight(lineCount) + nm.M(4.0f) && f > ((Layout) wk2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = kkeVar2.c;
                        int i9 = kkeVar2.d;
                        kkeVar2.e(false);
                        kkeVar2.C.setVisibility(0);
                        kkeVar2.K(fkeVar2, fkeVar3);
                        kkeVar2.u = j;
                        kkeVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            lz3[] lz3VarArr = (lz3[]) spanned.getSpans(0, r.length(), lz3.class);
                            int length = lz3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    lz3 lz3Var = lz3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(lz3Var);
                                    int spanEnd = spanned.getSpanEnd(lz3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        kkeVar2.u = spanStart;
                                        kkeVar2.v = spanEnd;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    nn[] nnVarArr = (nn[]) spanned.getSpans(0, r.length(), nn.class);
                                    int length2 = nnVarArr.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            nn nnVar = nnVarArr[i11];
                                            int spanStart2 = spanned.getSpanStart(nnVar);
                                            int spanEnd2 = spanned.getSpanEnd(nnVar);
                                            if (j >= spanStart2 && j <= spanEnd2) {
                                                kkeVar2.u = spanStart2;
                                                kkeVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (kkeVar2.u == kkeVar2.v) {
                            while (true) {
                                int i12 = kkeVar2.u;
                                if (i12 > 0 && kke.x(r.charAt(i12 - 1))) {
                                    kkeVar2.u--;
                                }
                            }
                            while (kkeVar2.v < r.length() && kke.x(r.charAt(kkeVar2.v))) {
                                kkeVar2.v++;
                            }
                        }
                        kkeVar2.a = i8;
                        kkeVar2.b = i9;
                        kkeVar2.W = fkeVar2;
                        try {
                            kkeVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        nm.r(vibVar);
                        nm.h3(vibVar);
                        kkeVar2.S();
                        kkeVar2.v();
                        if (fkeVar3 != null) {
                            fkeVar3.invalidate();
                        }
                        v3i v3iVar = kkeVar2.D;
                        if (v3iVar != null) {
                            v3iVar.a(true);
                        }
                        kkeVar2.i = true;
                        kkeVar2.R = true;
                        kkeVar2.k = true;
                        kkeVar2.g = 0.0f;
                        kkeVar2.f = 0.0f;
                        kkeVar2.E();
                    }
                    kkeVar2.z = false;
                    kkeVar2.e = false;
                    return;
                }
                return;
            default:
                up4 up4Var = kkeVar.Y;
                if (up4Var != null && !kkeVar.P) {
                    up4Var.hide(Long.MAX_VALUE);
                    nm.i3(kkeVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
