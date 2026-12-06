package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class ec9 extends CountDownTimer {
    public final jc9 a;

    public ec9(jc9 jc9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = jc9Var;
    }

    @Override
    public final void onTick(long j) {
        jc9 jc9Var = this.a;
        ce9 ce9Var = jc9Var.j1;
        ArrayList arrayList = jc9Var.P1;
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
            for (int i2 = 0; i2 < ce9Var.getChildCount(); i2++) {
                View childAt = ce9Var.getChildAt(i2);
                if (childAt instanceof haa) {
                    haa haaVar = (haa) childAt;
                    if (arrayList2.contains(haaVar.getBoost())) {
                        tta ttaVar = haaVar.e;
                        ig0 ig0Var = haaVar.d;
                        int i3 = haaVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            haaVar.setSubtitle(fg6.a0(null, null, 2131753580, haa.f((i3 * 1000) - System.currentTimeMillis())));
                            ig0Var.setAlpha(0.65f);
                            ttaVar.setAlpha(0.65f);
                            haaVar.i(false, 0.3f);
                        } else {
                            haaVar.setSubtitle(fg6.a0(null, null, 2131753647, fg6.D0().n0().format(new Date(haaVar.K.expires * 1000))));
                            if (ig0Var.getAlpha() < 1.0f) {
                                ig0Var.animate().alpha(1.0f).start();
                                ttaVar.animate().alpha(1.0f).start();
                                haaVar.i(true, 1.0f);
                            } else {
                                ig0Var.setAlpha(1.0f);
                                ttaVar.setAlpha(1.0f);
                                haaVar.i(false, 1.0f);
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
