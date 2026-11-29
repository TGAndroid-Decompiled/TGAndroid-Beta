package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class t79 extends CountDownTimer {
    public final y79 a;

    public t79(y79 y79Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = y79Var;
    }

    @Override
    public final void onTick(long j) {
        y79 y79Var = this.a;
        u99 u99Var = y79Var.n1;
        ArrayList arrayList = y79Var.T1;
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
            for (int i2 = 0; i2 < u99Var.getChildCount(); i2++) {
                View childAt = u99Var.getChildAt(i2);
                if (childAt instanceof w5a) {
                    w5a w5aVar = (w5a) childAt;
                    if (arrayList2.contains(w5aVar.getBoost())) {
                        yoa yoaVar = w5aVar.e;
                        fg0 fg0Var = w5aVar.d;
                        int i3 = w5aVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            w5aVar.setSubtitle(nd6.a0(null, null, 2131753555, w5a.f((i3 * 1000) - System.currentTimeMillis())));
                            fg0Var.setAlpha(0.65f);
                            yoaVar.setAlpha(0.65f);
                            w5aVar.i(false, 0.3f);
                        } else {
                            w5aVar.setSubtitle(nd6.a0(null, null, 2131753622, nd6.D0().n0().format(new Date(w5aVar.K.expires * 1000))));
                            if (fg0Var.getAlpha() < 1.0f) {
                                fg0Var.animate().alpha(1.0f).start();
                                yoaVar.animate().alpha(1.0f).start();
                                w5aVar.i(true, 1.0f);
                            } else {
                                fg0Var.setAlpha(1.0f);
                                yoaVar.setAlpha(1.0f);
                                w5aVar.i(false, 1.0f);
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
