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
public final class c implements zkc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        bic bicVar;
        p51 p51Var = (p51) this.b;
        p51Var.M.dismiss();
        p51Var.E = (String) obj;
        p51Var.F = (TLRPC.InputDocument) obj2;
        p51Var.x = false;
        bm.r(p51Var.e);
        p51Var.n.setSticker(p51Var.E);
        p51Var.g0(true);
        za zaVar = p51Var.a;
        if (zaVar != null && (bicVar = zaVar.h3) != null) {
            bicVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        ta1 ta1Var = (ta1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        boolean isEmpty = ta1Var.G.isEmpty();
        ArrayList arrayList2 = ta1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            sgc c = sgc.c(1, 2131231778, kh6.M0(2131749228, null));
            c.r = true;
            arrayList.add(c);
            if (!ta1Var.getUserConfig().X && !ta1Var.getMessagesController().F3()) {
                sgc c2 = sgc.c(2, 2131231772, kh6.M0(2131749199, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(sgc.D(null));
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
                    sgc L = sgc.L(ra1.class);
                    L.H = M0;
                    L.E = w91Var;
                    arrayList.add(L);
                }
            }
            arrayList.add(sgc.D(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                qa1 qa1Var = (qa1) obj4;
                t tVar = new t(ta1Var, qa1Var, (byte) 29);
                int i4 = oa1.b;
                sgc L2 = sgc.L(oa1.class);
                L2.H = qa1Var;
                L2.E = tVar;
                L2.M(ta1Var.f0(qa1Var.c));
                arrayList.add(L2);
            }
            if (!ta1Var.F) {
                arrayList.add(sgc.q(-1, 8));
                arrayList.add(sgc.q(-2, 8));
                arrayList.add(sgc.q(-3, 8));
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
            jw3 editText = uc1Var.getEditText();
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
        jw3 editText2 = uc1Var.getEditText();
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
        jw3 editText3 = uc1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((yh1) this.b).D0((ArrayList) obj, (bic) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        t9b t9bVar;
        vk1 vk1Var = (vk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        vk1Var.R0 = -1;
        TLRPC.Chat M0 = xi7.s1(vk1Var.o0).M0(Long.valueOf(-vk1Var.p0));
        TLRPC.ChatFull N0 = xi7.s1(vk1Var.o0).N0(-vk1Var.p0);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = -1;
        }
        if (vk1Var.b1) {
            arrayList.add(sgc.g(vk1Var.s0));
            t9b t9bVar2 = vk1Var.l1;
            if (t9bVar2 != null && !t9bVar2.l) {
                arrayList.add(sgc.h(5, i, t9bVar2));
                arrayList.add(sgc.C(-1, null));
            }
            t9b t9bVar3 = vk1Var.m1;
            if (t9bVar3 != null && !t9bVar3.l) {
                arrayList.add(sgc.h(2, i, t9bVar3));
                arrayList.add(sgc.C(-2, null));
            }
        }
        if (vk1Var.c1 && (t9bVar = vk1Var.n1) != null && !t9bVar.l) {
            arrayList.add(sgc.h(2, i, t9bVar));
            arrayList.add(sgc.C(-3, null));
        }
        if (vk1Var.o1) {
            arrayList.add(sgc.b(kh6.M0(2131748120, null)));
            arrayList.add(sgc.w(vk1Var.p1));
            arrayList.add(sgc.w(vk1Var.q1));
            arrayList.add(sgc.w(vk1Var.r1));
            arrayList.add(sgc.C(-4, vk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (vk1Var.b1) {
                arrayList.add(sgc.b(kh6.M0(2131748141, null)));
                arrayList.add(sgc.k(vk1Var.w0));
                arrayList.add(sgc.C(-5, vk1Var.t0));
                int f = xi7.s1(vk1Var.o0).n4.e2.f();
                String M02 = kh6.M0(2131748100, null);
                boolean z = false;
                if (vk1Var.r0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    wo2 wo2Var = new wo2(0, new sc(i2, null, context, false));
                    wo2Var.s = bm.M(1.0f);
                    spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                sgc i3 = sgc.i(1, M02);
                if (vk1Var.r0 >= f && vk1Var.j1) {
                    z = true;
                }
                i3.M(z);
                arrayList.add(i3);
                arrayList.add(sgc.C(-8, kh6.M0(2131748099, null)));
            }
            if (vk1Var.c1) {
                arrayList.add(sgc.b(kh6.M0(2131748108, null)));
                arrayList.add(sgc.j(3, vk1Var.C0));
                arrayList.add(sgc.C(-6, vk1Var.v0));
            }
        }
        if (we2.V(xi7.s1(vk1Var.o0).M0(Long.valueOf(-vk1Var.p0))) && xi7.s1(vk1Var.o0).n4.N2.f) {
            arrayList.add(bc.i(4, nwb.w0(nwb.jk, vk1Var.n0), eb2.b0(kh6.M0(2131752442, null)), kh6.M0(2131752443, null)));
            arrayList.add(sgc.C(-7, null));
        }
        if (vk1Var.a1.a()) {
            vk1Var.R0 = arrayList.size();
            arrayList.add(sgc.n(vk1Var.T0, -2));
            return;
        }
        arrayList.add(sgc.C(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        pk1 pk1Var = (pk1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        rk1 rk1Var = pk1Var.f;
        int i = pk1Var.d;
        int i2 = rk1.y;
        if (i == 0) {
            arrayList = rk1Var.r;
        } else {
            arrayList = rk1Var.n;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = r7b.b;
            sgc L = sgc.L(r7b.class);
            L.H = (TL_stars.StarsTransaction) obj3;
            L.r = true;
            arrayList2.add(L);
        }
        if (i == 0) {
            str = rk1Var.s;
        } else {
            str = rk1Var.h;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(sgc.q(arrayList2.size(), 7));
            arrayList2.add(sgc.q(arrayList2.size(), 7));
            arrayList2.add(sgc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (ykc) obj2);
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
