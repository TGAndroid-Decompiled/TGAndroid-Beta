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
public final class c implements kfc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        ncc nccVar;
        g51 g51Var = (g51) this.b;
        g51Var.M.dismiss();
        g51Var.E = (String) obj;
        g51Var.F = (TLRPC.InputDocument) obj2;
        g51Var.x = false;
        hm.r(g51Var.e);
        g51Var.n.setSticker(g51Var.E);
        g51Var.g0(true);
        wa waVar = g51Var.a;
        if (waVar != null && (nccVar = waVar.g3) != null) {
            nccVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat N0;
        ka1 ka1Var = (ka1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        boolean isEmpty = ka1Var.G.isEmpty();
        ArrayList arrayList2 = ka1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            ebc c = ebc.c(1, 2131231775, nd6.M0(2131749212, null));
            c.r = true;
            arrayList.add(c);
            if (!ka1Var.getUserConfig().X && !ka1Var.getMessagesController().F3()) {
                ebc c2 = ebc.c(2, 2131231769, nd6.M0(2131749183, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(ebc.C(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = ka1Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (N0 = ka1Var.getMessagesController().N0(l)) != null) {
                    n91 n91Var = new n91(ka1Var, (byte) 0);
                    int i3 = ia1.b;
                    ebc K = ebc.K(ia1.class);
                    K.H = N0;
                    K.E = n91Var;
                    arrayList.add(K);
                }
            }
            arrayList.add(ebc.C(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                ha1 ha1Var = (ha1) obj4;
                t tVar = new t(ka1Var, ha1Var, (byte) 29);
                int i4 = fa1.b;
                ebc K2 = ebc.K(fa1.class);
                K2.H = ha1Var;
                K2.E = tVar;
                K2.L(ka1Var.f0(ha1Var.c));
                arrayList.add(K2);
            }
            if (!ka1Var.F) {
                arrayList.add(ebc.q(-1, 8));
                arrayList.add(ebc.q(-2, 8));
                arrayList.add(ebc.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        rc1 rc1Var = (rc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = rc1Var.J;
        RectF rectF = rc1Var.z0;
        lc1 lc1Var = rc1Var.f;
        if (rc1Var.g()) {
            if (rc1Var.H == null) {
                runnable.run();
                return;
            }
            gv3 editText = lc1Var.getEditText();
            canvas.translate(-editText.q0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, rc1Var.H.getWidth(), rc1Var.H.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, rc1Var.H.getWidth(), rc1Var.H.getHeight() - 1);
            rc1Var.h(rc1Var.Q, canvas, rectF, 0.0f, true, (-lc1Var.getX()) - editText.getPaddingLeft(), ((-lc1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(rc1Var.H, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = rc1Var.Q.c(1.0f);
        gv3 editText2 = lc1Var.getEditText();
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
        gv3 editText3 = lc1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((nh1) this.b).D0((ArrayList) obj, (ncc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        c4b c4bVar;
        jk1 jk1Var = (jk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        jk1Var.R0 = -1;
        TLRPC.Chat N0 = ye7.t1(jk1Var.o0).N0(Long.valueOf(-jk1Var.p0));
        TLRPC.ChatFull O0 = ye7.t1(jk1Var.o0).O0(-jk1Var.p0);
        if (O0 != null) {
            i = O0.stats_dc;
        } else {
            i = -1;
        }
        if (jk1Var.b1) {
            arrayList.add(ebc.g(jk1Var.s0));
            c4b c4bVar2 = jk1Var.l1;
            if (c4bVar2 != null && !c4bVar2.l) {
                arrayList.add(ebc.h(5, i, c4bVar2));
                arrayList.add(ebc.B(-1, null));
            }
            c4b c4bVar3 = jk1Var.m1;
            if (c4bVar3 != null && !c4bVar3.l) {
                arrayList.add(ebc.h(2, i, c4bVar3));
                arrayList.add(ebc.B(-2, null));
            }
        }
        if (jk1Var.c1 && (c4bVar = jk1Var.n1) != null && !c4bVar.l) {
            arrayList.add(ebc.h(2, i, c4bVar));
            arrayList.add(ebc.B(-3, null));
        }
        if (jk1Var.o1) {
            arrayList.add(ebc.b(nd6.M0(2131748107, null)));
            arrayList.add(ebc.v(jk1Var.p1));
            arrayList.add(ebc.v(jk1Var.q1));
            arrayList.add(ebc.v(jk1Var.r1));
            arrayList.add(ebc.B(-4, jk1Var.u0));
        }
        if (N0 != null && N0.creator) {
            if (jk1Var.b1) {
                arrayList.add(ebc.b(nd6.M0(2131748128, null)));
                arrayList.add(ebc.k(jk1Var.w0));
                arrayList.add(ebc.B(-5, jk1Var.t0));
                int f = ye7.t1(jk1Var.o0).m4.b2.f();
                String M0 = nd6.M0(2131748087, null);
                boolean z = false;
                if (jk1Var.r0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    do2 do2Var = new do2(0, new id(i2, null, context, false));
                    do2Var.s = hm.L(1.0f);
                    spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                ebc i3 = ebc.i(1, M0);
                if (jk1Var.r0 >= f && jk1Var.j1) {
                    z = true;
                }
                i3.L(z);
                arrayList.add(i3);
                arrayList.add(ebc.B(-8, nd6.M0(2131748086, null)));
            }
            if (jk1Var.c1) {
                arrayList.add(ebc.b(nd6.M0(2131748095, null)));
                arrayList.add(ebc.j(3, jk1Var.C0));
                arrayList.add(ebc.B(-6, jk1Var.v0));
            }
        }
        if (de2.V(ye7.t1(jk1Var.o0).N0(Long.valueOf(-jk1Var.p0))) && ye7.t1(jk1Var.o0).m4.K2.f) {
            arrayList.add(yb.i(4, brb.v0(brb.lk, jk1Var.n0), ja2.b0(nd6.M0(2131752417, null)), nd6.M0(2131752418, null)));
            arrayList.add(ebc.B(-7, null));
        }
        if (jk1Var.a1.a()) {
            jk1Var.R0 = arrayList.size();
            arrayList.add(ebc.n(jk1Var.T0, -2));
            return;
        }
        arrayList.add(ebc.B(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        dk1 dk1Var = (dk1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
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
            int i4 = b2b.b;
            ebc K = ebc.K(b2b.class);
            K.H = (TL_stars.StarsTransaction) obj3;
            K.r = true;
            arrayList2.add(K);
        }
        if (i == 0) {
            str = fk1Var.s;
        } else {
            str = fk1Var.h;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(ebc.q(arrayList2.size(), 7));
            arrayList2.add(ebc.q(arrayList2.size(), 7));
            arrayList2.add(ebc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).y0((Canvas) obj, (jfc) obj2);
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
