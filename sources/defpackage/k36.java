package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class k36 implements Runnable {
    public final byte a = 1;
    public final LaunchActivity b;
    public final jxb c;
    public final TLObject d;
    public final int e;
    public final String f;
    public final b36 h;

    public k36(LaunchActivity launchActivity, jxb jxbVar, TLObject tLObject, int i, String str, b36 b36Var) {
        this.b = launchActivity;
        this.c = jxbVar;
        this.d = tLObject;
        this.e = i;
        this.f = str;
        this.h = b36Var;
    }

    @Override
    public final void run() {
        String str;
        j41 b0;
        int i;
        int i2;
        byte b = this.a;
        b36 b36Var = this.h;
        String str2 = this.f;
        TLObject tLObject = this.d;
        jxb jxbVar = this.c;
        switch (b) {
            case 0:
                String str3 = LaunchActivity.I1;
                boolean z = tLObject instanceof s8d;
                LaunchActivity launchActivity = this.b;
                if (z) {
                    s8d s8dVar = (s8d) tLObject;
                    gg7.w1(this.e).n4(s8dVar, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", s8dVar.id);
                    launchActivity.u0(new wu1(bundle));
                } else {
                    StringBuilder p = qp8.p("cant import contact token. token=", str2, " err=");
                    if (jxbVar == null) {
                        str = null;
                    } else {
                        str = jxbVar.text;
                    }
                    p.append(str);
                    qe4.d(p.toString());
                    loa.v(null, 2131747670, j41.b0((e) c50.g(1, launchActivity.h0)), null);
                }
                try {
                    b36Var.run();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                String str4 = LaunchActivity.I1;
                if (jxbVar != null) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(jxbVar.text)) {
                            b0 = j41.b0(T);
                            i = 2131624021;
                            i2 = 2131743293;
                        } else {
                            b0 = j41.b0(T);
                            i = 2131624012;
                            i2 = 2131743294;
                        }
                        os2.v(null, i2, b0, i, 36);
                    } else {
                        return;
                    }
                } else if (tLObject instanceof xrd) {
                    xrd xrdVar = (xrd) tLObject;
                    LaunchActivity launchActivity2 = this.b;
                    gg7.w1(launchActivity2.S).o4(xrdVar.users, false);
                    gg7.w1(launchActivity2.S).h4(xrdVar.chats, false);
                    e T2 = LaunchActivity.T();
                    fwc fwcVar = xrdVar.gift;
                    if (fwcVar instanceof nxc) {
                        zxa zxaVar = new zxa(launchActivity2, this.e, 0L, null, null);
                        zxaVar.p2(str2, (nxc) fwcVar, null);
                        if (T2 != null) {
                            if (T2.getLastStoryViewer() != null && T2.getLastStoryViewer().N0) {
                                T2.getLastStoryViewer().t(zxaVar);
                            } else {
                                T2.showDialog(zxaVar);
                            }
                        } else {
                            zxaVar.show();
                        }
                    }
                }
                try {
                    b36Var.run();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }

    public k36(LaunchActivity launchActivity, TLObject tLObject, int i, String str, jxb jxbVar, b36 b36Var) {
        this.b = launchActivity;
        this.d = tLObject;
        this.e = i;
        this.f = str;
        this.c = jxbVar;
        this.h = b36Var;
    }
}
