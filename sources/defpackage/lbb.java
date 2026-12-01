package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;
public final class lbb implements Runnable {
    public final byte a;
    public final Object b;

    public lbb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        vw3[] vw3VarArr;
        gm[] gmVarArr;
        String[] G0;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = false;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fab) obj).a(null);
                return;
            case 1:
                ((nbb) obj).K();
                return;
            case 2:
                ubb ubbVar = (ubb) obj;
                ArrayList arrayList3 = ubbVar.c;
                if (arrayList3 != null) {
                    ubbVar.a.p1 = arrayList3;
                }
                ua8 ua8Var = ubbVar.a;
                long j = ubbVar.b;
                if (ua8Var.r1 != j || ua8Var.p1 != null) {
                    ua8Var.r1 = j;
                    ua8Var.h1();
                    ua8Var.f1();
                    ua8Var.c1(true);
                    TL_stories.PeerStories peerStories = ua8Var.z0.Q0;
                    abb abbVar = ua8Var.I1;
                    if (peerStories != null) {
                        abbVar.U(peerStories, true);
                        return;
                    }
                    TL_stories.PeerStories x = abbVar.x(j);
                    if (x == null) {
                        x = abbVar.y(j);
                        z = true;
                    }
                    abbVar.U(x, z);
                    return;
                }
                return;
            case 3:
                ((q96) obj).e(true);
                return;
            case 4:
                ((rcb) obj).requestLayout();
                return;
            case 5:
                sdb sdbVar = (sdb) obj;
                kj5 kj5Var = sdbVar.c;
                if (kj5Var != null) {
                    kj5Var.f(true);
                    sdbVar.c = null;
                }
                sdbVar.b(false);
                return;
            case 6:
                qdb qdbVar = (qdb) obj;
                if (qdbVar.w) {
                    qdbVar.F = true;
                    qdbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    qdbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    qdbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    qdbVar.invalidate();
                    return;
                }
                return;
            case 7:
                o51 o51Var = (o51) obj;
                if (o51Var != null) {
                    o51Var.setLoading(false);
                    return;
                }
                return;
            case 8:
                ((seb) ((s7a) obj).n).fullScroll(130);
                return;
            case 9:
                qgb qgbVar = (qgb) obj;
                qgbVar.n0.onTouchEvent(gl.S());
                qgbVar.m0.W(gl.S());
                return;
            case 10:
                rgb rgbVar = (rgb) ((fw4) obj).o0;
                rgbVar.u(true);
                rgbVar.B0.setCameraThumb(rgbVar.z());
                return;
            case 11:
                wfb wfbVar = (wfb) obj;
                rgb rgbVar2 = wfbVar.c0;
                if (!rgbVar2.R1 && !rgbVar2.Q1 && rgbVar2.C0 != null && rgbVar2.g0 == 0 && rgbVar2.n1 != null) {
                    if (wfbVar.isFrontface()) {
                        i = 2131744359;
                    } else {
                        i = 2131744358;
                    }
                    String M0 = ue6.M0(i, null);
                    kj5 kj5Var2 = rgbVar2.n1;
                    kj5Var2.h = kj5.a(M0, kj5Var2.getTextPaint());
                    rgbVar2.n1.u(M0);
                    rgbVar2.n1.w();
                    fg7.e1().edit().putInt("storysvddualhint", fg7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    return;
                }
                return;
            case 12:
                ((ne0) obj).setVisibility(8);
                return;
            case 13:
                khb khbVar = ((tgb) obj).b;
                try {
                    ygb ygbVar = khbVar.s;
                    if (ygbVar != null) {
                        if (khbVar.b) {
                            gl.C2(ygbVar);
                        } else {
                            khbVar.n.removeView(ygbVar);
                        }
                        khbVar.s = null;
                        khbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 14:
                ((ygb) obj).y0.O(true);
                return;
            case 15:
                zjb zjbVar = (zjb) obj;
                int i3 = zjbVar.a;
                zjbVar.I = null;
                xjb xjbVar = zjbVar.c;
                if (xjbVar != null && xjbVar.getEditField() != null && zjbVar.c.getFieldText() != null) {
                    if (zjbVar.c.a()) {
                        zjbVar.s = false;
                        edb edbVar = zjbVar.d;
                        if (edbVar != null) {
                            edbVar.invalidate();
                            return;
                        }
                        return;
                    }
                    int selectionStart = zjbVar.c.getEditField().getSelectionStart();
                    int selectionEnd = zjbVar.c.getEditField().getSelectionEnd();
                    if (selectionStart != selectionEnd) {
                        zjbVar.s = false;
                        edb edbVar2 = zjbVar.d;
                        if (edbVar2 != null) {
                            edbVar2.invalidate();
                            return;
                        }
                        return;
                    }
                    CharSequence fieldText = zjbVar.c.getFieldText();
                    boolean z2 = fieldText instanceof Spanned;
                    if (z2) {
                        vw3VarArr = (vw3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, vw3.class);
                    } else {
                        vw3VarArr = null;
                    }
                    if (vw3VarArr != null && vw3VarArr.length > 0 && sja.E && yfc.h(i3).p()) {
                        vw3 vw3Var = vw3VarArr[vw3VarArr.length - 1];
                        if (vw3Var != null) {
                            Spanned spanned = (Spanned) fieldText;
                            int spanStart = spanned.getSpanStart(vw3Var);
                            int spanEnd = spanned.getSpanEnd(vw3Var);
                            if (selectionStart == spanEnd) {
                                String substring = fieldText.toString().substring(spanStart, spanEnd);
                                zjbVar.s = true;
                                zjbVar.b();
                                zjbVar.W = vw3Var;
                                zjbVar.c0 = null;
                                zjbVar.b0 = null;
                                String str = zjbVar.K;
                                if (str != null && zjbVar.J == 2 && str.equals(substring) && !zjbVar.y && (arrayList2 = zjbVar.x) != null && !arrayList2.isEmpty()) {
                                    zjbVar.w = false;
                                    zjbVar.b();
                                    edb edbVar3 = zjbVar.d;
                                    if (edbVar3 != null) {
                                        edbVar3.setVisibility(0);
                                        zjbVar.d.invalidate();
                                    }
                                } else {
                                    int i4 = zjbVar.L + 1;
                                    zjbVar.L = i4;
                                    Runnable runnable = zjbVar.N;
                                    if (runnable != null) {
                                        gl.r(runnable);
                                    }
                                    zjbVar.N = new n79(zjbVar, substring, i4, (byte) 22);
                                    ArrayList arrayList4 = zjbVar.x;
                                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                                        zjbVar.N.run();
                                    } else {
                                        gl.e3(zjbVar.N, 600L);
                                    }
                                }
                                edb edbVar4 = zjbVar.d;
                                if (edbVar4 != null) {
                                    edbVar4.invalidate();
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        if (z2) {
                            gmVarArr = (gm[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, gm.class);
                        } else {
                            gmVarArr = null;
                        }
                        if ((gmVarArr == null || gmVarArr.length == 0) && selectionEnd < 52) {
                            zjbVar.s = true;
                            zjbVar.b();
                            zjbVar.W = null;
                            String substring2 = fieldText.toString().substring(0, selectionEnd);
                            String str2 = zjbVar.K;
                            if (str2 != null && zjbVar.J == 1 && str2.equals(substring2) && !zjbVar.y && (arrayList = zjbVar.x) != null && !arrayList.isEmpty()) {
                                zjbVar.w = false;
                                zjbVar.b();
                                zjbVar.d.setVisibility(0);
                                zjbVar.a0 = gl.M(10.0f);
                                zjbVar.d.invalidate();
                            } else {
                                int i5 = zjbVar.L + 1;
                                zjbVar.L = i5;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (zjbVar.M != null && Math.abs(currentTimeMillis - zjbVar.O) <= 360) {
                                    zjbVar.O = currentTimeMillis;
                                    G0 = zjbVar.M;
                                } else {
                                    zjbVar.O = currentTimeMillis;
                                    G0 = gl.G0();
                                }
                                String[] strArr = G0;
                                String[] strArr2 = zjbVar.M;
                                if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                    nv6.d0(i3).O(strArr, false);
                                }
                                zjbVar.M = strArr;
                                Runnable runnable2 = zjbVar.N;
                                if (runnable2 != null) {
                                    gl.r(runnable2);
                                    zjbVar.N = null;
                                }
                                zjbVar.N = new nka(zjbVar, strArr, substring2, i5, (byte) 6);
                                ArrayList arrayList5 = zjbVar.x;
                                if (arrayList5 != null && !arrayList5.isEmpty()) {
                                    zjbVar.N.run();
                                } else {
                                    gl.e3(zjbVar.N, 600L);
                                }
                            }
                            edb edbVar5 = zjbVar.d;
                            if (edbVar5 != null) {
                                edbVar5.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    Runnable runnable3 = zjbVar.N;
                    if (runnable3 != null) {
                        gl.r(runnable3);
                        zjbVar.N = null;
                    }
                    zjbVar.s = false;
                    edb edbVar6 = zjbVar.d;
                    if (edbVar6 != null) {
                        edbVar6.invalidate();
                        return;
                    }
                    return;
                }
                zjbVar.s = false;
                zjbVar.w = true;
                edb edbVar7 = zjbVar.d;
                if (edbVar7 != null) {
                    edbVar7.invalidate();
                    return;
                }
                return;
            case 16:
                klb klbVar = (klb) obj;
                klbVar.L = null;
                klbVar.b();
                return;
            case 17:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                return;
            case 18:
                smb smbVar = (smb) obj;
                tpa tpaVar = smbVar.V;
                if (tpaVar != null && smbVar.b0 != -1) {
                    tpaVar.a();
                    return;
                }
                return;
            case 19:
                dpb dpbVar = (dpb) obj;
                u07 u07Var = dpbVar.b;
                int i6 = yfc.t0;
                dpbVar.c = i6;
                dpbVar.d = gl.b1(fg7.s1(i6).X3, "auto_lastSelectedDialog", 0L);
                dpbVar.e = false;
                dpbVar.f = false;
                dpbVar.g.clear();
                dpbVar.h.b();
                dpbVar.i.b();
                dpbVar.j.b();
                dpbVar.k.b();
                dpbVar.l.b();
                try {
                    u07Var.u0(null);
                    ((h07) u07Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 20:
                kr7.f(((cpb) obj).g.c).k(151, 0);
                return;
            case 21:
                gl.F3(((sqb) obj).s0);
                return;
            case 22:
                nrb nrbVar = (nrb) obj;
                nrbVar.C.invalidate();
                nrbVar.R();
                return;
            case 23:
                ((nrb) ((cv3) obj).c).R();
                return;
            case 24:
                ((prb) obj).a();
                return;
            case 25:
                asb asbVar = (asb) obj;
                asbVar.P = true;
                asbVar.M.onFirstFrameRendered();
                return;
            case 26:
                ArrayList arrayList6 = ((esb) obj).a;
                for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                    ((View) arrayList6.get(i7)).setVisibility(8);
                    if (arrayList6.get(i7) instanceof yc2) {
                        ((yc2) arrayList6.get(i7)).m3(false, false);
                        ((yc2) arrayList6.get(i7)).o3(false, false, false);
                    }
                }
                return;
            case 27:
                Drawable drawable = (Drawable) obj;
                zsb.d = null;
                zsb.O();
                if (!zsb.b) {
                    zsb.i(drawable);
                    zsb.g(drawable);
                }
                kr7.e().k(280, new Object[0]);
                return;
            case 28:
                svb svbVar = (svb) obj;
                svbVar.y = -1;
                while (true) {
                    yc2[] yc2VarArr = svbVar.n;
                    if (i2 < yc2VarArr.length) {
                        yc2 yc2Var = yc2VarArr[i2];
                        if (yc2Var != null) {
                            yc2Var.invalidate();
                        }
                        i2++;
                    } else {
                        return;
                    }
                }
            default:
                zvb zvbVar = (zvb) obj;
                zvbVar.K = null;
                zvbVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(q53.f).start();
                return;
        }
    }
}
