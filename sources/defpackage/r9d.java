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
public class r9d extends FrameLayout {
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
    public final p9d d;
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

    public r9d(Context context, boolean z, boolean z2, boolean z3, boolean z4) {
        super(context);
        this.H = 1.0f;
        this.K = new ArrayList();
        this.T = 1.0f;
        this.U = 1.0f;
        this.V = 1.0f;
        this.a = z2;
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        p9d p9dVar = new p9d(this, context);
        this.d = p9dVar;
        p9dVar.setFpsReduction(30.0f);
        p9dVar.setOpaque(false);
        p9dVar.setEnableHardwareScaler(true);
        p9dVar.setIsCamera(!z2);
        if (!z) {
            if (z2) {
                View view = new View(context);
                this.h = view;
                view.setBackgroundColor(-14999773);
                addView(view, mgf.c(-1.0f, -1));
                if (z4) {
                    TextureView textureView = new TextureView(context);
                    this.e = textureView;
                    addView(textureView, mgf.e(-1, -2, 17));
                }
                p9dVar.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
                addView(p9dVar, mgf.e(-1, -2, 17));
            } else {
                if (z4) {
                    TextureView textureView2 = new TextureView(context);
                    this.e = textureView2;
                    addView(textureView2, mgf.e(-1, -2, 17));
                }
                addView(p9dVar, mgf.e(-1, -2, 17));
            }
        } else {
            if (z4) {
                TextureView textureView3 = new TextureView(context);
                this.e = textureView3;
                addView(textureView3, mgf.e(-1, -2, 17));
            }
            addView(p9dVar);
        }
        addView(imageView);
        TextureView textureView4 = this.e;
        if (textureView4 != null) {
            textureView4.setOpaque(false);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.r = frameLayout;
        frameLayout.setBackground(new dv7(false, -14602694, -13935795, -14395293, -14203560));
        addView(frameLayout, mgf.c(-1.0f, -1));
        frameLayout.setVisibility(8);
        ImageView imageView2 = new ImageView(getContext());
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131232710);
        frameLayout.addView(imageView2, mgf.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        this.w = textView;
        textView.setText(xo6.M0(2131742664, null));
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.o());
        frameLayout.addView(textView, mgf.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        if (z3) {
            setOutlineProvider(new co0(this, (byte) 10));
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
            p9d p9dVar = this.d;
            this.W = p9dVar.getMeasuredWidth();
            p9dVar.getMeasuredHeight();
            this.I = true;
            requestLayout();
        }
    }

    public void b() {
        invalidate();
        p9d p9dVar = this.d;
        if (p9dVar.getAlpha() != 1.0f) {
            p9dVar.animate().setDuration(300L).alpha(1.0f);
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
            f2 = xyb.x(0.4f, scaleX, f, 1.0f / scaleX);
        } else {
            f2 = 1.0f - (0.4f * f);
        }
        ImageView imageView = this.s;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        imageView.setTranslationY(cn.M(60.0f) * f);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        boolean z = cn.n0;
        p9d p9dVar = this.d;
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
            if (p9dVar != null) {
                canvas.save();
                canvas.translate(p9dVar.getX(), p9dVar.getY());
                Bitmap bitmap2 = p9dVar.getBitmap();
                if (bitmap2 != null) {
                    canvas.scale(p9dVar.getWidth() / bitmap2.getWidth(), p9dVar.getHeight() / bitmap2.getHeight());
                    canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                }
                canvas.restore();
            }
        }
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0 && p9dVar.c.S) {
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
        if (cn.n0 && (view == this.d || view == this.e)) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public void e() {
        TextureView textureView = this.e;
        if (textureView != null) {
            ViewGroup.LayoutParams layoutParams = textureView.getLayoutParams();
            p9d p9dVar = this.d;
            layoutParams.width = p9dVar.getMeasuredWidth();
            textureView.getLayoutParams().height = p9dVar.getMeasuredHeight();
        }
    }

    public View getPlaceholderView() {
        if (this.n == null) {
            View view = new View(getContext());
            this.n = view;
            addView(view, mgf.g());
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
        p9d p9dVar = this.d;
        if (!z2) {
            p9dVar.f();
        }
        if (this.e0 == 3) {
            if (textureView != null) {
                textureView.setScaleX(this.b0);
                textureView.setScaleY(this.b0);
                return;
            }
            return;
        }
        if (p9dVar.getMeasuredHeight() != 0 && p9dVar.getMeasuredWidth() != 0 && getMeasuredHeight() != 0 && getMeasuredWidth() != 0) {
            byte b = this.e0;
            if (b == 0) {
                this.a0 = Math.max(getMeasuredHeight() / p9dVar.getMeasuredHeight(), getMeasuredWidth() / p9dVar.getMeasuredWidth());
            } else if (b == 2) {
                if (Math.abs((getMeasuredHeight() / getMeasuredWidth()) - 1.0f) < 0.02f) {
                    this.a0 = Math.max(getMeasuredHeight() / p9dVar.getMeasuredHeight(), getMeasuredWidth() / p9dVar.getMeasuredWidth());
                } else if (getMeasuredWidth() > getMeasuredHeight() && p9dVar.getMeasuredHeight() > p9dVar.getMeasuredWidth()) {
                    this.a0 = Math.max(getMeasuredHeight() / p9dVar.getMeasuredHeight(), (getMeasuredWidth() / 2.0f) / p9dVar.getMeasuredWidth());
                } else {
                    this.a0 = Math.min(getMeasuredHeight() / p9dVar.getMeasuredHeight(), getMeasuredWidth() / p9dVar.getMeasuredWidth());
                }
            } else if (b == 1) {
                this.a0 = Math.min(getMeasuredHeight() / p9dVar.getMeasuredHeight(), getMeasuredWidth() / p9dVar.getMeasuredWidth());
                if (this.g0 && !this.j0 && this.f0 == null && !this.I) {
                    this.S = (getMeasuredWidth() - p9dVar.getMeasuredWidth()) / 2.0f;
                    this.R = (getMeasuredHeight() - p9dVar.getMeasuredHeight()) / 2.0f;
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
            this.T /= p9dVar.getMeasuredWidth() / this.W;
            this.U /= p9dVar.getMeasuredWidth() / this.W;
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
            p9dVar.setScaleX(this.T);
            p9dVar.setScaleY(this.T);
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
                    r9d r9dVar = r9d.this;
                    r9dVar.h0 = f6;
                    r9dVar.R = r9dVar.P * floatValue;
                    r9dVar.S = r9dVar.Q * floatValue;
                    r9dVar.invalidateOutline();
                    r9dVar.invalidate();
                    float f7 = (r9dVar.a0 * f6) + (f3 * floatValue);
                    p9d p9dVar2 = r9dVar.d;
                    p9dVar2.setScaleX(f7);
                    p9dVar2.setScaleY(f7);
                    float f8 = (r9dVar.b0 * f6) + (f4 * floatValue);
                    TextureView textureView2 = r9dVar.e;
                    if (textureView2 != null) {
                        textureView2.setScaleX(f8);
                        textureView2.setScaleY(f8);
                    }
                    r9dVar.setTranslationX(f2 * floatValue);
                    r9dVar.setTranslationY(f * floatValue);
                    r9dVar.d0 = (r9dVar.c0 * f6) + (f5 * floatValue);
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
            this.f0.setInterpolator(m93.f);
            this.f0.addListener(new q9d(this, (byte) 0));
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
            p9dVar.setScaleX(this.a0);
            p9dVar.setScaleY(this.a0);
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
        p9d p9dVar = this.d;
        if (!z) {
            this.i0 = true;
            p9dVar.setScreenRotation(((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation());
            this.i0 = false;
        }
        super.onMeasure(i, i2);
        e();
        super.onMeasure(i, i2);
        p9dVar.f();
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
        p9d p9dVar = this.d;
        if (z2) {
            p9dVar.setVisibility(8);
            if (textureView != null) {
                textureView.setVisibility(8);
            }
            this.f.setVisibility(8);
            return;
        }
        p9dVar.setVisibility(0);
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

    public void setStub(r9d r9dVar) {
        if (this.c) {
            return;
        }
        Bitmap bitmap = r9dVar.d.getBitmap();
        ImageView imageView = this.f;
        if (bitmap != null && bitmap.getPixel(0, 0) != 0) {
            imageView.setImageBitmap(bitmap);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            imageView.setImageDrawable(r9dVar.f.getDrawable());
        }
        this.H = 1.0f;
        imageView.setVisibility(0);
        imageView.setAlpha(1.0f);
    }

    public void setThumb(Bitmap bitmap) {
        this.x = bitmap;
    }

    public r9d(Context context, boolean z, boolean z2) {
        this(context, z, z2, true, false);
    }
}
