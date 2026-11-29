package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ij3 extends ChatActivityEnterView {
    public final bl3 g8;

    public ij3(bl3 bl3Var, Activity activity, uk3 uk3Var) {
        super(activity, uk3Var, null, false, null);
        this.g8 = bl3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            bl3 bl3Var = this.g8;
            Activity parentActivity = bl3Var.getParentActivity();
            i = ((e) bl3Var).classGuid;
            hm.V2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        bl3 bl3Var = this.g8;
        int i = bl3Var.U0;
        ij3 ij3Var = bl3Var.D1;
        if (ij3Var == null) {
            fieldText = "";
        } else {
            fieldText = ij3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        bl3 bl3Var = this.g8;
        ArrayList arrayList = bl3Var.K2;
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
            long N1 = bl3Var.getMessagesController().N1(longValue);
            if (N1 <= 0 && longValue > 0) {
                N1 = fh3.j(bl3Var.getMessagesController().Q2(longValue));
            }
            j += N1;
        }
        return j;
    }

    @Override
    public final void h1(float f) {
        bl3 bl3Var = this.g8;
        bl3Var.A1.setInputBubbleHeight(f);
        bl3Var.O2();
        bl3Var.P2();
    }
}
