package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class l40 extends rp {
    public final byte b;
    public final Object c;

    public l40(k2f k2fVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = k2fVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                y40 y40Var = (y40) obj2;
                y40Var.J2 = f;
                i5b titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(an.M(-52.0f) * f3);
                backButton.setTranslationX(an.M(-52.0f) * f3);
                t7 t7Var = y40Var.d2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = t7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (an.S1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, an.M(f2), 0);
                    FrameLayout searchContainer2 = t7Var.getSearchContainer();
                    if (an.S1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((an.M(-52.0f) * f3) + an.M(f4));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(an.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(an.V1(0.6f, 1.0f, f));
                backButton.setScaleY(an.V1(0.6f, 1.0f, f));
                backButton.setAlpha(an.V1(0.0f, 1.0f, f));
                y40Var.b.invalidate();
                return;
            case 1:
                rx1.Zd = f;
                rx1 rx1Var = (rx1) obj2;
                ColorMatrix colorMatrix = rx1Var.o7;
                colorMatrix.setSaturation(f);
                rx1Var.n7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                l13 l13Var = (l13) obj;
                l13 l13Var2 = (l13) obj2;
                l13Var2.l0 = f;
                l13Var2.invalidate();
                return;
            case 3:
                so4 so4Var = (so4) obj2;
                so4Var.B0 = f;
                int i = so4Var.c0;
                krd krdVar = so4Var.a;
                so4Var.b0.setColor(gr2.f(f, ord.u0(i, krdVar), ord.u0(so4Var.h0, krdVar)));
                cw cwVar = so4Var.J;
                cwVar.n1();
                cwVar.invalidate();
                ((so4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                bp8 bp8Var = ((PhotoViewer) obj2).G1;
                if (bp8Var != null) {
                    bp8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                k2f k2fVar = (k2f) obj;
                k2f k2fVar2 = (k2f) obj2;
                k2fVar2.H = f;
                k2fVar2.invalidate();
                return;
            default:
                abf abfVar = (abf) obj;
                abf abfVar2 = (abf) obj2;
                abfVar2.I = f;
                zaf zafVar = abfVar2.P;
                if (zafVar != null) {
                    zafVar.b(f);
                }
                abfVar2.invalidate();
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
                return Float.valueOf(((y40) obj2).J2);
            case 1:
                return Float.valueOf(rx1.Zd);
            case 2:
                l13 l13Var = (l13) obj;
                return Float.valueOf(((l13) obj2).l0);
            case 3:
                so4 so4Var = (so4) obj;
                return Float.valueOf(((so4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                k2f k2fVar = (k2f) obj;
                return Float.valueOf(((k2f) obj2).H);
            default:
                abf abfVar = (abf) obj;
                return Float.valueOf(((abf) obj2).I);
        }
    }

    public l40(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public l40(abf abfVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = abfVar;
    }

    public l40(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public l40(rx1 rx1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = rx1Var;
    }

    public l40(y40 y40Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = y40Var;
    }
}
