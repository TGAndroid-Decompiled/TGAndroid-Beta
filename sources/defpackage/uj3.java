package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class uj3 extends ChatActivityEnterView {
    public final jl3 A9;

    public uj3(jl3 jl3Var, Activity activity, cl3 cl3Var) {
        super(activity, cl3Var, null, false, null);
        this.A9 = jl3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            jl3 jl3Var = this.A9;
            Activity parentActivity = jl3Var.getParentActivity();
            i = ((e) jl3Var).classGuid;
            pm.a3(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        jl3 jl3Var = this.A9;
        int i = jl3Var.X0;
        uj3 uj3Var = jl3Var.G1;
        if (uj3Var == null) {
            fieldText = "";
        } else {
            fieldText = uj3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        jl3 jl3Var = this.A9;
        ArrayList arrayList = jl3Var.N2;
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
            long Q1 = jl3Var.getMessagesController().Q1(longValue);
            if (Q1 <= 0 && longValue > 0) {
                Q1 = nth.j(jl3Var.getMessagesController().R2(longValue));
            }
            j += Q1;
        }
        return j;
    }

    @Override
    public final void m1(float f) {
        jl3 jl3Var = this.A9;
        jl3Var.D1.setInputBubbleHeight(f);
        jl3Var.V2();
        jl3Var.W2();
    }
}
