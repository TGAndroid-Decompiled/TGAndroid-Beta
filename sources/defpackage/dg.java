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
public final class dg implements as7, ci0, afc, ed, OnFailureListener, lt6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dg(int i, cs7 cs7Var, ki kiVar, li liVar, TextView textView) {
        this.a = i;
        this.b = cs7Var;
        this.c = kiVar;
        this.d = liVar;
        this.e = textView;
    }

    @Override
    public final void b(gi0 gi0Var, List list) {
        gl.d3(new rt((ei6) this.b, (String) this.c, gi0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        qhb qhbVar = (qhb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == qhbVar.L) {
            qhbVar.J = (byte) 1;
            qhbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                kt6 kt6Var = (kt6) obj;
                if (!hashSet.contains(kt6Var.a)) {
                    hashSet.add(kt6Var.a);
                    arrayList2.add(kt6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                qhbVar.y = false;
                qhbVar.w = false;
                qhbVar.b();
                wab wabVar = qhbVar.d;
                if (wabVar != null) {
                    wabVar.setVisibility(0);
                }
                qhbVar.a0 = gl.M(10.0f);
                qhbVar.x = arrayList;
                qhbVar.b0 = 0;
                qhbVar.c0 = Integer.valueOf(str2.length());
                wab wabVar2 = qhbVar.d;
                if (wabVar2 != null) {
                    wabVar2.invalidate();
                }
                s20 s20Var = qhbVar.f;
                if (s20Var != null) {
                    s20Var.f();
                    return;
                }
                return;
            }
            qhbVar.x = null;
            qhbVar.y = true;
            qhbVar.f();
        }
    }

    @Override
    public final Object h(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        pia piaVar = (pia) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        kqb kqbVar = (kqb) this.e;
        View view = (View) obj;
        mza mzaVar = piaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !piaVar.P) {
            int i2 = 0;
            while (true) {
                if (i2 < mzaVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) mzaVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) mzaVar.d().get(i2);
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
            String q = fg3.q(ce7.s1(i3).b2(piaVar.c));
            boolean h = mzaVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            gv5 K = gv5.K(eVar, view);
            K.Z(new tv8(piaVar));
            K.l(2131231835, sc6.M0(2131750189, null), new lv8(piaVar, (byte) 2), h);
            K.l(2131232371, sc6.M0(2131750185, null), new rt(piaVar, i3, q, tL_starGiftCollection, context, kqbVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232124, sc6.M0(2131750187, null), new wp8(piaVar, tL_starGiftCollection, (byte) 20), h);
            K.l(2131232800, sc6.M0(2131750186, null), new lv8(piaVar, (byte) 1), h);
            K.m(2131232116, new i75(piaVar, i, tL_starGiftCollection, (byte) 28), sc6.M0(2131750188, null), h, true);
            piaVar.J = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void i(cs7 cs7Var, int i) {
        cs7 cs7Var2 = (cs7) this.b;
        ki kiVar = (ki) this.c;
        li liVar = (li) this.d;
        ij.g(null, null, 0L, this.a, 3, cs7Var2, kiVar, liVar);
        ij.e((TextView) this.e, cs7Var2, kiVar, liVar);
    }

    @Override
    public final void onFailure(Exception exc) {
        a6b a6bVar = (a6b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        ec8 ec8Var = (ec8) this.d;
        j61 j61Var = (j61) this.e;
        a6bVar.y = false;
        yc4.g(exc, true);
        if ((exc instanceof sh7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && a6bVar.isAttachedToWindow()) {
            gl.e3(new fia(a6bVar, bitmap, i, ec8Var, (byte) 4), 2000L);
        } else {
            j61Var.a(new ArrayList());
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        nj njVar;
        pwa pwaVar = (pwa) this.b;
        Context context = (Context) this.c;
        kqb kqbVar = (kqb) this.d;
        zec zecVar = (zec) this.e;
        us0 us0Var = pwaVar.k;
        oj ojVar = oj.b;
        if (us0Var != null && pwaVar.t == ojVar) {
            hdVar.dismiss();
            pwaVar.k.run();
            return;
        }
        nwa nwaVar = (nwa) pwaVar.r.get(pwaVar.t);
        if (nwaVar != null) {
            nj njVar2 = nwaVar.c;
            wza u = wza.u(this.a, pwaVar.t);
            if (u.e) {
                njVar = nj.m(u.m());
            } else {
                njVar = null;
            }
            if (njVar != null && njVar2.b > njVar.b) {
                oj ojVar2 = pwaVar.t;
                if (ojVar2 == oj.a) {
                    new r1b(context, kqbVar, njVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (ojVar2 == ojVar) {
                    new hkb(context, kqbVar, njVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            m01 m01Var = pwaVar.o;
            if (m01Var != null) {
                m01Var.a(false);
                pwaVar.o = null;
            }
            zecVar.a(nwaVar, hdVar.g(i, true, true));
        }
    }

    public dg(ei6 ei6Var, String str, String str2, String str3, int i) {
        this.b = ei6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public dg(a6b a6bVar, Bitmap bitmap, int i, ec8 ec8Var, j61 j61Var) {
        this.b = a6bVar;
        this.c = bitmap;
        this.a = i;
        this.d = ec8Var;
        this.e = j61Var;
    }

    public dg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
