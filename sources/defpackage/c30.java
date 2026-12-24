package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class c30 extends so {
    public final byte b;
    public final Object c;

    public c30(n9d n9dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = n9dVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                p30 p30Var = (p30) obj2;
                p30Var.G2 = f;
                xxa titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(bm.M(-52.0f) * f3);
                backButton.setTranslationX(bm.M(-52.0f) * f3);
                t7 t7Var = p30Var.a2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = t7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (bm.S1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, bm.M(f2), 0);
                    FrameLayout searchContainer2 = t7Var.getSearchContainer();
                    if (bm.S1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((bm.M(-52.0f) * f3) + bm.M(f4));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(bm.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(bm.V1(0.6f, 1.0f, f));
                backButton.setScaleY(bm.V1(0.6f, 1.0f, f));
                backButton.setAlpha(bm.V1(0.0f, 1.0f, f));
                p30Var.b.invalidate();
                return;
            case 1:
                zv1.Td = f;
                zv1 zv1Var = (zv1) obj2;
                ColorMatrix colorMatrix = zv1Var.k7;
                colorMatrix.setSaturation(f);
                zv1Var.j7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                jz2 jz2Var = (jz2) obj;
                jz2 jz2Var2 = (jz2) obj2;
                jz2Var2.i0 = f;
                jz2Var2.invalidate();
                return;
            case 3:
                ck4 ck4Var = (ck4) obj2;
                ck4Var.y0 = f;
                int i = ck4Var.W;
                k0c k0cVar = ck4Var.a;
                ck4Var.V.setColor(fp2.f(f, p0c.u0(i, k0cVar), p0c.u0(ck4Var.e0, k0cVar)));
                cv cvVar = ck4Var.G;
                cvVar.n1();
                cvVar.invalidate();
                ((ck4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                si8 si8Var = ((PhotoViewer) obj2).D1;
                if (si8Var != null) {
                    si8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                n9d n9dVar = (n9d) obj;
                n9d n9dVar2 = (n9d) obj2;
                n9dVar2.E = f;
                n9dVar2.invalidate();
                return;
            default:
                eid eidVar = (eid) obj;
                eid eidVar2 = (eid) obj2;
                eidVar2.F = f;
                did didVar = eidVar2.M;
                if (didVar != null) {
                    didVar.b(f);
                }
                eidVar2.invalidate();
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
                return Float.valueOf(((p30) obj2).G2);
            case 1:
                return Float.valueOf(zv1.Td);
            case 2:
                jz2 jz2Var = (jz2) obj;
                return Float.valueOf(((jz2) obj2).i0);
            case 3:
                ck4 ck4Var = (ck4) obj;
                return Float.valueOf(((ck4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                n9d n9dVar = (n9d) obj;
                return Float.valueOf(((n9d) obj2).E);
            default:
                eid eidVar = (eid) obj;
                return Float.valueOf(((eid) obj2).F);
        }
    }

    public c30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public c30(eid eidVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = eidVar;
    }

    public c30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public c30(zv1 zv1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = zv1Var;
    }

    public c30(p30 p30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = p30Var;
    }
}
