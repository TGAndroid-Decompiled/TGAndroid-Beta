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
public final class e9b extends FrameLayout implements zr7 {
    public volatile boolean E;
    public b9b F;
    public float G;
    public boolean H;
    public b9b[] I;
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
    public etb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public c9b a0;
    public final tm b;
    public final rtb b0;
    public final tm c;
    public o8b c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public fs3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final e28 i0;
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

    public e9b(ContextThemeWrapper contextThemeWrapper, rtb rtbVar) {
        super(contextThemeWrapper);
        this.a = -1;
        j63 j63Var = j63.h;
        this.b = new tm(0.0f, (View) null, 0L, 420L, j63Var);
        this.c = new tm(0.0f, (View) null, 0L, 420L, j63Var);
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
        this.b0 = rtbVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(ol.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{ol.M(5.0f), ol.M(10.0f)}, 0.5f));
        paint.setShadowLayer(ol.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(140);
        TextView textView = new TextView(contextThemeWrapper);
        this.N = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, sye.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(ol.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(ol.M(20.0f)));
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(ol.M(4.0f), blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(ol.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(ol.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(ol.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        e28 e28Var = new e28(contextThemeWrapper);
        this.i0 = e28Var;
        e28Var.setAlpha(0.0f);
        e28Var.setTranslationX(-ol.M(18.0f));
        e28Var.b(0.33f, 10.0f);
        e28Var.setBrushWeight(this.G);
        e28Var.setValueOverride(new xc9(this, (byte) 12));
        e28Var.setTranslationX(-ol.M(18.0f));
        e28Var.setAlpha(0.0f);
        addView(e28Var, sye.c(-1.0f, -1));
    }

    public static void d(b9b b9bVar, int i, int i2) {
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
        int width = b9bVar.e().getWidth();
        int height = b9bVar.e().getHeight();
        float max = Math.max(width, height);
        if (lka.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((b9bVar.c / 90) % 2 != 0) {
            width = b9bVar.e().getHeight();
            height = b9bVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (b9bVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(b9bVar.c, b9bVar.e().getWidth() / 2.0f, b9bVar.d.getHeight() / 2.0f);
            if ((b9bVar.c / 90) % 2 != 0) {
                float height2 = (b9bVar.e().getHeight() - b9bVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(b9bVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(b9bVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        a9b a9bVar = null;
        a9b a9bVar2 = null;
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
                    a9bVar2 = new a9b(min, width3, width2);
                }
                if (a9bVar == null && z9 && iArr[i6] != 0) {
                    a9bVar = new a9b(min, width3, width2);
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
                    a9bVar2 = new a9b(min, width3, width2);
                }
                if (a9bVar != null) {
                    arrayList.add(a9bVar);
                }
                if (a9bVar2 != null) {
                    arrayList2.add(a9bVar2);
                }
                a9bVar = null;
                a9bVar2 = null;
            }
            if (z10 && z6) {
                a9bVar = new a9b(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        a9b a9bVar3 = null;
        a9b a9bVar4 = null;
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
                    a9bVar4 = new a9b(min, height4, height5);
                }
                if (a9bVar3 == null && z5 && iArr[width5] != 0) {
                    a9bVar3 = new a9b(min, height4, height5);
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
                    a9bVar4 = new a9b(min, height4, height5);
                }
                if (a9bVar3 != null) {
                    arrayList3.add(a9bVar3);
                }
                if (a9bVar4 != null) {
                    arrayList4.add(a9bVar4);
                }
                a9bVar3 = null;
                a9bVar4 = null;
            }
            if (z3 && z) {
                a9bVar3 = new a9b(min, height4, height5);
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
            a9b a9bVar5 = (a9b) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) a9bVar5).x, ((Point) a9bVar5).y);
            } else {
                path.lineTo(((Point) a9bVar5).x, ((Point) a9bVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                a9b a9bVar6 = (a9b) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) a9bVar6).x, ((Point) a9bVar6).y);
                } else {
                    path2.lineTo(((Point) a9bVar6).x, ((Point) a9bVar6).y);
                }
                i9 += 2;
            } else {
                b9b.a(b9bVar).reset();
                b9b.a(b9bVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                b9bVar.j = f10 * min2;
                b9bVar.k = f13 * min2;
                b9b.a(b9bVar).offset((-b9bVar.j) / f11, (-b9bVar.k) / f11);
                b9bVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((a9b) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            a9b a9bVar = (a9b) arrayList.get(i - 1);
            a9b a9bVar2 = (a9b) arrayList.get(i);
            i++;
            a9b a9bVar3 = (a9b) arrayList.get(i);
            int i2 = ((Point) a9bVar2).x;
            int i3 = ((Point) a9bVar).x;
            int i4 = ((Point) a9bVar3).y;
            int i5 = ((Point) a9bVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) a9bVar3).x - i3) * (((Point) a9bVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(a9bVar2);
            }
        }
        arrayList2.add((a9b) z00.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final c9b c9bVar = this.a0;
        if (c9bVar != null) {
            final int i = xgc.t0;
            c9bVar.o = true;
            if (c9bVar.m != null) {
                i();
                c9bVar.m.a(c9bVar.b, c9bVar.e.document);
                ol.e3(new gya((byte) 3), 250L);
            } else if (c9bVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = gw6.c0(c9bVar.k, c9bVar.c).document;
                tL_stickers_replaceSticker.new_sticker = c9bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) {
                    public final e9b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final e9b e9bVar = this.b;
                                final int i2 = i;
                                final c9b c9bVar2 = c9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final c9b c9bVar3 = c9bVar2;
                                        int i3 = i2;
                                        final e9b e9bVar2 = e9bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    gw6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!gw6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        gw6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = e9bVar2.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar4 = c9bVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            e9b e9bVar3 = e9bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar4.f.document;
                                                                    String str = c9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject3, document, str, bool);
                                                                    e9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject3, c9bVar4.f.document, c9bVar4.l, Boolean.TRUE);
                                                                    e9bVar3.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar4.f.document;
                                                                    String str2 = c9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject3, document2, str2, bool2);
                                                                    e9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar2.n(tL_error2);
                                                    e9bVar2.i();
                                                }
                                                ty1 ty1Var = c9bVar3.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    c9bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    gw6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    gw6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = e9bVar2.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar4 = c9bVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            e9b e9bVar3 = e9bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar4.f.document;
                                                                    String str = c9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar4.f.document, c9bVar4.l, Boolean.TRUE);
                                                                    e9bVar3.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar4.f.document;
                                                                    String str2 = c9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e9bVar2.n(tL_error2);
                                                    e9bVar2.i();
                                                }
                                                ty1 ty1Var2 = c9bVar3.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    c9bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    gw6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!gw6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        gw6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = e9bVar2.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar4 = c9bVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            e9b e9bVar3 = e9bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar4.f.document;
                                                                    String str = c9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar4.f.document, c9bVar4.l, Boolean.TRUE);
                                                                    e9bVar3.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar4.f.document;
                                                                    String str2 = c9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar2.n(tL_error2);
                                                    e9bVar2.i();
                                                }
                                                ty1 ty1Var3 = c9bVar3.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    c9bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final e9b e9bVar2 = this.b;
                                final int i3 = i;
                                final c9b c9bVar3 = c9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final c9b c9bVar32 = c9bVar3;
                                        int i32 = i3;
                                        final e9b e9bVar22 = e9bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = e9bVar22.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar4 = c9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e9b e9bVar3 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar4.f.document;
                                                                    String str = c9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar4.f.document, c9bVar4.l, Boolean.TRUE);
                                                                    e9bVar3.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar4.f.document;
                                                                    String str2 = c9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var = c9bVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    gw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    gw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = e9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar4 = c9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e9b e9bVar3 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar4.f.document;
                                                                    String str = c9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar4.f.document, c9bVar4.l, Boolean.TRUE);
                                                                    e9bVar3.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar4.f.document;
                                                                    String str2 = c9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var2 = c9bVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = e9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar4 = c9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e9b e9bVar3 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar4.f.document;
                                                                    String str = c9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar4.f.document, c9bVar4.l, Boolean.TRUE);
                                                                    e9bVar3.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar4.f.document;
                                                                    String str2 = c9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var3 = c9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final e9b e9bVar3 = this.b;
                                final int i4 = i;
                                final c9b c9bVar4 = c9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final c9b c9bVar32 = c9bVar4;
                                        int i32 = i4;
                                        final e9b e9bVar22 = e9bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = e9bVar22.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var = c9bVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    gw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    gw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = e9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var2 = c9bVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = e9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var3 = c9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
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
            } else if (c9bVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = c9bVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(c9bVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) {
                    public final e9b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final e9b e9bVar = this.b;
                                final int i2 = i;
                                final c9b c9bVar2 = c9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final c9b c9bVar32 = c9bVar2;
                                        int i32 = i2;
                                        final e9b e9bVar22 = e9bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = e9bVar22.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var = c9bVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    gw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    gw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = e9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var2 = c9bVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = e9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var3 = c9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final e9b e9bVar2 = this.b;
                                final int i3 = i;
                                final c9b c9bVar3 = c9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final c9b c9bVar32 = c9bVar3;
                                        int i32 = i3;
                                        final e9b e9bVar22 = e9bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = e9bVar22.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var = c9bVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    gw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    gw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = e9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var2 = c9bVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = e9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var3 = c9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final e9b e9bVar3 = this.b;
                                final int i4 = i;
                                final c9b c9bVar4 = c9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final c9b c9bVar32 = c9bVar4;
                                        int i32 = i4;
                                        final e9b e9bVar22 = e9bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = e9bVar22.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var = c9bVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    gw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    gw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = e9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var2 = c9bVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = e9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var3 = c9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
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
            } else if (c9bVar.h) {
                i();
                ds7.f(i).m(ds7.t3, Boolean.FALSE);
                ol.e3(new eoa(c9bVar, (byte) 23), 350L);
                ty1 ty1Var = c9bVar.n;
                if (ty1Var != null) {
                    ty1Var.a(Boolean.TRUE);
                }
            } else if (c9bVar.i != 0) {
                cda.B(i).t0(c9bVar.f.document, null, c9bVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                fs3 fs3Var = this.e0;
                if (fs3Var != null) {
                    fs3Var.setProgress(1.0f);
                }
                ol.e3(new mi7(this, i, (byte) 21), 450L);
                ty1 ty1Var2 = c9bVar.n;
                if (ty1Var2 != null) {
                    ty1Var2.a(Boolean.TRUE);
                    c9bVar.n = null;
                }
            } else if (c9bVar.j != null) {
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                tL_stickers_addStickerToSet.stickerset = gw6.b0(c9bVar.j);
                tL_stickers_addStickerToSet.sticker = c9bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) {
                    public final e9b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final e9b e9bVar = this.b;
                                final int i2 = i;
                                final c9b c9bVar2 = c9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final c9b c9bVar32 = c9bVar2;
                                        int i32 = i2;
                                        final e9b e9bVar22 = e9bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var2 = e9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var3 = c9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    gw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    gw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var22 = e9bVar22.e0;
                                                    if (fs3Var22 != null) {
                                                        fs3Var22.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var22 = c9bVar32.n;
                                                if (ty1Var22 != null) {
                                                    ty1Var22.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = e9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var32 = c9bVar32.n;
                                                if (ty1Var32 != null) {
                                                    ty1Var32.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final e9b e9bVar2 = this.b;
                                final int i3 = i;
                                final c9b c9bVar3 = c9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final c9b c9bVar32 = c9bVar3;
                                        int i32 = i3;
                                        final e9b e9bVar22 = e9bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var2 = e9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var3 = c9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    gw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    gw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var22 = e9bVar22.e0;
                                                    if (fs3Var22 != null) {
                                                        fs3Var22.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var22 = c9bVar32.n;
                                                if (ty1Var22 != null) {
                                                    ty1Var22.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = e9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var32 = c9bVar32.n;
                                                if (ty1Var32 != null) {
                                                    ty1Var32.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final e9b e9bVar3 = this.b;
                                final int i4 = i;
                                final c9b c9bVar4 = c9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final c9b c9bVar32 = c9bVar4;
                                        int i32 = i4;
                                        final e9b e9bVar22 = e9bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var2 = e9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var3 = c9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    gw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    gw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var22 = e9bVar22.e0;
                                                    if (fs3Var22 != null) {
                                                        fs3Var22.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var22 = c9bVar32.n;
                                                if (ty1Var22 != null) {
                                                    ty1Var22.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    gw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!gw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        gw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = e9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            c9b c9bVar42 = c9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e9b e9bVar32 = e9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ds7 f = ds7.f(xgc.t0);
                                                                    TLRPC.Document document = c9bVar42.f.document;
                                                                    String str = c9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    e9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ds7.f(xgc.t0).m(217, Boolean.FALSE, tLObject32, c9bVar42.f.document, c9bVar42.l, Boolean.TRUE);
                                                                    e9bVar32.i();
                                                                    return;
                                                                default:
                                                                    ds7 f2 = ds7.f(xgc.t0);
                                                                    TLRPC.Document document2 = c9bVar42.f.document;
                                                                    String str2 = c9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    e9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e9bVar22.n(tL_error2);
                                                    e9bVar22.i();
                                                }
                                                ty1 ty1Var32 = c9bVar32.n;
                                                if (ty1Var32 != null) {
                                                    ty1Var32.a(Boolean.valueOf(z));
                                                    c9bVar32.n = null;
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
                b9b[] b9bVarArr = this.I;
                if (i >= b9bVarArr.length) {
                    break;
                }
                b9b b9bVar = b9bVarArr[i];
                if (b9bVar != null) {
                    b9bVar.h();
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
        c9b c9bVar = this.a0;
        if (c9bVar != null) {
            if (!c9bVar.o) {
                c9bVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        c9b c9bVar;
        if (i == ds7.U1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            c9b c9bVar2 = this.a0;
            if (c9bVar2 != null && str.equalsIgnoreCase(c9bVar2.b)) {
                c9b c9bVar3 = this.a0;
                c9bVar3.g = inputFile;
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = c9bVar3.g;
                if (c9bVar3.s != null) {
                    tL_inputMediaUploadedDocument.mime_type = "video/webm";
                } else {
                    tL_inputMediaUploadedDocument.mime_type = "image/webp";
                }
                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                tL_documentAttributeSticker.alt = c9bVar3.c;
                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
                ConnectionsManager.getInstance(xgc.t0).sendRequest(tL_messages_uploadMedia, new yxa(this, c9bVar3, (byte) 5), 2);
            }
        } else if (i == ds7.W1) {
            String str2 = (String) objArr[0];
            c9b c9bVar4 = this.a0;
            if (c9bVar4 != null && str2.equalsIgnoreCase(c9bVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    c9b c9bVar5 = this.a0;
                    c9bVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, c9bVar5.u);
                    fs3 fs3Var = this.e0;
                    if (fs3Var != null) {
                        fs3Var.setProgress(this.a0.b());
                    }
                }
            }
        } else if (i == ds7.V1) {
            String str3 = (String) objArr[0];
            c9b c9bVar6 = this.a0;
            if (c9bVar6 != null && str3.equalsIgnoreCase(c9bVar6.b)) {
                i();
            }
        } else if (i == ds7.a2) {
            c9b c9bVar7 = this.a0;
            if (c9bVar7 != null && objArr[0] == c9bVar7.r) {
                pe4.H(xgc.t0).j0(false, 67108864, this.a0.b, true);
            }
        } else if (i == ds7.b2) {
            c9b c9bVar8 = this.a0;
            if (c9bVar8 != null && objArr[0] == c9bVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.a0.r.r0.X = true;
                pe4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
                c9b c9bVar9 = this.a0;
                c9bVar9.t = Math.max(c9bVar9.t, floatValue);
                fs3 fs3Var2 = this.e0;
                if (fs3Var2 != null) {
                    fs3Var2.setProgress(this.a0.b());
                }
            }
        } else if (i == ds7.c2 && (c9bVar = this.a0) != null && objArr[0] == c9bVar.r) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9b.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        b9b b9bVar = this.F;
        if (b9bVar != null) {
            this.L = bitmap;
            if (b9bVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                b9b b9bVar2 = this.F;
                if (b9bVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    b9b b9bVar3 = this.F;
                    matrix.postRotate(b9bVar3.c, b9bVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
                    b9b b9bVar4 = this.F;
                    if ((b9bVar4.c / 90) % 2 != 0) {
                        float height = (b9bVar4.e().getHeight() - this.F.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.F.d().getHeight(), bitmap.getHeight() / this.F.d().getWidth());
                    canvas.drawBitmap(this.F.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(b9bVar2.d(), (Rect) null, rect, paint);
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
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(j63.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.Q;
    }

    public float getSegmentBorderImageWidth() {
        return this.P;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        b9b b9bVar;
        if (this.M && (b9bVar = this.F) != null) {
            return b9bVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public etb getThanosEffect() {
        if (!etb.c()) {
            return null;
        }
        if (this.T == null) {
            etb etbVar = new etb(getContext(), new v8b(this, (byte) 0));
            this.T = etbVar;
            addView(etbVar, sye.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        boolean z3;
        float d;
        tm tmVar = this.c;
        tmVar.a = viewGroup;
        boolean z4 = this.j0;
        if (z4 || tmVar.c > 0.0f) {
            if (viewGroup == null) {
                d = 1.0f;
            } else {
                if (z4 && !z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d = tmVar.d(z3);
            }
            b9b[] b9bVarArr = this.I;
            if (b9bVarArr != null) {
                for (b9b b9bVar : b9bVarArr) {
                    if (b9bVar != null && b9bVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            b9bVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        fs3 fs3Var = this.e0;
        if (fs3Var != null) {
            fs3Var.a();
            this.e0 = null;
        }
    }

    public final b9b j(float f, float f2) {
        int width;
        int height;
        if (this.J != null) {
            int i = 0;
            while (true) {
                b9b[] b9bVarArr = this.I;
                if (i < b9bVarArr.length) {
                    b9b b9bVar = b9bVarArr[i];
                    if (b9bVar != null) {
                        int i2 = (b9bVar.c / 90) % 2;
                        Bitmap bitmap = this.J;
                        if (i2 != 0) {
                            width = bitmap.getHeight();
                            height = this.J.getWidth();
                        } else {
                            width = bitmap.getWidth();
                            height = this.J.getHeight();
                        }
                        RectF rectF = ol.P;
                        RectF rectF2 = this.I[i].i;
                        float f3 = width;
                        float f4 = this.g0;
                        float f5 = height;
                        float f6 = this.h0;
                        rectF.set((rectF2.left / f3) * f4, (rectF2.top / f5) * f6, (rectF2.right / f3) * f4, (rectF2.bottom / f5) * f6);
                        this.f0.mapRect(rectF);
                        if (rectF.contains(f, f2)) {
                            return b9bVar;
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
        b9b[] b9bVarArr = this.I;
        if (b9bVarArr != null) {
            for (b9b b9bVar : b9bVarArr) {
                if (b9bVar != null && (bitmap = b9bVar.e) != null) {
                    bitmap.recycle();
                    b9bVar.e = null;
                    Bitmap bitmap2 = b9bVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        b9bVar.g = null;
                    }
                    d(b9bVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, ef8 ef8Var) {
        int i4;
        int i5;
        sm7 sm7Var;
        if (i2 <= 0) {
            i4 = ol.q.x;
        } else {
            i4 = i2;
        }
        if (i3 <= 0) {
            i5 = ol.q.y;
        } else {
            i5 = i3;
        }
        this.U = i4;
        this.V = i5;
        if (!this.E && !this.y && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            this.J = bitmap;
            this.K = i;
            this.d0 = null;
            g71 g71Var = new g71(this, i, ef8Var, (byte) 6);
            this.y = true;
            h10 h10Var = new h10();
            h10Var.b = true;
            h10Var.c = true;
            uyd a = h6f.a(new zjb(h10Var));
            if (f54.l(getContext()).h()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.J;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, wtb.Hm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                g71Var.a(arrayList);
                return;
            }
            cu5 a2 = cu5.a(i, bitmap);
            a.c(a2).addOnSuccessListener(new woa(g71Var, (byte) 12)).addOnFailureListener(new lg(this, bitmap, i, ef8Var, g71Var));
            if (this.d0 == null) {
                eq5 eq5Var = eq5.b;
                u2f.i(eq5Var, "options cannot be null");
                synchronized (sm7.class) {
                    sm7Var = (sm7) ok7.c().a(sm7.class);
                }
                e29 e29Var = (e29) sm7Var.a.get(eq5.class);
                u2f.h(e29Var);
                tyd tydVar = (tyd) e29Var.get();
                tydVar.getClass();
                hff hffVar = tydVar.c;
                ?? obj2 = new Object();
                obj2.c = a4f.TYPE_THIN;
                ttb.c(1, new de1(hffVar, new dy((qp) obj2, 1), l4f.ON_DEVICE_IMAGE_LABEL_CREATE, hffVar.b(), (byte) 4));
                new dq5((qm6) tydVar.a.c(eq5Var), (Executor) tydVar.b.a.get(), new ab4("vision.ica", 1L)).c(a2).addOnSuccessListener(new woa(this, (byte) 13)).addOnFailureListener(new bqa((byte) 11));
            }
            ArrayList arrayList2 = gw6.d0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                sx3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
            }
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error != null && !"PACK_TITLE_INVALID".equals(tL_error.text)) {
            new b41((FrameLayout) getParent(), this.b0).t(tL_error.text, null).j();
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
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.m0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.l0.addPath(this.m0, this.k0);
        this.l0.computeBounds(this.n0, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.a).b(this, ds7.U1);
        ds7.f(this.a).b(this, ds7.W1);
        ds7.f(this.a).b(this, ds7.V1);
        ds7.f(this.a).b(this, ds7.c2);
        ds7.f(this.a).b(this, ds7.a2);
        ds7.f(this.a).b(this, ds7.b2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            ds7.f(i).n(this, ds7.U1);
            ds7.f(this.a).n(this, ds7.W1);
            ds7.f(this.a).n(this, ds7.V1);
            ds7.f(this.a).n(this, ds7.c2);
            ds7.f(this.a).n(this, ds7.a2);
            ds7.f(this.a).n(this, ds7.b2);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = ol.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = ol.P;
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
        rectF.inset(ol.M(-1.0f), ol.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.N.setTranslationY(-((getMeasuredWidth() / 2.0f) + ol.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.q0;
            arrayList.clear();
            if (this.j0) {
                Rect rect = this.r0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, ol.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final okc okcVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final ty1 ty1Var, final c cVar) {
        ol.e3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                c9b c9bVar;
                e9b e9bVar = e9b.this;
                ty1 ty1Var2 = ty1Var;
                if (ty1Var2 != null && (c9bVar = e9bVar.a0) != null && c9bVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    c9b c9bVar2 = e9bVar.a0;
                    if (c9bVar2 != null) {
                        c9bVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    e9bVar.a0 = obj;
                }
                c9b c9bVar3 = e9bVar.a0;
                c9bVar3.c = str2;
                String str4 = str;
                c9bVar3.b = str4;
                c9bVar3.a = str4;
                c9bVar3.d = charSequence;
                c9bVar3.h = z;
                c9bVar3.i = j;
                c9bVar3.j = stickerSet;
                c9bVar3.k = document;
                okc okcVar2 = okcVar;
                c9bVar3.s = okcVar2;
                c9bVar3.l = str3;
                c9bVar3.n = ty1Var2;
                c9bVar3.m = cVar;
                ArrayList arrayList = c9bVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    c9bVar3.p.add(new File(c9bVar3.b));
                }
                if (!TextUtils.isEmpty(c9bVar3.a) && !TextUtils.equals(c9bVar3.a, c9bVar3.b)) {
                    arrayList.add(new File(c9bVar3.a));
                }
                if (!TextUtils.isEmpty(c9bVar3.l)) {
                    arrayList.add(new File(c9bVar3.l));
                }
                if (!z2) {
                    e9bVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        c9b c9bVar4 = e9bVar.a0;
                        c9bVar4.e = gw6.c0(document3, c9bVar4.c);
                        e9bVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = e9bVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        e9bVar.b();
                    } else if (okcVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        c9b c9bVar5 = e9bVar.a0;
                        String absolutePath = vdb.w(xgc.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        c9bVar5.b = absolutePath;
                        e9bVar.a0.r = new s87(xgc.t0, tL_message, null, false, false);
                        e9bVar.a0.r.r0 = okcVar2;
                        MediaController.y().i0(e9bVar.a0.r, false, false, false);
                    } else {
                        pe4.H(e9bVar.a).j0(false, 67108864, str4, true);
                    }
                }
                if (ty1Var2 == null) {
                    fs3 fs3Var = e9bVar.e0;
                    if (fs3Var == null) {
                        fs3Var = new fs3(e9bVar.getContext(), of6.M0(2131746635, null));
                        e9bVar.e0 = fs3Var;
                    }
                    fs3Var.setOnCancelListener(new v8b(e9bVar, (byte) 1));
                    if (e9bVar.e0.getParent() == null) {
                        e9bVar.addView(e9bVar.e0, sye.e(-1, -1, 17));
                    }
                    fs3 fs3Var2 = e9bVar.e0;
                    fs3Var2.F = true;
                    fs3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = ds7.b2;
            int i4 = ds7.a2;
            int i5 = ds7.c2;
            int i6 = ds7.V1;
            int i7 = ds7.W1;
            int i8 = ds7.U1;
            if (i2 >= 0 && isAttachedToWindow()) {
                ds7.f(this.a).n(this, i8);
                ds7.f(this.a).n(this, i7);
                ds7.f(this.a).n(this, i6);
                ds7.f(this.a).n(this, i5);
                ds7.f(this.a).n(this, i4);
                ds7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                ds7.f(this.a).b(this, i8);
                ds7.f(this.a).b(this, i7);
                ds7.f(this.a).b(this, i6);
                ds7.f(this.a).b(this, i5);
                ds7.f(this.a).b(this, i4);
                ds7.f(this.a).b(this, i3);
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
                f2 = ol.M(-18.0f);
            }
            alpha.translationX(f2).setInterpolator(j63.h).setDuration(320L).start();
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, ol.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(o8b o8bVar) {
        this.c0 = o8bVar;
    }
}
