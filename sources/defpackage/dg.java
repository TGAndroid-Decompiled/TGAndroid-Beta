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
public final class dg implements mu7, mi0, mhc, ed, OnFailureListener, lv6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dg(int i, ou7 ou7Var, ki kiVar, li liVar, TextView textView) {
        this.a = i;
        this.b = ou7Var;
        this.c = kiVar;
        this.d = liVar;
        this.e = textView;
    }

    @Override
    public final void b(ri0 ri0Var, List list) {
        gl.d3(new qt((gk6) this.b, (String) this.c, ri0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final void e(ou7 ou7Var, int i) {
        ou7 ou7Var2 = (ou7) this.b;
        ki kiVar = (ki) this.c;
        li liVar = (li) this.d;
        ij.g(null, null, 0L, this.a, 3, ou7Var2, kiVar, liVar);
        ij.e((TextView) this.e, ou7Var2, kiVar, liVar);
    }

    @Override
    public final void f(String str, ArrayList arrayList) {
        ckb ckbVar = (ckb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == ckbVar.L) {
            ckbVar.J = (byte) 1;
            ckbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                kv6 kv6Var = (kv6) obj;
                if (!hashSet.contains(kv6Var.a)) {
                    hashSet.add(kv6Var.a);
                    arrayList2.add(kv6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                ckbVar.y = false;
                ckbVar.w = false;
                ckbVar.b();
                hdb hdbVar = ckbVar.d;
                if (hdbVar != null) {
                    hdbVar.setVisibility(0);
                }
                ckbVar.a0 = gl.M(10.0f);
                ckbVar.x = arrayList;
                ckbVar.b0 = 0;
                ckbVar.c0 = Integer.valueOf(str2.length());
                hdb hdbVar2 = ckbVar.d;
                if (hdbVar2 != null) {
                    hdbVar2.invalidate();
                }
                c30 c30Var = ckbVar.f;
                if (c30Var != null) {
                    c30Var.f();
                    return;
                }
                return;
            }
            ckbVar.x = null;
            ckbVar.y = true;
            ckbVar.f();
        }
    }

    @Override
    public final Object g(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        bla blaVar = (bla) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        ysb ysbVar = (ysb) this.e;
        View view = (View) obj;
        x1b x1bVar = blaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !blaVar.P) {
            int i2 = 0;
            while (true) {
                if (i2 < x1bVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) x1bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) x1bVar.d().get(i2);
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
            String q = bh3.q(fg7.s1(i3).b2(blaVar.c));
            boolean h = x1bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            ix5 K = ix5.K(eVar, view);
            K.Z(new fy8(blaVar));
            K.l(2131231835, ve6.M0(2131750189, null), new xx8(blaVar, (byte) 2), h);
            K.l(2131232371, ve6.M0(2131750185, null), new qt(blaVar, i3, q, tL_starGiftCollection, context, ysbVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232124, ve6.M0(2131750187, null), new is8(blaVar, tL_starGiftCollection, (byte) 21), h);
            K.l(2131232800, ve6.M0(2131750186, null), new xx8(blaVar, (byte) 1), h);
            K.m(2131232116, new k95(blaVar, i, tL_starGiftCollection, (byte) 28), ve6.M0(2131750188, null), h, true);
            blaVar.J = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void onFailure(Exception exc) {
        l8b l8bVar = (l8b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        oe8 oe8Var = (oe8) this.d;
        u61 u61Var = (u61) this.e;
        l8bVar.y = false;
        ae4.g(exc, true);
        if ((exc instanceof wj7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && l8bVar.isAttachedToWindow()) {
            gl.e3(new qka(l8bVar, bitmap, i, oe8Var, (byte) 4), 2000L);
        } else {
            u61Var.a(new ArrayList());
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        nj njVar;
        bza bzaVar = (bza) this.b;
        Context context = (Context) this.c;
        ysb ysbVar = (ysb) this.d;
        lhc lhcVar = (lhc) this.e;
        gt0 gt0Var = bzaVar.k;
        oj ojVar = oj.b;
        if (gt0Var != null && bzaVar.t == ojVar) {
            hdVar.dismiss();
            bzaVar.k.run();
            return;
        }
        zya zyaVar = (zya) bzaVar.r.get(bzaVar.t);
        if (zyaVar != null) {
            nj njVar2 = zyaVar.c;
            i2b u = i2b.u(this.a, bzaVar.t);
            if (u.e) {
                njVar = nj.m(u.m());
            } else {
                njVar = null;
            }
            if (njVar != null && njVar2.b > njVar.b) {
                oj ojVar2 = bzaVar.t;
                if (ojVar2 == oj.a) {
                    new b4b(context, ysbVar, njVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (ojVar2 == ojVar) {
                    new umb(context, ysbVar, njVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            x01 x01Var = bzaVar.o;
            if (x01Var != null) {
                x01Var.a(false);
                bzaVar.o = null;
            }
            lhcVar.a(zyaVar, hdVar.g(i, true, true));
        }
    }

    public dg(gk6 gk6Var, String str, String str2, String str3, int i) {
        this.b = gk6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public dg(l8b l8bVar, Bitmap bitmap, int i, oe8 oe8Var, u61 u61Var) {
        this.b = l8bVar;
        this.c = bitmap;
        this.a = i;
        this.d = oe8Var;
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
