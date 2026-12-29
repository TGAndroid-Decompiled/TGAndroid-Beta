package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class d implements nbf {
    public final byte a;
    public final Object b;

    public d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        f8f f8fVar;
        y51 y51Var = (y51) this.b;
        y51Var.P.dismiss();
        y51Var.H = (String) obj;
        y51Var.I = (y5c) obj2;
        y51Var.x = false;
        nm.r(y51Var.e);
        y51Var.n.setSticker(y51Var.H);
        y51Var.o0(true);
        xa xaVar = y51Var.a;
        if (xaVar != null && (f8fVar = xaVar.j3) != null) {
            f8fVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        bxb O0;
        ab1 ab1Var = (ab1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f8f f8fVar = (f8f) obj2;
        boolean isEmpty = ab1Var.J.isEmpty();
        ArrayList arrayList2 = ab1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            v6f c = v6f.c(1, 2131231783, fj6.M0(2131749132, null));
            c.r = true;
            arrayList.add(c);
            if (!ab1Var.getUserConfig().a0 && !ab1Var.getMessagesController().I3()) {
                v6f c2 = v6f.c(2, 2131231777, fj6.M0(2131749103, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(v6f.E(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = ab1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (O0 = ab1Var.getMessagesController().O0(l)) != null) {
                    fa1 fa1Var = new fa1(ab1Var, (byte) 0);
                    int i3 = ya1.b;
                    v6f M = v6f.M(ya1.class);
                    M.H = O0;
                    M.E = fa1Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(v6f.E(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                xa1 xa1Var = (xa1) obj4;
                s sVar = new s(ab1Var, xa1Var, (byte) 29);
                int i4 = va1.b;
                v6f M2 = v6f.M(va1.class);
                M2.H = xa1Var;
                M2.E = sVar;
                M2.N(ab1Var.n0(xa1Var.c));
                arrayList.add(M2);
            }
            if (!ab1Var.I) {
                arrayList.add(v6f.q(-1, 8));
                arrayList.add(v6f.q(-2, 8));
                arrayList.add(v6f.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        fd1 fd1Var = (fd1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = fd1Var.M;
        RectF rectF = fd1Var.C0;
        ad1 ad1Var = fd1Var.f;
        if (fd1Var.g()) {
            if (fd1Var.K == null) {
                runnable.run();
                return;
            }
            ox3 editText = ad1Var.getEditText();
            canvas.translate(-editText.t0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, fd1Var.K.getWidth(), fd1Var.K.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, fd1Var.K.getWidth(), fd1Var.K.getHeight() - 1);
            fd1Var.h(fd1Var.T, canvas, rectF, 0.0f, true, (-ad1Var.getX()) - editText.getPaddingLeft(), ((-ad1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(fd1Var.K, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = fd1Var.T.c(1.0f);
        ox3 editText2 = ad1Var.getEditText();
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
        ox3 editText3 = ad1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((bi1) this.b).L0((ArrayList) obj, (f8f) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        fbb fbbVar;
        zk1 zk1Var = (zk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f8f f8fVar = (f8f) obj2;
        zk1Var.U0 = -1;
        bxb O0 = mk7.w1(zk1Var.r0).O0(Long.valueOf(-zk1Var.s0));
        dxb P0 = mk7.w1(zk1Var.r0).P0(-zk1Var.s0);
        if (P0 != null) {
            i = P0.stats_dc;
        } else {
            i = -1;
        }
        if (zk1Var.e1) {
            arrayList.add(v6f.g(zk1Var.v0));
            fbb fbbVar2 = zk1Var.o1;
            if (fbbVar2 != null && !fbbVar2.l) {
                arrayList.add(v6f.h(5, i, fbbVar2));
                arrayList.add(v6f.D(-1, null));
            }
            fbb fbbVar3 = zk1Var.p1;
            if (fbbVar3 != null && !fbbVar3.l) {
                arrayList.add(v6f.h(2, i, fbbVar3));
                arrayList.add(v6f.D(-2, null));
            }
        }
        if (zk1Var.f1 && (fbbVar = zk1Var.q1) != null && !fbbVar.l) {
            arrayList.add(v6f.h(2, i, fbbVar));
            arrayList.add(v6f.D(-3, null));
        }
        if (zk1Var.r1) {
            arrayList.add(v6f.b(fj6.M0(2131747986, null)));
            arrayList.add(v6f.w(zk1Var.s1));
            arrayList.add(v6f.w(zk1Var.t1));
            arrayList.add(v6f.w(zk1Var.u1));
            arrayList.add(v6f.D(-4, zk1Var.x0));
        }
        if (O0 != null && O0.creator) {
            if (zk1Var.e1) {
                arrayList.add(v6f.b(fj6.M0(2131748007, null)));
                arrayList.add(v6f.k(zk1Var.z0));
                arrayList.add(v6f.D(-5, zk1Var.w0));
                int f = mk7.w1(zk1Var.r0).r4.l2.f();
                String M0 = fj6.M0(2131747966, null);
                boolean z = false;
                if (zk1Var.u0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    to2 to2Var = new to2(0, new qd(i2, null, context, false));
                    to2Var.s = nm.M(1.0f);
                    spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                v6f i3 = v6f.i(1, M0);
                if (zk1Var.u0 >= f && zk1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(v6f.D(-8, fj6.M0(2131747965, null)));
            }
            if (zk1Var.f1) {
                arrayList.add(v6f.b(fj6.M0(2131747974, null)));
                arrayList.add(v6f.j(3, zk1Var.F0));
                arrayList.add(v6f.D(-6, zk1Var.y0));
            }
        }
        if (qe2.V(mk7.w1(zk1Var.r0).O0(Long.valueOf(-zk1Var.s0))) && mk7.w1(zk1Var.r0).r4.U2.f) {
            arrayList.add(zb.i(4, yle.u0(yle.dk, zk1Var.q0), bb2.j0(fj6.M0(2131752411, null)), fj6.M0(2131752412, null)));
            arrayList.add(v6f.D(-7, null));
        }
        if (zk1Var.d1.a()) {
            zk1Var.U0 = arrayList.size();
            arrayList.add(v6f.n(zk1Var.W0, -2));
            return;
        }
        arrayList.add(v6f.D(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        tk1 tk1Var = (tk1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        f8f f8fVar = (f8f) obj2;
        vk1 vk1Var = tk1Var.f;
        int i = tk1Var.d;
        int i2 = vk1.H;
        if (i == 0) {
            arrayList = vk1Var.s;
        } else {
            arrayList = vk1Var.r;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = e9b.b;
            v6f M = v6f.M(e9b.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList2.add(M);
        }
        if (i == 0) {
            str = vk1Var.w;
        } else {
            str = vk1Var.n;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(v6f.q(arrayList2.size(), 7));
            arrayList2.add(v6f.q(arrayList2.size(), 7));
            arrayList2.add(v6f.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).z0((Canvas) obj, (mbf) obj2);
    }

    private final void i(java.lang.Object r21, java.lang.Object r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d.i(java.lang.Object, java.lang.Object):void");
    }

    private final void j(Object obj, Object obj2) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((Runnable) obj2).run();
        ((ChatAttachAlertPhotoLayout) this.b).setStarsPrice(((Long) obj).longValue());
    }

    @Override
    public final void a(java.lang.Object r36, java.lang.Object r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d.a(java.lang.Object, java.lang.Object):void");
    }
}
