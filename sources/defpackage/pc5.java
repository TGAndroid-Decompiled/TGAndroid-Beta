package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class pc5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public pc5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
        this.n = obj7;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                xf5 xf5Var = (xf5) obj7;
                ry7 ry7Var = (ry7) obj6;
                ie5 ie5Var = (ie5) obj5;
                je5 je5Var = (je5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                xf5Var.M2 = ofFloat;
                ofFloat.setDuration(600L);
                xf5Var.M2.addUpdateListener(new nd4(xf5Var, (byte) 14));
                xf5Var.M2.addListener(new le5(xf5Var));
                xf5Var.M2.start();
                boolean W = bf2.W(xf5Var.O2);
                kd5 kd5Var = xf5Var.T2;
                if (W) {
                    kd5Var.b(ki6.M0(2131743001, null), true);
                } else {
                    kd5Var.b(ki6.M0(2131742860, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = dk.g(null, null, 0L, 604800L, 3, ry7Var, ie5Var, je5Var);
                calendar.setTimeInMillis((ry7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, ie5Var.getValue());
                calendar.set(12, je5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                xf5Var.Y3 = (int) (calendar.getTimeInMillis() / 1000);
                xf5Var.E1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = oj7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = xf5Var.Y3;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new oo0(xf5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((e41) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (cyb) obj3, (VideoAds.AdLayout) obj2, (roc) obj, view);
                return;
            default:
                o61 o61Var = (o61) obj7;
                q0d q0dVar = (q0d) obj6;
                xmc xmcVar = (xmc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                as7[] as7VarArr = (as7[]) obj2;
                cyb cybVar = (cyb) obj;
                if (!o61Var.R) {
                    if (q0dVar != null && q0dVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        bm.E3(q0dVar);
                        return;
                    }
                    o61Var.setLoading(true);
                    xmcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new au7(o61Var, as7VarArr, cybVar, (byte) 15));
                    return;
                }
                return;
        }
    }
}
