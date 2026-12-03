package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class dz1 implements iz4 {
    public final byte a;
    public final c b;
    public final FrameLayout c;

    public dz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override
    public final void a(Canvas canvas) {
        byte b = this.a;
        xr1 xr1Var = null;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                psa psaVar = chatActivityEnterView.b2;
                psaVar.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                Drawable backgroundImage = psaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                cw1 cw1Var = chatActivityEnterView.E3;
                if (cw1Var != null) {
                    xr1Var = cw1Var.A0;
                }
                if (xr1Var != null && xr1Var.getWidth() > 0) {
                    canvas.translate(xr1Var.getX(), xr1Var.getY());
                    xr1Var.draw(canvas);
                }
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                psa psaVar2 = chatActivityEnterView2.b2;
                psaVar2.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr4[0] - iArr3[0], iArr4[1] - iArr3[1]);
                Drawable backgroundImage2 = psaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                cw1 cw1Var2 = chatActivityEnterView2.E3;
                if (cw1Var2 != null) {
                    xr1Var = cw1Var2.A0;
                }
                if (xr1Var != null && xr1Var.getWidth() > 0) {
                    canvas.translate(xr1Var.getX(), xr1Var.getY());
                    xr1Var.draw(canvas);
                }
                canvas.restore();
                return;
        }
    }
}
