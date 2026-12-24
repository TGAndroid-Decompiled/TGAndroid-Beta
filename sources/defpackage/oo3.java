package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class oo3 extends ChatActivityEnterView {
    public final gq3 A9;

    public oo3(gq3 gq3Var, Activity activity, zp3 zp3Var) {
        super(activity, zp3Var, null, false, null);
        this.A9 = gq3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            gq3 gq3Var = this.A9;
            Activity parentActivity = gq3Var.getParentActivity();
            i = ((e) gq3Var).classGuid;
            cn.Z2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        gq3 gq3Var = this.A9;
        int i = gq3Var.X0;
        oo3 oo3Var = gq3Var.G1;
        if (oo3Var == null) {
            fieldText = "";
        } else {
            fieldText = oo3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        gq3 gq3Var = this.A9;
        ArrayList arrayList = gq3Var.N2;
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
            long P1 = gq3Var.getMessagesController().P1(longValue);
            if (P1 <= 0 && longValue > 0) {
                P1 = km3.j(gq3Var.getMessagesController().S2(longValue));
            }
            j += P1;
        }
        return j;
    }

    @Override
    public final void l1(float f) {
        gq3 gq3Var = this.A9;
        gq3Var.D1.setInputBubbleHeight(f);
        gq3Var.V2();
        gq3Var.W2();
    }
}
