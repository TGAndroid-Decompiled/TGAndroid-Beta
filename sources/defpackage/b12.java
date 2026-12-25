package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class b12 implements v65 {
    public final byte a;
    public final c b;
    public final FrameLayout c;

    public b12(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override
    public final void b(Canvas canvas) {
        byte b = this.a;
        tt1 tt1Var = null;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                j5b j5bVar = chatActivityEnterView.e2;
                j5bVar.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                Drawable backgroundImage = j5bVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                wx1 wx1Var = chatActivityEnterView.H3;
                if (wx1Var != null) {
                    tt1Var = wx1Var.E0;
                }
                if (tt1Var != null && tt1Var.getWidth() > 0) {
                    canvas.translate(tt1Var.getX(), tt1Var.getY());
                    tt1Var.draw(canvas);
                }
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                j5b j5bVar2 = chatActivityEnterView2.e2;
                j5bVar2.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr4[0] - iArr3[0], iArr4[1] - iArr3[1]);
                Drawable backgroundImage2 = j5bVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                wx1 wx1Var2 = chatActivityEnterView2.H3;
                if (wx1Var2 != null) {
                    tt1Var = wx1Var2.E0;
                }
                if (tt1Var != null && tt1Var.getWidth() > 0) {
                    canvas.translate(tt1Var.getX(), tt1Var.getY());
                    tt1Var.draw(canvas);
                }
                canvas.restore();
                return;
        }
    }
}
