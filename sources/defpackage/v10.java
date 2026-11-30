package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class v10 extends rn {
    public final byte b;
    public final Object c;

    public v10(szc szcVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = szcVar;
    }

    @Override
    public final void b(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                i20 i20Var = (i20) obj2;
                i20Var.K2 = f;
                xpa titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(hl.M(-52.0f) * f3);
                backButton.setTranslationX(hl.M(-52.0f) * f3);
                r7 r7Var = i20Var.e2;
                if (r7Var != null && r7Var.getSearchContainer() != null) {
                    r7Var.getSearchContainer().setClipChildren(false);
                    r7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = r7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (hl.P1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, hl.M(f2), 0);
                    FrameLayout searchContainer2 = r7Var.getSearchContainer();
                    if (hl.P1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((hl.M(-52.0f) * f3) + hl.M(f4));
                    if (r7Var.getSearchClearButton() != null) {
                        r7Var.getSearchClearButton().setTranslationX(hl.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(hl.S1(0.6f, 1.0f, f));
                backButton.setScaleY(hl.S1(0.6f, 1.0f, f));
                backButton.setAlpha(hl.S1(0.0f, 1.0f, f));
                i20Var.b.invalidate();
                return;
            case 1:
                cv1.Fd = f;
                cv1 cv1Var = (cv1) obj2;
                ColorMatrix colorMatrix = cv1Var.j7;
                colorMatrix.setSaturation(f);
                cv1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                gx2 gx2Var = (gx2) obj;
                gx2 gx2Var2 = (gx2) obj2;
                gx2Var2.i0 = f;
                gx2Var2.invalidate();
                return;
            case 3:
                ih4 ih4Var = (ih4) obj2;
                ih4Var.y0 = f;
                int i = ih4Var.W;
                trb trbVar = ih4Var.a;
                ih4Var.V.setColor(fn2.f(f, xrb.v0(i, trbVar), xrb.v0(ih4Var.e0, trbVar)));
                fu fuVar = ih4Var.G;
                fuVar.k1();
                fuVar.invalidate();
                ((ih4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                pb8 pb8Var = ((PhotoViewer) obj2).D1;
                if (pb8Var != null) {
                    pb8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                szc szcVar = (szc) obj;
                szc szcVar2 = (szc) obj2;
                szcVar2.y = f;
                szcVar2.invalidate();
                return;
            default:
                g8d g8dVar = (g8d) obj;
                g8d g8dVar2 = (g8d) obj2;
                g8dVar2.F = f;
                f8d f8dVar = g8dVar2.M;
                if (f8dVar != null) {
                    f8dVar.b(f);
                }
                g8dVar2.invalidate();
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
                return Float.valueOf(((i20) obj2).K2);
            case 1:
                return Float.valueOf(cv1.Fd);
            case 2:
                gx2 gx2Var = (gx2) obj;
                return Float.valueOf(((gx2) obj2).i0);
            case 3:
                ih4 ih4Var = (ih4) obj;
                return Float.valueOf(((ih4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                szc szcVar = (szc) obj;
                return Float.valueOf(((szc) obj2).y);
            default:
                g8d g8dVar = (g8d) obj;
                return Float.valueOf(((g8d) obj2).F);
        }
    }

    public v10(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public v10(g8d g8dVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = g8dVar;
    }

    public v10(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public v10(cv1 cv1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = cv1Var;
    }

    public v10(i20 i20Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = i20Var;
    }
}
