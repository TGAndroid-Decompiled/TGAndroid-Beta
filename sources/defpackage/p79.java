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
public final class p79 implements Runnable {
    public final byte a;
    public final ud1 b;

    public p79(ud1 ud1Var, byte b) {
        this.a = b;
        this.b = ud1Var;
    }

    @Override
    public final void run() {
        boolean z;
        jg0 jg0Var;
        byte b = this.a;
        q79 q79Var = null;
        ud1 ud1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) ud1Var.a).get() != null && ((zkb) ud1Var.f) != null && !((AtomicBoolean) ud1Var.b).get()) {
                    TextureView textureView = ((zkb) ud1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) ud1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) ud1Var.g).getHeight()) {
                            ud1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) ud1Var.g);
                        Bitmap bitmap2 = (Bitmap) ud1Var.g;
                        String str = (String) ud1Var.e;
                        if (bitmap2 != null && (jg0Var = (jg0) ((AtomicReference) ud1Var.a).get()) != null && jg0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            lp3 lp3Var = new lp3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            lp3Var.d = bitmap2;
                            ae0 ae0Var = (ae0) lp3Var.b;
                            ae0Var.a = width3;
                            ae0Var.b = height3;
                            SparseArray h = jg0Var.h(lp3Var);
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
                                    q79Var = new q79(trim, pointFArr);
                                }
                            }
                        }
                        q79 q79Var2 = (q79) ud1Var.d;
                        if (q79Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (q79Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (q79Var != null && q79Var2 != null) {
                                PointF[] pointFArr2 = q79Var.b;
                                PointF[] pointFArr3 = q79Var2.b;
                                if (TextUtils.equals(q79Var.a, q79Var2.a)) {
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
                        ud1Var.d = q79Var;
                        bm.f3(new wz8(ud1Var, q79Var, (byte) 10));
                    }
                    if (!((AtomicBoolean) ud1Var.b).get()) {
                        Utilities.e.a((p79) ud1Var.h);
                        Utilities.e.c((p79) ud1Var.h, ud1Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((ekb) ud1Var.c).a(null);
                return;
        }
    }
}
