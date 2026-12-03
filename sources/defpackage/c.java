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
public final class c implements jic {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        lfc lfcVar;
        f51 f51Var = (f51) this.b;
        f51Var.M.dismiss();
        f51Var.E = (String) obj;
        f51Var.F = (TLRPC.InputDocument) obj2;
        f51Var.x = false;
        pl.r(f51Var.e);
        f51Var.n.setSticker(f51Var.E);
        f51Var.g0(true);
        wa waVar = f51Var.a;
        if (waVar != null && (lfcVar = waVar.g3) != null) {
            lfcVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        ja1 ja1Var = (ja1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lfc lfcVar = (lfc) obj2;
        boolean isEmpty = ja1Var.G.isEmpty();
        ArrayList arrayList2 = ja1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            cec c = cec.c(1, 2131231777, qf6.M0(2131749236, null));
            c.r = true;
            arrayList.add(c);
            if (!ja1Var.getUserConfig().X && !ja1Var.getMessagesController().F3()) {
                cec c2 = cec.c(2, 2131231771, qf6.M0(2131749207, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(cec.D(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = ja1Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = ja1Var.getMessagesController().M0(l)) != null) {
                    l91 l91Var = new l91(ja1Var, (byte) 0);
                    int i3 = ha1.b;
                    cec L = cec.L(ha1.class);
                    L.H = M0;
                    L.E = l91Var;
                    arrayList.add(L);
                }
            }
            arrayList.add(cec.D(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                ga1 ga1Var = (ga1) obj4;
                t tVar = new t(ja1Var, ga1Var, (byte) 29);
                int i4 = ea1.b;
                cec L2 = cec.L(ea1.class);
                L2.H = ga1Var;
                L2.E = tVar;
                L2.M(ja1Var.f0(ga1Var.c));
                arrayList.add(L2);
            }
            if (!ja1Var.F) {
                arrayList.add(cec.q(-1, 8));
                arrayList.add(cec.q(-2, 8));
                arrayList.add(cec.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        qc1 qc1Var = (qc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = qc1Var.J;
        RectF rectF = qc1Var.z0;
        kc1 kc1Var = qc1Var.f;
        if (qc1Var.g()) {
            if (qc1Var.H == null) {
                runnable.run();
                return;
            }
            aw3 editText = kc1Var.getEditText();
            canvas.translate(-editText.q0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, qc1Var.H.getWidth(), qc1Var.H.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, qc1Var.H.getWidth(), qc1Var.H.getHeight() - 1);
            qc1Var.h(qc1Var.Q, canvas, rectF, 0.0f, true, (-kc1Var.getX()) - editText.getPaddingLeft(), ((-kc1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(qc1Var.H, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = qc1Var.Q.c(1.0f);
        aw3 editText2 = kc1Var.getEditText();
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
        aw3 editText3 = kc1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((ph1) this.b).D0((ArrayList) obj, (lfc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        b7b b7bVar;
        kk1 kk1Var = (kk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lfc lfcVar = (lfc) obj2;
        kk1Var.R0 = -1;
        TLRPC.Chat M0 = ah7.s1(kk1Var.o0).M0(Long.valueOf(-kk1Var.p0));
        TLRPC.ChatFull N0 = ah7.s1(kk1Var.o0).N0(-kk1Var.p0);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = -1;
        }
        if (kk1Var.b1) {
            arrayList.add(cec.g(kk1Var.s0));
            b7b b7bVar2 = kk1Var.l1;
            if (b7bVar2 != null && !b7bVar2.l) {
                arrayList.add(cec.h(5, i, b7bVar2));
                arrayList.add(cec.C(-1, null));
            }
            b7b b7bVar3 = kk1Var.m1;
            if (b7bVar3 != null && !b7bVar3.l) {
                arrayList.add(cec.h(2, i, b7bVar3));
                arrayList.add(cec.C(-2, null));
            }
        }
        if (kk1Var.c1 && (b7bVar = kk1Var.n1) != null && !b7bVar.l) {
            arrayList.add(cec.h(2, i, b7bVar));
            arrayList.add(cec.C(-3, null));
        }
        if (kk1Var.o1) {
            arrayList.add(cec.b(qf6.M0(2131748128, null)));
            arrayList.add(cec.w(kk1Var.p1));
            arrayList.add(cec.w(kk1Var.q1));
            arrayList.add(cec.w(kk1Var.r1));
            arrayList.add(cec.C(-4, kk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (kk1Var.b1) {
                arrayList.add(cec.b(qf6.M0(2131748149, null)));
                arrayList.add(cec.k(kk1Var.w0));
                arrayList.add(cec.C(-5, kk1Var.t0));
                int f = ah7.s1(kk1Var.o0).n4.d2.f();
                String M02 = qf6.M0(2131748108, null);
                boolean z = false;
                if (kk1Var.r0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    no2 no2Var = new no2(0, new pc(i2, null, context, false));
                    no2Var.s = pl.M(1.0f);
                    spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                cec i3 = cec.i(1, M02);
                if (kk1Var.r0 >= f && kk1Var.j1) {
                    z = true;
                }
                i3.M(z);
                arrayList.add(i3);
                arrayList.add(cec.C(-8, qf6.M0(2131748107, null)));
            }
            if (kk1Var.c1) {
                arrayList.add(cec.b(qf6.M0(2131748116, null)));
                arrayList.add(cec.j(3, kk1Var.C0));
                arrayList.add(cec.C(-6, kk1Var.v0));
            }
        }
        if (oe2.V(ah7.s1(kk1Var.o0).M0(Long.valueOf(-kk1Var.p0))) && ah7.s1(kk1Var.o0).n4.M2.f) {
            arrayList.add(yb.i(4, wtb.v0(wtb.lk, kk1Var.n0), va2.b0(qf6.M0(2131752441, null)), qf6.M0(2131752442, null)));
            arrayList.add(cec.C(-7, null));
        }
        if (kk1Var.a1.a()) {
            kk1Var.R0 = arrayList.size();
            arrayList.add(cec.n(kk1Var.T0, -2));
            return;
        }
        arrayList.add(cec.C(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        ek1 ek1Var = (ek1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        lfc lfcVar = (lfc) obj2;
        gk1 gk1Var = ek1Var.f;
        int i = ek1Var.d;
        int i2 = gk1.y;
        if (i == 0) {
            arrayList = gk1Var.r;
        } else {
            arrayList = gk1Var.n;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = z4b.b;
            cec L = cec.L(z4b.class);
            L.H = (TL_stars.StarsTransaction) obj3;
            L.r = true;
            arrayList2.add(L);
        }
        if (i == 0) {
            str = gk1Var.s;
        } else {
            str = gk1Var.h;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(cec.q(arrayList2.size(), 7));
            arrayList2.add(cec.q(arrayList2.size(), 7));
            arrayList2.add(cec.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (iic) obj2);
    }

    private final void i(java.lang.Object r21, java.lang.Object r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.i(java.lang.Object, java.lang.Object):void");
    }

    private final void j(Object obj, Object obj2) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ((Runnable) obj2).run();
        ((ChatAttachAlertPhotoLayout) this.b).setStarsPrice(((Long) obj).longValue());
    }

    @Override
    public final void a(java.lang.Object r36, java.lang.Object r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.a(java.lang.Object, java.lang.Object):void");
    }
}
