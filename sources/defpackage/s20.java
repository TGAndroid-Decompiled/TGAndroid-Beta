package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class s20 extends eo {
    public final byte b;
    public final Object c;

    public s20(r1d r1dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = r1dVar;
    }

    @Override
    public final void b(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                f30 f30Var = (f30) obj2;
                f30Var.G2 = f;
                ura titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(ol.M(-52.0f) * f3);
                backButton.setTranslationX(ol.M(-52.0f) * f3);
                r7 r7Var = f30Var.a2;
                if (r7Var != null && r7Var.getSearchContainer() != null) {
                    r7Var.getSearchContainer().setClipChildren(false);
                    r7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = r7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (ol.P1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, ol.M(f2), 0);
                    FrameLayout searchContainer2 = r7Var.getSearchContainer();
                    if (ol.P1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((ol.M(-52.0f) * f3) + ol.M(f4));
                    if (r7Var.getSearchClearButton() != null) {
                        r7Var.getSearchClearButton().setTranslationX(ol.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(ol.S1(0.6f, 1.0f, f));
                backButton.setScaleY(ol.S1(0.6f, 1.0f, f));
                backButton.setAlpha(ol.S1(0.0f, 1.0f, f));
                f30Var.b.invalidate();
                return;
            case 1:
                bw1.Fd = f;
                bw1 bw1Var = (bw1) obj2;
                ColorMatrix colorMatrix = bw1Var.j7;
                colorMatrix.setSaturation(f);
                bw1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                sy2 sy2Var = (sy2) obj;
                sy2 sy2Var2 = (sy2) obj2;
                sy2Var2.i0 = f;
                sy2Var2.invalidate();
                return;
            case 3:
                aj4 aj4Var = (aj4) obj2;
                aj4Var.y0 = f;
                int i = aj4Var.W;
                stb stbVar = aj4Var.a;
                aj4Var.V.setColor(lo2.f(f, xtb.v0(i, stbVar), xtb.v0(aj4Var.e0, stbVar)));
                ru ruVar = aj4Var.G;
                ruVar.m1();
                ruVar.invalidate();
                ((aj4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                kd8 kd8Var = ((PhotoViewer) obj2).D1;
                if (kd8Var != null) {
                    kd8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                r1d r1dVar = (r1d) obj;
                r1d r1dVar2 = (r1d) obj2;
                r1dVar2.y = f;
                r1dVar2.invalidate();
                return;
            default:
                jad jadVar = (jad) obj;
                jad jadVar2 = (jad) obj2;
                jadVar2.F = f;
                iad iadVar = jadVar2.M;
                if (iadVar != null) {
                    iadVar.b(f);
                }
                jadVar2.invalidate();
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
                return Float.valueOf(((f30) obj2).G2);
            case 1:
                return Float.valueOf(bw1.Fd);
            case 2:
                sy2 sy2Var = (sy2) obj;
                return Float.valueOf(((sy2) obj2).i0);
            case 3:
                aj4 aj4Var = (aj4) obj;
                return Float.valueOf(((aj4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                r1d r1dVar = (r1d) obj;
                return Float.valueOf(((r1d) obj2).y);
            default:
                jad jadVar = (jad) obj;
                return Float.valueOf(((jad) obj2).F);
        }
    }

    public s20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public s20(jad jadVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = jadVar;
    }

    public s20(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public s20(bw1 bw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = bw1Var;
    }

    public s20(f30 f30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = f30Var;
    }
}
