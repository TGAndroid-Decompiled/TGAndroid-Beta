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
public final class t75 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public t75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                db5 db5Var = (db5) obj7;
                ns7 ns7Var = (ns7) obj6;
                n95 n95Var = (n95) obj5;
                o95 o95Var = (o95) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                db5Var.Q2 = ofFloat;
                ofFloat.setDuration(600L);
                db5Var.Q2.addUpdateListener(new ah4(db5Var, (byte) 6));
                db5Var.Q2.addListener(new q95(db5Var));
                db5Var.Q2.start();
                boolean W = de2.W(db5Var.S2);
                p85 p85Var = db5Var.X2;
                if (W) {
                    p85Var.b(nd6.M0(2131743067, null), true);
                } else {
                    p85Var.b(nd6.M0(2131742926, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = jk.g(null, null, 0L, 604800L, 3, ns7Var, n95Var, o95Var);
                calendar.setTimeInMillis((ns7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, n95Var.getValue());
                calendar.set(12, o95Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                db5Var.c4 = (int) (calendar.getTimeInMillis() / 1000);
                db5Var.K1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = ye7.m1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = db5Var.c4;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new fo0(db5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((v31) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (wqb) obj3, (VideoAds.AdLayout) obj2, (ghc) obj, view);
                return;
            default:
                c61 c61Var = (c61) obj7;
                dtc dtcVar = (dtc) obj6;
                mfc mfcVar = (mfc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                pn7[] pn7VarArr = (pn7[]) obj2;
                wqb wqbVar = (wqb) obj;
                if (!c61Var.R) {
                    if (dtcVar != null && dtcVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        hm.B3(dtcVar);
                        return;
                    }
                    c61Var.setLoading(true);
                    mfcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new e88(c61Var, pn7VarArr, wqbVar, (byte) 13));
                    return;
                }
                return;
        }
    }
}
