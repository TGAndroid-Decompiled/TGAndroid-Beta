package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_getUniqueStarGift;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d51 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public d51(int i, int i2, qt2 qt2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = qt2Var;
    }

    @Override
    public final void run() {
        TLRPC.Document e;
        cv cvVar;
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                e51 e51Var = (e51) obj2;
                pl9 pl9Var = (pl9) obj;
                e R = LaunchActivity.R();
                long j = pl9Var.g;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i4 = yuc.w0;
                if (i3 == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(i4).r.get(pl9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    } else {
                        return;
                    }
                } else {
                    e = rn.e(i4, j);
                }
                if (e != null && R != null) {
                    b61 b0 = b61.b0(R);
                    int i5 = e51Var.a.h;
                    if (z) {
                        cvVar = new cv(i2, i, R, (byte) 1);
                    } else {
                        cvVar = null;
                    }
                    b0.y(i5, e, cvVar).k(true);
                    return;
                }
                return;
            case 1:
                wx1 wx1Var = (wx1) obj2;
                bl9 bl9Var = (bl9) obj;
                o8 o8Var = wx1Var.o9;
                if (o8Var != null && wx1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = wx1Var.getParentActivity();
                    Typeface typeface = cn.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        wx1Var.o9.showAtLocation(wx1Var.E0, 51, i2, i);
                        wx1Var.u8(wx1Var.o9);
                        if (z && bl9Var != null) {
                            bl9Var.p(true);
                        }
                        cn.h3(new fq1(wx1Var, (byte) 23), 420L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final String str = (String) obj2;
                final qt2 qt2Var = (qt2) obj;
                TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
                tLMethod_payments_getUniqueStarGift.slug = str;
                final int i6 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                final int i7 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(tLMethod_payments_getUniqueStarGift, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        cn.g3(new ana(tLObject, i6, z2, i7, str, qt2Var));
                    }
                });
                return;
            default:
                epa epaVar = (epa) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                epaVar.getMediaDataController().y0(message.dialog_id);
                epaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                epaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                epaVar.c0(i2);
                epaVar.h0(i2, z);
                return;
        }
    }

    public d51(e51 e51Var, pl9 pl9Var, boolean z, int i, int i2) {
        this.e = e51Var;
        this.f = pl9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public d51(wx1 wx1Var, int i, int i2, boolean z, bl9 bl9Var) {
        this.e = wx1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = bl9Var;
    }

    public d51(epa epaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = epaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
