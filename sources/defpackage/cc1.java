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
public class cc1 extends e {
    public boolean H;
    public sza I;
    public float J;
    public final PointF[] K;
    public final PointF[] L;
    public final PointF[] M;
    public final PointF[] N;
    public final RectF O;
    public final RectF P;
    public long Q;
    public bc1 R;
    public boolean S;
    public long T;
    public int U;
    public int V;
    public String W;
    public final byte X;
    public boolean Y;
    public xa8 Z;
    public be3 a;
    public zg0 a0;
    public ac1 b;
    public final byte b0;
    public TextView c;
    public ValueAnimator c0;
    public CameraView d;
    public float d0;
    public final HandlerThread e;
    public float e0;
    public Handler f;
    public sza f0;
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

    public cc1(int i) {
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
        this.i0 = new o1(this, (byte) 13);
        this.j0 = 0.0f;
        this.k0 = 0L;
        this.b0 = i;
        if (n0()) {
            Utilities.e.b(new ub1(this, (byte) 7));
        }
        int o = apa.o();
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

    public static Bitmap m0(Bitmap bitmap) {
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

    public static Bitmap o0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void q0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static yb1 r0(Activity activity, int i, bc1 bc1Var) {
        if (activity == null) {
            return null;
        }
        yb1 yb1Var = new yb1(activity, new lr5[]{new ActionBarLayout(activity, false)}, i, bc1Var);
        yb1Var.w0(false);
        nm.n3(yb1Var, false);
        nm.t3(yb1Var, -16777216, false, null);
        yb1Var.w0(false);
        yb1Var.getWindow().addFlags(512);
        yb1Var.show();
        return yb1Var;
    }

    public static PointF[] s0(Point[] pointArr, int i, int i2) {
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
        r48 r48Var = null;
        if (z) {
            aVar.M(-1, false);
            this.actionBar.L(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            ane.l(aVar, 1, yle.t6, null);
            ane.l(this.actionBar, 3, yle.o8, null);
            ane.l(this.actionBar, 5, yle.u8, null);
        } else {
            aVar.M(yle.v0(null, yle.t6, false), false);
            this.actionBar.L(yle.v0(null, yle.o8, false), false);
            this.actionBar.setTitleColor(yle.v0(null, yle.u8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!nm.S1() && !n0()) {
            a aVar2 = this.actionBar;
            if (aVar2.M && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                ane.h(yle.r8, aVar2.N0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = aVar2.getStatusBarInset();
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                aVar2.w.setLayoutParams(layoutParams);
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 18));
        this.n.setColor(2130706432);
        Paint paint = this.r;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        zb1 zb1Var = new zb1(this, context);
        zb1Var.setOnTouchListener(new q8((byte) 20));
        this.fragmentView = zb1Var;
        if (n0()) {
            this.fragmentView.postDelayed(new ub1(this, (byte) 6), 450L);
        } else {
            l0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = yle.X5;
            ane.h(i, null, aVar3);
            ane.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.M(-1, false);
            this.actionBar.L(587202559, false);
            zb1Var.setBackgroundColor(-16777216);
            zb1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(fj6.M0(2131753839, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(ed6.c());
        paint2.setColor(so2.p(-1, 40));
        ac1 ac1Var = new ac1(context, paint2);
        this.b = ac1Var;
        ac1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        zb1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(yle.v0(null, yle.x6, false));
        } else {
            ane.X(textView, yle.x6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        zb1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(fj6.M0(2131747002, null));
            this.c.setText(fj6.M0(2131747001, null));
            ane.X(this.b, yle.A6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131753842, null));
                String[] strArr = {fj6.M0(2131753847, null), fj6.M0(2131753837, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new jm((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new z6f(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new s6f(nm.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(nm.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(fj6.M0(2131753839, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(nm.M(10.0f), 0, nm.M(10.0f), nm.M(10.0f));
            r48Var = null;
            this.h.setText(fj6.M0(2131753841, null));
            zb1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232660);
            this.w.setBackgroundDrawable(yle.I(nm.M(60.0f), 587202559));
            zb1Var.addView(this.w);
            this.w.setOnClickListener(new p81(this, (byte) 4));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            r48Var = ((LaunchActivity) parentActivity).z1;
        }
        if (r48Var != null && this.a == null) {
            be3 be3Var = new be3(r48Var, (byte) 28);
            r48Var.b.add(be3Var);
            r48Var.a();
            this.a = be3Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (n0()) {
            return arrayList;
        }
        arrayList.add(new cne(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
        arrayList.add(new cne(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.x6));
        return arrayList;
    }

    public final void l0() {
        TextView textView;
        if (this.fragmentView != null && CameraView.isCameraAllowed()) {
            CameraController.getInstance().initCamera(null);
            CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
            this.d = cameraView;
            cameraView.setUseMaxPreview(true);
            this.d.setOptimizeForBarcode(true);
            this.d.setDelegate(new ag0(this, (byte) 29));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, euh.c(-1.0f, -1));
            if (this.b0 == 0 && (textView = this.h) != null) {
                this.d.addView(textView);
            }
        }
    }

    public final boolean n0() {
        byte b = this.b0;
        if (b == 1 || b == 2 || b == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 11 && intent != null && intent.getData() != null) {
            try {
                Point f1 = nm.f1();
                d57 t0 = t0(null, 0, 0, 0, zt5.H(null, intent.getData(), f1.x, f1.y, true));
                if (t0 != null) {
                    bc1 bc1Var = this.R;
                    if (bc1Var != null) {
                        bc1Var.D((String) t0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                ug4.g(th, true);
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
        be3 be3Var = this.a;
        if (be3Var != null) {
            r48 r48Var = (r48) be3Var.b;
            if (r48Var.b.remove(be3Var)) {
                r48Var.a();
            }
            this.a = null;
        }
        zg0 zg0Var = this.a0;
        if (zg0Var != null) {
            zg0Var.d();
        }
    }

    public final void p0(android.graphics.Bitmap r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc1.p0(android.graphics.Bitmap):void");
    }

    public final d57 t0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        d57 d57Var;
        d57 d57Var2;
        int i4;
        int i5;
        dq6 dq6Var;
        PointF[] pointFArr;
        String str;
        cl2 cl2Var;
        d57 d57Var3 = null;
        try {
            RectF rectF = new RectF();
            zg0 zg0Var = this.a0;
            float f = Float.MIN_VALUE;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            try {
                if (zg0Var != null && zg0Var.b.k()) {
                    if (bitmap != null) {
                        cl2Var = new cl2((byte) 12);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        cl2Var.d = bitmap;
                        qe0 qe0Var = (qe0) cl2Var.b;
                        qe0Var.a = width;
                        qe0Var.b = height;
                        i4 = bitmap.getWidth();
                        i5 = bitmap.getHeight();
                    } else {
                        cl2Var = new cl2((byte) 12);
                        ByteBuffer wrap = ByteBuffer.wrap(null);
                        int width2 = size.getWidth();
                        int height2 = size.getHeight();
                        if (wrap != null) {
                            if (wrap.capacity() >= width2 * height2) {
                                cl2Var.c = wrap;
                                qe0 qe0Var2 = (qe0) cl2Var.b;
                                qe0Var2.a = width2;
                                qe0Var2.b = height2;
                                i4 = size.getWidth();
                                i5 = size.getWidth();
                            } else {
                                throw new IllegalArgumentException("Invalid image data size.");
                            }
                        } else {
                            throw new IllegalArgumentException("Null image data supplied.");
                        }
                    }
                    SparseArray h = this.a0.h(cl2Var);
                    if (h.size() > 0) {
                        yg0 yg0Var = (yg0) h.valueAt(0);
                        String str2 = yg0Var.b;
                        Point[] pointArr = yg0Var.e;
                        pointFArr = s0(pointArr, i4, i5);
                        if (pointArr.length == 0) {
                            rectF = null;
                            d57Var2 = null;
                            str = str2;
                        } else {
                            int length = pointArr.length;
                            float f3 = Float.MIN_VALUE;
                            float f4 = Float.MAX_VALUE;
                            while (i6 < length) {
                                Point point = pointArr[i6];
                                d57 d57Var4 = d57Var3;
                                f2 = Math.min(f2, point.x);
                                f = Math.max(f, point.x);
                                f4 = Math.min(f4, point.y);
                                f3 = Math.max(f3, point.y);
                                i6++;
                                d57Var3 = d57Var4;
                            }
                            d57Var2 = d57Var3;
                            rectF.set(f2, f4, f, f3);
                            str = str2;
                        }
                    } else {
                        d57Var2 = null;
                        if (bitmap != null) {
                            Bitmap m0 = m0(bitmap);
                            bitmap.recycle();
                            cl2 cl2Var2 = new cl2((byte) 12);
                            int width3 = m0.getWidth();
                            int height3 = m0.getHeight();
                            cl2Var2.d = m0;
                            qe0 qe0Var3 = (qe0) cl2Var2.b;
                            qe0Var3.a = width3;
                            qe0Var3.b = height3;
                            i4 = m0.getWidth();
                            i5 = m0.getHeight();
                            SparseArray h2 = this.a0.h(cl2Var2);
                            if (h2.size() > 0) {
                                yg0 yg0Var2 = (yg0) h2.valueAt(0);
                                String str3 = yg0Var2.b;
                                Point[] pointArr2 = yg0Var2.e;
                                pointFArr = s0(pointArr2, i4, i5);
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
                                Bitmap o0 = o0(m0);
                                m0.recycle();
                                cl2 cl2Var3 = new cl2((byte) 12);
                                int width4 = o0.getWidth();
                                int height4 = o0.getHeight();
                                cl2Var3.d = o0;
                                qe0 qe0Var4 = (qe0) cl2Var3.b;
                                qe0Var4.a = width4;
                                qe0Var4.b = height4;
                                int width5 = m0.getWidth();
                                int height5 = m0.getHeight();
                                SparseArray h3 = this.a0.h(cl2Var3);
                                if (h3.size() > 0) {
                                    yg0 yg0Var3 = (yg0) h3.valueAt(0);
                                    String str4 = yg0Var3.b;
                                    Point[] pointArr3 = yg0Var3.e;
                                    PointF[] s0 = s0(pointArr3, width5, height5);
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
                                    pointFArr = s0;
                                    i5 = height5;
                                    str = str4;
                                    i4 = width5;
                                } else {
                                    i4 = width5;
                                    i5 = height5;
                                }
                            }
                        }
                        d57 d57Var5 = d57Var2;
                        pointFArr = d57Var5;
                        str = d57Var5;
                    }
                } else {
                    d57Var2 = null;
                    if (this.Z != null) {
                        if (bitmap != null) {
                            int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                            dq6Var = new ec9(bitmap.getWidth(), bitmap.getHeight(), iArr);
                            i4 = bitmap.getWidth();
                            i5 = bitmap.getHeight();
                        } else {
                            hp8 hp8Var = new hp8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                            i4 = size.getWidth();
                            i5 = size.getHeight();
                            dq6Var = hp8Var;
                        }
                        cc7 u = this.Z.u(new c57(new d57(dq6Var)));
                        fo9[] fo9VarArr = (fo9[]) u.c;
                        String str5 = (String) u.b;
                        if (fo9VarArr.length == 0) {
                            pointFArr = null;
                            rectF = null;
                        } else {
                            float f9 = Float.MIN_VALUE;
                            float f10 = Float.MAX_VALUE;
                            for (fo9 fo9Var : fo9VarArr) {
                                float f11 = fo9Var.a;
                                float f12 = fo9Var.b;
                                f2 = Math.min(f2, f11);
                                f = Math.max(f, fo9Var.a);
                                f10 = Math.min(f10, f12);
                                f9 = Math.max(f9, f12);
                            }
                            rectF.set(f2, f10, f, f9);
                            if (fo9VarArr.length == 4) {
                                pointFArr = new PointF[4];
                                for (int i7 = 0; i7 < 4; i7++) {
                                    fo9 fo9Var2 = fo9VarArr[i7];
                                    pointFArr[i7] = new PointF(fo9Var2.a / i4, fo9Var2.b / i5);
                                }
                            } else {
                                pointFArr = null;
                            }
                        }
                        str = str5;
                    } else {
                        i4 = 1;
                        i5 = 1;
                        d57 d57Var52 = d57Var2;
                        pointFArr = d57Var52;
                        str = d57Var52;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    nm.h3(new ub1(this, (byte) 8));
                    return d57Var2;
                } else if (this.b0 == 2 && !str.startsWith("tg://login?token=")) {
                    nm.h3(new ub1(this, (byte) 8));
                    return d57Var2;
                } else {
                    d57 d57Var6 = new d57((byte) 14);
                    if (rectF != null) {
                        float M = nm.M(25.0f);
                        float M2 = nm.M(15.0f);
                        rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                        float f13 = i4;
                        float f14 = i5;
                        rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                    }
                    d57Var6.d = pointFArr;
                    d57Var6.c = rectF;
                    d57Var6.b = str;
                    return d57Var6;
                }
            } catch (Throwable unused) {
                nm.h3(new ub1(this, (byte) 8));
                return d57Var;
            }
        } catch (Throwable unused2) {
            d57Var = d57Var3;
        }
    }

    public final void u0() {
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
