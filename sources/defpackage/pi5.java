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
public final class pi5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public pi5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                yl5 yl5Var = (yl5) obj7;
                h68 h68Var = (h68) obj6;
                ik5 ik5Var = (ik5) obj5;
                jk5 jk5Var = (jk5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                yl5Var.P2 = ofFloat;
                ofFloat.setDuration(600L);
                yl5Var.P2.addUpdateListener(new nh4(yl5Var, (byte) 16));
                yl5Var.P2.addListener(new lk5(yl5Var));
                yl5Var.P2.start();
                boolean W = hh2.W(yl5Var.R2);
                kj5 kj5Var = yl5Var.W2;
                if (W) {
                    kj5Var.b(xo6.M0(2131742889, null), true);
                } else {
                    kj5Var.b(xo6.M0(2131742748, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = el.g(null, null, 0L, 604800L, 3, h68Var, ik5Var, jk5Var);
                calendar.setTimeInMillis((h68Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, ik5Var.getValue());
                calendar.set(12, jk5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                yl5Var.b4 = (int) (calendar.getTimeInMillis() / 1000);
                yl5Var.F1(false);
                TLMethod_phone_createGroupCall tLMethod_phone_createGroupCall = new TLMethod_phone_createGroupCall();
                tLMethod_phone_createGroupCall.peer = pq7.o1(chat);
                tLMethod_phone_createGroupCall.random_id = Utilities.b.nextInt();
                tLMethod_phone_createGroupCall.schedule_date = yl5Var.b4;
                tLMethod_phone_createGroupCall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_createGroupCall, new eq0(yl5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((w51) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (h8c) obj3, (VideoAds.AdLayout) obj2, (c0d) obj, view);
                return;
            default:
                f81 f81Var = (f81) obj7;
                mdd mddVar = (mdd) obj6;
                fyc fycVar = (fyc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                oz7[] oz7VarArr = (oz7[]) obj2;
                h8c h8cVar = (h8c) obj;
                if (!f81Var.U) {
                    if (mddVar != null && mddVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        cn.F3(mddVar);
                        return;
                    }
                    f81Var.setLoading(true);
                    fycVar.a(strArr[0], Boolean.valueOf(zArr[0]), new n18(f81Var, oz7VarArr, h8cVar, (byte) 19));
                    return;
                }
                return;
        }
    }
}
