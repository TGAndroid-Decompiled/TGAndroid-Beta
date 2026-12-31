package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class r30 extends gp {
    public final byte b;
    public final Object c;

    public r30(j4g j4gVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = j4gVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                e40 e40Var = (e40) obj2;
                e40Var.J2 = f;
                kpa titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(pm.M(-52.0f) * f3);
                backButton.setTranslationX(pm.M(-52.0f) * f3);
                t7 t7Var = e40Var.d2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = t7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (pm.S1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, pm.M(f2), 0);
                    FrameLayout searchContainer2 = t7Var.getSearchContainer();
                    if (pm.S1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((pm.M(-52.0f) * f3) + pm.M(f4));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(pm.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(pm.V1(0.6f, 1.0f, f));
                backButton.setScaleY(pm.V1(0.6f, 1.0f, f));
                backButton.setAlpha(pm.V1(0.0f, 1.0f, f));
                e40Var.b.invalidate();
                return;
            case 1:
                wu1.Zd = f;
                wu1 wu1Var = (wu1) obj2;
                ColorMatrix colorMatrix = wu1Var.o7;
                colorMatrix.setSaturation(f);
                wu1Var.n7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                dx2 dx2Var = (dx2) obj;
                dx2 dx2Var2 = (dx2) obj2;
                dx2Var2.l0 = f;
                dx2Var2.invalidate();
                return;
            case 3:
                qi4 qi4Var = (qi4) obj2;
                qi4Var.B0 = f;
                int i = qi4Var.c0;
                wue wueVar = qi4Var.a;
                qi4Var.b0.setColor(en2.f(f, ave.u0(i, wueVar), ave.u0(qi4Var.h0, wueVar)));
                pv pvVar = qi4Var.J;
                pvVar.n1();
                pvVar.invalidate();
                ((qi4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                pd8 pd8Var = ((PhotoViewer) obj2).G1;
                if (pd8Var != null) {
                    pd8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                j4g j4gVar = (j4g) obj;
                j4g j4gVar2 = (j4g) obj2;
                j4gVar2.H = f;
                j4gVar2.invalidate();
                return;
            default:
                ucg ucgVar = (ucg) obj;
                ucg ucgVar2 = (ucg) obj2;
                ucgVar2.I = f;
                tcg tcgVar = ucgVar2.P;
                if (tcgVar != null) {
                    tcgVar.b(f);
                }
                ucgVar2.invalidate();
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
                return Float.valueOf(((e40) obj2).J2);
            case 1:
                return Float.valueOf(wu1.Zd);
            case 2:
                dx2 dx2Var = (dx2) obj;
                return Float.valueOf(((dx2) obj2).l0);
            case 3:
                qi4 qi4Var = (qi4) obj;
                return Float.valueOf(((qi4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                j4g j4gVar = (j4g) obj;
                return Float.valueOf(((j4g) obj2).H);
            default:
                ucg ucgVar = (ucg) obj;
                return Float.valueOf(((ucg) obj2).I);
        }
    }

    public r30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public r30(ucg ucgVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = ucgVar;
    }

    public r30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public r30(wu1 wu1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = wu1Var;
    }

    public r30(e40 e40Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = e40Var;
    }
}
