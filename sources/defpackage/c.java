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
public final class c implements lhc {
    public final byte a;
    public final Object b;

    public c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        oec oecVar;
        s41 s41Var = (s41) this.b;
        s41Var.M.dismiss();
        s41Var.E = (String) obj;
        s41Var.F = (TLRPC.InputDocument) obj2;
        s41Var.x = false;
        gl.r(s41Var.e);
        s41Var.n.setSticker(s41Var.E);
        s41Var.f0(true);
        va vaVar = s41Var.a;
        if (vaVar != null && (oecVar = vaVar.g3) != null) {
            oecVar.O(true);
        }
    }

    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        w91 w91Var = (w91) this.b;
        ArrayList arrayList = (ArrayList) obj;
        oec oecVar = (oec) obj2;
        boolean isEmpty = w91Var.G.isEmpty();
        ArrayList arrayList2 = w91Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            fdc c = fdc.c(1, 2131231777, ve6.M0(2131749236, null));
            c.r = true;
            arrayList.add(c);
            if (!w91Var.getUserConfig().X && !w91Var.getMessagesController().E3()) {
                fdc c2 = fdc.c(2, 2131231771, ve6.M0(2131749207, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(fdc.D(null));
        }
        int i = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = w91Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = w91Var.getMessagesController().M0(l)) != null) {
                    y81 y81Var = new y81(w91Var, (byte) 0);
                    int i3 = u91.b;
                    fdc L = fdc.L(u91.class);
                    L.H = M0;
                    L.E = y81Var;
                    arrayList.add(L);
                }
            }
            arrayList.add(fdc.D(null));
        }
        if (!isEmpty2) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                t91 t91Var = (t91) obj4;
                t tVar = new t(w91Var, t91Var, (byte) 29);
                int i4 = r91.b;
                fdc L2 = fdc.L(r91.class);
                L2.H = t91Var;
                L2.E = tVar;
                L2.M(w91Var.e0(t91Var.c));
                arrayList.add(L2);
            }
            if (!w91Var.F) {
                arrayList.add(fdc.q(-1, 8));
                arrayList.add(fdc.q(-2, 8));
                arrayList.add(fdc.q(-3, 8));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        dc1 dc1Var = (dc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = dc1Var.J;
        RectF rectF = dc1Var.z0;
        xb1 xb1Var = dc1Var.f;
        if (dc1Var.g()) {
            if (dc1Var.H == null) {
                runnable.run();
                return;
            }
            gv3 editText = xb1Var.getEditText();
            canvas.translate(-editText.q0, 0.0f);
            canvas.saveLayerAlpha(0.0f, 0.0f, dc1Var.H.getWidth(), dc1Var.H.getHeight(), 255, 31);
            rectF.set(0.0f, 1.0f, dc1Var.H.getWidth(), dc1Var.H.getHeight() - 1);
            dc1Var.h(dc1Var.Q, canvas, rectF, 0.0f, true, (-xb1Var.getX()) - editText.getPaddingLeft(), ((-xb1Var.getY()) - editText.getPaddingTop()) - editText.getExtendedPaddingTop(), true);
            canvas.save();
            paint.setAlpha(165);
            canvas.drawBitmap(dc1Var.H, 0.0f, 0.0f, paint);
            canvas.restore();
            canvas.restore();
            return;
        }
        Paint c = dc1Var.Q.c(1.0f);
        gv3 editText2 = xb1Var.getEditText();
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
        gv3 editText3 = xb1Var.getEditText();
        canvas.saveLayerAlpha(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), 255, 31);
        runnable.run();
        canvas.drawRect(0.0f, 0.0f, editText3.getWidth(), editText3.getHeight(), c);
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((bh1) this.b).C0((ArrayList) obj, (oec) obj2);
    }

    private final void f(Object obj, Object obj2) {
        int i;
        int i2;
        h6b h6bVar;
        wj1 wj1Var = (wj1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        oec oecVar = (oec) obj2;
        wj1Var.R0 = -1;
        TLRPC.Chat M0 = fg7.s1(wj1Var.o0).M0(Long.valueOf(-wj1Var.p0));
        TLRPC.ChatFull N0 = fg7.s1(wj1Var.o0).N0(-wj1Var.p0);
        if (N0 != null) {
            i = N0.stats_dc;
        } else {
            i = -1;
        }
        if (wj1Var.b1) {
            arrayList.add(fdc.g(wj1Var.s0));
            h6b h6bVar2 = wj1Var.l1;
            if (h6bVar2 != null && !h6bVar2.l) {
                arrayList.add(fdc.h(5, i, h6bVar2));
                arrayList.add(fdc.C(-1, null));
            }
            h6b h6bVar3 = wj1Var.m1;
            if (h6bVar3 != null && !h6bVar3.l) {
                arrayList.add(fdc.h(2, i, h6bVar3));
                arrayList.add(fdc.C(-2, null));
            }
        }
        if (wj1Var.c1 && (h6bVar = wj1Var.n1) != null && !h6bVar.l) {
            arrayList.add(fdc.h(2, i, h6bVar));
            arrayList.add(fdc.C(-3, null));
        }
        if (wj1Var.o1) {
            arrayList.add(fdc.b(ve6.M0(2131748131, null)));
            arrayList.add(fdc.w(wj1Var.p1));
            arrayList.add(fdc.w(wj1Var.q1));
            arrayList.add(fdc.w(wj1Var.r1));
            arrayList.add(fdc.C(-4, wj1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (wj1Var.b1) {
                arrayList.add(fdc.b(ve6.M0(2131748152, null)));
                arrayList.add(fdc.k(wj1Var.w0));
                arrayList.add(fdc.C(-5, wj1Var.t0));
                int f = fg7.s1(wj1Var.o0).l4.c2.f();
                String M02 = ve6.M0(2131748111, null);
                boolean z = false;
                if (wj1Var.r0 < f) {
                    i2 = f;
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    zn2 zn2Var = new zn2(0, new gc(i2, null, context, false));
                    zn2Var.s = gl.M(1.0f);
                    spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                fdc i3 = fdc.i(1, M02);
                if (wj1Var.r0 >= f && wj1Var.j1) {
                    z = true;
                }
                i3.M(z);
                arrayList.add(i3);
                arrayList.add(fdc.C(-8, ve6.M0(2131748110, null)));
            }
            if (wj1Var.c1) {
                arrayList.add(fdc.b(ve6.M0(2131748119, null)));
                arrayList.add(fdc.j(3, wj1Var.C0));
                arrayList.add(fdc.C(-6, wj1Var.v0));
            }
        }
        if (ae2.V(fg7.s1(wj1Var.o0).M0(Long.valueOf(-wj1Var.p0))) && fg7.s1(wj1Var.o0).l4.L2.f) {
            arrayList.add(xb.i(4, ctb.v0(ctb.lk, wj1Var.n0), ha2.a0(ve6.M0(2131752441, null)), ve6.M0(2131752442, null)));
            arrayList.add(fdc.C(-7, null));
        }
        if (wj1Var.a1.a()) {
            wj1Var.R0 = arrayList.size();
            arrayList.add(fdc.n(wj1Var.T0, -2));
            return;
        }
        arrayList.add(fdc.C(-10, null));
    }

    private final void g(Object obj, Object obj2) {
        ArrayList arrayList;
        String str;
        qj1 qj1Var = (qj1) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        oec oecVar = (oec) obj2;
        sj1 sj1Var = qj1Var.f;
        int i = qj1Var.d;
        int i2 = sj1.y;
        if (i == 0) {
            arrayList = sj1Var.r;
        } else {
            arrayList = sj1Var.n;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            int i4 = f4b.b;
            fdc L = fdc.L(f4b.class);
            L.H = (TL_stars.StarsTransaction) obj3;
            L.r = true;
            arrayList2.add(L);
        }
        if (i == 0) {
            str = sj1Var.s;
        } else {
            str = sj1Var.h;
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList2.add(fdc.q(arrayList2.size(), 7));
            arrayList2.add(fdc.q(arrayList2.size(), 7));
            arrayList2.add(fdc.q(arrayList2.size(), 7));
        }
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).y0((Canvas) obj, (khc) obj2);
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
