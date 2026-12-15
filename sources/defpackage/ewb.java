package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
public final class ewb implements Runnable {
    public final byte a;
    public final twb b;

    public ewb(twb twbVar, byte b) {
        this.a = b;
        this.b = twbVar;
    }

    @Override
    public final void run() {
        int l;
        int i;
        int o;
        byte b = this.a;
        twb twbVar = this.b;
        switch (b) {
            case 0:
                if (twbVar.N && twbVar.E != null) {
                    if (twbVar.Z && twbVar.W == null) {
                        l = bm.M(8.0f);
                    } else if (twbVar.W != null) {
                        l = twbVar.l() >> 1;
                    } else {
                        return;
                    }
                    if (!twbVar.Z && !twbVar.j0) {
                        boolean z = twbVar.O;
                        owb owbVar = twbVar.W;
                        if (z) {
                            if (owbVar.getBottom() - l < twbVar.F.getMeasuredHeight() - twbVar.n()) {
                                i = twbVar.W.getBottom() - twbVar.F.getMeasuredHeight();
                                o = twbVar.n();
                                l = i + o;
                            }
                        } else if (owbVar.getTop() + l > twbVar.o()) {
                            i = -twbVar.W.getTop();
                            o = twbVar.o();
                            l = i + o;
                        }
                    }
                    eg9 eg9Var = twbVar.E;
                    if (eg9Var != null) {
                        if (!twbVar.O) {
                            l = -l;
                        }
                        eg9Var.scrollBy(0, l);
                    }
                    bm.f3(this);
                    return;
                }
                return;
            case 1:
                twb twbVar2 = this.b;
                fub fubVar = twbVar2.m0;
                Rect rect = twbVar2.B;
                nl2 nl2Var = twbVar2.a0;
                owb owbVar2 = twbVar2.X;
                if (owbVar2 != null && twbVar2.C != null) {
                    owb owbVar3 = twbVar2.W;
                    CharSequence r = twbVar2.r(owbVar2, true);
                    eg9 eg9Var2 = twbVar2.E;
                    if (eg9Var2 != null) {
                        eg9Var2.O0(false);
                    }
                    int i2 = twbVar2.s;
                    int i3 = twbVar2.t;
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
                    int j = twbVar2.j(i2, i3, twbVar2.c, twbVar2.d, owbVar2, true);
                    if (j >= r.length()) {
                        twbVar2.h(j, nl2Var, true);
                        Layout layout = (Layout) nl2Var.d;
                        if (layout == null) {
                            twbVar2.v = -1;
                            twbVar2.u = -1;
                            return;
                        }
                        int lineCount = layout.getLineCount() - 1;
                        float f = i2 - twbVar2.c;
                        if (f < ((Layout) nl2Var.d).getLineRight(lineCount) + bm.M(4.0f) && f > ((Layout) nl2Var.d).getLineLeft(lineCount)) {
                            j = r.length() - 1;
                        }
                    }
                    if (j >= 0 && j < r.length() && r.charAt(j) != '\n') {
                        int i8 = twbVar2.c;
                        int i9 = twbVar2.d;
                        twbVar2.e(false);
                        twbVar2.C.setVisibility(0);
                        twbVar2.K(owbVar2, owbVar3);
                        twbVar2.u = j;
                        twbVar2.v = j;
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
                                        twbVar2.u = spanStart;
                                        twbVar2.v = spanEnd;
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
                                                twbVar2.u = spanStart2;
                                                twbVar2.v = spanEnd2;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (twbVar2.u == twbVar2.v) {
                            while (true) {
                                int i12 = twbVar2.u;
                                if (i12 > 0 && twb.x(r.charAt(i12 - 1))) {
                                    twbVar2.u--;
                                }
                            }
                            while (twbVar2.v < r.length() && twb.x(r.charAt(twbVar2.v))) {
                                twbVar2.v++;
                            }
                        }
                        twbVar2.a = i8;
                        twbVar2.b = i9;
                        twbVar2.W = owbVar2;
                        try {
                            twbVar2.C.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                        bm.r(fubVar);
                        bm.f3(fubVar);
                        twbVar2.S();
                        twbVar2.v();
                        if (owbVar3 != null) {
                            owbVar3.invalidate();
                        }
                        nbf nbfVar = twbVar2.D;
                        if (nbfVar != null) {
                            nbfVar.a(true);
                        }
                        twbVar2.i = true;
                        twbVar2.R = true;
                        twbVar2.k = true;
                        twbVar2.g = 0.0f;
                        twbVar2.f = 0.0f;
                        twbVar2.E();
                    }
                    twbVar2.z = false;
                    twbVar2.e = false;
                    return;
                }
                return;
            default:
                ap4 ap4Var = twbVar.Y;
                if (ap4Var != null && !twbVar.P) {
                    ap4Var.hide(Long.MAX_VALUE);
                    bm.g3(twbVar.n0, 1000L);
                    return;
                }
                return;
        }
    }
}
