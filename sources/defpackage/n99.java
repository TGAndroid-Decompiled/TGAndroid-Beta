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
public final class n99 implements Runnable {
    public final byte a;
    public final rd1 b;

    public n99(rd1 rd1Var, byte b) {
        this.a = b;
        this.b = rd1Var;
    }

    @Override
    public final void run() {
        boolean z;
        jg0 jg0Var;
        byte b = this.a;
        o99 o99Var = null;
        rd1 rd1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) rd1Var.b).get() != null && ((cnb) rd1Var.f) != null && !((AtomicBoolean) rd1Var.c).get()) {
                    TextureView textureView = ((cnb) rd1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) rd1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) rd1Var.g).getHeight()) {
                            rd1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) rd1Var.g);
                        Bitmap bitmap2 = (Bitmap) rd1Var.g;
                        String str = (String) rd1Var.a;
                        if (bitmap2 != null && (jg0Var = (jg0) ((AtomicReference) rd1Var.b).get()) != null && jg0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            ue3 ue3Var = new ue3((byte) 5);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            ue3Var.d = bitmap2;
                            ae0 ae0Var = (ae0) ue3Var.b;
                            ae0Var.a = width3;
                            ae0Var.b = height3;
                            SparseArray h = jg0Var.h(ue3Var);
                            for (int i = 0; i < h.size(); i++) {
                                ig0 ig0Var = (ig0) h.valueAt(i);
                                String str2 = ig0Var.b;
                                Point[] pointArr = ig0Var.e;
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
                                    o99Var = new o99(trim, pointFArr);
                                }
                            }
                        }
                        o99 o99Var2 = (o99) rd1Var.e;
                        if (o99Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (o99Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (o99Var != null && o99Var2 != null) {
                                PointF[] pointFArr2 = o99Var.b;
                                PointF[] pointFArr3 = o99Var2.b;
                                if (TextUtils.equals(o99Var.a, o99Var2.a)) {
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
                        rd1Var.e = o99Var;
                        bm.g3(new d09(rd1Var, o99Var, (byte) 15));
                    }
                    if (!((AtomicBoolean) rd1Var.c).get()) {
                        Utilities.e.a((n99) rd1Var.h);
                        Utilities.e.c((n99) rd1Var.h, rd1Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((hmb) rd1Var.d).a(null);
                return;
        }
    }
}
