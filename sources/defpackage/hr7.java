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
public final class hr7 extends View implements rle {
    public float H;
    public final sn I;
    public final sn J;
    public final ule a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final uo e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final m61 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public hr7(Context context, ule uleVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        uo uoVar = new uo(false, false, false);
        this.e = uoVar;
        this.r = new m61(this);
        this.s = -1;
        i63 i63Var = i63.h;
        this.I = new sn(this, 0L, 320L, i63Var);
        this.J = new sn(this, 0L, 320L, i63Var);
        uoVar.setCallback(this);
        uoVar.u(-1);
        uoVar.b = 17;
        uoVar.w(nm.M(16.0f));
        uoVar.x(nm.r1("fonts/num.otf"));
        uoVar.N = nm.q.x;
        uoVar.n(0.65f, 480L, i63Var);
        uoVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = uleVar;
        paint2.setColor(yle.u0(yle.xi, uleVar));
        imageReceiver.o0(nm.M(6.0f));
        u0i.a(this);
    }

    public final void a(int i, int i2, final fib fibVar) {
        String str;
        Uri withAppendedId;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = fibVar.O0;
        if (file != null) {
            if (!TextUtils.equals(this.w, file.getPath())) {
                this.w = fibVar.O0.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final hr7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        fib fibVar2 = fibVar;
                        final hr7 hr7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(fibVar2.O0.getPath(), options);
                                fib.B(options, nm.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(fibVar2.O0.getPath(), options);
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile;
                                        hr7 hr7Var2 = hr7Var;
                                        switch (b2) {
                                            case 0:
                                                hr7Var2.b.d0(bitmap);
                                                return;
                                            default:
                                                hr7Var2.b.d0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(fibVar2.L.getPath(), options2);
                                fib.B(options2, nm.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(fibVar2.L.getPath(), options2);
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile2;
                                        hr7 hr7Var2 = hr7Var;
                                        switch (b2) {
                                            case 0:
                                                hr7Var2.b.d0(bitmap);
                                                return;
                                            default:
                                                hr7Var2.b.d0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        } else if (fibVar.K) {
            Bitmap bitmap = fibVar.M0;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap == null && (str = fibVar.N) != null && str.startsWith("vthumb://")) {
                if (!TextUtils.equals(this.w, fibVar.N)) {
                    String str2 = fibVar.N;
                    this.w = str2;
                    long parseLong = Long.parseLong(str2.substring(9));
                    if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            if (fibVar.K) {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
                            } else {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
                            }
                            bitmap = getContext().getContentResolver().loadThumbnail(withAppendedId, new Size(nm.M(94.0f), nm.M(112.0f)), null);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    return;
                }
            }
            this.b.d0(bitmap);
        } else {
            File file2 = fibVar.L;
            if (file2 != null && !TextUtils.equals(this.w, file2.getPath())) {
                this.w = fibVar.L.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final hr7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        fib fibVar2 = fibVar;
                        final hr7 hr7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(fibVar2.O0.getPath(), options);
                                fib.B(options, nm.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(fibVar2.O0.getPath(), options);
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile;
                                        hr7 hr7Var2 = hr7Var;
                                        switch (b2) {
                                            case 0:
                                                hr7Var2.b.d0(bitmap2);
                                                return;
                                            default:
                                                hr7Var2.b.d0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(fibVar2.L.getPath(), options2);
                                fib.B(options2, nm.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(fibVar2.L.getPath(), options2);
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile2;
                                        hr7 hr7Var2 = hr7Var;
                                        switch (b2) {
                                            case 0:
                                                hr7Var2.b.d0(bitmap2);
                                                return;
                                            default:
                                                hr7Var2.b.d0(bitmap2);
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
            this.I.a(z);
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(nm.M(2.0f), nm.M(4.0f), nm.M(94.0f), nm.M(112.0f));
        imageReceiver.g(canvas);
        Paint paint = this.c;
        paint.setStrokeWidth(nm.M(1.5f));
        float e = this.I.e(this.f);
        if (e > 0.0f) {
            RectF rectF = nm.P;
            rectF.set(nm.M(2.0f), nm.M(4.0f), nm.M(96.0f), nm.M(116.0f));
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
        }
        this.x = (getWidth() - nm.M(17.163f)) - nm.M(3.0f);
        this.y = nm.M(3.0f) + nm.M(17.833f);
        this.H = nm.M(12.833f);
        float e2 = this.J.e(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        int i = (e2 > 0.0f ? 1 : (e2 == 0.0f ? 0 : -1));
        if (i > 0) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (e2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.H, paint2);
        }
        paint.setAlpha(255);
        canvas.drawCircle(this.x, this.y, this.H - nm.M(1.0f), paint);
        if (i > 0) {
            float f = this.x;
            float f2 = this.H;
            float f3 = this.y;
            uo uoVar = this.e;
            uoVar.o(f - f2, f3, f + f2, f3);
            uoVar.C = (int) (e2 * 255.0f);
            uoVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(98.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(120.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View.OnClickListener onClickListener;
        if (motionEvent.getX() >= this.x - nm.M(14.0f) && motionEvent.getX() <= this.x + nm.M(14.0f) && motionEvent.getY() >= this.y - nm.M(14.0f) && motionEvent.getY() <= this.y + nm.M(14.0f)) {
            z = true;
        } else {
            z = false;
        }
        int action = motionEvent.getAction();
        m61 m61Var = this.r;
        if (action == 0) {
            m61Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (m61Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            m61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            m61Var.c(false);
        }
        if (m61Var.i || super.onTouchEvent(motionEvent)) {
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
            this.d.setColor(yle.u0(yle.xi, this.a));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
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
