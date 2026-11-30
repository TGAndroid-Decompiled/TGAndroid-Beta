package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class eg implements it7, ci0, hgc, fd, OnFailureListener, nu6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public eg(int i, kt7 kt7Var, li liVar, mi miVar, TextView textView) {
        this.a = i;
        this.b = kt7Var;
        this.c = liVar;
        this.d = miVar;
        this.e = textView;
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        xib xibVar = (xib) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == xibVar.L) {
            xibVar.J = (byte) 1;
            xibVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mu6 mu6Var = (mu6) obj;
                if (!hashSet.contains(mu6Var.a)) {
                    hashSet.add(mu6Var.a);
                    arrayList2.add(mu6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                xibVar.y = false;
                xibVar.w = false;
                xibVar.b();
                ecb ecbVar = xibVar.d;
                if (ecbVar != null) {
                    ecbVar.setVisibility(0);
                }
                xibVar.a0 = hl.M(10.0f);
                xibVar.x = arrayList;
                xibVar.b0 = 0;
                xibVar.c0 = Integer.valueOf(str2.length());
                ecb ecbVar2 = xibVar.d;
                if (ecbVar2 != null) {
                    ecbVar2.invalidate();
                }
                s20 s20Var = xibVar.f;
                if (s20Var != null) {
                    s20Var.f();
                    return;
                }
                return;
            }
            xibVar.x = null;
            xibVar.y = true;
            xibVar.f();
        }
    }

    @Override
    public final void c(gi0 gi0Var, List list) {
        hl.d3(new rt((jj6) this.b, (String) this.c, gi0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final void e(kt7 kt7Var, int i) {
        kt7 kt7Var2 = (kt7) this.b;
        li liVar = (li) this.c;
        mi miVar = (mi) this.d;
        jj.g(null, null, 0L, this.a, 3, kt7Var2, liVar, miVar);
        jj.e((TextView) this.e, kt7Var2, liVar, miVar);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        wja wjaVar = (wja) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        trb trbVar = (trb) this.e;
        View view = (View) obj;
        t0b t0bVar = wjaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !wjaVar.P) {
            int i2 = 0;
            while (true) {
                if (i2 < t0bVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) t0bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) t0bVar.d().get(i2);
                        break;
                    }
                    i2++;
                } else {
                    i = -1;
                    tL_starGiftCollection = null;
                    break;
                }
            }
            int i3 = this.a;
            String q = ig3.q(ef7.s1(i3).b2(wjaVar.c));
            boolean h = t0bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            jw5 K = jw5.K(eVar, view);
            K.Z(new cx8(wjaVar));
            K.l(2131231835, xd6.M0(2131750189, null), new uw8(wjaVar, (byte) 2), h);
            K.l(2131232371, xd6.M0(2131750185, null), new rt(wjaVar, i3, q, tL_starGiftCollection, context, trbVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232124, xd6.M0(2131750187, null), new er8(wjaVar, tL_starGiftCollection, (byte) 21), h);
            K.l(2131232800, xd6.M0(2131750186, null), new uw8(wjaVar, (byte) 1), h);
            K.m(2131232116, new m85(wjaVar, i, tL_starGiftCollection, (byte) 28), xd6.M0(2131750188, null), h, true);
            wjaVar.J = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void onFailure(Exception exc) {
        g7b g7bVar = (g7b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        ld8 ld8Var = (ld8) this.d;
        j61 j61Var = (j61) this.e;
        g7bVar.y = false;
        ed4.g(exc, true);
        if ((exc instanceof vi7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && g7bVar.isAttachedToWindow()) {
            hl.e3(new lja(g7bVar, bitmap, i, ld8Var, (byte) 4), 2000L);
        } else {
            j61Var.a(new ArrayList());
        }
    }

    @Override
    public final void u(id idVar, int i) {
        oj ojVar;
        xxa xxaVar = (xxa) this.b;
        Context context = (Context) this.c;
        trb trbVar = (trb) this.d;
        ggc ggcVar = (ggc) this.e;
        us0 us0Var = xxaVar.k;
        pj pjVar = pj.b;
        if (us0Var != null && xxaVar.t == pjVar) {
            idVar.dismiss();
            xxaVar.k.run();
            return;
        }
        vxa vxaVar = (vxa) xxaVar.r.get(xxaVar.t);
        if (vxaVar != null) {
            oj ojVar2 = vxaVar.c;
            e1b u = e1b.u(this.a, xxaVar.t);
            if (u.e) {
                ojVar = oj.m(u.m());
            } else {
                ojVar = null;
            }
            if (ojVar != null && ojVar2.b > ojVar.b) {
                pj pjVar2 = xxaVar.t;
                if (pjVar2 == pj.a) {
                    new x2b(context, trbVar, ojVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (pjVar2 == pjVar) {
                    new plb(context, trbVar, ojVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            m01 m01Var = xxaVar.o;
            if (m01Var != null) {
                m01Var.a(false);
                xxaVar.o = null;
            }
            ggcVar.a(vxaVar, idVar.g(i, true, true));
        }
    }

    public eg(jj6 jj6Var, String str, String str2, String str3, int i) {
        this.b = jj6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public eg(g7b g7bVar, Bitmap bitmap, int i, ld8 ld8Var, j61 j61Var) {
        this.b = g7bVar;
        this.c = bitmap;
        this.a = i;
        this.d = ld8Var;
        this.e = j61Var;
    }

    public eg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
