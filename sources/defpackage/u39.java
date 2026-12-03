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
public final class u39 implements Runnable {
    public final byte a;
    public final gd1 b;

    public u39(gd1 gd1Var, byte b) {
        this.a = b;
        this.b = gd1Var;
    }

    @Override
    public final void run() {
        boolean z;
        xf0 xf0Var;
        byte b = this.a;
        v39 v39Var = null;
        gd1 gd1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) gd1Var.b).get() != null && ((sgb) gd1Var.f) != null && !((AtomicBoolean) gd1Var.c).get()) {
                    TextureView textureView = ((sgb) gd1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) gd1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) gd1Var.g).getHeight()) {
                            gd1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) gd1Var.g);
                        Bitmap bitmap2 = (Bitmap) gd1Var.g;
                        String str = (String) gd1Var.a;
                        if (bitmap2 != null && (xf0Var = (xf0) ((AtomicReference) gd1Var.b).get()) != null && xf0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            no3 no3Var = new no3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            no3Var.d = bitmap2;
                            od0 od0Var = (od0) no3Var.b;
                            od0Var.a = width3;
                            od0Var.b = height3;
                            SparseArray h = xf0Var.h(no3Var);
                            for (int i = 0; i < h.size(); i++) {
                                wf0 wf0Var = (wf0) h.valueAt(i);
                                String str2 = wf0Var.b;
                                Point[] pointArr = wf0Var.e;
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
                                    v39Var = new v39(trim, pointFArr);
                                }
                            }
                        }
                        v39 v39Var2 = (v39) gd1Var.e;
                        if (v39Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (v39Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (v39Var != null && v39Var2 != null) {
                                PointF[] pointFArr2 = v39Var.b;
                                PointF[] pointFArr3 = v39Var2.b;
                                if (TextUtils.equals(v39Var.a, v39Var2.a)) {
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
                        gd1Var.e = v39Var;
                        ol.d3(new ms8(gd1Var, v39Var, (byte) 26));
                    }
                    if (!((AtomicBoolean) gd1Var.c).get()) {
                        Utilities.e.a((u39) gd1Var.h);
                        Utilities.e.d((u39) gd1Var.h, gd1Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((yfb) gd1Var.d).a(null);
                return;
        }
    }
}
