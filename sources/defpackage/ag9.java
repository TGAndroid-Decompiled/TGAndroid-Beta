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
public final class ag9 implements Runnable {
    public final byte a;
    public final ff1 b;

    public ag9(ff1 ff1Var, byte b) {
        this.a = b;
        this.b = ff1Var;
    }

    @Override
    public final void run() {
        boolean z;
        sh0 sh0Var;
        byte b = this.a;
        bg9 bg9Var = null;
        ff1 ff1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) ff1Var.b).get() != null && ((rub) ff1Var.f) != null && !((AtomicBoolean) ff1Var.c).get()) {
                    TextureView textureView = ((rub) ff1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) ff1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) ff1Var.g).getHeight()) {
                            ff1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) ff1Var.g);
                        Bitmap bitmap2 = (Bitmap) ff1Var.g;
                        String str = (String) ff1Var.a;
                        if (bitmap2 != null && (sh0Var = (sh0) ((AtomicReference) ff1Var.b).get()) != null && sh0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            t63 t63Var = new t63((byte) 9);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            t63Var.d = bitmap2;
                            jf0 jf0Var = (jf0) t63Var.b;
                            jf0Var.a = width3;
                            jf0Var.b = height3;
                            SparseArray h = sh0Var.h(t63Var);
                            for (int i = 0; i < h.size(); i++) {
                                rh0 rh0Var = (rh0) h.valueAt(i);
                                String str2 = rh0Var.b;
                                Point[] pointArr = rh0Var.e;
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
                                    bg9Var = new bg9(trim, pointFArr);
                                }
                            }
                        }
                        bg9 bg9Var2 = (bg9) ff1Var.e;
                        if (bg9Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (bg9Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (bg9Var != null && bg9Var2 != null) {
                                PointF[] pointFArr2 = bg9Var.b;
                                PointF[] pointFArr3 = bg9Var2.b;
                                if (TextUtils.equals(bg9Var.a, bg9Var2.a)) {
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
                        ff1Var.e = bg9Var;
                        an.h3(new g49(ff1Var, bg9Var, (byte) 27));
                    }
                    if (!((AtomicBoolean) ff1Var.c).get()) {
                        Utilities.e.a((ag9) ff1Var.h);
                        Utilities.e.c((ag9) ff1Var.h, ff1Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((vtb) ff1Var.d).a(null);
                return;
        }
    }
}
