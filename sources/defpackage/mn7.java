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
public final class mn7 extends View implements otb {
    public float E;
    public final tm F;
    public final tm G;
    public final rtb a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final tn e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final t51 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public mn7(Context context, rtb rtbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        tn tnVar = new tn(false, false, false);
        this.e = tnVar;
        this.r = new t51(this);
        this.s = -1;
        j63 j63Var = j63.h;
        this.F = new tm(this, 0L, 320L, j63Var);
        this.G = new tm(this, 0L, 320L, j63Var);
        tnVar.setCallback(this);
        tnVar.u(-1);
        tnVar.b = 17;
        tnVar.w(ol.M(16.0f));
        tnVar.x(ol.o1("fonts/num.otf"));
        tnVar.N = ol.q.x;
        tnVar.n(0.65f, 480L, j63Var);
        tnVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = rtbVar;
        paint2.setColor(wtb.v0(wtb.Fi, rtbVar));
        imageReceiver.q0(ol.M(6.0f));
        d5f.a(this);
    }

    public final void a(int i, int i2, final vdb vdbVar) {
        String str;
        Uri withAppendedId;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = vdbVar.O0;
        if (file != null) {
            if (!TextUtils.equals(this.w, file.getPath())) {
                this.w = vdbVar.O0.getPath();
                Utilities.g.c(new Runnable(this) {
                    public final mn7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        vdb vdbVar2 = vdbVar;
                        final mn7 mn7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(vdbVar2.O0.getPath(), options);
                                vdb.B(options, ol.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(vdbVar2.O0.getPath(), options);
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile;
                                        mn7 mn7Var2 = mn7Var;
                                        switch (b2) {
                                            case 0:
                                                mn7Var2.b.f0(bitmap);
                                                return;
                                            default:
                                                mn7Var2.b.f0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(vdbVar2.L.getPath(), options2);
                                vdb.B(options2, ol.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(vdbVar2.L.getPath(), options2);
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile2;
                                        mn7 mn7Var2 = mn7Var;
                                        switch (b2) {
                                            case 0:
                                                mn7Var2.b.f0(bitmap);
                                                return;
                                            default:
                                                mn7Var2.b.f0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        } else if (vdbVar.K) {
            Bitmap bitmap = vdbVar.M0;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap == null && (str = vdbVar.N) != null && str.startsWith("vthumb://")) {
                if (!TextUtils.equals(this.w, vdbVar.N)) {
                    String str2 = vdbVar.N;
                    this.w = str2;
                    long parseLong = Long.parseLong(str2.substring(9));
                    if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            if (vdbVar.K) {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
                            } else {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
                            }
                            bitmap = getContext().getContentResolver().loadThumbnail(withAppendedId, new Size(ol.M(94.0f), ol.M(112.0f)), null);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    return;
                }
            }
            this.b.f0(bitmap);
        } else {
            File file2 = vdbVar.L;
            if (file2 != null && !TextUtils.equals(this.w, file2.getPath())) {
                this.w = vdbVar.L.getPath();
                Utilities.g.c(new Runnable(this) {
                    public final mn7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        vdb vdbVar2 = vdbVar;
                        final mn7 mn7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(vdbVar2.O0.getPath(), options);
                                vdb.B(options, ol.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(vdbVar2.O0.getPath(), options);
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile;
                                        mn7 mn7Var2 = mn7Var;
                                        switch (b2) {
                                            case 0:
                                                mn7Var2.b.f0(bitmap2);
                                                return;
                                            default:
                                                mn7Var2.b.f0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(vdbVar2.L.getPath(), options2);
                                vdb.B(options2, ol.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(vdbVar2.L.getPath(), options2);
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile2;
                                        mn7 mn7Var2 = mn7Var;
                                        switch (b2) {
                                            case 0:
                                                mn7Var2.b.f0(bitmap2);
                                                return;
                                            default:
                                                mn7Var2.b.f0(bitmap2);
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
        imageReceiver.i0(ol.M(2.0f), ol.M(4.0f), ol.M(94.0f), ol.M(112.0f));
        imageReceiver.h(canvas, null);
        Paint paint = this.c;
        paint.setStrokeWidth(ol.M(1.5f));
        float d = this.F.d(this.f);
        if (d > 0.0f) {
            RectF rectF = ol.P;
            rectF.set(ol.M(2.0f), ol.M(4.0f), ol.M(96.0f), ol.M(116.0f));
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint);
        }
        this.x = (getWidth() - ol.M(17.163f)) - ol.M(3.0f);
        this.y = ol.M(3.0f) + ol.M(17.833f);
        this.E = ol.M(12.833f);
        float d2 = this.G.d(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        int i = (d2 > 0.0f ? 1 : (d2 == 0.0f ? 0 : -1));
        if (i > 0) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (d2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.E, paint2);
        }
        paint.setAlpha(255);
        canvas.drawCircle(this.x, this.y, this.E - ol.M(1.0f), paint);
        if (i > 0) {
            float f = this.x;
            float f2 = this.E;
            float f3 = this.y;
            tn tnVar = this.e;
            tnVar.o(f - f2, f3, f + f2, f3);
            tnVar.C = (int) (d2 * 255.0f);
            tnVar.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(98.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(120.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View.OnClickListener onClickListener;
        if (motionEvent.getX() >= this.x - ol.M(14.0f) && motionEvent.getX() <= this.x + ol.M(14.0f) && motionEvent.getY() >= this.y - ol.M(14.0f) && motionEvent.getY() <= this.y + ol.M(14.0f)) {
            z = true;
        } else {
            z = false;
        }
        int action = motionEvent.getAction();
        t51 t51Var = this.r;
        if (action == 0) {
            t51Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (t51Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            t51Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            t51Var.c(false);
        }
        if (t51Var.i || super.onTouchEvent(motionEvent)) {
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
            this.d.setColor(wtb.v0(wtb.Fi, this.a));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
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
