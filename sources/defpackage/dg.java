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
public final class dg implements nu7, mi0, phc, ed, OnFailureListener, kv6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dg(int i, pu7 pu7Var, ki kiVar, li liVar, TextView textView) {
        this.a = i;
        this.b = pu7Var;
        this.c = kiVar;
        this.d = liVar;
        this.e = textView;
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        dkb dkbVar = (dkb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == dkbVar.L) {
            dkbVar.J = (byte) 1;
            dkbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                jv6 jv6Var = (jv6) obj;
                if (!hashSet.contains(jv6Var.a)) {
                    hashSet.add(jv6Var.a);
                    arrayList2.add(jv6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                dkbVar.y = false;
                dkbVar.w = false;
                dkbVar.b();
                idb idbVar = dkbVar.d;
                if (idbVar != null) {
                    idbVar.setVisibility(0);
                }
                dkbVar.a0 = gl.M(10.0f);
                dkbVar.x = arrayList;
                dkbVar.b0 = 0;
                dkbVar.c0 = Integer.valueOf(str2.length());
                idb idbVar2 = dkbVar.d;
                if (idbVar2 != null) {
                    idbVar2.invalidate();
                }
                c30 c30Var = dkbVar.f;
                if (c30Var != null) {
                    c30Var.f();
                    return;
                }
                return;
            }
            dkbVar.x = null;
            dkbVar.y = true;
            dkbVar.f();
        }
    }

    @Override
    public final void e(pu7 pu7Var, int i) {
        pu7 pu7Var2 = (pu7) this.b;
        ki kiVar = (ki) this.c;
        li liVar = (li) this.d;
        ij.g(null, null, 0L, this.a, 3, pu7Var2, kiVar, liVar);
        ij.e((TextView) this.e, pu7Var2, kiVar, liVar);
    }

    @Override
    public final void f(ri0 ri0Var, List list) {
        gl.d3(new qt((fk6) this.b, (String) this.c, ri0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final Object g(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        cla claVar = (cla) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        atb atbVar = (atb) this.e;
        View view = (View) obj;
        z1b z1bVar = claVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !claVar.P) {
            int i2 = 0;
            while (true) {
                if (i2 < z1bVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) z1bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) z1bVar.d().get(i2);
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
            String q = bh3.q(fg7.s1(i3).b2(claVar.c));
            boolean h = z1bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            hx5 K = hx5.K(eVar, view);
            K.Z(new gy8(claVar));
            K.l(2131231835, ue6.M0(2131750189, null), new yx8(claVar, (byte) 2), h);
            K.l(2131232371, ue6.M0(2131750185, null), new qt(claVar, i3, q, tL_starGiftCollection, context, atbVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232124, ue6.M0(2131750187, null), new yr8(claVar, tL_starGiftCollection, (byte) 22), h);
            K.l(2131232801, ue6.M0(2131750186, null), new yx8(claVar, (byte) 1), h);
            K.m(2131232116, new j95(claVar, i, tL_starGiftCollection, (byte) 29), ue6.M0(2131750188, null), h, true);
            claVar.J = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void onFailure(Exception exc) {
        m8b m8bVar = (m8b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        pe8 pe8Var = (pe8) this.d;
        u61 u61Var = (u61) this.e;
        m8bVar.y = false;
        zd4.g(exc, true);
        if ((exc instanceof wj7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && m8bVar.isAttachedToWindow()) {
            gl.e3(new dka(m8bVar, bitmap, i, pe8Var, (byte) 5), 2000L);
        } else {
            u61Var.a(new ArrayList());
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        nj njVar;
        cza czaVar = (cza) this.b;
        Context context = (Context) this.c;
        atb atbVar = (atb) this.d;
        ohc ohcVar = (ohc) this.e;
        gt0 gt0Var = czaVar.k;
        oj ojVar = oj.b;
        if (gt0Var != null && czaVar.t == ojVar) {
            hdVar.dismiss();
            czaVar.k.run();
            return;
        }
        aza azaVar = (aza) czaVar.r.get(czaVar.t);
        if (azaVar != null) {
            nj njVar2 = azaVar.c;
            j2b u = j2b.u(this.a, czaVar.t);
            if (u.e) {
                njVar = nj.m(u.m());
            } else {
                njVar = null;
            }
            if (njVar != null && njVar2.b > njVar.b) {
                oj ojVar2 = czaVar.t;
                if (ojVar2 == oj.a) {
                    new c4b(context, atbVar, njVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (ojVar2 == ojVar) {
                    new vmb(context, atbVar, njVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            x01 x01Var = czaVar.o;
            if (x01Var != null) {
                x01Var.a(false);
                czaVar.o = null;
            }
            ohcVar.a(azaVar, hdVar.g(i, true, true));
        }
    }

    public dg(fk6 fk6Var, String str, String str2, String str3, int i) {
        this.b = fk6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public dg(m8b m8bVar, Bitmap bitmap, int i, pe8 pe8Var, u61 u61Var) {
        this.b = m8bVar;
        this.c = bitmap;
        this.a = i;
        this.d = pe8Var;
        this.e = u61Var;
    }

    public dg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
