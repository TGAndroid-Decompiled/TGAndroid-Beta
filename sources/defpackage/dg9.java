package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class dg9 extends CountDownTimer {
    public final ig9 a;

    public dg9(ig9 ig9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = ig9Var;
    }

    @Override
    public final void onTick(long j) {
        ig9 ig9Var = this.a;
        bi9 bi9Var = ig9Var.j1;
        ArrayList arrayList = ig9Var.P1;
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
            for (int i2 = 0; i2 < bi9Var.getChildCount(); i2++) {
                View childAt = bi9Var.getChildAt(i2);
                if (childAt instanceof aea) {
                    aea aeaVar = (aea) childAt;
                    if (arrayList2.contains(aeaVar.getBoost())) {
                        xxa xxaVar = aeaVar.e;
                        og0 og0Var = aeaVar.d;
                        int i3 = aeaVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            aeaVar.setSubtitle(wi6.a0(null, null, 2131753581, aea.f((i3 * 1000) - System.currentTimeMillis())));
                            og0Var.setAlpha(0.65f);
                            xxaVar.setAlpha(0.65f);
                            aeaVar.i(false, 0.3f);
                        } else {
                            aeaVar.setSubtitle(wi6.a0(null, null, 2131753648, wi6.D0().n0().format(new Date(aeaVar.K.expires * 1000))));
                            if (og0Var.getAlpha() < 1.0f) {
                                og0Var.animate().alpha(1.0f).start();
                                xxaVar.animate().alpha(1.0f).start();
                                aeaVar.i(true, 1.0f);
                            } else {
                                og0Var.setAlpha(1.0f);
                                xxaVar.setAlpha(1.0f);
                                aeaVar.i(false, 1.0f);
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
