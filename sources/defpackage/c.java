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
public final class c implements ggc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        jdc jdcVar;
        h41 h41Var = (h41) this.b;
        h41Var.M.dismiss();
        h41Var.E = (String) obj;
        h41Var.F = (TLRPC.InputDocument) obj2;
        h41Var.x = false;
        hl.r(h41Var.e);
        h41Var.n.setSticker(h41Var.E);
        h41Var.f0(true);
        wa waVar = h41Var.a;
        if (waVar != null && (jdcVar = waVar.g3) != null) {
            jdcVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        k91 k91Var = (k91) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        boolean isEmpty = k91Var.G.isEmpty();
        ArrayList arrayList2 = k91Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            acc c = acc.c(1, 2131231777, xd6.M0(2131749236, null));
            c.r = true;
            arrayList.add(c);
            if (!k91Var.getUserConfig().X && !k91Var.getMessagesController().E3()) {
                acc c2 = acc.c(2, 2131231771, xd6.M0(2131749207, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(acc.C(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = k91Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = k91Var.getMessagesController().M0(l)) != null) {
                    m81 m81Var = new m81(k91Var, (byte) 0);
                    int i3 = i91.b;
                    acc K = acc.K(i91.class);
                    K.H = M0;
                    K.E = m81Var;
                    arrayList.add(K);
                }
            }
            arrayList.add(acc.C(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                h91 h91Var = (h91) obj4;
                t tVar = new t(k91Var, h91Var, (byte) 29);
                int i4 = f91.b;
                acc K2 = acc.K(f91.class);
                K2.H = h91Var;
                K2.E = tVar;
                K2.L(k91Var.e0(h91Var.c));
                arrayList.add(K2);
            }
            if (!k91Var.F) {
                arrayList.add(acc.q(-1, 8));
                arrayList.add(acc.q(-2, 8));
                arrayList.add(acc.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        sb1 sb1Var = (sb1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = sb1Var.J;
        RectF rectF = sb1Var.z0;
        mb1 mb1Var = sb1Var.f;
        if (sb1Var.g()) {
            if (sb1Var.H == null) {
                runnable.run();
                return;
            }
            lu3 editText = mb1Var.getEditText();
            canvas.translate(-editText.q0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, sb1Var.H.getWidth(), sb1Var.H.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, sb1Var.H.getWidth(), sb1Var.H.getHeight() - 1);
            sb1Var.h(sb1Var.Q, canvas, rectF, 0.0f, true, (-mb1Var.getX()) - editText.getPaddingLeft(), ((-mb1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(sb1Var.H, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = sb1Var.Q.c(1.0f);
        lu3 editText2 = mb1Var.getEditText();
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
        lu3 editText3 = mb1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((pg1) this.b).C0((ArrayList) obj, (jdc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        c5b c5bVar;
        kj1 kj1Var = (kj1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        kj1Var.R0 = -1;
        TLRPC.Chat M0 = ef7.s1(kj1Var.o0).M0(Long.valueOf(-kj1Var.p0));
        TLRPC.ChatFull N0 = ef7.s1(kj1Var.o0).N0(-kj1Var.p0);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = -1;
        }
        if (kj1Var.b1) {
            arrayList.add(acc.g(kj1Var.s0));
            c5b c5bVar2 = kj1Var.l1;
            if (c5bVar2 != null && !c5bVar2.l) {
                arrayList.add(acc.h(5, i, c5bVar2));
                arrayList.add(acc.B(-1, null));
            }
            c5b c5bVar3 = kj1Var.m1;
            if (c5bVar3 != null && !c5bVar3.l) {
                arrayList.add(acc.h(2, i, c5bVar3));
                arrayList.add(acc.B(-2, null));
            }
        }
        if (kj1Var.c1 && (c5bVar = kj1Var.n1) != null && !c5bVar.l) {
            arrayList.add(acc.h(2, i, c5bVar));
            arrayList.add(acc.B(-3, null));
        }
        if (kj1Var.o1) {
            arrayList.add(acc.b(xd6.M0(2131748131, null)));
            arrayList.add(acc.v(kj1Var.p1));
            arrayList.add(acc.v(kj1Var.q1));
            arrayList.add(acc.v(kj1Var.r1));
            arrayList.add(acc.B(-4, kj1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (kj1Var.b1) {
                arrayList.add(acc.b(xd6.M0(2131748152, null)));
                arrayList.add(acc.k(kj1Var.w0));
                arrayList.add(acc.B(-5, kj1Var.t0));
                int f = ef7.s1(kj1Var.o0).l4.c2.f();
                String M02 = xd6.M0(2131748111, null);
                boolean z = false;
                if (kj1Var.r0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    gn2 gn2Var = new gn2(0, new hc(i2, null, context, false));
                    gn2Var.s = hl.M(1.0f);
                    spannableStringBuilder.setSpan(gn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                acc i3 = acc.i(1, M02);
                if (kj1Var.r0 >= f && kj1Var.j1) {
                    z = true;
                }
                i3.L(z);
                arrayList.add(i3);
                arrayList.add(acc.B(-8, xd6.M0(2131748110, null)));
            }
            if (kj1Var.c1) {
                arrayList.add(acc.b(xd6.M0(2131748119, null)));
                arrayList.add(acc.j(3, kj1Var.C0));
                arrayList.add(acc.B(-6, kj1Var.v0));
            }
        }
        if (gd2.V(ef7.s1(kj1Var.o0).M0(Long.valueOf(-kj1Var.p0))) && ef7.s1(kj1Var.o0).l4.L2.f) {
            arrayList.add(yb.i(4, xrb.v0(xrb.lk, kj1Var.n0), n92.a0(xd6.M0(2131752441, null)), xd6.M0(2131752442, null)));
            arrayList.add(acc.B(-7, null));
        }
        if (kj1Var.a1.a()) {
            kj1Var.R0 = arrayList.size();
            arrayList.add(acc.n(kj1Var.T0, -2));
            return;
        }
        arrayList.add(acc.B(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        ej1 ej1Var = (ej1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        gj1 gj1Var = ej1Var.f;
        int i = ej1Var.d;
        int i2 = gj1.y;
        if (i == 0) {
            arrayList = gj1Var.r;
        } else {
            arrayList = gj1Var.n;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = b3b.b;
            acc K = acc.K(b3b.class);
            K.H = (TL_stars.StarsTransaction) obj3;
            K.r = true;
            arrayList2.add(K);
        }
        if (i == 0) {
            str = gj1Var.s;
        } else {
            str = gj1Var.h;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(acc.q(arrayList2.size(), 7));
            arrayList2.add(acc.q(arrayList2.size(), 7));
            arrayList2.add(acc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).y0((Canvas) obj, (fgc) obj2);
    }

    private final void i(java.lang.Object r21, java.lang.Object r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.i(java.lang.Object, java.lang.Object):void");
    }

    private final void j(Object obj, Object obj2) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ((Runnable) obj2).run();
        ((ChatAttachAlertPhotoLayout) this.b).setStarsPrice(((Long) obj).longValue());
    }

    @Override
    public final void a(java.lang.Object r30, java.lang.Object r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.a(java.lang.Object, java.lang.Object):void");
    }
}
