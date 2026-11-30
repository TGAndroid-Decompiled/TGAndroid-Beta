package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ni3 extends ChatActivityEnterView {
    public final gk3 Y7;

    public ni3(gk3 gk3Var, Activity activity, zj3 zj3Var) {
        super(activity, zj3Var, null, false, null);
        this.Y7 = gk3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            gk3 gk3Var = this.Y7;
            Activity parentActivity = gk3Var.getParentActivity();
            i = ((e) gk3Var).classGuid;
            hl.W2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void f1(float f) {
        gk3 gk3Var = this.Y7;
        gk3Var.A1.setInputBubbleHeight(f);
        gk3Var.N2();
        gk3Var.O2();
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        gk3 gk3Var = this.Y7;
        int i = gk3Var.U0;
        ni3 ni3Var = gk3Var.D1;
        if (ni3Var == null) {
            fieldText = "";
        } else {
            fieldText = ni3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        gk3 gk3Var = this.Y7;
        ArrayList arrayList = gk3Var.K2;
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
            long M1 = gk3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = ig3.j(gk3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
