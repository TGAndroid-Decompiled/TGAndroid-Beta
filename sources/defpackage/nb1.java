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
public class nb1 extends e {
    public boolean H;
    public ata I;
    public float J;
    public final PointF[] K;
    public final PointF[] L;
    public final PointF[] M;
    public final PointF[] N;
    public final RectF O;
    public final RectF P;
    public long Q;
    public mb1 R;
    public boolean S;
    public long T;
    public int U;
    public int V;
    public String W;
    public final byte X;
    public boolean Y;
    public fx6 Z;
    public fx6 a;
    public tg0 a0;
    public lb1 b;
    public final byte b0;
    public TextView c;
    public ValueAnimator c0;
    public CameraView d;
    public float d0;
    public final HandlerThread e;
    public float e0;
    public Handler f;
    public ata f0;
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

    public nb1(int i) {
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
        if (m0()) {
            Utilities.e.b(new fb1(this, (byte) 7));
        }
        int o = oia.o();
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

    public static jb1 q0(Activity activity, int i, mb1 mb1Var) {
        if (activity == null) {
            return null;
        }
        jb1 jb1Var = new jb1(activity, new fo5[]{new ActionBarLayout(activity, false)}, i, mb1Var);
        jb1Var.v0(false);
        pm.n3(jb1Var, false);
        pm.t3(jb1Var, -16777216, false, null);
        jb1Var.v0(false);
        jb1Var.getWindow().addFlags(512);
        jb1Var.show();
        return jb1Var;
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
        h08 h08Var;
        h08 h08Var2;
        this.actionBar.setBackButtonImage(2131231249);
        boolean z = this.H;
        a aVar = this.actionBar;
        byte b = this.b0;
        if (z) {
            aVar.L(-1, false);
            this.actionBar.K(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            bwe.l(aVar, 1, ave.t6, null);
            bwe.l(this.actionBar, 3, ave.o8, null);
            bwe.l(this.actionBar, 5, ave.u8, null);
        } else {
            aVar.L(ave.v0(null, ave.t6, false), false);
            this.actionBar.K(ave.v0(null, ave.o8, false), false);
            this.actionBar.setTitleColor(ave.v0(null, ave.u8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!pm.S1() && !m0()) {
            a aVar2 = this.actionBar;
            if (aVar2.M && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                bwe.h(ave.r8, aVar2.N0, view);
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
        kb1 kb1Var = new kb1(this, context);
        kb1Var.setOnTouchListener(new s8((byte) 20));
        this.fragmentView = kb1Var;
        if (m0()) {
            this.fragmentView.postDelayed(new fb1(this, (byte) 6), 450L);
        } else {
            k0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = ave.X5;
            bwe.h(i, null, aVar3);
            bwe.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.L(-1, false);
            this.actionBar.K(587202559, false);
            kb1Var.setBackgroundColor(-16777216);
            kb1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(rf6.M0(2131753839, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(q96.c());
        paint2.setColor(en2.p(-1, 40));
        lb1 lb1Var = new lb1(context, paint2);
        this.b = lb1Var;
        lb1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        kb1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(ave.v0(null, ave.x6, false));
        } else {
            bwe.X(textView, ave.x6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        kb1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(rf6.M0(2131747002, null));
            this.c.setText(rf6.M0(2131747001, null));
            bwe.X(this.b, ave.A6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
            h08Var = null;
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131753842, null));
                String[] strArr = {rf6.M0(2131753847, null), rf6.M0(2131753837, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new lm((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new eff(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new xef(pm.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(pm.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(rf6.M0(2131753839, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(pm.M(10.0f), 0, pm.M(10.0f), pm.M(10.0f));
            h08Var = null;
            this.h.setText(rf6.M0(2131753841, null));
            kb1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232660);
            this.w.setBackgroundDrawable(ave.I(pm.M(60.0f), 587202559));
            kb1Var.addView(this.w);
            this.w.setOnClickListener(new d81(this, (byte) 4));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            h08Var2 = ((LaunchActivity) parentActivity).z1;
        } else {
            h08Var2 = h08Var;
        }
        if (h08Var2 != null && this.a == null) {
            fx6 fx6Var = new fx6(h08Var2, (byte) 5);
            h08Var2.b.add(fx6Var);
            h08Var2.a();
            this.a = fx6Var;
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
        arrayList.add(new dwe(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
        arrayList.add(new dwe(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x6));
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
            this.d.setDelegate(new uf0(this, (byte) 29));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, g2i.c(-1.0f, -1));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb1.o0(android.graphics.Bitmap):void");
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 11 && intent != null && intent.getData() != null) {
            try {
                Point f1 = pm.f1();
                f17 s0 = s0(null, 0, 0, 0, sq5.H(null, intent.getData(), f1.x, f1.y, true));
                if (s0 != null) {
                    mb1 mb1Var = this.R;
                    if (mb1Var != null) {
                        mb1Var.C((String) s0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                qe4.g(th, true);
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
        fx6 fx6Var = this.a;
        if (fx6Var != null) {
            h08 h08Var = (h08) fx6Var.b;
            if (h08Var.b.remove(fx6Var)) {
                h08Var.a();
            }
            this.a = null;
        }
        tg0 tg0Var = this.a0;
        if (tg0Var != null) {
            tg0Var.d();
        }
    }

    public final f17 s0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        RectF rectF;
        tg0 tg0Var;
        float f;
        float f2;
        int i4;
        f17 f17Var;
        int i5;
        int i6;
        mm6 mm6Var;
        ?? r5;
        String str;
        oh2 oh2Var;
        f17 f17Var2 = null;
        try {
            rectF = new RectF();
            tg0Var = this.a0;
            f = Float.MIN_VALUE;
            f2 = Float.MAX_VALUE;
            i4 = 0;
        } catch (Throwable unused) {
        }
        try {
            if (tg0Var != null && tg0Var.b.k()) {
                if (bitmap != null) {
                    oh2Var = new oh2((byte) 15);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    oh2Var.d = bitmap;
                    le0 le0Var = (le0) oh2Var.b;
                    le0Var.a = width;
                    le0Var.b = height;
                    i5 = bitmap.getWidth();
                    i6 = bitmap.getHeight();
                } else {
                    oh2Var = new oh2((byte) 15);
                    ByteBuffer wrap = ByteBuffer.wrap(null);
                    int width2 = size.getWidth();
                    int height2 = size.getHeight();
                    if (wrap != null) {
                        if (wrap.capacity() >= width2 * height2) {
                            oh2Var.c = wrap;
                            le0 le0Var2 = (le0) oh2Var.b;
                            le0Var2.a = width2;
                            le0Var2.b = height2;
                            i5 = size.getWidth();
                            i6 = size.getWidth();
                        } else {
                            throw new IllegalArgumentException("Invalid image data size.");
                        }
                    } else {
                        throw new IllegalArgumentException("Null image data supplied.");
                    }
                }
                SparseArray h = this.a0.h(oh2Var);
                if (h.size() > 0) {
                    sg0 sg0Var = (sg0) h.valueAt(0);
                    String str2 = sg0Var.b;
                    Point[] pointArr = sg0Var.e;
                    r5 = r0(pointArr, i5, i6);
                    if (pointArr.length == 0) {
                        rectF = null;
                        f17Var = null;
                        str = str2;
                    } else {
                        int length = pointArr.length;
                        float f3 = Float.MIN_VALUE;
                        float f4 = Float.MAX_VALUE;
                        while (true) {
                            f17Var = f17Var2;
                            if (i4 >= length) {
                                break;
                            }
                            Point point = pointArr[i4];
                            f2 = Math.min(f2, point.x);
                            f = Math.max(f, point.x);
                            f4 = Math.min(f4, point.y);
                            f3 = Math.max(f3, point.y);
                            i4++;
                            f17Var2 = f17Var;
                        }
                        rectF.set(f2, f4, f, f3);
                        str = str2;
                    }
                } else {
                    f17Var = null;
                    if (bitmap != null) {
                        Bitmap l0 = l0(bitmap);
                        bitmap.recycle();
                        oh2 oh2Var2 = new oh2((byte) 15);
                        int width3 = l0.getWidth();
                        int height3 = l0.getHeight();
                        oh2Var2.d = l0;
                        le0 le0Var3 = (le0) oh2Var2.b;
                        le0Var3.a = width3;
                        le0Var3.b = height3;
                        i5 = l0.getWidth();
                        i6 = l0.getHeight();
                        SparseArray h2 = this.a0.h(oh2Var2);
                        if (h2.size() > 0) {
                            sg0 sg0Var2 = (sg0) h2.valueAt(0);
                            String str3 = sg0Var2.b;
                            Point[] pointArr2 = sg0Var2.e;
                            r5 = r0(pointArr2, i5, i6);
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
                            Bitmap n0 = n0(l0);
                            l0.recycle();
                            oh2 oh2Var3 = new oh2((byte) 15);
                            int width4 = n0.getWidth();
                            int height4 = n0.getHeight();
                            oh2Var3.d = n0;
                            le0 le0Var4 = (le0) oh2Var3.b;
                            le0Var4.a = width4;
                            le0Var4.b = height4;
                            int width5 = l0.getWidth();
                            int height5 = l0.getHeight();
                            SparseArray h3 = this.a0.h(oh2Var3);
                            if (h3.size() > 0) {
                                sg0 sg0Var3 = (sg0) h3.valueAt(0);
                                String str4 = sg0Var3.b;
                                Point[] pointArr3 = sg0Var3.e;
                                r5 = r0(pointArr3, width5, height5);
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
                    f17 f17Var3 = f17Var;
                    r5 = f17Var3;
                    str = f17Var3;
                }
            } else {
                f17Var = null;
                if (this.Z != null) {
                    if (bitmap != null) {
                        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                        mm6Var = new w69(bitmap.getWidth(), bitmap.getHeight(), iArr);
                        int width6 = bitmap.getWidth();
                        i6 = bitmap.getHeight();
                        i5 = width6;
                    } else {
                        nk8 nk8Var = new nk8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                        i5 = size.getWidth();
                        mm6Var = nk8Var;
                        i6 = size.getHeight();
                    }
                    c27 k1 = this.Z.k1(new e17(new f17(mm6Var)));
                    si9[] si9VarArr = (si9[]) k1.c;
                    String str5 = (String) k1.b;
                    if (si9VarArr.length == 0) {
                        r5 = null;
                        rectF = null;
                    } else {
                        float f9 = Float.MIN_VALUE;
                        float f10 = Float.MAX_VALUE;
                        for (si9 si9Var : si9VarArr) {
                            float f11 = si9Var.a;
                            float f12 = si9Var.b;
                            f2 = Math.min(f2, f11);
                            f = Math.max(f, si9Var.a);
                            f10 = Math.min(f10, f12);
                            f9 = Math.max(f9, f12);
                        }
                        rectF.set(f2, f10, f, f9);
                        if (si9VarArr.length == 4) {
                            r5 = new PointF[4];
                            for (int i7 = 0; i7 < 4; i7++) {
                                si9 si9Var2 = si9VarArr[i7];
                                r5[i7] = new PointF(si9Var2.a / i5, si9Var2.b / i6);
                            }
                        } else {
                            r5 = null;
                        }
                    }
                    str = str5;
                } else {
                    i5 = 1;
                    i6 = 1;
                    f17 f17Var32 = f17Var;
                    r5 = f17Var32;
                    str = f17Var32;
                }
            }
            if (TextUtils.isEmpty(str)) {
                pm.h3(new fb1(this, (byte) 8));
                return f17Var;
            } else if (this.b0 == 2 && !str.startsWith("tg://login?token=")) {
                pm.h3(new fb1(this, (byte) 8));
                return f17Var;
            } else {
                f17 f17Var4 = new f17((byte) 15);
                if (rectF != null) {
                    float M = pm.M(25.0f);
                    float M2 = pm.M(15.0f);
                    rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                    float f13 = i5;
                    float f14 = i6;
                    rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                }
                f17Var4.d = r5;
                f17Var4.c = rectF;
                f17Var4.b = str;
                return f17Var4;
            }
        } catch (Throwable unused2) {
            pm.h3(new fb1(this, (byte) 8));
            return null;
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
