package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.webrtc.RendererCommon;
public class e7d extends FrameLayout {
    public float H;
    public boolean I;
    public long J;
    public final ArrayList K;
    public int L;
    public int M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public final boolean a;
    public float a0;
    public float b;
    public float b0;
    public boolean c;
    public float c0;
    public final d7d d;
    public float d0;
    public final TextureView e;
    public byte e0;
    public final ImageView f;
    public ValueAnimator f0;
    public boolean g0;
    public final View h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public View n;
    public final FrameLayout r;
    public final ImageView s;
    public final TextView w;
    public Bitmap x;
    public final Bitmap y;

    public e7d(Context context, boolean z, boolean z2, boolean z3, boolean z4) {
        super(context);
        this.H = 1.0f;
        this.K = new ArrayList();
        this.T = 1.0f;
        this.U = 1.0f;
        this.V = 1.0f;
        this.a = z2;
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        d7d d7dVar = new d7d(this, context);
        this.d = d7dVar;
        d7dVar.setFpsReduction(30.0f);
        d7dVar.setOpaque(false);
        d7dVar.setEnableHardwareScaler(true);
        d7dVar.setIsCamera(!z2);
        if (!z) {
            if (z2) {
                View view = new View(context);
                this.h = view;
                view.setBackgroundColor(-14999773);
                addView(view, zdf.c(-1.0f, -1));
                if (z4) {
                    TextureView textureView = new TextureView(context);
                    this.e = textureView;
                    addView(textureView, zdf.e(-1, -2, 17));
                }
                d7dVar.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
                addView(d7dVar, zdf.e(-1, -2, 17));
            } else {
                if (z4) {
                    TextureView textureView2 = new TextureView(context);
                    this.e = textureView2;
                    addView(textureView2, zdf.e(-1, -2, 17));
                }
                addView(d7dVar, zdf.e(-1, -2, 17));
            }
        } else {
            if (z4) {
                TextureView textureView3 = new TextureView(context);
                this.e = textureView3;
                addView(textureView3, zdf.e(-1, -2, 17));
            }
            addView(d7dVar);
        }
        addView(imageView);
        TextureView textureView4 = this.e;
        if (textureView4 != null) {
            textureView4.setOpaque(false);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.r = frameLayout;
        frameLayout.setBackground(new rt7(false, -14602694, -13935795, -14395293, -14203560));
        addView(frameLayout, zdf.c(-1.0f, -1));
        frameLayout.setVisibility(8);
        ImageView imageView2 = new ImageView(getContext());
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131232709);
        frameLayout.addView(imageView2, zdf.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        this.w = textView;
        textView.setText(on6.M0(2131742740, null));
        textView.setGravity(17);
        textView.setLineSpacing(cm.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cm.o());
        frameLayout.addView(textView, zdf.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        if (z3) {
            setOutlineProvider(new bn0(this, (byte) 10));
            setClipToOutline(true);
        }
        if (z && this.y == null) {
            try {
                Bitmap decodeFile = BitmapFactory.decodeFile(new File(a.h(), "voip_icthumb.jpg").getAbsolutePath());
                this.y = decodeFile;
                if (decodeFile == null) {
                    decodeFile = BitmapFactory.decodeFile(new File(a.h(), "icthumb.jpg").getAbsolutePath());
                    this.y = decodeFile;
                }
                imageView.setImageBitmap(decodeFile);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            } catch (Throwable unused) {
            }
        }
        if (!z2) {
            this.d.setScreenRotation(((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation());
        }
    }

    public void a() {
        if (!this.I && getMeasuredHeight() != 0 && getMeasuredWidth() != 0) {
            this.L = getMeasuredHeight();
            this.M = getMeasuredWidth();
            if (this.j0 && getParent() != null) {
                View view = (View) getParent();
                this.N = view.getY();
                this.O = view.getX();
            } else {
                this.N = getY();
                this.O = getX();
            }
            this.T = this.a0;
            this.U = this.b0;
            this.V = this.c0;
            d7d d7dVar = this.d;
            this.W = d7dVar.getMeasuredWidth();
            d7dVar.getMeasuredHeight();
            this.I = true;
            requestLayout();
        }
    }

    public void b() {
        invalidate();
        d7d d7dVar = this.d;
        if (d7dVar.getAlpha() != 1.0f) {
            d7dVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
    }

    public final void c() {
        Bitmap bitmap = this.d.getBitmap(150, 150);
        if (bitmap != null && bitmap.getPixel(0, 0) != 0) {
            Utilities.blurBitmap(bitmap, 3);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(a.h(), "voip_icthumb.jpg"));
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.close();
            } catch (Throwable unused) {
            }
        }
    }

    public final void d(boolean z, float f) {
        float f2;
        if (!this.c) {
            return;
        }
        float scaleX = ((View) getParent()).getScaleX();
        this.w.setAlpha(1.0f - f);
        if (!z) {
            f2 = cyb.x(0.4f, scaleX, f, 1.0f / scaleX);
        } else {
            f2 = 1.0f - (0.4f * f);
        }
        ImageView imageView = this.s;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        imageView.setTranslationY(cm.M(60.0f) * f);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        boolean z = cm.n0;
        d7d d7dVar = this.d;
        if (z) {
            TextureView textureView = this.e;
            if (textureView != null) {
                canvas.save();
                canvas.translate(textureView.getX(), textureView.getY());
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.scale(textureView.getWidth() / bitmap.getWidth(), textureView.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
                canvas.restore();
            }
            if (d7dVar != null) {
                canvas.save();
                canvas.translate(d7dVar.getX(), d7dVar.getY());
                Bitmap bitmap2 = d7dVar.getBitmap();
                if (bitmap2 != null) {
                    canvas.scale(d7dVar.getWidth() / bitmap2.getWidth(), d7dVar.getHeight() / bitmap2.getHeight());
                    canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                }
                canvas.restore();
            }
        }
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0 && d7dVar.c.S) {
            float f = this.H - 0.10666667f;
            this.H = f;
            if (f <= 0.0f) {
                this.H = 0.0f;
                imageView.setVisibility(8);
                return;
            }
            invalidate();
            imageView.setAlpha(this.H);
        }
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (cm.n0 && (view == this.d || view == this.e)) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public void e() {
        TextureView textureView = this.e;
        if (textureView != null) {
            ViewGroup.LayoutParams layoutParams = textureView.getLayoutParams();
            d7d d7dVar = this.d;
            layoutParams.width = d7dVar.getMeasuredWidth();
            textureView.getLayoutParams().height = d7dVar.getMeasuredHeight();
        }
    }

    public View getPlaceholderView() {
        if (this.n == null) {
            View view = new View(getContext());
            this.n = view;
            addView(view, zdf.g());
        }
        return this.n;
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float top;
        float left;
        super.onLayout(z, i, i2, i3, i4);
        TextureView textureView = this.e;
        if (textureView != null) {
            this.b0 = Math.max(getMeasuredHeight() / textureView.getMeasuredHeight(), getMeasuredWidth() / textureView.getMeasuredWidth());
        }
        boolean z2 = this.a;
        d7d d7dVar = this.d;
        if (!z2) {
            d7dVar.f();
        }
        if (this.e0 == 3) {
            if (textureView != null) {
                textureView.setScaleX(this.b0);
                textureView.setScaleY(this.b0);
                return;
            }
            return;
        }
        if (d7dVar.getMeasuredHeight() != 0 && d7dVar.getMeasuredWidth() != 0 && getMeasuredHeight() != 0 && getMeasuredWidth() != 0) {
            byte b = this.e0;
            if (b == 0) {
                this.a0 = Math.max(getMeasuredHeight() / d7dVar.getMeasuredHeight(), getMeasuredWidth() / d7dVar.getMeasuredWidth());
            } else if (b == 2) {
                if (Math.abs((getMeasuredHeight() / getMeasuredWidth()) - 1.0f) < 0.02f) {
                    this.a0 = Math.max(getMeasuredHeight() / d7dVar.getMeasuredHeight(), getMeasuredWidth() / d7dVar.getMeasuredWidth());
                } else if (getMeasuredWidth() > getMeasuredHeight() && d7dVar.getMeasuredHeight() > d7dVar.getMeasuredWidth()) {
                    this.a0 = Math.max(getMeasuredHeight() / d7dVar.getMeasuredHeight(), (getMeasuredWidth() / 2.0f) / d7dVar.getMeasuredWidth());
                } else {
                    this.a0 = Math.min(getMeasuredHeight() / d7dVar.getMeasuredHeight(), getMeasuredWidth() / d7dVar.getMeasuredWidth());
                }
            } else if (b == 1) {
                this.a0 = Math.min(getMeasuredHeight() / d7dVar.getMeasuredHeight(), getMeasuredWidth() / d7dVar.getMeasuredWidth());
                if (this.g0 && !this.j0 && this.f0 == null && !this.I) {
                    this.S = (getMeasuredWidth() - d7dVar.getMeasuredWidth()) / 2.0f;
                    this.R = (getMeasuredHeight() - d7dVar.getMeasuredHeight()) / 2.0f;
                    invalidateOutline();
                }
            }
        } else {
            this.a0 = 1.0f;
            if (this.f0 == null && !this.I) {
                this.S = 0.0f;
                this.R = 0.0f;
            }
        }
        if (this.x != null) {
            this.c0 = Math.max(getMeasuredWidth() / this.x.getWidth(), getMeasuredHeight() / this.x.getHeight());
        }
        if (this.I) {
            this.T /= d7dVar.getMeasuredWidth() / this.W;
            this.U /= d7dVar.getMeasuredWidth() / this.W;
            this.I = false;
            if (this.j0 && getParent() != null) {
                View view = (View) getParent();
                top = this.N - view.getTop();
                left = this.O - view.getLeft();
            } else {
                top = this.N - getTop();
                left = this.O - getLeft();
            }
            this.P = 0.0f;
            this.Q = 0.0f;
            if (this.L != getMeasuredHeight()) {
                float measuredHeight = (getMeasuredHeight() - this.L) / 2.0f;
                this.P = measuredHeight;
                top -= measuredHeight;
            }
            final float f = top;
            if (this.M != getMeasuredWidth()) {
                float measuredWidth = (getMeasuredWidth() - this.M) / 2.0f;
                this.Q = measuredWidth;
                left -= measuredWidth;
            }
            final float f2 = left;
            setTranslationY(f);
            setTranslationX(f2);
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.f0.cancel();
            }
            d7dVar.setScaleX(this.T);
            d7dVar.setScaleY(this.T);
            if (textureView != null) {
                textureView.setScaleX(this.U);
                textureView.setScaleY(this.U);
            }
            this.R = this.P;
            this.S = this.Q;
            invalidateOutline();
            invalidate();
            final float f3 = this.T;
            final float f4 = this.U;
            final float f5 = this.V;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.f0 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f6 = 1.0f - floatValue;
                    e7d e7dVar = e7d.this;
                    e7dVar.h0 = f6;
                    e7dVar.R = e7dVar.P * floatValue;
                    e7dVar.S = e7dVar.Q * floatValue;
                    e7dVar.invalidateOutline();
                    e7dVar.invalidate();
                    float f7 = (e7dVar.a0 * f6) + (f3 * floatValue);
                    d7d d7dVar2 = e7dVar.d;
                    d7dVar2.setScaleX(f7);
                    d7dVar2.setScaleY(f7);
                    float f8 = (e7dVar.b0 * f6) + (f4 * floatValue);
                    TextureView textureView2 = e7dVar.e;
                    if (textureView2 != null) {
                        textureView2.setScaleX(f8);
                        textureView2.setScaleY(f8);
                    }
                    e7dVar.setTranslationX(f2 * floatValue);
                    e7dVar.setTranslationY(f * floatValue);
                    e7dVar.d0 = (e7dVar.c0 * f6) + (f5 * floatValue);
                }
            });
            long j = this.J;
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            ValueAnimator valueAnimator2 = this.f0;
            if (i5 != 0) {
                valueAnimator2.setDuration(j);
            } else {
                valueAnimator2.setDuration(350L);
            }
            this.f0.setInterpolator(i83.f);
            this.f0.addListener(new ckb(this, (byte) 28));
            this.f0.start();
            ArrayList arrayList = this.K;
            if (!arrayList.isEmpty()) {
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    ((Animator) arrayList.get(i6)).start();
                }
            }
            arrayList.clear();
            this.J = 0L;
        } else if (this.f0 == null) {
            d7dVar.setScaleX(this.a0);
            d7dVar.setScaleY(this.a0);
            if (textureView != null) {
                textureView.setScaleX(this.b0);
                textureView.setScaleY(this.b0);
            }
            this.d0 = this.c0;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.a;
        d7d d7dVar = this.d;
        if (!z) {
            this.i0 = true;
            d7dVar.setScreenRotation(((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation());
            this.i0 = false;
        }
        super.onMeasure(i, i2);
        e();
        super.onMeasure(i, i2);
        d7dVar.f();
    }

    @Override
    public void requestLayout() {
        if (this.i0) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimateNextDuration(long j) {
        this.J = j;
    }

    public void setAnimateWithParent(boolean z) {
        this.j0 = z;
    }

    public void setIsScreencast(boolean z) {
        int i;
        this.c = z;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.r.setVisibility(i);
        boolean z2 = this.c;
        TextureView textureView = this.e;
        d7d d7dVar = this.d;
        if (z2) {
            d7dVar.setVisibility(8);
            if (textureView != null) {
                textureView.setVisibility(8);
            }
            this.f.setVisibility(8);
            return;
        }
        d7dVar.setVisibility(0);
        if (textureView != null) {
            textureView.setVisibility(0);
        }
    }

    public void setRoundCorners(float f) {
        if (this.b != f) {
            this.b = f;
            invalidateOutline();
        }
    }

    public void setStub(e7d e7dVar) {
        if (this.c) {
            return;
        }
        Bitmap bitmap = e7dVar.d.getBitmap();
        ImageView imageView = this.f;
        if (bitmap != null && bitmap.getPixel(0, 0) != 0) {
            imageView.setImageBitmap(bitmap);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            imageView.setImageDrawable(e7dVar.f.getDrawable());
        }
        this.H = 1.0f;
        imageView.setVisibility(0);
        imageView.setAlpha(1.0f);
    }

    public void setThumb(Bitmap bitmap) {
        this.x = bitmap;
    }

    public e7d(Context context, boolean z, boolean z2) {
        this(context, z, z2, true, false);
    }
}
