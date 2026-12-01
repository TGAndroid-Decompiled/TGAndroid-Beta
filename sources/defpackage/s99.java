package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class s99 extends CountDownTimer {
    public final x99 a;

    public s99(x99 x99Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = x99Var;
    }

    @Override
    public final void onTick(long j) {
        x99 x99Var = this.a;
        qb9 qb9Var = x99Var.j1;
        ArrayList arrayList = x99Var.P1;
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
            for (int i2 = 0; i2 < qb9Var.getChildCount(); i2++) {
                View childAt = qb9Var.getChildAt(i2);
                if (childAt instanceof w7a) {
                    w7a w7aVar = (w7a) childAt;
                    if (arrayList2.contains(w7aVar.getBoost())) {
                        ara araVar = w7aVar.e;
                        pf0 pf0Var = w7aVar.d;
                        int i3 = w7aVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            w7aVar.setSubtitle(ue6.a0(null, null, 2131753579, w7a.f((i3 * 1000) - System.currentTimeMillis())));
                            pf0Var.setAlpha(0.65f);
                            araVar.setAlpha(0.65f);
                            w7aVar.i(false, 0.3f);
                        } else {
                            w7aVar.setSubtitle(ue6.a0(null, null, 2131753646, ue6.D0().n0().format(new Date(w7aVar.K.expires * 1000))));
                            if (pf0Var.getAlpha() < 1.0f) {
                                pf0Var.animate().alpha(1.0f).start();
                                araVar.animate().alpha(1.0f).start();
                                w7aVar.i(true, 1.0f);
                            } else {
                                pf0Var.setAlpha(1.0f);
                                araVar.setAlpha(1.0f);
                                w7aVar.i(false, 1.0f);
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
