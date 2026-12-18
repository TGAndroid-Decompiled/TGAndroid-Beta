package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class uz7 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        String M0;
        String str;
        int i;
        ov6 ov6Var = (ov6) view;
        long j = zqcVar.y;
        ov6Var.setDelegate(new o22((rvc) zqcVar.H, j, (byte) 11));
        TLRPC.Chat M02 = ep7.s1(ztc.w0).M0(Long.valueOf(j));
        if (M02 != null && (i = M02.participants_count) > 0) {
            M0 = on6.H(',', "Subscribers", i);
        } else {
            M0 = on6.M0(2131752282, null);
        }
        if (M02 != null) {
            str = M02.title;
        } else {
            str = "";
        }
        ov6Var.c(M02, str, M0, z);
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.y == zqcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        int i2;
        ov6 ov6Var = new ov6(context, 6, 2, true, f6cVar);
        for (int i3 = 0; i3 < ov6Var.getChildCount(); i3++) {
            View childAt = ov6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && on6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = cm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (on6.a0) {
                    i2 = cm.M(2.7f);
                } else {
                    i2 = -cm.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(j6c.c0(j6c.u0(j6c.c6, f6cVar), 1, -1));
            }
        }
        return ov6Var;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.y == zqcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}
