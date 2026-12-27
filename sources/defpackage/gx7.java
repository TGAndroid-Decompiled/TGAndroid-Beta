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
public final class gx7 extends View implements hrd {
    public float H;
    public final go I;
    public final go J;
    public final krd a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final hp e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final p71 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public gx7(Context context, krd krdVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        hp hpVar = new hp(false, false, false);
        this.e = hpVar;
        this.r = new p71(this);
        this.s = -1;
        d93 d93Var = d93.h;
        this.I = new go(this, 0L, 320L, d93Var);
        this.J = new go(this, 0L, 320L, d93Var);
        hpVar.setCallback(this);
        hpVar.u(-1);
        hpVar.b = 17;
        hpVar.w(an.M(16.0f));
        hpVar.x(an.r1("fonts/num.otf"));
        hpVar.N = an.q.x;
        hpVar.n(0.65f, 480L, d93Var);
        hpVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = krdVar;
        paint2.setColor(ord.u0(ord.xi, krdVar));
        imageReceiver.p0(an.M(6.0f));
        m6h.a(this);
    }

    public final void a(int i, int i2, final urb urbVar) {
        String str;
        Uri withAppendedId;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = urbVar.O0;
        if (file != null) {
            if (!TextUtils.equals(this.w, file.getPath())) {
                this.w = urbVar.O0.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final gx7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        urb urbVar2 = urbVar;
                        final gx7 gx7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(urbVar2.O0.getPath(), options);
                                urb.B(options, an.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(urbVar2.O0.getPath(), options);
                                an.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile;
                                        gx7 gx7Var2 = gx7Var;
                                        switch (b2) {
                                            case 0:
                                                gx7Var2.b.e0(bitmap);
                                                return;
                                            default:
                                                gx7Var2.b.e0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(urbVar2.L.getPath(), options2);
                                urb.B(options2, an.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(urbVar2.L.getPath(), options2);
                                an.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile2;
                                        gx7 gx7Var2 = gx7Var;
                                        switch (b2) {
                                            case 0:
                                                gx7Var2.b.e0(bitmap);
                                                return;
                                            default:
                                                gx7Var2.b.e0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        } else if (urbVar.K) {
            Bitmap bitmap = urbVar.M0;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap == null && (str = urbVar.N) != null && str.startsWith("vthumb://")) {
                if (!TextUtils.equals(this.w, urbVar.N)) {
                    String str2 = urbVar.N;
                    this.w = str2;
                    long parseLong = Long.parseLong(str2.substring(9));
                    if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            if (urbVar.K) {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
                            } else {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
                            }
                            bitmap = getContext().getContentResolver().loadThumbnail(withAppendedId, new Size(an.M(94.0f), an.M(112.0f)), null);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    return;
                }
            }
            this.b.e0(bitmap);
        } else {
            File file2 = urbVar.L;
            if (file2 != null && !TextUtils.equals(this.w, file2.getPath())) {
                this.w = urbVar.L.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final gx7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        urb urbVar2 = urbVar;
                        final gx7 gx7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(urbVar2.O0.getPath(), options);
                                urb.B(options, an.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(urbVar2.O0.getPath(), options);
                                an.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile;
                                        gx7 gx7Var2 = gx7Var;
                                        switch (b2) {
                                            case 0:
                                                gx7Var2.b.e0(bitmap2);
                                                return;
                                            default:
                                                gx7Var2.b.e0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(urbVar2.L.getPath(), options2);
                                urb.B(options2, an.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(urbVar2.L.getPath(), options2);
                                an.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile2;
                                        gx7 gx7Var2 = gx7Var;
                                        switch (b2) {
                                            case 0:
                                                gx7Var2.b.e0(bitmap2);
                                                return;
                                            default:
                                                gx7Var2.b.e0(bitmap2);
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
        imageReceiver.h0(an.M(2.0f), an.M(4.0f), an.M(94.0f), an.M(112.0f));
        imageReceiver.g(canvas);
        Paint paint = this.c;
        paint.setStrokeWidth(an.M(1.5f));
        float e = this.I.e(this.f);
        if (e > 0.0f) {
            RectF rectF = an.P;
            rectF.set(an.M(2.0f), an.M(4.0f), an.M(96.0f), an.M(116.0f));
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint);
        }
        this.x = (getWidth() - an.M(17.163f)) - an.M(3.0f);
        this.y = an.M(3.0f) + an.M(17.833f);
        this.H = an.M(12.833f);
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
        canvas.drawCircle(this.x, this.y, this.H - an.M(1.0f), paint);
        if (i > 0) {
            float f = this.x;
            float f2 = this.H;
            float f3 = this.y;
            hp hpVar = this.e;
            hpVar.o(f - f2, f3, f + f2, f3);
            hpVar.C = (int) (e2 * 255.0f);
            hpVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(98.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(120.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View.OnClickListener onClickListener;
        if (motionEvent.getX() >= this.x - an.M(14.0f) && motionEvent.getX() <= this.x + an.M(14.0f) && motionEvent.getY() >= this.y - an.M(14.0f) && motionEvent.getY() <= this.y + an.M(14.0f)) {
            z = true;
        } else {
            z = false;
        }
        int action = motionEvent.getAction();
        p71 p71Var = this.r;
        if (action == 0) {
            p71Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (p71Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            p71Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            p71Var.c(false);
        }
        if (p71Var.i || super.onTouchEvent(motionEvent)) {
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
            this.d.setColor(ord.u0(ord.xi, this.a));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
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
