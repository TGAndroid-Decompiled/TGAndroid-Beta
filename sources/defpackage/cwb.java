package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class cwb implements Runnable {
    public final byte a;
    public final rwb b;

    public cwb(rwb rwbVar, byte b) {
        this.a = b;
        this.b = rwbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        rwb rwbVar = this.b;
        switch (b) {
            case 0:
                if (rwbVar.N && rwbVar.E != null) {
                    if (rwbVar.Z && rwbVar.W == null) {
                        l = bm.M(8.0f);
                    } else if (rwbVar.W != null) {
                        l = rwbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!rwbVar.Z && !rwbVar.j0) {
                        boolean z = rwbVar.O;
                        mwb mwbVar = rwbVar.W;
                        if (z) {
                            if (mwbVar.getBottom() - l < rwbVar.F.getMeasuredHeight() - rwbVar.n()) {
                                i = rwbVar.W.getBottom() - rwbVar.F.getMeasuredHeight();
                                o = rwbVar.n();
                                l = i + o;
                            }
                        } else if (mwbVar.getTop() + l > rwbVar.o()) {
                            i = -rwbVar.W.getTop();
                            o = rwbVar.o();
                            l = i + o;
                        }
                    }
                    dg9 dg9Var = rwbVar.E;
                    if (dg9Var != null) {
                        if (!rwbVar.O) {
                            l = -l;
                        }
                        dg9Var.scrollBy(0, l);
                    }
                    bm.f3(this);
                    return;
                }
                return;
            case 1:
                rwb rwbVar2 = this.b;
                cub cubVar = rwbVar2.m0;
                Rect rect = rwbVar2.B;
                nl2 nl2Var = rwbVar2.a0;
                mwb mwbVar2 = rwbVar2.X;
                if (mwbVar2 != null && rwbVar2.C != null) {
                    mwb mwbVar3 = rwbVar2.W;
                    CharSequence r = rwbVar2.r(mwbVar2, true);
                    dg9 dg9Var2 = rwbVar2.E;
                    if (dg9Var2 != null) {
                        dg9Var2.O0(false);
                    }
                    int i2 = rwbVar2.s;
                    int i3 = rwbVar2.t;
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
                    int j = rwbVar2.j(i2, i3, rwbVar2.c, rwbVar2.d, mwbVar2, true);
                    if (j >= r.length()) {
                        rwbVar2.h(j, nl2Var, true);
                        Layout layout = (Layout) nl2Var.d;
                        if (layout == null) {
                            rwbVar2.v = -1;
                            rwbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - rwbVar2.c;
                        if (f < ((Layout) nl2Var.d).getLineRight(lineCount) + bm.M(4.0f) && f > ((Layout) nl2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = rwbVar2.c;
                        int i9 = rwbVar2.d;
                        rwbVar2.e(false);
                        rwbVar2.C.setVisibility(0);
                        rwbVar2.K(mwbVar2, mwbVar3);
                        rwbVar2.u = j;
                        rwbVar2.v = j;
                        if (r instanceof Spanned) {
                            Spanned spanned = (Spanned) r;
                            ny3[] ny3VarArr = (ny3[]) spanned.getSpans(0, r.length(), ny3.class);
                            int length = ny3VarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    ny3 ny3Var = ny3VarArr[i10];
                                    int spanStart = spanned.getSpanStart(ny3Var);
                                    int spanEnd = spanned.getSpanEnd(ny3Var);
                                    if (j >= spanStart && j <= spanEnd) {
                                        rwbVar2.u = spanStart;
                                        rwbVar2.v = spanEnd;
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
                                                rwbVar2.u = spanStart2;
                                                rwbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (rwbVar2.u == rwbVar2.v) {
                            while (true) {
                                int i12 = rwbVar2.u;
                                if (i12 > 0 && rwb.x(r.charAt(i12 - 1))) {
                                    rwbVar2.u--;
                                }
                            }
                            while (rwbVar2.v < r.length() && rwb.x(r.charAt(rwbVar2.v))) {
                                rwbVar2.v++;
                            }
                        }
                        rwbVar2.a = i8;
                        rwbVar2.b = i9;
                        rwbVar2.W = mwbVar2;
                        try {
                            rwbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        bm.r(cubVar);
                        bm.f3(cubVar);
                        rwbVar2.S();
                        rwbVar2.v();
                        if (mwbVar3 != null) {
                            mwbVar3.invalidate();
                        }
                        lbf lbfVar = rwbVar2.D;
                        if (lbfVar != null) {
                            lbfVar.a(true);
                        }
                        rwbVar2.i = true;
                        rwbVar2.R = true;
                        rwbVar2.k = true;
                        rwbVar2.g = 0.0f;
                        rwbVar2.f = 0.0f;
                        rwbVar2.E();
                    }
                    rwbVar2.z = false;
                    rwbVar2.e = false;
                    return;
                }
                return;
            default:
                zo4 zo4Var = rwbVar.Y;
                if (zo4Var != null && !rwbVar.P) {
                    zo4Var.hide(Long.MAX_VALUE);
                    bm.g3(rwbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
