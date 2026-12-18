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
public class qc1 extends e {
    public boolean H;
    public j7b I;
    public float J;
    public final PointF[] K;
    public final PointF[] L;
    public final PointF[] M;
    public final PointF[] N;
    public final RectF O;
    public final RectF P;
    public long Q;
    public pc1 R;
    public boolean S;
    public long T;
    public int U;
    public int V;
    public String W;
    public final byte X;
    public boolean Y;
    public kf8 Z;
    public br4 a;
    public ug0 a0;
    public oc1 b;
    public final byte b0;
    public TextView c;
    public ValueAnimator c0;
    public CameraView d;
    public float d0;
    public final HandlerThread e;
    public float e0;
    public Handler f;
    public j7b f0;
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

    public qc1(int i) {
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
            Utilities.e.b(new ic1(this, (byte) 7));
        }
        int o = hwa.o();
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

    public static mc1 q0(Activity activity, int i, pc1 pc1Var) {
        if (activity == null) {
            return null;
        }
        mc1 mc1Var = new mc1(activity, new aw5[]{new ActionBarLayout(activity, false)}, i, pc1Var);
        mc1Var.u0(false);
        cm.l3(mc1Var, false);
        cm.r3(mc1Var, -16777216, false, null);
        mc1Var.u0(false);
        mc1Var.getWindow().addFlags(512);
        mc1Var.show();
        return mc1Var;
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
        this.actionBar.setBackButtonImage(2131231248);
        boolean z = this.H;
        a aVar = this.actionBar;
        byte b = this.b0;
        g98 g98Var = null;
        if (z) {
            aVar.J(-1, false);
            this.actionBar.I(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            m7c.l(aVar, 1, j6c.t6, null);
            m7c.l(this.actionBar, 3, j6c.o8, null);
            m7c.l(this.actionBar, 5, j6c.u8, null);
        } else {
            aVar.J(j6c.v0(null, j6c.t6, false), false);
            this.actionBar.I(j6c.v0(null, j6c.o8, false), false);
            this.actionBar.setTitleColor(j6c.v0(null, j6c.u8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!cm.R1() && !m0()) {
            a aVar2 = this.actionBar;
            if (aVar2.M && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                m7c.h(j6c.r8, aVar2.N0, view);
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
        nc1 nc1Var = new nc1(this, context);
        nc1Var.setOnTouchListener(new s8((byte) 20));
        this.fragmentView = nc1Var;
        if (m0()) {
            this.fragmentView.postDelayed(new ic1(this, (byte) 6), 450L);
        } else {
            k0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = j6c.X5;
            m7c.h(i, null, aVar3);
            m7c.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.J(-1, false);
            this.actionBar.I(587202559, false);
            nc1Var.setBackgroundColor(-16777216);
            nc1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(on6.M0(2131753871, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(ci6.c());
        paint2.setColor(lq2.o(-1, 40));
        oc1 oc1Var = new oc1(context, paint2);
        this.b = oc1Var;
        oc1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        nc1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(j6c.v0(null, j6c.x6, false));
        } else {
            m7c.X(textView, j6c.x6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        nc1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(on6.M0(2131747076, null));
            this.c.setText(on6.M0(2131747075, null));
            m7c.X(this.b, j6c.A6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131753874, null));
                String[] strArr = {on6.M0(2131753879, null), on6.M0(2131753869, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new yl((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new drc(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new wqc(cm.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(cm.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(on6.M0(2131753871, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(cm.M(10.0f), 0, cm.M(10.0f), cm.M(10.0f));
            g98Var = null;
            this.h.setText(on6.M0(2131753873, null));
            nc1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232659);
            this.w.setBackgroundDrawable(j6c.H(cm.M(60.0f), 587202559));
            nc1Var.addView(this.w);
            this.w.setOnClickListener(new o91(this, (byte) 3));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            g98Var = ((LaunchActivity) parentActivity).x1;
        }
        if (g98Var != null && this.a == null) {
            br4 br4Var = new br4(g98Var, (byte) 22);
            g98Var.b.add(br4Var);
            g98Var.a();
            this.a = br4Var;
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
        arrayList.add(new o7c(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
        arrayList.add(new o7c(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.x6));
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
            this.d.setDelegate(new xh0(this, (byte) 27));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, zdf.c(-1.0f, -1));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc1.o0(android.graphics.Bitmap):void");
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 11 && intent != null && intent.getData() != null) {
            try {
                Point e1 = cm.e1();
                p97 s0 = s0(null, 0, 0, 0, py5.H(null, intent.getData(), e1.x, e1.y, true));
                if (s0 != null) {
                    pc1 pc1Var = this.R;
                    if (pc1Var != null) {
                        pc1Var.C((String) s0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                pj4.g(th, true);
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
        br4 br4Var = this.a;
        if (br4Var != null) {
            g98 g98Var = (g98) br4Var.b;
            if (g98Var.b.remove(br4Var)) {
                g98Var.a();
            }
            this.a = null;
        }
        ug0 ug0Var = this.a0;
        if (ug0Var != null) {
            ug0Var.d();
        }
    }

    public final p97 s0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        p97 p97Var;
        p97 p97Var2;
        int i4;
        int i5;
        nu6 nu6Var;
        ?? r5;
        String str;
        re3 re3Var;
        p97 p97Var3 = null;
        try {
            RectF rectF = new RectF();
            ug0 ug0Var = this.a0;
            float f = Float.MIN_VALUE;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            try {
                if (ug0Var != null && ug0Var.b.k()) {
                    if (bitmap != null) {
                        re3Var = new re3((byte) 8);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        re3Var.d = bitmap;
                        le0 le0Var = (le0) re3Var.b;
                        le0Var.a = width;
                        le0Var.b = height;
                        i4 = bitmap.getWidth();
                        i5 = bitmap.getHeight();
                    } else {
                        re3Var = new re3((byte) 8);
                        ByteBuffer wrap = ByteBuffer.wrap(null);
                        int width2 = size.getWidth();
                        int height2 = size.getHeight();
                        if (wrap != null) {
                            if (wrap.capacity() >= width2 * height2) {
                                re3Var.c = wrap;
                                le0 le0Var2 = (le0) re3Var.b;
                                le0Var2.a = width2;
                                le0Var2.b = height2;
                                i4 = size.getWidth();
                                i5 = size.getWidth();
                            } else {
                                throw new IllegalArgumentException("Invalid image data size.");
                            }
                        } else {
                            throw new IllegalArgumentException("Null image data supplied.");
                        }
                    }
                    SparseArray h = this.a0.h(re3Var);
                    if (h.size() > 0) {
                        tg0 tg0Var = (tg0) h.valueAt(0);
                        String str2 = tg0Var.b;
                        Point[] pointArr = tg0Var.e;
                        r5 = r0(pointArr, i4, i5);
                        if (pointArr.length == 0) {
                            rectF = null;
                            p97Var2 = null;
                            str = str2;
                        } else {
                            int length = pointArr.length;
                            float f3 = Float.MIN_VALUE;
                            float f4 = Float.MAX_VALUE;
                            while (i6 < length) {
                                Point point = pointArr[i6];
                                p97 p97Var4 = p97Var3;
                                f2 = Math.min(f2, point.x);
                                f = Math.max(f, point.x);
                                f4 = Math.min(f4, point.y);
                                f3 = Math.max(f3, point.y);
                                i6++;
                                p97Var3 = p97Var4;
                            }
                            p97Var2 = p97Var3;
                            rectF.set(f2, f4, f, f3);
                            str = str2;
                        }
                    } else {
                        p97Var2 = null;
                        if (bitmap != null) {
                            Bitmap l0 = l0(bitmap);
                            bitmap.recycle();
                            re3 re3Var2 = new re3((byte) 8);
                            int width3 = l0.getWidth();
                            int height3 = l0.getHeight();
                            re3Var2.d = l0;
                            le0 le0Var3 = (le0) re3Var2.b;
                            le0Var3.a = width3;
                            le0Var3.b = height3;
                            i4 = l0.getWidth();
                            i5 = l0.getHeight();
                            SparseArray h2 = this.a0.h(re3Var2);
                            if (h2.size() > 0) {
                                tg0 tg0Var2 = (tg0) h2.valueAt(0);
                                String str3 = tg0Var2.b;
                                Point[] pointArr2 = tg0Var2.e;
                                r5 = r0(pointArr2, i4, i5);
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
                                re3 re3Var3 = new re3((byte) 8);
                                int width4 = n0.getWidth();
                                int height4 = n0.getHeight();
                                re3Var3.d = n0;
                                le0 le0Var4 = (le0) re3Var3.b;
                                le0Var4.a = width4;
                                le0Var4.b = height4;
                                int width5 = l0.getWidth();
                                int height5 = l0.getHeight();
                                SparseArray h3 = this.a0.h(re3Var3);
                                if (h3.size() > 0) {
                                    tg0 tg0Var3 = (tg0) h3.valueAt(0);
                                    String str4 = tg0Var3.b;
                                    Point[] pointArr3 = tg0Var3.e;
                                    r5 = r0(pointArr3, width5, height5);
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
                                    i5 = height5;
                                    str = str4;
                                    i4 = width5;
                                } else {
                                    i4 = width5;
                                    i5 = height5;
                                }
                            }
                        }
                        p97 p97Var5 = p97Var2;
                        r5 = p97Var5;
                        str = p97Var5;
                    }
                } else {
                    p97Var2 = null;
                    if (this.Z != null) {
                        if (bitmap != null) {
                            int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                            nu6Var = new xh9(bitmap.getWidth(), bitmap.getHeight(), iArr);
                            int width6 = bitmap.getWidth();
                            i5 = bitmap.getHeight();
                            i4 = width6;
                        } else {
                            ru8 ru8Var = new ru8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                            i4 = size.getWidth();
                            i5 = size.getHeight();
                            nu6Var = ru8Var;
                        }
                        e29 T = this.Z.T(new yk2(new p97(nu6Var), (byte) 9));
                        gu9[] gu9VarArr = (gu9[]) T.c;
                        String str5 = (String) T.b;
                        if (gu9VarArr.length == 0) {
                            r5 = null;
                            rectF = null;
                        } else {
                            float f9 = Float.MIN_VALUE;
                            float f10 = Float.MAX_VALUE;
                            for (gu9 gu9Var : gu9VarArr) {
                                float f11 = gu9Var.a;
                                float f12 = gu9Var.b;
                                f2 = Math.min(f2, f11);
                                f = Math.max(f, gu9Var.a);
                                f10 = Math.min(f10, f12);
                                f9 = Math.max(f9, f12);
                            }
                            rectF.set(f2, f10, f, f9);
                            if (gu9VarArr.length == 4) {
                                r5 = new PointF[4];
                                for (int i7 = 0; i7 < 4; i7++) {
                                    gu9 gu9Var2 = gu9VarArr[i7];
                                    r5[i7] = new PointF(gu9Var2.a / i4, gu9Var2.b / i5);
                                }
                            } else {
                                r5 = null;
                            }
                        }
                        str = str5;
                    } else {
                        i4 = 1;
                        i5 = 1;
                        p97 p97Var52 = p97Var2;
                        r5 = p97Var52;
                        str = p97Var52;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    cm.f3(new ic1(this, (byte) 8));
                    return p97Var2;
                } else if (this.b0 == 2 && !str.startsWith("tg://login?token=")) {
                    cm.f3(new ic1(this, (byte) 8));
                    return p97Var2;
                } else {
                    p97 p97Var6 = new p97((byte) 13);
                    if (rectF != null) {
                        float M = cm.M(25.0f);
                        float M2 = cm.M(15.0f);
                        rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                        float f13 = i4;
                        float f14 = i5;
                        rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                    }
                    p97Var6.d = r5;
                    p97Var6.c = rectF;
                    p97Var6.b = str;
                    return p97Var6;
                }
            } catch (Throwable unused) {
                cm.f3(new ic1(this, (byte) 8));
                return p97Var;
            }
        } catch (Throwable unused2) {
            p97Var = p97Var3;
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
