package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class fe9 extends CountDownTimer {
    public final ke9 a;

    public fe9(ke9 ke9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = ke9Var;
    }

    @Override
    public final void onTick(long j) {
        ke9 ke9Var = this.a;
        dg9 dg9Var = ke9Var.j1;
        ArrayList arrayList = ke9Var.P1;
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
            for (int i2 = 0; i2 < dg9Var.getChildCount(); i2++) {
                View childAt = dg9Var.getChildAt(i2);
                if (childAt instanceof cca) {
                    cca ccaVar = (cca) childAt;
                    if (arrayList2.contains(ccaVar.getBoost())) {
                        vva vvaVar = ccaVar.e;
                        og0 og0Var = ccaVar.d;
                        int i3 = ccaVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            ccaVar.setSubtitle(hi6.a0(null, null, 2131753581, cca.f((i3 * 1000) - System.currentTimeMillis())));
                            og0Var.setAlpha(0.65f);
                            vvaVar.setAlpha(0.65f);
                            ccaVar.i(false, 0.3f);
                        } else {
                            ccaVar.setSubtitle(hi6.a0(null, null, 2131753648, hi6.D0().n0().format(new Date(ccaVar.K.expires * 1000))));
                            if (og0Var.getAlpha() < 1.0f) {
                                og0Var.animate().alpha(1.0f).start();
                                vvaVar.animate().alpha(1.0f).start();
                                ccaVar.i(true, 1.0f);
                            } else {
                                og0Var.setAlpha(1.0f);
                                vvaVar.setAlpha(1.0f);
                                ccaVar.i(false, 1.0f);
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
