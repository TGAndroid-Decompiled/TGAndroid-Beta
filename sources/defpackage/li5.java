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
import org.telegram.tlgen.TLMethod_phone_createGroupCall;
public final class li5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public li5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                ul5 ul5Var = (ul5) obj7;
                t58 t58Var = (t58) obj6;
                ek5 ek5Var = (ek5) obj5;
                fk5 fk5Var = (fk5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ul5Var.P2 = ofFloat;
                ofFloat.setDuration(600L);
                ul5Var.P2.addUpdateListener(new lh4(ul5Var, (byte) 17));
                ul5Var.P2.addListener(new hk5(ul5Var));
                ul5Var.P2.start();
                boolean W = fh2.W(ul5Var.R2);
                gj5 gj5Var = ul5Var.W2;
                if (W) {
                    gj5Var.b(uo6.M0(2131742892, null), true);
                } else {
                    gj5Var.b(uo6.M0(2131742751, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = el.g(null, null, 0L, 604800L, 3, t58Var, ek5Var, fk5Var);
                calendar.setTimeInMillis((t58Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, ek5Var.getValue());
                calendar.set(12, fk5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                ul5Var.b4 = (int) (calendar.getTimeInMillis() / 1000);
                ul5Var.F1(false);
                TLMethod_phone_createGroupCall tLMethod_phone_createGroupCall = new TLMethod_phone_createGroupCall();
                tLMethod_phone_createGroupCall.peer = cq7.p1(chat);
                tLMethod_phone_createGroupCall.random_id = Utilities.b.nextInt();
                tLMethod_phone_createGroupCall.schedule_date = ul5Var.b4;
                tLMethod_phone_createGroupCall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_createGroupCall, new dq0(ul5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((u51) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (z6c) obj3, (VideoAds.AdLayout) obj2, (ryc) obj, view);
                return;
            default:
                d81 d81Var = (d81) obj7;
                bcd bcdVar = (bcd) obj6;
                xwc xwcVar = (xwc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                az7[] az7VarArr = (az7[]) obj2;
                z6c z6cVar = (z6c) obj;
                if (!d81Var.U) {
                    if (bcdVar != null && bcdVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        cn.F3(bcdVar);
                        return;
                    }
                    d81Var.setLoading(true);
                    xwcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new z08(d81Var, az7VarArr, z6cVar, (byte) 18));
                    return;
                }
                return;
        }
    }
}
