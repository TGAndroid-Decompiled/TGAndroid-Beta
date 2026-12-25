package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
public final class ff9 implements Runnable {
    public final byte a;
    public final jf1 b;

    public ff9(jf1 jf1Var, byte b) {
        this.a = b;
        this.b = jf1Var;
    }

    @Override
    public final void run() {
        boolean z;
        vh0 vh0Var;
        byte b = this.a;
        gf9 gf9Var = null;
        jf1 jf1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) jf1Var.b).get() != null && ((ztb) jf1Var.f) != null && !((AtomicBoolean) jf1Var.c).get()) {
                    TextureView textureView = ((ztb) jf1Var.f).getTextureView();
                    if (textureView != null) {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        if (width > 720 || height > 720) {
                            float f = width;
                            float f2 = height;
                            float min = Math.min(720.0f / f, 720.0f / f2);
                            width = (int) (f * min);
                            height = (int) (f2 * min);
                        }
                        boolean z2 = true;
                        int max = Math.max(1, width);
                        int max2 = Math.max(1, height);
                        Bitmap bitmap = (Bitmap) jf1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) jf1Var.g).getHeight()) {
                            jf1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) jf1Var.g);
                        Bitmap bitmap2 = (Bitmap) jf1Var.g;
                        String str = (String) jf1Var.a;
                        if (bitmap2 != null && (vh0Var = (vh0) ((AtomicReference) jf1Var.b).get()) != null && vh0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            z63 z63Var = new z63((byte) 9);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            z63Var.d = bitmap2;
                            lf0 lf0Var = (lf0) z63Var.b;
                            lf0Var.a = width3;
                            lf0Var.b = height3;
                            SparseArray h = vh0Var.h(z63Var);
                            for (int i = 0; i < h.size(); i++) {
                                uh0 uh0Var = (uh0) h.valueAt(i);
                                String str2 = uh0Var.b;
                                Point[] pointArr = uh0Var.e;
                                if (str2 != null) {
                                    String trim = str2.trim();
                                    if (!trim.startsWith(str)) {
                                        if (!trim.startsWith("https://" + str)) {
                                            if (!trim.startsWith("http://" + str)) {
                                            }
                                        }
                                    }
                                    PointF[] pointFArr = new PointF[pointArr.length];
                                    for (int i2 = 0; i2 < pointArr.length; i2++) {
                                        Point point = pointArr[i2];
                                        pointFArr[i2] = new PointF(point.x / width2, point.y / height2);
                                    }
                                    gf9Var = new gf9(trim, pointFArr);
                                }
                            }
                        }
                        gf9 gf9Var2 = (gf9) jf1Var.e;
                        if (gf9Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (gf9Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (gf9Var != null && gf9Var2 != null) {
                                PointF[] pointFArr2 = gf9Var.b;
                                PointF[] pointFArr3 = gf9Var2.b;
                                if (TextUtils.equals(gf9Var.a, gf9Var2.a)) {
                                    if (pointFArr2 != pointFArr3) {
                                        if (pointFArr2.length == pointFArr3.length) {
                                            for (int i3 = 0; i3 < pointFArr2.length; i3++) {
                                                if (Math.abs(pointFArr2[i3].x - pointFArr3[i3].x) <= 0.001f && Math.abs(pointFArr2[i3].y - pointFArr3[i3].y) <= 0.001f) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        jf1Var.e = gf9Var;
                        cn.g3(new x39(jf1Var, gf9Var, (byte) 24));
                    }
                    if (!((AtomicBoolean) jf1Var.c).get()) {
                        Utilities.e.a((ff9) jf1Var.h);
                        Utilities.e.c((ff9) jf1Var.h, jf1Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((ftb) jf1Var.d).a(null);
                return;
        }
    }
}
