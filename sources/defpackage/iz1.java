package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class iz1 implements v05 {
    public final byte a;
    public final c b;
    public final FrameLayout c;

    public iz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override
    public final void b(Canvas canvas) {
        byte b = this.a;
        fs1 fs1Var = null;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                bva bvaVar = chatActivityEnterView.b2;
                bvaVar.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                Drawable backgroundImage = bvaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                hw1 hw1Var = chatActivityEnterView.E3;
                if (hw1Var != null) {
                    fs1Var = hw1Var.A0;
                }
                if (fs1Var != null && fs1Var.getWidth() > 0) {
                    canvas.translate(fs1Var.getX(), fs1Var.getY());
                    fs1Var.draw(canvas);
                }
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                bva bvaVar2 = chatActivityEnterView2.b2;
                bvaVar2.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr4[0] - iArr3[0], iArr4[1] - iArr3[1]);
                Drawable backgroundImage2 = bvaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                hw1 hw1Var2 = chatActivityEnterView2.E3;
                if (hw1Var2 != null) {
                    fs1Var = hw1Var2.A0;
                }
                if (fs1Var != null && fs1Var.getWidth() > 0) {
                    canvas.translate(fs1Var.getX(), fs1Var.getY());
                    fs1Var.draw(canvas);
                }
                canvas.restore();
                return;
        }
    }
}
