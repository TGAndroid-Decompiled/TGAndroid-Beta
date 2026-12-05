package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;
public final class icb implements Runnable {
    public final byte a;
    public final Object b;

    public icb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        rx3[] rx3VarArr;
        pm[] pmVarArr;
        String[] G0;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((lcb) obj).b();
                return;
            case 1:
                dt3 dt3Var = (dt3) obj;
                dt3Var.c(dt3Var.b);
                dt3Var.c = false;
                return;
            case 2:
                ((rgb) obj).run();
                return;
            case 3:
                il9 il9Var = (il9) obj;
                il9Var.c();
                il9Var.a(true);
                return;
            case 4:
                ((rcb) obj).a(null);
                return;
            case 5:
                ((zdb) obj).K();
                return;
            case 6:
                geb gebVar = (geb) obj;
                ArrayList arrayList3 = gebVar.c;
                if (arrayList3 != null) {
                    gebVar.a.t1 = arrayList3;
                }
                wc8 wc8Var = gebVar.a;
                long j = gebVar.b;
                if (wc8Var.v1 != j || wc8Var.t1 != null) {
                    wc8Var.v1 = j;
                    wc8Var.j1();
                    wc8Var.h1();
                    wc8Var.e1(true);
                    TL_stories.PeerStories peerStories = wc8Var.D0.Q0;
                    mdb mdbVar = wc8Var.M1;
                    if (peerStories != null) {
                        mdbVar.U(peerStories, true);
                        return;
                    }
                    TL_stories.PeerStories x = mdbVar.x(j);
                    if (x == null) {
                        x = mdbVar.y(j);
                        z = true;
                    }
                    mdbVar.U(x, z);
                    return;
                }
                return;
            case 7:
                ((va6) obj).e(true);
                return;
            case 8:
                ((dfb) obj).requestLayout();
                return;
            case 9:
                dgb dgbVar = (dgb) obj;
                ok5 ok5Var = dgbVar.c;
                if (ok5Var != null) {
                    ok5Var.f(true);
                    dgbVar.c = null;
                }
                dgbVar.b(false);
                return;
            case 10:
                bgb bgbVar = (bgb) obj;
                if (bgbVar.w) {
                    bgbVar.F = true;
                    bgbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    bgbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    bgbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    bgbVar.invalidate();
                    return;
                }
                return;
            case 11:
                b61 b61Var = (b61) obj;
                if (b61Var != null) {
                    b61Var.setLoading(false);
                    return;
                }
                return;
            case 12:
                ((chb) ((s9a) obj).n).fullScroll(130);
                return;
            case 13:
                ajb ajbVar = (ajb) obj;
                ajbVar.r0.onTouchEvent(pl.S());
                ajbVar.q0.E(pl.S());
                return;
            case 14:
                bjb bjbVar = (bjb) ((jx4) obj).o0;
                bjbVar.u(true);
                bjbVar.B0.setCameraThumb(bjbVar.z());
                return;
            case 15:
                gib gibVar = (gib) obj;
                bjb bjbVar2 = gibVar.c0;
                if (!bjbVar2.R1 && !bjbVar2.Q1 && bjbVar2.C0 != null && bjbVar2.g0 == 0 && bjbVar2.n1 != null) {
                    if (gibVar.isFrontface()) {
                        i = 2131744308;
                    } else {
                        i = 2131744307;
                    }
                    String M0 = ag6.M0(i, null);
                    ok5 ok5Var2 = bjbVar2.n1;
                    ok5Var2.h = ok5.a(M0, ok5Var2.getTextPaint());
                    bjbVar2.n1.u(M0);
                    bjbVar2.n1.w();
                    kh7.e1().edit().putInt("storysvddualhint", kh7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    return;
                }
                return;
            case 16:
                ((bf0) obj).setVisibility(8);
                return;
            case 17:
                ujb ujbVar = ((djb) obj).b;
                try {
                    ijb ijbVar = ujbVar.s;
                    if (ijbVar != null) {
                        if (ujbVar.b) {
                            pl.D2(ijbVar);
                        } else {
                            ujbVar.n.removeView(ijbVar);
                        }
                        ujbVar.s = null;
                        ujbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 18:
                ((ijb) obj).C0.O(true);
                return;
            case 19:
                jmb jmbVar = (jmb) obj;
                int i2 = jmbVar.a;
                jmbVar.I = null;
                hmb hmbVar = jmbVar.c;
                if (hmbVar != null && hmbVar.getEditField() != null && jmbVar.c.getFieldText() != null) {
                    if (jmbVar.c.a()) {
                        jmbVar.s = false;
                        qfb qfbVar = jmbVar.d;
                        if (qfbVar != null) {
                            qfbVar.invalidate();
                            return;
                        }
                        return;
                    }
                    int selectionStart = jmbVar.c.getEditField().getSelectionStart();
                    int selectionEnd = jmbVar.c.getEditField().getSelectionEnd();
                    if (selectionStart != selectionEnd) {
                        jmbVar.s = false;
                        qfb qfbVar2 = jmbVar.d;
                        if (qfbVar2 != null) {
                            qfbVar2.invalidate();
                            return;
                        }
                        return;
                    }
                    CharSequence fieldText = jmbVar.c.getFieldText();
                    boolean z2 = fieldText instanceof Spanned;
                    if (z2) {
                        rx3VarArr = (rx3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, rx3.class);
                    } else {
                        rx3VarArr = null;
                    }
                    if (rx3VarArr != null && rx3VarArr.length > 0 && tla.D && nic.h(i2).p()) {
                        rx3 rx3Var = rx3VarArr[rx3VarArr.length - 1];
                        if (rx3Var != null) {
                            Spanned spanned = (Spanned) fieldText;
                            int spanStart = spanned.getSpanStart(rx3Var);
                            int spanEnd = spanned.getSpanEnd(rx3Var);
                            if (selectionStart == spanEnd) {
                                String substring = fieldText.toString().substring(spanStart, spanEnd);
                                jmbVar.s = true;
                                jmbVar.b();
                                jmbVar.W = rx3Var;
                                jmbVar.c0 = null;
                                jmbVar.b0 = null;
                                String str = jmbVar.K;
                                if (str != null && jmbVar.J == 2 && str.equals(substring) && !jmbVar.y && (arrayList2 = jmbVar.x) != null && !arrayList2.isEmpty()) {
                                    jmbVar.w = false;
                                    jmbVar.b();
                                    qfb qfbVar3 = jmbVar.d;
                                    if (qfbVar3 != null) {
                                        qfbVar3.setVisibility(0);
                                        jmbVar.d.invalidate();
                                    }
                                } else {
                                    int i3 = jmbVar.L + 1;
                                    jmbVar.L = i3;
                                    Runnable runnable = jmbVar.N;
                                    if (runnable != null) {
                                        pl.r(runnable);
                                    }
                                    jmbVar.N = new a69(jmbVar, substring, i3, (byte) 23);
                                    ArrayList arrayList4 = jmbVar.x;
                                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                                        jmbVar.N.run();
                                    } else {
                                        pl.f3(jmbVar.N, 600L);
                                    }
                                }
                                qfb qfbVar4 = jmbVar.d;
                                if (qfbVar4 != null) {
                                    qfbVar4.invalidate();
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        if (z2) {
                            pmVarArr = (pm[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, pm.class);
                        } else {
                            pmVarArr = null;
                        }
                        if ((pmVarArr == null || pmVarArr.length == 0) && selectionEnd < 52) {
                            jmbVar.s = true;
                            jmbVar.b();
                            jmbVar.W = null;
                            String substring2 = fieldText.toString().substring(0, selectionEnd);
                            String str2 = jmbVar.K;
                            if (str2 != null && jmbVar.J == 1 && str2.equals(substring2) && !jmbVar.y && (arrayList = jmbVar.x) != null && !arrayList.isEmpty()) {
                                jmbVar.w = false;
                                jmbVar.b();
                                jmbVar.d.setVisibility(0);
                                jmbVar.a0 = pl.M(10.0f);
                                jmbVar.d.invalidate();
                            } else {
                                int i4 = jmbVar.L + 1;
                                jmbVar.L = i4;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (jmbVar.M != null && Math.abs(currentTimeMillis - jmbVar.O) <= 360) {
                                    jmbVar.O = currentTimeMillis;
                                    G0 = jmbVar.M;
                                } else {
                                    jmbVar.O = currentTimeMillis;
                                    G0 = pl.G0();
                                }
                                String[] strArr = G0;
                                String[] strArr2 = jmbVar.M;
                                if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                    sw6.d0(i2).O(strArr, false);
                                }
                                jmbVar.M = strArr;
                                Runnable runnable2 = jmbVar.N;
                                if (runnable2 != null) {
                                    pl.r(runnable2);
                                    jmbVar.N = null;
                                }
                                jmbVar.N = new ama(jmbVar, strArr, substring2, i4, (byte) 7);
                                ArrayList arrayList5 = jmbVar.x;
                                if (arrayList5 != null && !arrayList5.isEmpty()) {
                                    jmbVar.N.run();
                                } else {
                                    pl.f3(jmbVar.N, 600L);
                                }
                            }
                            qfb qfbVar5 = jmbVar.d;
                            if (qfbVar5 != null) {
                                qfbVar5.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    Runnable runnable3 = jmbVar.N;
                    if (runnable3 != null) {
                        pl.r(runnable3);
                        jmbVar.N = null;
                    }
                    jmbVar.s = false;
                    qfb qfbVar6 = jmbVar.d;
                    if (qfbVar6 != null) {
                        qfbVar6.invalidate();
                        return;
                    }
                    return;
                }
                jmbVar.s = false;
                jmbVar.w = true;
                qfb qfbVar7 = jmbVar.d;
                if (qfbVar7 != null) {
                    qfbVar7.invalidate();
                    return;
                }
                return;
            case 20:
                unb unbVar = (unb) obj;
                unbVar.L = null;
                unbVar.b();
                return;
            case 21:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                return;
            case 22:
                cpb cpbVar = (cpb) obj;
                tra traVar = cpbVar.V;
                if (traVar != null && cpbVar.b0 != -1) {
                    traVar.a();
                    return;
                }
                return;
            case 23:
                orb orbVar = (orb) obj;
                z17 z17Var = orbVar.b;
                int i5 = nic.t0;
                orbVar.c = i5;
                orbVar.d = pl.c1(kh7.s1(i5).Z3, "auto_lastSelectedDialog", 0L);
                orbVar.e = false;
                orbVar.f = false;
                orbVar.g.clear();
                orbVar.h.b();
                orbVar.i.b();
                orbVar.j.b();
                orbVar.k.b();
                orbVar.l.b();
                try {
                    z17Var.v0(null);
                    ((m17) z17Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 24:
                rt7.f(((nrb) obj).g.c).k(153, 0);
                return;
            case 25:
                pl.G3(((dtb) obj).s0);
                return;
            case 26:
                ytb ytbVar = (ytb) obj;
                ytbVar.C.invalidate();
                ytbVar.R();
                return;
            case 27:
                ((ytb) ((yv3) obj).c).R();
                return;
            case 28:
                ((aub) obj).a();
                return;
            default:
                lub lubVar = (lub) obj;
                lubVar.P = true;
                lubVar.M.onFirstFrameRendered();
                return;
        }
    }
}
