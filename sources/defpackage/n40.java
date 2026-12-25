package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class n40 extends tp {
    public final byte b;
    public final Object c;

    public n40(thd thdVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = thdVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                a50 a50Var = (a50) obj2;
                a50Var.J2 = f;
                q4b titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(cn.M(-52.0f) * f3);
                backButton.setTranslationX(cn.M(-52.0f) * f3);
                t7 t7Var = a50Var.d2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = t7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (cn.S1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, cn.M(f2), 0);
                    FrameLayout searchContainer2 = t7Var.getSearchContainer();
                    if (cn.S1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((cn.M(-52.0f) * f3) + cn.M(f4));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(cn.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(cn.V1(0.6f, 1.0f, f));
                backButton.setScaleY(cn.V1(0.6f, 1.0f, f));
                backButton.setAlpha(cn.V1(0.0f, 1.0f, f));
                a50Var.b.invalidate();
                return;
            case 1:
                wx1.Yd = f;
                wx1 wx1Var = (wx1) obj2;
                ColorMatrix colorMatrix = wx1Var.n7;
                colorMatrix.setSaturation(f);
                wx1Var.m7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                r13 r13Var = (r13) obj;
                r13 r13Var2 = (r13) obj2;
                r13Var2.l0 = f;
                r13Var2.invalidate();
                return;
            case 3:
                ap4 ap4Var = (ap4) obj2;
                ap4Var.B0 = f;
                int i = ap4Var.c0;
                z6c z6cVar = ap4Var.a;
                ap4Var.b0.setColor(mr2.f(f, d7c.u0(i, z6cVar), d7c.u0(ap4Var.h0, z6cVar)));
                ew ewVar = ap4Var.J;
                ewVar.n1();
                ewVar.invalidate();
                ((ap4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                fo8 fo8Var = ((PhotoViewer) obj2).G1;
                if (fo8Var != null) {
                    fo8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                thd thdVar = (thd) obj;
                thd thdVar2 = (thd) obj2;
                thdVar2.H = f;
                thdVar2.invalidate();
                return;
            default:
                lqd lqdVar = (lqd) obj;
                lqd lqdVar2 = (lqd) obj2;
                lqdVar2.I = f;
                kqd kqdVar = lqdVar2.P;
                if (kqdVar != null) {
                    kqdVar.b(f);
                }
                lqdVar2.invalidate();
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
                return Float.valueOf(((a50) obj2).J2);
            case 1:
                return Float.valueOf(wx1.Yd);
            case 2:
                r13 r13Var = (r13) obj;
                return Float.valueOf(((r13) obj2).l0);
            case 3:
                ap4 ap4Var = (ap4) obj;
                return Float.valueOf(((ap4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                thd thdVar = (thd) obj;
                return Float.valueOf(((thd) obj2).H);
            default:
                lqd lqdVar = (lqd) obj;
                return Float.valueOf(((lqd) obj2).I);
        }
    }

    public n40(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public n40(lqd lqdVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = lqdVar;
    }

    public n40(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public n40(wx1 wx1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = wx1Var;
    }

    public n40(a50 a50Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = a50Var;
    }
}
