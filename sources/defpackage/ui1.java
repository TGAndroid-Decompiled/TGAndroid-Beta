package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ui1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final k1c c;
    public final k1c d;
    public final dbd e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final gr5 r;

    public ui1(e eVar, k1c k1cVar, k1c k1cVar2, dbd dbdVar, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (gr5) eVar;
        this.c = k1cVar;
        this.d = k1cVar2;
        this.e = dbdVar;
        this.n = str;
        this.h = d;
        this.b = photoSize;
        this.f = photoSize2;
    }

    @Override
    public final void run() {
        long j;
        byte b = this.a;
        double d = this.h;
        String str = this.n;
        dbd dbdVar = this.e;
        k1c k1cVar = this.d;
        k1c k1cVar2 = this.c;
        TLRPC.PhotoSize photoSize = this.f;
        TLRPC.PhotoSize photoSize2 = this.b;
        gr5 gr5Var = this.r;
        switch (b) {
            case 0:
                ej1 ej1Var = (ej1) gr5Var;
                if (k1cVar2 == null && k1cVar == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    ej1Var.y = fileLocation;
                    ej1Var.H = photoSize.location;
                    ej1Var.e.n(tq5.e(fileLocation), "50_50", ej1Var.s, null);
                    ej1Var.p0(true, false);
                    return;
                }
                ej1Var.p0 = k1cVar2;
                ej1Var.q0 = k1cVar;
                ej1Var.r0 = dbdVar;
                ej1Var.s0 = str;
                ej1Var.t0 = d;
                if (ej1Var.u0) {
                    bf bfVar = ej1Var.y0;
                    if (bfVar != null) {
                        try {
                            bfVar.dismiss();
                            ej1Var.y0 = null;
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                    ej1Var.s0(false);
                    ej1Var.v0 = false;
                    ej1Var.o0();
                }
                ej1Var.p0(false, true);
                ej1Var.h.setImageDrawable(null);
                return;
            case 1:
                u92 u92Var = (u92) gr5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                u92Var.z0 = fileLocation2;
                k1c k1cVar3 = this.c;
                k1c k1cVar4 = this.d;
                dbd dbdVar2 = this.e;
                if (k1cVar3 == null && k1cVar4 == null && dbdVar2 == null) {
                    jd0 jd0Var = u92Var.e;
                    tq5 e2 = tq5.e(fileLocation2);
                    nd0 nd0Var = u92Var.r;
                    Object obj = u92Var.H0;
                    if (obj == null) {
                        obj = u92Var.B0;
                    }
                    jd0Var.n(e2, "50_50", nd0Var, obj);
                    u92Var.g0.o(2131232062, rf6.M0(2131752137, "ChatSetNewPhoto"), true);
                    if (u92Var.W0 == null) {
                        u92Var.W0 = new a79(2131623965, pm.M(50.0f), pm.M(50.0f), false, null);
                    }
                    u92Var.g0.e.setTranslationX(-pm.M(8.0f));
                    u92Var.g0.e.setAnimation(u92Var.W0);
                    u92Var.z0(true, false);
                    return;
                }
                int i = (u92Var.G0 > 0L ? 1 : (u92Var.G0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    s8d s8dVar = u92Var.H0;
                    if (s8dVar != null) {
                        s8dVar.photo = new TLObject();
                        q9d q9dVar = u92Var.H0.photo;
                        if (k1cVar3 != null) {
                            j = k1cVar3.id;
                        } else if (k1cVar4 != null) {
                            j = k1cVar4.id;
                        } else {
                            j = 0;
                        }
                        q9dVar.photo_id = j;
                        q9dVar.photo_big = photoSize.location;
                        q9dVar.photo_small = photoSize2.location;
                        u92Var.getMessagesController().n4(u92Var.H0, true, false);
                    }
                    ?? tLMethod = new TLMethod();
                    if (k1cVar3 != null) {
                        tLMethod.file = k1cVar3;
                        tLMethod.flags |= 1;
                    }
                    if (k1cVar4 != null) {
                        tLMethod.video = k1cVar4;
                        int i2 = tLMethod.flags;
                        tLMethod.video_start_ts = d2;
                        tLMethod.flags = i2 | 6;
                    }
                    if (dbdVar2 != null) {
                        tLMethod.video_emoji_markup = dbdVar2;
                        tLMethod.flags |= 16;
                    }
                    tLMethod.bot = u92Var.getMessagesController().u1(u92Var.H0);
                    tLMethod.flags |= 32;
                    u92Var.getConnectionsManager().sendRequest(tLMethod, new l92(u92Var, (byte) 1));
                } else {
                    u92Var.getMessagesController().z(u92Var.A0, null, k1cVar3, k1cVar4, dbdVar2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (u92Var.R0) {
                    try {
                        bf bfVar2 = u92Var.b;
                        if (bfVar2 != null && bfVar2.isShowing()) {
                            u92Var.b.dismiss();
                            u92Var.b = null;
                        }
                    } catch (Exception e3) {
                        qe4.g(e3, true);
                    }
                    u92Var.S0 = false;
                    u92Var.a.performClick();
                }
                u92Var.z0(false, true);
                return;
            case 2:
                go2 go2Var = (go2) gr5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                go2Var.K = fileLocation3;
                k1c k1cVar5 = this.c;
                k1c k1cVar6 = this.d;
                dbd dbdVar3 = this.e;
                if (k1cVar5 == null && k1cVar6 == null && dbdVar3 == null) {
                    go2Var.x.n(tq5.e(fileLocation3), "50_50", go2Var.I, go2Var.M);
                    go2Var.m0(true, false);
                } else {
                    go2Var.getMessagesController().z(go2Var.c, null, k1cVar5, k1cVar6, dbdVar3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    go2Var.m0(false, true);
                }
                go2Var.e.j3.O(true);
                return;
            case 3:
                cd5 cd5Var = (cd5) gr5Var;
                long j2 = cd5Var.e;
                rd5 rd5Var = cd5Var.f;
                l5 l5Var = rd5Var.m1;
                k1c k1cVar7 = this.c;
                k1c k1cVar8 = this.d;
                dbd dbdVar4 = this.e;
                if (k1cVar7 == null && k1cVar8 == null && dbdVar4 == null) {
                    cd5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    cd5Var.b = fileLocation4;
                    tq5 e4 = tq5.e(fileLocation4);
                    cd5Var.d = e4;
                    rd5Var.k1.A(e4, tq5.e(cd5Var.c));
                    pm.a4(rd5Var.I1);
                    return;
                }
                int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                double d3 = this.h;
                String str2 = this.n;
                if (i3 > 0) {
                    ?? tLMethod2 = new TLMethod();
                    if (k1cVar7 != null) {
                        tLMethod2.file = k1cVar7;
                        tLMethod2.flags |= 1;
                    }
                    if (k1cVar8 != null) {
                        tLMethod2.video = k1cVar8;
                        int i4 = tLMethod2.flags;
                        tLMethod2.video_start_ts = d3;
                        tLMethod2.flags = i4 | 6;
                    }
                    if (dbdVar4 != null) {
                        tLMethod2.video_emoji_markup = dbdVar4;
                        tLMethod2.flags |= 16;
                    }
                    ConnectionsManager.getInstance(l5Var.a).sendRequest(tLMethod2, new sy3(cd5Var, str2, (byte) 10));
                    return;
                }
                gg7.w1(l5Var.a).z(-j2, null, k1cVar7, k1cVar8, dbdVar4, d3, str2, photoSize2.location, photoSize.location, new u65(cd5Var, (byte) 8));
                return;
            case 4:
                qg5 qg5Var = (qg5) gr5Var;
                if (k1cVar2 == null && k1cVar == null && dbdVar == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    qg5Var.x = fileLocation5;
                    qg5Var.y = photoSize.location;
                    qg5Var.d.n(tq5.e(fileLocation5), "50_50", qg5Var.r, null);
                    qg5Var.l0(true, false);
                    return;
                }
                qg5Var.H = k1cVar2;
                qg5Var.I = k1cVar;
                qg5Var.J = dbdVar;
                qg5Var.K = str;
                qg5Var.L = d;
                if (qg5Var.N) {
                    qg5Var.getMessagesController().S(qg5Var.c.getText().toString(), qg5Var.M, null, qg5Var.R, qg5Var.U, qg5Var.W, qg5Var.V, qg5Var.Y, qg5Var);
                }
                qg5Var.l0(false, true);
                qg5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) gr5Var).Y2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
            default:
                ((jfa) gr5Var).m0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
        }
    }

    public ui1(go2 go2Var, TLRPC.PhotoSize photoSize, k1c k1cVar, k1c k1cVar2, dbd dbdVar, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = go2Var;
        this.b = photoSize;
        this.c = k1cVar;
        this.d = k1cVar2;
        this.e = dbdVar;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public ui1(cd5 cd5Var, k1c k1cVar, k1c k1cVar2, dbd dbdVar, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 3;
        this.r = cd5Var;
        this.c = k1cVar;
        this.d = k1cVar2;
        this.e = dbdVar;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public ui1(u92 u92Var, TLRPC.PhotoSize photoSize, k1c k1cVar, k1c k1cVar2, dbd dbdVar, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = u92Var;
        this.b = photoSize;
        this.c = k1cVar;
        this.d = k1cVar2;
        this.e = dbdVar;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }

    public ui1(e eVar, k1c k1cVar, k1c k1cVar2, dbd dbdVar, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str, byte b) {
        this.a = b;
        this.r = (gr5) eVar;
        this.c = k1cVar;
        this.d = k1cVar2;
        this.e = dbdVar;
        this.b = photoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
