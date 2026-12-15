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

    public c30(g6d g6dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = g6dVar;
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
                yva titleTextView = aVar.getTitleTextView();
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
                gk4 gk4Var = (gk4) obj2;
                gk4Var.y0 = f;
                int i = gk4Var.W;
                cyb cybVar = gk4Var.a;
                gk4Var.V.setColor(hp2.f(f, gyb.u0(i, cybVar), gyb.u0(gk4Var.e0, cybVar)));
                cv cvVar = gk4Var.G;
                cvVar.m1();
                cvVar.invalidate();
                ((gk4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                dh8 dh8Var = ((PhotoViewer) obj2).D1;
                if (dh8Var != null) {
                    dh8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                g6d g6dVar = (g6d) obj;
                g6d g6dVar2 = (g6d) obj2;
                g6dVar2.E = f;
                g6dVar2.invalidate();
                return;
            default:
                ued uedVar = (ued) obj;
                ued uedVar2 = (ued) obj2;
                uedVar2.F = f;
                ted tedVar = uedVar2.M;
                if (tedVar != null) {
                    tedVar.b(f);
                }
                uedVar2.invalidate();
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
                gk4 gk4Var = (gk4) obj;
                return Float.valueOf(((gk4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                g6d g6dVar = (g6d) obj;
                return Float.valueOf(((g6d) obj2).E);
            default:
                ued uedVar = (ued) obj;
                return Float.valueOf(((ued) obj2).F);
        }
    }

    public c30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public c30(ued uedVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = uedVar;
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
