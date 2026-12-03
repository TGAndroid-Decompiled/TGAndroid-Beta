package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ak3 extends ChatActivityEnterView {
    public final sl3 Z7;

    public ak3(sl3 sl3Var, Activity activity, ll3 ll3Var) {
        super(activity, ll3Var, null, false, null);
        this.Z7 = sl3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            sl3 sl3Var = this.Z7;
            pl.X2(sl3Var.getParentActivity(), sl3.i2(sl3Var));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void e1(float f) {
        sl3 sl3Var = this.Z7;
        sl3Var.A1.setInputBubbleHeight(f);
        sl3Var.O2();
        sl3Var.P2();
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        sl3 sl3Var = this.Z7;
        int i = sl3Var.U0;
        ak3 ak3Var = sl3Var.D1;
        if (ak3Var == null) {
            fieldText = "";
        } else {
            fieldText = ak3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        sl3 sl3Var = this.Z7;
        ArrayList arrayList = sl3Var.K2;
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
            long M1 = sl3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = vh3.j(sl3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
