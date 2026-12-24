package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;
public final class mcb implements Runnable {
    public final byte a;
    public final Object b;

    public mcb(tz3 tz3Var, int i) {
        this.a = (byte) 2;
        this.b = tz3Var;
    }

    @Override
    public final void run() {
        int i;
        py3[] py3VarArr;
        bn[] bnVarArr;
        String[] H0;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                pdb pdbVar = (pdb) obj;
                pdbVar.n0.a(pdbVar.k0.f0, pdbVar.l0.isAttachedToWindow());
                return;
            case 1:
                ydb ydbVar = (ydb) obj;
                if (ydbVar.isShowing()) {
                    ydbVar.A0(true);
                    return;
                }
                return;
            case 2:
                ((tz3) obj).q0(0);
                return;
            case 3:
                jeb jebVar = (jeb) obj;
                if (!jebVar.x) {
                    jebVar.E = 0.0f;
                    return;
                }
                return;
            case 4:
                uz6.e0(znc.t0).d(2, null, ((efb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
            case 5:
                ((xgb) obj).b();
                return;
            case 6:
                du3 du3Var = (du3) obj;
                du3Var.c(du3Var.b);
                du3Var.c = false;
                return;
            case 7:
                ((mlb) obj).run();
                return;
            case 8:
                lp9 lp9Var = (lp9) obj;
                lp9Var.c();
                lp9Var.a(true);
                return;
            case 9:
                ((dhb) obj).a(null);
                return;
            case 10:
                ((kib) obj).J();
                return;
            case 11:
                rib ribVar = (rib) obj;
                ArrayList arrayList3 = ribVar.c;
                if (arrayList3 != null) {
                    ribVar.a.a1 = arrayList3;
                }
                vg8 vg8Var = ribVar.a;
                long j = ribVar.b;
                if (vg8Var.c1 != j || vg8Var.a1 != null) {
                    vg8Var.c1 = j;
                    vg8Var.b1();
                    vg8Var.Z0();
                    vg8Var.W0(true);
                    TL_stories.PeerStories peerStories = vg8Var.k0.Q0;
                    yhb yhbVar = vg8Var.t1;
                    if (peerStories != null) {
                        yhbVar.U(peerStories, true);
                        return;
                    }
                    TL_stories.PeerStories x = yhbVar.x(j);
                    if (x == null) {
                        x = yhbVar.y(j);
                        z = true;
                    }
                    yhbVar.U(x, z);
                    return;
                }
                return;
            case 12:
                ((rd6) obj).e(true);
                return;
            case 13:
                ((zjb) obj).requestLayout();
                return;
            case 14:
                ykb ykbVar = (ykb) obj;
                in5 in5Var = ykbVar.c;
                if (in5Var != null) {
                    in5Var.f(true);
                    ykbVar.c = null;
                }
                ykbVar.b(false);
                return;
            case 15:
                wkb wkbVar = (wkb) obj;
                if (wkbVar.w) {
                    wkbVar.F = true;
                    wkbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    wkbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    wkbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    wkbVar.invalidate();
                    return;
                }
                return;
            case 16:
                l61 l61Var = (l61) obj;
                if (l61Var != null) {
                    l61Var.setLoading(false);
                    return;
                }
                return;
            case 17:
                ((ylb) ((wda) obj).n).fullScroll(130);
                return;
            case 18:
                wnb wnbVar = (wnb) obj;
                wnbVar.V.onTouchEvent(bm.S());
                wnbVar.U.P(bm.S());
                return;
            case 19:
                xnb xnbVar = (xnb) ((oy4) obj).o0;
                xnbVar.u(true);
                xnbVar.B0.setCameraThumb(xnbVar.z());
                return;
            case 20:
                cnb cnbVar = (cnb) obj;
                xnb xnbVar2 = cnbVar.c0;
                if (!xnbVar2.R1 && !xnbVar2.Q1 && xnbVar2.C0 != null && xnbVar2.g0 == 0 && xnbVar2.n1 != null) {
                    if (cnbVar.isFrontface()) {
                        i = 2131744191;
                    } else {
                        i = 2131744190;
                    }
                    String M0 = wi6.M0(i, null);
                    in5 in5Var2 = xnbVar2.n1;
                    in5Var2.h = in5.a(M0, in5Var2.getTextPaint());
                    xnbVar2.n1.u(M0);
                    xnbVar2.n1.x();
                    pk7.e1().edit().putInt("storysvddualhint", pk7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    return;
                }
                return;
            case 21:
                ((mf0) obj).setVisibility(8);
                return;
            case 22:
                qob qobVar = ((znb) obj).b;
                try {
                    eob eobVar = qobVar.s;
                    if (eobVar != null) {
                        if (qobVar.b) {
                            bm.F2(eobVar);
                        } else {
                            qobVar.n.removeView(eobVar);
                        }
                        qobVar.s = null;
                        qobVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 23:
                ((eob) obj).j0.O(true);
                return;
            case 24:
                nrb nrbVar = (nrb) obj;
                int i2 = nrbVar.a;
                nrbVar.I = null;
                lrb lrbVar = nrbVar.c;
                if (lrbVar != null && lrbVar.getEditField() != null && nrbVar.c.getFieldText() != null) {
                    if (nrbVar.c.a()) {
                        nrbVar.s = false;
                        lnb lnbVar = nrbVar.d;
                        if (lnbVar != null) {
                            lnbVar.invalidate();
                            return;
                        }
                        return;
                    }
                    int selectionStart = nrbVar.c.getEditField().getSelectionStart();
                    int selectionEnd = nrbVar.c.getEditField().getSelectionEnd();
                    if (selectionStart != selectionEnd) {
                        nrbVar.s = false;
                        lnb lnbVar2 = nrbVar.d;
                        if (lnbVar2 != null) {
                            lnbVar2.invalidate();
                            return;
                        }
                        return;
                    }
                    CharSequence fieldText = nrbVar.c.getFieldText();
                    boolean z2 = fieldText instanceof Spanned;
                    if (z2) {
                        py3VarArr = (py3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, py3.class);
                    } else {
                        py3VarArr = null;
                    }
                    if (py3VarArr != null && py3VarArr.length > 0 && hqa.D && znc.h(i2).p()) {
                        py3 py3Var = py3VarArr[py3VarArr.length - 1];
                        if (py3Var != null) {
                            Spanned spanned = (Spanned) fieldText;
                            int spanStart = spanned.getSpanStart(py3Var);
                            int spanEnd = spanned.getSpanEnd(py3Var);
                            if (selectionStart == spanEnd) {
                                String substring = fieldText.toString().substring(spanStart, spanEnd);
                                nrbVar.s = true;
                                nrbVar.b();
                                nrbVar.W = py3Var;
                                nrbVar.c0 = null;
                                nrbVar.b0 = null;
                                String str = nrbVar.K;
                                if (str != null && nrbVar.J == 2 && str.equals(substring) && !nrbVar.y && (arrayList2 = nrbVar.x) != null && !arrayList2.isEmpty()) {
                                    nrbVar.w = false;
                                    nrbVar.b();
                                    lnb lnbVar3 = nrbVar.d;
                                    if (lnbVar3 != null) {
                                        lnbVar3.setVisibility(0);
                                        nrbVar.d.invalidate();
                                    }
                                } else {
                                    int i3 = nrbVar.L + 1;
                                    nrbVar.L = i3;
                                    Runnable runnable = nrbVar.N;
                                    if (runnable != null) {
                                        bm.r(runnable);
                                    }
                                    nrbVar.N = new b29(nrbVar, substring, i3, (byte) 25);
                                    ArrayList arrayList4 = nrbVar.x;
                                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                                        nrbVar.N.run();
                                    } else {
                                        bm.h3(nrbVar.N, 600L);
                                    }
                                }
                                lnb lnbVar4 = nrbVar.d;
                                if (lnbVar4 != null) {
                                    lnbVar4.invalidate();
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        if (z2) {
                            bnVarArr = (bn[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, bn.class);
                        } else {
                            bnVarArr = null;
                        }
                        if ((bnVarArr == null || bnVarArr.length == 0) && selectionEnd < 52) {
                            nrbVar.s = true;
                            nrbVar.b();
                            nrbVar.W = null;
                            String substring2 = fieldText.toString().substring(0, selectionEnd);
                            String str2 = nrbVar.K;
                            if (str2 != null && nrbVar.J == 1 && str2.equals(substring2) && !nrbVar.y && (arrayList = nrbVar.x) != null && !arrayList.isEmpty()) {
                                nrbVar.w = false;
                                nrbVar.b();
                                nrbVar.d.setVisibility(0);
                                nrbVar.a0 = bm.M(10.0f);
                                nrbVar.d.invalidate();
                            } else {
                                int i4 = nrbVar.L + 1;
                                nrbVar.L = i4;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (nrbVar.M != null && Math.abs(currentTimeMillis - nrbVar.O) <= 360) {
                                    nrbVar.O = currentTimeMillis;
                                    H0 = nrbVar.M;
                                } else {
                                    nrbVar.O = currentTimeMillis;
                                    H0 = bm.H0();
                                }
                                String[] strArr = H0;
                                String[] strArr2 = nrbVar.M;
                                if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                    uz6.e0(i2).P(strArr, false);
                                }
                                nrbVar.M = strArr;
                                Runnable runnable2 = nrbVar.N;
                                if (runnable2 != null) {
                                    bm.r(runnable2);
                                    nrbVar.N = null;
                                }
                                nrbVar.N = new aqa(nrbVar, strArr, substring2, i4, (byte) 10);
                                ArrayList arrayList5 = nrbVar.x;
                                if (arrayList5 != null && !arrayList5.isEmpty()) {
                                    nrbVar.N.run();
                                } else {
                                    bm.h3(nrbVar.N, 600L);
                                }
                            }
                            lnb lnbVar5 = nrbVar.d;
                            if (lnbVar5 != null) {
                                lnbVar5.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    Runnable runnable3 = nrbVar.N;
                    if (runnable3 != null) {
                        bm.r(runnable3);
                        nrbVar.N = null;
                    }
                    nrbVar.s = false;
                    lnb lnbVar6 = nrbVar.d;
                    if (lnbVar6 != null) {
                        lnbVar6.invalidate();
                        return;
                    }
                    return;
                }
                nrbVar.s = false;
                nrbVar.w = true;
                lnb lnbVar7 = nrbVar.d;
                if (lnbVar7 != null) {
                    lnbVar7.invalidate();
                    return;
                }
                return;
            case 25:
                ysb ysbVar = (ysb) obj;
                ysbVar.L = null;
                ysbVar.b();
                return;
            case 26:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                return;
            case 27:
                hub hubVar = (hub) obj;
                bwa bwaVar = hubVar.V;
                if (bwaVar != null && hubVar.b0 != -1) {
                    bwaVar.a();
                    return;
                }
                return;
            case 28:
                rwb rwbVar = (rwb) obj;
                b57 b57Var = rwbVar.b;
                int i5 = znc.t0;
                rwbVar.c = i5;
                rwbVar.d = bm.e1(pk7.u1(i5).Z3, "auto_lastSelectedDialog", 0L);
                rwbVar.e = false;
                rwbVar.f = false;
                rwbVar.g.clear();
                rwbVar.h.b();
                rwbVar.i.b();
                rwbVar.j.b();
                rwbVar.k.b();
                rwbVar.l.b();
                try {
                    b57Var.t0(null);
                    ((o47) b57Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            default:
                xw7.f(((qwb) obj).g.c).k(153, 0);
                return;
        }
    }

    public mcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
