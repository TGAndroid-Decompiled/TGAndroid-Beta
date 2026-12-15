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
public final class nc5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public nc5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                vf5 vf5Var = (vf5) obj7;
                py7 py7Var = (py7) obj6;
                ge5 ge5Var = (ge5) obj5;
                he5 he5Var = (he5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                vf5Var.M2 = ofFloat;
                ofFloat.setDuration(600L);
                vf5Var.M2.addUpdateListener(new nd4(vf5Var, (byte) 14));
                vf5Var.M2.addListener(new je5(vf5Var));
                vf5Var.M2.start();
                boolean W = bf2.W(vf5Var.O2);
                id5 id5Var = vf5Var.T2;
                if (W) {
                    id5Var.b(ii6.M0(2131743001, null), true);
                } else {
                    id5Var.b(ii6.M0(2131742860, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = dk.g(null, null, 0L, 604800L, 3, py7Var, ge5Var, he5Var);
                calendar.setTimeInMillis((py7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, ge5Var.getValue());
                calendar.set(12, he5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                vf5Var.Y3 = (int) (calendar.getTimeInMillis() / 1000);
                vf5Var.E1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = mj7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = vf5Var.Y3;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new oo0(vf5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((e41) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (ayb) obj3, (VideoAds.AdLayout) obj2, (ooc) obj, view);
                return;
            default:
                o61 o61Var = (o61) obj7;
                o0d o0dVar = (o0d) obj6;
                umc umcVar = (umc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                yr7[] yr7VarArr = (yr7[]) obj2;
                ayb aybVar = (ayb) obj;
                if (!o61Var.R) {
                    if (o0dVar != null && o0dVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        bm.E3(o0dVar);
                        return;
                    }
                    o61Var.setLoading(true);
                    umcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new yt7(o61Var, yr7VarArr, aybVar, (byte) 15));
                    return;
                }
                return;
        }
    }
}
