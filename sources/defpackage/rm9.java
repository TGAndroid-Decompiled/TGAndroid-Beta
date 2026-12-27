package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class rm9 extends CountDownTimer {
    public final wm9 a;

    public rm9(wm9 wm9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = wm9Var;
    }

    @Override
    public final void onTick(long j) {
        wm9 wm9Var = this.a;
        oo9 oo9Var = wm9Var.m1;
        ArrayList arrayList = wm9Var.S1;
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
            for (int i2 = 0; i2 < oo9Var.getChildCount(); i2++) {
                View childAt = oo9Var.getChildAt(i2);
                if (childAt instanceof jla) {
                    jla jlaVar = (jla) childAt;
                    if (arrayList2.contains(jlaVar.getBoost())) {
                        i5b i5bVar = jlaVar.e;
                        xh0 xh0Var = jlaVar.d;
                        int i3 = jlaVar.N.cooldown_until_date;
                        if (i3 > 0) {
                            jlaVar.setSubtitle(qo6.a0(null, null, 2131753549, jla.f((i3 * 1000) - System.currentTimeMillis())));
                            xh0Var.setAlpha(0.65f);
                            i5bVar.setAlpha(0.65f);
                            jlaVar.i(false, 0.3f);
                        } else {
                            jlaVar.setSubtitle(qo6.a0(null, null, 2131753616, qo6.D0().n0().format(new Date(jlaVar.N.expires * 1000))));
                            if (xh0Var.getAlpha() < 1.0f) {
                                xh0Var.animate().alpha(1.0f).start();
                                i5bVar.animate().alpha(1.0f).start();
                                jlaVar.i(true, 1.0f);
                            } else {
                                xh0Var.setAlpha(1.0f);
                                i5bVar.setAlpha(1.0f);
                                jlaVar.i(false, 1.0f);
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
