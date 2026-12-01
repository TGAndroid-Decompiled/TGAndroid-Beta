package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class f20 extends qn {
    public final byte b;
    public final Object c;

    public f20(s0d s0dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = s0dVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                s20 s20Var = (s20) obj2;
                s20Var.G2 = f;
                ara titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(gl.M(-52.0f) * f3);
                backButton.setTranslationX(gl.M(-52.0f) * f3);
                r7 r7Var = s20Var.a2;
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
                s20Var.b.invalidate();
                return;
            case 1:
                ov1.Fd = f;
                ov1 ov1Var = (ov1) obj2;
                ColorMatrix colorMatrix = ov1Var.j7;
                colorMatrix.setSaturation(f);
                ov1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                zx2 zx2Var = (zx2) obj;
                zx2 zx2Var2 = (zx2) obj2;
                zx2Var2.i0 = f;
                zx2Var2.invalidate();
                return;
            case 3:
                fi4 fi4Var = (fi4) obj2;
                fi4Var.y0 = f;
                int i = fi4Var.W;
                vsb vsbVar = fi4Var.a;
                fi4Var.V.setColor(yn2.f(f, zsb.v0(i, vsbVar), zsb.v0(fi4Var.e0, vsbVar)));
                eu euVar = fi4Var.G;
                euVar.l1();
                euVar.invalidate();
                ((fi4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                qc8 qc8Var = ((PhotoViewer) obj2).D1;
                if (qc8Var != null) {
                    qc8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                s0d s0dVar = (s0d) obj;
                s0d s0dVar2 = (s0d) obj2;
                s0dVar2.y = f;
                s0dVar2.invalidate();
                return;
            default:
                g9d g9dVar = (g9d) obj;
                g9d g9dVar2 = (g9d) obj2;
                g9dVar2.F = f;
                f9d f9dVar = g9dVar2.M;
                if (f9dVar != null) {
                    f9dVar.b(f);
                }
                g9dVar2.invalidate();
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
                return Float.valueOf(((s20) obj2).G2);
            case 1:
                return Float.valueOf(ov1.Fd);
            case 2:
                zx2 zx2Var = (zx2) obj;
                return Float.valueOf(((zx2) obj2).i0);
            case 3:
                fi4 fi4Var = (fi4) obj;
                return Float.valueOf(((fi4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                s0d s0dVar = (s0d) obj;
                return Float.valueOf(((s0d) obj2).y);
            default:
                g9d g9dVar = (g9d) obj;
                return Float.valueOf(((g9d) obj2).F);
        }
    }

    public f20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public f20(g9d g9dVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = g9dVar;
    }

    public f20(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public f20(ov1 ov1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = ov1Var;
    }

    public f20(s20 s20Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = s20Var;
    }
}
