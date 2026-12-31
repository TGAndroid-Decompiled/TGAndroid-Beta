package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class jeb {
    public float b;
    public dia d;
    public ImageReceiver e;
    public eb8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static heb b(eia eiaVar) {
        if (eiaVar == null) {
            return null;
        }
        wf0 imageView = eiaVar.getImageView();
        heb hebVar = new heb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = hebVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        hebVar.d = new dia(imageView.getContext(), null, false, 2131231625, eiaVar.H);
        hebVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return hebVar;
    }

    public static ieb c(ii3 ii3Var) {
        if (ii3Var != null) {
            ImageReceiver imageReceiver = ii3Var.r;
            if (ii3Var.getRootView() != null) {
                float f = imageReceiver.Q0;
                ieb iebVar = new ieb(ii3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                ii3Var.getRootView().getLocationOnScreen(iArr);
                pm.t1(ii3Var, (ViewGroup) ii3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.O0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.P0;
                RectF rectF = iebVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                iebVar.e = imageReceiver;
                iebVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return iebVar;
            }
            return null;
        }
        return null;
    }

    public static heb d(efb efbVar) {
        xb8 currentPeerView;
        eb8 eb8Var;
        float x;
        if (efbVar != null) {
            heb hebVar = new heb(efbVar, (byte) 1);
            veb vebVar = efbVar.r0;
            if (vebVar != null && (currentPeerView = vebVar.getCurrentPeerView()) != null && (eb8Var = currentPeerView.G0) != null) {
                teb tebVar = efbVar.s;
                float f = 0.0f;
                if (tebVar == null) {
                    x = 0.0f;
                } else {
                    x = tebVar.getX();
                }
                teb tebVar2 = efbVar.s;
                if (tebVar2 != null) {
                    f = tebVar2.getY();
                }
                hebVar.c.set(eb8Var.getX() + currentPeerView.getX() + efbVar.b0 + x + efbVar.w.getLeft(), eb8Var.getY() + currentPeerView.getY() + efbVar.a0 + f + efbVar.w.getTop(), (((x + efbVar.b0) + efbVar.w.getRight()) - (efbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - eb8Var.getRight()), (((f + efbVar.a0) + efbVar.w.getBottom()) - (efbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - eb8Var.getBottom()));
                hebVar.a = true;
                hebVar.b = pm.M(8.0f);
                xb8 x2 = efbVar.x();
                if (x2 != null) {
                    hebVar.f = x2.G0;
                }
                return hebVar;
            }
            return null;
        }
        return null;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
