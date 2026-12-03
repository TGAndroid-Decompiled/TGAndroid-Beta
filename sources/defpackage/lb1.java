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
public class lb1 extends e {
    public boolean E;
    public mva F;
    public float G;
    public final PointF[] H;
    public final PointF[] I;
    public final PointF[] J;
    public final PointF[] K;
    public final RectF L;
    public final RectF M;
    public long N;
    public kb1 O;
    public boolean P;
    public long Q;
    public int R;
    public int S;
    public String T;
    public final byte U;
    public boolean V;
    public fw8 W;
    public xf0 X;
    public final byte Y;
    public ValueAnimator Z;
    public fj4 a;
    public float a0;
    public jb1 b;
    public float b0;
    public TextView c;
    public mva c0;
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

    public lb1(int i) {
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
            Utilities.e.c(new db1(this, (byte) 7));
        }
        int o = lka.o();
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

    public static hb1 j0(Activity activity, int i, kb1 kb1Var) {
        if (activity == null) {
            return null;
        }
        hb1 hb1Var = new hb1(activity, new qo5[]{new ActionBarLayout(activity, false)}, i, kb1Var);
        hb1Var.v0(false);
        ol.j3(hb1Var, false);
        ol.p3(hb1Var, -16777216, false, null);
        hb1Var.v0(false);
        hb1Var.getWindow().addFlags(512);
        hb1Var.show();
        return hb1Var;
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
        cz7 cz7Var = null;
        if (z) {
            aVar.L(-1, false);
            this.actionBar.K(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            uub.l(aVar, 1, wtb.z6, null);
            uub.l(this.actionBar, 3, wtb.u8, null);
            uub.l(this.actionBar, 5, wtb.A8, null);
        } else {
            aVar.L(wtb.w0(null, wtb.z6, false), false);
            this.actionBar.K(wtb.w0(null, wtb.u8, false), false);
            this.actionBar.setTitleColor(wtb.w0(null, wtb.A8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!ol.P1() && !f0()) {
            a aVar2 = this.actionBar;
            if (aVar2.J && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                uub.h(wtb.x8, aVar2.K0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = aVar2.getStatusBarInset();
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                aVar2.w.setLayoutParams(layoutParams);
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 17));
        this.n.setColor(2130706432);
        Paint paint = this.r;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        ib1 ib1Var = new ib1(this, context);
        ib1Var.setOnTouchListener(new p8((byte) 21));
        this.fragmentView = ib1Var;
        if (f0()) {
            this.fragmentView.postDelayed(new db1(this, (byte) 6), 450L);
        } else {
            d0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = wtb.d6;
            uub.h(i, null, aVar3);
            uub.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.L(-1, false);
            this.actionBar.K(587202559, false);
            ib1Var.setBackgroundColor(-16777216);
            ib1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(of6.M0(2131753870, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(ca6.c());
        paint2.setColor(lo2.o(-1, 40));
        jb1 jb1Var = new jb1(context, paint2);
        this.b = jb1Var;
        jb1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        ib1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(wtb.w0(null, wtb.D6, false));
        } else {
            uub.X(textView, wtb.D6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        ib1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(of6.M0(2131747184, null));
            this.c.setText(of6.M0(2131747183, null));
            uub.X(this.b, wtb.G6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131753873, null));
                String[] strArr = {of6.M0(2131753878, null), of6.M0(2131753868, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new kl((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new fec(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new ydc(ol.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(ol.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(of6.M0(2131753870, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(ol.M(10.0f), 0, ol.M(10.0f), ol.M(10.0f));
            cz7Var = null;
            this.h.setText(of6.M0(2131753872, null));
            ib1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232649);
            this.w.setBackgroundDrawable(wtb.K(ol.M(60.0f), 587202559));
            ib1Var.addView(this.w);
            this.w.setOnClickListener(new r91(this, (byte) 2));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            cz7Var = ((LaunchActivity) parentActivity).t1;
        }
        if (cz7Var != null && this.a == null) {
            fj4 fj4Var = new fj4(cz7Var, (byte) 20);
            cz7Var.b.add(fj4Var);
            cz7Var.a();
            this.a = fj4Var;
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
            this.d.setDelegate(new ah0(this, (byte) 27));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, sye.c(-1.0f, -1));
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
        arrayList.add(new wub(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
        arrayList.add(new wub(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.D6));
        return arrayList;
    }

    public final void h0(android.graphics.Bitmap r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb1.h0(android.graphics.Bitmap):void");
    }

    public final n17 l0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        n17 n17Var;
        RectF rectF;
        xf0 xf0Var;
        float f;
        float f2;
        int i4;
        n17 n17Var2;
        int i5;
        int i6;
        km6 km6Var;
        ?? r5;
        String str;
        no3 no3Var;
        n17 n17Var3 = null;
        try {
            rectF = new RectF();
            xf0Var = this.X;
            f = Float.MIN_VALUE;
            f2 = Float.MAX_VALUE;
            i4 = 0;
        } catch (Throwable unused) {
            n17Var = n17Var3;
        }
        try {
            if (xf0Var != null && xf0Var.b.k()) {
                if (bitmap != null) {
                    no3Var = new no3((byte) 4);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    no3Var.d = bitmap;
                    od0 od0Var = (od0) no3Var.b;
                    od0Var.a = width;
                    od0Var.b = height;
                    i5 = bitmap.getWidth();
                    i6 = bitmap.getHeight();
                } else {
                    no3Var = new no3((byte) 4);
                    ByteBuffer wrap = ByteBuffer.wrap(null);
                    int width2 = size.getWidth();
                    int height2 = size.getHeight();
                    if (wrap != null) {
                        if (wrap.capacity() >= width2 * height2) {
                            no3Var.c = wrap;
                            od0 od0Var2 = (od0) no3Var.b;
                            od0Var2.a = width2;
                            od0Var2.b = height2;
                            i5 = size.getWidth();
                            i6 = size.getWidth();
                        } else {
                            throw new IllegalArgumentException("Invalid image data size.");
                        }
                    } else {
                        throw new IllegalArgumentException("Null image data supplied.");
                    }
                }
                SparseArray h = this.X.h(no3Var);
                if (h.size() > 0) {
                    wf0 wf0Var = (wf0) h.valueAt(0);
                    String str2 = wf0Var.b;
                    Point[] pointArr = wf0Var.e;
                    r5 = k0(pointArr, i5, i6);
                    if (pointArr.length == 0) {
                        rectF = null;
                        n17Var2 = null;
                        str = str2;
                    } else {
                        int length = pointArr.length;
                        float f3 = Float.MIN_VALUE;
                        float f4 = Float.MAX_VALUE;
                        while (i4 < length) {
                            Point point = pointArr[i4];
                            n17 n17Var4 = n17Var3;
                            f2 = Math.min(f2, point.x);
                            f = Math.max(f, point.x);
                            f4 = Math.min(f4, point.y);
                            f3 = Math.max(f3, point.y);
                            i4++;
                            n17Var3 = n17Var4;
                        }
                        n17Var2 = n17Var3;
                        rectF.set(f2, f4, f, f3);
                        str = str2;
                    }
                } else {
                    n17Var2 = null;
                    if (bitmap != null) {
                        Bitmap e0 = e0(bitmap);
                        bitmap.recycle();
                        no3 no3Var2 = new no3((byte) 4);
                        int width3 = e0.getWidth();
                        int height3 = e0.getHeight();
                        no3Var2.d = e0;
                        od0 od0Var3 = (od0) no3Var2.b;
                        od0Var3.a = width3;
                        od0Var3.b = height3;
                        i5 = e0.getWidth();
                        i6 = e0.getHeight();
                        SparseArray h2 = this.X.h(no3Var2);
                        if (h2.size() > 0) {
                            wf0 wf0Var2 = (wf0) h2.valueAt(0);
                            String str3 = wf0Var2.b;
                            Point[] pointArr2 = wf0Var2.e;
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
                            no3 no3Var3 = new no3((byte) 4);
                            int width4 = g0.getWidth();
                            int height4 = g0.getHeight();
                            no3Var3.d = g0;
                            od0 od0Var4 = (od0) no3Var3.b;
                            od0Var4.a = width4;
                            od0Var4.b = height4;
                            int width5 = e0.getWidth();
                            int height5 = e0.getHeight();
                            SparseArray h3 = this.X.h(no3Var3);
                            if (h3.size() > 0) {
                                wf0 wf0Var3 = (wf0) h3.valueAt(0);
                                String str4 = wf0Var3.b;
                                Point[] pointArr3 = wf0Var3.e;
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
                    n17 n17Var5 = n17Var2;
                    r5 = n17Var5;
                    str = n17Var5;
                }
            } else {
                n17Var2 = null;
                if (this.W != null) {
                    if (bitmap != null) {
                        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                        km6Var = new g79(bitmap.getWidth(), bitmap.getHeight(), iArr);
                        int width6 = bitmap.getWidth();
                        i6 = bitmap.getHeight();
                        i5 = width6;
                    } else {
                        jk8 jk8Var = new jk8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                        i5 = size.getWidth();
                        i6 = size.getHeight();
                        km6Var = jk8Var;
                    }
                    no3 j = this.W.j(new aj2(new n17(km6Var), (byte) 9));
                    uj9[] uj9VarArr = (uj9[]) j.b;
                    String str5 = (String) j.c;
                    if (uj9VarArr.length == 0) {
                        r5 = null;
                        rectF = null;
                    } else {
                        float f9 = Float.MIN_VALUE;
                        float f10 = Float.MAX_VALUE;
                        for (uj9 uj9Var : uj9VarArr) {
                            float f11 = uj9Var.a;
                            float f12 = uj9Var.b;
                            f2 = Math.min(f2, f11);
                            f = Math.max(f, uj9Var.a);
                            f10 = Math.min(f10, f12);
                            f9 = Math.max(f9, f12);
                        }
                        rectF.set(f2, f10, f, f9);
                        if (uj9VarArr.length == 4) {
                            r5 = new PointF[4];
                            for (int i7 = 0; i7 < 4; i7++) {
                                uj9 uj9Var2 = uj9VarArr[i7];
                                r5[i7] = new PointF(uj9Var2.a / i5, uj9Var2.b / i6);
                            }
                        } else {
                            r5 = null;
                        }
                    }
                    str = str5;
                } else {
                    i5 = 1;
                    i6 = 1;
                    n17 n17Var52 = n17Var2;
                    r5 = n17Var52;
                    str = n17Var52;
                }
            }
            if (TextUtils.isEmpty(str)) {
                ol.d3(new db1(this, (byte) 8));
                return n17Var2;
            } else if (this.Y == 2 && !str.startsWith("tg://login?token=")) {
                ol.d3(new db1(this, (byte) 8));
                return n17Var2;
            } else {
                n17 n17Var6 = new n17((byte) 13);
                if (rectF != null) {
                    float M = ol.M(25.0f);
                    float M2 = ol.M(15.0f);
                    rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                    float f13 = i5;
                    float f14 = i6;
                    rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                }
                n17Var6.d = r5;
                n17Var6.c = rectF;
                n17Var6.b = str;
                return n17Var6;
            }
        } catch (Throwable unused2) {
            ol.d3(new db1(this, (byte) 8));
            return n17Var;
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
                Point c1 = ol.c1();
                n17 l0 = l0(null, 0, 0, 0, br5.H(null, intent.getData(), c1.x, c1.y, true));
                if (l0 != null) {
                    kb1 kb1Var = this.O;
                    if (kb1Var != null) {
                        kb1Var.w((String) l0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                ue4.g(th, true);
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
        fj4 fj4Var = this.a;
        if (fj4Var != null) {
            cz7 cz7Var = (cz7) fj4Var.b;
            if (cz7Var.b.remove(fj4Var)) {
                cz7Var.a();
            }
            this.a = null;
        }
        xf0 xf0Var = this.X;
        if (xf0Var != null) {
            xf0Var.d();
        }
    }
}
