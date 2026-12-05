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
public final class ca5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ca5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                nd5 nd5Var = (nd5) obj7;
                pw7 pw7Var = (pw7) obj6;
                xb5 xb5Var = (xb5) obj5;
                yb5 yb5Var = (yb5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                nd5Var.M2 = ofFloat;
                ofFloat.setDuration(600L);
                nd5Var.M2.addUpdateListener(new zb4(nd5Var, (byte) 12));
                nd5Var.M2.addListener(new ac5(nd5Var));
                nd5Var.M2.start();
                boolean W = ne2.W(nd5Var.O2);
                za5 za5Var = nd5Var.T2;
                if (W) {
                    za5Var.b(ag6.M0(2131743040, null), true);
                } else {
                    za5Var.b(ag6.M0(2131742899, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = rj.g(null, null, 0L, 604800L, 3, pw7Var, xb5Var, yb5Var);
                calendar.setTimeInMillis((pw7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, xb5Var.getValue());
                calendar.set(12, yb5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                nd5Var.Y3 = (int) (calendar.getTimeInMillis() / 1000);
                nd5Var.E1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = kh7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = nd5Var.Y3;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new do0(nd5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((u31) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (hvb) obj3, (VideoAds.AdLayout) obj2, (ulc) obj, view);
                return;
            default:
                b61 b61Var = (b61) obj7;
                txc txcVar = (txc) obj6;
                akc akcVar = (akc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                xp7[] xp7VarArr = (xp7[]) obj2;
                hvb hvbVar = (hvb) obj;
                if (!b61Var.R) {
                    if (txcVar != null && txcVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        pl.D3(txcVar);
                        return;
                    }
                    b61Var.setLoading(true);
                    akcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new xr7(b61Var, xp7VarArr, hvbVar, (byte) 15));
                    return;
                }
                return;
        }
    }
}
