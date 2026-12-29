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
public final class no implements so, bk0, re, tm7, ov2, pu5, o89, sg9 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public no(int i, du1 du1Var, lr5 lr5Var, qu5 qu5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = du1Var;
        this.b = lr5Var;
        this.e = qu5Var;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void a(fk0 fk0Var, List list) {
        nm.h3(new pg(fk0Var, (e) this.d, list, this.c, (nlg) this.b, (aw8) this.e, (byte) 11));
    }

    @Override
    public final void accept(Object obj) {
        wq wqVar = (wq) this.d;
        ((l77) obj).O(wqVar.b, (h77) wqVar.c, (ih6) this.b, (y07) this.e, this.c);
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
        bxb bxbVar = (bxb) this.d;
        ubf ubfVar = (ubf) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zy8 zy8Var = (zy8) it.next();
            wy8 a = zy8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    umc umcVar = (umc) obj;
                    String str = umcVar.store_product;
                    if (str != null && str.equals(zy8Var.c)) {
                        umcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(umcVar.currency)) * (a.b / 1000000.0d));
                        umcVar.currency = a.c;
                        break;
                    }
                }
            }
        }
        nm.h3(new fp0(bxbVar, this.c, arrayList, ubfVar, (byte) 0));
    }

    @Override
    public final boolean f(int i, View view) {
        int i2;
        m6a m6aVar = (m6a) this.d;
        e eVar = (e) this.b;
        ule uleVar = (ule) this.e;
        ArrayList arrayList = m6aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (t9f.h(i3).p()) {
                if (!t9f.h(i3).p()) {
                    new dv8(eVar, 24, true).show();
                    return true;
                }
                k6a k6aVar = ((l6a) view).a;
                if (k6aVar != null) {
                    k6aVar.q();
                }
                j6a j6aVar = (j6a) arrayList.get(i);
                h16 K = h16.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(j6aVar.c)) {
                    i2 = 2131745410;
                } else {
                    i2 = 2131745398;
                }
                K.b(2131231914, fj6.M0(i2, null), new ya6(m6aVar, i3, j6aVar, uleVar, (byte) 27), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final gn8 getCloseIntoObject() {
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
        an3 an3Var = (an3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = an3Var.D3();
        int i2 = this.c;
        if (D3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            D3.n(arrayList2, i, null, null, new kk3(an3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        an3Var.H3(z2);
    }

    @Override
    public final void p(final g6c g6cVar, final g6c g6cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final du1 du1Var = (du1) this.d;
        final lr5 lr5Var = (lr5) this.b;
        final qu5 qu5Var = (qu5) this.e;
        final int i = this.c;
        nm.h3(new Runnable() {
            @Override
            public final void run() {
                ?? tLMethod = new TLMethod();
                g6c g6cVar3 = g6c.this;
                if (g6cVar3 != null) {
                    tLMethod.file = g6cVar3;
                    tLMethod.flags |= 1;
                }
                g6c g6cVar4 = g6cVar2;
                if (g6cVar4 != null) {
                    tLMethod.video = g6cVar4;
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
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new vv0(i3, photoSize2, photoSize, du1Var, lr5Var, (byte) 9));
                qu5Var.i();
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
                fg1 fg1Var = (fg1) obj3;
                a4d a4dVar = (a4d) obj2;
                View view = (View) obj;
                boolean z = a4dVar.active;
                String str = a4dVar.username;
                boolean z2 = !z;
                ng1 ng1Var = fg1Var.a;
                long j = ng1Var.y;
                if (j == 0) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.username = str;
                    tLMethod2.active = z2;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.bot = mk7.w1(ng1.h0(ng1Var)).s1(j);
                    tLMethod3.username = str;
                    tLMethod3.active = z2;
                    tLMethod = tLMethod3;
                }
                ng1Var.getConnectionsManager().sendRequest(tLMethod, new dg1(fg1Var, str, this.c, z2, a4dVar, z));
                ng1Var.x.add(a4dVar.username);
                ((jg1) view).setLoading(true);
                return;
            case 3:
                u33 u33Var = (u33) obj3;
                w61 w61Var = (w61) obj2;
                abe abeVar = (abe) obj;
                if (!w61Var.U) {
                    w61Var.setLoading(true);
                    abeVar.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(abeVar, new s33(u33Var, w61Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                nsa nsaVar = (nsa) obj3;
                dc7 dc7Var = (dc7) obj;
                ze[] zeVarArr = {new ze(3, (ule) obj2, nsaVar.getContext())};
                xzd xzdVar = new xzd();
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                gmc gmcVar = new gmc();
                tL_inputMediaPoll.poll = gmcVar;
                gmc gmcVar2 = ((TLRPC.TL_messageMediaPoll) dc7Var.k.media).poll;
                gmcVar.id = gmcVar2.id;
                gmcVar.question = gmcVar2.question;
                gmcVar.answers = gmcVar2.answers;
                gmcVar.closed = true;
                xzdVar.media = tL_inputMediaPoll;
                int i3 = this.c;
                xzdVar.peer = mk7.w1(i3).n1(nsaVar.c1);
                xzdVar.id = dc7Var.j1();
                nm.i3(new cqa(zeVarArr, i3, ConnectionsManager.getInstance(i3).sendRequest(xzdVar, new vi(nsaVar, zeVarArr, i3, xzdVar, (byte) 9)), (byte) 1), 500L);
                return;
            case 6:
                ((PasskeysActivity) obj3).k0((mkc) obj2, (String) obj, i2);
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

    public no(ArrayList arrayList, bxb bxbVar, int i, ubf ubfVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = bxbVar;
        this.c = i;
        this.e = ubfVar;
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void W(boolean z, boolean z2) {
    }
}
