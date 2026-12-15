package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class ce9 extends CountDownTimer {
    public final he9 a;

    public ce9(he9 he9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = he9Var;
    }

    @Override
    public final void onTick(long j) {
        he9 he9Var = this.a;
        ag9 ag9Var = he9Var.j1;
        ArrayList arrayList = he9Var.P1;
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
            for (int i2 = 0; i2 < ag9Var.getChildCount(); i2++) {
                View childAt = ag9Var.getChildAt(i2);
                if (childAt instanceof zba) {
                    zba zbaVar = (zba) childAt;
                    if (arrayList2.contains(zbaVar.getBoost())) {
                        sva svaVar = zbaVar.e;
                        og0 og0Var = zbaVar.d;
                        int i3 = zbaVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            zbaVar.setSubtitle(fi6.a0(null, null, 2131753581, zba.f((i3 * 1000) - System.currentTimeMillis())));
                            og0Var.setAlpha(0.65f);
                            svaVar.setAlpha(0.65f);
                            zbaVar.i(false, 0.3f);
                        } else {
                            zbaVar.setSubtitle(fi6.a0(null, null, 2131753648, fi6.D0().n0().format(new Date(zbaVar.K.expires * 1000))));
                            if (og0Var.getAlpha() < 1.0f) {
                                og0Var.animate().alpha(1.0f).start();
                                svaVar.animate().alpha(1.0f).start();
                                zbaVar.i(true, 1.0f);
                            } else {
                                og0Var.setAlpha(1.0f);
                                svaVar.setAlpha(1.0f);
                                zbaVar.i(false, 1.0f);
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
