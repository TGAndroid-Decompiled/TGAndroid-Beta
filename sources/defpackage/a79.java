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
public final class a79 implements Runnable {
    public final byte a;
    public final wd1 b;

    public a79(wd1 wd1Var, byte b) {
        this.a = b;
        this.b = wd1Var;
    }

    @Override
    public final void run() {
        boolean z;
        zg0 zg0Var;
        byte b = this.a;
        b79 b79Var = null;
        wd1 wd1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) wd1Var.b).get() != null && ((cjb) wd1Var.f) != null && !((AtomicBoolean) wd1Var.c).get()) {
                    TextureView textureView = ((cjb) wd1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) wd1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) wd1Var.g).getHeight()) {
                            wd1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) wd1Var.g);
                        Bitmap bitmap2 = (Bitmap) wd1Var.g;
                        String str = (String) wd1Var.a;
                        if (bitmap2 != null && (zg0Var = (zg0) ((AtomicReference) wd1Var.b).get()) != null && zg0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            bl2 bl2Var = new bl2((byte) 12);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            bl2Var.d = bitmap2;
                            qe0 qe0Var = (qe0) bl2Var.b;
                            qe0Var.a = width3;
                            qe0Var.b = height3;
                            SparseArray h = zg0Var.h(bl2Var);
                            for (int i = 0; i < h.size(); i++) {
                                yg0 yg0Var = (yg0) h.valueAt(i);
                                String str2 = yg0Var.b;
                                Point[] pointArr = yg0Var.e;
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
                                    b79Var = new b79(trim, pointFArr);
                                }
                            }
                        }
                        b79 b79Var2 = (b79) wd1Var.e;
                        if (b79Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b79Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (b79Var != null && b79Var2 != null) {
                                PointF[] pointFArr2 = b79Var.b;
                                PointF[] pointFArr3 = b79Var2.b;
                                if (TextUtils.equals(b79Var.a, b79Var2.a)) {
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
                        wd1Var.e = b79Var;
                        nm.h3(new fw8(wd1Var, b79Var, (byte) 24));
                    }
                    if (!((AtomicBoolean) wd1Var.c).get()) {
                        Utilities.e.a((a79) wd1Var.h);
                        Utilities.e.c((a79) wd1Var.h, wd1Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((iib) wd1Var.d).a(null);
                return;
        }
    }
}
