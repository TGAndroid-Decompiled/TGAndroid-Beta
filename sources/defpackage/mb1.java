package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.camera.Size;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class mb1 extends e {
    public boolean E;
    public axa F;
    public float G;
    public final PointF[] H;
    public final PointF[] I;
    public final PointF[] J;
    public final PointF[] K;
    public final RectF L;
    public final RectF M;
    public long N;
    public lb1 O;
    public boolean P;
    public long Q;
    public int R;
    public int S;
    public String T;
    public final byte U;
    public boolean V;
    public e59 W;
    public yf0 X;
    public final byte Y;
    public ValueAnimator Z;
    public ap3 a;
    public float a0;
    public kb1 b;
    public float b0;
    public TextView c;
    public axa c0;
    public CameraView d;
    public float d0;
    public final HandlerThread e;
    public RectF e0;
    public Handler f;
    public final p1 f0;
    public float g0;
    public TextView h;
    public long h0;
    public final Paint n;
    public final Paint r;
    private Path s;
    public ImageView w;
    public AnimatorSet x;
    public float y;

    public mb1(int i) {
        super(null);
        this.e = new HandlerThread("ScanCamera");
        this.n = new Paint();
        this.r = new Paint(1);
        this.s = new Path();
        this.y = 0.5f;
        this.E = false;
        this.F = null;
        this.G = 0.0f;
        this.H = new PointF[4];
        this.I = new PointF[4];
        this.J = new PointF[4];
        this.K = new PointF[4];
        for (int i2 = 0; i2 < 4; i2++) {
            this.H[i2] = new PointF(-1.0f, -1.0f);
            this.I[i2] = new PointF(-1.0f, -1.0f);
            this.J[i2] = new PointF(-1.0f, -1.0f);
            this.K[i2] = new PointF(-1.0f, -1.0f);
        }
        this.L = new RectF();
        this.M = new RectF();
        this.N = 0L;
        this.R = 0;
        this.S = 0;
        this.V = false;
        this.W = null;
        this.X = null;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        this.d0 = 0.0f;
        this.f0 = new p1(this, (byte) 12);
        this.g0 = 0.0f;
        this.h0 = 0L;
        this.Y = i;
        if (f0()) {
            Utilities.e.b(new eb1(this, (byte) 7));
        }
        int o = tla.o();
        if (o != 0) {
            if (o != 1) {
                this.U = (byte) 40;
                return;
            } else {
                this.U = (byte) 24;
                return;
            }
        }
        this.U = (byte) 8;
    }

    public static Bitmap e0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        ColorMatrix colorMatrix2 = new ColorMatrix();
        colorMatrix2.set(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        colorMatrix2.preConcat(colorMatrix);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static Bitmap g0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void i0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static ib1 j0(Activity activity, int i, lb1 lb1Var) {
        if (activity == null) {
            return null;
        }
        ib1 ib1Var = new ib1(activity, new zo5[]{new ActionBarLayout(activity, false)}, i, lb1Var);
        ib1Var.v0(false);
        pl.k3(ib1Var, false);
        pl.q3(ib1Var, -16777216, false, null);
        ib1Var.v0(false);
        ib1Var.getWindow().addFlags(512);
        ib1Var.show();
        return ib1Var;
    }

    public static PointF[] k0(Point[] pointArr, int i, int i2) {
        PointF[] pointFArr = new PointF[pointArr.length];
        for (int i3 = 0; i3 < pointArr.length; i3++) {
            Point point = pointArr[i3];
            pointFArr[i3] = new PointF(point.x / i, point.y / i2);
        }
        return pointFArr;
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        boolean z = this.E;
        a aVar = this.actionBar;
        byte b = this.Y;
        l08 l08Var = null;
        if (z) {
            aVar.L(-1, false);
            this.actionBar.K(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            jwb.l(aVar, 1, lvb.z6, null);
            jwb.l(this.actionBar, 3, lvb.u8, null);
            jwb.l(this.actionBar, 5, lvb.A8, null);
        } else {
            aVar.L(lvb.w0(null, lvb.z6, false), false);
            this.actionBar.K(lvb.w0(null, lvb.u8, false), false);
            this.actionBar.setTitleColor(lvb.w0(null, lvb.A8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!pl.Q1() && !f0()) {
            a aVar2 = this.actionBar;
            if (aVar2.J && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                jwb.h(lvb.x8, aVar2.K0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = aVar2.getStatusBarInset();
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                aVar2.w.setLayoutParams(layoutParams);
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 17));
        this.n.setColor(2130706432);
        Paint paint = this.r;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        jb1 jb1Var = new jb1(this, context);
        jb1Var.setOnTouchListener(new q8((byte) 21));
        this.fragmentView = jb1Var;
        if (f0()) {
            this.fragmentView.postDelayed(new eb1(this, (byte) 6), 450L);
        } else {
            d0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = lvb.d6;
            jwb.h(i, null, aVar3);
            jwb.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.L(-1, false);
            this.actionBar.K(587202559, false);
            jb1Var.setBackgroundColor(-16777216);
            jb1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(ag6.M0(2131753870, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(oa6.c());
        paint2.setColor(mo2.o(-1, 40));
        kb1 kb1Var = new kb1(context, paint2);
        this.b = kb1Var;
        kb1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        jb1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(lvb.w0(null, lvb.D6, false));
        } else {
            jwb.X(textView, lvb.D6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        jb1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(ag6.M0(2131747144, null));
            this.c.setText(ag6.M0(2131747143, null));
            jwb.X(this.b, lvb.G6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131753873, null));
                String[] strArr = {ag6.M0(2131753878, null), ag6.M0(2131753868, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new ll((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new vfc(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new ofc(pl.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(pl.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(ag6.M0(2131753870, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(pl.M(10.0f), 0, pl.M(10.0f), pl.M(10.0f));
            l08Var = null;
            this.h.setText(ag6.M0(2131753872, null));
            jb1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232653);
            this.w.setBackgroundDrawable(lvb.K(pl.M(60.0f), 587202559));
            jb1Var.addView(this.w);
            this.w.setOnClickListener(new s91(this, (byte) 2));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            l08Var = ((LaunchActivity) parentActivity).t1;
        }
        if (l08Var != null && this.a == null) {
            ap3 ap3Var = new ap3(l08Var);
            l08Var.b.add(ap3Var);
            l08Var.a();
            this.a = ap3Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    public final void d0() {
        TextView textView;
        if (this.fragmentView != null && CameraView.isCameraAllowed()) {
            CameraController.getInstance().initCamera(null);
            CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
            this.d = cameraView;
            cameraView.setUseMaxPreview(true);
            this.d.setOptimizeForBarcode(true);
            this.d.setDelegate(new bh0(this, (byte) 27));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, j0f.c(-1.0f, -1));
            if (this.Y == 0 && (textView = this.h) != null) {
                this.d.addView(textView);
            }
        }
    }

    public final boolean f0() {
        byte b = this.Y;
        if (b == 1 || b == 2 || b == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (f0()) {
            return arrayList;
        }
        arrayList.add(new lwb(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G6));
        arrayList.add(new lwb(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.D6));
        return arrayList;
    }

    public final void h0(android.graphics.Bitmap r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb1.h0(android.graphics.Bitmap):void");
    }

    public final z17 l0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        z17 z17Var;
        RectF rectF;
        yf0 yf0Var;
        float f;
        float f2;
        int i4;
        z17 z17Var2;
        int i5;
        int i6;
        wm6 wm6Var;
        ?? r5;
        String str;
        oo3 oo3Var;
        z17 z17Var3 = null;
        try {
            rectF = new RectF();
            yf0Var = this.X;
            f = Float.MIN_VALUE;
            f2 = Float.MAX_VALUE;
            i4 = 0;
        } catch (Throwable unused) {
            z17Var = z17Var3;
        }
        try {
            if (yf0Var != null && yf0Var.b.k()) {
                if (bitmap != null) {
                    oo3Var = new oo3((byte) 4);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    oo3Var.d = bitmap;
                    pd0 pd0Var = (pd0) oo3Var.b;
                    pd0Var.a = width;
                    pd0Var.b = height;
                    i5 = bitmap.getWidth();
                    i6 = bitmap.getHeight();
                } else {
                    oo3Var = new oo3((byte) 4);
                    ByteBuffer wrap = ByteBuffer.wrap(null);
                    int width2 = size.getWidth();
                    int height2 = size.getHeight();
                    if (wrap != null) {
                        if (wrap.capacity() >= width2 * height2) {
                            oo3Var.c = wrap;
                            pd0 pd0Var2 = (pd0) oo3Var.b;
                            pd0Var2.a = width2;
                            pd0Var2.b = height2;
                            i5 = size.getWidth();
                            i6 = size.getWidth();
                        } else {
                            throw new IllegalArgumentException("Invalid image data size.");
                        }
                    } else {
                        throw new IllegalArgumentException("Null image data supplied.");
                    }
                }
                SparseArray h = this.X.h(oo3Var);
                if (h.size() > 0) {
                    xf0 xf0Var = (xf0) h.valueAt(0);
                    String str2 = xf0Var.b;
                    Point[] pointArr = xf0Var.e;
                    r5 = k0(pointArr, i5, i6);
                    if (pointArr.length == 0) {
                        rectF = null;
                        z17Var2 = null;
                        str = str2;
                    } else {
                        int length = pointArr.length;
                        float f3 = Float.MIN_VALUE;
                        float f4 = Float.MAX_VALUE;
                        while (i4 < length) {
                            Point point = pointArr[i4];
                            z17 z17Var4 = z17Var3;
                            f2 = Math.min(f2, point.x);
                            f = Math.max(f, point.x);
                            f4 = Math.min(f4, point.y);
                            f3 = Math.max(f3, point.y);
                            i4++;
                            z17Var3 = z17Var4;
                        }
                        z17Var2 = z17Var3;
                        rectF.set(f2, f4, f, f3);
                        str = str2;
                    }
                } else {
                    z17Var2 = null;
                    if (bitmap != null) {
                        Bitmap e0 = e0(bitmap);
                        bitmap.recycle();
                        oo3 oo3Var2 = new oo3((byte) 4);
                        int width3 = e0.getWidth();
                        int height3 = e0.getHeight();
                        oo3Var2.d = e0;
                        pd0 pd0Var3 = (pd0) oo3Var2.b;
                        pd0Var3.a = width3;
                        pd0Var3.b = height3;
                        i5 = e0.getWidth();
                        i6 = e0.getHeight();
                        SparseArray h2 = this.X.h(oo3Var2);
                        if (h2.size() > 0) {
                            xf0 xf0Var2 = (xf0) h2.valueAt(0);
                            String str3 = xf0Var2.b;
                            Point[] pointArr2 = xf0Var2.e;
                            r5 = k0(pointArr2, i5, i6);
                            if (pointArr2.length == 0) {
                                rectF = null;
                                str = str3;
                            } else {
                                int length2 = pointArr2.length;
                                float f5 = Float.MIN_VALUE;
                                float f6 = Float.MAX_VALUE;
                                while (i4 < length2) {
                                    Point point2 = pointArr2[i4];
                                    f2 = Math.min(f2, point2.x);
                                    f = Math.max(f, point2.x);
                                    f6 = Math.min(f6, point2.y);
                                    f5 = Math.max(f5, point2.y);
                                    i4++;
                                }
                                rectF.set(f2, f6, f, f5);
                                str = str3;
                            }
                        } else {
                            Bitmap g0 = g0(e0);
                            e0.recycle();
                            oo3 oo3Var3 = new oo3((byte) 4);
                            int width4 = g0.getWidth();
                            int height4 = g0.getHeight();
                            oo3Var3.d = g0;
                            pd0 pd0Var4 = (pd0) oo3Var3.b;
                            pd0Var4.a = width4;
                            pd0Var4.b = height4;
                            int width5 = e0.getWidth();
                            int height5 = e0.getHeight();
                            SparseArray h3 = this.X.h(oo3Var3);
                            if (h3.size() > 0) {
                                xf0 xf0Var3 = (xf0) h3.valueAt(0);
                                String str4 = xf0Var3.b;
                                Point[] pointArr3 = xf0Var3.e;
                                r5 = k0(pointArr3, width5, height5);
                                if (pointArr3.length == 0) {
                                    rectF = null;
                                } else {
                                    int length3 = pointArr3.length;
                                    float f7 = Float.MIN_VALUE;
                                    float f8 = Float.MAX_VALUE;
                                    while (i4 < length3) {
                                        Point point3 = pointArr3[i4];
                                        f2 = Math.min(f2, point3.x);
                                        f = Math.max(f, point3.x);
                                        f8 = Math.min(f8, point3.y);
                                        f7 = Math.max(f7, point3.y);
                                        i4++;
                                    }
                                    rectF.set(f2, f8, f, f7);
                                }
                                i6 = height5;
                                str = str4;
                                i5 = width5;
                            } else {
                                i5 = width5;
                                i6 = height5;
                            }
                        }
                    }
                    z17 z17Var5 = z17Var2;
                    r5 = z17Var5;
                    str = z17Var5;
                }
            } else {
                z17Var2 = null;
                if (this.W != null) {
                    if (bitmap != null) {
                        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                        wm6Var = new q89(bitmap.getWidth(), bitmap.getHeight(), iArr);
                        int width6 = bitmap.getWidth();
                        i6 = bitmap.getHeight();
                        i5 = width6;
                    } else {
                        rl8 rl8Var = new rl8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                        i5 = size.getWidth();
                        i6 = size.getHeight();
                        wm6Var = rl8Var;
                    }
                    oo3 y = this.W.y(new aj2(new z17(wm6Var), (byte) 9));
                    bl9[] bl9VarArr = (bl9[]) y.b;
                    String str5 = (String) y.c;
                    if (bl9VarArr.length == 0) {
                        r5 = null;
                        rectF = null;
                    } else {
                        float f9 = Float.MIN_VALUE;
                        float f10 = Float.MAX_VALUE;
                        for (bl9 bl9Var : bl9VarArr) {
                            float f11 = bl9Var.a;
                            float f12 = bl9Var.b;
                            f2 = Math.min(f2, f11);
                            f = Math.max(f, bl9Var.a);
                            f10 = Math.min(f10, f12);
                            f9 = Math.max(f9, f12);
                        }
                        rectF.set(f2, f10, f, f9);
                        if (bl9VarArr.length == 4) {
                            r5 = new PointF[4];
                            for (int i7 = 0; i7 < 4; i7++) {
                                bl9 bl9Var2 = bl9VarArr[i7];
                                r5[i7] = new PointF(bl9Var2.a / i5, bl9Var2.b / i6);
                            }
                        } else {
                            r5 = null;
                        }
                    }
                    str = str5;
                } else {
                    i5 = 1;
                    i6 = 1;
                    z17 z17Var52 = z17Var2;
                    r5 = z17Var52;
                    str = z17Var52;
                }
            }
            if (TextUtils.isEmpty(str)) {
                pl.e3(new eb1(this, (byte) 8));
                return z17Var2;
            } else if (this.Y == 2 && !str.startsWith("tg://login?token=")) {
                pl.e3(new eb1(this, (byte) 8));
                return z17Var2;
            } else {
                z17 z17Var6 = new z17((byte) 13);
                if (rectF != null) {
                    float M = pl.M(25.0f);
                    float M2 = pl.M(15.0f);
                    rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                    float f13 = i5;
                    float f14 = i6;
                    rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                }
                z17Var6.d = r5;
                z17Var6.c = rectF;
                z17Var6.b = str;
                return z17Var6;
            }
        } catch (Throwable unused2) {
            pl.e3(new eb1(this, (byte) 8));
            return z17Var;
        }
    }

    public final void m0() {
        int height;
        if (this.e0 == null) {
            this.e0 = new RectF();
        }
        int width = this.fragmentView.getWidth();
        int min = (int) (Math.min(width, height) / 1.5f);
        float f = width;
        float height2 = this.fragmentView.getHeight();
        this.e0.set(((width - min) / 2.0f) / f, ((height - min) / 2.0f) / height2, ((width + min) / 2.0f) / f, ((height + min) / 2.0f) / height2);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 11 && intent != null && intent.getData() != null) {
            try {
                Point d1 = pl.d1();
                z17 l0 = l0(null, 0, 0, 0, kr5.H(null, intent.getData(), d1.x, d1.y, true));
                if (l0 != null) {
                    lb1 lb1Var = this.O;
                    if (lb1Var != null) {
                        lb1Var.v((String) l0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                ef4.g(th, true);
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        CameraView cameraView = this.d;
        if (cameraView != null) {
            cameraView.destroy(false, null);
            this.d = null;
        }
        this.e.quitSafely();
        ap3 ap3Var = this.a;
        if (ap3Var != null) {
            l08 l08Var = (l08) ap3Var.a;
            if (l08Var.b.remove(ap3Var)) {
                l08Var.a();
            }
            this.a = null;
        }
        yf0 yf0Var = this.X;
        if (yf0Var != null) {
            yf0Var.d();
        }
    }
}
