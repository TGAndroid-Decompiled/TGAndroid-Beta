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
public final class d implements jhe {
    public final byte a;
    public final Object b;

    public d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        wde wdeVar;
        a71 a71Var = (a71) this.b;
        a71Var.P.dismiss();
        a71Var.H = (String) obj;
        a71Var.I = (TLRPC.InputDocument) obj2;
        a71Var.x = false;
        an.r(a71Var.e);
        a71Var.n.setSticker(a71Var.H);
        a71Var.o0(true);
        za zaVar = a71Var.a;
        if (zaVar != null && (wdeVar = zaVar.j3) != null) {
            wdeVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat O0;
        gc1 gc1Var = (gc1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        boolean isEmpty = gc1Var.J.isEmpty();
        ArrayList arrayList2 = gc1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            lce c = lce.c(1, 2131231783, qo6.M0(2131749132, null));
            c.r = true;
            arrayList.add(c);
            if (!gc1Var.getUserConfig().a0 && !gc1Var.getMessagesController().K3()) {
                lce c2 = lce.c(2, 2131231777, qo6.M0(2131749103, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(lce.E(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = gc1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (O0 = gc1Var.getMessagesController().O0(l)) != null) {
                    jb1 jb1Var = new jb1(gc1Var, (byte) 0);
                    int i3 = ec1.b;
                    lce M = lce.M(ec1.class);
                    M.H = O0;
                    M.E = jb1Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(lce.E(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                dc1 dc1Var = (dc1) obj4;
                s sVar = new s(gc1Var, dc1Var, (byte) 29);
                int i4 = bc1.b;
                lce M2 = lce.M(bc1.class);
                M2.H = dc1Var;
                M2.E = sVar;
                M2.N(gc1Var.n0(dc1Var.c));
                arrayList.add(M2);
            }
            if (!gc1Var.I) {
                arrayList.add(lce.q(-1, 8));
                arrayList.add(lce.q(-2, 8));
                arrayList.add(lce.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        ne1 ne1Var = (ne1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = ne1Var.M;
        RectF rectF = ne1Var.C0;
        he1 he1Var = ne1Var.f;
        if (ne1Var.g()) {
            if (ne1Var.K == null) {
                runnable.run();
                return;
            }
            o04 editText = he1Var.getEditText();
            canvas.translate(-editText.t0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, ne1Var.K.getWidth(), ne1Var.K.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, ne1Var.K.getWidth(), ne1Var.K.getHeight() - 1);
            ne1Var.h(ne1Var.T, canvas, rectF, 0.0f, true, (-he1Var.getX()) - editText.getPaddingLeft(), ((-he1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(ne1Var.K, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = ne1Var.T.c(1.0f);
        o04 editText2 = he1Var.getEditText();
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
        o04 editText3 = he1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((lj1) this.b).L0((ArrayList) obj, (wde) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        rkb rkbVar;
        jm1 jm1Var = (jm1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        jm1Var.U0 = -1;
        TLRPC.Chat O0 = kq7.w1(jm1Var.r0).O0(Long.valueOf(-jm1Var.s0));
        TLRPC.ChatFull P0 = kq7.w1(jm1Var.r0).P0(-jm1Var.s0);
        if (P0 != null) {
            i = P0.stats_dc;
        } else {
            i = -1;
        }
        if (jm1Var.e1) {
            arrayList.add(lce.g(jm1Var.v0));
            rkb rkbVar2 = jm1Var.o1;
            if (rkbVar2 != null && !rkbVar2.l) {
                arrayList.add(lce.h(5, i, rkbVar2));
                arrayList.add(lce.D(-1, null));
            }
            rkb rkbVar3 = jm1Var.p1;
            if (rkbVar3 != null && !rkbVar3.l) {
                arrayList.add(lce.h(2, i, rkbVar3));
                arrayList.add(lce.D(-2, null));
            }
        }
        if (jm1Var.f1 && (rkbVar = jm1Var.q1) != null && !rkbVar.l) {
            arrayList.add(lce.h(2, i, rkbVar));
            arrayList.add(lce.D(-3, null));
        }
        if (jm1Var.r1) {
            arrayList.add(lce.b(qo6.M0(2131748019, null)));
            arrayList.add(lce.w(jm1Var.s1));
            arrayList.add(lce.w(jm1Var.t1));
            arrayList.add(lce.w(jm1Var.u1));
            arrayList.add(lce.D(-4, jm1Var.x0));
        }
        if (O0 != null && O0.creator) {
            if (jm1Var.e1) {
                arrayList.add(lce.b(qo6.M0(2131748040, null)));
                arrayList.add(lce.k(jm1Var.z0));
                arrayList.add(lce.D(-5, jm1Var.w0));
                int f = kq7.w1(jm1Var.r0).r4.k2.f();
                String M0 = qo6.M0(2131747999, null);
                boolean z = false;
                if (jm1Var.u0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    hr2 hr2Var = new hr2(0, new ud(i2, null, context, false));
                    hr2Var.s = an.M(1.0f);
                    spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                lce i3 = lce.i(1, M0);
                if (jm1Var.u0 >= f && jm1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(lce.D(-8, qo6.M0(2131747998, null)));
            }
            if (jm1Var.f1) {
                arrayList.add(lce.b(qo6.M0(2131748007, null)));
                arrayList.add(lce.j(3, jm1Var.F0));
                arrayList.add(lce.D(-6, jm1Var.y0));
            }
        }
        if (yg2.V(kq7.w1(jm1Var.r0).O0(Long.valueOf(-jm1Var.s0))) && kq7.w1(jm1Var.r0).r4.T2.f) {
            arrayList.add(bc.i(4, ord.u0(ord.dk, jm1Var.q0), cd2.j0(qo6.M0(2131752411, null)), qo6.M0(2131752412, null)));
            arrayList.add(lce.D(-7, null));
        }
        if (jm1Var.d1.a()) {
            jm1Var.U0 = arrayList.size();
            arrayList.add(lce.n(jm1Var.W0, -2));
            return;
        }
        arrayList.add(lce.D(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        dm1 dm1Var = (dm1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        fm1 fm1Var = dm1Var.f;
        int i = dm1Var.d;
        int i2 = fm1.H;
        if (i == 0) {
            arrayList = fm1Var.s;
        } else {
            arrayList = fm1Var.r;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = pib.b;
            lce M = lce.M(pib.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList2.add(M);
        }
        if (i == 0) {
            str = fm1Var.w;
        } else {
            str = fm1Var.n;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(lce.q(arrayList2.size(), 7));
            arrayList2.add(lce.q(arrayList2.size(), 7));
            arrayList2.add(lce.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).z0((Canvas) obj, (ihe) obj2);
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
