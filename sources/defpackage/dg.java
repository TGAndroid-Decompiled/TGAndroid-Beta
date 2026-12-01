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
public final class dg implements ju7, mi0, jhc, ed, OnFailureListener, kv6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dg(int i, lu7 lu7Var, ki kiVar, li liVar, TextView textView) {
        this.a = i;
        this.b = lu7Var;
        this.c = kiVar;
        this.d = liVar;
        this.e = textView;
    }

    @Override
    public final void b(ri0 ri0Var, List list) {
        gl.d3(new qt((fk6) this.b, (String) this.c, ri0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final void e(lu7 lu7Var, int i) {
        lu7 lu7Var2 = (lu7) this.b;
        ki kiVar = (ki) this.c;
        li liVar = (li) this.d;
        ij.g(null, null, 0L, this.a, 3, lu7Var2, kiVar, liVar);
        ij.e((TextView) this.e, lu7Var2, kiVar, liVar);
    }

    @Override
    public final void f(String str, ArrayList arrayList) {
        zjb zjbVar = (zjb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == zjbVar.L) {
            zjbVar.J = (byte) 1;
            zjbVar.K = str2;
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
                zjbVar.y = false;
                zjbVar.w = false;
                zjbVar.b();
                edb edbVar = zjbVar.d;
                if (edbVar != null) {
                    edbVar.setVisibility(0);
                }
                zjbVar.a0 = gl.M(10.0f);
                zjbVar.x = arrayList;
                zjbVar.b0 = 0;
                zjbVar.c0 = Integer.valueOf(str2.length());
                edb edbVar2 = zjbVar.d;
                if (edbVar2 != null) {
                    edbVar2.invalidate();
                }
                c30 c30Var = zjbVar.f;
                if (c30Var != null) {
                    c30Var.f();
                    return;
                }
                return;
            }
            zjbVar.x = null;
            zjbVar.y = true;
            zjbVar.f();
        }
    }

    @Override
    public final Object g(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        yka ykaVar = (yka) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        vsb vsbVar = (vsb) this.e;
        View view = (View) obj;
        u1b u1bVar = ykaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !ykaVar.P) {
            int i2 = 0;
            while (true) {
                if (i2 < u1bVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) u1bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) u1bVar.d().get(i2);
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
            String q = bh3.q(fg7.s1(i3).b2(ykaVar.c));
            boolean h = u1bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            hx5 K = hx5.K(eVar, view);
            K.Z(new cy8(ykaVar));
            K.l(2131231835, ue6.M0(2131750189, null), new ux8(ykaVar, (byte) 2), h);
            K.l(2131232371, ue6.M0(2131750185, null), new qt(ykaVar, i3, q, tL_starGiftCollection, context, vsbVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232124, ue6.M0(2131750187, null), new fs8(ykaVar, tL_starGiftCollection, (byte) 21), h);
            K.l(2131232800, ue6.M0(2131750186, null), new ux8(ykaVar, (byte) 1), h);
            K.m(2131232116, new j95(ykaVar, i, tL_starGiftCollection, (byte) 28), ue6.M0(2131750188, null), h, true);
            ykaVar.J = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void onFailure(Exception exc) {
        i8b i8bVar = (i8b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        le8 le8Var = (le8) this.d;
        u61 u61Var = (u61) this.e;
        i8bVar.y = false;
        zd4.g(exc, true);
        if ((exc instanceof vj7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && i8bVar.isAttachedToWindow()) {
            gl.e3(new nka(i8bVar, bitmap, i, le8Var, (byte) 4), 2000L);
        } else {
            u61Var.a(new ArrayList());
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        nj njVar;
        yya yyaVar = (yya) this.b;
        Context context = (Context) this.c;
        vsb vsbVar = (vsb) this.d;
        ihc ihcVar = (ihc) this.e;
        gt0 gt0Var = yyaVar.k;
        oj ojVar = oj.b;
        if (gt0Var != null && yyaVar.t == ojVar) {
            hdVar.dismiss();
            yyaVar.k.run();
            return;
        }
        wya wyaVar = (wya) yyaVar.r.get(yyaVar.t);
        if (wyaVar != null) {
            nj njVar2 = wyaVar.c;
            f2b u = f2b.u(this.a, yyaVar.t);
            if (u.e) {
                njVar = nj.m(u.m());
            } else {
                njVar = null;
            }
            if (njVar != null && njVar2.b > njVar.b) {
                oj ojVar2 = yyaVar.t;
                if (ojVar2 == oj.a) {
                    new y3b(context, vsbVar, njVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (ojVar2 == ojVar) {
                    new rmb(context, vsbVar, njVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            x01 x01Var = yyaVar.o;
            if (x01Var != null) {
                x01Var.a(false);
                yyaVar.o = null;
            }
            ihcVar.a(wyaVar, hdVar.g(i, true, true));
        }
    }

    public dg(fk6 fk6Var, String str, String str2, String str3, int i) {
        this.b = fk6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public dg(i8b i8bVar, Bitmap bitmap, int i, le8 le8Var, u61 u61Var) {
        this.b = i8bVar;
        this.c = bitmap;
        this.a = i;
        this.d = le8Var;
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
