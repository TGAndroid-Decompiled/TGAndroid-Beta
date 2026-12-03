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
public final class c implements iic {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        kfc kfcVar;
        e51 e51Var = (e51) this.b;
        e51Var.M.dismiss();
        e51Var.E = (String) obj;
        e51Var.F = (TLRPC.InputDocument) obj2;
        e51Var.x = false;
        ol.r(e51Var.e);
        e51Var.n.setSticker(e51Var.E);
        e51Var.g0(true);
        wa waVar = e51Var.a;
        if (waVar != null && (kfcVar = waVar.g3) != null) {
            kfcVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        ia1 ia1Var = (ia1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        boolean isEmpty = ia1Var.G.isEmpty();
        ArrayList arrayList2 = ia1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            bec c = bec.c(1, 2131231777, of6.M0(2131749236, null));
            c.r = true;
            arrayList.add(c);
            if (!ia1Var.getUserConfig().X && !ia1Var.getMessagesController().D3()) {
                bec c2 = bec.c(2, 2131231771, of6.M0(2131749207, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(bec.D(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = ia1Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = ia1Var.getMessagesController().M0(l)) != null) {
                    k91 k91Var = new k91(ia1Var, (byte) 0);
                    int i3 = ga1.b;
                    bec L = bec.L(ga1.class);
                    L.H = M0;
                    L.E = k91Var;
                    arrayList.add(L);
                }
            }
            arrayList.add(bec.D(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                fa1 fa1Var = (fa1) obj4;
                t tVar = new t(ia1Var, fa1Var, (byte) 29);
                int i4 = da1.b;
                bec L2 = bec.L(da1.class);
                L2.H = fa1Var;
                L2.E = tVar;
                L2.M(ia1Var.f0(fa1Var.c));
                arrayList.add(L2);
            }
            if (!ia1Var.F) {
                arrayList.add(bec.q(-1, 8));
                arrayList.add(bec.q(-2, 8));
                arrayList.add(bec.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        pc1 pc1Var = (pc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = pc1Var.J;
        RectF rectF = pc1Var.z0;
        jc1 jc1Var = pc1Var.f;
        if (pc1Var.g()) {
            if (pc1Var.H == null) {
                runnable.run();
                return;
            }
            zv3 editText = jc1Var.getEditText();
            canvas.translate(-editText.q0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, pc1Var.H.getWidth(), pc1Var.H.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, pc1Var.H.getWidth(), pc1Var.H.getHeight() - 1);
            pc1Var.h(pc1Var.Q, canvas, rectF, 0.0f, true, (-jc1Var.getX()) - editText.getPaddingLeft(), ((-jc1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(pc1Var.H, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = pc1Var.Q.c(1.0f);
        zv3 editText2 = jc1Var.getEditText();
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
        zv3 editText3 = jc1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((oh1) this.b).D0((ArrayList) obj, (kfc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        a7b a7bVar;
        jk1 jk1Var = (jk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        jk1Var.R0 = -1;
        TLRPC.Chat M0 = yg7.s1(jk1Var.o0).M0(Long.valueOf(-jk1Var.p0));
        TLRPC.ChatFull N0 = yg7.s1(jk1Var.o0).N0(-jk1Var.p0);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = -1;
        }
        if (jk1Var.b1) {
            arrayList.add(bec.g(jk1Var.s0));
            a7b a7bVar2 = jk1Var.l1;
            if (a7bVar2 != null && !a7bVar2.l) {
                arrayList.add(bec.h(5, i, a7bVar2));
                arrayList.add(bec.C(-1, null));
            }
            a7b a7bVar3 = jk1Var.m1;
            if (a7bVar3 != null && !a7bVar3.l) {
                arrayList.add(bec.h(2, i, a7bVar3));
                arrayList.add(bec.C(-2, null));
            }
        }
        if (jk1Var.c1 && (a7bVar = jk1Var.n1) != null && !a7bVar.l) {
            arrayList.add(bec.h(2, i, a7bVar));
            arrayList.add(bec.C(-3, null));
        }
        if (jk1Var.o1) {
            arrayList.add(bec.b(of6.M0(2131748128, null)));
            arrayList.add(bec.w(jk1Var.p1));
            arrayList.add(bec.w(jk1Var.q1));
            arrayList.add(bec.w(jk1Var.r1));
            arrayList.add(bec.C(-4, jk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (jk1Var.b1) {
                arrayList.add(bec.b(of6.M0(2131748149, null)));
                arrayList.add(bec.k(jk1Var.w0));
                arrayList.add(bec.C(-5, jk1Var.t0));
                int f = yg7.s1(jk1Var.o0).l4.d2.f();
                String M02 = of6.M0(2131748108, null);
                boolean z = false;
                if (jk1Var.r0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    mo2 mo2Var = new mo2(0, new oc(i2, null, context, false));
                    mo2Var.s = ol.M(1.0f);
                    spannableStringBuilder.setSpan(mo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                bec i3 = bec.i(1, M02);
                if (jk1Var.r0 >= f && jk1Var.j1) {
                    z = true;
                }
                i3.M(z);
                arrayList.add(i3);
                arrayList.add(bec.C(-8, of6.M0(2131748107, null)));
            }
            if (jk1Var.c1) {
                arrayList.add(bec.b(of6.M0(2131748116, null)));
                arrayList.add(bec.j(3, jk1Var.C0));
                arrayList.add(bec.C(-6, jk1Var.v0));
            }
        }
        if (ne2.V(yg7.s1(jk1Var.o0).M0(Long.valueOf(-jk1Var.p0))) && yg7.s1(jk1Var.o0).l4.M2.f) {
            arrayList.add(yb.i(4, wtb.v0(wtb.lk, jk1Var.n0), ua2.b0(of6.M0(2131752441, null)), of6.M0(2131752442, null)));
            arrayList.add(bec.C(-7, null));
        }
        if (jk1Var.a1.a()) {
            jk1Var.R0 = arrayList.size();
            arrayList.add(bec.n(jk1Var.T0, -2));
            return;
        }
        arrayList.add(bec.C(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        dk1 dk1Var = (dk1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        fk1 fk1Var = dk1Var.f;
        int i = dk1Var.d;
        int i2 = fk1.y;
        if (i == 0) {
            arrayList = fk1Var.r;
        } else {
            arrayList = fk1Var.n;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = y4b.b;
            bec L = bec.L(y4b.class);
            L.H = (TL_stars.StarsTransaction) obj3;
            L.r = true;
            arrayList2.add(L);
        }
        if (i == 0) {
            str = fk1Var.s;
        } else {
            str = fk1Var.h;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(bec.q(arrayList2.size(), 7));
            arrayList2.add(bec.q(arrayList2.size(), 7));
            arrayList2.add(bec.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).y0((Canvas) obj, (hic) obj2);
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
