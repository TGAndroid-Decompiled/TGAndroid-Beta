package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ch7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public ch7(mk7 mk7Var, Context context, ze zeVar, wm7 wm7Var, long j, ac2 ac2Var, e eVar, x3e x3eVar) {
        this.d = mk7Var;
        this.c = context;
        this.e = zeVar;
        this.f = wm7Var;
        this.b = j;
        this.g = ac2Var;
        this.h = eVar;
        this.i = x3eVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) obj6;
                ze zeVar = (ze) obj5;
                wm7 wm7Var = (wm7) obj4;
                ac2 ac2Var = (ac2) obj3;
                e eVar = (e) obj2;
                x3e x3eVar = (x3e) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        nm.h3(new eg(zeVar, context));
                    }
                    y1d y1dVar = (y1d) tLObject;
                    mk7Var.d4(y1dVar, false);
                    nm.h3(new oj6(wm7Var, y1dVar, this.b, (byte) 7));
                    return;
                }
                if (ac2Var != null) {
                    ac2Var.run();
                }
                nm.h3(new di7(mk7Var, wm7Var, context, zeVar, tL_error, eVar, x3eVar, (byte) 0));
                return;
            default:
                final h7b h7bVar = (h7b) obj6;
                final nbf nbfVar = (nbf) obj5;
                final String str = (String) obj4;
                final ule uleVar = (ule) obj3;
                final lyb lybVar = (lyb) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        v41 Y;
                        String str3;
                        long j2;
                        x86 x86Var;
                        h7b h7bVar2 = h7b.this;
                        TLObject tLObject2 = tLObject;
                        nbf nbfVar2 = nbfVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        ule uleVar2 = uleVar;
                        lyb lybVar2 = lybVar;
                        String str5 = str2;
                        e R = LaunchActivity.R();
                        if (!nm.w1(R)) {
                            Y = v41.b0(R);
                        } else {
                            Y = v41.Y();
                        }
                        if (tLObject2 instanceof aid) {
                            aid aidVar = (aid) tLObject2;
                            Utilities.d.b(new f6b(h7bVar2, aidVar, (byte) 1));
                            y1d y1dVar2 = aidVar.updates;
                            rvc rvcVar = y1dVar2.update;
                            if (rvcVar instanceof dwc) {
                                j2 = -((dwc) rvcVar).channel_id;
                            } else {
                                j2 = 0;
                            }
                            if (y1dVar2.updates != null) {
                                for (int i = 0; i < aidVar.updates.updates.size(); i++) {
                                    if (aidVar.updates.updates.get(i) instanceof dwc) {
                                        j2 = -((dwc) aidVar.updates.updates.get(i)).channel_id;
                                    }
                                }
                            }
                            nbfVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624237, fj6.M0(2131744414, null), nm.X2(fj6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null && (x86Var = launchActivity.z0) != null) {
                                x86Var.c(true);
                            }
                            h7bVar2.Q(true);
                            h7bVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!mk7.w1(h7bVar2.a).n5()) {
                                nbfVar2.a(0L, Boolean.FALSE);
                                h7b.d0(context3, uleVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            a9b a9bVar = new a9b(context3, uleVar2, j3, 1, lybVar2.title, new g6b(h7bVar2, zArr, str5, lybVar2, nbfVar2, (byte) 0), 0L);
                            a9bVar.setOnDismissListener(new z5b((byte) 1, nbfVar2, zArr));
                            a9bVar.show();
                        } else {
                            nbfVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, fj6.a0(null, null, 2131743293, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public ch7(h7b h7bVar, nbf nbfVar, long j, String str, Context context, ule uleVar, lyb lybVar, String str2) {
        this.d = h7bVar;
        this.e = nbfVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = uleVar;
        this.h = lybVar;
        this.i = str2;
    }
}
