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

    public t20(r1d r1dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = r1dVar;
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
                ura titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(pl.M(-52.0f) * f3);
                backButton.setTranslationX(pl.M(-52.0f) * f3);
                r7 r7Var = g30Var.a2;
                if (r7Var != null && r7Var.getSearchContainer() != null) {
                    r7Var.getSearchContainer().setClipChildren(false);
                    r7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = r7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (pl.Q1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, pl.M(f2), 0);
                    FrameLayout searchContainer2 = r7Var.getSearchContainer();
                    if (pl.Q1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((pl.M(-52.0f) * f3) + pl.M(f4));
                    if (r7Var.getSearchClearButton() != null) {
                        r7Var.getSearchClearButton().setTranslationX(pl.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(pl.T1(0.6f, 1.0f, f));
                backButton.setScaleY(pl.T1(0.6f, 1.0f, f));
                backButton.setAlpha(pl.T1(0.0f, 1.0f, f));
                g30Var.b.invalidate();
                return;
            case 1:
                cw1.Id = f;
                cw1 cw1Var = (cw1) obj2;
                ColorMatrix colorMatrix = cw1Var.j7;
                colorMatrix.setSaturation(f);
                cw1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                ty2 ty2Var = (ty2) obj;
                ty2 ty2Var2 = (ty2) obj2;
                ty2Var2.i0 = f;
                ty2Var2.invalidate();
                return;
            case 3:
                aj4 aj4Var = (aj4) obj2;
                aj4Var.y0 = f;
                int i = aj4Var.W;
                stb stbVar = aj4Var.a;
                aj4Var.V.setColor(mo2.f(f, wtb.v0(i, stbVar), wtb.v0(aj4Var.e0, stbVar)));
                su suVar = aj4Var.G;
                suVar.m1();
                suVar.invalidate();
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
                iad iadVar = (iad) obj;
                iad iadVar2 = (iad) obj2;
                iadVar2.F = f;
                had hadVar = iadVar2.M;
                if (hadVar != null) {
                    hadVar.b(f);
                }
                iadVar2.invalidate();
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
                return Float.valueOf(cw1.Id);
            case 2:
                ty2 ty2Var = (ty2) obj;
                return Float.valueOf(((ty2) obj2).i0);
            case 3:
                aj4 aj4Var = (aj4) obj;
                return Float.valueOf(((aj4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                r1d r1dVar = (r1d) obj;
                return Float.valueOf(((r1d) obj2).y);
            default:
                iad iadVar = (iad) obj;
                return Float.valueOf(((iad) obj2).F);
        }
    }

    public t20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public t20(iad iadVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = iadVar;
    }

    public t20(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public t20(cw1 cw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = cw1Var;
    }

    public t20(g30 g30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = g30Var;
    }
}
