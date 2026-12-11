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
public final class nb5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public nb5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                xe5 xe5Var = (xe5) obj7;
                ox7 ox7Var = (ox7) obj6;
                id5 id5Var = (id5) obj5;
                jd5 jd5Var = (jd5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                xe5Var.M2 = ofFloat;
                ofFloat.setDuration(600L);
                xe5Var.M2.addUpdateListener(new wc4(xe5Var, (byte) 14));
                xe5Var.M2.addListener(new ld5(xe5Var));
                xe5Var.M2.start();
                boolean W = ve2.W(xe5Var.O2);
                kc5 kc5Var = xe5Var.T2;
                if (W) {
                    kc5Var.b(jh6.M0(2131743018, null), true);
                } else {
                    kc5Var.b(jh6.M0(2131742877, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = ck.g(null, null, 0L, 604800L, 3, ox7Var, id5Var, jd5Var);
                calendar.setTimeInMillis((ox7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, id5Var.getValue());
                calendar.set(12, jd5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                xe5Var.Y3 = (int) (calendar.getTimeInMillis() / 1000);
                xe5Var.E1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = li7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = xe5Var.Y3;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new oo0(xe5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((e41) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (ewb) obj3, (VideoAds.AdLayout) obj2, (mmc) obj, view);
                return;
            default:
                l61 l61Var = (l61) obj7;
                kyc kycVar = (kyc) obj6;
                skc skcVar = (skc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                yq7[] yq7VarArr = (yq7[]) obj2;
                ewb ewbVar = (ewb) obj;
                if (!l61Var.R) {
                    if (kycVar != null && kycVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        am.E3(kycVar);
                        return;
                    }
                    l61Var.setLoading(true);
                    skcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new xs7(l61Var, yq7VarArr, ewbVar, (byte) 15));
                    return;
                }
                return;
        }
    }
}
