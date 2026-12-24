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
public final class fg9 implements Runnable {
    public final byte a;
    public final lf1 b;

    public fg9(lf1 lf1Var, byte b) {
        this.a = b;
        this.b = lf1Var;
    }

    @Override
    public final void run() {
        boolean z;
        vh0 vh0Var;
        byte b = this.a;
        gg9 gg9Var = null;
        lf1 lf1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) lf1Var.b).get() != null && ((yub) lf1Var.f) != null && !((AtomicBoolean) lf1Var.c).get()) {
                    TextureView textureView = ((yub) lf1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) lf1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) lf1Var.g).getHeight()) {
                            lf1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) lf1Var.g);
                        Bitmap bitmap2 = (Bitmap) lf1Var.g;
                        String str = (String) lf1Var.a;
                        if (bitmap2 != null && (vh0Var = (vh0) ((AtomicReference) lf1Var.b).get()) != null && vh0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            b73 b73Var = new b73((byte) 9);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            b73Var.d = bitmap2;
                            lf0 lf0Var = (lf0) b73Var.b;
                            lf0Var.a = width3;
                            lf0Var.b = height3;
                            SparseArray h = vh0Var.h(b73Var);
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
                                    gg9Var = new gg9(trim, pointFArr);
                                }
                            }
                        }
                        gg9 gg9Var2 = (gg9) lf1Var.e;
                        if (gg9Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (gg9Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (gg9Var != null && gg9Var2 != null) {
                                PointF[] pointFArr2 = gg9Var.b;
                                PointF[] pointFArr3 = gg9Var2.b;
                                if (TextUtils.equals(gg9Var.a, gg9Var2.a)) {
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
                        lf1Var.e = gg9Var;
                        cn.g3(new l49(lf1Var, gg9Var, (byte) 27));
                    }
                    if (!((AtomicBoolean) lf1Var.c).get()) {
                        Utilities.e.a((fg9) lf1Var.h);
                        Utilities.e.c((fg9) lf1Var.h, lf1Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((dub) lf1Var.d).a(null);
                return;
        }
    }
}
