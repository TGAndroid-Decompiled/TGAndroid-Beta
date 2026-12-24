package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class cr7 extends View implements h0c {
    public float E;
    public final gn F;
    public final gn G;
    public final k0c a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final io e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final b61 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public cr7(Context context, k0c k0cVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        this.r = new b61(this);
        this.s = -1;
        a73 a73Var = a73.h;
        this.F = new gn(this, 0L, 320L, a73Var);
        this.G = new gn(this, 0L, 320L, a73Var);
        ioVar.setCallback(this);
        ioVar.u(-1);
        ioVar.b = 17;
        ioVar.w(bm.M(16.0f));
        ioVar.x(bm.r1("fonts/num.otf"));
        ioVar.N = bm.q.x;
        ioVar.n(0.65f, 480L, a73Var);
        ioVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = k0cVar;
        paint2.setColor(p0c.u0(p0c.xi, k0cVar));
        imageReceiver.o0(bm.M(6.0f));
        cdf.a(this);
    }

    public final void a(int i, int i2, final hkb hkbVar) {
        String str;
        Uri withAppendedId;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = hkbVar.O0;
        if (file != null) {
            if (!TextUtils.equals(this.w, file.getPath())) {
                this.w = hkbVar.O0.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final cr7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        hkb hkbVar2 = hkbVar;
                        final cr7 cr7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(hkbVar2.O0.getPath(), options);
                                hkb.B(options, bm.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(hkbVar2.O0.getPath(), options);
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile;
                                        cr7 cr7Var2 = cr7Var;
                                        switch (b2) {
                                            case 0:
                                                cr7Var2.b.d0(bitmap);
                                                return;
                                            default:
                                                cr7Var2.b.d0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(hkbVar2.L.getPath(), options2);
                                hkb.B(options2, bm.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(hkbVar2.L.getPath(), options2);
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile2;
                                        cr7 cr7Var2 = cr7Var;
                                        switch (b2) {
                                            case 0:
                                                cr7Var2.b.d0(bitmap);
                                                return;
                                            default:
                                                cr7Var2.b.d0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        } else if (hkbVar.K) {
            Bitmap bitmap = hkbVar.M0;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap == null && (str = hkbVar.N) != null && str.startsWith("vthumb://")) {
                if (!TextUtils.equals(this.w, hkbVar.N)) {
                    String str2 = hkbVar.N;
                    this.w = str2;
                    long parseLong = Long.parseLong(str2.substring(9));
                    if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            if (hkbVar.K) {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
                            } else {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
                            }
                            bitmap = getContext().getContentResolver().loadThumbnail(withAppendedId, new Size(bm.M(94.0f), bm.M(112.0f)), null);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    return;
                }
            }
            this.b.d0(bitmap);
        } else {
            File file2 = hkbVar.L;
            if (file2 != null && !TextUtils.equals(this.w, file2.getPath())) {
                this.w = hkbVar.L.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final cr7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        hkb hkbVar2 = hkbVar;
                        final cr7 cr7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(hkbVar2.O0.getPath(), options);
                                hkb.B(options, bm.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(hkbVar2.O0.getPath(), options);
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile;
                                        cr7 cr7Var2 = cr7Var;
                                        switch (b2) {
                                            case 0:
                                                cr7Var2.b.d0(bitmap2);
                                                return;
                                            default:
                                                cr7Var2.b.d0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(hkbVar2.L.getPath(), options2);
                                hkb.B(options2, bm.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(hkbVar2.L.getPath(), options2);
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile2;
                                        cr7 cr7Var2 = cr7Var;
                                        switch (b2) {
                                            case 0:
                                                cr7Var2.b.d0(bitmap2);
                                                return;
                                            default:
                                                cr7Var2.b.d0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        }
    }

    public final void b(boolean z, boolean z2) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (!z2) {
            this.F.a(z);
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(bm.M(2.0f), bm.M(4.0f), bm.M(94.0f), bm.M(112.0f));
        imageReceiver.g(canvas);
        Paint paint = this.c;
        paint.setStrokeWidth(bm.M(1.5f));
        float e = this.F.e(this.f);
        if (e > 0.0f) {
            RectF rectF = bm.P;
            rectF.set(bm.M(2.0f), bm.M(4.0f), bm.M(96.0f), bm.M(116.0f));
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
        }
        this.x = (getWidth() - bm.M(17.163f)) - bm.M(3.0f);
        this.y = bm.M(3.0f) + bm.M(17.833f);
        this.E = bm.M(12.833f);
        float e2 = this.G.e(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        int i = (e2 > 0.0f ? 1 : (e2 == 0.0f ? 0 : -1));
        if (i > 0) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (e2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.E, paint2);
        }
        paint.setAlpha(255);
        canvas.drawCircle(this.x, this.y, this.E - bm.M(1.0f), paint);
        if (i > 0) {
            float f = this.x;
            float f2 = this.E;
            float f3 = this.y;
            io ioVar = this.e;
            ioVar.o(f - f2, f3, f + f2, f3);
            ioVar.C = (int) (e2 * 255.0f);
            ioVar.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(98.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View.OnClickListener onClickListener;
        if (motionEvent.getX() >= this.x - bm.M(14.0f) && motionEvent.getX() <= this.x + bm.M(14.0f) && motionEvent.getY() >= this.y - bm.M(14.0f) && motionEvent.getY() <= this.y + bm.M(14.0f)) {
            z = true;
        } else {
            z = false;
        }
        int action = motionEvent.getAction();
        b61 b61Var = this.r;
        if (action == 0) {
            b61Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (b61Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            b61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            b61Var.c(false);
        }
        if (b61Var.i || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public void setOnCheckboxClick(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setPosition(int i) {
        String num;
        if (i < 0) {
            num = "";
        } else {
            num = Integer.toString(i + 1);
        }
        this.e.t(num, true, true);
    }

    @Override
    public final void updateColors() {
        try {
            this.d.setColor(p0c.u0(p0c.xi, this.a));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.e && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
