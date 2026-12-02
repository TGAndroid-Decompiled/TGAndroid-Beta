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
public final class lg implements dv7, zi0, kic, md, OnFailureListener, ew6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lg(int i, fv7 fv7Var, si siVar, ti tiVar, TextView textView) {
        this.a = i;
        this.b = fv7Var;
        this.c = siVar;
        this.d = tiVar;
        this.e = textView;
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        wkb wkbVar = (wkb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == wkbVar.L) {
            wkbVar.J = (byte) 1;
            wkbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                dw6 dw6Var = (dw6) obj;
                if (!hashSet.contains(dw6Var.a)) {
                    hashSet.add(dw6Var.a);
                    arrayList2.add(dw6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                wkbVar.y = false;
                wkbVar.w = false;
                wkbVar.b();
                beb bebVar = wkbVar.d;
                if (bebVar != null) {
                    bebVar.setVisibility(0);
                }
                wkbVar.a0 = ol.M(10.0f);
                wkbVar.x = arrayList;
                wkbVar.b0 = 0;
                wkbVar.c0 = Integer.valueOf(str2.length());
                beb bebVar2 = wkbVar.d;
                if (bebVar2 != null) {
                    bebVar2.invalidate();
                }
                p30 p30Var = wkbVar.f;
                if (p30Var != null) {
                    p30Var.f();
                    return;
                }
                return;
            }
            wkbVar.x = null;
            wkbVar.y = true;
            wkbVar.f();
        }
    }

    @Override
    public final void e(fv7 fv7Var, int i) {
        fv7 fv7Var2 = (fv7) this.b;
        si siVar = (si) this.c;
        ti tiVar = (ti) this.d;
        qj.g(null, null, 0L, this.a, 3, fv7Var2, siVar, tiVar);
        qj.e((TextView) this.e, fv7Var2, siVar, tiVar);
    }

    @Override
    public final void f(ej0 ej0Var, List list) {
        ol.d3(new du((al6) this.b, (String) this.c, ej0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final Object g(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        rla rlaVar = (rla) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        stb stbVar = (stb) this.e;
        View view = (View) obj;
        s2b s2bVar = rlaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !rlaVar.P) {
            int i2 = 0;
            while (true) {
                if (i2 < s2bVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) s2bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) s2bVar.d().get(i2);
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
            String q = uh3.q(zg7.s1(i3).b2(rlaVar.c));
            boolean h = s2bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            cy5 K = cy5.K(eVar, view);
            K.Z(new xy8(rlaVar));
            K.l(2131231835, pf6.M0(2131750189, null), new py8(rlaVar, (byte) 2), h);
            K.l(2131232371, pf6.M0(2131750185, null), new du(rlaVar, i3, q, tL_starGiftCollection, context, stbVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232124, pf6.M0(2131750187, null), new ns8(rlaVar, tL_starGiftCollection, (byte) 22), h);
            K.l(2131232801, pf6.M0(2131750186, null), new py8(rlaVar, (byte) 1), h);
            K.m(2131232116, new ea5(rlaVar, i, tL_starGiftCollection, (byte) 29), pf6.M0(2131750188, null), h, true);
            rlaVar.J = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void n(pd pdVar, int i) {
        vj vjVar;
        vza vzaVar = (vza) this.b;
        Context context = (Context) this.c;
        stb stbVar = (stb) this.d;
        jic jicVar = (jic) this.e;
        st0 st0Var = vzaVar.k;
        wj wjVar = wj.b;
        if (st0Var != null && vzaVar.t == wjVar) {
            pdVar.dismiss();
            vzaVar.k.run();
            return;
        }
        tza tzaVar = (tza) vzaVar.r.get(vzaVar.t);
        if (tzaVar != null) {
            vj vjVar2 = tzaVar.c;
            c3b u = c3b.u(this.a, vzaVar.t);
            if (u.e) {
                vjVar = vj.m(u.m());
            } else {
                vjVar = null;
            }
            if (vjVar != null && vjVar2.b > vjVar.b) {
                wj wjVar2 = vzaVar.t;
                if (wjVar2 == wj.a) {
                    new v4b(context, stbVar, vjVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (wjVar2 == wjVar) {
                    new onb(context, stbVar, vjVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            j11 j11Var = vzaVar.o;
            if (j11Var != null) {
                j11Var.a(false);
                vzaVar.o = null;
            }
            jicVar.a(tzaVar, pdVar.g(i, true, true));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        f9b f9bVar = (f9b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        ff8 ff8Var = (ff8) this.d;
        g71 g71Var = (g71) this.e;
        f9bVar.y = false;
        ve4.g(exc, true);
        if ((exc instanceof qk7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && f9bVar.isAttachedToWindow()) {
            ol.e3(new tka(f9bVar, bitmap, i, ff8Var, (byte) 5), 2000L);
        } else {
            g71Var.a(new ArrayList());
        }
    }

    public lg(al6 al6Var, String str, String str2, String str3, int i) {
        this.b = al6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public lg(f9b f9bVar, Bitmap bitmap, int i, ff8 ff8Var, g71 g71Var) {
        this.b = f9bVar;
        this.c = bitmap;
        this.a = i;
        this.d = ff8Var;
        this.e = g71Var;
    }

    public lg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
