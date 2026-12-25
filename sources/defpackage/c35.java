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
public final class c35 extends FrameLayout {
    public static int h0;
    public float H;
    public float I;
    public StaticLayout J;
    public float K;
    public float L;
    public final FrameLayout M;
    public final cb N;
    public final float O;
    public final boolean P;
    public z25 Q;
    public z25 R;
    public String S;
    public final yo4 T;
    public ov3 U;
    public String V;
    public Object W;
    public Bitmap a;
    public on4 a0;
    public final Paint b;
    public boolean b0;
    public final Paint c;
    public boolean c0;
    public final Paint d;
    private final Path d0;
    public LinearGradient e;
    public final float[] e0;
    public final Matrix f;
    public final Paint f0;
    public final Matrix h;
    public final Paint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Drawable w;
    public boolean x;
    public StaticLayout y;
    public static final ArrayList g0 = new ArrayList();
    public static final HashMap i0 = new HashMap();
    public static final b35 j0 = new b35(45, (byte) 0);

    public c35(Context context, ab3 ab3Var, float f, boolean z) {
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
        this.T = new yo4(this, (byte) 18);
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = new Paint(1);
        this.O = f;
        this.P = z;
        paint.setColor(285212671);
        paint2.setColor(1275068416);
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.O(12.66f));
        textPaint.setColor(-1);
        textPaint2.setTextSize(cn.M(11.33f));
        textPaint2.setColor(-1);
        this.w = context.getResources().getDrawable(2131232580).mutate();
        cb cbVar = new cb(this, context, ab3Var);
        this.N = cbVar;
        if (!z) {
            cbVar.setDrawBackgroundAsArc(6);
        } else {
            cbVar.setDrawBackgroundAsArc(7);
        }
        cbVar.b(d7c.Q9, d7c.R9, d7c.P9);
        CheckBoxBase checkBoxBase = cbVar.getCheckBoxBase();
        int i = d7c.A6;
        if (checkBoxBase.u != i) {
            checkBoxBase.u = i;
            checkBoxBase.b();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        frameLayout.addView(cbVar, eff.e(26, 26, 17));
        addView(frameLayout, eff.d(36, 36.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(0);
        frameLayout.setImportantForAccessibility(2);
        cbVar.setImportantForAccessibility(2);
        setWillNotDraw(false);
    }

    public static void d(String str) {
        if (str != null) {
            HashMap hashMap = i0;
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

    public final ov3 a() {
        ov3 ov3Var = this.U;
        if (ov3Var != null) {
            return ov3Var;
        }
        ArrayList arrayList = g0;
        if (arrayList.size() < 4) {
            ov3 ov3Var2 = new ov3("gallery_load_" + arrayList.size(), true);
            this.U = ov3Var2;
            arrayList.add(ov3Var2);
        } else {
            int i = h0 + 1;
            h0 = i;
            if (i >= arrayList.size()) {
                h0 = 0;
            }
            this.U = (ov3) arrayList.get(h0);
        }
        return this.U;
    }

    public final void b(Object obj) {
        String str;
        Bitmap bitmap;
        if (obj == null) {
            d(this.V);
            this.V = null;
            this.a = null;
            invalidate();
            return;
        }
        boolean z = obj instanceof l17;
        if (z) {
            l17 l17Var = (l17) obj;
            str = l17Var.c;
            if (str == null) {
                if (l17Var.b && !l17Var.d()) {
                    str = String.valueOf(l17Var.C);
                } else {
                    str = l17Var.I;
                }
            }
        } else if (obj instanceof crb) {
            str = "d" + ((crb) obj).b;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, this.V)) {
            return;
        }
        String str2 = this.V;
        if (str2 != null) {
            this.a = null;
            d(str2);
            invalidate();
        }
        this.V = str;
        Paint paint = this.d;
        paint.setShader(null);
        this.e = null;
        if (z) {
            l17 l17Var2 = (l17) obj;
            if (l17Var2.T != 0 && l17Var2.U != 0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{l17Var2.T, l17Var2.U}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.e = linearGradient;
                paint.setShader(linearGradient);
                h();
            }
        }
        if (str == null) {
            bitmap = null;
        } else {
            bitmap = (Bitmap) j0.get(str);
            if (bitmap != null) {
                HashMap hashMap = i0;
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
        if (this.a0 != null) {
            a().cancelRunnable(this.a0);
            this.a0 = null;
        }
        ov3 a = a();
        on4 on4Var = new on4(this, obj, str, (byte) 6);
        this.a0 = on4Var;
        a.postRunnable(on4Var);
    }

    public final Bitmap c(l17 l17Var, BitmapFactory.Options options) {
        if (l17Var == null) {
            return null;
        }
        int i = l17Var.C;
        String str = l17Var.c;
        if (str != null) {
            return BitmapFactory.decodeFile(str, options);
        }
        if (l17Var.b && !l17Var.d()) {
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
        if (!this.b0 && !this.c0) {
            z = false;
        } else {
            canvas.save();
            this.d0.rewind();
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            if (this.b0) {
                f = cn.M(6.0f);
            } else {
                f = 0.0f;
            }
            float[] fArr = this.e0;
            fArr[1] = f;
            fArr[0] = f;
            if (this.c0) {
                f2 = cn.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            fArr[3] = f2;
            fArr[2] = f2;
            this.d0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.d0);
            z = true;
        }
        float progress = this.N.getProgress() * cn.M(12.66f);
        if (progress > 0.0f) {
            if (!z) {
                canvas.save();
            }
            float width = (getWidth() - (progress * 2.0f)) / getWidth();
            Paint paint = this.f0;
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
        StaticLayout staticLayout = this.J;
        Paint paint2 = this.n;
        if (staticLayout != null) {
            RectF rectF2 = cn.P;
            rectF2.set(cn.M(4.0f), cn.M(4.0f), cn.M(10.0f) + this.K + cn.M(6.0f), cn.M(2.0f) + this.J.getHeight() + cn.M(5.0f));
            canvas2.drawRoundRect(rectF2, cn.M(10.0f), cn.M(10.0f), paint2);
            canvas2.save();
            canvas2.translate((rectF2.left + cn.M(6.0f)) - this.L, rectF2.top + cn.M(1.33f));
            this.J.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            RectF rectF3 = cn.P;
            float M3 = cn.M(4.0f);
            float height = ((getHeight() - cn.M(4.0f)) - this.y.getHeight()) - cn.M(2.0f);
            int M4 = cn.M(4.0f);
            if (this.x) {
                M = cn.M(16.0f);
            } else {
                M = cn.M(4.0f);
            }
            rectF3.set(M3, height, M4 + M + this.H + cn.M(5.0f), getHeight() - cn.M(4.0f));
            canvas2.drawRoundRect(rectF3, cn.M(10.0f), cn.M(10.0f), paint2);
            if (this.x) {
                Drawable drawable = this.w;
                drawable.setBounds((int) (rectF3.left + cn.M(6.0f)), (int) (rectF3.centerY() - (cn.M(8.0f) / 2)), (int) (rectF3.left + cn.M(13.0f)), (int) (rectF3.centerY() + (cn.M(8.0f) / 2)));
                drawable.draw(canvas2);
            }
            canvas2.save();
            float f3 = rectF3.left;
            if (this.x) {
                M2 = cn.M(16.0f);
            } else {
                M2 = cn.M(5.0f);
            }
            canvas2.translate((f3 + M2) - this.I, rectF3.top + cn.M(1.0f));
            this.y.draw(canvas2);
            canvas2.restore();
        }
        if (z2) {
            canvas2.restore();
        }
        super.draw(canvas);
    }

    public final void e(int i, crb crbVar) {
        boolean z;
        String str;
        int i2;
        float f;
        float f2;
        this.W = crbVar;
        if (i > 0) {
            this.J = null;
            g(uo6.G(i, "StoryDrafts", new Object[0]));
            this.x = false;
            this.S = uo6.G(i, "StoryDrafts", new Object[0]);
        } else {
            if (crbVar != null && crbVar.c) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String N0 = uo6.N0("StoryDraft");
                if (getMeasuredWidth() > 0) {
                    i2 = getMeasuredWidth();
                } else {
                    i2 = cn.q.x;
                }
                StaticLayout staticLayout = new StaticLayout(N0, this.s, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.J = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    f = this.J.getLineWidth(0);
                } else {
                    f = 0.0f;
                }
                this.K = f;
                if (this.J.getLineCount() > 0) {
                    f2 = this.J.getLineLeft(0);
                } else {
                    f2 = 0.0f;
                }
                this.L = f2;
            } else {
                this.J = null;
            }
            if (crbVar != null && crbVar.K) {
                str = cn.h0((int) Math.max(0.0f, ((crbVar.a0 - crbVar.Z) * ((float) crbVar.h0)) / 1000.0f), false, false);
            } else {
                str = null;
            }
            g(str);
            if (crbVar != null && crbVar.K) {
                float f3 = crbVar.a0 - crbVar.Z;
                this.S = uo6.M0(2131744132, null) + ", " + uo6.z((int) Math.max(0.0f, (f3 * ((float) crbVar.h0)) / 1000.0f));
            } else {
                this.S = uo6.M0(2131744132, null);
            }
        }
        b(crbVar);
    }

    public final void f(int i, boolean z, boolean z2) {
        float f;
        float f2;
        int i2;
        if (this.P) {
            z = true;
        }
        cb cbVar = this.N;
        FrameLayout frameLayout = this.M;
        if (!z2) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            frameLayout.setVisibility(i2);
        } else {
            frameLayout.setVisibility(0);
            ViewPropertyAnimator animate = cbVar.animate();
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
            k09.u(scaleX.scaleY(f3).withEndAction(new xuc((byte) 21, this, z)), k93.h, 320L);
        }
        if (i >= 0) {
            cbVar.a(true, z2);
            cbVar.setNum(i);
            return;
        }
        cbVar.a(false, z2);
    }

    public final void g(String str) {
        int i;
        float f;
        if (!TextUtils.isEmpty(str)) {
            if (getMeasuredWidth() > 0) {
                i = getMeasuredWidth();
            } else {
                i = cn.q.x;
            }
            StaticLayout staticLayout = new StaticLayout(str, this.r, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.y = staticLayout;
            float f2 = 0.0f;
            if (staticLayout.getLineCount() > 0) {
                f = this.y.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.H = f;
            if (this.y.getLineCount() > 0) {
                f2 = this.y.getLineLeft(0);
            }
            this.I = f2;
        } else {
            this.y = null;
        }
        this.x = true;
    }

    public final void h() {
        Bitmap bitmap;
        float measuredWidth;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0 && (bitmap = this.a) != null) {
            if (bitmap.getHeight() / this.a.getWidth() > this.O - 0.1f) {
                measuredWidth = Math.max(getMeasuredWidth() / this.a.getWidth(), getMeasuredHeight() / this.a.getHeight());
            } else {
                measuredWidth = getMeasuredWidth() / this.a.getWidth();
            }
            Matrix matrix = this.f;
            matrix.reset();
            matrix.postScale(measuredWidth, measuredWidth);
            matrix.postTranslate(y50.c(measuredWidth, this.a.getWidth(), getMeasuredWidth(), 2.0f), y50.c(measuredWidth, this.a.getHeight(), getMeasuredHeight(), 2.0f));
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
        cn.r(this.T);
        Object obj = this.W;
        if (obj != null) {
            b(obj);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.h3(this.T, 250L);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        FrameLayout frameLayout = this.M;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            accessibilityNodeInfo.setCheckable(true);
            cb cbVar = this.N;
            if (cbVar != null && cbVar.a.q) {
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
        if (this.R != null) {
            accessibilityNodeInfo.setLongClickable(true);
            accessibilityNodeInfo.addAction(32);
        }
        String str = this.S;
        if (str != null) {
            accessibilityNodeInfo.setContentDescription(str);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size * this.O), 1073741824));
        h();
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        z25 z25Var;
        z25 z25Var2;
        if (i == 16 && (z25Var2 = this.Q) != null) {
            z25Var2.run();
            return true;
        } else if (i == 32 && (z25Var = this.R) != null) {
            z25Var.run();
            return true;
        } else {
            return super.performAccessibilityAction(i, bundle);
        }
    }
}
