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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g7b extends FrameLayout implements hq7 {
    public volatile boolean E;
    public d7b F;
    public float G;
    public boolean H;
    public d7b[] I;
    public volatile Bitmap J;
    public int K;
    public Bitmap L;
    public boolean M;
    public final TextView N;
    public ValueAnimator O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public frb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public e7b a0;
    public final mm b;
    public final trb b0;
    public final mm c;
    public q6b c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public rq3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final k08 i0;
    public boolean j0;
    public final Matrix k0;
    private Path l0;
    private Path m0;
    public final PathMeasure n;
    public final RectF n0;
    public float o0;
    public float p0;
    public final ArrayList q0;
    private final Path r;
    public final Rect r0;
    private final Path s;
    private final Path w;
    private final Path x;
    public volatile boolean y;

    public g7b(ContextThemeWrapper contextThemeWrapper, trb trbVar) {
        super(contextThemeWrapper);
        this.a = -1;
        v43 v43Var = v43.h;
        this.b = new mm(0.0f, (View) null, 0L, 420L, v43Var);
        this.c = new mm(0.0f, (View) null, 0L, 420L, v43Var);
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
        this.G = 2.0f;
        this.f0 = new Matrix();
        this.k0 = new Matrix();
        this.n0 = new RectF();
        this.q0 = new ArrayList();
        this.r0 = new Rect();
        this.b0 = trbVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(hl.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{hl.M(5.0f), hl.M(10.0f)}, 0.5f));
        paint.setShadowLayer(hl.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(140);
        TextView textView = new TextView(contextThemeWrapper);
        this.N = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, rwe.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(hl.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(hl.M(20.0f)));
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(hl.M(4.0f), blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(hl.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(hl.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(hl.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        k08 k08Var = new k08(contextThemeWrapper);
        this.i0 = k08Var;
        k08Var.setAlpha(0.0f);
        k08Var.setTranslationX(-hl.M(18.0f));
        k08Var.b(0.33f, 10.0f);
        k08Var.setBrushWeight(this.G);
        k08Var.setValueOverride(new du8(this, (byte) 16));
        k08Var.setTranslationX(-hl.M(18.0f));
        k08Var.setAlpha(0.0f);
        addView(k08Var, rwe.c(-1.0f, -1));
    }

    public static void d(d7b d7bVar, int i, int i2) {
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
        int width = d7bVar.e().getWidth();
        int height = d7bVar.e().getHeight();
        float max = Math.max(width, height);
        if (qia.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((d7bVar.c / 90) % 2 != 0) {
            width = d7bVar.e().getHeight();
            height = d7bVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (d7bVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(d7bVar.c, d7bVar.e().getWidth() / 2.0f, d7bVar.d.getHeight() / 2.0f);
            if ((d7bVar.c / 90) % 2 != 0) {
                float height2 = (d7bVar.e().getHeight() - d7bVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(d7bVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(d7bVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        c7b c7bVar = null;
        c7b c7bVar2 = null;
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
                    c7bVar2 = new c7b(min, width3, width2);
                }
                if (c7bVar == null && z9 && iArr[i6] != 0) {
                    c7bVar = new c7b(min, width3, width2);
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
                    c7bVar2 = new c7b(min, width3, width2);
                }
                if (c7bVar != null) {
                    arrayList.add(c7bVar);
                }
                if (c7bVar2 != null) {
                    arrayList2.add(c7bVar2);
                }
                c7bVar = null;
                c7bVar2 = null;
            }
            if (z10 && z6) {
                c7bVar = new c7b(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        c7b c7bVar3 = null;
        c7b c7bVar4 = null;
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
                    c7bVar4 = new c7b(min, height4, height5);
                }
                if (c7bVar3 == null && z5 && iArr[width5] != 0) {
                    c7bVar3 = new c7b(min, height4, height5);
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
                    c7bVar4 = new c7b(min, height4, height5);
                }
                if (c7bVar3 != null) {
                    arrayList3.add(c7bVar3);
                }
                if (c7bVar4 != null) {
                    arrayList4.add(c7bVar4);
                }
                c7bVar3 = null;
                c7bVar4 = null;
            }
            if (z3 && z) {
                c7bVar3 = new c7b(min, height4, height5);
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
            c7b c7bVar5 = (c7b) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) c7bVar5).x, ((Point) c7bVar5).y);
            } else {
                path.lineTo(((Point) c7bVar5).x, ((Point) c7bVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                c7b c7bVar6 = (c7b) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) c7bVar6).x, ((Point) c7bVar6).y);
                } else {
                    path2.lineTo(((Point) c7bVar6).x, ((Point) c7bVar6).y);
                }
                i9 += 2;
            } else {
                d7b.a(d7bVar).reset();
                d7b.a(d7bVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                d7bVar.j = f10 * min2;
                d7bVar.k = f13 * min2;
                d7b.a(d7bVar).offset((-d7bVar.j) / f11, (-d7bVar.k) / f11);
                d7bVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((c7b) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            c7b c7bVar = (c7b) arrayList.get(i - 1);
            c7b c7bVar2 = (c7b) arrayList.get(i);
            i++;
            c7b c7bVar3 = (c7b) arrayList.get(i);
            int i2 = ((Point) c7bVar2).x;
            int i3 = ((Point) c7bVar).x;
            int i4 = ((Point) c7bVar3).y;
            int i5 = ((Point) c7bVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) c7bVar3).x - i3) * (((Point) c7bVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(c7bVar2);
            }
        }
        arrayList2.add((c7b) b00.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final e7b e7bVar = this.a0;
        if (e7bVar != null) {
            final int i = wec.t0;
            e7bVar.o = true;
            if (e7bVar.m != null) {
                i();
                e7bVar.m.a(e7bVar.b, e7bVar.e.document);
                hl.e3(new jwa((byte) 3), 250L);
            } else if (e7bVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = qu6.c0(e7bVar.k, e7bVar.c).document;
                tL_stickers_replaceSticker.new_sticker = e7bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) {
                    public final g7b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final g7b g7bVar = this.b;
                                final int i2 = i;
                                final e7b e7bVar2 = e7bVar;
                                hl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final e7b e7bVar3 = e7bVar2;
                                        int i3 = i2;
                                        final g7b g7bVar2 = g7bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    qu6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!qu6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        qu6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var = g7bVar2.e0;
                                                    if (rq3Var != null) {
                                                        rq3Var.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar4 = e7bVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            g7b g7bVar3 = g7bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar4.f.document;
                                                                    String str = e7bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject3, document, str, bool);
                                                                    g7bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject3, e7bVar4.f.document, e7bVar4.l, Boolean.TRUE);
                                                                    g7bVar3.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar4.f.document;
                                                                    String str2 = e7bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject3, document2, str2, bool2);
                                                                    g7bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar2.n(tL_error2);
                                                    g7bVar2.i();
                                                }
                                                ux1 ux1Var = e7bVar3.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    e7bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    qu6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    qu6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    rq3 rq3Var2 = g7bVar2.e0;
                                                    if (rq3Var2 != null) {
                                                        rq3Var2.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar4 = e7bVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            g7b g7bVar3 = g7bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar4.f.document;
                                                                    String str = e7bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar4.f.document, e7bVar4.l, Boolean.TRUE);
                                                                    g7bVar3.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar4.f.document;
                                                                    String str2 = e7bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    g7bVar2.n(tL_error2);
                                                    g7bVar2.i();
                                                }
                                                ux1 ux1Var2 = e7bVar3.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    e7bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    qu6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!qu6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        qu6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var3 = g7bVar2.e0;
                                                    if (rq3Var3 != null) {
                                                        rq3Var3.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar4 = e7bVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            g7b g7bVar3 = g7bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar4.f.document;
                                                                    String str = e7bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar4.f.document, e7bVar4.l, Boolean.TRUE);
                                                                    g7bVar3.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar4.f.document;
                                                                    String str2 = e7bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar2.n(tL_error2);
                                                    g7bVar2.i();
                                                }
                                                ux1 ux1Var3 = e7bVar3.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    e7bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final g7b g7bVar2 = this.b;
                                final int i3 = i;
                                final e7b e7bVar3 = e7bVar;
                                hl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final e7b e7bVar32 = e7bVar3;
                                        int i32 = i3;
                                        final g7b g7bVar22 = g7bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var = g7bVar22.e0;
                                                    if (rq3Var != null) {
                                                        rq3Var.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar4 = e7bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            g7b g7bVar3 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar4.f.document;
                                                                    String str = e7bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar4.f.document, e7bVar4.l, Boolean.TRUE);
                                                                    g7bVar3.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar4.f.document;
                                                                    String str2 = e7bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var = e7bVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    qu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    qu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    rq3 rq3Var2 = g7bVar22.e0;
                                                    if (rq3Var2 != null) {
                                                        rq3Var2.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar4 = e7bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            g7b g7bVar3 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar4.f.document;
                                                                    String str = e7bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar4.f.document, e7bVar4.l, Boolean.TRUE);
                                                                    g7bVar3.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar4.f.document;
                                                                    String str2 = e7bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var2 = e7bVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var3 = g7bVar22.e0;
                                                    if (rq3Var3 != null) {
                                                        rq3Var3.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar4 = e7bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            g7b g7bVar3 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar4.f.document;
                                                                    String str = e7bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar4.f.document, e7bVar4.l, Boolean.TRUE);
                                                                    g7bVar3.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar4.f.document;
                                                                    String str2 = e7bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var3 = e7bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final g7b g7bVar3 = this.b;
                                final int i4 = i;
                                final e7b e7bVar4 = e7bVar;
                                hl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final e7b e7bVar32 = e7bVar4;
                                        int i32 = i4;
                                        final g7b g7bVar22 = g7bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var = g7bVar22.e0;
                                                    if (rq3Var != null) {
                                                        rq3Var.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var = e7bVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    qu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    qu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    rq3 rq3Var2 = g7bVar22.e0;
                                                    if (rq3Var2 != null) {
                                                        rq3Var2.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var2 = e7bVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var3 = g7bVar22.e0;
                                                    if (rq3Var3 != null) {
                                                        rq3Var3.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var3 = e7bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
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
            } else if (e7bVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = e7bVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(e7bVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) {
                    public final g7b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final g7b g7bVar = this.b;
                                final int i2 = i;
                                final e7b e7bVar2 = e7bVar;
                                hl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final e7b e7bVar32 = e7bVar2;
                                        int i32 = i2;
                                        final g7b g7bVar22 = g7bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var = g7bVar22.e0;
                                                    if (rq3Var != null) {
                                                        rq3Var.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var = e7bVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    qu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    qu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    rq3 rq3Var2 = g7bVar22.e0;
                                                    if (rq3Var2 != null) {
                                                        rq3Var2.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var2 = e7bVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var3 = g7bVar22.e0;
                                                    if (rq3Var3 != null) {
                                                        rq3Var3.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var3 = e7bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final g7b g7bVar2 = this.b;
                                final int i3 = i;
                                final e7b e7bVar3 = e7bVar;
                                hl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final e7b e7bVar32 = e7bVar3;
                                        int i32 = i3;
                                        final g7b g7bVar22 = g7bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var = g7bVar22.e0;
                                                    if (rq3Var != null) {
                                                        rq3Var.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var = e7bVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    qu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    qu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    rq3 rq3Var2 = g7bVar22.e0;
                                                    if (rq3Var2 != null) {
                                                        rq3Var2.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var2 = e7bVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var3 = g7bVar22.e0;
                                                    if (rq3Var3 != null) {
                                                        rq3Var3.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var3 = e7bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final g7b g7bVar3 = this.b;
                                final int i4 = i;
                                final e7b e7bVar4 = e7bVar;
                                hl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final e7b e7bVar32 = e7bVar4;
                                        int i32 = i4;
                                        final g7b g7bVar22 = g7bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var = g7bVar22.e0;
                                                    if (rq3Var != null) {
                                                        rq3Var.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var = e7bVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    qu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    qu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    rq3 rq3Var2 = g7bVar22.e0;
                                                    if (rq3Var2 != null) {
                                                        rq3Var2.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var2 = e7bVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var3 = g7bVar22.e0;
                                                    if (rq3Var3 != null) {
                                                        rq3Var3.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var3 = e7bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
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
            } else if (e7bVar.h) {
                i();
                lq7.f(i).m(lq7.t3, Boolean.FALSE);
                hl.e3(new lqa(e7bVar, (byte) 21), 350L);
                ux1 ux1Var = e7bVar.n;
                if (ux1Var != null) {
                    ux1Var.a(Boolean.TRUE);
                }
            } else if (e7bVar.i != 0) {
                kba.B(i).t0(e7bVar.f.document, null, e7bVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                rq3 rq3Var = this.e0;
                if (rq3Var != null) {
                    rq3Var.setProgress(1.0f);
                }
                hl.e3(new yg7(this, i, (byte) 19), 450L);
                ux1 ux1Var2 = e7bVar.n;
                if (ux1Var2 != null) {
                    ux1Var2.a(Boolean.TRUE);
                    e7bVar.n = null;
                }
            } else if (e7bVar.j != null) {
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                tL_stickers_addStickerToSet.stickerset = qu6.b0(e7bVar.j);
                tL_stickers_addStickerToSet.sticker = e7bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) {
                    public final g7b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final g7b g7bVar = this.b;
                                final int i2 = i;
                                final e7b e7bVar2 = e7bVar;
                                hl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final e7b e7bVar32 = e7bVar2;
                                        int i32 = i2;
                                        final g7b g7bVar22 = g7bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var2 = g7bVar22.e0;
                                                    if (rq3Var2 != null) {
                                                        rq3Var2.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var3 = e7bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    qu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    qu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    rq3 rq3Var22 = g7bVar22.e0;
                                                    if (rq3Var22 != null) {
                                                        rq3Var22.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var22 = e7bVar32.n;
                                                if (ux1Var22 != null) {
                                                    ux1Var22.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var3 = g7bVar22.e0;
                                                    if (rq3Var3 != null) {
                                                        rq3Var3.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var32 = e7bVar32.n;
                                                if (ux1Var32 != null) {
                                                    ux1Var32.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final g7b g7bVar2 = this.b;
                                final int i3 = i;
                                final e7b e7bVar3 = e7bVar;
                                hl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final e7b e7bVar32 = e7bVar3;
                                        int i32 = i3;
                                        final g7b g7bVar22 = g7bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var2 = g7bVar22.e0;
                                                    if (rq3Var2 != null) {
                                                        rq3Var2.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var3 = e7bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    qu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    qu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    rq3 rq3Var22 = g7bVar22.e0;
                                                    if (rq3Var22 != null) {
                                                        rq3Var22.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var22 = e7bVar32.n;
                                                if (ux1Var22 != null) {
                                                    ux1Var22.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var3 = g7bVar22.e0;
                                                    if (rq3Var3 != null) {
                                                        rq3Var3.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var32 = e7bVar32.n;
                                                if (ux1Var32 != null) {
                                                    ux1Var32.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final g7b g7bVar3 = this.b;
                                final int i4 = i;
                                final e7b e7bVar4 = e7bVar;
                                hl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final e7b e7bVar32 = e7bVar4;
                                        int i32 = i4;
                                        final g7b g7bVar22 = g7bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var2 = g7bVar22.e0;
                                                    if (rq3Var2 != null) {
                                                        rq3Var2.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var3 = e7bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    qu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    qu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    rq3 rq3Var22 = g7bVar22.e0;
                                                    if (rq3Var22 != null) {
                                                        rq3Var22.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var22 = e7bVar32.n;
                                                if (ux1Var22 != null) {
                                                    ux1Var22.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    qu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!qu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        qu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    rq3 rq3Var3 = g7bVar22.e0;
                                                    if (rq3Var3 != null) {
                                                        rq3Var3.setProgress(1.0f);
                                                    }
                                                    hl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            e7b e7bVar42 = e7bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            g7b g7bVar32 = g7bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    lq7 f = lq7.f(wec.t0);
                                                                    TLRPC.Document document = e7bVar42.f.document;
                                                                    String str = e7bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    g7bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    lq7.f(wec.t0).m(217, Boolean.FALSE, tLObject32, e7bVar42.f.document, e7bVar42.l, Boolean.TRUE);
                                                                    g7bVar32.i();
                                                                    return;
                                                                default:
                                                                    lq7 f2 = lq7.f(wec.t0);
                                                                    TLRPC.Document document2 = e7bVar42.f.document;
                                                                    String str2 = e7bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    g7bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    g7bVar22.n(tL_error2);
                                                    g7bVar22.i();
                                                }
                                                ux1 ux1Var32 = e7bVar32.n;
                                                if (ux1Var32 != null) {
                                                    ux1Var32.a(Boolean.valueOf(z));
                                                    e7bVar32.n = null;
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
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.O = null;
        }
        this.J = null;
        if (this.I != null) {
            int i = 0;
            while (true) {
                d7b[] d7bVarArr = this.I;
                if (i >= d7bVarArr.length) {
                    break;
                }
                d7b d7bVar = d7bVarArr[i];
                if (d7bVar != null) {
                    d7bVar.h();
                }
                i++;
            }
            this.I = null;
        }
        this.E = false;
        this.y = false;
        this.M = false;
        this.N.setAlpha(0.0f);
        this.N.setScaleX(0.3f);
        this.N.setScaleY(0.3f);
        e7b e7bVar = this.a0;
        if (e7bVar != null) {
            if (!e7bVar.o) {
                e7bVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e7b e7bVar;
        if (i == lq7.U1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            e7b e7bVar2 = this.a0;
            if (e7bVar2 != null && str.equalsIgnoreCase(e7bVar2.b)) {
                e7b e7bVar3 = this.a0;
                e7bVar3.g = inputFile;
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = e7bVar3.g;
                if (e7bVar3.s != null) {
                    tL_inputMediaUploadedDocument.mime_type = "video/webm";
                } else {
                    tL_inputMediaUploadedDocument.mime_type = "image/webp";
                }
                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                tL_documentAttributeSticker.alt = e7bVar3.c;
                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
                ConnectionsManager.getInstance(wec.t0).sendRequest(tL_messages_uploadMedia, new bwa(this, e7bVar3, (byte) 5), 2);
            }
        } else if (i == lq7.W1) {
            String str2 = (String) objArr[0];
            e7b e7bVar4 = this.a0;
            if (e7bVar4 != null && str2.equalsIgnoreCase(e7bVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    e7b e7bVar5 = this.a0;
                    e7bVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, e7bVar5.u);
                    rq3 rq3Var = this.e0;
                    if (rq3Var != null) {
                        rq3Var.setProgress(this.a0.b());
                    }
                }
            }
        } else if (i == lq7.V1) {
            String str3 = (String) objArr[0];
            e7b e7bVar6 = this.a0;
            if (e7bVar6 != null && str3.equalsIgnoreCase(e7bVar6.b)) {
                i();
            }
        } else if (i == lq7.a2) {
            e7b e7bVar7 = this.a0;
            if (e7bVar7 != null && objArr[0] == e7bVar7.r) {
                zc4.H(wec.t0).i0(false, 67108864, this.a0.b, true);
            }
        } else if (i == lq7.b2) {
            e7b e7bVar8 = this.a0;
            if (e7bVar8 != null && objArr[0] == e7bVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.a0.r.r0.X = true;
                zc4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
                e7b e7bVar9 = this.a0;
                e7bVar9.t = Math.max(e7bVar9.t, floatValue);
                rq3 rq3Var2 = this.e0;
                if (rq3Var2 != null) {
                    rq3Var2.setProgress(this.a0.b());
                }
            }
        } else if (i == lq7.c2 && (e7bVar = this.a0) != null && objArr[0] == e7bVar.r) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g7b.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        d7b d7bVar = this.F;
        if (d7bVar != null) {
            this.L = bitmap;
            if (d7bVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                d7b d7bVar2 = this.F;
                if (d7bVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    d7b d7bVar3 = this.F;
                    matrix.postRotate(d7bVar3.c, d7bVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
                    d7b d7bVar4 = this.F;
                    if ((d7bVar4.c / 90) % 2 != 0) {
                        float height = (d7bVar4.e().getHeight() - this.F.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.F.d().getHeight(), bitmap.getHeight() / this.F.d().getWidth());
                    canvas.drawBitmap(this.F.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(d7bVar2.d(), (Rect) null, rect, paint);
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void g() {
        this.b.e(false, 0.0f);
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.O = null;
        }
        setOnClickListener(null);
        setClickable(false);
        TextView textView = this.N;
        textView.animate().cancel();
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(v43.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.Q;
    }

    public float getSegmentBorderImageWidth() {
        return this.P;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        d7b d7bVar;
        if (this.M && (d7bVar = this.F) != null) {
            return d7bVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public frb getThanosEffect() {
        if (!frb.c()) {
            return null;
        }
        if (this.T == null) {
            frb frbVar = new frb(getContext(), new x6b(this, (byte) 0));
            this.T = frbVar;
            addView(frbVar, rwe.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        boolean z3;
        float d;
        mm mmVar = this.c;
        mmVar.a = viewGroup;
        boolean z4 = this.j0;
        if (z4 || mmVar.c > 0.0f) {
            if (viewGroup == null) {
                d = 1.0f;
            } else {
                if (z4 && !z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d = mmVar.d(z3);
            }
            d7b[] d7bVarArr = this.I;
            if (d7bVarArr != null) {
                for (d7b d7bVar : d7bVarArr) {
                    if (d7bVar != null && d7bVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            d7bVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        rq3 rq3Var = this.e0;
        if (rq3Var != null) {
            rq3Var.a();
            this.e0 = null;
        }
    }

    public final d7b j(float f, float f2) {
        int width;
        int height;
        if (this.J != null) {
            int i = 0;
            while (true) {
                d7b[] d7bVarArr = this.I;
                if (i < d7bVarArr.length) {
                    d7b d7bVar = d7bVarArr[i];
                    if (d7bVar != null) {
                        int i2 = (d7bVar.c / 90) % 2;
                        Bitmap bitmap = this.J;
                        if (i2 != 0) {
                            width = bitmap.getHeight();
                            height = this.J.getWidth();
                        } else {
                            width = bitmap.getWidth();
                            height = this.J.getHeight();
                        }
                        RectF rectF = hl.P;
                        RectF rectF2 = this.I[i].i;
                        float f3 = width;
                        float f4 = this.g0;
                        float f5 = height;
                        float f6 = this.h0;
                        rectF.set((rectF2.left / f3) * f4, (rectF2.top / f5) * f6, (rectF2.right / f3) * f4, (rectF2.bottom / f5) * f6);
                        this.f0.mapRect(rectF);
                        if (rectF.contains(f, f2)) {
                            return d7bVar;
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
        d7b[] d7bVarArr = this.I;
        if (d7bVarArr != null) {
            for (d7b d7bVar : d7bVarArr) {
                if (d7bVar != null && (bitmap = d7bVar.e) != null) {
                    bitmap.recycle();
                    d7bVar.e = null;
                    Bitmap bitmap2 = d7bVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        d7bVar.g = null;
                    }
                    d(d7bVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, ld8 ld8Var) {
        int i4;
        int i5;
        dl7 dl7Var;
        if (i2 <= 0) {
            i4 = hl.q.x;
        } else {
            i4 = i2;
        }
        if (i3 <= 0) {
            i5 = hl.q.y;
        } else {
            i5 = i3;
        }
        this.U = i4;
        this.V = i5;
        if (!this.E && !this.y && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            this.J = bitmap;
            this.K = i;
            this.d0 = null;
            j61 j61Var = new j61(this, i, ld8Var, (byte) 5);
            this.y = true;
            j00 j00Var = new j00();
            j00Var.b = true;
            j00Var.c = true;
            rwd a = f4f.a(new bib(j00Var));
            if (o34.l(getContext()).h()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.J;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, xrb.Hm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                j61Var.a(arrayList);
                return;
            }
            ms5 a2 = ms5.a(i, bitmap);
            a.c(a2).addOnSuccessListener(new bna(j61Var, (byte) 12)).addOnFailureListener(new eg(this, bitmap, i, ld8Var, j61Var));
            if (this.d0 == null) {
                oo5 oo5Var = oo5.b;
                r0f.i(oo5Var, "options cannot be null");
                synchronized (dl7.class) {
                    dl7Var = (dl7) ui7.c().a(dl7.class);
                }
                k09 k09Var = (k09) dl7Var.a.get(oo5.class);
                r0f.h(k09Var);
                qwd qwdVar = (qwd) k09Var.get();
                qwdVar.getClass();
                fdf fdfVar = qwdVar.c;
                ?? obj2 = new Object();
                obj2.c = a2f.TYPE_THIN;
                irb.c(1, new fd1(fdfVar, new qx((ep) obj2, 1), l2f.ON_DEVICE_IMAGE_LABEL_CREATE, fdfVar.b(), (byte) 3));
                new no5((zk6) qwdVar.a.c(oo5Var), (Executor) qwdVar.b.a.get(), new l94("vision.ica", 1L)).c(a2).addOnSuccessListener(new bna(this, (byte) 13)).addOnFailureListener(new qja((byte) 12));
            }
            ArrayList arrayList2 = qu6.d0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                bw3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
            }
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error != null && !"PACK_TITLE_INVALID".equals(tL_error.text)) {
            new e31((FrameLayout) getParent(), this.b0).t(tL_error.text, null).j();
        }
    }

    public final void o() {
        Path path = this.l0;
        if (path == null) {
            this.l0 = new Path();
        } else {
            path.rewind();
        }
        if (this.m0 == null) {
            this.m0 = new Path();
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.m0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.l0.addPath(this.m0, this.k0);
        this.l0.computeBounds(this.n0, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.a).b(this, lq7.U1);
        lq7.f(this.a).b(this, lq7.W1);
        lq7.f(this.a).b(this, lq7.V1);
        lq7.f(this.a).b(this, lq7.c2);
        lq7.f(this.a).b(this, lq7.a2);
        lq7.f(this.a).b(this, lq7.b2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            lq7.f(i).n(this, lq7.U1);
            lq7.f(this.a).n(this, lq7.W1);
            lq7.f(this.a).n(this, lq7.V1);
            lq7.f(this.a).n(this, lq7.c2);
            lq7.f(this.a).n(this, lq7.a2);
            lq7.f(this.a).n(this, lq7.b2);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = hl.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = hl.P;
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
        rectF.inset(hl.M(-1.0f), hl.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.N.setTranslationY(-((getMeasuredWidth() / 2.0f) + hl.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.q0;
            arrayList.clear();
            if (this.j0) {
                Rect rect = this.r0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, hl.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final nic nicVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final ux1 ux1Var, final c cVar) {
        hl.e3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                e7b e7bVar;
                g7b g7bVar = g7b.this;
                ux1 ux1Var2 = ux1Var;
                if (ux1Var2 != null && (e7bVar = g7bVar.a0) != null && e7bVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    e7b e7bVar2 = g7bVar.a0;
                    if (e7bVar2 != null) {
                        e7bVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    g7bVar.a0 = obj;
                }
                e7b e7bVar3 = g7bVar.a0;
                e7bVar3.c = str2;
                String str4 = str;
                e7bVar3.b = str4;
                e7bVar3.a = str4;
                e7bVar3.d = charSequence;
                e7bVar3.h = z;
                e7bVar3.i = j;
                e7bVar3.j = stickerSet;
                e7bVar3.k = document;
                nic nicVar2 = nicVar;
                e7bVar3.s = nicVar2;
                e7bVar3.l = str3;
                e7bVar3.n = ux1Var2;
                e7bVar3.m = cVar;
                ArrayList arrayList = e7bVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    e7bVar3.p.add(new File(e7bVar3.b));
                }
                if (!TextUtils.isEmpty(e7bVar3.a) && !TextUtils.equals(e7bVar3.a, e7bVar3.b)) {
                    arrayList.add(new File(e7bVar3.a));
                }
                if (!TextUtils.isEmpty(e7bVar3.l)) {
                    arrayList.add(new File(e7bVar3.l));
                }
                if (!z2) {
                    g7bVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        e7b e7bVar4 = g7bVar.a0;
                        e7bVar4.e = qu6.c0(document3, e7bVar4.c);
                        g7bVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = g7bVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        g7bVar.b();
                    } else if (nicVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        e7b e7bVar5 = g7bVar.a0;
                        String absolutePath = zbb.w(wec.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        e7bVar5.b = absolutePath;
                        g7bVar.a0.r = new a77(wec.t0, tL_message, null, false, false);
                        g7bVar.a0.r.r0 = nicVar2;
                        MediaController.z().j0(g7bVar.a0.r, false, false, false);
                    } else {
                        zc4.H(g7bVar.a).i0(false, 67108864, str4, true);
                    }
                }
                if (ux1Var2 == null) {
                    rq3 rq3Var = g7bVar.e0;
                    if (rq3Var == null) {
                        rq3Var = new rq3(g7bVar.getContext(), xd6.M0(2131746640, null));
                        g7bVar.e0 = rq3Var;
                    }
                    rq3Var.setOnCancelListener(new x6b(g7bVar, (byte) 1));
                    if (g7bVar.e0.getParent() == null) {
                        g7bVar.addView(g7bVar.e0, rwe.e(-1, -1, 17));
                    }
                    rq3 rq3Var2 = g7bVar.e0;
                    rq3Var2.F = true;
                    rq3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = lq7.b2;
            int i4 = lq7.a2;
            int i5 = lq7.c2;
            int i6 = lq7.V1;
            int i7 = lq7.W1;
            int i8 = lq7.U1;
            if (i2 >= 0 && isAttachedToWindow()) {
                lq7.f(this.a).n(this, i8);
                lq7.f(this.a).n(this, i7);
                lq7.f(this.a).n(this, i6);
                lq7.f(this.a).n(this, i5);
                lq7.f(this.a).n(this, i4);
                lq7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                lq7.f(this.a).b(this, i8);
                lq7.f(this.a).b(this, i7);
                lq7.f(this.a).b(this, i6);
                lq7.f(this.a).b(this, i5);
                lq7.f(this.a).b(this, i4);
                lq7.f(this.a).b(this, i3);
            }
        }
    }

    public void setOutlineVisible(boolean z) {
        float f;
        if (this.j0 != z) {
            this.j0 = z;
            ViewPropertyAnimator animate = this.i0.animate();
            float f2 = 0.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (!z) {
                f2 = hl.M(-18.0f);
            }
            alpha.translationX(f2).setInterpolator(v43.h).setDuration(320L).start();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ArrayList arrayList = this.q0;
                arrayList.clear();
                if (this.j0) {
                    Rect rect = this.r0;
                    arrayList.add(rect);
                    int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, hl.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
                }
                setSystemGestureExclusionRects(arrayList);
            }
        }
    }

    public void setOutlineWidth(float f) {
        this.G = f;
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public void setStickerCutOutBtn(q6b q6bVar) {
        this.c0 = q6bVar;
    }
}
