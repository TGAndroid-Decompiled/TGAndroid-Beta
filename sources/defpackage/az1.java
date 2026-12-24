package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class az1 implements x15 {
    public final byte a;
    public final c b;
    public final FrameLayout c;

    public az1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override
    public final void b(Canvas canvas) {
        byte b = this.a;
        yr1 yr1Var = null;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                oya oyaVar = chatActivityEnterView.b2;
                oyaVar.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                Drawable backgroundImage = oyaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                zv1 zv1Var = chatActivityEnterView.E3;
                if (zv1Var != null) {
                    yr1Var = zv1Var.B0;
                }
                if (yr1Var != null && yr1Var.getWidth() > 0) {
                    canvas.translate(yr1Var.getX(), yr1Var.getY());
                    yr1Var.draw(canvas);
                }
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                oya oyaVar2 = chatActivityEnterView2.b2;
                oyaVar2.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr4[0] - iArr3[0], iArr4[1] - iArr3[1]);
                Drawable backgroundImage2 = oyaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                zv1 zv1Var2 = chatActivityEnterView2.E3;
                if (zv1Var2 != null) {
                    yr1Var = zv1Var2.B0;
                }
                if (yr1Var != null && yr1Var.getWidth() > 0) {
                    canvas.translate(yr1Var.getX(), yr1Var.getY());
                    yr1Var.draw(canvas);
                }
                canvas.restore();
                return;
        }
    }
}
