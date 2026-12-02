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
public final class pbb implements Runnable {
    public final byte a;
    public final Object b;

    public pbb(Object obj, byte b) {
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
                ((jab) obj).a(null);
                return;
            case 1:
                ((rbb) obj).K();
                return;
            case 2:
                ybb ybbVar = (ybb) obj;
                ArrayList arrayList3 = ybbVar.c;
                if (arrayList3 != null) {
                    ybbVar.a.p1 = arrayList3;
                }
                ya8 ya8Var = ybbVar.a;
                long j = ybbVar.b;
                if (ya8Var.r1 != j || ya8Var.p1 != null) {
                    ya8Var.r1 = j;
                    ya8Var.h1();
                    ya8Var.f1();
                    ya8Var.c1(true);
                    TL_stories.PeerStories peerStories = ya8Var.z0.Q0;
                    ebb ebbVar = ya8Var.I1;
                    if (peerStories != null) {
                        ebbVar.U(peerStories, true);
                        return;
                    }
                    TL_stories.PeerStories x = ebbVar.x(j);
                    if (x == null) {
                        x = ebbVar.y(j);
                        z = true;
                    }
                    ebbVar.U(x, z);
                    return;
                }
                return;
            case 3:
                ((q96) obj).e(true);
                return;
            case 4:
                ((vcb) obj).requestLayout();
                return;
            case 5:
                wdb wdbVar = (wdb) obj;
                kj5 kj5Var = wdbVar.c;
                if (kj5Var != null) {
                    kj5Var.f(true);
                    wdbVar.c = null;
                }
                wdbVar.b(false);
                return;
            case 6:
                udb udbVar = (udb) obj;
                if (udbVar.w) {
                    udbVar.F = true;
                    udbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    udbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    udbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    udbVar.invalidate();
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
                ((web) ((w7a) obj).n).fullScroll(130);
                return;
            case 9:
                ugb ugbVar = (ugb) obj;
                ugbVar.n0.onTouchEvent(gl.S());
                ugbVar.m0.W(gl.S());
                return;
            case 10:
                vgb vgbVar = (vgb) ((fw4) obj).o0;
                vgbVar.u(true);
                vgbVar.B0.setCameraThumb(vgbVar.z());
                return;
            case 11:
                agb agbVar = (agb) obj;
                vgb vgbVar2 = agbVar.c0;
                if (!vgbVar2.R1 && !vgbVar2.Q1 && vgbVar2.C0 != null && vgbVar2.g0 == 0 && vgbVar2.n1 != null) {
                    if (agbVar.isFrontface()) {
                        i = 2131744354;
                    } else {
                        i = 2131744353;
                    }
                    String M0 = ue6.M0(i, null);
                    kj5 kj5Var2 = vgbVar2.n1;
                    kj5Var2.h = kj5.a(M0, kj5Var2.getTextPaint());
                    vgbVar2.n1.u(M0);
                    vgbVar2.n1.w();
                    fg7.e1().edit().putInt("storysvddualhint", fg7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    return;
                }
                return;
            case 12:
                ((ne0) obj).setVisibility(8);
                return;
            case 13:
                ohb ohbVar = ((xgb) obj).b;
                try {
                    chb chbVar = ohbVar.s;
                    if (chbVar != null) {
                        if (ohbVar.b) {
                            gl.C2(chbVar);
                        } else {
                            ohbVar.n.removeView(chbVar);
                        }
                        ohbVar.s = null;
                        ohbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 14:
                ((chb) obj).y0.O(true);
                return;
            case 15:
                dkb dkbVar = (dkb) obj;
                int i3 = dkbVar.a;
                dkbVar.I = null;
                bkb bkbVar = dkbVar.c;
                if (bkbVar != null && bkbVar.getEditField() != null && dkbVar.c.getFieldText() != null) {
                    if (dkbVar.c.a()) {
                        dkbVar.s = false;
                        idb idbVar = dkbVar.d;
                        if (idbVar != null) {
                            idbVar.invalidate();
                            return;
                        }
                        return;
                    }
                    int selectionStart = dkbVar.c.getEditField().getSelectionStart();
                    int selectionEnd = dkbVar.c.getEditField().getSelectionEnd();
                    if (selectionStart != selectionEnd) {
                        dkbVar.s = false;
                        idb idbVar2 = dkbVar.d;
                        if (idbVar2 != null) {
                            idbVar2.invalidate();
                            return;
                        }
                        return;
                    }
                    CharSequence fieldText = dkbVar.c.getFieldText();
                    boolean z2 = fieldText instanceof Spanned;
                    if (z2) {
                        vw3VarArr = (vw3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, vw3.class);
                    } else {
                        vw3VarArr = null;
                    }
                    if (vw3VarArr != null && vw3VarArr.length > 0 && wja.E && dgc.h(i3).p()) {
                        vw3 vw3Var = vw3VarArr[vw3VarArr.length - 1];
                        if (vw3Var != null) {
                            Spanned spanned = (Spanned) fieldText;
                            int spanStart = spanned.getSpanStart(vw3Var);
                            int spanEnd = spanned.getSpanEnd(vw3Var);
                            if (selectionStart == spanEnd) {
                                String substring = fieldText.toString().substring(spanStart, spanEnd);
                                dkbVar.s = true;
                                dkbVar.b();
                                dkbVar.W = vw3Var;
                                dkbVar.c0 = null;
                                dkbVar.b0 = null;
                                String str = dkbVar.K;
                                if (str != null && dkbVar.J == 2 && str.equals(substring) && !dkbVar.y && (arrayList2 = dkbVar.x) != null && !arrayList2.isEmpty()) {
                                    dkbVar.w = false;
                                    dkbVar.b();
                                    idb idbVar3 = dkbVar.d;
                                    if (idbVar3 != null) {
                                        idbVar3.setVisibility(0);
                                        dkbVar.d.invalidate();
                                    }
                                } else {
                                    int i4 = dkbVar.L + 1;
                                    dkbVar.L = i4;
                                    Runnable runnable = dkbVar.N;
                                    if (runnable != null) {
                                        gl.r(runnable);
                                    }
                                    dkbVar.N = new z39(dkbVar, substring, i4, (byte) 23);
                                    ArrayList arrayList4 = dkbVar.x;
                                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                                        dkbVar.N.run();
                                    } else {
                                        gl.e3(dkbVar.N, 600L);
                                    }
                                }
                                idb idbVar4 = dkbVar.d;
                                if (idbVar4 != null) {
                                    idbVar4.invalidate();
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
                            dkbVar.s = true;
                            dkbVar.b();
                            dkbVar.W = null;
                            String substring2 = fieldText.toString().substring(0, selectionEnd);
                            String str2 = dkbVar.K;
                            if (str2 != null && dkbVar.J == 1 && str2.equals(substring2) && !dkbVar.y && (arrayList = dkbVar.x) != null && !arrayList.isEmpty()) {
                                dkbVar.w = false;
                                dkbVar.b();
                                dkbVar.d.setVisibility(0);
                                dkbVar.a0 = gl.M(10.0f);
                                dkbVar.d.invalidate();
                            } else {
                                int i5 = dkbVar.L + 1;
                                dkbVar.L = i5;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (dkbVar.M != null && Math.abs(currentTimeMillis - dkbVar.O) <= 360) {
                                    dkbVar.O = currentTimeMillis;
                                    G0 = dkbVar.M;
                                } else {
                                    dkbVar.O = currentTimeMillis;
                                    G0 = gl.G0();
                                }
                                String[] strArr = G0;
                                String[] strArr2 = dkbVar.M;
                                if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                    nv6.d0(i3).O(strArr, false);
                                }
                                dkbVar.M = strArr;
                                Runnable runnable2 = dkbVar.N;
                                if (runnable2 != null) {
                                    gl.r(runnable2);
                                    dkbVar.N = null;
                                }
                                dkbVar.N = new dka(dkbVar, strArr, substring2, i5, (byte) 7);
                                ArrayList arrayList5 = dkbVar.x;
                                if (arrayList5 != null && !arrayList5.isEmpty()) {
                                    dkbVar.N.run();
                                } else {
                                    gl.e3(dkbVar.N, 600L);
                                }
                            }
                            idb idbVar5 = dkbVar.d;
                            if (idbVar5 != null) {
                                idbVar5.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    Runnable runnable3 = dkbVar.N;
                    if (runnable3 != null) {
                        gl.r(runnable3);
                        dkbVar.N = null;
                    }
                    dkbVar.s = false;
                    idb idbVar6 = dkbVar.d;
                    if (idbVar6 != null) {
                        idbVar6.invalidate();
                        return;
                    }
                    return;
                }
                dkbVar.s = false;
                dkbVar.w = true;
                idb idbVar7 = dkbVar.d;
                if (idbVar7 != null) {
                    idbVar7.invalidate();
                    return;
                }
                return;
            case 16:
                olb olbVar = (olb) obj;
                olbVar.L = null;
                olbVar.b();
                return;
            case 17:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                return;
            case 18:
                wmb wmbVar = (wmb) obj;
                xpa xpaVar = wmbVar.V;
                if (xpaVar != null && wmbVar.b0 != -1) {
                    xpaVar.a();
                    return;
                }
                return;
            case 19:
                ipb ipbVar = (ipb) obj;
                u07 u07Var = ipbVar.b;
                int i6 = dgc.t0;
                ipbVar.c = i6;
                ipbVar.d = gl.b1(fg7.s1(i6).X3, "auto_lastSelectedDialog", 0L);
                ipbVar.e = false;
                ipbVar.f = false;
                ipbVar.g.clear();
                ipbVar.h.b();
                ipbVar.i.b();
                ipbVar.j.b();
                ipbVar.k.b();
                ipbVar.l.b();
                try {
                    u07Var.u0(null);
                    ((h07) u07Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 20:
                or7.f(((hpb) obj).g.c).k(151, 0);
                return;
            case 21:
                gl.F3(((xqb) obj).s0);
                return;
            case 22:
                srb srbVar = (srb) obj;
                srbVar.C.invalidate();
                srbVar.R();
                return;
            case 23:
                ((srb) ((cv3) obj).c).R();
                return;
            case 24:
                ((urb) obj).a();
                return;
            case 25:
                fsb fsbVar = (fsb) obj;
                fsbVar.P = true;
                fsbVar.M.onFirstFrameRendered();
                return;
            case 26:
                ArrayList arrayList6 = ((jsb) obj).a;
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
                etb.d = null;
                etb.O();
                if (!etb.b) {
                    etb.i(drawable);
                    etb.g(drawable);
                }
                or7.e().k(280, new Object[0]);
                return;
            case 28:
                xvb xvbVar = (xvb) obj;
                xvbVar.y = -1;
                while (true) {
                    yc2[] yc2VarArr = xvbVar.n;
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
                ewb ewbVar = (ewb) obj;
                ewbVar.K = null;
                ewbVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(q53.f).start();
                return;
        }
    }
}
