package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class m79 extends CountDownTimer {
    public final r79 a;

    public m79(r79 r79Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = r79Var;
    }

    @Override
    public final void onTick(long j) {
        r79 r79Var = this.a;
        l99 l99Var = r79Var.n1;
        ArrayList arrayList = r79Var.T1;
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
            for (int i2 = 0; i2 < l99Var.getChildCount(); i2++) {
                View childAt = l99Var.getChildAt(i2);
                if (childAt instanceof p5a) {
                    p5a p5aVar = (p5a) childAt;
                    if (arrayList2.contains(p5aVar.getBoost())) {
                        qoa qoaVar = p5aVar.e;
                        ff0 ff0Var = p5aVar.d;
                        int i3 = p5aVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            p5aVar.setSubtitle(sc6.a0(null, null, 2131753579, p5a.f((i3 * 1000) - System.currentTimeMillis())));
                            ff0Var.setAlpha(0.65f);
                            qoaVar.setAlpha(0.65f);
                            p5aVar.i(false, 0.3f);
                        } else {
                            p5aVar.setSubtitle(sc6.a0(null, null, 2131753646, sc6.D0().n0().format(new Date(p5aVar.K.expires * 1000))));
                            if (ff0Var.getAlpha() < 1.0f) {
                                ff0Var.animate().alpha(1.0f).start();
                                qoaVar.animate().alpha(1.0f).start();
                                p5aVar.i(true, 1.0f);
                            } else {
                                ff0Var.setAlpha(1.0f);
                                qoaVar.setAlpha(1.0f);
                                p5aVar.i(false, 1.0f);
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
