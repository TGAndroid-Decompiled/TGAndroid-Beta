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
public final class f9b extends FrameLayout implements as7 {
    public volatile boolean E;
    public c9b F;
    public float G;
    public boolean H;
    public c9b[] I;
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
    public ftb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public d9b a0;
    public final tm b;
    public final stb b0;
    public final tm c;
    public p8b c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public fs3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final f28 i0;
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

    public f9b(ContextThemeWrapper contextThemeWrapper, stb stbVar) {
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
        this.b0 = stbVar;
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
        addView(textView, tye.e(-2, -2, 17));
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
        f28 f28Var = new f28(contextThemeWrapper);
        this.i0 = f28Var;
        f28Var.setAlpha(0.0f);
        f28Var.setTranslationX(-ol.M(18.0f));
        f28Var.b(0.33f, 10.0f);
        f28Var.setBrushWeight(this.G);
        f28Var.setValueOverride(new yc9(this, (byte) 12));
        f28Var.setTranslationX(-ol.M(18.0f));
        f28Var.setAlpha(0.0f);
        addView(f28Var, tye.c(-1.0f, -1));
    }

    public static void d(c9b c9bVar, int i, int i2) {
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
        int width = c9bVar.e().getWidth();
        int height = c9bVar.e().getHeight();
        float max = Math.max(width, height);
        if (mka.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((c9bVar.c / 90) % 2 != 0) {
            width = c9bVar.e().getHeight();
            height = c9bVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (c9bVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(c9bVar.c, c9bVar.e().getWidth() / 2.0f, c9bVar.d.getHeight() / 2.0f);
            if ((c9bVar.c / 90) % 2 != 0) {
                float height2 = (c9bVar.e().getHeight() - c9bVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(c9bVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(c9bVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        b9b b9bVar = null;
        b9b b9bVar2 = null;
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
                    b9bVar2 = new b9b(min, width3, width2);
                }
                if (b9bVar == null && z9 && iArr[i6] != 0) {
                    b9bVar = new b9b(min, width3, width2);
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
                    b9bVar2 = new b9b(min, width3, width2);
                }
                if (b9bVar != null) {
                    arrayList.add(b9bVar);
                }
                if (b9bVar2 != null) {
                    arrayList2.add(b9bVar2);
                }
                b9bVar = null;
                b9bVar2 = null;
            }
            if (z10 && z6) {
                b9bVar = new b9b(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        b9b b9bVar3 = null;
        b9b b9bVar4 = null;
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
                    b9bVar4 = new b9b(min, height4, height5);
                }
                if (b9bVar3 == null && z5 && iArr[width5] != 0) {
                    b9bVar3 = new b9b(min, height4, height5);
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
                    b9bVar4 = new b9b(min, height4, height5);
                }
                if (b9bVar3 != null) {
                    arrayList3.add(b9bVar3);
                }
                if (b9bVar4 != null) {
                    arrayList4.add(b9bVar4);
                }
                b9bVar3 = null;
                b9bVar4 = null;
            }
            if (z3 && z) {
                b9bVar3 = new b9b(min, height4, height5);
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
            b9b b9bVar5 = (b9b) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) b9bVar5).x, ((Point) b9bVar5).y);
            } else {
                path.lineTo(((Point) b9bVar5).x, ((Point) b9bVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                b9b b9bVar6 = (b9b) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) b9bVar6).x, ((Point) b9bVar6).y);
                } else {
                    path2.lineTo(((Point) b9bVar6).x, ((Point) b9bVar6).y);
                }
                i9 += 2;
            } else {
                c9b.a(c9bVar).reset();
                c9b.a(c9bVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                c9bVar.j = f10 * min2;
                c9bVar.k = f13 * min2;
                c9b.a(c9bVar).offset((-c9bVar.j) / f11, (-c9bVar.k) / f11);
                c9bVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((b9b) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            b9b b9bVar = (b9b) arrayList.get(i - 1);
            b9b b9bVar2 = (b9b) arrayList.get(i);
            i++;
            b9b b9bVar3 = (b9b) arrayList.get(i);
            int i2 = ((Point) b9bVar2).x;
            int i3 = ((Point) b9bVar).x;
            int i4 = ((Point) b9bVar3).y;
            int i5 = ((Point) b9bVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) b9bVar3).x - i3) * (((Point) b9bVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(b9bVar2);
            }
        }
        arrayList2.add((b9b) z00.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final d9b d9bVar = this.a0;
        if (d9bVar != null) {
            final int i = ygc.t0;
            d9bVar.o = true;
            if (d9bVar.m != null) {
                i();
                d9bVar.m.a(d9bVar.b, d9bVar.e.document);
                ol.e3(new hya((byte) 3), 250L);
            } else if (d9bVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = hw6.c0(d9bVar.k, d9bVar.c).document;
                tL_stickers_replaceSticker.new_sticker = d9bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) {
                    public final f9b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final f9b f9bVar = this.b;
                                final int i2 = i;
                                final d9b d9bVar2 = d9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final d9b d9bVar3 = d9bVar2;
                                        int i3 = i2;
                                        final f9b f9bVar2 = f9bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    hw6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!hw6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        hw6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = f9bVar2.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar4 = d9bVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            f9b f9bVar3 = f9bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar4.f.document;
                                                                    String str = d9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject3, document, str, bool);
                                                                    f9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject3, d9bVar4.f.document, d9bVar4.l, Boolean.TRUE);
                                                                    f9bVar3.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar4.f.document;
                                                                    String str2 = d9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject3, document2, str2, bool2);
                                                                    f9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar2.n(tL_error2);
                                                    f9bVar2.i();
                                                }
                                                ty1 ty1Var = d9bVar3.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    d9bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    hw6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    hw6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = f9bVar2.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar4 = d9bVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            f9b f9bVar3 = f9bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar4.f.document;
                                                                    String str = d9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar4.f.document, d9bVar4.l, Boolean.TRUE);
                                                                    f9bVar3.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar4.f.document;
                                                                    String str2 = d9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    f9bVar2.n(tL_error2);
                                                    f9bVar2.i();
                                                }
                                                ty1 ty1Var2 = d9bVar3.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    d9bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    hw6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!hw6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        hw6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = f9bVar2.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar4 = d9bVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            f9b f9bVar3 = f9bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar4.f.document;
                                                                    String str = d9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar4.f.document, d9bVar4.l, Boolean.TRUE);
                                                                    f9bVar3.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar4.f.document;
                                                                    String str2 = d9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar2.n(tL_error2);
                                                    f9bVar2.i();
                                                }
                                                ty1 ty1Var3 = d9bVar3.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    d9bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final f9b f9bVar2 = this.b;
                                final int i3 = i;
                                final d9b d9bVar3 = d9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final d9b d9bVar32 = d9bVar3;
                                        int i32 = i3;
                                        final f9b f9bVar22 = f9bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = f9bVar22.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar4 = d9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            f9b f9bVar3 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar4.f.document;
                                                                    String str = d9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar4.f.document, d9bVar4.l, Boolean.TRUE);
                                                                    f9bVar3.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar4.f.document;
                                                                    String str2 = d9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var = d9bVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    hw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    hw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = f9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar4 = d9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            f9b f9bVar3 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar4.f.document;
                                                                    String str = d9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar4.f.document, d9bVar4.l, Boolean.TRUE);
                                                                    f9bVar3.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar4.f.document;
                                                                    String str2 = d9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var2 = d9bVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = f9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar4 = d9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            f9b f9bVar3 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar4.f.document;
                                                                    String str = d9bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar4.f.document, d9bVar4.l, Boolean.TRUE);
                                                                    f9bVar3.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar4.f.document;
                                                                    String str2 = d9bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var3 = d9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final f9b f9bVar3 = this.b;
                                final int i4 = i;
                                final d9b d9bVar4 = d9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final d9b d9bVar32 = d9bVar4;
                                        int i32 = i4;
                                        final f9b f9bVar22 = f9bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = f9bVar22.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var = d9bVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    hw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    hw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = f9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var2 = d9bVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = f9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var3 = d9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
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
            } else if (d9bVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = d9bVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(d9bVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) {
                    public final f9b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final f9b f9bVar = this.b;
                                final int i2 = i;
                                final d9b d9bVar2 = d9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final d9b d9bVar32 = d9bVar2;
                                        int i32 = i2;
                                        final f9b f9bVar22 = f9bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = f9bVar22.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var = d9bVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    hw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    hw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = f9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var2 = d9bVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = f9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var3 = d9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final f9b f9bVar2 = this.b;
                                final int i3 = i;
                                final d9b d9bVar3 = d9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final d9b d9bVar32 = d9bVar3;
                                        int i32 = i3;
                                        final f9b f9bVar22 = f9bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = f9bVar22.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var = d9bVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    hw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    hw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = f9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var2 = d9bVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = f9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var3 = d9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final f9b f9bVar3 = this.b;
                                final int i4 = i;
                                final d9b d9bVar4 = d9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final d9b d9bVar32 = d9bVar4;
                                        int i32 = i4;
                                        final f9b f9bVar22 = f9bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var = f9bVar22.e0;
                                                    if (fs3Var != null) {
                                                        fs3Var.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var = d9bVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    hw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    hw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var2 = f9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var2 = d9bVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = f9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var3 = d9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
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
            } else if (d9bVar.h) {
                i();
                es7.f(i).m(es7.t3, Boolean.FALSE);
                ol.e3(new foa(d9bVar, (byte) 23), 350L);
                ty1 ty1Var = d9bVar.n;
                if (ty1Var != null) {
                    ty1Var.a(Boolean.TRUE);
                }
            } else if (d9bVar.i != 0) {
                dda.B(i).t0(d9bVar.f.document, null, d9bVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                fs3 fs3Var = this.e0;
                if (fs3Var != null) {
                    fs3Var.setProgress(1.0f);
                }
                ol.e3(new ni7(this, i, (byte) 21), 450L);
                ty1 ty1Var2 = d9bVar.n;
                if (ty1Var2 != null) {
                    ty1Var2.a(Boolean.TRUE);
                    d9bVar.n = null;
                }
            } else if (d9bVar.j != null) {
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                tL_stickers_addStickerToSet.stickerset = hw6.b0(d9bVar.j);
                tL_stickers_addStickerToSet.sticker = d9bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) {
                    public final f9b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final f9b f9bVar = this.b;
                                final int i2 = i;
                                final d9b d9bVar2 = d9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final d9b d9bVar32 = d9bVar2;
                                        int i32 = i2;
                                        final f9b f9bVar22 = f9bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var2 = f9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var3 = d9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    hw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    hw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var22 = f9bVar22.e0;
                                                    if (fs3Var22 != null) {
                                                        fs3Var22.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var22 = d9bVar32.n;
                                                if (ty1Var22 != null) {
                                                    ty1Var22.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = f9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var32 = d9bVar32.n;
                                                if (ty1Var32 != null) {
                                                    ty1Var32.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final f9b f9bVar2 = this.b;
                                final int i3 = i;
                                final d9b d9bVar3 = d9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final d9b d9bVar32 = d9bVar3;
                                        int i32 = i3;
                                        final f9b f9bVar22 = f9bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var2 = f9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var3 = d9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    hw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    hw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var22 = f9bVar22.e0;
                                                    if (fs3Var22 != null) {
                                                        fs3Var22.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var22 = d9bVar32.n;
                                                if (ty1Var22 != null) {
                                                    ty1Var22.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = f9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var32 = d9bVar32.n;
                                                if (ty1Var32 != null) {
                                                    ty1Var32.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final f9b f9bVar3 = this.b;
                                final int i4 = i;
                                final d9b d9bVar4 = d9bVar;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final d9b d9bVar32 = d9bVar4;
                                        int i32 = i4;
                                        final f9b f9bVar22 = f9bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var2 = f9bVar22.e0;
                                                    if (fs3Var2 != null) {
                                                        fs3Var2.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var3 = d9bVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    hw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    hw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    fs3 fs3Var22 = f9bVar22.e0;
                                                    if (fs3Var22 != null) {
                                                        fs3Var22.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var22 = d9bVar32.n;
                                                if (ty1Var22 != null) {
                                                    ty1Var22.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    hw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!hw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        hw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    fs3 fs3Var3 = f9bVar22.e0;
                                                    if (fs3Var3 != null) {
                                                        fs3Var3.setProgress(1.0f);
                                                    }
                                                    ol.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            d9b d9bVar42 = d9bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            f9b f9bVar32 = f9bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    es7 f = es7.f(ygc.t0);
                                                                    TLRPC.Document document = d9bVar42.f.document;
                                                                    String str = d9bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    f9bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    es7.f(ygc.t0).m(217, Boolean.FALSE, tLObject32, d9bVar42.f.document, d9bVar42.l, Boolean.TRUE);
                                                                    f9bVar32.i();
                                                                    return;
                                                                default:
                                                                    es7 f2 = es7.f(ygc.t0);
                                                                    TLRPC.Document document2 = d9bVar42.f.document;
                                                                    String str2 = d9bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    f9bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    f9bVar22.n(tL_error2);
                                                    f9bVar22.i();
                                                }
                                                ty1 ty1Var32 = d9bVar32.n;
                                                if (ty1Var32 != null) {
                                                    ty1Var32.a(Boolean.valueOf(z));
                                                    d9bVar32.n = null;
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
                c9b[] c9bVarArr = this.I;
                if (i >= c9bVarArr.length) {
                    break;
                }
                c9b c9bVar = c9bVarArr[i];
                if (c9bVar != null) {
                    c9bVar.h();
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
        d9b d9bVar = this.a0;
        if (d9bVar != null) {
            if (!d9bVar.o) {
                d9bVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d9b d9bVar;
        if (i == es7.U1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            d9b d9bVar2 = this.a0;
            if (d9bVar2 != null && str.equalsIgnoreCase(d9bVar2.b)) {
                d9b d9bVar3 = this.a0;
                d9bVar3.g = inputFile;
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = d9bVar3.g;
                if (d9bVar3.s != null) {
                    tL_inputMediaUploadedDocument.mime_type = "video/webm";
                } else {
                    tL_inputMediaUploadedDocument.mime_type = "image/webp";
                }
                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                tL_documentAttributeSticker.alt = d9bVar3.c;
                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
                ConnectionsManager.getInstance(ygc.t0).sendRequest(tL_messages_uploadMedia, new zxa(this, d9bVar3, (byte) 5), 2);
            }
        } else if (i == es7.W1) {
            String str2 = (String) objArr[0];
            d9b d9bVar4 = this.a0;
            if (d9bVar4 != null && str2.equalsIgnoreCase(d9bVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    d9b d9bVar5 = this.a0;
                    d9bVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, d9bVar5.u);
                    fs3 fs3Var = this.e0;
                    if (fs3Var != null) {
                        fs3Var.setProgress(this.a0.b());
                    }
                }
            }
        } else if (i == es7.V1) {
            String str3 = (String) objArr[0];
            d9b d9bVar6 = this.a0;
            if (d9bVar6 != null && str3.equalsIgnoreCase(d9bVar6.b)) {
                i();
            }
        } else if (i == es7.a2) {
            d9b d9bVar7 = this.a0;
            if (d9bVar7 != null && objArr[0] == d9bVar7.r) {
                qe4.H(ygc.t0).j0(false, 67108864, this.a0.b, true);
            }
        } else if (i == es7.b2) {
            d9b d9bVar8 = this.a0;
            if (d9bVar8 != null && objArr[0] == d9bVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.a0.r.r0.X = true;
                qe4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
                d9b d9bVar9 = this.a0;
                d9bVar9.t = Math.max(d9bVar9.t, floatValue);
                fs3 fs3Var2 = this.e0;
                if (fs3Var2 != null) {
                    fs3Var2.setProgress(this.a0.b());
                }
            }
        } else if (i == es7.c2 && (d9bVar = this.a0) != null && objArr[0] == d9bVar.r) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f9b.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        c9b c9bVar = this.F;
        if (c9bVar != null) {
            this.L = bitmap;
            if (c9bVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                c9b c9bVar2 = this.F;
                if (c9bVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    c9b c9bVar3 = this.F;
                    matrix.postRotate(c9bVar3.c, c9bVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
                    c9b c9bVar4 = this.F;
                    if ((c9bVar4.c / 90) % 2 != 0) {
                        float height = (c9bVar4.e().getHeight() - this.F.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.F.d().getHeight(), bitmap.getHeight() / this.F.d().getWidth());
                    canvas.drawBitmap(this.F.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(c9bVar2.d(), (Rect) null, rect, paint);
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
        c9b c9bVar;
        if (this.M && (c9bVar = this.F) != null) {
            return c9bVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public ftb getThanosEffect() {
        if (!ftb.c()) {
            return null;
        }
        if (this.T == null) {
            ftb ftbVar = new ftb(getContext(), new w8b(this, (byte) 0));
            this.T = ftbVar;
            addView(ftbVar, tye.c(-1.0f, -1));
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
            c9b[] c9bVarArr = this.I;
            if (c9bVarArr != null) {
                for (c9b c9bVar : c9bVarArr) {
                    if (c9bVar != null && c9bVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            c9bVar.c(f, d, canvas, z);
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

    public final c9b j(float f, float f2) {
        int width;
        int height;
        if (this.J != null) {
            int i = 0;
            while (true) {
                c9b[] c9bVarArr = this.I;
                if (i < c9bVarArr.length) {
                    c9b c9bVar = c9bVarArr[i];
                    if (c9bVar != null) {
                        int i2 = (c9bVar.c / 90) % 2;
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
                            return c9bVar;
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
        c9b[] c9bVarArr = this.I;
        if (c9bVarArr != null) {
            for (c9b c9bVar : c9bVarArr) {
                if (c9bVar != null && (bitmap = c9bVar.e) != null) {
                    bitmap.recycle();
                    c9bVar.e = null;
                    Bitmap bitmap2 = c9bVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        c9bVar.g = null;
                    }
                    d(c9bVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, ff8 ff8Var) {
        int i4;
        int i5;
        tm7 tm7Var;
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
            g71 g71Var = new g71(this, i, ff8Var, (byte) 6);
            this.y = true;
            h10 h10Var = new h10();
            h10Var.b = true;
            h10Var.c = true;
            vyd a = i6f.a(new akb(h10Var));
            if (f54.l(getContext()).h()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.J;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, xtb.Hm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                g71Var.a(arrayList);
                return;
            }
            du5 a2 = du5.a(i, bitmap);
            a.c(a2).addOnSuccessListener(new xoa(g71Var, (byte) 12)).addOnFailureListener(new lg(this, bitmap, i, ff8Var, g71Var));
            if (this.d0 == null) {
                fq5 fq5Var = fq5.b;
                v2f.i(fq5Var, "options cannot be null");
                synchronized (tm7.class) {
                    tm7Var = (tm7) pk7.c().a(tm7.class);
                }
                f29 f29Var = (f29) tm7Var.a.get(fq5.class);
                v2f.h(f29Var);
                uyd uydVar = (uyd) f29Var.get();
                uydVar.getClass();
                iff iffVar = uydVar.c;
                ?? obj2 = new Object();
                obj2.c = b4f.TYPE_THIN;
                utb.c(1, new de1(iffVar, new dy((qp) obj2, 1), m4f.ON_DEVICE_IMAGE_LABEL_CREATE, iffVar.b(), (byte) 4));
                new eq5((rm6) uydVar.a.c(fq5Var), (Executor) uydVar.b.a.get(), new bb4("vision.ica", 1L)).c(a2).addOnSuccessListener(new xoa(this, (byte) 13)).addOnFailureListener(new cqa((byte) 11));
            }
            ArrayList arrayList2 = hw6.d0(this.a).n;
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
        es7.f(this.a).b(this, es7.U1);
        es7.f(this.a).b(this, es7.W1);
        es7.f(this.a).b(this, es7.V1);
        es7.f(this.a).b(this, es7.c2);
        es7.f(this.a).b(this, es7.a2);
        es7.f(this.a).b(this, es7.b2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            es7.f(i).n(this, es7.U1);
            es7.f(this.a).n(this, es7.W1);
            es7.f(this.a).n(this, es7.V1);
            es7.f(this.a).n(this, es7.c2);
            es7.f(this.a).n(this, es7.a2);
            es7.f(this.a).n(this, es7.b2);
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

    public final void p(final String str, final pkc pkcVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final ty1 ty1Var, final c cVar) {
        ol.e3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                d9b d9bVar;
                f9b f9bVar = f9b.this;
                ty1 ty1Var2 = ty1Var;
                if (ty1Var2 != null && (d9bVar = f9bVar.a0) != null && d9bVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    d9b d9bVar2 = f9bVar.a0;
                    if (d9bVar2 != null) {
                        d9bVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    f9bVar.a0 = obj;
                }
                d9b d9bVar3 = f9bVar.a0;
                d9bVar3.c = str2;
                String str4 = str;
                d9bVar3.b = str4;
                d9bVar3.a = str4;
                d9bVar3.d = charSequence;
                d9bVar3.h = z;
                d9bVar3.i = j;
                d9bVar3.j = stickerSet;
                d9bVar3.k = document;
                pkc pkcVar2 = pkcVar;
                d9bVar3.s = pkcVar2;
                d9bVar3.l = str3;
                d9bVar3.n = ty1Var2;
                d9bVar3.m = cVar;
                ArrayList arrayList = d9bVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    d9bVar3.p.add(new File(d9bVar3.b));
                }
                if (!TextUtils.isEmpty(d9bVar3.a) && !TextUtils.equals(d9bVar3.a, d9bVar3.b)) {
                    arrayList.add(new File(d9bVar3.a));
                }
                if (!TextUtils.isEmpty(d9bVar3.l)) {
                    arrayList.add(new File(d9bVar3.l));
                }
                if (!z2) {
                    f9bVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        d9b d9bVar4 = f9bVar.a0;
                        d9bVar4.e = hw6.c0(document3, d9bVar4.c);
                        f9bVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = f9bVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        f9bVar.b();
                    } else if (pkcVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        d9b d9bVar5 = f9bVar.a0;
                        String absolutePath = wdb.w(ygc.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        d9bVar5.b = absolutePath;
                        f9bVar.a0.r = new t87(ygc.t0, tL_message, null, false, false);
                        f9bVar.a0.r.r0 = pkcVar2;
                        MediaController.y().i0(f9bVar.a0.r, false, false, false);
                    } else {
                        qe4.H(f9bVar.a).j0(false, 67108864, str4, true);
                    }
                }
                if (ty1Var2 == null) {
                    fs3 fs3Var = f9bVar.e0;
                    if (fs3Var == null) {
                        fs3Var = new fs3(f9bVar.getContext(), pf6.M0(2131746635, null));
                        f9bVar.e0 = fs3Var;
                    }
                    fs3Var.setOnCancelListener(new w8b(f9bVar, (byte) 1));
                    if (f9bVar.e0.getParent() == null) {
                        f9bVar.addView(f9bVar.e0, tye.e(-1, -1, 17));
                    }
                    fs3 fs3Var2 = f9bVar.e0;
                    fs3Var2.F = true;
                    fs3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = es7.b2;
            int i4 = es7.a2;
            int i5 = es7.c2;
            int i6 = es7.V1;
            int i7 = es7.W1;
            int i8 = es7.U1;
            if (i2 >= 0 && isAttachedToWindow()) {
                es7.f(this.a).n(this, i8);
                es7.f(this.a).n(this, i7);
                es7.f(this.a).n(this, i6);
                es7.f(this.a).n(this, i5);
                es7.f(this.a).n(this, i4);
                es7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                es7.f(this.a).b(this, i8);
                es7.f(this.a).b(this, i7);
                es7.f(this.a).b(this, i6);
                es7.f(this.a).b(this, i5);
                es7.f(this.a).b(this, i4);
                es7.f(this.a).b(this, i3);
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

    public void setStickerCutOutBtn(p8b p8bVar) {
        this.c0 = p8bVar;
    }
}
