package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class n40 extends tp {
    public final byte b;
    public final Object c;

    public n40(djd djdVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = djdVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                a50 a50Var = (a50) obj2;
                a50Var.J2 = f;
                p5b titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(cn.M(-52.0f) * f3);
                backButton.setTranslationX(cn.M(-52.0f) * f3);
                t7 t7Var = a50Var.d2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = t7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (cn.S1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, cn.M(f2), 0);
                    FrameLayout searchContainer2 = t7Var.getSearchContainer();
                    if (cn.S1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((cn.M(-52.0f) * f3) + cn.M(f4));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(cn.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(cn.V1(0.6f, 1.0f, f));
                backButton.setScaleY(cn.V1(0.6f, 1.0f, f));
                backButton.setAlpha(cn.V1(0.0f, 1.0f, f));
                a50Var.b.invalidate();
                return;
            case 1:
                yx1.Yd = f;
                yx1 yx1Var = (yx1) obj2;
                ColorMatrix colorMatrix = yx1Var.n7;
                colorMatrix.setSaturation(f);
                yx1Var.m7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                t13 t13Var = (t13) obj;
                t13 t13Var2 = (t13) obj2;
                t13Var2.l0 = f;
                t13Var2.invalidate();
                return;
            case 3:
                bp4 bp4Var = (bp4) obj2;
                bp4Var.B0 = f;
                int i = bp4Var.c0;
                h8c h8cVar = bp4Var.a;
                bp4Var.b0.setColor(or2.f(f, l8c.u0(i, h8cVar), l8c.u0(bp4Var.h0, h8cVar)));
                ew ewVar = bp4Var.J;
                ewVar.n1();
                ewVar.invalidate();
                ((bp4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                fp8 fp8Var = ((PhotoViewer) obj2).G1;
                if (fp8Var != null) {
                    fp8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                djd djdVar = (djd) obj;
                djd djdVar2 = (djd) obj2;
                djdVar2.H = f;
                djdVar2.invalidate();
                return;
            default:
                urd urdVar = (urd) obj;
                urd urdVar2 = (urd) obj2;
                urdVar2.I = f;
                trd trdVar = urdVar2.P;
                if (trdVar != null) {
                    trdVar.b(f);
                }
                urdVar2.invalidate();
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
                return Float.valueOf(((a50) obj2).J2);
            case 1:
                return Float.valueOf(yx1.Yd);
            case 2:
                t13 t13Var = (t13) obj;
                return Float.valueOf(((t13) obj2).l0);
            case 3:
                bp4 bp4Var = (bp4) obj;
                return Float.valueOf(((bp4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                djd djdVar = (djd) obj;
                return Float.valueOf(((djd) obj2).H);
            default:
                urd urdVar = (urd) obj;
                return Float.valueOf(((urd) obj2).I);
        }
    }

    public n40(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public n40(urd urdVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = urdVar;
    }

    public n40(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public n40(yx1 yx1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = yx1Var;
    }

    public n40(a50 a50Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = a50Var;
    }
}
