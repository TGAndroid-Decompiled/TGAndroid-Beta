package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class q00 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;

    public q00(Context context, wue wueVar, long j, fwc fwcVar, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = wueVar;
        this.b = j;
        this.f = fwcVar;
        this.e = arrayList;
    }

    @Override
    public final void onClick(View view) {
        ny4 ny4Var;
        ArrayList arrayList;
        TLObject tLObject;
        byte b = this.a;
        TLObject tLObject2 = null;
        Context context = this.c;
        long j = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.f;
        switch (b) {
            case 0:
                a10 a10Var = (a10) obj3;
                wue wueVar = (wue) obj2;
                k15 k15Var = (k15) obj;
                ny4 ny4Var2 = a10Var.g2;
                if (ny4Var2 != null && !ny4Var2.f()) {
                    long j2 = this.b;
                    int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    Context context2 = this.c;
                    if ((i == 0 || j2 == zhf.h(a10Var.a).e()) && (arrayList = (ny4Var = a10Var.g2).h) != null) {
                        new g10(context2, wueVar, j2, ny4Var.d, arrayList, k15Var, false).show();
                    } else {
                        new t8a(context2, a10Var.a, a10Var.g2.d, null, j2, k15Var, false, false).show();
                    }
                }
                a10Var.dismiss();
                return;
            case 1:
                g10 g10Var = (g10) obj3;
                p00 p00Var = new p00(context, (wue) obj2, new o00(j, true, null), g10Var.X1);
                p00Var.show();
                p00Var.h2 = (k15) obj;
                g10Var.dismiss();
                return;
            case 2:
                new g10(this.c, (wue) obj2, this.b, (fwc) obj3, (ArrayList) obj, null, true).show();
                return;
            default:
                final t8a t8aVar = (t8a) obj3;
                Runnable runnable = (Runnable) obj2;
                fwc fwcVar = (fwc) obj;
                int i2 = t8aVar.S1;
                p8a p8aVar = t8aVar.n2;
                k61 k61Var = t8aVar.i2;
                if (!k61Var.U) {
                    if (t8aVar.X1 != null) {
                        p00 p00Var2 = new p00(context, t8aVar.K0, new o00(j, t8aVar.k2, t8aVar.U0()), t8aVar.X1);
                        p00Var2.show();
                        p00Var2.h2 = runnable;
                        pm.x1(p8aVar);
                        t8aVar.dismiss();
                        if (!t8aVar.r2) {
                            pm.i3(new m8a(t8aVar, (byte) 2), 500L);
                            return;
                        }
                        return;
                    }
                    k61Var.setLoading(true);
                    int emojiPadding = p8aVar.b.getEmojiPadding();
                    lv3 lv3Var = p8aVar.b;
                    if (emojiPadding > 0) {
                        lv3Var.m(true);
                    } else if (lv3Var.w) {
                        lv3Var.l();
                    }
                    if (fwcVar != null) {
                        l0b.v(i2, false).g(t8aVar.W1, t8aVar.k2, t8aVar.l2, t8aVar.T1, t8aVar.U0(), new k8a(t8aVar, (byte) 1));
                        return;
                    }
                    y05 y05Var = t8aVar.Y1;
                    final s8d b2 = gg7.w1(i2).b2(Long.valueOf(t8aVar.T1));
                    if (b2 == null) {
                        k61Var.setLoading(false);
                        return;
                    }
                    if (t8aVar.m2 && (tLObject = y05Var.c) != null) {
                        if (tLObject != null) {
                            tLObject2 = tLObject;
                        }
                    } else {
                        tLObject2 = y05Var.b;
                        if (tLObject2 == null && (tLObject2 = y05Var.a) == null) {
                            k61Var.setLoading(false);
                            return;
                        }
                    }
                    if (tLObject2 instanceof qpc) {
                        qpc qpcVar = (qpc) tLObject2;
                        if ("XTR".equalsIgnoreCase(qpcVar.currency)) {
                            l0b.v(i2, false).e(t8aVar.T1, qpcVar, t8aVar.U0(), new rjf() {
                                @Override
                                public final void a(Object obj4, Object obj5) {
                                    byte b3 = r3;
                                    s8d s8dVar = b2;
                                    t8a t8aVar2 = t8aVar;
                                    Boolean bool = (Boolean) obj4;
                                    String str = (String) obj5;
                                    switch (b3) {
                                        case 0:
                                            if (bool.booleanValue()) {
                                                Runnable runnable2 = t8aVar2.a2;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                }
                                                pm.x1(t8aVar2.n2);
                                                t8aVar2.dismiss();
                                                pm.i3(new bv8(s8dVar, (byte) 1), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new j41(t8aVar2.H, t8aVar2.K0).Q(2131624012, 36, rf6.a0(null, null, 2131743291, str)).j();
                                            }
                                            t8aVar2.i2.setLoading(false);
                                            return;
                                        default:
                                            if (bool.booleanValue()) {
                                                Runnable runnable3 = t8aVar2.a2;
                                                if (runnable3 != null) {
                                                    runnable3.run();
                                                }
                                                pm.x1(t8aVar2.n2);
                                                t8aVar2.dismiss();
                                                pm.i3(new bv8(s8dVar, (byte) 3), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new j41(t8aVar2.H, t8aVar2.K0).Q(2131624012, 36, rf6.a0(null, null, 2131743291, str)).j();
                                            }
                                            t8aVar2.i2.setLoading(false);
                                            return;
                                    }
                                }
                            });
                            return;
                        } else {
                            fp0.m(new ArrayList(Arrays.asList(b2)), qpcVar, null, t8aVar.U0(), new wv0(t8aVar, (byte) 13), new li9(t8aVar, b2, (byte) 7), new pk9(t8aVar, (byte) 7));
                            return;
                        }
                    } else if (tLObject2 instanceof TLRPC.TL_premiumGiftOption) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject2;
                        if ("XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                            l0b.v(i2, false).e(t8aVar.T1, tL_premiumGiftOption, t8aVar.U0(), new rjf() {
                                @Override
                                public final void a(Object obj4, Object obj5) {
                                    byte b3 = r3;
                                    s8d s8dVar = b2;
                                    t8a t8aVar2 = t8aVar;
                                    Boolean bool = (Boolean) obj4;
                                    String str = (String) obj5;
                                    switch (b3) {
                                        case 0:
                                            if (bool.booleanValue()) {
                                                Runnable runnable2 = t8aVar2.a2;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                }
                                                pm.x1(t8aVar2.n2);
                                                t8aVar2.dismiss();
                                                pm.i3(new bv8(s8dVar, (byte) 1), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new j41(t8aVar2.H, t8aVar2.K0).Q(2131624012, 36, rf6.a0(null, null, 2131743291, str)).j();
                                            }
                                            t8aVar2.i2.setLoading(false);
                                            return;
                                        default:
                                            if (bool.booleanValue()) {
                                                Runnable runnable3 = t8aVar2.a2;
                                                if (runnable3 != null) {
                                                    runnable3.run();
                                                }
                                                pm.x1(t8aVar2.n2);
                                                t8aVar2.dismiss();
                                                pm.i3(new bv8(s8dVar, (byte) 3), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new j41(t8aVar2.H, t8aVar2.K0).Q(2131624012, 36, rf6.a0(null, null, 2131743291, str)).j();
                                            }
                                            t8aVar2.i2.setLoading(false);
                                            return;
                                    }
                                }
                            });
                            return;
                        } else if (n21.b()) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                if (parse.getHost().equals("t.me")) {
                                    if (!parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                                        launchActivity.a1 = true;
                                    } else {
                                        launchActivity.b1 = new m8a(t8aVar, (byte) 0);
                                    }
                                }
                                j4h.u(launchActivity, y05Var.a.bot_url);
                                t8aVar.dismiss();
                                return;
                            }
                            return;
                        } else if (wj0.h().j() && y05Var.g != null) {
                            ?? tLObject3 = new TLObject();
                            tLObject3.user_id = gg7.w1(i2).u1(b2);
                            wt8 a = y05Var.g.a();
                            tLObject3.currency = a.c;
                            tLObject3.amount = (long) (Math.pow(10.0d, wj0.h().g(tLObject3.currency)) * (a.b / 1000000.0d));
                            wj0.h().c(y05Var.a.store_product, new lx(t8aVar, (byte) 16));
                            ?? tLMethod = new TLMethod();
                            tLMethod.purpose = tLObject3;
                            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new z78(t8aVar, (Object) tLObject3, (Object) tLMethod, (byte) 11));
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public q00(sz0 sz0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = sz0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
