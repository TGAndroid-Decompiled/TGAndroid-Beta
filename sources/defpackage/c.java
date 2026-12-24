package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class c implements dyc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        suc sucVar;
        g71 g71Var = (g71) this.b;
        g71Var.P.dismiss();
        g71Var.H = (String) obj;
        g71Var.I = (TLRPC.InputDocument) obj2;
        g71Var.x = false;
        cn.r(g71Var.e);
        g71Var.n.setSticker(g71Var.H);
        g71Var.n0(true);
        za zaVar = g71Var.a;
        if (zaVar != null && (sucVar = zaVar.j3) != null) {
            sucVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat N0;
        mc1 mc1Var = (mc1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        suc sucVar = (suc) obj2;
        boolean isEmpty = mc1Var.J.isEmpty();
        ArrayList arrayList2 = mc1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            htc c = htc.c(1, 2131231783, xo6.M0(2131749129, null));
            c.r = true;
            arrayList.add(c);
            if (!mc1Var.getUserConfig().a0 && !mc1Var.getMessagesController().J3()) {
                htc c2 = htc.c(2, 2131231777, xo6.M0(2131749100, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(htc.E(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = mc1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (N0 = mc1Var.getMessagesController().N0(l)) != null) {
                    pb1 pb1Var = new pb1(mc1Var, (byte) 0);
                    int i3 = kc1.b;
                    htc M = htc.M(kc1.class);
                    M.H = N0;
                    M.E = pb1Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(htc.E(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                jc1 jc1Var = (jc1) obj4;
                s sVar = new s(mc1Var, jc1Var, (byte) 29);
                int i4 = hc1.b;
                htc M2 = htc.M(hc1.class);
                M2.H = jc1Var;
                M2.E = sVar;
                M2.N(mc1Var.m0(jc1Var.c));
                arrayList.add(M2);
            }
            if (!mc1Var.I) {
                arrayList.add(htc.q(-1, 8));
                arrayList.add(htc.q(-2, 8));
                arrayList.add(htc.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        te1 te1Var = (te1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = te1Var.M;
        RectF rectF = te1Var.C0;
        ne1 ne1Var = te1Var.f;
        if (te1Var.g()) {
            if (te1Var.K == null) {
                runnable.run();
                return;
            }
            t04 editText = ne1Var.getEditText();
            canvas.translate(-editText.t0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, te1Var.K.getWidth(), te1Var.K.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, te1Var.K.getWidth(), te1Var.K.getHeight() - 1);
            te1Var.h(te1Var.T, canvas, rectF, 0.0f, true, (-ne1Var.getX()) - editText.getPaddingLeft(), ((-ne1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(te1Var.K, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = te1Var.T.c(1.0f);
        t04 editText2 = ne1Var.getEditText();
        if (c != null) {
            i = -1;
        } else {
            i = -2130706433;
        }
        editText2.setHintColor(i);
        if (c == null) {
            runnable.run();
            return;
        }
        t04 editText3 = ne1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((rj1) this.b).L0((ArrayList) obj, (suc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        ykb ykbVar;
        pm1 pm1Var = (pm1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        suc sucVar = (suc) obj2;
        pm1Var.U0 = -1;
        TLRPC.Chat N0 = pq7.v1(pm1Var.r0).N0(Long.valueOf(-pm1Var.s0));
        TLRPC.ChatFull O0 = pq7.v1(pm1Var.r0).O0(-pm1Var.s0);
        if (O0 != null) {
            i = O0.stats_dc;
        } else {
            i = -1;
        }
        if (pm1Var.e1) {
            arrayList.add(htc.g(pm1Var.v0));
            ykb ykbVar2 = pm1Var.o1;
            if (ykbVar2 != null && !ykbVar2.l) {
                arrayList.add(htc.h(5, i, ykbVar2));
                arrayList.add(htc.D(-1, null));
            }
            ykb ykbVar3 = pm1Var.p1;
            if (ykbVar3 != null && !ykbVar3.l) {
                arrayList.add(htc.h(2, i, ykbVar3));
                arrayList.add(htc.D(-2, null));
            }
        }
        if (pm1Var.f1 && (ykbVar = pm1Var.q1) != null && !ykbVar.l) {
            arrayList.add(htc.h(2, i, ykbVar));
            arrayList.add(htc.D(-3, null));
        }
        if (pm1Var.r1) {
            arrayList.add(htc.b(xo6.M0(2131748016, null)));
            arrayList.add(htc.w(pm1Var.s1));
            arrayList.add(htc.w(pm1Var.t1));
            arrayList.add(htc.w(pm1Var.u1));
            arrayList.add(htc.D(-4, pm1Var.x0));
        }
        if (N0 != null && N0.creator) {
            if (pm1Var.e1) {
                arrayList.add(htc.b(xo6.M0(2131748037, null)));
                arrayList.add(htc.k(pm1Var.z0));
                arrayList.add(htc.D(-5, pm1Var.w0));
                int f = pq7.v1(pm1Var.r0).r4.i2.f();
                String M0 = xo6.M0(2131747996, null);
                boolean z = false;
                if (pm1Var.u0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    pr2 pr2Var = new pr2(0, new ud(i2, null, context, false));
                    pr2Var.s = cn.M(1.0f);
                    spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                htc i3 = htc.i(1, M0);
                if (pm1Var.u0 >= f && pm1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(htc.D(-8, xo6.M0(2131747995, null)));
            }
            if (pm1Var.f1) {
                arrayList.add(htc.b(xo6.M0(2131748004, null)));
                arrayList.add(htc.j(3, pm1Var.F0));
                arrayList.add(htc.D(-6, pm1Var.y0));
            }
        }
        if (hh2.V(pq7.v1(pm1Var.r0).N0(Long.valueOf(-pm1Var.s0))) && pq7.v1(pm1Var.r0).r4.R2.f) {
            arrayList.add(bc.i(4, l8c.u0(l8c.dk, pm1Var.q0), jd2.i0(xo6.M0(2131752411, null)), xo6.M0(2131752412, null)));
            arrayList.add(htc.D(-7, null));
        }
        if (pm1Var.d1.a()) {
            pm1Var.U0 = arrayList.size();
            arrayList.add(htc.n(pm1Var.W0, -2));
            return;
        }
        arrayList.add(htc.D(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        jm1 jm1Var = (jm1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        suc sucVar = (suc) obj2;
        lm1 lm1Var = jm1Var.f;
        int i = jm1Var.d;
        int i2 = lm1.H;
        if (i == 0) {
            arrayList = lm1Var.s;
        } else {
            arrayList = lm1Var.r;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = wib.b;
            htc M = htc.M(wib.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList2.add(M);
        }
        if (i == 0) {
            str = lm1Var.w;
        } else {
            str = lm1Var.n;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(htc.q(arrayList2.size(), 7));
            arrayList2.add(htc.q(arrayList2.size(), 7));
            arrayList2.add(htc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).z0((Canvas) obj, (cyc) obj2);
    }

    private final void i(java.lang.Object r21, java.lang.Object r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.i(java.lang.Object, java.lang.Object):void");
    }

    private final void j(Object obj, Object obj2) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((Runnable) obj2).run();
        ((ChatAttachAlertPhotoLayout) this.b).setStarsPrice(((Long) obj).longValue());
    }

    @Override
    public final void a(java.lang.Object r36, java.lang.Object r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.a(java.lang.Object, java.lang.Object):void");
    }
}
