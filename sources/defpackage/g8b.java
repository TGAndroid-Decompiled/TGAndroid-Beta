package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;
public final class g8b implements Runnable {
    public final byte a;
    public final Object b;

    public g8b(tz3 tz3Var, int i) {
        this.a = (byte) 5;
        this.b = tz3Var;
    }

    @Override
    public final void run() {
        int i;
        oy3[] oy3VarArr;
        bn[] bnVarArr;
        String[] G0;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ida[]) obj)[0].dismiss();
                return;
            case 1:
                v11.u(((b9b) obj).getContext(), ki6.M0(2131744526, null));
                return;
            case 2:
                v11.u(((c9b) obj).getContext(), ki6.M0(2131744526, null));
                return;
            case 3:
                vbb vbbVar = (vbb) obj;
                vbbVar.n0.a(vbbVar.k0.f0, vbbVar.l0.isAttachedToWindow());
                return;
            case 4:
                ecb ecbVar = (ecb) obj;
                if (ecbVar.isShowing()) {
                    ecbVar.z0(true);
                    return;
                }
                return;
            case 5:
                ((tz3) obj).p0(0);
                return;
            case 6:
                pcb pcbVar = (pcb) obj;
                if (!pcbVar.x) {
                    pcbVar.E = 0.0f;
                    return;
                }
                return;
            case 7:
                sy6.d0(ilc.t0).d(2, null, ((jdb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
            case 8:
                ((dfb) obj).b();
                return;
            case 9:
                au3 au3Var = (au3) obj;
                au3Var.c(au3Var.b);
                au3Var.c = false;
                return;
            case 10:
                ((ojb) obj).run();
                return;
            case 11:
                pn9 pn9Var = (pn9) obj;
                pn9Var.c();
                pn9Var.a(true);
                return;
            case 12:
                ((jfb) obj).a(null);
                return;
            case 13:
                ((qgb) obj).K();
                return;
            case 14:
                xgb xgbVar = (xgb) obj;
                ArrayList arrayList3 = xgbVar.c;
                if (arrayList3 != null) {
                    xgbVar.a.a1 = arrayList3;
                }
                hf8 hf8Var = xgbVar.a;
                long j = xgbVar.b;
                if (hf8Var.c1 != j || hf8Var.a1 != null) {
                    hf8Var.c1 = j;
                    hf8Var.b1();
                    hf8Var.Z0();
                    hf8Var.W0(true);
                    TL_stories.PeerStories peerStories = hf8Var.k0.Q0;
                    egb egbVar = hf8Var.t1;
                    if (peerStories != null) {
                        egbVar.U(peerStories, true);
                        return;
                    }
                    TL_stories.PeerStories x = egbVar.x(j);
                    if (x == null) {
                        x = egbVar.y(j);
                        z = true;
                    }
                    egbVar.U(x, z);
                    return;
                }
                return;
            case 15:
                ((fd6) obj).e(true);
                return;
            case 16:
                ((aib) obj).requestLayout();
                return;
            case 17:
                ajb ajbVar = (ajb) obj;
                xm5 xm5Var = ajbVar.c;
                if (xm5Var != null) {
                    xm5Var.f(true);
                    ajbVar.c = null;
                }
                ajbVar.b(false);
                return;
            case 18:
                yib yibVar = (yib) obj;
                if (yibVar.w) {
                    yibVar.F = true;
                    yibVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    yibVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    yibVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    yibVar.invalidate();
                    return;
                }
                return;
            case 19:
                o61 o61Var = (o61) obj;
                if (o61Var != null) {
                    o61Var.setLoading(false);
                    return;
                }
                return;
            case 20:
                ((akb) ((bca) obj).n).fullScroll(130);
                return;
            case 21:
                ylb ylbVar = (ylb) obj;
                ylbVar.V.onTouchEvent(bm.S());
                ylbVar.U.y(bm.S());
                return;
            case 22:
                zlb zlbVar = (zlb) ((ky4) obj).o0;
                zlbVar.u(true);
                zlbVar.B0.setCameraThumb(zlbVar.z());
                return;
            case 23:
                elb elbVar = (elb) obj;
                zlb zlbVar2 = elbVar.c0;
                if (!zlbVar2.R1 && !zlbVar2.Q1 && zlbVar2.C0 != null && zlbVar2.g0 == 0 && zlbVar2.n1 != null) {
                    if (elbVar.isFrontface()) {
                        i = 2131744270;
                    } else {
                        i = 2131744269;
                    }
                    String M0 = ki6.M0(i, null);
                    xm5 xm5Var2 = zlbVar2.n1;
                    xm5Var2.h = xm5.a(M0, xm5Var2.getTextPaint());
                    zlbVar2.n1.u(M0);
                    zlbVar2.n1.w();
                    oj7.e1().edit().putInt("storysvddualhint", oj7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    return;
                }
                return;
            case 24:
                ((mf0) obj).setVisibility(8);
                return;
            case 25:
                smb smbVar = ((bmb) obj).b;
                try {
                    gmb gmbVar = smbVar.s;
                    if (gmbVar != null) {
                        if (smbVar.b) {
                            bm.E2(gmbVar);
                        } else {
                            smbVar.n.removeView(gmbVar);
                        }
                        smbVar.s = null;
                        smbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 26:
                ((gmb) obj).j0.O(true);
                return;
            case 27:
                hpb hpbVar = (hpb) obj;
                int i2 = hpbVar.a;
                hpbVar.I = null;
                fpb fpbVar = hpbVar.c;
                if (fpbVar != null && fpbVar.getEditField() != null && hpbVar.c.getFieldText() != null) {
                    if (hpbVar.c.a()) {
                        hpbVar.s = false;
                        nib nibVar = hpbVar.d;
                        if (nibVar != null) {
                            nibVar.invalidate();
                            return;
                        }
                        return;
                    }
                    int selectionStart = hpbVar.c.getEditField().getSelectionStart();
                    int selectionEnd = hpbVar.c.getEditField().getSelectionEnd();
                    if (selectionStart != selectionEnd) {
                        hpbVar.s = false;
                        nib nibVar2 = hpbVar.d;
                        if (nibVar2 != null) {
                            nibVar2.invalidate();
                            return;
                        }
                        return;
                    }
                    CharSequence fieldText = hpbVar.c.getFieldText();
                    boolean z2 = fieldText instanceof Spanned;
                    if (z2) {
                        oy3VarArr = (oy3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, oy3.class);
                    } else {
                        oy3VarArr = null;
                    }
                    if (oy3VarArr != null && oy3VarArr.length > 0 && joa.E && ilc.h(i2).p()) {
                        oy3 oy3Var = oy3VarArr[oy3VarArr.length - 1];
                        if (oy3Var != null) {
                            Spanned spanned = (Spanned) fieldText;
                            int spanStart = spanned.getSpanStart(oy3Var);
                            int spanEnd = spanned.getSpanEnd(oy3Var);
                            if (selectionStart == spanEnd) {
                                String substring = fieldText.toString().substring(spanStart, spanEnd);
                                hpbVar.s = true;
                                hpbVar.b();
                                hpbVar.W = oy3Var;
                                hpbVar.c0 = null;
                                hpbVar.b0 = null;
                                String str = hpbVar.K;
                                if (str != null && hpbVar.J == 2 && str.equals(substring) && !hpbVar.y && (arrayList2 = hpbVar.x) != null && !arrayList2.isEmpty()) {
                                    hpbVar.w = false;
                                    hpbVar.b();
                                    nib nibVar3 = hpbVar.d;
                                    if (nibVar3 != null) {
                                        nibVar3.setVisibility(0);
                                        hpbVar.d.invalidate();
                                    }
                                } else {
                                    int i3 = hpbVar.L + 1;
                                    hpbVar.L = i3;
                                    Runnable runnable = hpbVar.N;
                                    if (runnable != null) {
                                        bm.r(runnable);
                                    }
                                    hpbVar.N = new ly8(hpbVar, substring, i3, (byte) 26);
                                    ArrayList arrayList4 = hpbVar.x;
                                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                                        hpbVar.N.run();
                                    } else {
                                        bm.g3(hpbVar.N, 600L);
                                    }
                                }
                                nib nibVar4 = hpbVar.d;
                                if (nibVar4 != null) {
                                    nibVar4.invalidate();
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
                            hpbVar.s = true;
                            hpbVar.b();
                            hpbVar.W = null;
                            String substring2 = fieldText.toString().substring(0, selectionEnd);
                            String str2 = hpbVar.K;
                            if (str2 != null && hpbVar.J == 1 && str2.equals(substring2) && !hpbVar.y && (arrayList = hpbVar.x) != null && !arrayList.isEmpty()) {
                                hpbVar.w = false;
                                hpbVar.b();
                                hpbVar.d.setVisibility(0);
                                hpbVar.a0 = bm.M(10.0f);
                                hpbVar.d.invalidate();
                            } else {
                                int i4 = hpbVar.L + 1;
                                hpbVar.L = i4;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (hpbVar.M != null && Math.abs(currentTimeMillis - hpbVar.O) <= 360) {
                                    hpbVar.O = currentTimeMillis;
                                    G0 = hpbVar.M;
                                } else {
                                    hpbVar.O = currentTimeMillis;
                                    G0 = bm.G0();
                                }
                                String[] strArr = G0;
                                String[] strArr2 = hpbVar.M;
                                if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                    sy6.d0(i2).O(strArr, false);
                                }
                                hpbVar.M = strArr;
                                Runnable runnable2 = hpbVar.N;
                                if (runnable2 != null) {
                                    bm.r(runnable2);
                                    hpbVar.N = null;
                                }
                                hpbVar.N = new sla(hpbVar, strArr, substring2, i4, (byte) 11);
                                ArrayList arrayList5 = hpbVar.x;
                                if (arrayList5 != null && !arrayList5.isEmpty()) {
                                    hpbVar.N.run();
                                } else {
                                    bm.g3(hpbVar.N, 600L);
                                }
                            }
                            nib nibVar5 = hpbVar.d;
                            if (nibVar5 != null) {
                                nibVar5.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    Runnable runnable3 = hpbVar.N;
                    if (runnable3 != null) {
                        bm.r(runnable3);
                        hpbVar.N = null;
                    }
                    hpbVar.s = false;
                    nib nibVar6 = hpbVar.d;
                    if (nibVar6 != null) {
                        nibVar6.invalidate();
                        return;
                    }
                    return;
                }
                hpbVar.s = false;
                hpbVar.w = true;
                nib nibVar7 = hpbVar.d;
                if (nibVar7 != null) {
                    nibVar7.invalidate();
                    return;
                }
                return;
            case 28:
                sqb sqbVar = (sqb) obj;
                sqbVar.L = null;
                sqbVar.b();
                return;
            default:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                return;
        }
    }

    public g8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
