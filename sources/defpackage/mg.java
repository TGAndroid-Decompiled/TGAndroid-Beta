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
public final class mg implements dv7, aj0, kic, nd, OnFailureListener, fw6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mg(int i, fv7 fv7Var, ti tiVar, ui uiVar, TextView textView) {
        this.a = i;
        this.b = fv7Var;
        this.c = tiVar;
        this.d = uiVar;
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
                ew6 ew6Var = (ew6) obj;
                if (!hashSet.contains(ew6Var.a)) {
                    hashSet.add(ew6Var.a);
                    arrayList2.add(ew6Var);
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
                wkbVar.a0 = pl.M(10.0f);
                wkbVar.x = arrayList;
                wkbVar.b0 = 0;
                wkbVar.c0 = Integer.valueOf(str2.length());
                beb bebVar2 = wkbVar.d;
                if (bebVar2 != null) {
                    bebVar2.invalidate();
                }
                q30 q30Var = wkbVar.f;
                if (q30Var != null) {
                    q30Var.f();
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
        ti tiVar = (ti) this.c;
        ui uiVar = (ui) this.d;
        rj.g(null, null, 0L, this.a, 3, fv7Var2, tiVar, uiVar);
        rj.e((TextView) this.e, fv7Var2, tiVar, uiVar);
    }

    @Override
    public final void f(fj0 fj0Var, List list) {
        pl.e3(new eu((bl6) this.b, (String) this.c, fj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final Object g(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        sla slaVar = (sla) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        stb stbVar = (stb) this.e;
        View view = (View) obj;
        s2b s2bVar = slaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !slaVar.P) {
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
            String q = vh3.q(ah7.s1(i3).b2(slaVar.c));
            boolean h = s2bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            dy5 K = dy5.K(eVar, view);
            K.Z(new yy8(slaVar));
            K.l(2131231835, qf6.M0(2131750189, null), new qy8(slaVar, (byte) 2), h);
            K.l(2131232371, qf6.M0(2131750185, null), new eu(slaVar, i3, q, tL_starGiftCollection, context, stbVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232124, qf6.M0(2131750187, null), new ns8(slaVar, tL_starGiftCollection, (byte) 22), h);
            K.l(2131232801, qf6.M0(2131750186, null), new qy8(slaVar, (byte) 1), h);
            K.m(2131232116, new fa5(slaVar, i, tL_starGiftCollection, (byte) 29), qf6.M0(2131750188, null), h, true);
            slaVar.J = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void n(qd qdVar, int i) {
        wj wjVar;
        vza vzaVar = (vza) this.b;
        Context context = (Context) this.c;
        stb stbVar = (stb) this.d;
        jic jicVar = (jic) this.e;
        tt0 tt0Var = vzaVar.k;
        xj xjVar = xj.b;
        if (tt0Var != null && vzaVar.t == xjVar) {
            qdVar.dismiss();
            vzaVar.k.run();
            return;
        }
        tza tzaVar = (tza) vzaVar.r.get(vzaVar.t);
        if (tzaVar != null) {
            wj wjVar2 = tzaVar.c;
            c3b u = c3b.u(this.a, vzaVar.t);
            if (u.e) {
                wjVar = wj.m(u.m());
            } else {
                wjVar = null;
            }
            if (wjVar != null && wjVar2.b > wjVar.b) {
                xj xjVar2 = vzaVar.t;
                if (xjVar2 == xj.a) {
                    new v4b(context, stbVar, wjVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (xjVar2 == xjVar) {
                    new onb(context, stbVar, wjVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            k11 k11Var = vzaVar.o;
            if (k11Var != null) {
                k11Var.a(false);
                vzaVar.o = null;
            }
            jicVar.a(tzaVar, qdVar.g(i, true, true));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        f9b f9bVar = (f9b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        ff8 ff8Var = (ff8) this.d;
        h71 h71Var = (h71) this.e;
        f9bVar.y = false;
        ve4.g(exc, true);
        if ((exc instanceof qk7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && f9bVar.isAttachedToWindow()) {
            pl.f3(new tka(f9bVar, bitmap, i, ff8Var, (byte) 5), 2000L);
        } else {
            h71Var.a(new ArrayList());
        }
    }

    public mg(bl6 bl6Var, String str, String str2, String str3, int i) {
        this.b = bl6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public mg(f9b f9bVar, Bitmap bitmap, int i, ff8 ff8Var, h71 h71Var) {
        this.b = f9bVar;
        this.c = bitmap;
        this.a = i;
        this.d = ff8Var;
        this.e = h71Var;
    }

    public mg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
