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
public final class idb extends FrameLayout implements nv7 {
    public volatile boolean E;
    public fdb F;
    public float G;
    public boolean H;
    public fdb[] I;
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
    public lxb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public gdb a0;
    public final gn b;
    public final yxb b0;
    public final gn c;
    public scb c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public dt3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final u58 i0;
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

    public idb(ContextThemeWrapper contextThemeWrapper, yxb yxbVar) {
        super(contextThemeWrapper);
        this.a = -1;
        f73 f73Var = f73.h;
        this.b = new gn(0.0f, (View) null, 0L, 420L, f73Var);
        this.c = new gn(0.0f, (View) null, 0L, 420L, f73Var);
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
        this.b0 = yxbVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{bm.M(5.0f), bm.M(10.0f)}, 0.5f));
        paint.setShadowLayer(bm.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(140);
        TextView textView = new TextView(contextThemeWrapper);
        this.N = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, h3f.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(bm.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(bm.M(20.0f)));
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(bm.M(4.0f), blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(bm.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(bm.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(bm.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        u58 u58Var = new u58(contextThemeWrapper);
        this.i0 = u58Var;
        u58Var.setAlpha(0.0f);
        u58Var.setTranslationX(-bm.M(18.0f));
        u58Var.b(0.33f, 10.0f);
        u58Var.setBrushWeight(this.G);
        u58Var.setValueOverride(new iv8(this, (byte) 19));
        u58Var.setTranslationX(-bm.M(18.0f));
        u58Var.setAlpha(0.0f);
        addView(u58Var, h3f.c(-1.0f, -1));
    }

    public static void d(fdb fdbVar, int i, int i2) {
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
        int width = fdbVar.e().getWidth();
        int height = fdbVar.e().getHeight();
        float max = Math.max(width, height);
        if (goa.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((fdbVar.c / 90) % 2 != 0) {
            width = fdbVar.e().getHeight();
            height = fdbVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (fdbVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(fdbVar.c, fdbVar.e().getWidth() / 2.0f, fdbVar.d.getHeight() / 2.0f);
            if ((fdbVar.c / 90) % 2 != 0) {
                float height2 = (fdbVar.e().getHeight() - fdbVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(fdbVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(fdbVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        edb edbVar = null;
        edb edbVar2 = null;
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
                    edbVar2 = new edb(min, width3, width2);
                }
                if (edbVar == null && z9 && iArr[i6] != 0) {
                    edbVar = new edb(min, width3, width2);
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
                    edbVar2 = new edb(min, width3, width2);
                }
                if (edbVar != null) {
                    arrayList.add(edbVar);
                }
                if (edbVar2 != null) {
                    arrayList2.add(edbVar2);
                }
                edbVar = null;
                edbVar2 = null;
            }
            if (z10 && z6) {
                edbVar = new edb(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        edb edbVar3 = null;
        edb edbVar4 = null;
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
                    edbVar4 = new edb(min, height4, height5);
                }
                if (edbVar3 == null && z5 && iArr[width5] != 0) {
                    edbVar3 = new edb(min, height4, height5);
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
                    edbVar4 = new edb(min, height4, height5);
                }
                if (edbVar3 != null) {
                    arrayList3.add(edbVar3);
                }
                if (edbVar4 != null) {
                    arrayList4.add(edbVar4);
                }
                edbVar3 = null;
                edbVar4 = null;
            }
            if (z3 && z) {
                edbVar3 = new edb(min, height4, height5);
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
            edb edbVar5 = (edb) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) edbVar5).x, ((Point) edbVar5).y);
            } else {
                path.lineTo(((Point) edbVar5).x, ((Point) edbVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                edb edbVar6 = (edb) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) edbVar6).x, ((Point) edbVar6).y);
                } else {
                    path2.lineTo(((Point) edbVar6).x, ((Point) edbVar6).y);
                }
                i9 += 2;
            } else {
                fdb.a(fdbVar).reset();
                fdb.a(fdbVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                fdbVar.j = f10 * min2;
                fdbVar.k = f13 * min2;
                fdb.a(fdbVar).offset((-fdbVar.j) / f11, (-fdbVar.k) / f11);
                fdbVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((edb) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            edb edbVar = (edb) arrayList.get(i - 1);
            edb edbVar2 = (edb) arrayList.get(i);
            i++;
            edb edbVar3 = (edb) arrayList.get(i);
            int i2 = ((Point) edbVar2).x;
            int i3 = ((Point) edbVar).x;
            int i4 = ((Point) edbVar3).y;
            int i5 = ((Point) edbVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) edbVar3).x - i3) * (((Point) edbVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(edbVar2);
            }
        }
        arrayList2.add((edb) o40.h(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final gdb gdbVar = this.a0;
        if (gdbVar != null) {
            final int i = dlc.t0;
            gdbVar.o = true;
            if (gdbVar.m != null) {
                i();
                gdbVar.m.a(gdbVar.b, gdbVar.e.document);
                bm.g3(new gxa((byte) 5), 250L);
            } else if (gdbVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = py6.c0(gdbVar.k, gdbVar.c).document;
                tL_stickers_replaceSticker.new_sticker = gdbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) {
                    public final idb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final idb idbVar = this.b;
                                final int i2 = i;
                                final gdb gdbVar2 = gdbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final gdb gdbVar3 = gdbVar2;
                                        int i3 = i2;
                                        final idb idbVar2 = idbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    py6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!py6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        py6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var = idbVar2.e0;
                                                    if (dt3Var != null) {
                                                        dt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar4 = gdbVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            idb idbVar3 = idbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar4.f.document;
                                                                    String str = gdbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject3, document, str, bool);
                                                                    idbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject3, gdbVar4.f.document, gdbVar4.l, Boolean.TRUE);
                                                                    idbVar3.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar4.f.document;
                                                                    String str2 = gdbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject3, document2, str2, bool2);
                                                                    idbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar2.n(tL_error2);
                                                    idbVar2.i();
                                                }
                                                ux1 ux1Var = gdbVar3.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    gdbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    py6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    py6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    dt3 dt3Var2 = idbVar2.e0;
                                                    if (dt3Var2 != null) {
                                                        dt3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar4 = gdbVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            idb idbVar3 = idbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar4.f.document;
                                                                    String str = gdbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar4.f.document, gdbVar4.l, Boolean.TRUE);
                                                                    idbVar3.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar4.f.document;
                                                                    String str2 = gdbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    idbVar2.n(tL_error2);
                                                    idbVar2.i();
                                                }
                                                ux1 ux1Var2 = gdbVar3.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    gdbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    py6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!py6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        py6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var3 = idbVar2.e0;
                                                    if (dt3Var3 != null) {
                                                        dt3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar4 = gdbVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            idb idbVar3 = idbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar4.f.document;
                                                                    String str = gdbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar4.f.document, gdbVar4.l, Boolean.TRUE);
                                                                    idbVar3.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar4.f.document;
                                                                    String str2 = gdbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar2.n(tL_error2);
                                                    idbVar2.i();
                                                }
                                                ux1 ux1Var3 = gdbVar3.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    gdbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final idb idbVar2 = this.b;
                                final int i3 = i;
                                final gdb gdbVar3 = gdbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final gdb gdbVar32 = gdbVar3;
                                        int i32 = i3;
                                        final idb idbVar22 = idbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    py6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var = idbVar22.e0;
                                                    if (dt3Var != null) {
                                                        dt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar4 = gdbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            idb idbVar3 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar4.f.document;
                                                                    String str = gdbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar4.f.document, gdbVar4.l, Boolean.TRUE);
                                                                    idbVar3.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar4.f.document;
                                                                    String str2 = gdbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var = gdbVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    py6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    py6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    dt3 dt3Var2 = idbVar22.e0;
                                                    if (dt3Var2 != null) {
                                                        dt3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar4 = gdbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            idb idbVar3 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar4.f.document;
                                                                    String str = gdbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar4.f.document, gdbVar4.l, Boolean.TRUE);
                                                                    idbVar3.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar4.f.document;
                                                                    String str2 = gdbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var2 = gdbVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    py6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var3 = idbVar22.e0;
                                                    if (dt3Var3 != null) {
                                                        dt3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar4 = gdbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            idb idbVar3 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar4.f.document;
                                                                    String str = gdbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar4.f.document, gdbVar4.l, Boolean.TRUE);
                                                                    idbVar3.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar4.f.document;
                                                                    String str2 = gdbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var3 = gdbVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final idb idbVar3 = this.b;
                                final int i4 = i;
                                final gdb gdbVar4 = gdbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final gdb gdbVar32 = gdbVar4;
                                        int i32 = i4;
                                        final idb idbVar22 = idbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    py6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var = idbVar22.e0;
                                                    if (dt3Var != null) {
                                                        dt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var = gdbVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    py6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    py6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    dt3 dt3Var2 = idbVar22.e0;
                                                    if (dt3Var2 != null) {
                                                        dt3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var2 = gdbVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    py6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var3 = idbVar22.e0;
                                                    if (dt3Var3 != null) {
                                                        dt3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var3 = gdbVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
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
            } else if (gdbVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = gdbVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(gdbVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) {
                    public final idb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final idb idbVar = this.b;
                                final int i2 = i;
                                final gdb gdbVar2 = gdbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final gdb gdbVar32 = gdbVar2;
                                        int i32 = i2;
                                        final idb idbVar22 = idbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    py6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var = idbVar22.e0;
                                                    if (dt3Var != null) {
                                                        dt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var = gdbVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    py6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    py6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    dt3 dt3Var2 = idbVar22.e0;
                                                    if (dt3Var2 != null) {
                                                        dt3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var2 = gdbVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    py6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var3 = idbVar22.e0;
                                                    if (dt3Var3 != null) {
                                                        dt3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var3 = gdbVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final idb idbVar2 = this.b;
                                final int i3 = i;
                                final gdb gdbVar3 = gdbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final gdb gdbVar32 = gdbVar3;
                                        int i32 = i3;
                                        final idb idbVar22 = idbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    py6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var = idbVar22.e0;
                                                    if (dt3Var != null) {
                                                        dt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var = gdbVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    py6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    py6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    dt3 dt3Var2 = idbVar22.e0;
                                                    if (dt3Var2 != null) {
                                                        dt3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var2 = gdbVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    py6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var3 = idbVar22.e0;
                                                    if (dt3Var3 != null) {
                                                        dt3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var3 = gdbVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final idb idbVar3 = this.b;
                                final int i4 = i;
                                final gdb gdbVar4 = gdbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final gdb gdbVar32 = gdbVar4;
                                        int i32 = i4;
                                        final idb idbVar22 = idbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    py6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var = idbVar22.e0;
                                                    if (dt3Var != null) {
                                                        dt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var = gdbVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    py6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    py6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    dt3 dt3Var2 = idbVar22.e0;
                                                    if (dt3Var2 != null) {
                                                        dt3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var2 = gdbVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    py6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var3 = idbVar22.e0;
                                                    if (dt3Var3 != null) {
                                                        dt3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var3 = gdbVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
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
            } else if (gdbVar.h) {
                i();
                rv7.f(i).m(rv7.v3, Boolean.FALSE);
                bm.g3(new x8b(gdbVar, (byte) 6), 350L);
                ux1 ux1Var = gdbVar.n;
                if (ux1Var != null) {
                    ux1Var.a(Boolean.TRUE);
                }
            } else if (gdbVar.i != 0) {
                qga.B(i).t0(gdbVar.f.document, null, gdbVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                dt3 dt3Var = this.e0;
                if (dt3Var != null) {
                    dt3Var.setProgress(1.0f);
                }
                bm.g3(new ji7(this, i, (byte) 25), 450L);
                ux1 ux1Var2 = gdbVar.n;
                if (ux1Var2 != null) {
                    ux1Var2.a(Boolean.TRUE);
                    gdbVar.n = null;
                }
            } else if (gdbVar.j != null) {
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                tL_stickers_addStickerToSet.stickerset = py6.b0(gdbVar.j);
                tL_stickers_addStickerToSet.sticker = gdbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) {
                    public final idb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final idb idbVar = this.b;
                                final int i2 = i;
                                final gdb gdbVar2 = gdbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final gdb gdbVar32 = gdbVar2;
                                        int i32 = i2;
                                        final idb idbVar22 = idbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    py6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var2 = idbVar22.e0;
                                                    if (dt3Var2 != null) {
                                                        dt3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var3 = gdbVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    py6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    py6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    dt3 dt3Var22 = idbVar22.e0;
                                                    if (dt3Var22 != null) {
                                                        dt3Var22.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var22 = gdbVar32.n;
                                                if (ux1Var22 != null) {
                                                    ux1Var22.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    py6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var3 = idbVar22.e0;
                                                    if (dt3Var3 != null) {
                                                        dt3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var32 = gdbVar32.n;
                                                if (ux1Var32 != null) {
                                                    ux1Var32.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final idb idbVar2 = this.b;
                                final int i3 = i;
                                final gdb gdbVar3 = gdbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final gdb gdbVar32 = gdbVar3;
                                        int i32 = i3;
                                        final idb idbVar22 = idbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    py6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var2 = idbVar22.e0;
                                                    if (dt3Var2 != null) {
                                                        dt3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var3 = gdbVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    py6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    py6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    dt3 dt3Var22 = idbVar22.e0;
                                                    if (dt3Var22 != null) {
                                                        dt3Var22.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var22 = gdbVar32.n;
                                                if (ux1Var22 != null) {
                                                    ux1Var22.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    py6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var3 = idbVar22.e0;
                                                    if (dt3Var3 != null) {
                                                        dt3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var32 = gdbVar32.n;
                                                if (ux1Var32 != null) {
                                                    ux1Var32.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final idb idbVar3 = this.b;
                                final int i4 = i;
                                final gdb gdbVar4 = gdbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final gdb gdbVar32 = gdbVar4;
                                        int i32 = i4;
                                        final idb idbVar22 = idbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    py6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var2 = idbVar22.e0;
                                                    if (dt3Var2 != null) {
                                                        dt3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var3 = gdbVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    py6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    py6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    dt3 dt3Var22 = idbVar22.e0;
                                                    if (dt3Var22 != null) {
                                                        dt3Var22.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var22 = gdbVar32.n;
                                                if (ux1Var22 != null) {
                                                    ux1Var22.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    py6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!py6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        py6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    dt3 dt3Var3 = idbVar22.e0;
                                                    if (dt3Var3 != null) {
                                                        dt3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            gdb gdbVar42 = gdbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            idb idbVar32 = idbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rv7 f = rv7.f(dlc.t0);
                                                                    TLRPC.Document document = gdbVar42.f.document;
                                                                    String str = gdbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    idbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rv7.f(dlc.t0).m(219, Boolean.FALSE, tLObject32, gdbVar42.f.document, gdbVar42.l, Boolean.TRUE);
                                                                    idbVar32.i();
                                                                    return;
                                                                default:
                                                                    rv7 f2 = rv7.f(dlc.t0);
                                                                    TLRPC.Document document2 = gdbVar42.f.document;
                                                                    String str2 = gdbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    idbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    idbVar22.n(tL_error2);
                                                    idbVar22.i();
                                                }
                                                ux1 ux1Var32 = gdbVar32.n;
                                                if (ux1Var32 != null) {
                                                    ux1Var32.a(Boolean.valueOf(z));
                                                    gdbVar32.n = null;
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
                fdb[] fdbVarArr = this.I;
                if (i >= fdbVarArr.length) {
                    break;
                }
                fdb fdbVar = fdbVarArr[i];
                if (fdbVar != null) {
                    fdbVar.h();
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
        gdb gdbVar = this.a0;
        if (gdbVar != null) {
            if (!gdbVar.o) {
                gdbVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gdb gdbVar;
        if (i == rv7.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            gdb gdbVar2 = this.a0;
            if (gdbVar2 != null && str.equalsIgnoreCase(gdbVar2.b)) {
                gdb gdbVar3 = this.a0;
                gdbVar3.g = inputFile;
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = gdbVar3.g;
                if (gdbVar3.s != null) {
                    tL_inputMediaUploadedDocument.mime_type = "video/webm";
                } else {
                    tL_inputMediaUploadedDocument.mime_type = "image/webp";
                }
                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                tL_documentAttributeSticker.alt = gdbVar3.c;
                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
                ConnectionsManager.getInstance(dlc.t0).sendRequest(tL_messages_uploadMedia, new t2b(this, gdbVar3, (byte) 4), 2);
            }
        } else if (i == rv7.Y1) {
            String str2 = (String) objArr[0];
            gdb gdbVar4 = this.a0;
            if (gdbVar4 != null && str2.equalsIgnoreCase(gdbVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    gdb gdbVar5 = this.a0;
                    gdbVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, gdbVar5.u);
                    dt3 dt3Var = this.e0;
                    if (dt3Var != null) {
                        dt3Var.setProgress(this.a0.b());
                    }
                }
            }
        } else if (i == rv7.X1) {
            String str3 = (String) objArr[0];
            gdb gdbVar6 = this.a0;
            if (gdbVar6 != null && str3.equalsIgnoreCase(gdbVar6.b)) {
                i();
            }
        } else if (i == rv7.c2) {
            gdb gdbVar7 = this.a0;
            if (gdbVar7 != null && objArr[0] == gdbVar7.r) {
                wf4.H(dlc.t0).j0(false, 67108864, this.a0.b, true);
            }
        } else if (i == rv7.d2) {
            gdb gdbVar8 = this.a0;
            if (gdbVar8 != null && objArr[0] == gdbVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.a0.r.r0.X = true;
                wf4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
                gdb gdbVar9 = this.a0;
                gdbVar9.t = Math.max(gdbVar9.t, floatValue);
                dt3 dt3Var2 = this.e0;
                if (dt3Var2 != null) {
                    dt3Var2.setProgress(this.a0.b());
                }
            }
        } else if (i == rv7.e2 && (gdbVar = this.a0) != null && objArr[0] == gdbVar.r) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.idb.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        fdb fdbVar = this.F;
        if (fdbVar != null) {
            this.L = bitmap;
            if (fdbVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                fdb fdbVar2 = this.F;
                if (fdbVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    fdb fdbVar3 = this.F;
                    matrix.postRotate(fdbVar3.c, fdbVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
                    fdb fdbVar4 = this.F;
                    if ((fdbVar4.c / 90) % 2 != 0) {
                        float height = (fdbVar4.e().getHeight() - this.F.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.F.d().getHeight(), bitmap.getHeight() / this.F.d().getWidth());
                    canvas.drawBitmap(this.F.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(fdbVar2.d(), (Rect) null, rect, paint);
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
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(f73.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.Q;
    }

    public float getSegmentBorderImageWidth() {
        return this.P;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        fdb fdbVar;
        if (this.M && (fdbVar = this.F) != null) {
            return fdbVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public lxb getThanosEffect() {
        if (!lxb.c()) {
            return null;
        }
        if (this.T == null) {
            lxb lxbVar = new lxb(getContext(), new zcb(this, (byte) 0));
            this.T = lxbVar;
            addView(lxbVar, h3f.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        boolean z3;
        float d;
        gn gnVar = this.c;
        gnVar.a = viewGroup;
        boolean z4 = this.j0;
        if (z4 || gnVar.c > 0.0f) {
            if (viewGroup == null) {
                d = 1.0f;
            } else {
                if (z4 && !z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d = gnVar.d(z3);
            }
            fdb[] fdbVarArr = this.I;
            if (fdbVarArr != null) {
                for (fdb fdbVar : fdbVarArr) {
                    if (fdbVar != null && fdbVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            fdbVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        dt3 dt3Var = this.e0;
        if (dt3Var != null) {
            dt3Var.a();
            this.e0 = null;
        }
    }

    public final fdb j(float f, float f2) {
        int width;
        int height;
        if (this.J != null) {
            int i = 0;
            while (true) {
                fdb[] fdbVarArr = this.I;
                if (i < fdbVarArr.length) {
                    fdb fdbVar = fdbVarArr[i];
                    if (fdbVar != null) {
                        int i2 = (fdbVar.c / 90) % 2;
                        Bitmap bitmap = this.J;
                        if (i2 != 0) {
                            width = bitmap.getHeight();
                            height = this.J.getWidth();
                        } else {
                            width = bitmap.getWidth();
                            height = this.J.getHeight();
                        }
                        RectF rectF = bm.P;
                        RectF rectF2 = this.I[i].i;
                        float f3 = width;
                        float f4 = this.g0;
                        float f5 = height;
                        float f6 = this.h0;
                        rectF.set((rectF2.left / f3) * f4, (rectF2.top / f5) * f6, (rectF2.right / f3) * f4, (rectF2.bottom / f5) * f6);
                        this.f0.mapRect(rectF);
                        if (rectF.contains(f, f2)) {
                            return fdbVar;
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
        fdb[] fdbVarArr = this.I;
        if (fdbVarArr != null) {
            for (fdb fdbVar : fdbVarArr) {
                if (fdbVar != null && (bitmap = fdbVar.e) != null) {
                    bitmap.recycle();
                    fdbVar.e = null;
                    Bitmap bitmap2 = fdbVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        fdbVar.g = null;
                    }
                    d(fdbVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, ui8 ui8Var) {
        int i4;
        int i5;
        dp7 dp7Var;
        if (i2 <= 0) {
            i4 = bm.q.x;
        } else {
            i4 = i2;
        }
        if (i3 <= 0) {
            i5 = bm.q.y;
        } else {
            i5 = i3;
        }
        this.U = i4;
        this.V = i5;
        if (!this.E && !this.y && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            this.J = bitmap;
            this.K = i;
            this.d0 = null;
            u71 u71Var = new u71(this, i, ui8Var, (byte) 5);
            this.y = true;
            r10 r10Var = new r10();
            r10Var.b = true;
            r10Var.c = true;
            c3e a = vaf.a(new fob(r10Var));
            if (c64.k(getContext()).h()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.J;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, cyb.zm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                u71Var.a(arrayList);
                return;
            }
            sw5 a2 = sw5.a(i, bitmap);
            a.c(a2).addOnSuccessListener(new mpa(u71Var, (byte) 13)).addOnFailureListener(new yg(this, bitmap, i, ui8Var, u71Var));
            if (this.d0 == null) {
                us5 us5Var = us5.b;
                j7f.i(us5Var, "options cannot be null");
                synchronized (dp7.class) {
                    dp7Var = (dp7) zm7.c().a(dp7.class);
                }
                a69 a69Var = (a69) dp7Var.a.get(us5.class);
                j7f.h(a69Var);
                b3e b3eVar = (b3e) a69Var.get();
                b3eVar.getClass();
                qjf qjfVar = b3eVar.c;
                ?? obj2 = new Object();
                obj2.c = j8f.TYPE_THIN;
                j4c.c(1, new re1(qjfVar, new oy((eq) obj2, 1), u8f.ON_DEVICE_IMAGE_LABEL_CREATE, qjfVar.b(), (byte) 4));
                new ts5((kp6) b3eVar.a.c(us5Var), (Executor) b3eVar.b.a.get(), new xb4("vision.ica", 1L)).c(a2).addOnSuccessListener(new mpa(this, (byte) 14)).addOnFailureListener(new jja((byte) 18));
            }
            ArrayList arrayList2 = py6.d0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                qy3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
            }
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error != null && !"PACK_TITLE_INVALID".equals(tL_error.text)) {
            new m41((FrameLayout) getParent(), this.b0).t(tL_error.text, null).j();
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
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.m0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.l0.addPath(this.m0, this.k0);
        this.l0.computeBounds(this.n0, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.f(this.a).b(this, rv7.W1);
        rv7.f(this.a).b(this, rv7.Y1);
        rv7.f(this.a).b(this, rv7.X1);
        rv7.f(this.a).b(this, rv7.e2);
        rv7.f(this.a).b(this, rv7.c2);
        rv7.f(this.a).b(this, rv7.d2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            rv7.f(i).n(this, rv7.W1);
            rv7.f(this.a).n(this, rv7.Y1);
            rv7.f(this.a).n(this, rv7.X1);
            rv7.f(this.a).n(this, rv7.e2);
            rv7.f(this.a).n(this, rv7.c2);
            rv7.f(this.a).n(this, rv7.d2);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = bm.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = bm.P;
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
        rectF.inset(bm.M(-1.0f), bm.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.N.setTranslationY(-((getMeasuredWidth() / 2.0f) + bm.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.q0;
            arrayList.clear();
            if (this.j0) {
                Rect rect = this.r0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, bm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final xoc xocVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final ux1 ux1Var, final c cVar) {
        bm.g3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                gdb gdbVar;
                idb idbVar = idb.this;
                ux1 ux1Var2 = ux1Var;
                if (ux1Var2 != null && (gdbVar = idbVar.a0) != null && gdbVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    gdb gdbVar2 = idbVar.a0;
                    if (gdbVar2 != null) {
                        gdbVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    idbVar.a0 = obj;
                }
                gdb gdbVar3 = idbVar.a0;
                gdbVar3.c = str2;
                String str4 = str;
                gdbVar3.b = str4;
                gdbVar3.a = str4;
                gdbVar3.d = charSequence;
                gdbVar3.h = z;
                gdbVar3.i = j;
                gdbVar3.j = stickerSet;
                gdbVar3.k = document;
                xoc xocVar2 = xocVar;
                gdbVar3.s = xocVar2;
                gdbVar3.l = str3;
                gdbVar3.n = ux1Var2;
                gdbVar3.m = cVar;
                ArrayList arrayList = gdbVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    gdbVar3.p.add(new File(gdbVar3.b));
                }
                if (!TextUtils.isEmpty(gdbVar3.a) && !TextUtils.equals(gdbVar3.a, gdbVar3.b)) {
                    arrayList.add(new File(gdbVar3.a));
                }
                if (!TextUtils.isEmpty(gdbVar3.l)) {
                    arrayList.add(new File(gdbVar3.l));
                }
                if (!z2) {
                    idbVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        gdb gdbVar4 = idbVar.a0;
                        gdbVar4.e = py6.c0(document3, gdbVar4.c);
                        idbVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = idbVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        idbVar.b();
                    } else if (xocVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        gdb gdbVar5 = idbVar.a0;
                        String absolutePath = dib.w(dlc.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        gdbVar5.b = absolutePath;
                        idbVar.a0.r = new ab7(dlc.t0, tL_message, null, false, false);
                        idbVar.a0.r.r0 = xocVar2;
                        MediaController.y().e0(idbVar.a0.r, false, false, false);
                    } else {
                        wf4.H(idbVar.a).j0(false, 67108864, str4, true);
                    }
                }
                if (ux1Var2 == null) {
                    dt3 dt3Var = idbVar.e0;
                    if (dt3Var == null) {
                        dt3Var = new dt3(idbVar.getContext(), hi6.M0(2131746563, null));
                        idbVar.e0 = dt3Var;
                    }
                    dt3Var.setOnCancelListener(new zcb(idbVar, (byte) 1));
                    if (idbVar.e0.getParent() == null) {
                        idbVar.addView(idbVar.e0, h3f.e(-1, -1, 17));
                    }
                    dt3 dt3Var2 = idbVar.e0;
                    dt3Var2.F = true;
                    dt3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = rv7.d2;
            int i4 = rv7.c2;
            int i5 = rv7.e2;
            int i6 = rv7.X1;
            int i7 = rv7.Y1;
            int i8 = rv7.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                rv7.f(this.a).n(this, i8);
                rv7.f(this.a).n(this, i7);
                rv7.f(this.a).n(this, i6);
                rv7.f(this.a).n(this, i5);
                rv7.f(this.a).n(this, i4);
                rv7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                rv7.f(this.a).b(this, i8);
                rv7.f(this.a).b(this, i7);
                rv7.f(this.a).b(this, i6);
                rv7.f(this.a).b(this, i5);
                rv7.f(this.a).b(this, i4);
                rv7.f(this.a).b(this, i3);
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
                f2 = bm.M(-18.0f);
            }
            alpha.translationX(f2).setInterpolator(f73.h).setDuration(320L).start();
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, bm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(scb scbVar) {
        this.c0 = scbVar;
    }
}
