package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jl3 extends ChatActivityEnterView {
    public final zm3 A9;

    public jl3(zm3 zm3Var, Activity activity, sm3 sm3Var) {
        super(activity, sm3Var, null, false, null);
        this.A9 = zm3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            zm3 zm3Var = this.A9;
            nm.a3(zm3Var.getParentActivity(), zm3.o2(zm3Var));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        zm3 zm3Var = this.A9;
        int i = zm3Var.X0;
        jl3 jl3Var = zm3Var.G1;
        if (jl3Var == null) {
            fieldText = "";
        } else {
            fieldText = jl3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        zm3 zm3Var = this.A9;
        ArrayList arrayList = zm3Var.N2;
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
            long Q1 = zm3Var.getMessagesController().Q1(longValue);
            if (Q1 <= 0 && longValue > 0) {
                Q1 = fj3.j(zm3Var.getMessagesController().T2(longValue));
            }
            j += Q1;
        }
        return j;
    }

    @Override
    public final void l1(float f) {
        zm3 zm3Var = this.A9;
        zm3Var.D1.setInputBubbleHeight(f);
        zm3Var.V2();
        zm3Var.W2();
    }
}
