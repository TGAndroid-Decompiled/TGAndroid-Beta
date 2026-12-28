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
public final class no implements so, bk0, re, ol7, nv2, nu5, v69, af9 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public no(int i, cu1 cu1Var, jr5 jr5Var, ou5 ou5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = cu1Var;
        this.b = jr5Var;
        this.e = ou5Var;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void a(fk0 fk0Var, List list) {
        nm.h3(new pg(fk0Var, (e) this.d, list, this.c, (thg) this.b, (hu8) this.e, (byte) 11));
    }

    @Override
    public final void accept(Object obj) {
        wq wqVar = (wq) this.d;
        ((e67) obj).O(wqVar.b, (a67) wqVar.c, (eh6) this.b, (rz6) this.e, this.c);
    }

    @Override
    public final void b(CharSequence charSequence) {
        uo uoVar = (uo) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = uoVar.j(this.c - ((int) Math.ceil(Math.min(uoVar.d, uoVar.j))), charSequence);
        ro roVar = new ro(uoVar, j, uoVar.d, arrayList.size());
        ro roVar2 = new ro(uoVar, j, uoVar.j, arrayList2.size());
        arrayList2.add(roVar);
        arrayList.add(roVar2);
        float f = uoVar.d;
        float f2 = roVar.f;
        uoVar.d = f + f2;
        uoVar.j += f2;
        uoVar.f(roVar);
        uoVar.g(roVar2);
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void e(fk0 fk0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        tub tubVar = (tub) this.d;
        d8f d8fVar = (d8f) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ix8 ix8Var = (ix8) it.next();
            fx8 a = ix8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ckc ckcVar = (ckc) obj;
                    String str = ckcVar.store_product;
                    if (str != null && str.equals(ix8Var.c)) {
                        ckcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(ckcVar.currency)) * (a.b / 1000000.0d));
                        ckcVar.currency = a.c;
                        break;
                    }
                }
            }
        }
        nm.h3(new fp0(tubVar, this.c, arrayList, d8fVar, (byte) 0));
    }

    @Override
    public final boolean f(int i, View view) {
        int i2;
        r4a r4aVar = (r4a) this.d;
        e eVar = (e) this.b;
        wie wieVar = (wie) this.e;
        ArrayList arrayList = r4aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (b6f.h(i3).p()) {
                if (!b6f.h(i3).p()) {
                    new lt8(eVar, 24, true).show();
                    return true;
                }
                p4a p4aVar = ((q4a) view).a;
                if (p4aVar != null) {
                    p4aVar.q();
                }
                o4a o4aVar = (o4a) arrayList.get(i);
                g16 K = g16.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(o4aVar.c)) {
                    i2 = 2131745443;
                } else {
                    i2 = 2131745431;
                }
                K.b(2131231914, ki6.M0(i2, null), new ua6(r4aVar, i3, o4aVar, wieVar, (byte) 26), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        int i;
        zm3 zm3Var = (zm3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = zm3Var.D3();
        int i2 = this.c;
        if (D3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            D3.n(arrayList2, i, null, null, new jk3(zm3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        zm3Var.H3(z2);
    }

    @Override
    public final void p(final p3c p3cVar, final p3c p3cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final cu1 cu1Var = (cu1) this.d;
        final jr5 jr5Var = (jr5) this.b;
        final ou5 ou5Var = (ou5) this.e;
        final int i = this.c;
        nm.h3(new Runnable() {
            @Override
            public final void run() {
                ?? tLMethod = new TLMethod();
                p3c p3cVar3 = p3c.this;
                if (p3cVar3 != null) {
                    tLMethod.file = p3cVar3;
                    tLMethod.flags |= 1;
                }
                p3c p3cVar4 = p3cVar2;
                if (p3cVar4 != null) {
                    tLMethod.video = p3cVar4;
                    int i2 = tLMethod.flags;
                    tLMethod.video_start_ts = d;
                    tLMethod.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    tLMethod.video_emoji_markup = videoSize2;
                    tLMethod.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new vv0(i3, photoSize2, photoSize, cu1Var, jr5Var, (byte) 9));
                ou5Var.i();
            }
        });
    }

    @Override
    public final void u(ze zeVar, int i) {
        TLMethod<?> tLMethod;
        byte b = this.a;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 2:
                eg1 eg1Var = (eg1) obj3;
                g1d g1dVar = (g1d) obj2;
                View view = (View) obj;
                boolean z = g1dVar.active;
                String str = g1dVar.username;
                boolean z2 = !z;
                mg1 mg1Var = eg1Var.a;
                long j = mg1Var.y;
                if (j == 0) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.username = str;
                    tLMethod2.active = z2;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.bot = gj7.w1(mg1.h0(mg1Var)).s1(j);
                    tLMethod3.username = str;
                    tLMethod3.active = z2;
                    tLMethod = tLMethod3;
                }
                mg1Var.getConnectionsManager().sendRequest(tLMethod, new cg1(eg1Var, str, this.c, z2, g1dVar, z));
                mg1Var.x.add(g1dVar.username);
                ((ig1) view).setLoading(true);
                return;
            case 3:
                t33 t33Var = (t33) obj3;
                v61 v61Var = (v61) obj2;
                d8e d8eVar = (d8e) obj;
                if (!v61Var.U) {
                    v61Var.setLoading(true);
                    d8eVar.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(d8eVar, new r33(t33Var, v61Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                uqa uqaVar = (uqa) obj3;
                xa7 xa7Var = (xa7) obj;
                ze[] zeVarArr = {new ze(3, (wie) obj2, uqaVar.getContext())};
                cxd cxdVar = new cxd();
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                ojc ojcVar = new ojc();
                tL_inputMediaPoll.poll = ojcVar;
                ojc ojcVar2 = ((TLRPC.TL_messageMediaPoll) xa7Var.k.media).poll;
                ojcVar.id = ojcVar2.id;
                ojcVar.question = ojcVar2.question;
                ojcVar.answers = ojcVar2.answers;
                ojcVar.closed = true;
                cxdVar.media = tL_inputMediaPoll;
                int i3 = this.c;
                cxdVar.peer = gj7.w1(i3).n1(uqaVar.c1);
                cxdVar.id = xa7Var.j1();
                nm.i3(new joa(zeVarArr, i3, ConnectionsManager.getInstance(i3).sendRequest(cxdVar, new vi(uqaVar, zeVarArr, i3, cxdVar, (byte) 9)), (byte) 1), 500L);
                return;
            case 6:
                ((PasskeysActivity) obj3).k0((uhc) obj2, (String) obj, i2);
                return;
        }
    }

    public no(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public no(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public no(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public no(ArrayList arrayList, tub tubVar, int i, d8f d8fVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = tubVar;
        this.c = i;
        this.e = d8fVar;
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void V(boolean z, boolean z2) {
    }
}
