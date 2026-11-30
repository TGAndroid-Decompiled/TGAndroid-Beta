package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
public final class s09 implements Runnable {
    public final byte a;
    public final v09 b;

    public s09(v09 v09Var, byte b) {
        this.a = b;
        this.b = v09Var;
    }

    @Override
    public final void run() {
        boolean z;
        af0 af0Var;
        byte b = this.a;
        t09 t09Var = null;
        v09 v09Var = this.b;
        switch (b) {
            case 0:
                if (v09Var.a.get() != null && ((odb) v09Var.f) != null && !((AtomicBoolean) v09Var.b).get()) {
                    TextureView textureView = ((odb) v09Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) v09Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) v09Var.g).getHeight()) {
                            v09Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) v09Var.g);
                        Bitmap bitmap2 = (Bitmap) v09Var.g;
                        String str = (String) v09Var.e;
                        if (bitmap2 != null && (af0Var = (af0) v09Var.a.get()) != null && af0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            zm3 zm3Var = new zm3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            zm3Var.d = bitmap2;
                            rc0 rc0Var = (rc0) zm3Var.b;
                            rc0Var.a = width3;
                            rc0Var.b = height3;
                            SparseArray h = af0Var.h(zm3Var);
                            for (int i = 0; i < h.size(); i++) {
                                ze0 ze0Var = (ze0) h.valueAt(i);
                                String str2 = ze0Var.b;
                                Point[] pointArr = ze0Var.e;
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
                                    t09Var = new t09(trim, pointFArr);
                                }
                            }
                        }
                        t09 t09Var2 = (t09) v09Var.d;
                        if (t09Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (t09Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (t09Var != null && t09Var2 != null) {
                                PointF[] pointFArr2 = t09Var.b;
                                PointF[] pointFArr3 = t09Var2.b;
                                if (TextUtils.equals(t09Var.a, t09Var2.a)) {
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
                        v09Var.d = t09Var;
                        gl.d3(new wp8(v09Var, t09Var, (byte) 24));
                    }
                    if (!((AtomicBoolean) v09Var.b).get()) {
                        Utilities.e.a((s09) v09Var.h);
                        Utilities.e.d((s09) v09Var.h, v09Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((vcb) v09Var.c).a(null);
                return;
        }
    }
}
