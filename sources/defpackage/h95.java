package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
public final class h95 implements j95, ly7, es5, ez4, ho4, vd, ew2 {
    public final byte a;

    public h95(byte b) {
        this.a = b;
    }

    public static BlendMode f(Object obj) {
        return (BlendMode) obj;
    }

    public static void i() {
        throw new AssertionError();
    }

    public static void j(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static void k(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static void p() {
        throw new NoSuchElementException();
    }

    public static void q(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        return -(walletstakingprepared.value - 1000000000);
    }

    @Override
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override
    public final boolean b(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 3:
                return false;
            default:
                if (i != 2 ? !(i2 != 65 || i3 != 80 || i4 != 73 || i5 != 67) : !(i2 != 80 || i3 != 73 || i4 != 67)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final String c(int i) {
        switch (this.a) {
            case 1:
                return String.format("%02d", Integer.valueOf(i));
            default:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override
    public final Object n(Object obj) {
        Void r7 = (Void) obj;
        switch (this.a) {
            case 14:
                int M = bm.M(150.0f);
                Bitmap createBitmap = Bitmap.createBitmap(bm.M(200.0f), M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(eyb.v0(null, eyb.X5, false));
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                canvas.drawCircle(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, M / 2.0f, paint);
                return createBitmap;
            case 15:
                Paint paint2 = new Paint(1);
                paint2.setColor(-14509328);
                int M2 = bm.M(150.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                float f = M2 / 2.0f;
                new Canvas(createBitmap2).drawCircle(f, f, f, paint2);
                return createBitmap2;
            default:
                String str = LaunchActivity.D1;
                return new zp6();
        }
    }

    @Override
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 21:
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final boolean run() {
        String str = LaunchActivity.D1;
        if (hoa.r.length() > 0 && !hoa.z) {
            return true;
        }
        return false;
    }
}
