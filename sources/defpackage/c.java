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
public final class c implements qkc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        rhc rhcVar;
        p51 p51Var = (p51) this.b;
        p51Var.M.dismiss();
        p51Var.E = (String) obj;
        p51Var.F = (TLRPC.InputDocument) obj2;
        p51Var.x = false;
        am.r(p51Var.e);
        p51Var.n.setSticker(p51Var.E);
        p51Var.h0(true);
        ya yaVar = p51Var.a;
        if (yaVar != null && (rhcVar = yaVar.h3) != null) {
            rhcVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        ta1 ta1Var = (ta1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        boolean isEmpty = ta1Var.G.isEmpty();
        ArrayList arrayList2 = ta1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            ggc c = ggc.c(1, 2131231778, jh6.M0(2131749220, null));
            c.r = true;
            arrayList.add(c);
            if (!ta1Var.getUserConfig().X && !ta1Var.getMessagesController().F3()) {
                ggc c2 = ggc.c(2, 2131231772, jh6.M0(2131749191, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(ggc.D(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = ta1Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = ta1Var.getMessagesController().M0(l)) != null) {
                    w91 w91Var = new w91(ta1Var, (byte) 0);
                    int i3 = ra1.b;
                    ggc L = ggc.L(ra1.class);
                    L.H = M0;
                    L.E = w91Var;
                    arrayList.add(L);
                }
            }
            arrayList.add(ggc.D(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                qa1 qa1Var = (qa1) obj4;
                t tVar = new t(ta1Var, qa1Var, (byte) 29);
                int i4 = oa1.b;
                ggc L2 = ggc.L(oa1.class);
                L2.H = qa1Var;
                L2.E = tVar;
                L2.M(ta1Var.g0(qa1Var.c));
                arrayList.add(L2);
            }
            if (!ta1Var.F) {
                arrayList.add(ggc.q(-1, 8));
                arrayList.add(ggc.q(-2, 8));
                arrayList.add(ggc.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        ad1 ad1Var = (ad1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = ad1Var.J;
        RectF rectF = ad1Var.z0;
        uc1 uc1Var = ad1Var.f;
        if (ad1Var.g()) {
            if (ad1Var.H == null) {
                runnable.run();
                return;
            }
            hw3 editText = uc1Var.getEditText();
            canvas.translate(-editText.q0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, ad1Var.H.getWidth(), ad1Var.H.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, ad1Var.H.getWidth(), ad1Var.H.getHeight() - 1);
            ad1Var.h(ad1Var.Q, canvas, rectF, 0.0f, true, (-uc1Var.getX()) - editText.getPaddingLeft(), ((-uc1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(ad1Var.H, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = ad1Var.Q.c(1.0f);
        hw3 editText2 = uc1Var.getEditText();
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
        hw3 editText3 = uc1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((wh1) this.b).E0((ArrayList) obj, (rhc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        o9b o9bVar;
        sk1 sk1Var = (sk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        sk1Var.R0 = -1;
        TLRPC.Chat M0 = li7.s1(sk1Var.o0).M0(Long.valueOf(-sk1Var.p0));
        TLRPC.ChatFull N0 = li7.s1(sk1Var.o0).N0(-sk1Var.p0);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = -1;
        }
        if (sk1Var.b1) {
            arrayList.add(ggc.g(sk1Var.s0));
            o9b o9bVar2 = sk1Var.l1;
            if (o9bVar2 != null && !o9bVar2.l) {
                arrayList.add(ggc.h(5, i, o9bVar2));
                arrayList.add(ggc.C(-1, null));
            }
            o9b o9bVar3 = sk1Var.m1;
            if (o9bVar3 != null && !o9bVar3.l) {
                arrayList.add(ggc.h(2, i, o9bVar3));
                arrayList.add(ggc.C(-2, null));
            }
        }
        if (sk1Var.c1 && (o9bVar = sk1Var.n1) != null && !o9bVar.l) {
            arrayList.add(ggc.h(2, i, o9bVar));
            arrayList.add(ggc.C(-3, null));
        }
        if (sk1Var.o1) {
            arrayList.add(ggc.b(jh6.M0(2131748112, null)));
            arrayList.add(ggc.w(sk1Var.p1));
            arrayList.add(ggc.w(sk1Var.q1));
            arrayList.add(ggc.w(sk1Var.r1));
            arrayList.add(ggc.C(-4, sk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (sk1Var.b1) {
                arrayList.add(ggc.b(jh6.M0(2131748133, null)));
                arrayList.add(ggc.k(sk1Var.w0));
                arrayList.add(ggc.C(-5, sk1Var.t0));
                int f = li7.s1(sk1Var.o0).n4.d2.f();
                String M02 = jh6.M0(2131748092, null);
                boolean z = false;
                if (sk1Var.r0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    wo2 wo2Var = new wo2(0, new rc(i2, null, context, false));
                    wo2Var.s = am.M(1.0f);
                    spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                ggc i3 = ggc.i(1, M02);
                if (sk1Var.r0 >= f && sk1Var.j1) {
                    z = true;
                }
                i3.M(z);
                arrayList.add(i3);
                arrayList.add(ggc.C(-8, jh6.M0(2131748091, null)));
            }
            if (sk1Var.c1) {
                arrayList.add(ggc.b(jh6.M0(2131748100, null)));
                arrayList.add(ggc.j(3, sk1Var.C0));
                arrayList.add(ggc.C(-6, sk1Var.v0));
            }
        }
        if (ve2.V(li7.s1(sk1Var.o0).M0(Long.valueOf(-sk1Var.p0))) && li7.s1(sk1Var.o0).n4.M2.f) {
            arrayList.add(ac.i(4, jwb.w0(jwb.jk, sk1Var.n0), cb2.c0(jh6.M0(2131752443, null)), jh6.M0(2131752444, null)));
            arrayList.add(ggc.C(-7, null));
        }
        if (sk1Var.a1.a()) {
            sk1Var.R0 = arrayList.size();
            arrayList.add(ggc.n(sk1Var.T0, -2));
            return;
        }
        arrayList.add(ggc.C(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        mk1 mk1Var = (mk1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        ok1 ok1Var = mk1Var.f;
        int i = mk1Var.d;
        int i2 = ok1.E;
        if (i == 0) {
            arrayList = ok1Var.s;
        } else {
            arrayList = ok1Var.r;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = m7b.b;
            ggc L = ggc.L(m7b.class);
            L.H = (TL_stars.StarsTransaction) obj3;
            L.r = true;
            arrayList2.add(L);
        }
        if (i == 0) {
            str = ok1Var.w;
        } else {
            str = ok1Var.n;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(ggc.q(arrayList2.size(), 7));
            arrayList2.add(ggc.q(arrayList2.size(), 7));
            arrayList2.add(ggc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (pkc) obj2);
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
