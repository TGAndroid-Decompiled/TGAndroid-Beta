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
public final class eh implements ls7, cj0, lfc, fe, OnFailureListener, fu6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public eh(int i, ns7 ns7Var, lj ljVar, mj mjVar, TextView textView) {
        this.a = i;
        this.b = ns7Var;
        this.c = ljVar;
        this.d = mjVar;
        this.e = textView;
    }

    @Override
    public final void b(gj0 gj0Var, List list) {
        hm.c3(new ru((bj6) this.b, (String) this.c, gj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        aib aibVar = (aib) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == aibVar.L) {
            aibVar.J = (byte) 1;
            aibVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                eu6 eu6Var = (eu6) obj;
                if (!hashSet.contains(eu6Var.a)) {
                    hashSet.add(eu6Var.a);
                    arrayList2.add(eu6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                aibVar.y = false;
                aibVar.w = false;
                aibVar.b();
                ebb ebbVar = aibVar.d;
                if (ebbVar != null) {
                    ebbVar.setVisibility(0);
                }
                aibVar.a0 = hm.L(10.0f);
                aibVar.x = arrayList;
                aibVar.b0 = 0;
                aibVar.c0 = Integer.valueOf(str2.length());
                ebb ebbVar2 = aibVar.d;
                if (ebbVar2 != null) {
                    ebbVar2.invalidate();
                }
                s30 s30Var = aibVar.f;
                if (s30Var != null) {
                    s30Var.f();
                    return;
                }
                return;
            }
            aibVar.x = null;
            aibVar.y = true;
            aibVar.f();
        }
    }

    @Override
    public final void e(ns7 ns7Var, int i) {
        ns7 ns7Var2 = (ns7) this.b;
        lj ljVar = (lj) this.c;
        mj mjVar = (mj) this.d;
        jk.g(null, null, 0L, this.a, 3, ns7Var2, ljVar, mjVar);
        jk.e((TextView) this.e, ns7Var2, ljVar, mjVar);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        xia xiaVar = (xia) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        wqb wqbVar = (wqb) this.e;
        View view = (View) obj;
        uza uzaVar = xiaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !xiaVar.P) {
            int i2 = 0;
            while (true) {
                if (i2 < uzaVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) uzaVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) uzaVar.d().get(i2);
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
            String q = fh3.q(ye7.t1(i3).c2(xiaVar.c));
            boolean h = uzaVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            bw5 I = bw5.I(eVar, view);
            I.X(new cw8(xiaVar));
            I.k(2131231833, nd6.M0(2131750165, null), new uv8(xiaVar, (byte) 2), h);
            I.k(2131232369, nd6.M0(2131750161, null), new ru(xiaVar, i3, q, tL_starGiftCollection, context, wqbVar, eVar), !TextUtils.isEmpty(q));
            I.k(2131232122, nd6.M0(2131750163, null), new lr8(xiaVar, tL_starGiftCollection, (byte) 18), h);
            I.k(2131232798, nd6.M0(2131750162, null), new uv8(xiaVar, (byte) 1), h);
            I.l(2131232114, new d85(xiaVar, i, tL_starGiftCollection, (byte) 28), nd6.M0(2131750164, null), h, true);
            xiaVar.J = I;
            I.a0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void onFailure(Exception exc) {
        h6b h6bVar = (h6b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        nc8 nc8Var = (nc8) this.d;
        i71 i71Var = (i71) this.e;
        h6bVar.y = false;
        fd4.g(exc, true);
        if ((exc instanceof oi7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && h6bVar.isAttachedToWindow()) {
            hm.d3(new yha(h6bVar, bitmap, i, nc8Var, (byte) 5), 2000L);
        } else {
            i71Var.a(new ArrayList());
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        ok okVar;
        xwa xwaVar = (xwa) this.b;
        Context context = (Context) this.c;
        wqb wqbVar = (wqb) this.d;
        kfc kfcVar = (kfc) this.e;
        vt0 vt0Var = xwaVar.k;
        pk pkVar = pk.b;
        if (vt0Var != null && xwaVar.t == pkVar) {
            ieVar.dismiss();
            xwaVar.k.run();
            return;
        }
        vwa vwaVar = (vwa) xwaVar.r.get(xwaVar.t);
        if (vwaVar != null) {
            ok okVar2 = vwaVar.c;
            e0b u = e0b.u(this.a, xwaVar.t);
            if (u.e) {
                okVar = ok.m(u.m());
            } else {
                okVar = null;
            }
            if (okVar != null && okVar2.b > okVar.b) {
                pk pkVar2 = xwaVar.t;
                if (pkVar2 == pk.a) {
                    new x1b(context, wqbVar, okVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (pkVar2 == pkVar) {
                    new skb(context, wqbVar, okVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            l11 l11Var = xwaVar.o;
            if (l11Var != null) {
                l11Var.a(false);
                xwaVar.o = null;
            }
            kfcVar.a(vwaVar, ieVar.g(i, true, true));
        }
    }

    public eh(bj6 bj6Var, String str, String str2, String str3, int i) {
        this.b = bj6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public eh(h6b h6bVar, Bitmap bitmap, int i, nc8 nc8Var, i71 i71Var) {
        this.b = h6bVar;
        this.c = bitmap;
        this.a = i;
        this.d = nc8Var;
        this.e = i71Var;
    }

    public eh(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
