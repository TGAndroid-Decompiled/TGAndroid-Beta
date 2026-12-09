package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class d30 extends ro {
    public final byte b;
    public final Object c;

    public d30(j4d j4dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = j4dVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                q30 q30Var = (q30) obj2;
                q30Var.G2 = f;
                qua titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(bm.M(-52.0f) * f3);
                backButton.setTranslationX(bm.M(-52.0f) * f3);
                t7 t7Var = q30Var.a2;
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
                q30Var.b.invalidate();
                return;
            case 1:
                kw1.Nd = f;
                kw1 kw1Var = (kw1) obj2;
                ColorMatrix colorMatrix = kw1Var.j7;
                colorMatrix.setSaturation(f);
                kw1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                cz2 cz2Var = (cz2) obj;
                cz2 cz2Var2 = (cz2) obj2;
                cz2Var2.i0 = f;
                cz2Var2.invalidate();
                return;
            case 3:
                rj4 rj4Var = (rj4) obj2;
                rj4Var.y0 = f;
                int i = rj4Var.W;
                iwb iwbVar = rj4Var.a;
                rj4Var.V.setColor(vo2.f(f, nwb.w0(i, iwbVar), nwb.w0(rj4Var.e0, iwbVar)));
                cv cvVar = rj4Var.G;
                cvVar.m1();
                cvVar.invalidate();
                ((rj4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                eg8 eg8Var = ((PhotoViewer) obj2).D1;
                if (eg8Var != null) {
                    eg8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                j4d j4dVar = (j4d) obj;
                j4d j4dVar2 = (j4d) obj2;
                j4dVar2.y = f;
                j4dVar2.invalidate();
                return;
            default:
                wcd wcdVar = (wcd) obj;
                wcd wcdVar2 = (wcd) obj2;
                wcdVar2.F = f;
                vcd vcdVar = wcdVar2.M;
                if (vcdVar != null) {
                    vcdVar.b(f);
                }
                wcdVar2.invalidate();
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
                return Float.valueOf(((q30) obj2).G2);
            case 1:
                return Float.valueOf(kw1.Nd);
            case 2:
                cz2 cz2Var = (cz2) obj;
                return Float.valueOf(((cz2) obj2).i0);
            case 3:
                rj4 rj4Var = (rj4) obj;
                return Float.valueOf(((rj4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                j4d j4dVar = (j4d) obj;
                return Float.valueOf(((j4d) obj2).y);
            default:
                wcd wcdVar = (wcd) obj;
                return Float.valueOf(((wcd) obj2).F);
        }
    }

    public d30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public d30(wcd wcdVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = wcdVar;
    }

    public d30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public d30(kw1 kw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = kw1Var;
    }

    public d30(q30 q30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = q30Var;
    }
}
