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
public final class b85 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public b85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                lb5 lb5Var = (lb5) obj7;
                kt7 kt7Var = (kt7) obj6;
                w95 w95Var = (w95) obj5;
                x95 x95Var = (x95) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                lb5Var.Q2 = ofFloat;
                ofFloat.setDuration(600L);
                lb5Var.Q2.addUpdateListener(new gi4(lb5Var, (byte) 5));
                lb5Var.Q2.addListener(new z95(lb5Var));
                lb5Var.Q2.start();
                boolean W = gd2.W(lb5Var.S2);
                y85 y85Var = lb5Var.X2;
                if (W) {
                    y85Var.b(xd6.M0(2131743091, null), true);
                } else {
                    y85Var.b(xd6.M0(2131742950, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = jj.g(null, null, 0L, 604800L, 3, kt7Var, w95Var, x95Var);
                calendar.setTimeInMillis((kt7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, w95Var.getValue());
                calendar.set(12, x95Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                lb5Var.c4 = (int) (calendar.getTimeInMillis() / 1000);
                lb5Var.K1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = ef7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = lb5Var.c4;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new fn0(lb5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((w21) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (trb) obj3, (VideoAds.AdLayout) obj2, (dic) obj, view);
                return;
            default:
                d51 d51Var = (d51) obj7;
                duc ducVar = (duc) obj6;
                igc igcVar = (igc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                wn7[] wn7VarArr = (wn7[]) obj2;
                trb trbVar = (trb) obj;
                if (!d51Var.R) {
                    if (ducVar != null && ducVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        hl.C3(ducVar);
                        return;
                    }
                    d51Var.setLoading(true);
                    igcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new jp7(d51Var, wn7VarArr, trbVar, (byte) 15));
                    return;
                }
                return;
        }
    }
}
