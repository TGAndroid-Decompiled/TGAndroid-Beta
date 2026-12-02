package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class na9 extends CountDownTimer {
    public final sa9 a;

    public na9(sa9 sa9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = sa9Var;
    }

    @Override
    public final void onTick(long j) {
        sa9 sa9Var = this.a;
        mc9 mc9Var = sa9Var.j1;
        ArrayList arrayList = sa9Var.P1;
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
            for (int i2 = 0; i2 < mc9Var.getChildCount(); i2++) {
                View childAt = mc9Var.getChildAt(i2);
                if (childAt instanceof p8a) {
                    p8a p8aVar = (p8a) childAt;
                    if (arrayList2.contains(p8aVar.getBoost())) {
                        ura uraVar = p8aVar.e;
                        cg0 cg0Var = p8aVar.d;
                        int i3 = p8aVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            p8aVar.setSubtitle(pf6.a0(null, null, 2131753579, p8a.f((i3 * 1000) - System.currentTimeMillis())));
                            cg0Var.setAlpha(0.65f);
                            uraVar.setAlpha(0.65f);
                            p8aVar.i(false, 0.3f);
                        } else {
                            p8aVar.setSubtitle(pf6.a0(null, null, 2131753646, pf6.D0().n0().format(new Date(p8aVar.K.expires * 1000))));
                            if (cg0Var.getAlpha() < 1.0f) {
                                cg0Var.animate().alpha(1.0f).start();
                                uraVar.animate().alpha(1.0f).start();
                                p8aVar.i(true, 1.0f);
                            } else {
                                cg0Var.setAlpha(1.0f);
                                uraVar.setAlpha(1.0f);
                                p8aVar.i(false, 1.0f);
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
