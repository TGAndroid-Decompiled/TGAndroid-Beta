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
public class jd1 extends e {
    public boolean H;
    public z8b I;
    public float J;
    public final PointF[] K;
    public final PointF[] L;
    public final PointF[] M;
    public final PointF[] N;
    public final RectF O;
    public final RectF P;
    public long Q;
    public id1 R;
    public boolean S;
    public long T;
    public int U;
    public int V;
    public String W;
    public final byte X;
    public boolean Y;
    public kc5 Z;
    public zo4 a;
    public sh0 a0;
    public hd1 b;
    public final byte b0;
    public TextView c;
    public ValueAnimator c0;
    public CameraView d;
    public float d0;
    public final HandlerThread e;
    public float e0;
    public Handler f;
    public z8b f0;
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

    public jd1(int i) {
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
        if (n0()) {
            Utilities.e.b(new bd1(this, (byte) 7));
        }
        int o = pxa.o();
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

    public static fd1 r0(Activity activity, int i, id1 id1Var) {
        if (activity == null) {
            return null;
        }
        fd1 fd1Var = new fd1(activity, new yw5[]{new ActionBarLayout(activity, false)}, i, id1Var);
        fd1Var.w0(false);
        an.n3(fd1Var, false);
        an.t3(fd1Var, -16777216, false, null);
        fd1Var.w0(false);
        fd1Var.getWindow().addFlags(512);
        fd1Var.show();
        return fd1Var;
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
        ra8 ra8Var = null;
        if (z) {
            aVar.L(-1, false);
            this.actionBar.K(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            qsd.l(aVar, 1, ord.t6, null);
            qsd.l(this.actionBar, 3, ord.o8, null);
            qsd.l(this.actionBar, 5, ord.u8, null);
        } else {
            aVar.L(ord.v0(null, ord.t6, false), false);
            this.actionBar.K(ord.v0(null, ord.o8, false), false);
            this.actionBar.setTitleColor(ord.v0(null, ord.u8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!an.S1() && !n0()) {
            a aVar2 = this.actionBar;
            if (aVar2.M && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                qsd.h(ord.r8, aVar2.N0, view);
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
        gd1 gd1Var = new gd1(this, context);
        gd1Var.setOnTouchListener(new s8((byte) 20));
        this.fragmentView = gd1Var;
        if (n0()) {
            this.fragmentView.postDelayed(new bd1(this, (byte) 6), 450L);
        } else {
            l0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = ord.X5;
            qsd.h(i, null, aVar3);
            qsd.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.L(-1, false);
            this.actionBar.K(587202559, false);
            gd1Var.setBackgroundColor(-16777216);
            gd1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(qo6.M0(2131753839, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(fj6.c());
        paint2.setColor(gr2.p(-1, 40));
        hd1 hd1Var = new hd1(context, paint2);
        this.b = hd1Var;
        hd1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        gd1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(ord.v0(null, ord.x6, false));
        } else {
            qsd.X(textView, ord.x6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        gd1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(qo6.M0(2131747035, null));
            this.c.setText(qo6.M0(2131747034, null));
            qsd.X(this.b, ord.A6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131753842, null));
                String[] strArr = {qo6.M0(2131753847, null), qo6.M0(2131753837, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new wm((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new pce(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new ice(an.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(an.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(qo6.M0(2131753839, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(an.M(10.0f), 0, an.M(10.0f), an.M(10.0f));
            ra8Var = null;
            this.h.setText(qo6.M0(2131753841, null));
            gd1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232660);
            this.w.setBackgroundDrawable(ord.I(an.M(60.0f), 587202559));
            gd1Var.addView(this.w);
            this.w.setOnClickListener(new t91(this, (byte) 4));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            ra8Var = ((LaunchActivity) parentActivity).z1;
        }
        if (ra8Var != null && this.a == null) {
            zo4 zo4Var = new zo4(ra8Var, (byte) 23);
            ra8Var.b.add(zo4Var);
            ra8Var.a();
            this.a = zo4Var;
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
        arrayList.add(new ssd(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A6));
        arrayList.add(new ssd(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.x6));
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
            this.d.setDelegate(new tg0(this, (byte) 29));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, tzg.c(-1.0f, -1));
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
                Point f1 = an.f1();
                ta7 t0 = t0(null, 0, 0, 0, nz5.H(null, intent.getData(), f1.x, f1.y, true));
                if (t0 != null) {
                    id1 id1Var = this.R;
                    if (id1Var != null) {
                        id1Var.t((String) t0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                mk4.g(th, true);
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
        zo4 zo4Var = this.a;
        if (zo4Var != null) {
            ra8 ra8Var = (ra8) zo4Var.b;
            if (ra8Var.b.remove(zo4Var)) {
                ra8Var.a();
            }
            this.a = null;
        }
        sh0 sh0Var = this.a0;
        if (sh0Var != null) {
            sh0Var.d();
        }
    }

    public final void p0(android.graphics.Bitmap r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd1.p0(android.graphics.Bitmap):void");
    }

    public final ta7 t0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        ta7 ta7Var;
        ta7 ta7Var2;
        int i4;
        int i5;
        qv6 qv6Var;
        PointF[] pointFArr;
        String str;
        t63 t63Var;
        ta7 ta7Var3 = null;
        try {
            RectF rectF = new RectF();
            sh0 sh0Var = this.a0;
            float f = Float.MIN_VALUE;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            try {
                if (sh0Var != null && sh0Var.b.k()) {
                    if (bitmap != null) {
                        t63Var = new t63((byte) 9);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        t63Var.d = bitmap;
                        jf0 jf0Var = (jf0) t63Var.b;
                        jf0Var.a = width;
                        jf0Var.b = height;
                        i4 = bitmap.getWidth();
                        i5 = bitmap.getHeight();
                    } else {
                        t63Var = new t63((byte) 9);
                        ByteBuffer wrap = ByteBuffer.wrap(null);
                        int width2 = size.getWidth();
                        int height2 = size.getHeight();
                        if (wrap != null) {
                            if (wrap.capacity() >= width2 * height2) {
                                t63Var.c = wrap;
                                jf0 jf0Var2 = (jf0) t63Var.b;
                                jf0Var2.a = width2;
                                jf0Var2.b = height2;
                                i4 = size.getWidth();
                                i5 = size.getWidth();
                            } else {
                                throw new IllegalArgumentException("Invalid image data size.");
                            }
                        } else {
                            throw new IllegalArgumentException("Null image data supplied.");
                        }
                    }
                    SparseArray h = this.a0.h(t63Var);
                    if (h.size() > 0) {
                        rh0 rh0Var = (rh0) h.valueAt(0);
                        String str2 = rh0Var.b;
                        Point[] pointArr = rh0Var.e;
                        pointFArr = s0(pointArr, i4, i5);
                        if (pointArr.length == 0) {
                            rectF = null;
                            ta7Var2 = null;
                            str = str2;
                        } else {
                            int length = pointArr.length;
                            float f3 = Float.MIN_VALUE;
                            float f4 = Float.MAX_VALUE;
                            while (i6 < length) {
                                Point point = pointArr[i6];
                                ta7 ta7Var4 = ta7Var3;
                                f2 = Math.min(f2, point.x);
                                f = Math.max(f, point.x);
                                f4 = Math.min(f4, point.y);
                                f3 = Math.max(f3, point.y);
                                i6++;
                                ta7Var3 = ta7Var4;
                            }
                            ta7Var2 = ta7Var3;
                            rectF.set(f2, f4, f, f3);
                            str = str2;
                        }
                    } else {
                        ta7Var2 = null;
                        if (bitmap != null) {
                            Bitmap m0 = m0(bitmap);
                            bitmap.recycle();
                            t63 t63Var2 = new t63((byte) 9);
                            int width3 = m0.getWidth();
                            int height3 = m0.getHeight();
                            t63Var2.d = m0;
                            jf0 jf0Var3 = (jf0) t63Var2.b;
                            jf0Var3.a = width3;
                            jf0Var3.b = height3;
                            i4 = m0.getWidth();
                            i5 = m0.getHeight();
                            SparseArray h2 = this.a0.h(t63Var2);
                            if (h2.size() > 0) {
                                rh0 rh0Var2 = (rh0) h2.valueAt(0);
                                String str3 = rh0Var2.b;
                                Point[] pointArr2 = rh0Var2.e;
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
                                t63 t63Var3 = new t63((byte) 9);
                                int width4 = o0.getWidth();
                                int height4 = o0.getHeight();
                                t63Var3.d = o0;
                                jf0 jf0Var4 = (jf0) t63Var3.b;
                                jf0Var4.a = width4;
                                jf0Var4.b = height4;
                                int width5 = m0.getWidth();
                                int height5 = m0.getHeight();
                                SparseArray h3 = this.a0.h(t63Var3);
                                if (h3.size() > 0) {
                                    rh0 rh0Var3 = (rh0) h3.valueAt(0);
                                    String str4 = rh0Var3.b;
                                    Point[] pointArr3 = rh0Var3.e;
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
                        ta7 ta7Var5 = ta7Var2;
                        pointFArr = ta7Var5;
                        str = ta7Var5;
                    }
                } else {
                    ta7Var2 = null;
                    if (this.Z != null) {
                        if (bitmap != null) {
                            int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                            qv6Var = new mj9(bitmap.getWidth(), bitmap.getHeight(), iArr);
                            i4 = bitmap.getWidth();
                            i5 = bitmap.getHeight();
                        } else {
                            zv8 zv8Var = new zv8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                            i4 = size.getWidth();
                            i5 = size.getHeight();
                            qv6Var = zv8Var;
                        }
                        sh8 P0 = this.Z.P0(new sa7(new ta7(qv6Var)));
                        sv9[] sv9VarArr = (sv9[]) P0.c;
                        String str5 = (String) P0.b;
                        if (sv9VarArr.length == 0) {
                            pointFArr = null;
                            rectF = null;
                        } else {
                            float f9 = Float.MIN_VALUE;
                            float f10 = Float.MAX_VALUE;
                            for (sv9 sv9Var : sv9VarArr) {
                                float f11 = sv9Var.a;
                                float f12 = sv9Var.b;
                                f2 = Math.min(f2, f11);
                                f = Math.max(f, sv9Var.a);
                                f10 = Math.min(f10, f12);
                                f9 = Math.max(f9, f12);
                            }
                            rectF.set(f2, f10, f, f9);
                            if (sv9VarArr.length == 4) {
                                pointFArr = new PointF[4];
                                for (int i7 = 0; i7 < 4; i7++) {
                                    sv9 sv9Var2 = sv9VarArr[i7];
                                    pointFArr[i7] = new PointF(sv9Var2.a / i4, sv9Var2.b / i5);
                                }
                            } else {
                                pointFArr = null;
                            }
                        }
                        str = str5;
                    } else {
                        i4 = 1;
                        i5 = 1;
                        ta7 ta7Var52 = ta7Var2;
                        pointFArr = ta7Var52;
                        str = ta7Var52;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    an.h3(new bd1(this, (byte) 8));
                    return ta7Var2;
                } else if (this.b0 == 2 && !str.startsWith("tg://login?token=")) {
                    an.h3(new bd1(this, (byte) 8));
                    return ta7Var2;
                } else {
                    ta7 ta7Var6 = new ta7((byte) 13);
                    if (rectF != null) {
                        float M = an.M(25.0f);
                        float M2 = an.M(15.0f);
                        rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                        float f13 = i4;
                        float f14 = i5;
                        rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                    }
                    ta7Var6.d = pointFArr;
                    ta7Var6.c = rectF;
                    ta7Var6.b = str;
                    return ta7Var6;
                }
            } catch (Throwable unused) {
                an.h3(new bd1(this, (byte) 8));
                return ta7Var;
            }
        } catch (Throwable unused2) {
            ta7Var = ta7Var3;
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
