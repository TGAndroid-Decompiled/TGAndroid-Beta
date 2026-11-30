package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class s89 extends CountDownTimer {
    public final x89 a;

    public s89(x89 x89Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = x89Var;
    }

    @Override
    public final void onTick(long j) {
        x89 x89Var = this.a;
        ra9 ra9Var = x89Var.n1;
        ArrayList arrayList = x89Var.T1;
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
            for (int i2 = 0; i2 < ra9Var.getChildCount(); i2++) {
                View childAt = ra9Var.getChildAt(i2);
                if (childAt instanceof w6a) {
                    w6a w6aVar = (w6a) childAt;
                    if (arrayList2.contains(w6aVar.getBoost())) {
                        xpa xpaVar = w6aVar.e;
                        ff0 ff0Var = w6aVar.d;
                        int i3 = w6aVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            w6aVar.setSubtitle(xd6.a0(null, null, 2131753579, w6a.f((i3 * 1000) - System.currentTimeMillis())));
                            ff0Var.setAlpha(0.65f);
                            xpaVar.setAlpha(0.65f);
                            w6aVar.i(false, 0.3f);
                        } else {
                            w6aVar.setSubtitle(xd6.a0(null, null, 2131753646, xd6.D0().n0().format(new Date(w6aVar.K.expires * 1000))));
                            if (ff0Var.getAlpha() < 1.0f) {
                                ff0Var.animate().alpha(1.0f).start();
                                xpaVar.animate().alpha(1.0f).start();
                                w6aVar.i(true, 1.0f);
                            } else {
                                ff0Var.setAlpha(1.0f);
                                xpaVar.setAlpha(1.0f);
                                w6aVar.i(false, 1.0f);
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
