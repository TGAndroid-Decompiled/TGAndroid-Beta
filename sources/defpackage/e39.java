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
public final class e39 implements Runnable {
    public final byte a;
    public final uc1 b;

    public e39(uc1 uc1Var, byte b) {
        this.a = b;
        this.b = uc1Var;
    }

    @Override
    public final void run() {
        boolean z;
        kf0 kf0Var;
        byte b = this.a;
        f39 f39Var = null;
        uc1 uc1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) uc1Var.b).get() != null && ((agb) uc1Var.f) != null && !((AtomicBoolean) uc1Var.c).get()) {
                    TextureView textureView = ((agb) uc1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) uc1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) uc1Var.g).getHeight()) {
                            uc1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) uc1Var.g);
                        Bitmap bitmap2 = (Bitmap) uc1Var.g;
                        String str = (String) uc1Var.a;
                        if (bitmap2 != null && (kf0Var = (kf0) ((AtomicReference) uc1Var.b).get()) != null && kf0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            un3 un3Var = new un3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            un3Var.d = bitmap2;
                            bd0 bd0Var = (bd0) un3Var.b;
                            bd0Var.a = width3;
                            bd0Var.b = height3;
                            SparseArray h = kf0Var.h(un3Var);
                            for (int i = 0; i < h.size(); i++) {
                                jf0 jf0Var = (jf0) h.valueAt(i);
                                String str2 = jf0Var.b;
                                Point[] pointArr = jf0Var.e;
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
                                    f39Var = new f39(trim, pointFArr);
                                }
                            }
                        }
                        f39 f39Var2 = (f39) uc1Var.e;
                        if (f39Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (f39Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (f39Var != null && f39Var2 != null) {
                                PointF[] pointFArr2 = f39Var.b;
                                PointF[] pointFArr3 = f39Var2.b;
                                if (TextUtils.equals(f39Var.a, f39Var2.a)) {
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
                        uc1Var.e = f39Var;
                        gl.d3(new yr8(uc1Var, f39Var, (byte) 26));
                    }
                    if (!((AtomicBoolean) uc1Var.c).get()) {
                        Utilities.e.a((e39) uc1Var.h);
                        Utilities.e.d((e39) uc1Var.h, uc1Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((gfb) uc1Var.d).a(null);
                return;
        }
    }
}
