package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class gj3 extends ChatActivityEnterView {
    public final yk3 Y7;

    public gj3(yk3 yk3Var, Activity activity, rk3 rk3Var) {
        super(activity, rk3Var, null, false, null);
        this.Y7 = yk3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            yk3 yk3Var = this.Y7;
            gl.W2(yk3Var.getParentActivity(), yk3.h2(yk3Var));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void f1(float f) {
        yk3 yk3Var = this.Y7;
        yk3Var.A1.setInputBubbleHeight(f);
        yk3Var.N2();
        yk3Var.O2();
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        yk3 yk3Var = this.Y7;
        int i = yk3Var.U0;
        gj3 gj3Var = yk3Var.D1;
        if (gj3Var == null) {
            fieldText = "";
        } else {
            fieldText = gj3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        yk3 yk3Var = this.Y7;
        ArrayList arrayList = yk3Var.K2;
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
            long M1 = yk3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = bh3.j(yk3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
