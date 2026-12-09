package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class jd9 extends CountDownTimer {
    public final od9 a;

    public jd9(od9 od9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = od9Var;
    }

    @Override
    public final void onTick(long j) {
        od9 od9Var = this.a;
        hf9 hf9Var = od9Var.j1;
        ArrayList arrayList = od9Var.P1;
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
            for (int i2 = 0; i2 < hf9Var.getChildCount(); i2++) {
                View childAt = hf9Var.getChildAt(i2);
                if (childAt instanceof cba) {
                    cba cbaVar = (cba) childAt;
                    if (arrayList2.contains(cbaVar.getBoost())) {
                        qua quaVar = cbaVar.e;
                        ng0 ng0Var = cbaVar.d;
                        int i3 = cbaVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            cbaVar.setSubtitle(kh6.a0(null, null, 2131753580, cba.f((i3 * 1000) - System.currentTimeMillis())));
                            ng0Var.setAlpha(0.65f);
                            quaVar.setAlpha(0.65f);
                            cbaVar.i(false, 0.3f);
                        } else {
                            cbaVar.setSubtitle(kh6.a0(null, null, 2131753647, kh6.D0().n0().format(new Date(cbaVar.K.expires * 1000))));
                            if (ng0Var.getAlpha() < 1.0f) {
                                ng0Var.animate().alpha(1.0f).start();
                                quaVar.animate().alpha(1.0f).start();
                                cbaVar.i(true, 1.0f);
                            } else {
                                ng0Var.setAlpha(1.0f);
                                quaVar.setAlpha(1.0f);
                                cbaVar.i(false, 1.0f);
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
