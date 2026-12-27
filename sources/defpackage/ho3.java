package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ho3 extends ChatActivityEnterView {
    public final zp3 A9;

    public ho3(zp3 zp3Var, Activity activity, sp3 sp3Var) {
        super(activity, sp3Var, null, false, null);
        this.A9 = zp3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            zp3 zp3Var = this.A9;
            an.a3(zp3Var.getParentActivity(), zp3.o2(zp3Var));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        zp3 zp3Var = this.A9;
        int i = zp3Var.X0;
        ho3 ho3Var = zp3Var.G1;
        if (ho3Var == null) {
            fieldText = "";
        } else {
            fieldText = ho3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        zp3 zp3Var = this.A9;
        ArrayList arrayList = zp3Var.N2;
        if (arrayList == null) {
            return 0L;
        }
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            long Q1 = zp3Var.getMessagesController().Q1(longValue);
            if (Q1 <= 0 && longValue > 0) {
                Q1 = dm3.j(zp3Var.getMessagesController().T2(longValue));
            }
            j += Q1;
        }
        return j;
    }

    @Override
    public final void l1(float f) {
        zp3 zp3Var = this.A9;
        zp3Var.D1.setInputBubbleHeight(f);
        zp3Var.V2();
        zp3Var.W2();
    }
}
