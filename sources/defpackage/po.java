package defpackage;

import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PasskeysActivity;
public final class po implements uo, vj0, te, ni7, zt2, gr5, f39, hb9 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public po(int i, ft1 ft1Var, fo5 fo5Var, hr5 hr5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = ft1Var;
        this.b = fo5Var;
        this.e = hr5Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void D(final k1c k1cVar, final k1c k1cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final dbd dbdVar) {
        final ft1 ft1Var = (ft1) this.d;
        final fo5 fo5Var = (fo5) this.b;
        final hr5 hr5Var = (hr5) this.e;
        final int i = this.c;
        pm.h3(new Runnable() {
            @Override
            public final void run() {
                ?? tLMethod = new TLMethod();
                k1c k1cVar3 = k1c.this;
                if (k1cVar3 != null) {
                    tLMethod.file = k1cVar3;
                    tLMethod.flags |= 1;
                }
                k1c k1cVar4 = k1cVar2;
                if (k1cVar4 != null) {
                    tLMethod.video = k1cVar4;
                    int i2 = tLMethod.flags;
                    tLMethod.video_start_ts = d;
                    tLMethod.flags = i2 | 6;
                }
                dbd dbdVar2 = dbdVar;
                if (dbdVar2 != null) {
                    tLMethod.video_emoji_markup = dbdVar2;
                    tLMethod.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new kv0(i3, photoSize2, photoSize, ft1Var, fo5Var, (byte) 9));
                hr5Var.i();
            }
        });
    }

    @Override
    public final void a(zj0 zj0Var, List list) {
        pm.h3(new rg(zj0Var, (e) this.d, list, this.c, (ctg) this.b, (br8) this.e, (byte) 11));
    }

    @Override
    public final void accept(Object obj) {
        yq yqVar = (yq) this.d;
        ((o37) obj).O(yqVar.b, (k37) yqVar.c, (ud6) this.b, (ax6) this.e, this.c);
    }

    @Override
    public final void b(CharSequence charSequence) {
        wo woVar = (wo) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = woVar.j(this.c - ((int) Math.ceil(Math.min(woVar.d, woVar.j))), charSequence);
        to toVar = new to(woVar, j, woVar.d, arrayList.size());
        to toVar2 = new to(woVar, j, woVar.j, arrayList2.size());
        arrayList2.add(toVar);
        arrayList.add(toVar2);
        float f = woVar.d;
        float f2 = toVar.f;
        woVar.d = f + f2;
        woVar.j += f2;
        woVar.f(toVar);
        woVar.g(toVar2);
    }

    @Override
    public final void d(zj0 zj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        iqb iqbVar = (iqb) this.d;
        yjf yjfVar = (yjf) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zt8 zt8Var = (zt8) it.next();
            wt8 a = zt8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qpc qpcVar = (qpc) obj;
                    String str = qpcVar.store_product;
                    if (str != null && str.equals(zt8Var.c)) {
                        qpcVar.amount = (long) (Math.pow(10.0d, wj0.h().g(qpcVar.currency)) * (a.b / 1000000.0d));
                        qpcVar.currency = a.c;
                        break;
                    }
                }
            }
        }
        pm.h3(new yo0(iqbVar, this.c, arrayList, yjfVar, (byte) 0));
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final boolean f(int i, View view) {
        int i2;
        n0a n0aVar = (n0a) this.d;
        e eVar = (e) this.b;
        wue wueVar = (wue) this.e;
        ArrayList arrayList = n0aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (zhf.h(i3).p()) {
                if (!zhf.h(i3).p()) {
                    new gq8(eVar, 24, true).show();
                    return true;
                }
                l0a l0aVar = ((m0a) view).a;
                if (l0aVar != null) {
                    l0aVar.q();
                }
                k0a k0aVar = (k0a) arrayList.get(i);
                wx5 K = wx5.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(k0aVar.c)) {
                    i2 = 2131745410;
                } else {
                    i2 = 2131745398;
                }
                K.b(2131231914, rf6.M0(i2, null), new l76(n0aVar, i3, k0aVar, wueVar, (byte) 27), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void q(bf bfVar, int i) {
        TLMethod<?> tLMethod;
        byte b = this.a;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 2:
                qf1 qf1Var = (qf1) obj3;
                sad sadVar = (sad) obj2;
                View view = (View) obj;
                boolean z = sadVar.active;
                String str = sadVar.username;
                boolean z2 = !z;
                yf1 yf1Var = (yf1) qf1Var.b;
                long j = yf1Var.y;
                if (j == 0) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.username = str;
                    tLMethod2.active = z2;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.bot = gg7.w1(yf1.e0(yf1Var)).s1(j);
                    tLMethod3.username = str;
                    tLMethod3.active = z2;
                    tLMethod = tLMethod3;
                }
                yf1Var.getConnectionsManager().sendRequest(tLMethod, new of1(qf1Var, str, this.c, z2, sadVar, z));
                yf1Var.x.add(sadVar.username);
                ((uf1) view).setLoading(true);
                return;
            case 3:
                g23 g23Var = (g23) obj3;
                k61 k61Var = (k61) obj2;
                bke bkeVar = (bke) obj;
                if (!k61Var.U) {
                    k61Var.setLoading(true);
                    bkeVar.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(bkeVar, new e23(g23Var, k61Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                tla tlaVar = (tla) obj3;
                z77 z77Var = (z77) obj;
                bf[] bfVarArr = {new bf(3, (wue) obj2, tlaVar.getContext())};
                y8e y8eVar = new y8e();
                i3c i3cVar = new i3c();
                soc socVar = new soc();
                i3cVar.poll = socVar;
                soc socVar2 = ((hgc) z77Var.k.media).poll;
                socVar.id = socVar2.id;
                socVar.question = socVar2.question;
                socVar.answers = socVar2.answers;
                socVar.closed = true;
                y8eVar.media = i3cVar;
                int i3 = this.c;
                y8eVar.peer = gg7.w1(i3).n1(tlaVar.c1);
                y8eVar.id = z77Var.j1();
                pm.i3(new qja(bfVarArr, i3, ConnectionsManager.getInstance(i3).sendRequest(y8eVar, new xi(tlaVar, bfVarArr, i3, y8eVar, (byte) 9)), (byte) 1), 500L);
                return;
            case 6:
                ((PasskeysActivity) obj3).j0((tmc) obj2, (String) obj, i2);
                return;
        }
    }

    @Override
    public final void s(boolean z) {
        boolean z2;
        int i;
        jl3 jl3Var = (jl3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = jl3Var.D3();
        int i2 = this.c;
        if (D3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            D3.n(arrayList2, i, null, null, new ti3(jl3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        jl3Var.H3(z2);
    }

    public po(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public po(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public po(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public po(ArrayList arrayList, iqb iqbVar, int i, yjf yjfVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = iqbVar;
        this.c = i;
        this.e = yjfVar;
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void M(float f) {
    }

    @Override
    public final void V(boolean z, boolean z2) {
    }
}
