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
public final class c implements vpc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        jmc jmcVar;
        m51 m51Var = (m51) this.b;
        m51Var.M.dismiss();
        m51Var.E = (String) obj;
        m51Var.F = (TLRPC.InputDocument) obj2;
        m51Var.x = false;
        bm.r(m51Var.e);
        m51Var.n.setSticker(m51Var.E);
        m51Var.g0(true);
        za zaVar = m51Var.a;
        if (zaVar != null && (jmcVar = zaVar.g3) != null) {
            jmcVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        ta1 ta1Var = (ta1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        boolean isEmpty = ta1Var.G.isEmpty();
        ArrayList arrayList2 = ta1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            ykc c = ykc.c(1, 2131231782, wi6.M0(2131749162, null));
            c.r = true;
            arrayList.add(c);
            if (!ta1Var.getUserConfig().X && !ta1Var.getMessagesController().H3()) {
                ykc c2 = ykc.c(2, 2131231776, wi6.M0(2131749133, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(ykc.E(null));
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
                    ykc M = ykc.M(ra1.class);
                    M.H = M0;
                    M.E = w91Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(ykc.E(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                qa1 qa1Var = (qa1) obj4;
                t tVar = new t(ta1Var, qa1Var, (byte) 29);
                int i4 = oa1.b;
                ykc M2 = ykc.M(oa1.class);
                M2.H = qa1Var;
                M2.E = tVar;
                M2.N(ta1Var.f0(qa1Var.c));
                arrayList.add(M2);
            }
            if (!ta1Var.F) {
                arrayList.add(ykc.q(-1, 8));
                arrayList.add(ykc.q(-2, 8));
                arrayList.add(ykc.q(-3, 8));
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
            zw3 editText = uc1Var.getEditText();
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
        zw3 editText2 = uc1Var.getEditText();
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
        zw3 editText3 = uc1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((wh1) this.b).E0((ArrayList) obj, (jmc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        bdb bdbVar;
        sk1 sk1Var = (sk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        sk1Var.R0 = -1;
        TLRPC.Chat M0 = pk7.u1(sk1Var.o0).M0(Long.valueOf(-sk1Var.p0));
        TLRPC.ChatFull N0 = pk7.u1(sk1Var.o0).N0(-sk1Var.p0);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = -1;
        }
        if (sk1Var.b1) {
            arrayList.add(ykc.g(sk1Var.s0));
            bdb bdbVar2 = sk1Var.l1;
            if (bdbVar2 != null && !bdbVar2.l) {
                arrayList.add(ykc.h(5, i, bdbVar2));
                arrayList.add(ykc.D(-1, null));
            }
            bdb bdbVar3 = sk1Var.m1;
            if (bdbVar3 != null && !bdbVar3.l) {
                arrayList.add(ykc.h(2, i, bdbVar3));
                arrayList.add(ykc.D(-2, null));
            }
        }
        if (sk1Var.c1 && (bdbVar = sk1Var.n1) != null && !bdbVar.l) {
            arrayList.add(ykc.h(2, i, bdbVar));
            arrayList.add(ykc.D(-3, null));
        }
        if (sk1Var.o1) {
            arrayList.add(ykc.b(wi6.M0(2131748047, null)));
            arrayList.add(ykc.w(sk1Var.p1));
            arrayList.add(ykc.w(sk1Var.q1));
            arrayList.add(ykc.w(sk1Var.r1));
            arrayList.add(ykc.D(-4, sk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (sk1Var.b1) {
                arrayList.add(ykc.b(wi6.M0(2131748068, null)));
                arrayList.add(ykc.k(sk1Var.w0));
                arrayList.add(ykc.D(-5, sk1Var.t0));
                int f = pk7.u1(sk1Var.o0).n4.i2.f();
                String M02 = wi6.M0(2131748027, null);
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
                    gp2 gp2Var = new gp2(0, new sc(i2, null, context, false));
                    gp2Var.s = bm.M(1.0f);
                    spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                ykc i3 = ykc.i(1, M02);
                if (sk1Var.r0 >= f && sk1Var.j1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(ykc.D(-8, wi6.M0(2131748026, null)));
            }
            if (sk1Var.c1) {
                arrayList.add(ykc.b(wi6.M0(2131748035, null)));
                arrayList.add(ykc.j(3, sk1Var.C0));
                arrayList.add(ykc.D(-6, sk1Var.v0));
            }
        }
        if (bf2.V(pk7.u1(sk1Var.o0).M0(Long.valueOf(-sk1Var.p0))) && pk7.u1(sk1Var.o0).n4.R2.f) {
            arrayList.add(bc.i(4, p0c.u0(p0c.dk, sk1Var.n0), eb2.b0(wi6.M0(2131752443, null)), wi6.M0(2131752444, null)));
            arrayList.add(ykc.D(-7, null));
        }
        if (sk1Var.a1.a()) {
            sk1Var.R0 = arrayList.size();
            arrayList.add(ykc.n(sk1Var.T0, -2));
            return;
        }
        arrayList.add(ykc.D(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        mk1 mk1Var = (mk1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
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
            int i4 = yab.b;
            ykc M = ykc.M(yab.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList2.add(M);
        }
        if (i == 0) {
            str = ok1Var.w;
        } else {
            str = ok1Var.n;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(ykc.q(arrayList2.size(), 7));
            arrayList2.add(ykc.q(arrayList2.size(), 7));
            arrayList2.add(ykc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).y0((Canvas) obj, (upc) obj2);
    }

    private final void i(java.lang.Object r21, java.lang.Object r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.i(java.lang.Object, java.lang.Object):void");
    }

    private final void j(Object obj, Object obj2) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        ((Runnable) obj2).run();
        ((ChatAttachAlertPhotoLayout) this.b).setStarsPrice(((Long) obj).longValue());
    }

    @Override
    public final void a(java.lang.Object r36, java.lang.Object r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.a(java.lang.Object, java.lang.Object):void");
    }
}
