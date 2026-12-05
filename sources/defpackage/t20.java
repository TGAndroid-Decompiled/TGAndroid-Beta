package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class t20 extends fo {
    public final byte b;
    public final Object c;

    public t20(h3d h3dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = h3dVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                g30 g30Var = (g30) obj2;
                g30Var.G2 = f;
                gta titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(pl.M(-52.0f) * f3);
                backButton.setTranslationX(pl.M(-52.0f) * f3);
                s7 s7Var = g30Var.a2;
                if (s7Var != null && s7Var.getSearchContainer() != null) {
                    s7Var.getSearchContainer().setClipChildren(false);
                    s7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = s7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (pl.Q1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, pl.M(f2), 0);
                    FrameLayout searchContainer2 = s7Var.getSearchContainer();
                    if (pl.Q1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((pl.M(-52.0f) * f3) + pl.M(f4));
                    if (s7Var.getSearchClearButton() != null) {
                        s7Var.getSearchClearButton().setTranslationX(pl.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(pl.T1(0.6f, 1.0f, f));
                backButton.setScaleY(pl.T1(0.6f, 1.0f, f));
                backButton.setAlpha(pl.T1(0.0f, 1.0f, f));
                g30Var.b.invalidate();
                return;
            case 1:
                bw1.Nd = f;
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
                kj4 kj4Var = (kj4) obj2;
                kj4Var.y0 = f;
                int i = kj4Var.W;
                hvb hvbVar = kj4Var.a;
                kj4Var.V.setColor(mo2.f(f, lvb.v0(i, hvbVar), lvb.v0(kj4Var.e0, hvbVar)));
                su suVar = kj4Var.G;
                suVar.l1();
                suVar.invalidate();
                ((kj4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                se8 se8Var = ((PhotoViewer) obj2).D1;
                if (se8Var != null) {
                    se8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                h3d h3dVar = (h3d) obj;
                h3d h3dVar2 = (h3d) obj2;
                h3dVar2.y = f;
                h3dVar2.invalidate();
                return;
            default:
                xbd xbdVar = (xbd) obj;
                xbd xbdVar2 = (xbd) obj2;
                xbdVar2.F = f;
                wbd wbdVar = xbdVar2.M;
                if (wbdVar != null) {
                    wbdVar.b(f);
                }
                xbdVar2.invalidate();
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
                return Float.valueOf(((g30) obj2).G2);
            case 1:
                return Float.valueOf(bw1.Nd);
            case 2:
                sy2 sy2Var = (sy2) obj;
                return Float.valueOf(((sy2) obj2).i0);
            case 3:
                kj4 kj4Var = (kj4) obj;
                return Float.valueOf(((kj4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                h3d h3dVar = (h3d) obj;
                return Float.valueOf(((h3d) obj2).y);
            default:
                xbd xbdVar = (xbd) obj;
                return Float.valueOf(((xbd) obj2).F);
        }
    }

    public t20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public t20(xbd xbdVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = xbdVar;
    }

    public t20(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public t20(bw1 bw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = bw1Var;
    }

    public t20(g30 g30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = g30Var;
    }
}
