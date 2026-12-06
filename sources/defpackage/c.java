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
public final class c implements fkc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        hhc hhcVar;
        k51 k51Var = (k51) this.b;
        k51Var.M.dismiss();
        k51Var.E = (String) obj;
        k51Var.F = (TLRPC.InputDocument) obj2;
        k51Var.x = false;
        ul.r(k51Var.e);
        k51Var.n.setSticker(k51Var.E);
        k51Var.g0(true);
        ya yaVar = k51Var.a;
        if (yaVar != null && (hhcVar = yaVar.h3) != null) {
            hhcVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        oa1 oa1Var = (oa1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        hhc hhcVar = (hhc) obj2;
        boolean isEmpty = oa1Var.G.isEmpty();
        ArrayList arrayList2 = oa1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            yfc c = yfc.c(1, 2131231777, fg6.M0(2131749237, null));
            c.r = true;
            arrayList.add(c);
            if (!oa1Var.getUserConfig().X && !oa1Var.getMessagesController().F3()) {
                yfc c2 = yfc.c(2, 2131231771, fg6.M0(2131749208, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(yfc.D(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = oa1Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = oa1Var.getMessagesController().M0(l)) != null) {
                    q91 q91Var = new q91(oa1Var, (byte) 0);
                    int i3 = ma1.b;
                    yfc L = yfc.L(ma1.class);
                    L.H = M0;
                    L.E = q91Var;
                    arrayList.add(L);
                }
            }
            arrayList.add(yfc.D(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                la1 la1Var = (la1) obj4;
                t tVar = new t(oa1Var, la1Var, (byte) 29);
                int i4 = ja1.b;
                yfc L2 = yfc.L(ja1.class);
                L2.H = la1Var;
                L2.E = tVar;
                L2.M(oa1Var.f0(la1Var.c));
                arrayList.add(L2);
            }
            if (!oa1Var.F) {
                arrayList.add(yfc.q(-1, 8));
                arrayList.add(yfc.q(-2, 8));
                arrayList.add(yfc.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        vc1 vc1Var = (vc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = vc1Var.J;
        RectF rectF = vc1Var.z0;
        pc1 pc1Var = vc1Var.f;
        if (vc1Var.g()) {
            if (vc1Var.H == null) {
                runnable.run();
                return;
            }
            fw3 editText = pc1Var.getEditText();
            canvas.translate(-editText.q0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, vc1Var.H.getWidth(), vc1Var.H.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, vc1Var.H.getWidth(), vc1Var.H.getHeight() - 1);
            vc1Var.h(vc1Var.Q, canvas, rectF, 0.0f, true, (-pc1Var.getX()) - editText.getPaddingLeft(), ((-pc1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(vc1Var.H, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = vc1Var.Q.c(1.0f);
        fw3 editText2 = pc1Var.getEditText();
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
        fw3 editText3 = pc1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((uh1) this.b).D0((ArrayList) obj, (hhc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        x8b x8bVar;
        pk1 pk1Var = (pk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        hhc hhcVar = (hhc) obj2;
        pk1Var.R0 = -1;
        TLRPC.Chat M0 = qh7.s1(pk1Var.o0).M0(Long.valueOf(-pk1Var.p0));
        TLRPC.ChatFull N0 = qh7.s1(pk1Var.o0).N0(-pk1Var.p0);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = -1;
        }
        if (pk1Var.b1) {
            arrayList.add(yfc.g(pk1Var.s0));
            x8b x8bVar2 = pk1Var.l1;
            if (x8bVar2 != null && !x8bVar2.l) {
                arrayList.add(yfc.h(5, i, x8bVar2));
                arrayList.add(yfc.C(-1, null));
            }
            x8b x8bVar3 = pk1Var.m1;
            if (x8bVar3 != null && !x8bVar3.l) {
                arrayList.add(yfc.h(2, i, x8bVar3));
                arrayList.add(yfc.C(-2, null));
            }
        }
        if (pk1Var.c1 && (x8bVar = pk1Var.n1) != null && !x8bVar.l) {
            arrayList.add(yfc.h(2, i, x8bVar));
            arrayList.add(yfc.C(-3, null));
        }
        if (pk1Var.o1) {
            arrayList.add(yfc.b(fg6.M0(2131748129, null)));
            arrayList.add(yfc.w(pk1Var.p1));
            arrayList.add(yfc.w(pk1Var.q1));
            arrayList.add(yfc.w(pk1Var.r1));
            arrayList.add(yfc.C(-4, pk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (pk1Var.b1) {
                arrayList.add(yfc.b(fg6.M0(2131748150, null)));
                arrayList.add(yfc.k(pk1Var.w0));
                arrayList.add(yfc.C(-5, pk1Var.t0));
                int f = qh7.s1(pk1Var.o0).n4.e2.f();
                String M02 = fg6.M0(2131748109, null);
                boolean z = false;
                if (pk1Var.r0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    ro2 ro2Var = new ro2(0, new rc(i2, null, context, false));
                    ro2Var.s = ul.M(1.0f);
                    spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                yfc i3 = yfc.i(1, M02);
                if (pk1Var.r0 >= f && pk1Var.j1) {
                    z = true;
                }
                i3.M(z);
                arrayList.add(i3);
                arrayList.add(yfc.C(-8, fg6.M0(2131748108, null)));
            }
            if (pk1Var.c1) {
                arrayList.add(yfc.b(fg6.M0(2131748117, null)));
                arrayList.add(yfc.j(3, pk1Var.C0));
                arrayList.add(yfc.C(-6, pk1Var.v0));
            }
        }
        if (se2.V(qh7.s1(pk1Var.o0).M0(Long.valueOf(-pk1Var.p0))) && qh7.s1(pk1Var.o0).n4.N2.f) {
            arrayList.add(ac.i(4, svb.w0(svb.jk, pk1Var.n0), za2.b0(fg6.M0(2131752442, null)), fg6.M0(2131752443, null)));
            arrayList.add(yfc.C(-7, null));
        }
        if (pk1Var.a1.a()) {
            pk1Var.R0 = arrayList.size();
            arrayList.add(yfc.n(pk1Var.T0, -2));
            return;
        }
        arrayList.add(yfc.C(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        jk1 jk1Var = (jk1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        hhc hhcVar = (hhc) obj2;
        lk1 lk1Var = jk1Var.f;
        int i = jk1Var.d;
        int i2 = lk1.y;
        if (i == 0) {
            arrayList = lk1Var.r;
        } else {
            arrayList = lk1Var.n;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = u6b.b;
            yfc L = yfc.L(u6b.class);
            L.H = (TL_stars.StarsTransaction) obj3;
            L.r = true;
            arrayList2.add(L);
        }
        if (i == 0) {
            str = lk1Var.s;
        } else {
            str = lk1Var.h;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(yfc.q(arrayList2.size(), 7));
            arrayList2.add(yfc.q(arrayList2.size(), 7));
            arrayList2.add(yfc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (ekc) obj2);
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
