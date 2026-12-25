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
public final class c implements vwc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        jtc jtcVar;
        e71 e71Var = (e71) this.b;
        e71Var.P.dismiss();
        e71Var.H = (String) obj;
        e71Var.I = (TLRPC.InputDocument) obj2;
        e71Var.x = false;
        cn.r(e71Var.e);
        e71Var.n.setSticker(e71Var.H);
        e71Var.n0(true);
        za zaVar = e71Var.a;
        if (zaVar != null && (jtcVar = zaVar.j3) != null) {
            jtcVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat O0;
        kc1 kc1Var = (kc1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jtc jtcVar = (jtc) obj2;
        boolean isEmpty = kc1Var.J.isEmpty();
        ArrayList arrayList2 = kc1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            yrc c = yrc.c(1, 2131231783, uo6.M0(2131749132, null));
            c.r = true;
            arrayList.add(c);
            if (!kc1Var.getUserConfig().a0 && !kc1Var.getMessagesController().K3()) {
                yrc c2 = yrc.c(2, 2131231777, uo6.M0(2131749103, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(yrc.E(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = kc1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (O0 = kc1Var.getMessagesController().O0(l)) != null) {
                    nb1 nb1Var = new nb1(kc1Var, (byte) 0);
                    int i3 = ic1.b;
                    yrc M = yrc.M(ic1.class);
                    M.H = O0;
                    M.E = nb1Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(yrc.E(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                hc1 hc1Var = (hc1) obj4;
                s sVar = new s(kc1Var, hc1Var, (byte) 29);
                int i4 = fc1.b;
                yrc M2 = yrc.M(fc1.class);
                M2.H = hc1Var;
                M2.E = sVar;
                M2.N(kc1Var.m0(hc1Var.c));
                arrayList.add(M2);
            }
            if (!kc1Var.I) {
                arrayList.add(yrc.q(-1, 8));
                arrayList.add(yrc.q(-2, 8));
                arrayList.add(yrc.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        re1 re1Var = (re1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = re1Var.M;
        RectF rectF = re1Var.C0;
        le1 le1Var = re1Var.f;
        if (re1Var.g()) {
            if (re1Var.K == null) {
                runnable.run();
                return;
            }
            r04 editText = le1Var.getEditText();
            canvas.translate(-editText.t0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, re1Var.K.getWidth(), re1Var.K.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, re1Var.K.getWidth(), re1Var.K.getHeight() - 1);
            re1Var.h(re1Var.T, canvas, rectF, 0.0f, true, (-le1Var.getX()) - editText.getPaddingLeft(), ((-le1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(re1Var.K, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = re1Var.T.c(1.0f);
        r04 editText2 = le1Var.getEditText();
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
        r04 editText3 = le1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((pj1) this.b).L0((ArrayList) obj, (jtc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        zjb zjbVar;
        nm1 nm1Var = (nm1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jtc jtcVar = (jtc) obj2;
        nm1Var.U0 = -1;
        TLRPC.Chat O0 = cq7.w1(nm1Var.r0).O0(Long.valueOf(-nm1Var.s0));
        TLRPC.ChatFull P0 = cq7.w1(nm1Var.r0).P0(-nm1Var.s0);
        if (P0 != null) {
            i = P0.stats_dc;
        } else {
            i = -1;
        }
        if (nm1Var.e1) {
            arrayList.add(yrc.g(nm1Var.v0));
            zjb zjbVar2 = nm1Var.o1;
            if (zjbVar2 != null && !zjbVar2.l) {
                arrayList.add(yrc.h(5, i, zjbVar2));
                arrayList.add(yrc.D(-1, null));
            }
            zjb zjbVar3 = nm1Var.p1;
            if (zjbVar3 != null && !zjbVar3.l) {
                arrayList.add(yrc.h(2, i, zjbVar3));
                arrayList.add(yrc.D(-2, null));
            }
        }
        if (nm1Var.f1 && (zjbVar = nm1Var.q1) != null && !zjbVar.l) {
            arrayList.add(yrc.h(2, i, zjbVar));
            arrayList.add(yrc.D(-3, null));
        }
        if (nm1Var.r1) {
            arrayList.add(yrc.b(uo6.M0(2131748019, null)));
            arrayList.add(yrc.w(nm1Var.s1));
            arrayList.add(yrc.w(nm1Var.t1));
            arrayList.add(yrc.w(nm1Var.u1));
            arrayList.add(yrc.D(-4, nm1Var.x0));
        }
        if (O0 != null && O0.creator) {
            if (nm1Var.e1) {
                arrayList.add(yrc.b(uo6.M0(2131748040, null)));
                arrayList.add(yrc.k(nm1Var.z0));
                arrayList.add(yrc.D(-5, nm1Var.w0));
                int f = cq7.w1(nm1Var.r0).r4.i2.f();
                String M0 = uo6.M0(2131747999, null);
                boolean z = false;
                if (nm1Var.u0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    nr2 nr2Var = new nr2(0, new ud(i2, null, context, false));
                    nr2Var.s = cn.M(1.0f);
                    spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                yrc i3 = yrc.i(1, M0);
                if (nm1Var.u0 >= f && nm1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(yrc.D(-8, uo6.M0(2131747998, null)));
            }
            if (nm1Var.f1) {
                arrayList.add(yrc.b(uo6.M0(2131748007, null)));
                arrayList.add(yrc.j(3, nm1Var.F0));
                arrayList.add(yrc.D(-6, nm1Var.y0));
            }
        }
        if (fh2.V(cq7.w1(nm1Var.r0).O0(Long.valueOf(-nm1Var.s0))) && cq7.w1(nm1Var.r0).r4.R2.f) {
            arrayList.add(bc.i(4, d7c.u0(d7c.dk, nm1Var.q0), id2.i0(uo6.M0(2131752411, null)), uo6.M0(2131752412, null)));
            arrayList.add(yrc.D(-7, null));
        }
        if (nm1Var.d1.a()) {
            nm1Var.U0 = arrayList.size();
            arrayList.add(yrc.n(nm1Var.W0, -2));
            return;
        }
        arrayList.add(yrc.D(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        hm1 hm1Var = (hm1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        jtc jtcVar = (jtc) obj2;
        jm1 jm1Var = hm1Var.f;
        int i = hm1Var.d;
        int i2 = jm1.H;
        if (i == 0) {
            arrayList = jm1Var.s;
        } else {
            arrayList = jm1Var.r;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = xhb.b;
            yrc M = yrc.M(xhb.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList2.add(M);
        }
        if (i == 0) {
            str = jm1Var.w;
        } else {
            str = jm1Var.n;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(yrc.q(arrayList2.size(), 7));
            arrayList2.add(yrc.q(arrayList2.size(), 7));
            arrayList2.add(yrc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).z0((Canvas) obj, (uwc) obj2);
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
