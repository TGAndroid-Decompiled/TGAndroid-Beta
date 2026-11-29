package defpackage;

import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class g65 implements rfc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public g65(c61 c61Var, c61 c61Var2, ym7 ym7Var, wqb wqbVar, wf4 wf4Var, o65 o65Var) {
        this.a = (byte) 1;
        this.b = c61Var;
        this.c = c61Var2;
        this.e = ym7Var;
        this.d = wqbVar;
        this.f = wf4Var;
        this.g = o65Var;
    }

    @Override
    public final void a(Object obj) {
        sj3 sj3Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        Object obj2 = this.g;
        Object obj3 = this.d;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                pn7 pn7Var = (pn7) obj4;
                wqb wqbVar = (wqb) obj3;
                ms6 ms6Var = (ms6) obj2;
                String str = (String) obj;
                ((c61) obj7).setLoading(false);
                ((c61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    pn7Var.dismiss();
                    return;
                }
                d41.d0(str, pn7Var.F, wqbVar);
                ms6Var.run();
                return;
            case 1:
                c61 c61Var = (c61) obj6;
                ym7 ym7Var = (ym7) obj5;
                wqb wqbVar2 = (wqb) obj3;
                wf4 wf4Var = (wf4) obj4;
                o65 o65Var = (o65) obj2;
                String str2 = (String) obj;
                ((c61) obj7).setLoading(false);
                c61Var.setLoading(false);
                if (str2 == null) {
                    ym7Var.dismiss();
                    return;
                }
                d41.d0(str2, ym7Var.F, wqbVar2);
                wf4Var.run();
                if (o65Var.n || o65Var.o) {
                    z = false;
                }
                c61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                l11 l11Var = (l11) obj6;
                hi5 hi5Var = (hi5) obj5;
                xh1 xh1Var = (xh1) obj4;
                Long l = (Long) obj3;
                bd2 bd2Var = (bd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus == null) {
                    if (l11Var != null) {
                        l11Var.b();
                    }
                    if (hi5Var != null) {
                        hi5Var.run();
                        return;
                    }
                    return;
                }
                xh1Var.b(l.longValue(), tL_premium_boostsStatus, new g65(launchActivity, l11Var, l, tL_premium_boostsStatus, bd2Var, hi5Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                l11 l11Var2 = (l11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                bd2 bd2Var2 = (bd2) obj3;
                hi5 hi5Var2 = (hi5) obj2;
                wh1 wh1Var = (wh1) obj;
                String str4 = LaunchActivity.C1;
                if (l11Var2 != null) {
                    l11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof fl6) {
                    Q = ((fl6) Q).c0();
                }
                e eVar = Q;
                if (eVar != null) {
                    wqb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    j66 j66Var = new j66(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    j66Var.s1(wh1Var);
                    if (!(eVar instanceof zv1) ? !(!(eVar instanceof bl3) || (sj3Var = ((bl3) eVar).H3) == null || sj3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((zv1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    j66Var.r1(tL_premium_boostsStatus2, z2);
                    j66Var.t1(l2.longValue());
                    j66Var.b2 = bd2Var2;
                    eVar.showDialog(j66Var);
                    if (hi5Var2 != null) {
                        try {
                            hi5Var2.run();
                            return;
                        } catch (Exception e) {
                            fd4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                my0 my0Var = (my0) obj3;
                uf ufVar = (uf) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((my0[]) obj7)[0] = null;
                zs7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    ufVar.run();
                    return;
                }
                zs7.a = my0Var;
                my0Var.show();
                return;
        }
    }

    public g65(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
