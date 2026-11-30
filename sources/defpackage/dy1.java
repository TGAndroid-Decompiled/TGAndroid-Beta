package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class dy1 implements qx4 {
    public final byte a;
    public final c b;
    public final FrameLayout c;

    public dy1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override
    public final void a(Canvas canvas) {
        byte b = this.a;
        yq1 yq1Var = null;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                rqa rqaVar = chatActivityEnterView.b2;
                rqaVar.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                Drawable backgroundImage = rqaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                cv1 cv1Var = chatActivityEnterView.E3;
                if (cv1Var != null) {
                    yq1Var = cv1Var.A0;
                }
                if (yq1Var != null && yq1Var.getWidth() > 0) {
                    canvas.translate(yq1Var.getX(), yq1Var.getY());
                    yq1Var.draw(canvas);
                }
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                rqa rqaVar2 = chatActivityEnterView2.b2;
                rqaVar2.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr4[0] - iArr3[0], iArr4[1] - iArr3[1]);
                Drawable backgroundImage2 = rqaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                cv1 cv1Var2 = chatActivityEnterView2.E3;
                if (cv1Var2 != null) {
                    yq1Var = cv1Var2.A0;
                }
                if (yq1Var != null && yq1Var.getWidth() > 0) {
                    canvas.translate(yq1Var.getX(), yq1Var.getY());
                    yq1Var.draw(canvas);
                }
                canvas.restore();
                return;
        }
    }
}
