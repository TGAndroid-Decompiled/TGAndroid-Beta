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
public final class a29 implements Runnable {
    public final byte a;
    public final jc1 b;

    public a29(jc1 jc1Var, byte b) {
        this.a = b;
        this.b = jc1Var;
    }

    @Override
    public final void run() {
        boolean z;
        af0 af0Var;
        byte b = this.a;
        b29 b29Var = null;
        jc1 jc1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) jc1Var.b).get() != null && ((veb) jc1Var.f) != null && !((AtomicBoolean) jc1Var.c).get()) {
                    TextureView textureView = ((veb) jc1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) jc1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) jc1Var.g).getHeight()) {
                            jc1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) jc1Var.g);
                        Bitmap bitmap2 = (Bitmap) jc1Var.g;
                        String str = (String) jc1Var.a;
                        if (bitmap2 != null && (af0Var = (af0) ((AtomicReference) jc1Var.b).get()) != null && af0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            cn3 cn3Var = new cn3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            cn3Var.d = bitmap2;
                            rc0 rc0Var = (rc0) cn3Var.b;
                            rc0Var.a = width3;
                            rc0Var.b = height3;
                            SparseArray h = af0Var.h(cn3Var);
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
                                    b29Var = new b29(trim, pointFArr);
                                }
                            }
                        }
                        b29 b29Var2 = (b29) jc1Var.e;
                        if (b29Var2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b29Var == null) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (b29Var != null && b29Var2 != null) {
                                PointF[] pointFArr2 = b29Var.b;
                                PointF[] pointFArr3 = b29Var2.b;
                                if (TextUtils.equals(b29Var.a, b29Var2.a)) {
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
                        jc1Var.e = b29Var;
                        hl.d3(new er8(jc1Var, b29Var, (byte) 25));
                    }
                    if (!((AtomicBoolean) jc1Var.c).get()) {
                        Utilities.e.a((a29) jc1Var.h);
                        Utilities.e.d((a29) jc1Var.h, jc1Var.d());
                        return;
                    }
                    return;
                }
                return;
            default:
                ((aeb) jc1Var.d).a(null);
                return;
        }
    }
}
