package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class ulb {
    public float b;
    public yna d;
    public ImageReceiver e;
    public ne8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static slb b(zna znaVar) {
        if (znaVar == null) {
            return null;
        }
        mf0 imageView = znaVar.getImageView();
        slb slbVar = new slb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = slbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        slbVar.d = new yna(imageView.getContext(), null, false, 2131231622, znaVar.E);
        slbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return slbVar;
    }

    public static tlb c(kj3 kj3Var) {
        if (kj3Var != null) {
            ImageReceiver imageReceiver = kj3Var.r;
            if (kj3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                tlb tlbVar = new tlb(kj3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                kj3Var.getRootView().getLocationOnScreen(iArr);
                bm.s1(kj3Var, (ViewGroup) kj3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = tlbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                tlbVar.e = imageReceiver;
                tlbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return tlbVar;
            }
            return null;
        }
        return null;
    }

    public static slb d(smb smbVar) {
        hf8 currentPeerView;
        ne8 ne8Var;
        float x;
        if (smbVar != null) {
            slb slbVar = new slb(smbVar, (byte) 1);
            imb imbVar = smbVar.o0;
            if (imbVar != null && (currentPeerView = imbVar.getCurrentPeerView()) != null && (ne8Var = currentPeerView.D0) != null) {
                gmb gmbVar = smbVar.s;
                float f = 0.0f;
                if (gmbVar == null) {
                    x = 0.0f;
                } else {
                    x = gmbVar.getX();
                }
                gmb gmbVar2 = smbVar.s;
                if (gmbVar2 != null) {
                    f = gmbVar2.getY();
                }
                slbVar.c.set(ne8Var.getX() + currentPeerView.getX() + smbVar.Y + x + smbVar.w.getLeft(), ne8Var.getY() + currentPeerView.getY() + smbVar.X + f + smbVar.w.getTop(), (((x + smbVar.Y) + smbVar.w.getRight()) - (smbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ne8Var.getRight()), (((f + smbVar.X) + smbVar.w.getBottom()) - (smbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ne8Var.getBottom()));
                slbVar.a = true;
                slbVar.b = bm.M(8.0f);
                hf8 w = smbVar.w();
                if (w != null) {
                    slbVar.f = w.D0;
                }
                return slbVar;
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
