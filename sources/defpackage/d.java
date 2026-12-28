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
public final class d implements w7f {
    public final byte a;
    public final Object b;

    public d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        o4f o4fVar;
        x51 x51Var = (x51) this.b;
        x51Var.P.dismiss();
        x51Var.H = (String) obj;
        x51Var.I = (h3c) obj2;
        x51Var.x = false;
        nm.r(x51Var.e);
        x51Var.n.setSticker(x51Var.H);
        x51Var.o0(true);
        xa xaVar = x51Var.a;
        if (xaVar != null && (o4fVar = xaVar.j3) != null) {
            o4fVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        tub O0;
        za1 za1Var = (za1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        o4f o4fVar = (o4f) obj2;
        boolean isEmpty = za1Var.J.isEmpty();
        ArrayList arrayList2 = za1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            d3f c = d3f.c(1, 2131231783, ki6.M0(2131749132, null));
            c.r = true;
            arrayList.add(c);
            if (!za1Var.getUserConfig().a0 && !za1Var.getMessagesController().K3()) {
                d3f c2 = d3f.c(2, 2131231777, ki6.M0(2131749103, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(d3f.E(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = za1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (O0 = za1Var.getMessagesController().O0(l)) != null) {
                    ea1 ea1Var = new ea1(za1Var, (byte) 0);
                    int i3 = xa1.b;
                    d3f M = d3f.M(xa1.class);
                    M.H = O0;
                    M.E = ea1Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(d3f.E(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                wa1 wa1Var = (wa1) obj4;
                s sVar = new s(za1Var, wa1Var, (byte) 29);
                int i4 = ua1.b;
                d3f M2 = d3f.M(ua1.class);
                M2.H = wa1Var;
                M2.E = sVar;
                M2.N(za1Var.n0(wa1Var.c));
                arrayList.add(M2);
            }
            if (!za1Var.I) {
                arrayList.add(d3f.q(-1, 8));
                arrayList.add(d3f.q(-2, 8));
                arrayList.add(d3f.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        ed1 ed1Var = (ed1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = ed1Var.M;
        RectF rectF = ed1Var.C0;
        zc1 zc1Var = ed1Var.f;
        if (ed1Var.g()) {
            if (ed1Var.K == null) {
                runnable.run();
                return;
            }
            nx3 editText = zc1Var.getEditText();
            canvas.translate(-editText.t0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, ed1Var.K.getWidth(), ed1Var.K.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, ed1Var.K.getWidth(), ed1Var.K.getHeight() - 1);
            ed1Var.h(ed1Var.T, canvas, rectF, 0.0f, true, (-zc1Var.getX()) - editText.getPaddingLeft(), ((-zc1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(ed1Var.K, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = ed1Var.T.c(1.0f);
        nx3 editText2 = zc1Var.getEditText();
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
        nx3 editText3 = zc1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((ai1) this.b).L0((ArrayList) obj, (o4f) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        m9b m9bVar;
        yk1 yk1Var = (yk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        o4f o4fVar = (o4f) obj2;
        yk1Var.U0 = -1;
        tub O0 = gj7.w1(yk1Var.r0).O0(Long.valueOf(-yk1Var.s0));
        vub P0 = gj7.w1(yk1Var.r0).P0(-yk1Var.s0);
        if (P0 != null) {
            i = P0.stats_dc;
        } else {
            i = -1;
        }
        if (yk1Var.e1) {
            arrayList.add(d3f.g(yk1Var.v0));
            m9b m9bVar2 = yk1Var.o1;
            if (m9bVar2 != null && !m9bVar2.l) {
                arrayList.add(d3f.h(5, i, m9bVar2));
                arrayList.add(d3f.D(-1, null));
            }
            m9b m9bVar3 = yk1Var.p1;
            if (m9bVar3 != null && !m9bVar3.l) {
                arrayList.add(d3f.h(2, i, m9bVar3));
                arrayList.add(d3f.D(-2, null));
            }
        }
        if (yk1Var.f1 && (m9bVar = yk1Var.q1) != null && !m9bVar.l) {
            arrayList.add(d3f.h(2, i, m9bVar));
            arrayList.add(d3f.D(-3, null));
        }
        if (yk1Var.r1) {
            arrayList.add(d3f.b(ki6.M0(2131748019, null)));
            arrayList.add(d3f.w(yk1Var.s1));
            arrayList.add(d3f.w(yk1Var.t1));
            arrayList.add(d3f.w(yk1Var.u1));
            arrayList.add(d3f.D(-4, yk1Var.x0));
        }
        if (O0 != null && O0.creator) {
            if (yk1Var.e1) {
                arrayList.add(d3f.b(ki6.M0(2131748040, null)));
                arrayList.add(d3f.k(yk1Var.z0));
                arrayList.add(d3f.D(-5, yk1Var.w0));
                int f = gj7.w1(yk1Var.r0).r4.j2.f();
                String M0 = ki6.M0(2131747999, null);
                boolean z = false;
                if (yk1Var.u0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    so2 so2Var = new so2(0, new qd(i2, null, context, false));
                    so2Var.s = nm.M(1.0f);
                    spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                d3f i3 = d3f.i(1, M0);
                if (yk1Var.u0 >= f && yk1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(d3f.D(-8, ki6.M0(2131747998, null)));
            }
            if (yk1Var.f1) {
                arrayList.add(d3f.b(ki6.M0(2131748007, null)));
                arrayList.add(d3f.j(3, yk1Var.F0));
                arrayList.add(d3f.D(-6, yk1Var.y0));
            }
        }
        if (pe2.V(gj7.w1(yk1Var.r0).O0(Long.valueOf(-yk1Var.s0))) && gj7.w1(yk1Var.r0).r4.S2.f) {
            arrayList.add(zb.i(4, aje.u0(aje.dk, yk1Var.q0), ab2.j0(ki6.M0(2131752411, null)), ki6.M0(2131752412, null)));
            arrayList.add(d3f.D(-7, null));
        }
        if (yk1Var.d1.a()) {
            yk1Var.U0 = arrayList.size();
            arrayList.add(d3f.n(yk1Var.W0, -2));
            return;
        }
        arrayList.add(d3f.D(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        sk1 sk1Var = (sk1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        o4f o4fVar = (o4f) obj2;
        uk1 uk1Var = sk1Var.f;
        int i = sk1Var.d;
        int i2 = uk1.H;
        if (i == 0) {
            arrayList = uk1Var.s;
        } else {
            arrayList = uk1Var.r;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = l7b.b;
            d3f M = d3f.M(l7b.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList2.add(M);
        }
        if (i == 0) {
            str = uk1Var.w;
        } else {
            str = uk1Var.n;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(d3f.q(arrayList2.size(), 7));
            arrayList2.add(d3f.q(arrayList2.size(), 7));
            arrayList2.add(d3f.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).z0((Canvas) obj, (v7f) obj2);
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
