package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class v10 extends qn {
    public final byte b;
    public final Object c;

    public v10(ayc aycVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = aycVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                i20 i20Var = (i20) obj2;
                i20Var.K2 = f;
                qoa titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(gl.M(-52.0f) * f3);
                backButton.setTranslationX(gl.M(-52.0f) * f3);
                r7 r7Var = i20Var.e2;
                if (r7Var != null && r7Var.getSearchContainer() != null) {
                    r7Var.getSearchContainer().setClipChildren(false);
                    r7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = r7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (gl.P1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, gl.M(f2), 0);
                    FrameLayout searchContainer2 = r7Var.getSearchContainer();
                    if (gl.P1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((gl.M(-52.0f) * f3) + gl.M(f4));
                    if (r7Var.getSearchClearButton() != null) {
                        r7Var.getSearchClearButton().setTranslationX(gl.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(gl.S1(0.6f, 1.0f, f));
                backButton.setScaleY(gl.S1(0.6f, 1.0f, f));
                backButton.setAlpha(gl.S1(0.0f, 1.0f, f));
                i20Var.b.invalidate();
                return;
            case 1:
                cv1.Cd = f;
                cv1 cv1Var = (cv1) obj2;
                ColorMatrix colorMatrix = cv1Var.j7;
                colorMatrix.setSaturation(f);
                cv1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                ex2 ex2Var = (ex2) obj;
                ex2 ex2Var2 = (ex2) obj2;
                ex2Var2.i0 = f;
                ex2Var2.invalidate();
                return;
            case 3:
                ch4 ch4Var = (ch4) obj2;
                ch4Var.y0 = f;
                int i = ch4Var.W;
                kqb kqbVar = ch4Var.a;
                ch4Var.V.setColor(en2.f(f, pqb.v0(i, kqbVar), pqb.v0(ch4Var.e0, kqbVar)));
                fu fuVar = ch4Var.G;
                fuVar.k1();
                fuVar.invalidate();
                ((ch4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                ia8 ia8Var = ((PhotoViewer) obj2).D1;
                if (ia8Var != null) {
                    ia8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                ayc aycVar = (ayc) obj;
                ayc aycVar2 = (ayc) obj2;
                aycVar2.y = f;
                aycVar2.invalidate();
                return;
            default:
                o6d o6dVar = (o6d) obj;
                o6d o6dVar2 = (o6d) obj2;
                o6dVar2.F = f;
                n6d n6dVar = o6dVar2.M;
                if (n6dVar != null) {
                    n6dVar.b(f);
                }
                o6dVar2.invalidate();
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
                return Float.valueOf(cv1.Cd);
            case 2:
                ex2 ex2Var = (ex2) obj;
                return Float.valueOf(((ex2) obj2).i0);
            case 3:
                ch4 ch4Var = (ch4) obj;
                return Float.valueOf(((ch4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                ayc aycVar = (ayc) obj;
                return Float.valueOf(((ayc) obj2).y);
            default:
                o6d o6dVar = (o6d) obj;
                return Float.valueOf(((o6d) obj2).F);
        }
    }

    public v10(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public v10(o6d o6dVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = o6dVar;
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
