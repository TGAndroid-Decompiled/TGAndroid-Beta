package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class dl9 extends CountDownTimer {
    public final il9 a;

    public dl9(il9 il9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = il9Var;
    }

    @Override
    public final void onTick(long j) {
        il9 il9Var = this.a;
        bn9 bn9Var = il9Var.m1;
        ArrayList arrayList = il9Var.S1;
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
            for (int i2 = 0; i2 < bn9Var.getChildCount(); i2++) {
                View childAt = bn9Var.getChildAt(i2);
                if (childAt instanceof yja) {
                    yja yjaVar = (yja) childAt;
                    if (arrayList2.contains(yjaVar.getBoost())) {
                        t3b t3bVar = yjaVar.e;
                        zg0 zg0Var = yjaVar.d;
                        int i3 = yjaVar.N.cooldown_until_date;
                        if (i3 > 0) {
                            yjaVar.setSubtitle(on6.a0(null, null, 2131753581, yja.f((i3 * 1000) - System.currentTimeMillis())));
                            zg0Var.setAlpha(0.65f);
                            t3bVar.setAlpha(0.65f);
                            yjaVar.i(false, 0.3f);
                        } else {
                            yjaVar.setSubtitle(on6.a0(null, null, 2131753648, on6.D0().n0().format(new Date(yjaVar.N.expires * 1000))));
                            if (zg0Var.getAlpha() < 1.0f) {
                                zg0Var.animate().alpha(1.0f).start();
                                t3bVar.animate().alpha(1.0f).start();
                                yjaVar.i(true, 1.0f);
                            } else {
                                zg0Var.setAlpha(1.0f);
                                t3bVar.setAlpha(1.0f);
                                yjaVar.i(false, 1.0f);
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
