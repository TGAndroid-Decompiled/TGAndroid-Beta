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
public final class v39 implements Runnable {
    public final byte a;
    public final hd1 b;

    public v39(hd1 hd1Var, byte b) {
        this.a = b;
        this.b = hd1Var;
    }

    @Override
    public final void run() {
        boolean z;
        yf0 yf0Var;
        byte b = this.a;
        w39 w39Var = null;
        hd1 hd1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) hd1Var.b).get() != null && ((tgb) hd1Var.f) != null && !((AtomicBoolean) hd1Var.c).get()) {
                    TextureView textureView = ((tgb) hd1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) hd1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) hd1Var.g).getHeight()) {
                            hd1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) hd1Var.g);
                        Bitmap bitmap2 = (Bitmap) hd1Var.g;
                        String str = (String) hd1Var.a;
                        if (bitmap2 != null && (yf0Var = (yf0) ((AtomicReference) hd1Var.b).get()) != null && yf0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            oo3 oo3Var = new oo3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            oo3Var.d = bitmap2;
                            pd0 pd0Var = (pd0) oo3Var.b;
                            pd0Var.a = width3;
                            pd0Var.b = height3;
                            SparseArray h = yf0Var.h(oo3Var);
                            for (int i = 0; i < h.size(); i++) {
                                xf0 xf0Var = (xf0) h.valueAt(i);
                                String str2 = xf0Var.b;
                                Point[] pointArr = xf0Var.e;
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
                                    w39Var = new w39(trim, pointFArr);
                                }
                            }
                        }
                        w39 w39Var2 = (w39) hd1Var.e;
                        if (w39Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (w39Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (w39Var != null && w39Var2 != null) {
                                PointF[] pointFArr2 = w39Var.b;
                                PointF[] pointFArr3 = w39Var2.b;
                                if (TextUtils.equals(w39Var.a, w39Var2.a)) {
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
                        hd1Var.e = w39Var;
                        pl.e3(new ns8(hd1Var, w39Var, (byte) 26));
                    }
                    if (!((AtomicBoolean) hd1Var.c).get()) {
                        Utilities.e.a((v39) hd1Var.h);
                        Utilities.e.c((v39) hd1Var.h, hd1Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((yfb) hd1Var.d).a(null);
                return;
        }
    }
}
