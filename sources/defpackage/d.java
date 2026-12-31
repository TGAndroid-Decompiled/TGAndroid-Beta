package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class d implements rjf {
    public final byte a;
    public final Object b;

    public d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        kgf kgfVar;
        m51 m51Var = (m51) this.b;
        m51Var.P.dismiss();
        m51Var.H = (String) obj;
        m51Var.I = (c1c) obj2;
        m51Var.x = false;
        pm.r(m51Var.e);
        m51Var.n.setSticker(m51Var.H);
        m51Var.n0(true);
        za zaVar = m51Var.a;
        if (zaVar != null && (kgfVar = zaVar.j3) != null) {
            kgfVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        iqb O0;
        la1 la1Var = (la1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kgf kgfVar = (kgf) obj2;
        boolean isEmpty = la1Var.J.isEmpty();
        ArrayList arrayList2 = la1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            aff c = aff.c(1, 2131231783, rf6.M0(2131749132, null));
            c.r = true;
            arrayList.add(c);
            if (!la1Var.getUserConfig().a0 && !la1Var.getMessagesController().I3()) {
                aff c2 = aff.c(2, 2131231777, rf6.M0(2131749103, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(aff.E(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = la1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (O0 = la1Var.getMessagesController().O0(l)) != null) {
                    r91 r91Var = new r91(la1Var, (byte) 0);
                    int i3 = ja1.b;
                    aff M = aff.M(ja1.class);
                    M.H = O0;
                    M.E = r91Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(aff.E(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                ia1 ia1Var = (ia1) obj4;
                s sVar = new s(la1Var, ia1Var, (byte) 29);
                int i4 = ga1.b;
                aff M2 = aff.M(ga1.class);
                M2.H = ia1Var;
                M2.E = sVar;
                M2.N(la1Var.m0(ia1Var.c));
                arrayList.add(M2);
            }
            if (!la1Var.I) {
                arrayList.add(aff.q(-1, 8));
                arrayList.add(aff.q(-2, 8));
                arrayList.add(aff.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        qc1 qc1Var = (qc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = qc1Var.M;
        RectF rectF = qc1Var.C0;
        lc1 lc1Var = qc1Var.f;
        if (qc1Var.g()) {
            if (qc1Var.K == null) {
                runnable.run();
                return;
            }
            xv3 editText = lc1Var.getEditText();
            canvas.translate(-editText.t0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, qc1Var.K.getWidth(), qc1Var.K.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, qc1Var.K.getWidth(), qc1Var.K.getHeight() - 1);
            qc1Var.h(qc1Var.T, canvas, rectF, 0.0f, true, (-lc1Var.getX()) - editText.getPaddingLeft(), ((-lc1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(qc1Var.K, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = qc1Var.T.c(1.0f);
        xv3 editText2 = lc1Var.getEditText();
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
        xv3 editText3 = lc1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((mh1) this.b).L0((ArrayList) obj, (kgf) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        g4b g4bVar;
        gk1 gk1Var = (gk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kgf kgfVar = (kgf) obj2;
        gk1Var.U0 = -1;
        iqb O0 = gg7.w1(gk1Var.r0).O0(Long.valueOf(-gk1Var.s0));
        lqb P0 = gg7.w1(gk1Var.r0).P0(-gk1Var.s0);
        if (P0 != null) {
            i = P0.stats_dc;
        } else {
            i = -1;
        }
        if (gk1Var.e1) {
            arrayList.add(aff.g(gk1Var.v0));
            g4b g4bVar2 = gk1Var.o1;
            if (g4bVar2 != null && !g4bVar2.l) {
                arrayList.add(aff.h(5, i, g4bVar2));
                arrayList.add(aff.D(-1, null));
            }
            g4b g4bVar3 = gk1Var.p1;
            if (g4bVar3 != null && !g4bVar3.l) {
                arrayList.add(aff.h(2, i, g4bVar3));
                arrayList.add(aff.D(-2, null));
            }
        }
        if (gk1Var.f1 && (g4bVar = gk1Var.q1) != null && !g4bVar.l) {
            arrayList.add(aff.h(2, i, g4bVar));
            arrayList.add(aff.D(-3, null));
        }
        if (gk1Var.r1) {
            arrayList.add(aff.b(rf6.M0(2131747986, null)));
            arrayList.add(aff.w(gk1Var.s1));
            arrayList.add(aff.w(gk1Var.t1));
            arrayList.add(aff.w(gk1Var.u1));
            arrayList.add(aff.D(-4, gk1Var.x0));
        }
        if (O0 != null && O0.creator) {
            if (gk1Var.e1) {
                arrayList.add(aff.b(rf6.M0(2131748007, null)));
                arrayList.add(aff.k(gk1Var.z0));
                arrayList.add(aff.D(-5, gk1Var.w0));
                int f = gg7.w1(gk1Var.r0).r4.l2.f();
                String M0 = rf6.M0(2131747966, null);
                boolean z = false;
                if (gk1Var.u0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    fn2 fn2Var = new fn2(0, new sd(i2, null, context, false));
                    fn2Var.s = pm.M(1.0f);
                    spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                aff i3 = aff.i(1, M0);
                if (gk1Var.u0 >= f && gk1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(aff.D(-8, rf6.M0(2131747965, null)));
            }
            if (gk1Var.f1) {
                arrayList.add(aff.b(rf6.M0(2131747974, null)));
                arrayList.add(aff.j(3, gk1Var.F0));
                arrayList.add(aff.D(-6, gk1Var.y0));
            }
        }
        if (gd2.V(gg7.w1(gk1Var.r0).O0(Long.valueOf(-gk1Var.s0))) && gg7.w1(gk1Var.r0).r4.U2.f) {
            arrayList.add(bc.i(4, ave.u0(ave.dk, gk1Var.q0), u92.i0(rf6.M0(2131752411, null)), rf6.M0(2131752412, null)));
            arrayList.add(aff.D(-7, null));
        }
        if (gk1Var.d1.a()) {
            gk1Var.U0 = arrayList.size();
            arrayList.add(aff.n(gk1Var.W0, -2));
            return;
        }
        arrayList.add(aff.D(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        bk1 bk1Var = (bk1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        kgf kgfVar = (kgf) obj2;
        dk1 dk1Var = bk1Var.f;
        int i = bk1Var.d;
        int i2 = dk1.H;
        if (i == 0) {
            arrayList = dk1Var.s;
        } else {
            arrayList = dk1Var.r;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = g2b.b;
            aff M = aff.M(g2b.class);
            M.H = (kyc) obj3;
            M.r = true;
            arrayList2.add(M);
        }
        if (i == 0) {
            str = dk1Var.w;
        } else {
            str = dk1Var.n;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(aff.q(arrayList2.size(), 7));
            arrayList2.add(aff.q(arrayList2.size(), 7));
            arrayList2.add(aff.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).y0((Canvas) obj, (qjf) obj2);
    }

    private final void i(java.lang.Object r21, java.lang.Object r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d.i(java.lang.Object, java.lang.Object):void");
    }

    private final void j(Object obj, Object obj2) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((Runnable) obj2).run();
        ((ChatAttachAlertPhotoLayout) this.b).setStarsPrice(((Long) obj).longValue());
    }

    @Override
    public final void a(java.lang.Object r36, java.lang.Object r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d.a(java.lang.Object, java.lang.Object):void");
    }
}
