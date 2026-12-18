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
public final class ih5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ih5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                rk5 rk5Var = (rk5) obj7;
                s48 s48Var = (s48) obj6;
                bj5 bj5Var = (bj5) obj5;
                cj5 cj5Var = (cj5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rk5Var.P2 = ofFloat;
                ofFloat.setDuration(600L);
                rk5Var.P2.addUpdateListener(new kg4(rk5Var, (byte) 15));
                rk5Var.P2.addListener(new ej5(rk5Var));
                rk5Var.P2.start();
                boolean W = dg2.W(rk5Var.R2);
                di5 di5Var = rk5Var.W2;
                if (W) {
                    di5Var.b(on6.M0(2131742965, null), true);
                } else {
                    di5Var.b(on6.M0(2131742824, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = ek.g(null, null, 0L, 604800L, 3, s48Var, bj5Var, cj5Var);
                calendar.setTimeInMillis((s48Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, bj5Var.getValue());
                calendar.set(12, cj5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                rk5Var.b4 = (int) (calendar.getTimeInMillis() / 1000);
                rk5Var.E1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = ep7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = rk5Var.b4;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new ep0(rk5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((w41) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (f6c) obj3, (VideoAds.AdLayout) obj2, (qxc) obj, view);
                return;
            default:
                f71 f71Var = (f71) obj7;
                zad zadVar = (zad) obj6;
                tvc tvcVar = (tvc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                dy7[] dy7VarArr = (dy7[]) obj2;
                f6c f6cVar = (f6c) obj;
                if (!f71Var.U) {
                    if (zadVar != null && zadVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        cm.E3(zadVar);
                        return;
                    }
                    f71Var.setLoading(true);
                    tvcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new a08(f71Var, dy7VarArr, f6cVar, (byte) 15));
                    return;
                }
                return;
        }
    }
}
