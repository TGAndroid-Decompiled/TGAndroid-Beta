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
public final class s95 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public s95(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                dd5 dd5Var = (dd5) obj7;
                ev7 ev7Var = (ev7) obj6;
                nb5 nb5Var = (nb5) obj5;
                ob5 ob5Var = (ob5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                dd5Var.M2 = ofFloat;
                ofFloat.setDuration(600L);
                dd5Var.M2.addUpdateListener(new xh4(dd5Var, (byte) 8));
                dd5Var.M2.addListener(new qb5(dd5Var));
                dd5Var.M2.start();
                boolean W = ne2.W(dd5Var.O2);
                pa5 pa5Var = dd5Var.T2;
                if (W) {
                    pa5Var.b(of6.M0(2131743085, null), true);
                } else {
                    pa5Var.b(of6.M0(2131742944, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = qj.g(null, null, 0L, 604800L, 3, ev7Var, nb5Var, ob5Var);
                calendar.setTimeInMillis((ev7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, nb5Var.getValue());
                calendar.set(12, ob5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                dd5Var.Y3 = (int) (calendar.getTimeInMillis() / 1000);
                dd5Var.E1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = yg7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = dd5Var.Y3;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new co0(dd5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((t31) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (rtb) obj3, (VideoAds.AdLayout) obj2, (ekc) obj, view);
                return;
            default:
                a61 a61Var = (a61) obj7;
                bwc bwcVar = (bwc) obj6;
                kic kicVar = (kic) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                lp7[] lp7VarArr = (lp7[]) obj2;
                rtb rtbVar = (rtb) obj;
                if (!a61Var.R) {
                    if (bwcVar != null && bwcVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        ol.C3(bwcVar);
                        return;
                    }
                    a61Var.setLoading(true);
                    kicVar.a(strArr[0], Boolean.valueOf(zArr[0]), new br7(a61Var, lp7VarArr, rtbVar, (byte) 15));
                    return;
                }
                return;
        }
    }
}
