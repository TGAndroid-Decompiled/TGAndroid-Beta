package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class ma9 extends CountDownTimer {
    public final ra9 a;

    public ma9(ra9 ra9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = ra9Var;
    }

    @Override
    public final void onTick(long j) {
        ra9 ra9Var = this.a;
        lc9 lc9Var = ra9Var.j1;
        ArrayList arrayList = ra9Var.P1;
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
            for (int i2 = 0; i2 < lc9Var.getChildCount(); i2++) {
                View childAt = lc9Var.getChildAt(i2);
                if (childAt instanceof o8a) {
                    o8a o8aVar = (o8a) childAt;
                    if (arrayList2.contains(o8aVar.getBoost())) {
                        tra traVar = o8aVar.e;
                        cg0 cg0Var = o8aVar.d;
                        int i3 = o8aVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            o8aVar.setSubtitle(of6.a0(null, null, 2131753579, o8a.f((i3 * 1000) - System.currentTimeMillis())));
                            cg0Var.setAlpha(0.65f);
                            traVar.setAlpha(0.65f);
                            o8aVar.i(false, 0.3f);
                        } else {
                            o8aVar.setSubtitle(of6.a0(null, null, 2131753646, of6.D0().n0().format(new Date(o8aVar.K.expires * 1000))));
                            if (cg0Var.getAlpha() < 1.0f) {
                                cg0Var.animate().alpha(1.0f).start();
                                traVar.animate().alpha(1.0f).start();
                                o8aVar.i(true, 1.0f);
                            } else {
                                cg0Var.setAlpha(1.0f);
                                traVar.setAlpha(1.0f);
                                o8aVar.i(false, 1.0f);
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
