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
    public pta F;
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
    public h44 W;
    public af0 X;
    public final byte Y;
    public ValueAnimator Z;
    public yj3 a;
    public float a0;
    public la1 b;
    public float b0;
    public TextView c;
    public pta c0;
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
        if (e0()) {
            Utilities.e.c(new fa1(this, (byte) 7));
        }
        int o = qia.o();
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

    public static Bitmap d0(Bitmap bitmap) {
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

    public static Bitmap f0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void h0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static ja1 i0(Activity activity, int i, ma1 ma1Var) {
        if (activity == null) {
            return null;
        }
        ja1 ja1Var = new ja1(activity, new zm5[]{new ActionBarLayout(activity, false)}, i, ma1Var);
        ja1Var.A0(false);
        hl.j3(ja1Var, false);
        hl.p3(ja1Var, -16777216, false, null);
        ja1Var.A0(false);
        ja1Var.getWindow().addFlags(512);
        ja1Var.show();
        return ja1Var;
    }

    public static PointF[] j0(Point[] pointArr, int i, int i2) {
        PointF[] pointFArr = new PointF[pointArr.length];
        for (int i3 = 0; i3 < pointArr.length; i3++) {
            Point point = pointArr[i3];
            pointFArr[i3] = new PointF(point.x / i, point.y / i2);
        }
        return pointFArr;
    }

    public final void c0() {
        TextView textView;
        if (this.fragmentView != null && CameraView.isCameraAllowed()) {
            CameraController.getInstance().initCamera(null);
            CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
            this.d = cameraView;
            cameraView.setUseMaxPreview(true);
            this.d.setOptimizeForBarcode(true);
            this.d.setDelegate(new tg0(this, (byte) 26));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, rwe.c(-1.0f, -1));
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
        ix7 ix7Var = null;
        if (z) {
            aVar.H(-1, false);
            this.actionBar.G(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            vsb.l(aVar, 1, xrb.z6, null);
            vsb.l(this.actionBar, 3, xrb.u8, null);
            vsb.l(this.actionBar, 5, xrb.A8, null);
        } else {
            aVar.H(xrb.w0(null, xrb.z6, false), false);
            this.actionBar.G(xrb.w0(null, xrb.u8, false), false);
            this.actionBar.setTitleColor(xrb.w0(null, xrb.A8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!hl.P1() && !e0()) {
            a aVar2 = this.actionBar;
            if (aVar2.J && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                vsb.h(xrb.x8, aVar2.K0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = hl.m;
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
        if (e0()) {
            this.fragmentView.postDelayed(new fa1(this, (byte) 6), 450L);
        } else {
            c0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = xrb.d6;
            vsb.h(i, null, aVar3);
            vsb.h(i, null, this.fragmentView);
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
            this.actionBar.setTitle(xd6.M0(2131753870, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(l86.c());
        paint2.setColor(fn2.o(-1, 40));
        la1 la1Var = new la1(context, paint2);
        this.b = la1Var;
        la1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        ka1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(xrb.w0(null, xrb.D6, false));
        } else {
            vsb.X(textView, xrb.D6, null);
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
            this.b.setText(xd6.M0(2131747189, null));
            this.c.setText(xd6.M0(2131747188, null));
            vsb.X(this.b, xrb.G6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131753873, null));
                String[] strArr = {xd6.M0(2131753878, null), xd6.M0(2131753868, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new dl((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new ecc(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new xbc(hl.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(hl.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(xd6.M0(2131753870, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(hl.M(10.0f), 0, hl.M(10.0f), hl.M(10.0f));
            ix7Var = null;
            this.h.setText(xd6.M0(2131753872, null));
            ka1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232648);
            this.w.setBackgroundDrawable(xrb.K(hl.M(60.0f), 587202559));
            ka1Var.addView(this.w);
            this.w.setOnClickListener(new t81(this, (byte) 2));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            ix7Var = ((LaunchActivity) parentActivity).t1;
        }
        if (ix7Var != null && this.a == null) {
            yj3 yj3Var = new yj3(ix7Var, (byte) 24);
            ix7Var.b.add(yj3Var);
            ix7Var.a();
            this.a = yj3Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    public final boolean e0() {
        byte b = this.Y;
        if (b == 1 || b == 2 || b == 3) {
            return true;
        }
        return false;
    }

    public final void g0(android.graphics.Bitmap r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na1.g0(android.graphics.Bitmap):void");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (e0()) {
            return arrayList;
        }
        arrayList.add(new xsb(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G6));
        arrayList.add(new xsb(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.D6));
        return arrayList;
    }

    public final wz6 k0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        wz6 wz6Var;
        RectF rectF;
        af0 af0Var;
        float f;
        float f2;
        int i4;
        wz6 wz6Var2;
        int i5;
        int i6;
        tk6 tk6Var;
        ?? r5;
        String str;
        cn3 cn3Var;
        wz6 wz6Var3 = null;
        try {
            rectF = new RectF();
            af0Var = this.X;
            f = Float.MIN_VALUE;
            f2 = Float.MAX_VALUE;
            i4 = 0;
        } catch (Throwable unused) {
            wz6Var = wz6Var3;
        }
        try {
            if (af0Var != null && af0Var.b.k()) {
                if (bitmap != null) {
                    cn3Var = new cn3((byte) 4);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    cn3Var.d = bitmap;
                    rc0 rc0Var = (rc0) cn3Var.b;
                    rc0Var.a = width;
                    rc0Var.b = height;
                    i5 = bitmap.getWidth();
                    i6 = bitmap.getHeight();
                } else {
                    cn3Var = new cn3((byte) 4);
                    ByteBuffer wrap = ByteBuffer.wrap(null);
                    int width2 = size.getWidth();
                    int height2 = size.getHeight();
                    if (wrap != null) {
                        if (wrap.capacity() >= width2 * height2) {
                            cn3Var.c = wrap;
                            rc0 rc0Var2 = (rc0) cn3Var.b;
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
                SparseArray h = this.X.h(cn3Var);
                if (h.size() > 0) {
                    ze0 ze0Var = (ze0) h.valueAt(0);
                    String str2 = ze0Var.b;
                    Point[] pointArr = ze0Var.e;
                    r5 = j0(pointArr, i5, i6);
                    if (pointArr.length == 0) {
                        rectF = null;
                        wz6Var2 = null;
                        str = str2;
                    } else {
                        int length = pointArr.length;
                        float f3 = Float.MIN_VALUE;
                        float f4 = Float.MAX_VALUE;
                        while (i4 < length) {
                            Point point = pointArr[i4];
                            wz6 wz6Var4 = wz6Var3;
                            f2 = Math.min(f2, point.x);
                            f = Math.max(f, point.x);
                            f4 = Math.min(f4, point.y);
                            f3 = Math.max(f3, point.y);
                            i4++;
                            wz6Var3 = wz6Var4;
                        }
                        wz6Var2 = wz6Var3;
                        rectF.set(f2, f4, f, f3);
                        str = str2;
                    }
                } else {
                    wz6Var2 = null;
                    if (bitmap != null) {
                        Bitmap d0 = d0(bitmap);
                        bitmap.recycle();
                        cn3 cn3Var2 = new cn3((byte) 4);
                        int width3 = d0.getWidth();
                        int height3 = d0.getHeight();
                        cn3Var2.d = d0;
                        rc0 rc0Var3 = (rc0) cn3Var2.b;
                        rc0Var3.a = width3;
                        rc0Var3.b = height3;
                        i5 = d0.getWidth();
                        i6 = d0.getHeight();
                        SparseArray h2 = this.X.h(cn3Var2);
                        if (h2.size() > 0) {
                            ze0 ze0Var2 = (ze0) h2.valueAt(0);
                            String str3 = ze0Var2.b;
                            Point[] pointArr2 = ze0Var2.e;
                            r5 = j0(pointArr2, i5, i6);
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
                            Bitmap f0 = f0(d0);
                            d0.recycle();
                            cn3 cn3Var3 = new cn3((byte) 4);
                            int width4 = f0.getWidth();
                            int height4 = f0.getHeight();
                            cn3Var3.d = f0;
                            rc0 rc0Var4 = (rc0) cn3Var3.b;
                            rc0Var4.a = width4;
                            rc0Var4.b = height4;
                            int width5 = d0.getWidth();
                            int height5 = d0.getHeight();
                            SparseArray h3 = this.X.h(cn3Var3);
                            if (h3.size() > 0) {
                                ze0 ze0Var3 = (ze0) h3.valueAt(0);
                                String str4 = ze0Var3.b;
                                Point[] pointArr3 = ze0Var3.e;
                                r5 = j0(pointArr3, width5, height5);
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
                    wz6 wz6Var5 = wz6Var2;
                    r5 = wz6Var5;
                    str = wz6Var5;
                }
            } else {
                wz6Var2 = null;
                if (this.W != null) {
                    if (bitmap != null) {
                        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                        tk6Var = new l59(bitmap.getWidth(), bitmap.getHeight(), iArr);
                        int width6 = bitmap.getWidth();
                        i6 = bitmap.getHeight();
                        i5 = width6;
                    } else {
                        oi8 oi8Var = new oi8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                        i5 = size.getWidth();
                        i6 = size.getHeight();
                        tk6Var = oi8Var;
                    }
                    cn3 L = this.W.L(new uh2(new wz6(tk6Var), (byte) 9));
                    bi9[] bi9VarArr = (bi9[]) L.b;
                    String str5 = (String) L.c;
                    if (bi9VarArr.length == 0) {
                        r5 = null;
                        rectF = null;
                    } else {
                        float f9 = Float.MIN_VALUE;
                        float f10 = Float.MAX_VALUE;
                        for (bi9 bi9Var : bi9VarArr) {
                            float f11 = bi9Var.a;
                            float f12 = bi9Var.b;
                            f2 = Math.min(f2, f11);
                            f = Math.max(f, bi9Var.a);
                            f10 = Math.min(f10, f12);
                            f9 = Math.max(f9, f12);
                        }
                        rectF.set(f2, f10, f, f9);
                        if (bi9VarArr.length == 4) {
                            r5 = new PointF[4];
                            for (int i7 = 0; i7 < 4; i7++) {
                                bi9 bi9Var2 = bi9VarArr[i7];
                                r5[i7] = new PointF(bi9Var2.a / i5, bi9Var2.b / i6);
                            }
                        } else {
                            r5 = null;
                        }
                    }
                    str = str5;
                } else {
                    i5 = 1;
                    i6 = 1;
                    wz6 wz6Var52 = wz6Var2;
                    r5 = wz6Var52;
                    str = wz6Var52;
                }
            }
            if (TextUtils.isEmpty(str)) {
                hl.d3(new fa1(this, (byte) 8));
                return wz6Var2;
            } else if (this.Y == 2 && !str.startsWith("tg://login?token=")) {
                hl.d3(new fa1(this, (byte) 8));
                return wz6Var2;
            } else {
                wz6 wz6Var6 = new wz6((byte) 13);
                if (rectF != null) {
                    float M = hl.M(25.0f);
                    float M2 = hl.M(15.0f);
                    rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                    float f13 = i5;
                    float f14 = i6;
                    rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                }
                wz6Var6.d = r5;
                wz6Var6.c = rectF;
                wz6Var6.b = str;
                return wz6Var6;
            }
        } catch (Throwable unused2) {
            hl.d3(new fa1(this, (byte) 8));
            return wz6Var;
        }
    }

    public final void l0() {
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
                Point c1 = hl.c1();
                wz6 k0 = k0(null, 0, 0, 0, lp5.G(null, intent.getData(), c1.x, c1.y, true));
                if (k0 != null) {
                    ma1 ma1Var = this.O;
                    if (ma1Var != null) {
                        ma1Var.s((String) k0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                ed4.g(th, true);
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
        yj3 yj3Var = this.a;
        if (yj3Var != null) {
            ix7 ix7Var = (ix7) yj3Var.b;
            if (ix7Var.b.remove(yj3Var)) {
                ix7Var.a();
            }
            this.a = null;
        }
        af0 af0Var = this.X;
        if (af0Var != null) {
            af0Var.d();
        }
    }
}
