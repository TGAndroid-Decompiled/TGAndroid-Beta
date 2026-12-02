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
public final class t95 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public t95(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                ed5 ed5Var = (ed5) obj7;
                fv7 fv7Var = (fv7) obj6;
                ob5 ob5Var = (ob5) obj5;
                pb5 pb5Var = (pb5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ed5Var.M2 = ofFloat;
                ofFloat.setDuration(600L);
                ed5Var.M2.addUpdateListener(new yh4(ed5Var, (byte) 8));
                ed5Var.M2.addListener(new rb5(ed5Var));
                ed5Var.M2.start();
                boolean W = ne2.W(ed5Var.O2);
                qa5 qa5Var = ed5Var.T2;
                if (W) {
                    qa5Var.b(pf6.M0(2131743085, null), true);
                } else {
                    qa5Var.b(pf6.M0(2131742944, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = qj.g(null, null, 0L, 604800L, 3, fv7Var, ob5Var, pb5Var);
                calendar.setTimeInMillis((fv7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, ob5Var.getValue());
                calendar.set(12, pb5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                ed5Var.Y3 = (int) (calendar.getTimeInMillis() / 1000);
                ed5Var.E1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = zg7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = ed5Var.Y3;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new co0(ed5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((t31) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (stb) obj3, (VideoAds.AdLayout) obj2, (fkc) obj, view);
                return;
            default:
                a61 a61Var = (a61) obj7;
                cwc cwcVar = (cwc) obj6;
                lic licVar = (lic) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                mp7[] mp7VarArr = (mp7[]) obj2;
                stb stbVar = (stb) obj;
                if (!a61Var.R) {
                    if (cwcVar != null && cwcVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        ol.C3(cwcVar);
                        return;
                    }
                    a61Var.setLoading(true);
                    licVar.a(strArr[0], Boolean.valueOf(zArr[0]), new cr7(a61Var, mp7VarArr, stbVar, (byte) 15));
                    return;
                }
                return;
        }
    }
}
