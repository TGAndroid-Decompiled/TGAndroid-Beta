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
public final class c implements yjc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        ahc ahcVar;
        f51 f51Var = (f51) this.b;
        f51Var.M.dismiss();
        f51Var.E = (String) obj;
        f51Var.F = (TLRPC.InputDocument) obj2;
        f51Var.x = false;
        pl.r(f51Var.e);
        f51Var.n.setSticker(f51Var.E);
        f51Var.g0(true);
        wa waVar = f51Var.a;
        if (waVar != null && (ahcVar = waVar.g3) != null) {
            ahcVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        ja1 ja1Var = (ja1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        boolean isEmpty = ja1Var.G.isEmpty();
        ArrayList arrayList2 = ja1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            rfc c = rfc.c(1, 2131231777, ag6.M0(2131749236, null));
            c.r = true;
            arrayList.add(c);
            if (!ja1Var.getUserConfig().X && !ja1Var.getMessagesController().F3()) {
                rfc c2 = rfc.c(2, 2131231771, ag6.M0(2131749207, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(rfc.D(null));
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
                    rfc L = rfc.L(ha1.class);
                    L.H = M0;
                    L.E = l91Var;
                    arrayList.add(L);
                }
            }
            arrayList.add(rfc.D(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                ga1 ga1Var = (ga1) obj4;
                t tVar = new t(ja1Var, ga1Var, (byte) 29);
                int i4 = ea1.b;
                rfc L2 = rfc.L(ea1.class);
                L2.H = ga1Var;
                L2.E = tVar;
                L2.M(ja1Var.f0(ga1Var.c));
                arrayList.add(L2);
            }
            if (!ja1Var.F) {
                arrayList.add(rfc.q(-1, 8));
                arrayList.add(rfc.q(-2, 8));
                arrayList.add(rfc.q(-3, 8));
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
            bw3 editText = kc1Var.getEditText();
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
        bw3 editText2 = kc1Var.getEditText();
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
        bw3 editText3 = kc1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((oh1) this.b).D0((ArrayList) obj, (ahc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        o8b o8bVar;
        jk1 jk1Var = (jk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        jk1Var.R0 = -1;
        TLRPC.Chat M0 = kh7.s1(jk1Var.o0).M0(Long.valueOf(-jk1Var.p0));
        TLRPC.ChatFull N0 = kh7.s1(jk1Var.o0).N0(-jk1Var.p0);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = -1;
        }
        if (jk1Var.b1) {
            arrayList.add(rfc.g(jk1Var.s0));
            o8b o8bVar2 = jk1Var.l1;
            if (o8bVar2 != null && !o8bVar2.l) {
                arrayList.add(rfc.h(5, i, o8bVar2));
                arrayList.add(rfc.C(-1, null));
            }
            o8b o8bVar3 = jk1Var.m1;
            if (o8bVar3 != null && !o8bVar3.l) {
                arrayList.add(rfc.h(2, i, o8bVar3));
                arrayList.add(rfc.C(-2, null));
            }
        }
        if (jk1Var.c1 && (o8bVar = jk1Var.n1) != null && !o8bVar.l) {
            arrayList.add(rfc.h(2, i, o8bVar));
            arrayList.add(rfc.C(-3, null));
        }
        if (jk1Var.o1) {
            arrayList.add(rfc.b(ag6.M0(2131748128, null)));
            arrayList.add(rfc.w(jk1Var.p1));
            arrayList.add(rfc.w(jk1Var.q1));
            arrayList.add(rfc.w(jk1Var.r1));
            arrayList.add(rfc.C(-4, jk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (jk1Var.b1) {
                arrayList.add(rfc.b(ag6.M0(2131748149, null)));
                arrayList.add(rfc.k(jk1Var.w0));
                arrayList.add(rfc.C(-5, jk1Var.t0));
                int f = kh7.s1(jk1Var.o0).n4.e2.f();
                String M02 = ag6.M0(2131748108, null);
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
                    no2 no2Var = new no2(0, new pc(i2, null, context, false));
                    no2Var.s = pl.M(1.0f);
                    spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                rfc i3 = rfc.i(1, M02);
                if (jk1Var.r0 >= f && jk1Var.j1) {
                    z = true;
                }
                i3.M(z);
                arrayList.add(i3);
                arrayList.add(rfc.C(-8, ag6.M0(2131748107, null)));
            }
            if (jk1Var.c1) {
                arrayList.add(rfc.b(ag6.M0(2131748116, null)));
                arrayList.add(rfc.j(3, jk1Var.C0));
                arrayList.add(rfc.C(-6, jk1Var.v0));
            }
        }
        if (ne2.V(kh7.s1(jk1Var.o0).M0(Long.valueOf(-jk1Var.p0))) && kh7.s1(jk1Var.o0).n4.N2.f) {
            arrayList.add(yb.i(4, lvb.v0(lvb.lk, jk1Var.n0), ua2.b0(ag6.M0(2131752441, null)), ag6.M0(2131752442, null)));
            arrayList.add(rfc.C(-7, null));
        }
        if (jk1Var.a1.a()) {
            jk1Var.R0 = arrayList.size();
            arrayList.add(rfc.n(jk1Var.T0, -2));
            return;
        }
        arrayList.add(rfc.C(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        dk1 dk1Var = (dk1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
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
            int i4 = l6b.b;
            rfc L = rfc.L(l6b.class);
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
            arrayList2.add(rfc.q(arrayList2.size(), 7));
            arrayList2.add(rfc.q(arrayList2.size(), 7));
            arrayList2.add(rfc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (xjc) obj2);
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
