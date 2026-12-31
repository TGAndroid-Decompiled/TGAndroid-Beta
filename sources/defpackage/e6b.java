package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e6b extends FrameLayout implements ss7 {
    public volatile boolean H;
    public b6b I;
    public float J;
    public boolean K;
    public b6b[] L;
    public volatile Bitmap M;
    public int N;
    public Bitmap O;
    public boolean P;
    public final TextView Q;
    public ValueAnimator R;
    public float S;
    public float T;
    public float U;
    public float V;
    public jue W;
    public int a;
    public int a0;
    public final un b;
    public int b0;
    public final un c;
    public boolean c0;
    public final Paint d;
    public c6b d0;
    public final Paint e;
    public final wue e0;
    public final Paint f;
    public n5b f0;
    public String g0;
    public final Paint h;
    public es3 h0;
    public final Matrix i0;
    public float j0;
    public float k0;
    public final j38 l0;
    public boolean m0;
    public final PathMeasure n;
    public final Matrix n0;
    private Path o0;
    private Path p0;
    public final RectF q0;
    private final Path r;
    public float r0;
    private final Path s;
    public float s0;
    public final ArrayList t0;
    public final Rect u0;
    private final Path w;
    private final Path x;
    public volatile boolean y;

    public e6b(ContextThemeWrapper contextThemeWrapper, wue wueVar) {
        super(contextThemeWrapper);
        this.a = -1;
        t43 t43Var = t43.h;
        this.b = new un(0.0f, (View) null, 0L, 420L, t43Var);
        this.c = new un(0.0f, (View) null, 0L, 420L, t43Var);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        Paint paint4 = new Paint(1);
        this.h = paint4;
        this.n = new PathMeasure();
        this.r = new Path();
        this.s = new Path();
        this.w = new Path();
        this.x = new Path();
        this.J = 2.0f;
        this.i0 = new Matrix();
        this.n0 = new Matrix();
        this.q0 = new RectF();
        this.t0 = new ArrayList();
        this.u0 = new Rect();
        this.e0 = wueVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(pm.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{pm.M(5.0f), pm.M(10.0f)}, 0.5f));
        paint.setShadowLayer(pm.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(140);
        TextView textView = new TextView(contextThemeWrapper);
        this.Q = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, g2i.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(pm.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(pm.M(20.0f)));
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(pm.M(4.0f), blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(pm.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(pm.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(pm.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        j38 j38Var = new j38(contextThemeWrapper);
        this.l0 = j38Var;
        j38Var.setAlpha(0.0f);
        j38Var.setTranslationX(-pm.M(18.0f));
        j38Var.b(0.33f, 10.0f);
        j38Var.setBrushWeight(this.J);
        j38Var.setValueOverride(new je8(this, (byte) 22));
        j38Var.setTranslationX(-pm.M(18.0f));
        j38Var.setAlpha(0.0f);
        addView(j38Var, g2i.c(-1.0f, -1));
    }

    public static void d(b6b b6bVar, int i, int i2) {
        float f;
        boolean z;
        Bitmap bitmap;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        float f2;
        boolean z7;
        boolean z8;
        boolean z9;
        int width = b6bVar.e().getWidth();
        int height = b6bVar.e().getHeight();
        float max = Math.max(width, height);
        if (oia.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((b6bVar.c / 90) % 2 != 0) {
            width = b6bVar.e().getHeight();
            height = b6bVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (b6bVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(b6bVar.c, b6bVar.e().getWidth() / 2.0f, b6bVar.d.getHeight() / 2.0f);
            if ((b6bVar.c / 90) % 2 != 0) {
                float height2 = (b6bVar.e().getHeight() - b6bVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(b6bVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(b6bVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        a6b a6bVar = null;
        a6b a6bVar2 = null;
        int i3 = 0;
        while (true) {
            boolean z10 = true;
            if (i3 >= height3) {
                break;
            }
            int width2 = i3 / createBitmap.getWidth();
            float f9 = f6;
            int width3 = i3 - (createBitmap.getWidth() * width2);
            int i4 = iArr[i3];
            if (i4 != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (i4 == 0) {
                int i5 = i3 - 1;
                if (i5 >= 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                f2 = f4;
                int i6 = i3 + 1;
                if (i6 < height3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z8 && iArr[i5] != 0) {
                    a6bVar2 = new a6b(min, width3, width2);
                }
                if (a6bVar == null && z9 && iArr[i6] != 0) {
                    a6bVar = new a6b(min, width3, width2);
                }
            } else {
                f2 = f4;
            }
            if (width3 == createBitmap.getWidth() - 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (width3 != 0) {
                z10 = false;
            }
            if (z7) {
                if (z6) {
                    a6bVar2 = new a6b(min, width3, width2);
                }
                if (a6bVar != null) {
                    arrayList.add(a6bVar);
                }
                if (a6bVar2 != null) {
                    arrayList2.add(a6bVar2);
                }
                a6bVar = null;
                a6bVar2 = null;
            }
            if (z10 && z6) {
                a6bVar = new a6b(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        a6b a6bVar3 = null;
        a6b a6bVar4 = null;
        int i7 = 0;
        while (i7 < height3) {
            int height4 = i7 / createBitmap.getHeight();
            float f12 = f5;
            int height5 = i7 - (createBitmap.getHeight() * height4);
            if (iArr[(createBitmap.getWidth() * height5) + height4] != 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int width4 = (createBitmap.getWidth() * (height5 - 1)) + height4;
                bitmap = createBitmap;
                int width5 = (createBitmap.getWidth() * (height5 + 1)) + height4;
                if (width4 >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (width5 < height3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z4 && iArr[width4] != 0) {
                    a6bVar4 = new a6b(min, height4, height5);
                }
                if (a6bVar3 == null && z5 && iArr[width5] != 0) {
                    a6bVar3 = new a6b(min, height4, height5);
                }
            } else {
                bitmap = createBitmap;
            }
            if (height5 == bitmap.getHeight() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (height5 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2) {
                if (z) {
                    a6bVar4 = new a6b(min, height4, height5);
                }
                if (a6bVar3 != null) {
                    arrayList3.add(a6bVar3);
                }
                if (a6bVar4 != null) {
                    arrayList4.add(a6bVar4);
                }
                a6bVar3 = null;
                a6bVar4 = null;
            }
            if (z3 && z) {
                a6bVar3 = new a6b(min, height4, height5);
            }
            i7++;
            f5 = f12;
            createBitmap = bitmap;
        }
        float f13 = f5;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Collections.reverse(arrayList2);
        Collections.reverse(arrayList3);
        linkedHashSet2.addAll(arrayList);
        linkedHashSet2.addAll(arrayList2);
        linkedHashSet.addAll(arrayList4);
        linkedHashSet.addAll(arrayList3);
        List k = k(new ArrayList(linkedHashSet));
        List k2 = k(new ArrayList(linkedHashSet2));
        Path path = new Path();
        int i8 = 0;
        while (true) {
            ArrayList arrayList5 = (ArrayList) k2;
            if (i8 >= arrayList5.size()) {
                break;
            }
            a6b a6bVar5 = (a6b) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) a6bVar5).x, ((Point) a6bVar5).y);
            } else {
                path.lineTo(((Point) a6bVar5).x, ((Point) a6bVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                a6b a6bVar6 = (a6b) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) a6bVar6).x, ((Point) a6bVar6).y);
                } else {
                    path2.lineTo(((Point) a6bVar6).x, ((Point) a6bVar6).y);
                }
                i9 += 2;
            } else {
                b6b.a(b6bVar).reset();
                b6b.a(b6bVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                b6bVar.j = f10 * min2;
                b6bVar.k = f13 * min2;
                b6b.a(b6bVar).offset((-b6bVar.j) / f11, (-b6bVar.k) / f11);
                b6bVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((a6b) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            a6b a6bVar = (a6b) arrayList.get(i - 1);
            a6b a6bVar2 = (a6b) arrayList.get(i);
            i++;
            a6b a6bVar3 = (a6b) arrayList.get(i);
            int i2 = ((Point) a6bVar2).x;
            int i3 = ((Point) a6bVar).x;
            int i4 = ((Point) a6bVar3).y;
            int i5 = ((Point) a6bVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) a6bVar3).x - i3) * (((Point) a6bVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(a6bVar2);
            }
        }
        arrayList2.add((a6b) c50.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final c6b c6bVar = this.d0;
        if (c6bVar != null) {
            final int i = zhf.w0;
            c6bVar.o = true;
            if (c6bVar.m != null) {
                i();
                c6bVar.m.a(c6bVar.b, c6bVar.e.document);
                pm.i3(new doa((byte) 7), 250L);
            } else if (c6bVar.k != null) {
                ?? tLMethod = new TLMethod();
                tLMethod.sticker = cw6.d0(c6bVar.k, c6bVar.c).document;
                tLMethod.new_sticker = c6bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate(this) {
                    public final e6b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                        switch (r4) {
                            case 0:
                                final e6b e6bVar = this.b;
                                final int i2 = i;
                                final c6b c6bVar2 = c6bVar;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        jxb jxbVar2 = jxbVar;
                                        final c6b c6bVar3 = c6bVar2;
                                        int i3 = i2;
                                        final e6b e6bVar2 = e6bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof dpd) {
                                                    dpd dpdVar = (dpd) tLObject2;
                                                    cw6.e0(i3).N1(dpdVar, true);
                                                    if (!cw6.e0(i3).E0(dpdVar.set.id, true)) {
                                                        cw6.e0(i3).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    es3 es3Var = e6bVar2.h0;
                                                    if (es3Var != null) {
                                                        es3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar4 = c6bVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            e6b e6bVar3 = e6bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar4.f.document;
                                                                    String str = c6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject3, document, str, bool);
                                                                    e6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar4.f.document;
                                                                    String str2 = c6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject3, document2, str2, bool2);
                                                                    e6bVar3.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject3, c6bVar4.f.document, c6bVar4.l, Boolean.TRUE);
                                                                    e6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar2.n(jxbVar2);
                                                    e6bVar2.i();
                                                }
                                                mw1 mw1Var = c6bVar3.n;
                                                if (mw1Var != null) {
                                                    mw1Var.a(Boolean.valueOf(z));
                                                    c6bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof dpd) {
                                                    cw6.e0(i3).N1((dpd) tLObject3, true);
                                                    cw6.e0(i3).j2(null, tLObject3, 2, null, false, false);
                                                    es3 es3Var2 = e6bVar2.h0;
                                                    if (es3Var2 != null) {
                                                        es3Var2.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar4 = c6bVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            e6b e6bVar3 = e6bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar4.f.document;
                                                                    String str = c6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar4.f.document;
                                                                    String str2 = c6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar3.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar4.f.document, c6bVar4.l, Boolean.TRUE);
                                                                    e6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e6bVar2.n(jxbVar2);
                                                    e6bVar2.i();
                                                }
                                                mw1 mw1Var2 = c6bVar3.n;
                                                if (mw1Var2 != null) {
                                                    mw1Var2.a(Boolean.valueOf(z));
                                                    c6bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof dpd) {
                                                    dpd dpdVar2 = (dpd) tLObject4;
                                                    cw6.e0(i3).N1(dpdVar2, true);
                                                    if (!cw6.e0(i3).E0(dpdVar2.set.id, true)) {
                                                        cw6.e0(i3).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    es3 es3Var3 = e6bVar2.h0;
                                                    if (es3Var3 != null) {
                                                        es3Var3.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar4 = c6bVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            e6b e6bVar3 = e6bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar4.f.document;
                                                                    String str = c6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar4.f.document;
                                                                    String str2 = c6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar3.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar4.f.document, c6bVar4.l, Boolean.TRUE);
                                                                    e6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar2.n(jxbVar2);
                                                    e6bVar2.i();
                                                }
                                                mw1 mw1Var3 = c6bVar3.n;
                                                if (mw1Var3 != null) {
                                                    mw1Var3.a(Boolean.valueOf(z));
                                                    c6bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final e6b e6bVar2 = this.b;
                                final int i3 = i;
                                final c6b c6bVar3 = c6bVar;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        jxb jxbVar2 = jxbVar;
                                        final c6b c6bVar32 = c6bVar3;
                                        int i32 = i3;
                                        final e6b e6bVar22 = e6bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof dpd) {
                                                    dpd dpdVar = (dpd) tLObject2;
                                                    cw6.e0(i32).N1(dpdVar, true);
                                                    if (!cw6.e0(i32).E0(dpdVar.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    es3 es3Var = e6bVar22.h0;
                                                    if (es3Var != null) {
                                                        es3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar4 = c6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e6b e6bVar3 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar4.f.document;
                                                                    String str = c6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar4.f.document;
                                                                    String str2 = c6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar3.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar4.f.document, c6bVar4.l, Boolean.TRUE);
                                                                    e6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var = c6bVar32.n;
                                                if (mw1Var != null) {
                                                    mw1Var.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof dpd) {
                                                    cw6.e0(i32).N1((dpd) tLObject3, true);
                                                    cw6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    es3 es3Var2 = e6bVar22.h0;
                                                    if (es3Var2 != null) {
                                                        es3Var2.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar4 = c6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e6b e6bVar3 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar4.f.document;
                                                                    String str = c6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar4.f.document;
                                                                    String str2 = c6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar3.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar4.f.document, c6bVar4.l, Boolean.TRUE);
                                                                    e6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var2 = c6bVar32.n;
                                                if (mw1Var2 != null) {
                                                    mw1Var2.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof dpd) {
                                                    dpd dpdVar2 = (dpd) tLObject4;
                                                    cw6.e0(i32).N1(dpdVar2, true);
                                                    if (!cw6.e0(i32).E0(dpdVar2.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    es3 es3Var3 = e6bVar22.h0;
                                                    if (es3Var3 != null) {
                                                        es3Var3.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar4 = c6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e6b e6bVar3 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar4.f.document;
                                                                    String str = c6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar4.f.document;
                                                                    String str2 = c6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar3.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar4.f.document, c6bVar4.l, Boolean.TRUE);
                                                                    e6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var3 = c6bVar32.n;
                                                if (mw1Var3 != null) {
                                                    mw1Var3.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final e6b e6bVar3 = this.b;
                                final int i4 = i;
                                final c6b c6bVar4 = c6bVar;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        jxb jxbVar2 = jxbVar;
                                        final c6b c6bVar32 = c6bVar4;
                                        int i32 = i4;
                                        final e6b e6bVar22 = e6bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof dpd) {
                                                    dpd dpdVar = (dpd) tLObject2;
                                                    cw6.e0(i32).N1(dpdVar, true);
                                                    if (!cw6.e0(i32).E0(dpdVar.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    es3 es3Var = e6bVar22.h0;
                                                    if (es3Var != null) {
                                                        es3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var = c6bVar32.n;
                                                if (mw1Var != null) {
                                                    mw1Var.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof dpd) {
                                                    cw6.e0(i32).N1((dpd) tLObject3, true);
                                                    cw6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    es3 es3Var2 = e6bVar22.h0;
                                                    if (es3Var2 != null) {
                                                        es3Var2.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var2 = c6bVar32.n;
                                                if (mw1Var2 != null) {
                                                    mw1Var2.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof dpd) {
                                                    dpd dpdVar2 = (dpd) tLObject4;
                                                    cw6.e0(i32).N1(dpdVar2, true);
                                                    if (!cw6.e0(i32).E0(dpdVar2.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    es3 es3Var3 = e6bVar22.h0;
                                                    if (es3Var3 != null) {
                                                        es3Var3.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var3 = c6bVar32.n;
                                                if (mw1Var3 != null) {
                                                    mw1Var3.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            } else if (c6bVar.d != null) {
                rle rleVar = new rle();
                rleVar.user_id = new TLObject();
                rleVar.title = c6bVar.d.toString();
                rleVar.short_name = "";
                rleVar.stickers.add(c6bVar.e);
                ConnectionsManager.getInstance(i).sendRequest(rleVar, new RequestDelegate(this) {
                    public final e6b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                        switch (r4) {
                            case 0:
                                final e6b e6bVar = this.b;
                                final int i2 = i;
                                final c6b c6bVar2 = c6bVar;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        jxb jxbVar2 = jxbVar;
                                        final c6b c6bVar32 = c6bVar2;
                                        int i32 = i2;
                                        final e6b e6bVar22 = e6bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof dpd) {
                                                    dpd dpdVar = (dpd) tLObject2;
                                                    cw6.e0(i32).N1(dpdVar, true);
                                                    if (!cw6.e0(i32).E0(dpdVar.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    es3 es3Var = e6bVar22.h0;
                                                    if (es3Var != null) {
                                                        es3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var = c6bVar32.n;
                                                if (mw1Var != null) {
                                                    mw1Var.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof dpd) {
                                                    cw6.e0(i32).N1((dpd) tLObject3, true);
                                                    cw6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    es3 es3Var2 = e6bVar22.h0;
                                                    if (es3Var2 != null) {
                                                        es3Var2.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var2 = c6bVar32.n;
                                                if (mw1Var2 != null) {
                                                    mw1Var2.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof dpd) {
                                                    dpd dpdVar2 = (dpd) tLObject4;
                                                    cw6.e0(i32).N1(dpdVar2, true);
                                                    if (!cw6.e0(i32).E0(dpdVar2.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    es3 es3Var3 = e6bVar22.h0;
                                                    if (es3Var3 != null) {
                                                        es3Var3.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var3 = c6bVar32.n;
                                                if (mw1Var3 != null) {
                                                    mw1Var3.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final e6b e6bVar2 = this.b;
                                final int i3 = i;
                                final c6b c6bVar3 = c6bVar;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        jxb jxbVar2 = jxbVar;
                                        final c6b c6bVar32 = c6bVar3;
                                        int i32 = i3;
                                        final e6b e6bVar22 = e6bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof dpd) {
                                                    dpd dpdVar = (dpd) tLObject2;
                                                    cw6.e0(i32).N1(dpdVar, true);
                                                    if (!cw6.e0(i32).E0(dpdVar.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    es3 es3Var = e6bVar22.h0;
                                                    if (es3Var != null) {
                                                        es3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var = c6bVar32.n;
                                                if (mw1Var != null) {
                                                    mw1Var.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof dpd) {
                                                    cw6.e0(i32).N1((dpd) tLObject3, true);
                                                    cw6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    es3 es3Var2 = e6bVar22.h0;
                                                    if (es3Var2 != null) {
                                                        es3Var2.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var2 = c6bVar32.n;
                                                if (mw1Var2 != null) {
                                                    mw1Var2.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof dpd) {
                                                    dpd dpdVar2 = (dpd) tLObject4;
                                                    cw6.e0(i32).N1(dpdVar2, true);
                                                    if (!cw6.e0(i32).E0(dpdVar2.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    es3 es3Var3 = e6bVar22.h0;
                                                    if (es3Var3 != null) {
                                                        es3Var3.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var3 = c6bVar32.n;
                                                if (mw1Var3 != null) {
                                                    mw1Var3.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final e6b e6bVar3 = this.b;
                                final int i4 = i;
                                final c6b c6bVar4 = c6bVar;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        jxb jxbVar2 = jxbVar;
                                        final c6b c6bVar32 = c6bVar4;
                                        int i32 = i4;
                                        final e6b e6bVar22 = e6bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof dpd) {
                                                    dpd dpdVar = (dpd) tLObject2;
                                                    cw6.e0(i32).N1(dpdVar, true);
                                                    if (!cw6.e0(i32).E0(dpdVar.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    es3 es3Var = e6bVar22.h0;
                                                    if (es3Var != null) {
                                                        es3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var = c6bVar32.n;
                                                if (mw1Var != null) {
                                                    mw1Var.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof dpd) {
                                                    cw6.e0(i32).N1((dpd) tLObject3, true);
                                                    cw6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    es3 es3Var2 = e6bVar22.h0;
                                                    if (es3Var2 != null) {
                                                        es3Var2.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var2 = c6bVar32.n;
                                                if (mw1Var2 != null) {
                                                    mw1Var2.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof dpd) {
                                                    dpd dpdVar2 = (dpd) tLObject4;
                                                    cw6.e0(i32).N1(dpdVar2, true);
                                                    if (!cw6.e0(i32).E0(dpdVar2.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    es3 es3Var3 = e6bVar22.h0;
                                                    if (es3Var3 != null) {
                                                        es3Var3.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var3 = c6bVar32.n;
                                                if (mw1Var3 != null) {
                                                    mw1Var3.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            } else if (c6bVar.h) {
                i();
                ws7.f(i).m(ws7.y3, Boolean.FALSE);
                pm.i3(new jva(c6bVar, (byte) 17), 350L);
                mw1 mw1Var = c6bVar.n;
                if (mw1Var != null) {
                    mw1Var.a(Boolean.TRUE);
                }
            } else if (c6bVar.i != 0) {
                hba.B(i).t0(c6bVar.f.document, null, c6bVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                es3 es3Var = this.h0;
                if (es3Var != null) {
                    es3Var.setProgress(1.0f);
                }
                pm.i3(new uh7(this, i, (byte) 25), 450L);
                mw1 mw1Var2 = c6bVar.n;
                if (mw1Var2 != null) {
                    mw1Var2.a(Boolean.TRUE);
                    c6bVar.n = null;
                }
            } else if (c6bVar.j != null) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.stickerset = cw6.c0(c6bVar.j);
                tLMethod2.sticker = c6bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new RequestDelegate(this) {
                    public final e6b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                        switch (r4) {
                            case 0:
                                final e6b e6bVar = this.b;
                                final int i2 = i;
                                final c6b c6bVar2 = c6bVar;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        jxb jxbVar2 = jxbVar;
                                        final c6b c6bVar32 = c6bVar2;
                                        int i32 = i2;
                                        final e6b e6bVar22 = e6bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof dpd) {
                                                    dpd dpdVar = (dpd) tLObject2;
                                                    cw6.e0(i32).N1(dpdVar, true);
                                                    if (!cw6.e0(i32).E0(dpdVar.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    es3 es3Var2 = e6bVar22.h0;
                                                    if (es3Var2 != null) {
                                                        es3Var2.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var3 = c6bVar32.n;
                                                if (mw1Var3 != null) {
                                                    mw1Var3.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof dpd) {
                                                    cw6.e0(i32).N1((dpd) tLObject3, true);
                                                    cw6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    es3 es3Var22 = e6bVar22.h0;
                                                    if (es3Var22 != null) {
                                                        es3Var22.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var22 = c6bVar32.n;
                                                if (mw1Var22 != null) {
                                                    mw1Var22.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof dpd) {
                                                    dpd dpdVar2 = (dpd) tLObject4;
                                                    cw6.e0(i32).N1(dpdVar2, true);
                                                    if (!cw6.e0(i32).E0(dpdVar2.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    es3 es3Var3 = e6bVar22.h0;
                                                    if (es3Var3 != null) {
                                                        es3Var3.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var32 = c6bVar32.n;
                                                if (mw1Var32 != null) {
                                                    mw1Var32.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final e6b e6bVar2 = this.b;
                                final int i3 = i;
                                final c6b c6bVar3 = c6bVar;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        jxb jxbVar2 = jxbVar;
                                        final c6b c6bVar32 = c6bVar3;
                                        int i32 = i3;
                                        final e6b e6bVar22 = e6bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof dpd) {
                                                    dpd dpdVar = (dpd) tLObject2;
                                                    cw6.e0(i32).N1(dpdVar, true);
                                                    if (!cw6.e0(i32).E0(dpdVar.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    es3 es3Var2 = e6bVar22.h0;
                                                    if (es3Var2 != null) {
                                                        es3Var2.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var3 = c6bVar32.n;
                                                if (mw1Var3 != null) {
                                                    mw1Var3.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof dpd) {
                                                    cw6.e0(i32).N1((dpd) tLObject3, true);
                                                    cw6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    es3 es3Var22 = e6bVar22.h0;
                                                    if (es3Var22 != null) {
                                                        es3Var22.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var22 = c6bVar32.n;
                                                if (mw1Var22 != null) {
                                                    mw1Var22.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof dpd) {
                                                    dpd dpdVar2 = (dpd) tLObject4;
                                                    cw6.e0(i32).N1(dpdVar2, true);
                                                    if (!cw6.e0(i32).E0(dpdVar2.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    es3 es3Var3 = e6bVar22.h0;
                                                    if (es3Var3 != null) {
                                                        es3Var3.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var32 = c6bVar32.n;
                                                if (mw1Var32 != null) {
                                                    mw1Var32.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final e6b e6bVar3 = this.b;
                                final int i4 = i;
                                final c6b c6bVar4 = c6bVar;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        jxb jxbVar2 = jxbVar;
                                        final c6b c6bVar32 = c6bVar4;
                                        int i32 = i4;
                                        final e6b e6bVar22 = e6bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof dpd) {
                                                    dpd dpdVar = (dpd) tLObject2;
                                                    cw6.e0(i32).N1(dpdVar, true);
                                                    if (!cw6.e0(i32).E0(dpdVar.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    es3 es3Var2 = e6bVar22.h0;
                                                    if (es3Var2 != null) {
                                                        es3Var2.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var3 = c6bVar32.n;
                                                if (mw1Var3 != null) {
                                                    mw1Var3.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof dpd) {
                                                    cw6.e0(i32).N1((dpd) tLObject3, true);
                                                    cw6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    es3 es3Var22 = e6bVar22.h0;
                                                    if (es3Var22 != null) {
                                                        es3Var22.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var22 = c6bVar32.n;
                                                if (mw1Var22 != null) {
                                                    mw1Var22.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof dpd) {
                                                    dpd dpdVar2 = (dpd) tLObject4;
                                                    cw6.e0(i32).N1(dpdVar2, true);
                                                    if (!cw6.e0(i32).E0(dpdVar2.set.id, true)) {
                                                        cw6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    es3 es3Var3 = e6bVar22.h0;
                                                    if (es3Var3 != null) {
                                                        es3Var3.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c6b c6bVar42 = c6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e6b e6bVar32 = e6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ws7 f = ws7.f(zhf.w0);
                                                                    TLRPC.Document document = c6bVar42.f.document;
                                                                    String str = c6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    e6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ws7 f2 = ws7.f(zhf.w0);
                                                                    TLRPC.Document document2 = c6bVar42.f.document;
                                                                    String str2 = c6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    e6bVar32.i();
                                                                    return;
                                                                default:
                                                                    ws7.f(zhf.w0).m(222, Boolean.FALSE, tLObject32, c6bVar42.f.document, c6bVar42.l, Boolean.TRUE);
                                                                    e6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e6bVar22.n(jxbVar2);
                                                    e6bVar22.i();
                                                }
                                                mw1 mw1Var32 = c6bVar32.n;
                                                if (mw1Var32 != null) {
                                                    mw1Var32.a(Boolean.valueOf(z));
                                                    c6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.R = null;
        }
        this.M = null;
        if (this.L != null) {
            int i = 0;
            while (true) {
                b6b[] b6bVarArr = this.L;
                if (i >= b6bVarArr.length) {
                    break;
                }
                b6b b6bVar = b6bVarArr[i];
                if (b6bVar != null) {
                    b6bVar.h();
                }
                i++;
            }
            this.L = null;
        }
        this.H = false;
        this.y = false;
        this.P = false;
        this.Q.setAlpha(0.0f);
        this.Q.setScaleX(0.3f);
        this.Q.setScaleY(0.3f);
        c6b c6bVar = this.d0;
        if (c6bVar != null) {
            if (!c6bVar.o) {
                c6bVar.a();
            }
            this.d0 = null;
        }
        i();
        this.c0 = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        c6b c6bVar;
        if (i == ws7.W1) {
            String str = (String) objArr[0];
            k1c k1cVar = (k1c) objArr[1];
            c6b c6bVar2 = this.d0;
            if (c6bVar2 != null && str.equalsIgnoreCase(c6bVar2.b)) {
                c6b c6bVar3 = this.d0;
                c6bVar3.g = k1cVar;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = new TLObject();
                v2c v2cVar = new v2c();
                tLMethod.media = v2cVar;
                v2cVar.file = c6bVar3.g;
                if (c6bVar3.s != null) {
                    v2cVar.mime_type = "video/webm";
                } else {
                    v2cVar.mime_type = "image/webp";
                }
                ?? tLObject = new TLObject();
                tLObject.alt = c6bVar3.c;
                tLObject.stickerset = new TLObject();
                tLMethod.media.attributes.add(tLObject);
                ConnectionsManager.getInstance(zhf.w0).sendRequest(tLMethod, new boa(this, c6bVar3, (byte) 9), 2);
            }
        } else if (i == ws7.Y1) {
            String str2 = (String) objArr[0];
            c6b c6bVar4 = this.d0;
            if (c6bVar4 != null && str2.equalsIgnoreCase(c6bVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    c6b c6bVar5 = this.d0;
                    c6bVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, c6bVar5.u);
                    es3 es3Var = this.h0;
                    if (es3Var != null) {
                        es3Var.setProgress(this.d0.b());
                    }
                }
            }
        } else if (i == ws7.X1) {
            String str3 = (String) objArr[0];
            c6b c6bVar6 = this.d0;
            if (c6bVar6 != null && str3.equalsIgnoreCase(c6bVar6.b)) {
                i();
            }
        } else if (i == ws7.c2) {
            c6b c6bVar7 = this.d0;
            if (c6bVar7 != null && objArr[0] == c6bVar7.r) {
                le4.I(zhf.w0).k0(false, 67108864, this.d0.b, true);
            }
        } else if (i == ws7.d2) {
            c6b c6bVar8 = this.d0;
            if (c6bVar8 != null && objArr[0] == c6bVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.d0.r.r0.Y = true;
                le4.I(this.a).p(str4, false, Math.max(1L, longValue3), longValue4, f);
                c6b c6bVar9 = this.d0;
                c6bVar9.t = Math.max(c6bVar9.t, floatValue);
                es3 es3Var2 = this.h0;
                if (es3Var2 != null) {
                    es3Var2.setProgress(this.d0.b());
                }
            }
        } else if (i == ws7.e2 && (c6bVar = this.d0) != null && objArr[0] == c6bVar.r) {
            i();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.drawPath(this.w, this.e);
        canvas.drawPath(this.x, this.d);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e6b.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final Bitmap e(int i, int i2, Bitmap bitmap, boolean z) {
        Bitmap sourceBitmap = getSourceBitmap();
        if (bitmap != null && !bitmap.isRecycled() && sourceBitmap != null) {
            Paint paint = new Paint(3);
            int width = sourceBitmap.getWidth();
            int height = sourceBitmap.getHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
            Canvas canvas = new Canvas(createBitmap);
            if (z) {
                canvas.scale(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                canvas.drawBitmap(bitmap, i, i2, paint);
            } else {
                canvas.drawBitmap(bitmap, i, i2, paint);
            }
            Utilities.stackBlurBitmap(createBitmap, 5);
            Bitmap createBitmap2 = Bitmap.createBitmap(sourceBitmap.getWidth(), sourceBitmap.getHeight(), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.drawBitmap(sourceBitmap, 0.0f, 0.0f, paint);
            Paint paint2 = new Paint(3);
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint2);
            createBitmap.recycle();
            return createBitmap2;
        }
        return null;
    }

    public final Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        b6b b6bVar = this.I;
        if (b6bVar != null) {
            this.O = bitmap;
            if (b6bVar.f != null && this.P) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                b6b b6bVar2 = this.I;
                if (b6bVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    b6b b6bVar3 = this.I;
                    matrix.postRotate(b6bVar3.c, b6bVar3.d().getWidth() / 2.0f, this.I.d().getHeight() / 2.0f);
                    b6b b6bVar4 = this.I;
                    if ((b6bVar4.c / 90) % 2 != 0) {
                        float height = (b6bVar4.e().getHeight() - this.I.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.I.d().getHeight(), bitmap.getHeight() / this.I.d().getWidth());
                    canvas.drawBitmap(this.I.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(b6bVar2.d(), (Rect) null, rect, paint);
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void g() {
        this.b.f(false, 0.0f);
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.R = null;
        }
        setOnClickListener(null);
        setClickable(false);
        TextView textView = this.Q;
        textView.animate().cancel();
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(t43.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.T;
    }

    public float getSegmentBorderImageWidth() {
        return this.S;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        b6b b6bVar;
        if (this.P && (b6bVar = this.I) != null) {
            return b6bVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.M;
    }

    public jue getThanosEffect() {
        if (!jue.c()) {
            return null;
        }
        if (this.W == null) {
            jue jueVar = new jue(getContext(), new u5b(this, (byte) 0));
            this.W = jueVar;
            addView(jueVar, g2i.c(-1.0f, -1));
        }
        return this.W;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        boolean z3;
        float e;
        un unVar = this.c;
        unVar.a = viewGroup;
        boolean z4 = this.m0;
        if (z4 || unVar.c > 0.0f) {
            if (viewGroup == null) {
                e = 1.0f;
            } else {
                if (z4 && !z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                e = unVar.e(z3);
            }
            b6b[] b6bVarArr = this.L;
            if (b6bVarArr != null) {
                for (b6b b6bVar : b6bVarArr) {
                    if (b6bVar != null && b6bVar == this.I) {
                        float f = this.J;
                        if (f > 0.0f) {
                            b6bVar.c(f, e, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        es3 es3Var = this.h0;
        if (es3Var != null) {
            es3Var.a();
            this.h0 = null;
        }
    }

    public final b6b j(float f, float f2) {
        int width;
        int height;
        if (this.M != null) {
            int i = 0;
            while (true) {
                b6b[] b6bVarArr = this.L;
                if (i < b6bVarArr.length) {
                    b6b b6bVar = b6bVarArr[i];
                    if (b6bVar != null) {
                        int i2 = (b6bVar.c / 90) % 2;
                        Bitmap bitmap = this.M;
                        if (i2 != 0) {
                            width = bitmap.getHeight();
                            height = this.M.getWidth();
                        } else {
                            width = bitmap.getWidth();
                            height = this.M.getHeight();
                        }
                        RectF rectF = pm.P;
                        RectF rectF2 = this.L[i].i;
                        float f3 = width;
                        float f4 = this.j0;
                        float f5 = height;
                        float f6 = this.k0;
                        rectF.set((rectF2.left / f3) * f4, (rectF2.top / f5) * f6, (rectF2.right / f3) * f4, (rectF2.bottom / f5) * f6);
                        this.i0.mapRect(rectF);
                        if (rectF.contains(f, f2)) {
                            return b6bVar;
                        }
                    }
                    i++;
                } else {
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    public final void l() {
        Bitmap bitmap;
        b6b[] b6bVarArr = this.L;
        if (b6bVarArr != null) {
            for (b6b b6bVar : b6bVarArr) {
                if (b6bVar != null && (bitmap = b6bVar.e) != null) {
                    bitmap.recycle();
                    b6bVar.e = null;
                    Bitmap bitmap2 = b6bVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        b6bVar.g = null;
                    }
                    d(b6bVar, this.a0, this.b0);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, kf8 kf8Var) {
        int i4;
        int i5;
        dm7 dm7Var;
        if (i2 <= 0) {
            i4 = pm.q.x;
        } else {
            i4 = i2;
        }
        if (i3 <= 0) {
            i5 = pm.q.y;
        } else {
            i5 = i3;
        }
        this.a0 = i4;
        this.b0 = i5;
        if (!this.H && !this.y && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            this.M = bitmap;
            this.N = i;
            this.g0 = null;
            p71 p71Var = new p71(this, i, kf8Var, (byte) 6);
            this.y = true;
            g20 g20Var = new g20();
            g20Var.b = true;
            g20Var.c = true;
            y0h a = zai.a(new ghb(g20Var));
            if (k44.l(getContext()).h()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.M;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, ave.zm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                p71Var.a(arrayList);
                return;
            }
            rt5 a2 = rt5.a(i, bitmap);
            a.d(a2).addOnSuccessListener(new uv9(p71Var, (byte) 24)).addOnFailureListener(new yh(this, bitmap, i, kf8Var, p71Var));
            if (this.g0 == null) {
                wp5 wp5Var = wp5.b;
                z6i.i(wp5Var, "options cannot be null");
                synchronized (dm7.class) {
                    dm7Var = (dm7) xj7.c().a(dm7.class);
                }
                x19 x19Var = (x19) dm7Var.a.get(wp5.class);
                z6i.h(x19Var);
                x0h x0hVar = (x0h) x19Var.get();
                x0hVar.getClass();
                hhi hhiVar = x0hVar.c;
                ?? obj2 = new Object();
                obj2.c = b6i.TYPE_THIN;
                emg.a(1, new fe1(hhiVar, new yy((sq) obj2, 1), m6i.ON_DEVICE_IMAGE_LABEL_CREATE, hhiVar.b(), (byte) 4));
                new vp5((sm6) x0hVar.a.c(wp5Var), (Executor) x0hVar.b.a.get(), new sa4("vision.ica", 1L)).d(a2).addOnSuccessListener(new uv9(this, (byte) 25)).addOnFailureListener(new qba((byte) 22));
            }
            ArrayList arrayList2 = cw6.e0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                wx3.g(((blb) arrayList2.get(i6)).reaction);
            }
        }
    }

    public final void n(jxb jxbVar) {
        if (jxbVar != null && !"PACK_TITLE_INVALID".equals(jxbVar.text)) {
            new j41((FrameLayout) getParent(), this.e0).t(jxbVar.text, null).j();
        }
    }

    public final void o() {
        Path path = this.o0;
        if (path == null) {
            this.o0 = new Path();
        } else {
            path.rewind();
        }
        if (this.p0 == null) {
            this.p0 = new Path();
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.p0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.o0.addPath(this.p0, this.n0);
        this.o0.computeBounds(this.q0, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.W1);
        ws7.f(this.a).b(this, ws7.Y1);
        ws7.f(this.a).b(this, ws7.X1);
        ws7.f(this.a).b(this, ws7.e2);
        ws7.f(this.a).b(this, ws7.c2);
        ws7.f(this.a).b(this, ws7.d2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            ws7.f(i).n(this, ws7.W1);
            ws7.f(this.a).n(this, ws7.Y1);
            ws7.f(this.a).n(this, ws7.X1);
            ws7.f(this.a).n(this, ws7.e2);
            ws7.f(this.a).n(this, ws7.c2);
            ws7.f(this.a).n(this, ws7.d2);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = pm.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = pm.P;
        float f3 = measuredWidth + M;
        rectF.set(M, M, f3, f3);
        rectF.offset(0.0f, (measuredHeight - rectF.height()) / 2.0f);
        this.s.rewind();
        Path path = this.s;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f2, f2, direction);
        this.r.rewind();
        this.r.addRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), direction);
        this.w.reset();
        this.w.op(this.r, this.s, Path.Op.DIFFERENCE);
        this.x.rewind();
        rectF.inset(pm.M(-1.0f), pm.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.Q.setTranslationY(-((getMeasuredWidth() / 2.0f) + pm.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.t0;
            arrayList.clear();
            if (this.m0) {
                Rect rect = this.u0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, pm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final bmf bmfVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final rzc rzcVar, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final mw1 mw1Var, final d dVar) {
        pm.i3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                c6b c6bVar;
                e6b e6bVar = e6b.this;
                mw1 mw1Var2 = mw1Var;
                if (mw1Var2 != null && (c6bVar = e6bVar.d0) != null && c6bVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    c6b c6bVar2 = e6bVar.d0;
                    if (c6bVar2 != null) {
                        c6bVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    e6bVar.d0 = obj;
                }
                c6b c6bVar3 = e6bVar.d0;
                c6bVar3.c = str2;
                String str4 = str;
                c6bVar3.b = str4;
                c6bVar3.a = str4;
                c6bVar3.d = charSequence;
                c6bVar3.h = z;
                c6bVar3.i = j;
                c6bVar3.j = rzcVar;
                c6bVar3.k = document;
                bmf bmfVar2 = bmfVar;
                c6bVar3.s = bmfVar2;
                c6bVar3.l = str3;
                c6bVar3.n = mw1Var2;
                c6bVar3.m = dVar;
                ArrayList arrayList = c6bVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    c6bVar3.p.add(new File(c6bVar3.b));
                }
                if (!TextUtils.isEmpty(c6bVar3.a) && !TextUtils.equals(c6bVar3.a, c6bVar3.b)) {
                    arrayList.add(new File(c6bVar3.a));
                }
                if (!TextUtils.isEmpty(c6bVar3.l)) {
                    arrayList.add(new File(c6bVar3.l));
                }
                if (!z2) {
                    e6bVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        c6b c6bVar4 = e6bVar.d0;
                        c6bVar4.e = cw6.d0(document3, c6bVar4.c);
                        e6bVar.d0.f = new mfc();
                        rfc rfcVar = e6bVar.d0.f;
                        rfcVar.flags |= 1;
                        rfcVar.document = document3;
                        e6bVar.b();
                    } else if (bmfVar2 != null) {
                        fac facVar = new fac();
                        facVar.id = 1;
                        c6b c6bVar5 = e6bVar.d0;
                        String absolutePath = bbb.w(zhf.w0, "webm").getAbsolutePath();
                        facVar.attachPath = absolutePath;
                        c6bVar5.b = absolutePath;
                        e6bVar.d0.r = new z77(zhf.w0, facVar, null, false, false);
                        e6bVar.d0.r.r0 = bmfVar2;
                        MediaController.x().e0(e6bVar.d0.r, false, false, false);
                    } else {
                        le4.I(e6bVar.a).k0(false, 67108864, str4, true);
                    }
                }
                if (mw1Var2 == null) {
                    es3 es3Var = e6bVar.h0;
                    if (es3Var == null) {
                        es3Var = new es3(e6bVar.getContext(), rf6.M0(2131746452, null));
                        e6bVar.h0 = es3Var;
                    }
                    es3Var.setOnCancelListener(new u5b(e6bVar, (byte) 1));
                    if (e6bVar.h0.getParent() == null) {
                        e6bVar.addView(e6bVar.h0, g2i.e(-1, -1, 17));
                    }
                    es3 es3Var2 = e6bVar.h0;
                    es3Var2.I = true;
                    es3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = ws7.d2;
            int i4 = ws7.c2;
            int i5 = ws7.e2;
            int i6 = ws7.X1;
            int i7 = ws7.Y1;
            int i8 = ws7.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                ws7.f(this.a).n(this, i8);
                ws7.f(this.a).n(this, i7);
                ws7.f(this.a).n(this, i6);
                ws7.f(this.a).n(this, i5);
                ws7.f(this.a).n(this, i4);
                ws7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                ws7.f(this.a).b(this, i8);
                ws7.f(this.a).b(this, i7);
                ws7.f(this.a).b(this, i6);
                ws7.f(this.a).b(this, i5);
                ws7.f(this.a).b(this, i4);
                ws7.f(this.a).b(this, i3);
            }
        }
    }

    public void setOutlineVisible(boolean z) {
        float f;
        if (this.m0 != z) {
            this.m0 = z;
            ViewPropertyAnimator animate = this.l0.animate();
            float f2 = 0.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (!z) {
                f2 = pm.M(-18.0f);
            }
            alpha.translationX(f2).setInterpolator(t43.h).setDuration(320L).start();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ArrayList arrayList = this.t0;
                arrayList.clear();
                if (this.m0) {
                    Rect rect = this.u0;
                    arrayList.add(rect);
                    int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, pm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
                }
                setSystemGestureExclusionRects(arrayList);
            }
        }
    }

    public void setOutlineWidth(float f) {
        this.J = f;
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public void setStickerCutOutBtn(n5b n5bVar) {
        this.f0 = n5bVar;
    }
}
