package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
public final class hf9 extends CountDownTimer {
    public final kf9 a;

    public hf9(kf9 kf9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = kf9Var;
    }

    @Override
    public final void onTick(long j) {
        kf9 kf9Var = this.a;
        ch9 ch9Var = kf9Var.m1;
        ArrayList arrayList = kf9Var.S1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fjc fjcVar = (fjc) obj;
            if (fjcVar.cooldown_until_date > 0) {
                arrayList2.add(fjcVar);
            }
            if (fjcVar.cooldown_until_date * 1000 < System.currentTimeMillis()) {
                fjcVar.cooldown_until_date = 0;
            }
        }
        if (!arrayList2.isEmpty()) {
            for (int i2 = 0; i2 < ch9Var.getChildCount(); i2++) {
                View childAt = ch9Var.getChildAt(i2);
                if (childAt instanceof bda) {
                    bda bdaVar = (bda) childAt;
                    if (arrayList2.contains(bdaVar.getBoost())) {
                        bwa bwaVar = bdaVar.e;
                        eh0 eh0Var = bdaVar.d;
                        int i3 = bdaVar.N.cooldown_until_date;
                        if (i3 > 0) {
                            bdaVar.setSubtitle(fj6.a0(null, null, 2131753549, bda.f((i3 * 1000) - System.currentTimeMillis())));
                            eh0Var.setAlpha(0.65f);
                            bwaVar.setAlpha(0.65f);
                            bdaVar.i(false, 0.3f);
                        } else {
                            bdaVar.setSubtitle(fj6.a0(null, null, 2131753616, fj6.D0().n0().format(new Date(bdaVar.N.expires * 1000))));
                            if (eh0Var.getAlpha() < 1.0f) {
                                eh0Var.animate().alpha(1.0f).start();
                                bwaVar.animate().alpha(1.0f).start();
                                bdaVar.i(true, 1.0f);
                            } else {
                                eh0Var.setAlpha(1.0f);
                                bwaVar.setAlpha(1.0f);
                                bdaVar.i(false, 1.0f);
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
