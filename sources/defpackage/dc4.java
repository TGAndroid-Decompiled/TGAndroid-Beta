package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class dc4 {
    public final View a;
    public final Bitmap b;
    public boolean c;
    public final Paint d = new Paint(2);
    public float e;

    public dc4(View view, Bitmap bitmap) {
        this.a = view;
        this.b = bitmap;
    }

    public static dc4 a(View view) {
        if (view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width > 0 && height > 0 && width * height <= 4000000) {
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float alpha = view.getAlpha();
                    view.setAlpha(1.0f);
                    view.draw(canvas);
                    view.setAlpha(alpha);
                    return new dc4(view, createBitmap);
                } catch (Throwable unused) {
                    return null;
                }
            }
            return null;
        }
        return null;
    }
}
