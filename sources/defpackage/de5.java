package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class de5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public de5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                mg5 mg5Var = (mg5) obj7;
                wy7 wy7Var = (wy7) obj6;
                ff5 ff5Var = (ff5) obj5;
                gf5 gf5Var = (gf5) obj4;
                tub tubVar = (tub) obj3;
                j5 j5Var = (j5) obj2;
                p5c p5cVar = (p5c) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                mg5Var.P2 = ofFloat;
                ofFloat.setDuration(600L);
                mg5Var.P2.addUpdateListener(new nd4(mg5Var, (byte) 17));
                mg5Var.P2.addListener(new hf5(mg5Var, (byte) 0));
                mg5Var.P2.start();
                boolean W = pe2.W(mg5Var.R2);
                ue5 ue5Var = mg5Var.W2;
                if (W) {
                    ue5Var.b(ki6.M0(2131742892, null), true);
                } else {
                    ue5Var.b(ki6.M0(2131742751, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = qk.g(null, null, 0L, 604800L, 3, wy7Var, ff5Var, gf5Var);
                calendar.setTimeInMillis((wy7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, ff5Var.getValue());
                calendar.set(12, gf5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                mg5Var.b4 = (int) (calendar.getTimeInMillis() / 1000);
                mg5Var.F1(false);
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7.o1(tubVar);
                tLMethod.random_id = Utilities.b.nextInt();
                tLMethod.schedule_date = mg5Var.b4;
                tLMethod.flags |= 2;
                ConnectionsManager.getInstance(j5Var.a).sendRequest(tLMethod, new dp0(mg5Var, tubVar, p5cVar, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((n41) obj6, (bpc) obj5, (Context) obj4, (wie) obj3, (VideoAds.AdLayout) obj2, (t9f) obj, view);
                return;
            default:
                v61 v61Var = (v61) obj7;
                fnf fnfVar = (fnf) obj6;
                y7f y7fVar = (y7f) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                fs7[] fs7VarArr = (fs7[]) obj2;
                wie wieVar = (wie) obj;
                if (!v61Var.U) {
                    if (fnfVar != null && fnfVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        nm.G3(fnfVar);
                        return;
                    }
                    v61Var.setLoading(true);
                    y7fVar.a(strArr[0], Boolean.valueOf(zArr[0]), new bg7(v61Var, fs7VarArr, wieVar, (byte) 19));
                    return;
                }
                return;
        }
    }
}
