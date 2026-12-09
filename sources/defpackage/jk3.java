package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jk3 extends ChatActivityEnterView {
    public final bm3 X7;

    public jk3(bm3 bm3Var, Activity activity, ul3 ul3Var) {
        super(activity, ul3Var, null, false, null);
        this.X7 = bm3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            bm3 bm3Var = this.X7;
            Activity parentActivity = bm3Var.getParentActivity();
            i = ((e) bm3Var).classGuid;
            bm.Y2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void e1(float f) {
        bm3 bm3Var = this.X7;
        bm3Var.A1.setInputBubbleHeight(f);
        bm3Var.N2();
        bm3Var.O2();
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        bm3 bm3Var = this.X7;
        int i = bm3Var.U0;
        jk3 jk3Var = bm3Var.D1;
        if (jk3Var == null) {
            fieldText = "";
        } else {
            fieldText = jk3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        bm3 bm3Var = this.X7;
        ArrayList arrayList = bm3Var.K2;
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
            long M1 = bm3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = gi3.j(bm3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
