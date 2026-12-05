package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.LaunchActivity;
public final class ea5 implements lw7, wp5, fy4, mn4, nd, kv2 {
    public final byte a;

    public ea5(byte b) {
        this.a = b;
    }

    public static BlendMode e(Object obj) {
        return (BlendMode) obj;
    }

    public static void h() {
        throw new AssertionError();
    }

    public static void i(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static void j(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static void o() {
        throw new NoSuchElementException();
    }

    public static void p(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 2:
                return false;
            default:
                if (i != 2 ? !(i2 != 65 || i3 != 80 || i4 != 73 || i5 != 67) : !(i2 != 80 || i3 != 73 || i4 != 67)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override
    public final String c(int i) {
        switch (this.a) {
            case 0:
                return String.format("%02d", Integer.valueOf(i));
            default:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override
    public final Object m(Object obj) {
        Void r7 = (Void) obj;
        switch (this.a) {
            case 13:
                int M = pl.M(150.0f);
                Bitmap createBitmap = Bitmap.createBitmap(pl.M(200.0f), M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(lvb.w0(null, lvb.d6, false));
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                canvas.drawCircle(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, M / 2.0f, paint);
                return createBitmap;
            case 14:
                Paint paint2 = new Paint(1);
                paint2.setColor(-14509328);
                int M2 = pl.M(150.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                float f = M2 / 2.0f;
                new Canvas(createBitmap2).drawCircle(f, f, f, paint2);
                return createBitmap2;
            default:
                String str = LaunchActivity.C1;
                return new qn6();
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 20:
                qdVar.dismiss();
                return;
            default:
                qdVar.dismiss();
                return;
        }
    }

    @Override
    public final boolean run() {
        String str = LaunchActivity.C1;
        if (tla.q.length() > 0 && !tla.y) {
            return true;
        }
        return false;
    }
}
