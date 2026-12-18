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
public final class me9 implements Runnable {
    public final byte a;
    public final le1 b;

    public me9(le1 le1Var, byte b) {
        this.a = b;
        this.b = le1Var;
    }

    @Override
    public final void run() {
        boolean z;
        ug0 ug0Var;
        byte b = this.a;
        ne9 ne9Var = null;
        le1 le1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) le1Var.a).get() != null && ((wsb) le1Var.f) != null && !((AtomicBoolean) le1Var.b).get()) {
                    TextureView textureView = ((wsb) le1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) le1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) le1Var.g).getHeight()) {
                            le1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) le1Var.g);
                        Bitmap bitmap2 = (Bitmap) le1Var.g;
                        String str = (String) le1Var.e;
                        if (bitmap2 != null && (ug0Var = (ug0) ((AtomicReference) le1Var.a).get()) != null && ug0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            re3 re3Var = new re3((byte) 8);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            re3Var.d = bitmap2;
                            le0 le0Var = (le0) re3Var.b;
                            le0Var.a = width3;
                            le0Var.b = height3;
                            SparseArray h = ug0Var.h(re3Var);
                            for (int i = 0; i < h.size(); i++) {
                                tg0 tg0Var = (tg0) h.valueAt(i);
                                String str2 = tg0Var.b;
                                Point[] pointArr = tg0Var.e;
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
                                    ne9Var = new ne9(trim, pointFArr);
                                }
                            }
                        }
                        ne9 ne9Var2 = (ne9) le1Var.d;
                        if (ne9Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ne9Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (ne9Var != null && ne9Var2 != null) {
                                PointF[] pointFArr2 = ne9Var.b;
                                PointF[] pointFArr3 = ne9Var2.b;
                                if (TextUtils.equals(ne9Var.a, ne9Var2.a)) {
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
                        le1Var.d = ne9Var;
                        cm.f3(new k39(le1Var, ne9Var, (byte) 23));
                    }
                    if (!((AtomicBoolean) le1Var.b).get()) {
                        Utilities.e.a((me9) le1Var.h);
                        Utilities.e.c((me9) le1Var.h, le1Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((asb) le1Var.c).a(null);
                return;
        }
    }
}
