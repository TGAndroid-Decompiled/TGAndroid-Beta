package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class ilb {
    public float b;
    public sna d;
    public ImageReceiver e;
    public he8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static glb b(tna tnaVar) {
        if (tnaVar == null) {
            return null;
        }
        mf0 imageView = tnaVar.getImageView();
        glb glbVar = new glb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = glbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        glbVar.d = new sna(imageView.getContext(), null, false, 2131231622, tnaVar.E);
        glbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return glbVar;
    }

    public static hlb c(jj3 jj3Var) {
        if (jj3Var != null) {
            ImageReceiver imageReceiver = jj3Var.r;
            if (jj3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                hlb hlbVar = new hlb(jj3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                jj3Var.getRootView().getLocationOnScreen(iArr);
                bm.s1(jj3Var, (ViewGroup) jj3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = hlbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                hlbVar.e = imageReceiver;
                hlbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return hlbVar;
            }
            return null;
        }
        return null;
    }

    public static glb d(gmb gmbVar) {
        bf8 currentPeerView;
        he8 he8Var;
        float x;
        if (gmbVar != null) {
            glb glbVar = new glb(gmbVar, (byte) 1);
            wlb wlbVar = gmbVar.o0;
            if (wlbVar != null && (currentPeerView = wlbVar.getCurrentPeerView()) != null && (he8Var = currentPeerView.D0) != null) {
                ulb ulbVar = gmbVar.s;
                float f = 0.0f;
                if (ulbVar == null) {
                    x = 0.0f;
                } else {
                    x = ulbVar.getX();
                }
                ulb ulbVar2 = gmbVar.s;
                if (ulbVar2 != null) {
                    f = ulbVar2.getY();
                }
                glbVar.c.set(he8Var.getX() + currentPeerView.getX() + gmbVar.Y + x + gmbVar.w.getLeft(), he8Var.getY() + currentPeerView.getY() + gmbVar.X + f + gmbVar.w.getTop(), (((x + gmbVar.Y) + gmbVar.w.getRight()) - (gmbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - he8Var.getRight()), (((f + gmbVar.X) + gmbVar.w.getBottom()) - (gmbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - he8Var.getBottom()));
                glbVar.a = true;
                glbVar.b = bm.M(8.0f);
                bf8 w = gmbVar.w();
                if (w != null) {
                    glbVar.f = w.D0;
                }
                return glbVar;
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
