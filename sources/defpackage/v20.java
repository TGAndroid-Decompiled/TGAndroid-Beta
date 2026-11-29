package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class v20 extends so {
    public final byte b;
    public final Object c;

    public v20(kyc kycVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = kycVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                i30 i30Var = (i30) obj2;
                i30Var.K2 = f;
                yoa titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(hm.L(-52.0f) * f3);
                backButton.setTranslationX(hm.L(-52.0f) * f3);
                r7 r7Var = i30Var.e2;
                if (r7Var != null && r7Var.getSearchContainer() != null) {
                    r7Var.getSearchContainer().setClipChildren(false);
                    r7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = r7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (hm.O1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, hm.L(f2), 0);
                    FrameLayout searchContainer2 = r7Var.getSearchContainer();
                    if (hm.O1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((hm.L(-52.0f) * f3) + hm.L(f4));
                    if (r7Var.getSearchClearButton() != null) {
                        r7Var.getSearchClearButton().setTranslationX(hm.L(52.0f) * f3);
                    }
                }
                backButton.setScaleX(hm.R1(0.6f, 1.0f, f));
                backButton.setScaleY(hm.R1(0.6f, 1.0f, f));
                backButton.setAlpha(hm.R1(0.0f, 1.0f, f));
                i30Var.b.invalidate();
                return;
            case 1:
                zv1.Ed = f;
                zv1 zv1Var = (zv1) obj2;
                ColorMatrix colorMatrix = zv1Var.j7;
                colorMatrix.setSaturation(f);
                zv1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                by2 by2Var = (by2) obj;
                by2 by2Var2 = (by2) obj2;
                by2Var2.i0 = f;
                by2Var2.invalidate();
                return;
            case 3:
                kh4 kh4Var = (kh4) obj2;
                kh4Var.y0 = f;
                int i = kh4Var.W;
                wqb wqbVar = kh4Var.a;
                kh4Var.V.setColor(co2.f(f, brb.v0(i, wqbVar), brb.v0(kh4Var.e0, wqbVar)));
                fv fvVar = kh4Var.G;
                fvVar.j1();
                fvVar.invalidate();
                ((kh4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                ta8 ta8Var = ((PhotoViewer) obj2).D1;
                if (ta8Var != null) {
                    ta8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                kyc kycVar = (kyc) obj;
                kyc kycVar2 = (kyc) obj2;
                kycVar2.y = f;
                kycVar2.invalidate();
                return;
            default:
                a7d a7dVar = (a7d) obj;
                a7d a7dVar2 = (a7d) obj2;
                a7dVar2.F = f;
                z6d z6dVar = a7dVar2.M;
                if (z6dVar != null) {
                    z6dVar.b(f);
                }
                a7dVar2.invalidate();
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
                return Float.valueOf(((i30) obj2).K2);
            case 1:
                return Float.valueOf(zv1.Ed);
            case 2:
                by2 by2Var = (by2) obj;
                return Float.valueOf(((by2) obj2).i0);
            case 3:
                kh4 kh4Var = (kh4) obj;
                return Float.valueOf(((kh4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                kyc kycVar = (kyc) obj;
                return Float.valueOf(((kyc) obj2).y);
            default:
                a7d a7dVar = (a7d) obj;
                return Float.valueOf(((a7d) obj2).F);
        }
    }

    public v20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public v20(a7d a7dVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = a7dVar;
    }

    public v20(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public v20(zv1 zv1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = zv1Var;
    }

    public v20(i30 i30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = i30Var;
    }
}
