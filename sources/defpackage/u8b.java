package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;
public final class u8b implements Runnable {
    public final byte a;
    public final Object b;

    public u8b(qz3 qz3Var, int i) {
        this.a = (byte) 4;
        this.b = qz3Var;
    }

    @Override
    public final void run() {
        int i;
        ly3[] ly3VarArr;
        bn[] bnVarArr;
        String[] G0;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                v11.u(((v8b) obj).getContext(), fi6.M0(2131744526, null));
                return;
            case 1:
                v11.u(((w8b) obj).getContext(), fi6.M0(2131744526, null));
                return;
            case 2:
                pbb pbbVar = (pbb) obj;
                pbbVar.n0.a(pbbVar.k0.f0, pbbVar.l0.isAttachedToWindow());
                return;
            case 3:
                ybb ybbVar = (ybb) obj;
                if (ybbVar.isShowing()) {
                    ybbVar.z0(true);
                    return;
                }
                return;
            case 4:
                ((qz3) obj).p0(0);
                return;
            case 5:
                jcb jcbVar = (jcb) obj;
                if (!jcbVar.x) {
                    jcbVar.E = 0.0f;
                    return;
                }
                return;
            case 6:
                my6.d0(wkc.t0).d(2, null, ((ddb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
            case 7:
                ((web) obj).b();
                return;
            case 8:
                xt3 xt3Var = (xt3) obj;
                xt3Var.c(xt3Var.b);
                xt3Var.c = false;
                return;
            case 9:
                ((cjb) obj).run();
                return;
            case 10:
                jn9 jn9Var = (jn9) obj;
                jn9Var.c();
                jn9Var.a(true);
                return;
            case 11:
                ((cfb) obj).a(null);
                return;
            case 12:
                ((kgb) obj).K();
                return;
            case 13:
                rgb rgbVar = (rgb) obj;
                ArrayList arrayList3 = rgbVar.c;
                if (arrayList3 != null) {
                    rgbVar.a.a1 = arrayList3;
                }
                bf8 bf8Var = rgbVar.a;
                long j = rgbVar.b;
                if (bf8Var.c1 != j || bf8Var.a1 != null) {
                    bf8Var.c1 = j;
                    bf8Var.b1();
                    bf8Var.Z0();
                    bf8Var.W0(true);
                    TL_stories.PeerStories peerStories = bf8Var.k0.Q0;
                    yfb yfbVar = bf8Var.t1;
                    if (peerStories != null) {
                        yfbVar.U(peerStories, true);
                        return;
                    }
                    TL_stories.PeerStories x = yfbVar.x(j);
                    if (x == null) {
                        x = yfbVar.y(j);
                        z = true;
                    }
                    yfbVar.U(x, z);
                    return;
                }
                return;
            case 14:
                ((ad6) obj).e(true);
                return;
            case 15:
                ((ohb) obj).requestLayout();
                return;
            case 16:
                oib oibVar = (oib) obj;
                sm5 sm5Var = oibVar.c;
                if (sm5Var != null) {
                    sm5Var.f(true);
                    oibVar.c = null;
                }
                oibVar.b(false);
                return;
            case 17:
                mib mibVar = (mib) obj;
                if (mibVar.w) {
                    mibVar.F = true;
                    mibVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    mibVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    mibVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    mibVar.invalidate();
                    return;
                }
                return;
            case 18:
                o61 o61Var = (o61) obj;
                if (o61Var != null) {
                    o61Var.setLoading(false);
                    return;
                }
                return;
            case 19:
                ((ojb) ((vba) obj).n).fullScroll(130);
                return;
            case 20:
                mlb mlbVar = (mlb) obj;
                mlbVar.V.onTouchEvent(bm.S());
                mlbVar.U.y(bm.S());
                return;
            case 21:
                nlb nlbVar = (nlb) ((fy4) obj).o0;
                nlbVar.u(true);
                nlbVar.B0.setCameraThumb(nlbVar.z());
                return;
            case 22:
                skb skbVar = (skb) obj;
                nlb nlbVar2 = skbVar.c0;
                if (!nlbVar2.R1 && !nlbVar2.Q1 && nlbVar2.C0 != null && nlbVar2.g0 == 0 && nlbVar2.n1 != null) {
                    if (skbVar.isFrontface()) {
                        i = 2131744270;
                    } else {
                        i = 2131744269;
                    }
                    String M0 = fi6.M0(i, null);
                    sm5 sm5Var2 = nlbVar2.n1;
                    sm5Var2.h = sm5.a(M0, sm5Var2.getTextPaint());
                    nlbVar2.n1.u(M0);
                    nlbVar2.n1.w();
                    ij7.e1().edit().putInt("storysvddualhint", ij7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    return;
                }
                return;
            case 23:
                ((mf0) obj).setVisibility(8);
                return;
            case 24:
                gmb gmbVar = ((plb) obj).b;
                try {
                    ulb ulbVar = gmbVar.s;
                    if (ulbVar != null) {
                        if (gmbVar.b) {
                            bm.E2(ulbVar);
                        } else {
                            gmbVar.n.removeView(ulbVar);
                        }
                        gmbVar.s = null;
                        gmbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 25:
                ((ulb) obj).j0.O(true);
                return;
            case 26:
                uob uobVar = (uob) obj;
                int i2 = uobVar.a;
                uobVar.I = null;
                sob sobVar = uobVar.c;
                if (sobVar != null && sobVar.getEditField() != null && uobVar.c.getFieldText() != null) {
                    if (uobVar.c.a()) {
                        uobVar.s = false;
                        bib bibVar = uobVar.d;
                        if (bibVar != null) {
                            bibVar.invalidate();
                            return;
                        }
                        return;
                    }
                    int selectionStart = uobVar.c.getEditField().getSelectionStart();
                    int selectionEnd = uobVar.c.getEditField().getSelectionEnd();
                    if (selectionStart != selectionEnd) {
                        uobVar.s = false;
                        bib bibVar2 = uobVar.d;
                        if (bibVar2 != null) {
                            bibVar2.invalidate();
                            return;
                        }
                        return;
                    }
                    CharSequence fieldText = uobVar.c.getFieldText();
                    boolean z2 = fieldText instanceof Spanned;
                    if (z2) {
                        ly3VarArr = (ly3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, ly3.class);
                    } else {
                        ly3VarArr = null;
                    }
                    if (ly3VarArr != null && ly3VarArr.length > 0 && doa.E && wkc.h(i2).p()) {
                        ly3 ly3Var = ly3VarArr[ly3VarArr.length - 1];
                        if (ly3Var != null) {
                            Spanned spanned = (Spanned) fieldText;
                            int spanStart = spanned.getSpanStart(ly3Var);
                            int spanEnd = spanned.getSpanEnd(ly3Var);
                            if (selectionStart == spanEnd) {
                                String substring = fieldText.toString().substring(spanStart, spanEnd);
                                uobVar.s = true;
                                uobVar.b();
                                uobVar.W = ly3Var;
                                uobVar.c0 = null;
                                uobVar.b0 = null;
                                String str = uobVar.K;
                                if (str != null && uobVar.J == 2 && str.equals(substring) && !uobVar.y && (arrayList2 = uobVar.x) != null && !arrayList2.isEmpty()) {
                                    uobVar.w = false;
                                    uobVar.b();
                                    bib bibVar3 = uobVar.d;
                                    if (bibVar3 != null) {
                                        bibVar3.setVisibility(0);
                                        uobVar.d.invalidate();
                                    }
                                } else {
                                    int i3 = uobVar.L + 1;
                                    uobVar.L = i3;
                                    Runnable runnable = uobVar.N;
                                    if (runnable != null) {
                                        bm.r(runnable);
                                    }
                                    uobVar.N = new i09(uobVar, substring, i3, (byte) 25);
                                    ArrayList arrayList4 = uobVar.x;
                                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                                        uobVar.N.run();
                                    } else {
                                        bm.g3(uobVar.N, 600L);
                                    }
                                }
                                bib bibVar4 = uobVar.d;
                                if (bibVar4 != null) {
                                    bibVar4.invalidate();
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
                            uobVar.s = true;
                            uobVar.b();
                            uobVar.W = null;
                            String substring2 = fieldText.toString().substring(0, selectionEnd);
                            String str2 = uobVar.K;
                            if (str2 != null && uobVar.J == 1 && str2.equals(substring2) && !uobVar.y && (arrayList = uobVar.x) != null && !arrayList.isEmpty()) {
                                uobVar.w = false;
                                uobVar.b();
                                uobVar.d.setVisibility(0);
                                uobVar.a0 = bm.M(10.0f);
                                uobVar.d.invalidate();
                            } else {
                                int i4 = uobVar.L + 1;
                                uobVar.L = i4;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (uobVar.M != null && Math.abs(currentTimeMillis - uobVar.O) <= 360) {
                                    uobVar.O = currentTimeMillis;
                                    G0 = uobVar.M;
                                } else {
                                    uobVar.O = currentTimeMillis;
                                    G0 = bm.G0();
                                }
                                String[] strArr = G0;
                                String[] strArr2 = uobVar.M;
                                if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                    my6.d0(i2).O(strArr, false);
                                }
                                uobVar.M = strArr;
                                Runnable runnable2 = uobVar.N;
                                if (runnable2 != null) {
                                    bm.r(runnable2);
                                    uobVar.N = null;
                                }
                                uobVar.N = new mla(uobVar, strArr, substring2, i4, (byte) 10);
                                ArrayList arrayList5 = uobVar.x;
                                if (arrayList5 != null && !arrayList5.isEmpty()) {
                                    uobVar.N.run();
                                } else {
                                    bm.g3(uobVar.N, 600L);
                                }
                            }
                            bib bibVar5 = uobVar.d;
                            if (bibVar5 != null) {
                                bibVar5.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    Runnable runnable3 = uobVar.N;
                    if (runnable3 != null) {
                        bm.r(runnable3);
                        uobVar.N = null;
                    }
                    uobVar.s = false;
                    bib bibVar6 = uobVar.d;
                    if (bibVar6 != null) {
                        bibVar6.invalidate();
                        return;
                    }
                    return;
                }
                uobVar.s = false;
                uobVar.w = true;
                bib bibVar7 = uobVar.d;
                if (bibVar7 != null) {
                    bibVar7.invalidate();
                    return;
                }
                return;
            case 27:
                fqb fqbVar = (fqb) obj;
                fqbVar.L = null;
                fqbVar.b();
                return;
            case 28:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                return;
            default:
                nrb nrbVar = (nrb) obj;
                eua euaVar = nrbVar.V;
                if (euaVar != null && nrbVar.b0 != -1) {
                    euaVar.a();
                    return;
                }
                return;
        }
    }

    public u8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
