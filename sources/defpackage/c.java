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
public final class c implements jmc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        kjc kjcVar;
        p51 p51Var = (p51) this.b;
        p51Var.M.dismiss();
        p51Var.E = (String) obj;
        p51Var.F = (TLRPC.InputDocument) obj2;
        p51Var.x = false;
        bm.r(p51Var.e);
        p51Var.n.setSticker(p51Var.E);
        p51Var.h0(true);
        za zaVar = p51Var.a;
        if (zaVar != null && (kjcVar = zaVar.h3) != null) {
            kjcVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        wa1 wa1Var = (wa1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kjc kjcVar = (kjc) obj2;
        boolean isEmpty = wa1Var.G.isEmpty();
        ArrayList arrayList2 = wa1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            zhc c = zhc.c(1, 2131231778, fi6.M0(2131749211, null));
            c.r = true;
            arrayList.add(c);
            if (!wa1Var.getUserConfig().X && !wa1Var.getMessagesController().F3()) {
                zhc c2 = zhc.c(2, 2131231772, fi6.M0(2131749182, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(zhc.E(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = wa1Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = wa1Var.getMessagesController().M0(l)) != null) {
                    z91 z91Var = new z91(wa1Var, (byte) 0);
                    int i3 = ua1.b;
                    zhc M = zhc.M(ua1.class);
                    M.H = M0;
                    M.E = z91Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(zhc.E(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                ta1 ta1Var = (ta1) obj4;
                t tVar = new t(wa1Var, ta1Var, (byte) 29);
                int i4 = ra1.b;
                zhc M2 = zhc.M(ra1.class);
                M2.H = ta1Var;
                M2.E = tVar;
                M2.N(wa1Var.g0(ta1Var.c));
                arrayList.add(M2);
            }
            if (!wa1Var.F) {
                arrayList.add(zhc.q(-1, 8));
                arrayList.add(zhc.q(-2, 8));
                arrayList.add(zhc.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        dd1 dd1Var = (dd1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = dd1Var.J;
        RectF rectF = dd1Var.z0;
        xc1 xc1Var = dd1Var.f;
        if (dd1Var.g()) {
            if (dd1Var.H == null) {
                runnable.run();
                return;
            }
            vw3 editText = xc1Var.getEditText();
            canvas.translate(-editText.q0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, dd1Var.H.getWidth(), dd1Var.H.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, dd1Var.H.getWidth(), dd1Var.H.getHeight() - 1);
            dd1Var.h(dd1Var.Q, canvas, rectF, 0.0f, true, (-xc1Var.getX()) - editText.getPaddingLeft(), ((-xc1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(dd1Var.H, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = dd1Var.Q.c(1.0f);
        vw3 editText2 = xc1Var.getEditText();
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
        vw3 editText3 = xc1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((zh1) this.b).E0((ArrayList) obj, (kjc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        bbb bbbVar;
        vk1 vk1Var = (vk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kjc kjcVar = (kjc) obj2;
        vk1Var.R0 = -1;
        TLRPC.Chat M0 = ij7.s1(vk1Var.o0).M0(Long.valueOf(-vk1Var.p0));
        TLRPC.ChatFull N0 = ij7.s1(vk1Var.o0).N0(-vk1Var.p0);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = -1;
        }
        if (vk1Var.b1) {
            arrayList.add(zhc.g(vk1Var.s0));
            bbb bbbVar2 = vk1Var.l1;
            if (bbbVar2 != null && !bbbVar2.l) {
                arrayList.add(zhc.h(5, i, bbbVar2));
                arrayList.add(zhc.D(-1, null));
            }
            bbb bbbVar3 = vk1Var.m1;
            if (bbbVar3 != null && !bbbVar3.l) {
                arrayList.add(zhc.h(2, i, bbbVar3));
                arrayList.add(zhc.D(-2, null));
            }
        }
        if (vk1Var.c1 && (bbbVar = vk1Var.n1) != null && !bbbVar.l) {
            arrayList.add(zhc.h(2, i, bbbVar));
            arrayList.add(zhc.D(-3, null));
        }
        if (vk1Var.o1) {
            arrayList.add(zhc.b(fi6.M0(2131748096, null)));
            arrayList.add(zhc.w(vk1Var.p1));
            arrayList.add(zhc.w(vk1Var.q1));
            arrayList.add(zhc.w(vk1Var.r1));
            arrayList.add(zhc.D(-4, vk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (vk1Var.b1) {
                arrayList.add(zhc.b(fi6.M0(2131748117, null)));
                arrayList.add(zhc.k(vk1Var.w0));
                arrayList.add(zhc.D(-5, vk1Var.t0));
                int f = ij7.s1(vk1Var.o0).n4.c2.f();
                String M02 = fi6.M0(2131748076, null);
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
                    ip2 ip2Var = new ip2(0, new sc(i2, null, context, false));
                    ip2Var.s = bm.M(1.0f);
                    spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                zhc i3 = zhc.i(1, M02);
                if (vk1Var.r0 >= f && vk1Var.j1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(zhc.D(-8, fi6.M0(2131748075, null)));
            }
            if (vk1Var.c1) {
                arrayList.add(zhc.b(fi6.M0(2131748084, null)));
                arrayList.add(zhc.j(3, vk1Var.C0));
                arrayList.add(zhc.D(-6, vk1Var.v0));
            }
        }
        if (bf2.V(ij7.s1(vk1Var.o0).M0(Long.valueOf(-vk1Var.p0))) && ij7.s1(vk1Var.o0).n4.L2.f) {
            arrayList.add(bc.i(4, vxb.u0(vxb.dk, vk1Var.n0), fb2.c0(fi6.M0(2131752443, null)), fi6.M0(2131752444, null)));
            arrayList.add(zhc.D(-7, null));
        }
        if (vk1Var.a1.a()) {
            vk1Var.R0 = arrayList.size();
            arrayList.add(zhc.n(vk1Var.T0, -2));
            return;
        }
        arrayList.add(zhc.D(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        pk1 pk1Var = (pk1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        kjc kjcVar = (kjc) obj2;
        rk1 rk1Var = pk1Var.f;
        int i = pk1Var.d;
        int i2 = rk1.E;
        if (i == 0) {
            arrayList = rk1Var.s;
        } else {
            arrayList = rk1Var.r;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = z8b.b;
            zhc M = zhc.M(z8b.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList2.add(M);
        }
        if (i == 0) {
            str = rk1Var.w;
        } else {
            str = rk1Var.n;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(zhc.q(arrayList2.size(), 7));
            arrayList2.add(zhc.q(arrayList2.size(), 7));
            arrayList2.add(zhc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (imc) obj2);
    }

    private final void i(java.lang.Object r21, java.lang.Object r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.i(java.lang.Object, java.lang.Object):void");
    }

    private final void j(Object obj, Object obj2) {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ((Runnable) obj2).run();
        ((ChatAttachAlertPhotoLayout) this.b).setStarsPrice(((Long) obj).longValue());
    }

    @Override
    public final void a(java.lang.Object r36, java.lang.Object r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.a(java.lang.Object, java.lang.Object):void");
    }
}
