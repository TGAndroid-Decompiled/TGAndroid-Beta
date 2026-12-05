package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class vb9 extends CountDownTimer {
    public final ac9 a;

    public vb9(ac9 ac9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = ac9Var;
    }

    @Override
    public final void onTick(long j) {
        ac9 ac9Var = this.a;
        td9 td9Var = ac9Var.j1;
        ArrayList arrayList = ac9Var.P1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj;
            if (tL_myBoost.cooldown_until_date > 0) {
                arrayList2.add(tL_myBoost);
            }
            if (tL_myBoost.cooldown_until_date * 1000 < System.currentTimeMillis()) {
                tL_myBoost.cooldown_until_date = 0;
            }
        }
        if (!arrayList2.isEmpty()) {
            for (int i2 = 0; i2 < td9Var.getChildCount(); i2++) {
                View childAt = td9Var.getChildAt(i2);
                if (childAt instanceof w9a) {
                    w9a w9aVar = (w9a) childAt;
                    if (arrayList2.contains(w9aVar.getBoost())) {
                        gta gtaVar = w9aVar.e;
                        dg0 dg0Var = w9aVar.d;
                        int i3 = w9aVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            w9aVar.setSubtitle(ag6.a0(null, null, 2131753579, w9a.f((i3 * 1000) - System.currentTimeMillis())));
                            dg0Var.setAlpha(0.65f);
                            gtaVar.setAlpha(0.65f);
                            w9aVar.i(false, 0.3f);
                        } else {
                            w9aVar.setSubtitle(ag6.a0(null, null, 2131753646, ag6.D0().n0().format(new Date(w9aVar.K.expires * 1000))));
                            if (dg0Var.getAlpha() < 1.0f) {
                                dg0Var.animate().alpha(1.0f).start();
                                gtaVar.animate().alpha(1.0f).start();
                                w9aVar.i(true, 1.0f);
                            } else {
                                dg0Var.setAlpha(1.0f);
                                gtaVar.setAlpha(1.0f);
                                w9aVar.i(false, 1.0f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void onFinish() {
    }
}
