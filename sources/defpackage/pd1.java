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
public class pd1 extends e {
    public boolean H;
    public g9b I;
    public float J;
    public final PointF[] K;
    public final PointF[] L;
    public final PointF[] M;
    public final PointF[] N;
    public final RectF O;
    public final RectF P;
    public long Q;
    public od1 R;
    public boolean S;
    public long T;
    public int U;
    public int V;
    public String W;
    public final byte X;
    public boolean Y;
    public eg9 Z;
    public up4 a;
    public vh0 a0;
    public nd1 b;
    public final byte b0;
    public TextView c;
    public ValueAnimator c0;
    public CameraView d;
    public float d0;
    public final HandlerThread e;
    public float e0;
    public Handler f;
    public g9b f0;
    public float g0;
    public TextView h;
    public RectF h0;
    public final o1 i0;
    public float j0;
    public long k0;
    public final Paint n;
    public final Paint r;
    private Path s;
    public ImageView w;
    public AnimatorSet x;
    public float y;

    public pd1(int i) {
        super(null);
        this.e = new HandlerThread("ScanCamera");
        this.n = new Paint();
        this.r = new Paint(1);
        this.s = new Path();
        this.y = 0.5f;
        this.H = false;
        this.I = null;
        this.J = 0.0f;
        this.K = new PointF[4];
        this.L = new PointF[4];
        this.M = new PointF[4];
        this.N = new PointF[4];
        for (int i2 = 0; i2 < 4; i2++) {
            this.K[i2] = new PointF(-1.0f, -1.0f);
            this.L[i2] = new PointF(-1.0f, -1.0f);
            this.M[i2] = new PointF(-1.0f, -1.0f);
            this.N[i2] = new PointF(-1.0f, -1.0f);
        }
        this.O = new RectF();
        this.P = new RectF();
        this.Q = 0L;
        this.U = 0;
        this.V = 0;
        this.Y = false;
        this.Z = null;
        this.a0 = null;
        this.d0 = 0.0f;
        this.e0 = 0.0f;
        this.g0 = 0.0f;
        this.i0 = new o1(this, (byte) 12);
        this.j0 = 0.0f;
        this.k0 = 0L;
        this.b0 = i;
        if (m0()) {
            Utilities.e.b(new hd1(this, (byte) 7));
        }
        int o = yxa.o();
        if (o != 0) {
            if (o != 1) {
                this.X = (byte) 40;
                return;
            } else {
                this.X = (byte) 24;
                return;
            }
        }
        this.X = (byte) 8;
    }

    public static Bitmap l0(Bitmap bitmap) {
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

    public static Bitmap n0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void p0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static ld1 q0(Activity activity, int i, od1 od1Var) {
        if (activity == null) {
            return null;
        }
        ld1 ld1Var = new ld1(activity, new hx5[]{new ActionBarLayout(activity, false)}, i, od1Var);
        ld1Var.w0(false);
        cn.m3(ld1Var, false);
        cn.s3(ld1Var, -16777216, false, null);
        ld1Var.w0(false);
        ld1Var.getWindow().addFlags(512);
        ld1Var.show();
        return ld1Var;
    }

    public static PointF[] r0(Point[] pointArr, int i, int i2) {
        PointF[] pointFArr = new PointF[pointArr.length];
        for (int i3 = 0; i3 < pointArr.length; i3++) {
            Point point = pointArr[i3];
            pointFArr[i3] = new PointF(point.x / i, point.y / i2);
        }
        return pointFArr;
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231249);
        boolean z = this.H;
        a aVar = this.actionBar;
        byte b = this.b0;
        va8 va8Var = null;
        if (z) {
            aVar.L(-1, false);
            this.actionBar.K(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            n9c.l(aVar, 1, l8c.t6, null);
            n9c.l(this.actionBar, 3, l8c.o8, null);
            n9c.l(this.actionBar, 5, l8c.u8, null);
        } else {
            aVar.L(l8c.v0(null, l8c.t6, false), false);
            this.actionBar.K(l8c.v0(null, l8c.o8, false), false);
            this.actionBar.setTitleColor(l8c.v0(null, l8c.u8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!cn.S1() && !m0()) {
            a aVar2 = this.actionBar;
            if (aVar2.M && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                n9c.h(l8c.r8, aVar2.N0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = aVar2.getStatusBarInset();
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                aVar2.w.setLayoutParams(layoutParams);
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 18));
        this.n.setColor(2130706432);
        Paint paint = this.r;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        md1 md1Var = new md1(this, context);
        md1Var.setOnTouchListener(new s8((byte) 20));
        this.fragmentView = md1Var;
        if (m0()) {
            this.fragmentView.postDelayed(new hd1(this, (byte) 6), 450L);
        } else {
            k0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = l8c.X5;
            n9c.h(i, null, aVar3);
            n9c.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.L(-1, false);
            this.actionBar.K(587202559, false);
            md1Var.setBackgroundColor(-16777216);
            md1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(xo6.M0(2131753839, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(lj6.c());
        paint2.setColor(or2.p(-1, 40));
        nd1 nd1Var = new nd1(context, paint2);
        this.b = nd1Var;
        nd1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        md1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(l8c.v0(null, l8c.x6, false));
        } else {
            n9c.X(textView, l8c.x6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        md1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(xo6.M0(2131747032, null));
            this.c.setText(xo6.M0(2131747031, null));
            n9c.X(this.b, l8c.A6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131753842, null));
                String[] strArr = {xo6.M0(2131753847, null), xo6.M0(2131753837, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new ym((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new ltc(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new etc(cn.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(cn.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(xo6.M0(2131753839, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(cn.M(10.0f), 0, cn.M(10.0f), cn.M(10.0f));
            va8Var = null;
            this.h.setText(xo6.M0(2131753841, null));
            md1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232660);
            this.w.setBackgroundDrawable(l8c.I(cn.M(60.0f), 587202559));
            md1Var.addView(this.w);
            this.w.setOnClickListener(new z91(this, (byte) 4));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            va8Var = ((LaunchActivity) parentActivity).A1;
        }
        if (va8Var != null && this.a == null) {
            up4 up4Var = new up4(va8Var, (byte) 25);
            va8Var.b.add(up4Var);
            va8Var.a();
            this.a = up4Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (m0()) {
            return arrayList;
        }
        arrayList.add(new p9c(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A6));
        arrayList.add(new p9c(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.x6));
        return arrayList;
    }

    public final void k0() {
        TextView textView;
        if (this.fragmentView != null && CameraView.isCameraAllowed()) {
            CameraController.getInstance().initCamera(null);
            CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
            this.d = cameraView;
            cameraView.setUseMaxPreview(true);
            this.d.setOptimizeForBarcode(true);
            this.d.setDelegate(new wg0(this, (byte) 29));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, mgf.c(-1.0f, -1));
            if (this.b0 == 0 && (textView = this.h) != null) {
                this.d.addView(textView);
            }
        }
    }

    public final boolean m0() {
        byte b = this.b0;
        if (b == 1 || b == 2 || b == 3) {
            return true;
        }
        return false;
    }

    public final void o0(android.graphics.Bitmap r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd1.o0(android.graphics.Bitmap):void");
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 11 && intent != null && intent.getData() != null) {
            try {
                Point f1 = cn.f1();
                bb7 s0 = s0(null, 0, 0, 0, wz5.H(null, intent.getData(), f1.x, f1.y, true));
                if (s0 != null) {
                    od1 od1Var = this.R;
                    if (od1Var != null) {
                        od1Var.C((String) s0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                tk4.g(th, true);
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
        up4 up4Var = this.a;
        if (up4Var != null) {
            va8 va8Var = (va8) up4Var.b;
            if (va8Var.b.remove(up4Var)) {
                va8Var.a();
            }
            this.a = null;
        }
        vh0 vh0Var = this.a0;
        if (vh0Var != null) {
            vh0Var.d();
        }
    }

    public final bb7 s0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        bb7 bb7Var;
        bb7 bb7Var2;
        int i4;
        int i5;
        xv6 xv6Var;
        PointF[] pointFArr;
        String str;
        b73 b73Var;
        bb7 bb7Var3 = null;
        try {
            RectF rectF = new RectF();
            vh0 vh0Var = this.a0;
            float f = Float.MIN_VALUE;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            try {
                if (vh0Var != null && vh0Var.b.k()) {
                    if (bitmap != null) {
                        b73Var = new b73((byte) 9);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        b73Var.d = bitmap;
                        lf0 lf0Var = (lf0) b73Var.b;
                        lf0Var.a = width;
                        lf0Var.b = height;
                        i4 = bitmap.getWidth();
                        i5 = bitmap.getHeight();
                    } else {
                        b73Var = new b73((byte) 9);
                        ByteBuffer wrap = ByteBuffer.wrap(null);
                        int width2 = size.getWidth();
                        int height2 = size.getHeight();
                        if (wrap != null) {
                            if (wrap.capacity() >= width2 * height2) {
                                b73Var.c = wrap;
                                lf0 lf0Var2 = (lf0) b73Var.b;
                                lf0Var2.a = width2;
                                lf0Var2.b = height2;
                                i4 = size.getWidth();
                                i5 = size.getWidth();
                            } else {
                                throw new IllegalArgumentException("Invalid image data size.");
                            }
                        } else {
                            throw new IllegalArgumentException("Null image data supplied.");
                        }
                    }
                    SparseArray h = this.a0.h(b73Var);
                    if (h.size() > 0) {
                        uh0 uh0Var = (uh0) h.valueAt(0);
                        String str2 = uh0Var.b;
                        Point[] pointArr = uh0Var.e;
                        pointFArr = r0(pointArr, i4, i5);
                        if (pointArr.length == 0) {
                            rectF = null;
                            bb7Var2 = null;
                            str = str2;
                        } else {
                            int length = pointArr.length;
                            float f3 = Float.MIN_VALUE;
                            float f4 = Float.MAX_VALUE;
                            while (i6 < length) {
                                Point point = pointArr[i6];
                                bb7 bb7Var4 = bb7Var3;
                                f2 = Math.min(f2, point.x);
                                f = Math.max(f, point.x);
                                f4 = Math.min(f4, point.y);
                                f3 = Math.max(f3, point.y);
                                i6++;
                                bb7Var3 = bb7Var4;
                            }
                            bb7Var2 = bb7Var3;
                            rectF.set(f2, f4, f, f3);
                            str = str2;
                        }
                    } else {
                        bb7Var2 = null;
                        if (bitmap != null) {
                            Bitmap l0 = l0(bitmap);
                            bitmap.recycle();
                            b73 b73Var2 = new b73((byte) 9);
                            int width3 = l0.getWidth();
                            int height3 = l0.getHeight();
                            b73Var2.d = l0;
                            lf0 lf0Var3 = (lf0) b73Var2.b;
                            lf0Var3.a = width3;
                            lf0Var3.b = height3;
                            i4 = l0.getWidth();
                            i5 = l0.getHeight();
                            SparseArray h2 = this.a0.h(b73Var2);
                            if (h2.size() > 0) {
                                uh0 uh0Var2 = (uh0) h2.valueAt(0);
                                String str3 = uh0Var2.b;
                                Point[] pointArr2 = uh0Var2.e;
                                pointFArr = r0(pointArr2, i4, i5);
                                if (pointArr2.length == 0) {
                                    rectF = null;
                                    str = str3;
                                } else {
                                    int length2 = pointArr2.length;
                                    float f5 = Float.MIN_VALUE;
                                    float f6 = Float.MAX_VALUE;
                                    while (i6 < length2) {
                                        Point point2 = pointArr2[i6];
                                        f2 = Math.min(f2, point2.x);
                                        f = Math.max(f, point2.x);
                                        f6 = Math.min(f6, point2.y);
                                        f5 = Math.max(f5, point2.y);
                                        i6++;
                                    }
                                    rectF.set(f2, f6, f, f5);
                                    str = str3;
                                }
                            } else {
                                Bitmap n0 = n0(l0);
                                l0.recycle();
                                b73 b73Var3 = new b73((byte) 9);
                                int width4 = n0.getWidth();
                                int height4 = n0.getHeight();
                                b73Var3.d = n0;
                                lf0 lf0Var4 = (lf0) b73Var3.b;
                                lf0Var4.a = width4;
                                lf0Var4.b = height4;
                                int width5 = l0.getWidth();
                                int height5 = l0.getHeight();
                                SparseArray h3 = this.a0.h(b73Var3);
                                if (h3.size() > 0) {
                                    uh0 uh0Var3 = (uh0) h3.valueAt(0);
                                    String str4 = uh0Var3.b;
                                    Point[] pointArr3 = uh0Var3.e;
                                    PointF[] r0 = r0(pointArr3, width5, height5);
                                    if (pointArr3.length == 0) {
                                        rectF = null;
                                    } else {
                                        int length3 = pointArr3.length;
                                        float f7 = Float.MIN_VALUE;
                                        float f8 = Float.MAX_VALUE;
                                        while (i6 < length3) {
                                            Point point3 = pointArr3[i6];
                                            f2 = Math.min(f2, point3.x);
                                            f = Math.max(f, point3.x);
                                            f8 = Math.min(f8, point3.y);
                                            f7 = Math.max(f7, point3.y);
                                            i6++;
                                        }
                                        rectF.set(f2, f8, f, f7);
                                    }
                                    pointFArr = r0;
                                    i5 = height5;
                                    str = str4;
                                    i4 = width5;
                                } else {
                                    i4 = width5;
                                    i5 = height5;
                                }
                            }
                        }
                        bb7 bb7Var5 = bb7Var2;
                        pointFArr = bb7Var5;
                        str = bb7Var5;
                    }
                } else {
                    bb7Var2 = null;
                    if (this.Z != null) {
                        if (bitmap != null) {
                            int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                            xv6Var = new rj9(bitmap.getWidth(), bitmap.getHeight(), iArr);
                            i4 = bitmap.getWidth();
                            i5 = bitmap.getHeight();
                        } else {
                            ew8 ew8Var = new ew8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                            i4 = size.getWidth();
                            i5 = size.getHeight();
                            xv6Var = ew8Var;
                        }
                        xh8 c0 = this.Z.c0(new ab7(new bb7(xv6Var)));
                        xv9[] xv9VarArr = (xv9[]) c0.c;
                        String str5 = (String) c0.b;
                        if (xv9VarArr.length == 0) {
                            pointFArr = null;
                            rectF = null;
                        } else {
                            float f9 = Float.MIN_VALUE;
                            float f10 = Float.MAX_VALUE;
                            for (xv9 xv9Var : xv9VarArr) {
                                float f11 = xv9Var.a;
                                float f12 = xv9Var.b;
                                f2 = Math.min(f2, f11);
                                f = Math.max(f, xv9Var.a);
                                f10 = Math.min(f10, f12);
                                f9 = Math.max(f9, f12);
                            }
                            rectF.set(f2, f10, f, f9);
                            if (xv9VarArr.length == 4) {
                                pointFArr = new PointF[4];
                                for (int i7 = 0; i7 < 4; i7++) {
                                    xv9 xv9Var2 = xv9VarArr[i7];
                                    pointFArr[i7] = new PointF(xv9Var2.a / i4, xv9Var2.b / i5);
                                }
                            } else {
                                pointFArr = null;
                            }
                        }
                        str = str5;
                    } else {
                        i4 = 1;
                        i5 = 1;
                        bb7 bb7Var52 = bb7Var2;
                        pointFArr = bb7Var52;
                        str = bb7Var52;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    cn.g3(new hd1(this, (byte) 8));
                    return bb7Var2;
                } else if (this.b0 == 2 && !str.startsWith("tg://login?token=")) {
                    cn.g3(new hd1(this, (byte) 8));
                    return bb7Var2;
                } else {
                    bb7 bb7Var6 = new bb7((byte) 13);
                    if (rectF != null) {
                        float M = cn.M(25.0f);
                        float M2 = cn.M(15.0f);
                        rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                        float f13 = i4;
                        float f14 = i5;
                        rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                    }
                    bb7Var6.d = pointFArr;
                    bb7Var6.c = rectF;
                    bb7Var6.b = str;
                    return bb7Var6;
                }
            } catch (Throwable unused) {
                cn.g3(new hd1(this, (byte) 8));
                return bb7Var;
            }
        } catch (Throwable unused2) {
            bb7Var = bb7Var3;
        }
    }

    public final void t0() {
        int height;
        if (this.h0 == null) {
            this.h0 = new RectF();
        }
        int width = this.fragmentView.getWidth();
        int min = (int) (Math.min(width, height) / 1.5f);
        float f = width;
        float height2 = this.fragmentView.getHeight();
        this.h0.set(((width - min) / 2.0f) / f, ((height - min) / 2.0f) / height2, ((width + min) / 2.0f) / f, ((height + min) / 2.0f) / height2);
    }
}
