package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class kl3 extends ChatActivityEnterView {
    public final an3 A9;

    public kl3(an3 an3Var, Activity activity, tm3 tm3Var) {
        super(activity, tm3Var, null, false, null);
        this.A9 = an3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            an3 an3Var = this.A9;
            Activity parentActivity = an3Var.getParentActivity();
            i = ((e) an3Var).classGuid;
            nm.a3(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        an3 an3Var = this.A9;
        int i = an3Var.X0;
        kl3 kl3Var = an3Var.G1;
        if (kl3Var == null) {
            fieldText = "";
        } else {
            fieldText = kl3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        an3 an3Var = this.A9;
        ArrayList arrayList = an3Var.N2;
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
            long Q1 = an3Var.getMessagesController().Q1(longValue);
            if (Q1 <= 0 && longValue > 0) {
                Q1 = gj3.j(an3Var.getMessagesController().R2(longValue));
            }
            j += Q1;
        }
        return j;
    }

    @Override
    public final void l1(float f) {
        an3 an3Var = this.A9;
        an3Var.D1.setInputBubbleHeight(f);
        an3Var.V2();
        an3Var.W2();
    }
}
