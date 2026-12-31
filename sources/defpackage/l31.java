package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l31 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public l31(int i, int i2, hp2 hp2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = hp2Var;
    }

    @Override
    public final void run() {
        TLRPC.Document e;
        nu nuVar;
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                m31 m31Var = (m31) obj2;
                p99 p99Var = (p99) obj;
                e R = LaunchActivity.R();
                long j = p99Var.g;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i4 = zhf.w0;
                if (i3 == 0) {
                    blb blbVar = (blb) cw6.e0(i4).r.get(p99Var.f);
                    if (blbVar != null) {
                        e = blbVar.activate_animation;
                    } else {
                        return;
                    }
                } else {
                    e = en.e(i4, j);
                }
                if (e != null && R != null) {
                    j41 b0 = j41.b0(R);
                    int i5 = m31Var.a.h;
                    if (z) {
                        nuVar = new nu(i2, i, R, (byte) 1);
                    } else {
                        nuVar = null;
                    }
                    b0.y(i5, e, nuVar).k(true);
                    return;
                }
                return;
            case 1:
                wu1 wu1Var = (wu1) obj2;
                c99 c99Var = (c99) obj;
                o8 o8Var = wu1Var.p9;
                if (o8Var != null && wu1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = wu1Var.getParentActivity();
                    Typeface typeface = pm.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        wu1Var.p9.showAtLocation(wu1Var.E0, 51, i2, i);
                        wu1Var.x8(wu1Var.p9);
                        if (z && c99Var != null) {
                            c99Var.p(true);
                        }
                        pm.i3(new zn1(wu1Var, (byte) 17), 420L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final String str = (String) obj2;
                final hp2 hp2Var = (hp2) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.slug = str;
                final int i6 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                final int i7 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(tLMethod, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, jxb jxbVar) {
                        pm.h3(new f9a(tLObject, i6, z2, i7, str, hp2Var));
                    }
                });
                return;
            default:
                hba hbaVar = (hba) obj2;
                fac facVar = (fac) obj;
                hbaVar.getMediaDataController().y0(facVar.dialog_id);
                hbaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(facVar.id), facVar, Long.valueOf(facVar.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                hbaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(facVar.id), facVar, Long.valueOf(facVar.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                hbaVar.c0(i2);
                hbaVar.h0(i2, z);
                return;
        }
    }

    public l31(m31 m31Var, p99 p99Var, boolean z, int i, int i2) {
        this.e = m31Var;
        this.f = p99Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public l31(wu1 wu1Var, int i, int i2, boolean z, c99 c99Var) {
        this.e = wu1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = c99Var;
    }

    public l31(hba hbaVar, fac facVar, int i, int i2, boolean z) {
        this.e = hbaVar;
        this.f = facVar;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
