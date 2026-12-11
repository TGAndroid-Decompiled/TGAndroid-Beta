package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class ad9 extends CountDownTimer {
    public final fd9 a;

    public ad9(fd9 fd9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = fd9Var;
    }

    @Override
    public final void onTick(long j) {
        fd9 fd9Var = this.a;
        ye9 ye9Var = fd9Var.j1;
        ArrayList arrayList = fd9Var.P1;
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
            for (int i2 = 0; i2 < ye9Var.getChildCount(); i2++) {
                View childAt = ye9Var.getChildAt(i2);
                if (childAt instanceof vaa) {
                    vaa vaaVar = (vaa) childAt;
                    if (arrayList2.contains(vaaVar.getBoost())) {
                        kua kuaVar = vaaVar.e;
                        ng0 ng0Var = vaaVar.d;
                        int i3 = vaaVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            vaaVar.setSubtitle(jh6.a0(null, null, 2131753581, vaa.f((i3 * 1000) - System.currentTimeMillis())));
                            ng0Var.setAlpha(0.65f);
                            kuaVar.setAlpha(0.65f);
                            vaaVar.i(false, 0.3f);
                        } else {
                            vaaVar.setSubtitle(jh6.a0(null, null, 2131753648, jh6.D0().n0().format(new Date(vaaVar.K.expires * 1000))));
                            if (ng0Var.getAlpha() < 1.0f) {
                                ng0Var.animate().alpha(1.0f).start();
                                kuaVar.animate().alpha(1.0f).start();
                                vaaVar.i(true, 1.0f);
                            } else {
                                ng0Var.setAlpha(1.0f);
                                kuaVar.setAlpha(1.0f);
                                vaaVar.i(false, 1.0f);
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
