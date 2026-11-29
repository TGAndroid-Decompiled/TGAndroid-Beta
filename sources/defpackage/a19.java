package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
public final class a19 implements Runnable {
    public final byte a;
    public final d19 b;

    public a19(d19 d19Var, byte b) {
        this.a = b;
        this.b = d19Var;
    }

    @Override
    public final void run() {
        boolean z;
        ag0 ag0Var;
        byte b = this.a;
        b19 b19Var = null;
        d19 d19Var = this.b;
        switch (b) {
            case 0:
                if (d19Var.a.get() != null && ((xdb) d19Var.f) != null && !((AtomicBoolean) d19Var.b).get()) {
                    TextureView textureView = ((xdb) d19Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) d19Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) d19Var.g).getHeight()) {
                            d19Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) d19Var.g);
                        Bitmap bitmap2 = (Bitmap) d19Var.g;
                        String str = (String) d19Var.e;
                        if (bitmap2 != null && (ag0Var = (ag0) d19Var.a.get()) != null && ag0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            wn3 wn3Var = new wn3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            wn3Var.d = bitmap2;
                            rd0 rd0Var = (rd0) wn3Var.b;
                            rd0Var.a = width3;
                            rd0Var.b = height3;
                            SparseArray h = ag0Var.h(wn3Var);
                            for (int i = 0; i < h.size(); i++) {
                                zf0 zf0Var = (zf0) h.valueAt(i);
                                String str2 = zf0Var.b;
                                Point[] pointArr = zf0Var.e;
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
                                    b19Var = new b19(trim, pointFArr);
                                }
                            }
                        }
                        b19 b19Var2 = (b19) d19Var.d;
                        if (b19Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b19Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (b19Var != null && b19Var2 != null) {
                                PointF[] pointFArr2 = b19Var.b;
                                PointF[] pointFArr3 = b19Var2.b;
                                if (TextUtils.equals(b19Var.a, b19Var2.a)) {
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
                        d19Var.d = b19Var;
                        hm.c3(new lr8(d19Var, b19Var, (byte) 22));
                    }
                    if (!((AtomicBoolean) d19Var.b).get()) {
                        Utilities.e.a((a19) d19Var.h);
                        Utilities.e.d((a19) d19Var.h, d19Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((ddb) d19Var.c).a(null);
                return;
        }
    }
}
