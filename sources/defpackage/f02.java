package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class f02 implements r55 {
    public final byte a;
    public final c b;
    public final FrameLayout c;

    public f02(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override
    public final void b(Canvas canvas) {
        byte b = this.a;
        xs1 xs1Var = null;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                l4b l4bVar = chatActivityEnterView.e2;
                l4bVar.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                Drawable backgroundImage = l4bVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                zw1 zw1Var = chatActivityEnterView.H3;
                if (zw1Var != null) {
                    xs1Var = zw1Var.D0;
                }
                if (xs1Var != null && xs1Var.getWidth() > 0) {
                    canvas.translate(xs1Var.getX(), xs1Var.getY());
                    xs1Var.draw(canvas);
                }
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                l4b l4bVar2 = chatActivityEnterView2.e2;
                l4bVar2.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr4[0] - iArr3[0], iArr4[1] - iArr3[1]);
                Drawable backgroundImage2 = l4bVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                zw1 zw1Var2 = chatActivityEnterView2.H3;
                if (zw1Var2 != null) {
                    xs1Var = zw1Var2.D0;
                }
                if (xs1Var != null && xs1Var.getWidth() > 0) {
                    canvas.translate(xs1Var.getX(), xs1Var.getY());
                    xs1Var.draw(canvas);
                }
                canvas.restore();
                return;
        }
    }
}
