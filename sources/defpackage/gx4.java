package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.CheckBoxBase;
public final class gx4 extends FrameLayout {
    public static int e0;
    public float E;
    public float F;
    public StaticLayout G;
    public float H;
    public float I;
    public final FrameLayout J;
    public final bb K;
    public final float L;
    public final boolean M;
    public dx4 N;
    public dx4 O;
    public String P;
    public final wk4 Q;
    public dr3 R;
    public String S;
    public Object T;
    public qi4 U;
    public boolean V;
    public boolean W;
    public Bitmap a;
    private final Path a0;
    public final Paint b;
    public final float[] b0;
    public final Paint c;
    public final Paint c0;
    public final Paint d;
    public LinearGradient e;
    public final Matrix f;
    public final Matrix h;
    public final Paint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Drawable w;
    public boolean x;
    public StaticLayout y;
    public static final ArrayList d0 = new ArrayList();
    public static final HashMap f0 = new HashMap();
    public static final fx4 g0 = new fx4(45, (byte) 0);

    public gx4(Context context, e83 e83Var, float f, boolean z) {
        super(context);
        this.b = new Paint(3);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        this.f = new Matrix();
        this.h = new Matrix();
        Paint paint2 = new Paint(1);
        this.n = paint2;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.s = textPaint2;
        this.Q = new wk4(this, (byte) 11);
        this.a0 = new Path();
        this.b0 = new float[8];
        this.c0 = new Paint(1);
        this.L = f;
        this.M = z;
        paint.setColor(285212671);
        paint2.setColor(1275068416);
        textPaint.setTypeface(am.o());
        textPaint.setTextSize(am.O(12.66f));
        textPaint.setColor(-1);
        textPaint2.setTextSize(am.M(11.33f));
        textPaint2.setColor(-1);
        this.w = context.getResources().getDrawable(2131232575).mutate();
        bb bbVar = new bb(this, context, e83Var);
        this.K = bbVar;
        if (!z) {
            bbVar.setDrawBackgroundAsArc(6);
        } else {
            bbVar.setDrawBackgroundAsArc(7);
        }
        bbVar.b(jwb.W9, jwb.X9, jwb.V9);
        CheckBoxBase checkBoxBase = bbVar.getCheckBoxBase();
        int i = jwb.G6;
        if (checkBoxBase.u != i) {
            checkBoxBase.u = i;
            checkBoxBase.b();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        frameLayout.addView(bbVar, b1f.e(26, 26, 17));
        addView(frameLayout, b1f.d(36, 36.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(0);
        frameLayout.setImportantForAccessibility(2);
        bbVar.setImportantForAccessibility(2);
        setWillNotDraw(false);
    }

    public static void d(String str) {
        if (str != null) {
            HashMap hashMap = f0;
            Integer num = (Integer) hashMap.get(str);
            if (num != null) {
                int intValue = num.intValue() - 1;
                Integer valueOf = Integer.valueOf(intValue);
                if (intValue <= 0) {
                    hashMap.remove(str);
                } else {
                    hashMap.put(str, valueOf);
                }
            }
        }
    }

    public final dr3 a() {
        dr3 dr3Var = this.R;
        if (dr3Var != null) {
            return dr3Var;
        }
        ArrayList arrayList = d0;
        if (arrayList.size() < 4) {
            dr3 dr3Var2 = new dr3("gallery_load_" + arrayList.size(), true);
            this.R = dr3Var2;
            arrayList.add(dr3Var2);
        } else {
            int i = e0 + 1;
            e0 = i;
            if (i >= arrayList.size()) {
                e0 = 0;
            }
            this.R = (dr3) arrayList.get(e0);
        }
        return this.R;
    }

    public final void b(Object obj) {
        String str;
        Bitmap bitmap;
        if (obj == null) {
            d(this.S);
            this.S = null;
            this.a = null;
            invalidate();
            return;
        }
        boolean z = obj instanceof vt6;
        if (z) {
            vt6 vt6Var = (vt6) obj;
            str = vt6Var.c;
            if (str == null) {
                if (vt6Var.b && !vt6Var.d()) {
                    str = String.valueOf(vt6Var.C);
                } else {
                    str = vt6Var.I;
                }
            }
        } else if (obj instanceof kgb) {
            str = "d" + ((kgb) obj).b;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, this.S)) {
            return;
        }
        String str2 = this.S;
        if (str2 != null) {
            this.a = null;
            d(str2);
            invalidate();
        }
        this.S = str;
        Paint paint = this.d;
        paint.setShader(null);
        this.e = null;
        if (z) {
            vt6 vt6Var2 = (vt6) obj;
            if (vt6Var2.T != 0 && vt6Var2.U != 0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{vt6Var2.T, vt6Var2.U}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.e = linearGradient;
                paint.setShader(linearGradient);
                h();
            }
        }
        if (str == null) {
            bitmap = null;
        } else {
            bitmap = (Bitmap) g0.get(str);
            if (bitmap != null) {
                HashMap hashMap = f0;
                Integer num = (Integer) hashMap.get(str);
                int i = 1;
                if (num != null) {
                    i = 1 + num.intValue();
                }
                hashMap.put(str, Integer.valueOf(i));
            }
        }
        this.a = bitmap;
        if (bitmap != null) {
            invalidate();
            return;
        }
        if (this.U != null) {
            a().cancelRunnable(this.U);
            this.U = null;
        }
        dr3 a = a();
        qi4 qi4Var = new qi4(this, obj, str, (byte) 5);
        this.U = qi4Var;
        a.postRunnable(qi4Var);
    }

    public final Bitmap c(vt6 vt6Var, BitmapFactory.Options options) {
        if (vt6Var == null) {
            return null;
        }
        int i = vt6Var.C;
        String str = vt6Var.c;
        if (str != null) {
            return BitmapFactory.decodeFile(str, options);
        }
        if (vt6Var.b && !vt6Var.d()) {
            return MediaStore.Video.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options);
        }
        return MediaStore.Images.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        Canvas canvas2;
        int M;
        int M2;
        boolean z2 = true;
        if (!this.V && !this.W) {
            z = false;
        } else {
            canvas.save();
            this.a0.rewind();
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            if (this.V) {
                f = am.M(6.0f);
            } else {
                f = 0.0f;
            }
            float[] fArr = this.b0;
            fArr[1] = f;
            fArr[0] = f;
            if (this.W) {
                f2 = am.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            fArr[3] = f2;
            fArr[2] = f2;
            this.a0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.a0);
            z = true;
        }
        float progress = this.K.getProgress() * am.M(12.66f);
        if (progress > 0.0f) {
            if (!z) {
                canvas.save();
            }
            float width = (getWidth() - (progress * 2.0f)) / getWidth();
            Paint paint = this.c0;
            paint.setColor(218103807);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            canvas.scale(width, width, getWidth() / 2.0f, getHeight() / 2.0f);
            canvas.clipRect(0, 0, getWidth(), getHeight());
        } else {
            z2 = z;
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.c);
        if (this.e != null) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.d);
        } else {
            canvas2 = canvas;
        }
        Bitmap bitmap = this.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas2.drawBitmap(this.a, this.f, this.b);
        }
        StaticLayout staticLayout = this.G;
        Paint paint2 = this.n;
        if (staticLayout != null) {
            RectF rectF2 = am.P;
            rectF2.set(am.M(4.0f), am.M(4.0f), am.M(10.0f) + this.H + am.M(6.0f), am.M(2.0f) + this.G.getHeight() + am.M(5.0f));
            canvas2.drawRoundRect(rectF2, am.M(10.0f), am.M(10.0f), paint2);
            canvas2.save();
            canvas2.translate((rectF2.left + am.M(6.0f)) - this.I, rectF2.top + am.M(1.33f));
            this.G.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            RectF rectF3 = am.P;
            float M3 = am.M(4.0f);
            float height = ((getHeight() - am.M(4.0f)) - this.y.getHeight()) - am.M(2.0f);
            int M4 = am.M(4.0f);
            if (this.x) {
                M = am.M(16.0f);
            } else {
                M = am.M(4.0f);
            }
            rectF3.set(M3, height, M4 + M + this.E + am.M(5.0f), getHeight() - am.M(4.0f));
            canvas2.drawRoundRect(rectF3, am.M(10.0f), am.M(10.0f), paint2);
            if (this.x) {
                Drawable drawable = this.w;
                drawable.setBounds((int) (rectF3.left + am.M(6.0f)), (int) (rectF3.centerY() - (am.M(8.0f) / 2)), (int) (rectF3.left + am.M(13.0f)), (int) (rectF3.centerY() + (am.M(8.0f) / 2)));
                drawable.draw(canvas2);
            }
            canvas2.save();
            float f3 = rectF3.left;
            if (this.x) {
                M2 = am.M(16.0f);
            } else {
                M2 = am.M(5.0f);
            }
            canvas2.translate((f3 + M2) - this.F, rectF3.top + am.M(1.0f));
            this.y.draw(canvas2);
            canvas2.restore();
        }
        if (z2) {
            canvas2.restore();
        }
        super.draw(canvas);
    }

    public final void e(int i, kgb kgbVar) {
        boolean z;
        String str;
        int i2;
        float f;
        float f2;
        this.T = kgbVar;
        if (i > 0) {
            this.G = null;
            g(jh6.G(i, "StoryDrafts", new Object[0]));
            this.x = false;
            this.P = jh6.G(i, "StoryDrafts", new Object[0]);
        } else {
            if (kgbVar != null && kgbVar.c) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String N0 = jh6.N0("StoryDraft");
                if (getMeasuredWidth() > 0) {
                    i2 = getMeasuredWidth();
                } else {
                    i2 = am.q.x;
                }
                StaticLayout staticLayout = new StaticLayout(N0, this.s, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.G = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    f = this.G.getLineWidth(0);
                } else {
                    f = 0.0f;
                }
                this.H = f;
                if (this.G.getLineCount() > 0) {
                    f2 = this.G.getLineLeft(0);
                } else {
                    f2 = 0.0f;
                }
                this.I = f2;
            } else {
                this.G = null;
            }
            if (kgbVar != null && kgbVar.K) {
                str = am.h0((int) Math.max(0.0f, ((kgbVar.a0 - kgbVar.Z) * ((float) kgbVar.h0)) / 1000.0f), false, false);
            } else {
                str = null;
            }
            g(str);
            if (kgbVar != null && kgbVar.K) {
                float f3 = kgbVar.a0 - kgbVar.Z;
                this.P = jh6.M0(2131744255, null) + ", " + jh6.z((int) Math.max(0.0f, (f3 * ((float) kgbVar.h0)) / 1000.0f));
            } else {
                this.P = jh6.M0(2131744255, null);
            }
        }
        b(kgbVar);
    }

    public final void f(int i, boolean z, boolean z2) {
        float f;
        float f2;
        int i2;
        if (this.M) {
            z = true;
        }
        bb bbVar = this.K;
        FrameLayout frameLayout = this.J;
        if (!z2) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            frameLayout.setVisibility(i2);
        } else {
            frameLayout.setVisibility(0);
            ViewPropertyAnimator animate = bbVar.animate();
            float f3 = 1.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.7f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!z) {
                f3 = 0.7f;
            }
            zr8.t(scaleX.scaleY(f3).withEndAction(new cjc((byte) 21, this, z)), r63.h, 320L);
        }
        if (i >= 0) {
            bbVar.a(true, z2);
            bbVar.setNum(i);
            return;
        }
        bbVar.a(false, z2);
    }

    public final void g(String str) {
        int i;
        float f;
        if (!TextUtils.isEmpty(str)) {
            if (getMeasuredWidth() > 0) {
                i = getMeasuredWidth();
            } else {
                i = am.q.x;
            }
            StaticLayout staticLayout = new StaticLayout(str, this.r, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.y = staticLayout;
            float f2 = 0.0f;
            if (staticLayout.getLineCount() > 0) {
                f = this.y.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.E = f;
            if (this.y.getLineCount() > 0) {
                f2 = this.y.getLineLeft(0);
            }
            this.F = f2;
        } else {
            this.y = null;
        }
        this.x = true;
    }

    public final void h() {
        Bitmap bitmap;
        float measuredWidth;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0 && (bitmap = this.a) != null) {
            if (bitmap.getHeight() / this.a.getWidth() > this.L - 0.1f) {
                measuredWidth = Math.max(getMeasuredWidth() / this.a.getWidth(), getMeasuredHeight() / this.a.getHeight());
            } else {
                measuredWidth = getMeasuredWidth() / this.a.getWidth();
            }
            Matrix matrix = this.f;
            matrix.reset();
            matrix.postScale(measuredWidth, measuredWidth);
            matrix.postTranslate(j10.c(measuredWidth, this.a.getWidth(), getMeasuredWidth(), 2.0f), j10.c(measuredWidth, this.a.getHeight(), getMeasuredHeight(), 2.0f));
        }
        if (getMeasuredHeight() > 0) {
            Matrix matrix2 = this.h;
            matrix2.reset();
            matrix2.postScale(1.0f, getMeasuredHeight());
            LinearGradient linearGradient = this.e;
            if (linearGradient != null) {
                linearGradient.setLocalMatrix(matrix2);
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        am.r(this.Q);
        Object obj = this.T;
        if (obj != null) {
            b(obj);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        am.g3(this.Q, 250L);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        FrameLayout frameLayout = this.J;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            accessibilityNodeInfo.setCheckable(true);
            bb bbVar = this.K;
            if (bbVar != null && bbVar.a.q) {
                z = true;
            } else {
                z = false;
            }
            accessibilityNodeInfo.setChecked(z);
        } else {
            accessibilityNodeInfo.setClassName("android.widget.ImageView");
        }
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.addAction(16);
        if (this.O != null) {
            accessibilityNodeInfo.setLongClickable(true);
            accessibilityNodeInfo.addAction(32);
        }
        String str = this.P;
        if (str != null) {
            accessibilityNodeInfo.setContentDescription(str);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size * this.L), 1073741824));
        h();
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        dx4 dx4Var;
        dx4 dx4Var2;
        if (i == 16 && (dx4Var2 = this.N) != null) {
            dx4Var2.run();
            return true;
        } else if (i == 32 && (dx4Var = this.O) != null) {
            dx4Var.run();
            return true;
        } else {
            return super.performAccessibilityAction(i, bundle);
        }
    }
}
