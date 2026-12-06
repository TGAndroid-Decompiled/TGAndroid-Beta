package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fk3 extends ChatActivityEnterView {
    public final xl3 X7;

    public fk3(xl3 xl3Var, Activity activity, ql3 ql3Var) {
        super(activity, ql3Var, null, false, null);
        this.X7 = xl3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            xl3 xl3Var = this.X7;
            ul.X2(xl3Var.getParentActivity(), xl3.g2(xl3Var));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void e1(float f) {
        xl3 xl3Var = this.X7;
        xl3Var.A1.setInputBubbleHeight(f);
        xl3Var.N2();
        xl3Var.O2();
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        xl3 xl3Var = this.X7;
        int i = xl3Var.U0;
        fk3 fk3Var = xl3Var.D1;
        if (fk3Var == null) {
            fieldText = "";
        } else {
            fieldText = fk3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        xl3 xl3Var = this.X7;
        ArrayList arrayList = xl3Var.K2;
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
            long M1 = xl3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = ai3.j(xl3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
