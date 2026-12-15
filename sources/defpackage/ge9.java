package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class ge9 extends CountDownTimer {
    public final le9 a;

    public ge9(le9 le9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = le9Var;
    }

    @Override
    public final void onTick(long j) {
        le9 le9Var = this.a;
        eg9 eg9Var = le9Var.j1;
        ArrayList arrayList = le9Var.P1;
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
            for (int i2 = 0; i2 < eg9Var.getChildCount(); i2++) {
                View childAt = eg9Var.getChildAt(i2);
                if (childAt instanceof dca) {
                    dca dcaVar = (dca) childAt;
                    if (arrayList2.contains(dcaVar.getBoost())) {
                        wva wvaVar = dcaVar.e;
                        og0 og0Var = dcaVar.d;
                        int i3 = dcaVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            dcaVar.setSubtitle(ii6.a0(null, null, 2131753581, dca.f((i3 * 1000) - System.currentTimeMillis())));
                            og0Var.setAlpha(0.65f);
                            wvaVar.setAlpha(0.65f);
                            dcaVar.i(false, 0.3f);
                        } else {
                            dcaVar.setSubtitle(ii6.a0(null, null, 2131753648, ii6.D0().n0().format(new Date(dcaVar.K.expires * 1000))));
                            if (og0Var.getAlpha() < 1.0f) {
                                og0Var.animate().alpha(1.0f).start();
                                wvaVar.animate().alpha(1.0f).start();
                                dcaVar.i(true, 1.0f);
                            } else {
                                og0Var.setAlpha(1.0f);
                                wvaVar.setAlpha(1.0f);
                                dcaVar.i(false, 1.0f);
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
