package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class d12 implements y65 {
    public final byte a;
    public final c b;
    public final FrameLayout c;

    public d12(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override
    public final void b(Canvas canvas) {
        byte b = this.a;
        vt1 vt1Var = null;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                i6b i6bVar = chatActivityEnterView.e2;
                i6bVar.getLocationInWindow(iArr2);
                canvas.save();
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                Drawable backgroundImage = i6bVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                yx1 yx1Var = chatActivityEnterView.H3;
                if (yx1Var != null) {
                    vt1Var = yx1Var.E0;
                }
                if (vt1Var != null && vt1Var.getWidth() > 0) {
                    canvas.translate(vt1Var.getX(), vt1Var.getY());
                    vt1Var.draw(canvas);
                }
                canvas.restore();
                return;
            default:
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                i6b i6bVar2 = chatActivityEnterView2.e2;
                i6bVar2.getLocationInWindow(iArr4);
                canvas.save();
                canvas.translate(iArr4[0] - iArr3[0], iArr4[1] - iArr3[1]);
                Drawable backgroundImage2 = i6bVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                yx1 yx1Var2 = chatActivityEnterView2.H3;
                if (yx1Var2 != null) {
                    vt1Var = yx1Var2.E0;
                }
                if (vt1Var != null && vt1Var.getWidth() > 0) {
                    canvas.translate(vt1Var.getX(), vt1Var.getY());
                    vt1Var.draw(canvas);
                }
                canvas.restore();
                return;
        }
    }
}
