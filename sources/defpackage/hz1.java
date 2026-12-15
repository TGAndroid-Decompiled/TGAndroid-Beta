package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class hz1 implements o15 {
    public final byte a;
    public final c b;
    public final FrameLayout c;

    public hz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override
    public final void b(Canvas canvas) {
        byte b = this.a;
        es1 es1Var = null;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                nwa nwaVar = chatActivityEnterView.b2;
                nwaVar.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                Drawable backgroundImage = nwaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                gw1 gw1Var = chatActivityEnterView.E3;
                if (gw1Var != null) {
                    es1Var = gw1Var.A0;
                }
                if (es1Var != null && es1Var.getWidth() > 0) {
                    canvas.translate(es1Var.getX(), es1Var.getY());
                    es1Var.draw(canvas);
                }
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                nwa nwaVar2 = chatActivityEnterView2.b2;
                nwaVar2.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr4[0] - iArr3[0], iArr4[1] - iArr3[1]);
                Drawable backgroundImage2 = nwaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                gw1 gw1Var2 = chatActivityEnterView2.E3;
                if (gw1Var2 != null) {
                    es1Var = gw1Var2.A0;
                }
                if (es1Var != null && es1Var.getWidth() > 0) {
                    canvas.translate(es1Var.getX(), es1Var.getY());
                    es1Var.draw(canvas);
                }
                canvas.restore();
                return;
        }
    }
}
