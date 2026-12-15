package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class c30 extends so {
    public final byte b;
    public final Object c;

    public c30(c6d c6dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = c6dVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                p30 p30Var = (p30) obj2;
                p30Var.G2 = f;
                vva titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(bm.M(-52.0f) * f3);
                backButton.setTranslationX(bm.M(-52.0f) * f3);
                t7 t7Var = p30Var.a2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = t7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (bm.R1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, bm.M(f2), 0);
                    FrameLayout searchContainer2 = t7Var.getSearchContainer();
                    if (bm.R1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((bm.M(-52.0f) * f3) + bm.M(f4));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(bm.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(bm.U1(0.6f, 1.0f, f));
                backButton.setScaleY(bm.U1(0.6f, 1.0f, f));
                backButton.setAlpha(bm.U1(0.0f, 1.0f, f));
                p30Var.b.invalidate();
                return;
            case 1:
                gw1.Qd = f;
                gw1 gw1Var = (gw1) obj2;
                ColorMatrix colorMatrix = gw1Var.j7;
                colorMatrix.setSaturation(f);
                gw1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                mz2 mz2Var = (mz2) obj;
                mz2 mz2Var2 = (mz2) obj2;
                mz2Var2.i0 = f;
                mz2Var2.invalidate();
                return;
            case 3:
                fk4 fk4Var = (fk4) obj2;
                fk4Var.y0 = f;
                int i = fk4Var.W;
                yxb yxbVar = fk4Var.a;
                fk4Var.V.setColor(hp2.f(f, cyb.u0(i, yxbVar), cyb.u0(fk4Var.e0, yxbVar)));
                cv cvVar = fk4Var.G;
                cvVar.m1();
                cvVar.invalidate();
                ((fk4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                ah8 ah8Var = ((PhotoViewer) obj2).D1;
                if (ah8Var != null) {
                    ah8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                c6d c6dVar = (c6d) obj;
                c6d c6dVar2 = (c6d) obj2;
                c6dVar2.E = f;
                c6dVar2.invalidate();
                return;
            default:
                qed qedVar = (qed) obj;
                qed qedVar2 = (qed) obj2;
                qedVar2.F = f;
                ped pedVar = qedVar2.M;
                if (pedVar != null) {
                    pedVar.b(f);
                }
                qedVar2.invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                return Float.valueOf(((p30) obj2).G2);
            case 1:
                return Float.valueOf(gw1.Qd);
            case 2:
                mz2 mz2Var = (mz2) obj;
                return Float.valueOf(((mz2) obj2).i0);
            case 3:
                fk4 fk4Var = (fk4) obj;
                return Float.valueOf(((fk4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                c6d c6dVar = (c6d) obj;
                return Float.valueOf(((c6d) obj2).E);
            default:
                qed qedVar = (qed) obj;
                return Float.valueOf(((qed) obj2).F);
        }
    }

    public c30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public c30(qed qedVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = qedVar;
    }

    public c30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public c30(gw1 gw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = gw1Var;
    }

    public c30(p30 p30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = p30Var;
    }
}
