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
public final class c implements rvc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        ksc kscVar;
        g61 g61Var = (g61) this.b;
        g61Var.P.dismiss();
        g61Var.H = (String) obj;
        g61Var.I = (TLRPC.InputDocument) obj2;
        g61Var.x = false;
        cm.r(g61Var.e);
        g61Var.n.setSticker(g61Var.H);
        g61Var.n0(true);
        za zaVar = g61Var.a;
        if (zaVar != null && (kscVar = zaVar.k3) != null) {
            kscVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        nb1 nb1Var = (nb1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ksc kscVar = (ksc) obj2;
        boolean isEmpty = nb1Var.J.isEmpty();
        ArrayList arrayList2 = nb1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            zqc c = zqc.c(1, 2131231782, on6.M0(2131749175, null));
            c.r = true;
            arrayList.add(c);
            if (!nb1Var.getUserConfig().a0 && !nb1Var.getMessagesController().F3()) {
                zqc c2 = zqc.c(2, 2131231776, on6.M0(2131749146, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(zqc.E(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = nb1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = nb1Var.getMessagesController().M0(l)) != null) {
                    qa1 qa1Var = new qa1(nb1Var, (byte) 0);
                    int i3 = lb1.b;
                    zqc M = zqc.M(lb1.class);
                    M.H = M0;
                    M.E = qa1Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(zqc.E(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                kb1 kb1Var = (kb1) obj4;
                s sVar = new s(nb1Var, kb1Var, (byte) 29);
                int i4 = ib1.b;
                zqc M2 = zqc.M(ib1.class);
                M2.H = kb1Var;
                M2.E = sVar;
                M2.N(nb1Var.m0(kb1Var.c));
                arrayList.add(M2);
            }
            if (!nb1Var.I) {
                arrayList.add(zqc.q(-1, 8));
                arrayList.add(zqc.q(-2, 8));
                arrayList.add(zqc.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        ud1 ud1Var = (ud1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = ud1Var.M;
        RectF rectF = ud1Var.C0;
        od1 od1Var = ud1Var.f;
        if (ud1Var.g()) {
            if (ud1Var.K == null) {
                runnable.run();
                return;
            }
            lz3 editText = od1Var.getEditText();
            canvas.translate(-editText.t0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, ud1Var.K.getWidth(), ud1Var.K.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, ud1Var.K.getWidth(), ud1Var.K.getHeight() - 1);
            ud1Var.h(ud1Var.T, canvas, rectF, 0.0f, true, (-od1Var.getX()) - editText.getPaddingLeft(), ((-od1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(ud1Var.K, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = ud1Var.T.c(1.0f);
        lz3 editText2 = od1Var.getEditText();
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
        lz3 editText3 = od1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((ti1) this.b).L0((ArrayList) obj, (ksc) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        ajb ajbVar;
        rl1 rl1Var = (rl1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ksc kscVar = (ksc) obj2;
        rl1Var.U0 = -1;
        TLRPC.Chat M0 = ep7.s1(rl1Var.r0).M0(Long.valueOf(-rl1Var.s0));
        TLRPC.ChatFull N0 = ep7.s1(rl1Var.r0).N0(-rl1Var.s0);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = -1;
        }
        if (rl1Var.e1) {
            arrayList.add(zqc.g(rl1Var.v0));
            ajb ajbVar2 = rl1Var.o1;
            if (ajbVar2 != null && !ajbVar2.l) {
                arrayList.add(zqc.h(5, i, ajbVar2));
                arrayList.add(zqc.D(-1, null));
            }
            ajb ajbVar3 = rl1Var.p1;
            if (ajbVar3 != null && !ajbVar3.l) {
                arrayList.add(zqc.h(2, i, ajbVar3));
                arrayList.add(zqc.D(-2, null));
            }
        }
        if (rl1Var.f1 && (ajbVar = rl1Var.q1) != null && !ajbVar.l) {
            arrayList.add(zqc.h(2, i, ajbVar));
            arrayList.add(zqc.D(-3, null));
        }
        if (rl1Var.r1) {
            arrayList.add(zqc.b(on6.M0(2131748060, null)));
            arrayList.add(zqc.w(rl1Var.s1));
            arrayList.add(zqc.w(rl1Var.t1));
            arrayList.add(zqc.w(rl1Var.u1));
            arrayList.add(zqc.D(-4, rl1Var.x0));
        }
        if (M0 != null && M0.creator) {
            if (rl1Var.e1) {
                arrayList.add(zqc.b(on6.M0(2131748081, null)));
                arrayList.add(zqc.k(rl1Var.z0));
                arrayList.add(zqc.D(-5, rl1Var.w0));
                int f = ep7.s1(rl1Var.r0).q4.d2.f();
                String M02 = on6.M0(2131748040, null);
                boolean z = false;
                if (rl1Var.u0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    mq2 mq2Var = new mq2(0, new sc(i2, null, context, false));
                    mq2Var.s = cm.M(1.0f);
                    spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                zqc i3 = zqc.i(1, M02);
                if (rl1Var.u0 >= f && rl1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(zqc.D(-8, on6.M0(2131748039, null)));
            }
            if (rl1Var.f1) {
                arrayList.add(zqc.b(on6.M0(2131748048, null)));
                arrayList.add(zqc.j(3, rl1Var.F0));
                arrayList.add(zqc.D(-6, rl1Var.y0));
            }
        }
        if (dg2.V(ep7.s1(rl1Var.r0).M0(Long.valueOf(-rl1Var.s0))) && ep7.s1(rl1Var.r0).q4.M2.f) {
            arrayList.add(bc.i(4, j6c.u0(j6c.dk, rl1Var.q0), ic2.i0(on6.M0(2131752443, null)), on6.M0(2131752444, null)));
            arrayList.add(zqc.D(-7, null));
        }
        if (rl1Var.d1.a()) {
            rl1Var.U0 = arrayList.size();
            arrayList.add(zqc.n(rl1Var.W0, -2));
            return;
        }
        arrayList.add(zqc.D(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        ll1 ll1Var = (ll1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        ksc kscVar = (ksc) obj2;
        nl1 nl1Var = ll1Var.f;
        int i = ll1Var.d;
        int i2 = nl1.H;
        if (i == 0) {
            arrayList = nl1Var.s;
        } else {
            arrayList = nl1Var.r;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = ygb.b;
            zqc M = zqc.M(ygb.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList2.add(M);
        }
        if (i == 0) {
            str = nl1Var.w;
        } else {
            str = nl1Var.n;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(zqc.q(arrayList2.size(), 7));
            arrayList2.add(zqc.q(arrayList2.size(), 7));
            arrayList2.add(zqc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (qvc) obj2);
    }

    private final void i(java.lang.Object r21, java.lang.Object r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.i(java.lang.Object, java.lang.Object):void");
    }

    private final void j(Object obj, Object obj2) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((Runnable) obj2).run();
        ((ChatAttachAlertPhotoLayout) this.b).setStarsPrice(((Long) obj).longValue());
    }

    @Override
    public final void a(java.lang.Object r36, java.lang.Object r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.a(java.lang.Object, java.lang.Object):void");
    }
}
