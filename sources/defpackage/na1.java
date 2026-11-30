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
public class na1 extends e {
    public boolean E;
    public hsa F;
    public float G;
    public final PointF[] H;
    public final PointF[] I;
    public final PointF[] J;
    public final PointF[] K;
    public final RectF L;
    public final RectF M;
    public long N;
    public ma1 O;
    public boolean P;
    public long Q;
    public int R;
    public int S;
    public String T;
    public final byte U;
    public boolean V;
    public jj3 W;
    public af0 X;
    public final byte Y;
    public ValueAnimator Z;
    public ui4 a;
    public float a0;
    public la1 b;
    public float b0;
    public TextView c;
    public hsa c0;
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

    public na1(int i) {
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
        this.f0 = new p1(this, (byte) 11);
        this.g0 = 0.0f;
        this.h0 = 0L;
        this.Y = i;
        if (d0()) {
            Utilities.e.c(new fa1(this, (byte) 7));
        }
        int o = kha.o();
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

    public static Bitmap c0(Bitmap bitmap) {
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

    public static Bitmap e0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void g0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static ja1 h0(Activity activity, int i, ma1 ma1Var) {
        if (activity == null) {
            return null;
        }
        ja1 ja1Var = new ja1(activity, new vl5[]{new ActionBarLayout(activity, false)}, i, ma1Var);
        ja1Var.A0(false);
        gl.j3(ja1Var, false);
        gl.p3(ja1Var, -16777216, false, null);
        ja1Var.A0(false);
        ja1Var.getWindow().addFlags(512);
        ja1Var.show();
        return ja1Var;
    }

    public static PointF[] i0(Point[] pointArr, int i, int i2) {
        PointF[] pointFArr = new PointF[pointArr.length];
        for (int i3 = 0; i3 < pointArr.length; i3++) {
            Point point = pointArr[i3];
            pointFArr[i3] = new PointF(point.x / i, point.y / i2);
        }
        return pointFArr;
    }

    public final void b0() {
        TextView textView;
        if (this.fragmentView != null && CameraView.isCameraAllowed()) {
            CameraController.getInstance().initCamera(null);
            CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
            this.d = cameraView;
            cameraView.setUseMaxPreview(true);
            this.d.setOptimizeForBarcode(true);
            this.d.setDelegate(new tg0(this, (byte) 27));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, que.c(-1.0f, -1));
            if (this.Y == 0 && (textView = this.h) != null) {
                this.d.addView(textView);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        boolean z = this.E;
        a aVar = this.actionBar;
        byte b = this.Y;
        bw7 bw7Var = null;
        if (z) {
            aVar.H(-1, false);
            this.actionBar.G(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            nrb.l(aVar, 1, pqb.z6, null);
            nrb.l(this.actionBar, 3, pqb.u8, null);
            nrb.l(this.actionBar, 5, pqb.A8, null);
        } else {
            aVar.H(pqb.w0(null, pqb.z6, false), false);
            this.actionBar.G(pqb.w0(null, pqb.u8, false), false);
            this.actionBar.setTitleColor(pqb.w0(null, pqb.A8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!gl.P1() && !d0()) {
            a aVar2 = this.actionBar;
            if (aVar2.J && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                nrb.h(pqb.x8, aVar2.K0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = gl.m;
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
        ka1 ka1Var = new ka1(this, context);
        ka1Var.setOnTouchListener(new p8((byte) 21));
        this.fragmentView = ka1Var;
        if (d0()) {
            this.fragmentView.postDelayed(new fa1(this, (byte) 6), 450L);
        } else {
            b0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = pqb.d6;
            nrb.h(i, null, aVar3);
            nrb.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.H(-1, false);
            this.actionBar.G(587202559, false);
            ka1Var.setBackgroundColor(-16777216);
            ka1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(sc6.M0(2131753870, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(i76.c());
        paint2.setColor(en2.o(-1, 40));
        la1 la1Var = new la1(context, paint2);
        this.b = la1Var;
        la1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        ka1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(pqb.w0(null, pqb.D6, false));
        } else {
            nrb.X(textView, pqb.D6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        ka1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(sc6.M0(2131747189, null));
            this.c.setText(sc6.M0(2131747188, null));
            nrb.X(this.b, pqb.G6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131753873, null));
                String[] strArr = {sc6.M0(2131753878, null), sc6.M0(2131753868, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new cl((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new xac(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new qac(gl.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(gl.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(sc6.M0(2131753870, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(gl.M(10.0f), 0, gl.M(10.0f), gl.M(10.0f));
            bw7Var = null;
            this.h.setText(sc6.M0(2131753872, null));
            ka1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232648);
            this.w.setBackgroundDrawable(pqb.K(gl.M(60.0f), 587202559));
            ka1Var.addView(this.w);
            this.w.setOnClickListener(new t81(this, (byte) 2));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            bw7Var = ((LaunchActivity) parentActivity).t1;
        }
        if (bw7Var != null && this.a == null) {
            ui4 ui4Var = new ui4(bw7Var, (byte) 18);
            bw7Var.b.add(ui4Var);
            bw7Var.a();
            this.a = ui4Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    public final boolean d0() {
        byte b = this.Y;
        if (b == 1 || b == 2 || b == 3) {
            return true;
        }
        return false;
    }

    public final void f0(android.graphics.Bitmap r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na1.f0(android.graphics.Bitmap):void");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (d0()) {
            return arrayList;
        }
        arrayList.add(new prb(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G6));
        arrayList.add(new prb(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.D6));
        return arrayList;
    }

    public final vy6 j0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        vy6 vy6Var;
        RectF rectF;
        af0 af0Var;
        float f;
        float f2;
        int i4;
        vy6 vy6Var2;
        int i5;
        int i6;
        pj6 pj6Var;
        ?? r5;
        String str;
        zm3 zm3Var;
        vy6 vy6Var3 = null;
        try {
            rectF = new RectF();
            af0Var = this.X;
            f = Float.MIN_VALUE;
            f2 = Float.MAX_VALUE;
            i4 = 0;
        } catch (Throwable unused) {
            vy6Var = vy6Var3;
        }
        try {
            if (af0Var != null && af0Var.b.k()) {
                if (bitmap != null) {
                    zm3Var = new zm3((byte) 4);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    zm3Var.d = bitmap;
                    rc0 rc0Var = (rc0) zm3Var.b;
                    rc0Var.a = width;
                    rc0Var.b = height;
                    i5 = bitmap.getWidth();
                    i6 = bitmap.getHeight();
                } else {
                    zm3Var = new zm3((byte) 4);
                    ByteBuffer wrap = ByteBuffer.wrap(null);
                    int width2 = size.getWidth();
                    int height2 = size.getHeight();
                    if (wrap != null) {
                        if (wrap.capacity() >= width2 * height2) {
                            zm3Var.c = wrap;
                            rc0 rc0Var2 = (rc0) zm3Var.b;
                            rc0Var2.a = width2;
                            rc0Var2.b = height2;
                            i5 = size.getWidth();
                            i6 = size.getWidth();
                        } else {
                            throw new IllegalArgumentException("Invalid image data size.");
                        }
                    } else {
                        throw new IllegalArgumentException("Null image data supplied.");
                    }
                }
                SparseArray h = this.X.h(zm3Var);
                if (h.size() > 0) {
                    ze0 ze0Var = (ze0) h.valueAt(0);
                    String str2 = ze0Var.b;
                    Point[] pointArr = ze0Var.e;
                    r5 = i0(pointArr, i5, i6);
                    if (pointArr.length == 0) {
                        rectF = null;
                        vy6Var2 = null;
                        str = str2;
                    } else {
                        int length = pointArr.length;
                        float f3 = Float.MIN_VALUE;
                        float f4 = Float.MAX_VALUE;
                        while (i4 < length) {
                            Point point = pointArr[i4];
                            vy6 vy6Var4 = vy6Var3;
                            f2 = Math.min(f2, point.x);
                            f = Math.max(f, point.x);
                            f4 = Math.min(f4, point.y);
                            f3 = Math.max(f3, point.y);
                            i4++;
                            vy6Var3 = vy6Var4;
                        }
                        vy6Var2 = vy6Var3;
                        rectF.set(f2, f4, f, f3);
                        str = str2;
                    }
                } else {
                    vy6Var2 = null;
                    if (bitmap != null) {
                        Bitmap c0 = c0(bitmap);
                        bitmap.recycle();
                        zm3 zm3Var2 = new zm3((byte) 4);
                        int width3 = c0.getWidth();
                        int height3 = c0.getHeight();
                        zm3Var2.d = c0;
                        rc0 rc0Var3 = (rc0) zm3Var2.b;
                        rc0Var3.a = width3;
                        rc0Var3.b = height3;
                        i5 = c0.getWidth();
                        i6 = c0.getHeight();
                        SparseArray h2 = this.X.h(zm3Var2);
                        if (h2.size() > 0) {
                            ze0 ze0Var2 = (ze0) h2.valueAt(0);
                            String str3 = ze0Var2.b;
                            Point[] pointArr2 = ze0Var2.e;
                            r5 = i0(pointArr2, i5, i6);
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
                            Bitmap e0 = e0(c0);
                            c0.recycle();
                            zm3 zm3Var3 = new zm3((byte) 4);
                            int width4 = e0.getWidth();
                            int height4 = e0.getHeight();
                            zm3Var3.d = e0;
                            rc0 rc0Var4 = (rc0) zm3Var3.b;
                            rc0Var4.a = width4;
                            rc0Var4.b = height4;
                            int width5 = c0.getWidth();
                            int height5 = c0.getHeight();
                            SparseArray h3 = this.X.h(zm3Var3);
                            if (h3.size() > 0) {
                                ze0 ze0Var3 = (ze0) h3.valueAt(0);
                                String str4 = ze0Var3.b;
                                Point[] pointArr3 = ze0Var3.e;
                                r5 = i0(pointArr3, width5, height5);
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
                    vy6 vy6Var5 = vy6Var2;
                    r5 = vy6Var5;
                    str = vy6Var5;
                }
            } else {
                vy6Var2 = null;
                if (this.W != null) {
                    if (bitmap != null) {
                        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                        pj6Var = new f49(bitmap.getWidth(), bitmap.getHeight(), iArr);
                        int width6 = bitmap.getWidth();
                        i6 = bitmap.getHeight();
                        i5 = width6;
                    } else {
                        gh8 gh8Var = new gh8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                        i5 = size.getWidth();
                        i6 = size.getHeight();
                        pj6Var = gh8Var;
                    }
                    zm3 U = this.W.U(new th2(new vy6(pj6Var), (byte) 9));
                    ug9[] ug9VarArr = (ug9[]) U.b;
                    String str5 = (String) U.c;
                    if (ug9VarArr.length == 0) {
                        r5 = null;
                        rectF = null;
                    } else {
                        float f9 = Float.MIN_VALUE;
                        float f10 = Float.MAX_VALUE;
                        for (ug9 ug9Var : ug9VarArr) {
                            float f11 = ug9Var.a;
                            float f12 = ug9Var.b;
                            f2 = Math.min(f2, f11);
                            f = Math.max(f, ug9Var.a);
                            f10 = Math.min(f10, f12);
                            f9 = Math.max(f9, f12);
                        }
                        rectF.set(f2, f10, f, f9);
                        if (ug9VarArr.length == 4) {
                            r5 = new PointF[4];
                            for (int i7 = 0; i7 < 4; i7++) {
                                ug9 ug9Var2 = ug9VarArr[i7];
                                r5[i7] = new PointF(ug9Var2.a / i5, ug9Var2.b / i6);
                            }
                        } else {
                            r5 = null;
                        }
                    }
                    str = str5;
                } else {
                    i5 = 1;
                    i6 = 1;
                    vy6 vy6Var52 = vy6Var2;
                    r5 = vy6Var52;
                    str = vy6Var52;
                }
            }
            if (TextUtils.isEmpty(str)) {
                gl.d3(new fa1(this, (byte) 8));
                return vy6Var2;
            } else if (this.Y == 2 && !str.startsWith("tg://login?token=")) {
                gl.d3(new fa1(this, (byte) 8));
                return vy6Var2;
            } else {
                vy6 vy6Var6 = new vy6((byte) 13);
                if (rectF != null) {
                    float M = gl.M(25.0f);
                    float M2 = gl.M(15.0f);
                    rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                    float f13 = i5;
                    float f14 = i6;
                    rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                }
                vy6Var6.d = r5;
                vy6Var6.c = rectF;
                vy6Var6.b = str;
                return vy6Var6;
            }
        } catch (Throwable unused2) {
            gl.d3(new fa1(this, (byte) 8));
            return vy6Var;
        }
    }

    public final void k0() {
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
                Point c1 = gl.c1();
                vy6 j0 = j0(null, 0, 0, 0, ho5.G(null, intent.getData(), c1.x, c1.y, true));
                if (j0 != null) {
                    ma1 ma1Var = this.O;
                    if (ma1Var != null) {
                        ma1Var.q((String) j0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                yc4.g(th, true);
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
        ui4 ui4Var = this.a;
        if (ui4Var != null) {
            bw7 bw7Var = (bw7) ui4Var.b;
            if (bw7Var.b.remove(ui4Var)) {
                bw7Var.a();
            }
            this.a = null;
        }
        af0 af0Var = this.X;
        if (af0Var != null) {
            af0Var.d();
        }
    }
}
