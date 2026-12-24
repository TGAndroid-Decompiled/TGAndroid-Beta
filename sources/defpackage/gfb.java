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
import org.telegram.tlgen.TLMethod_messages_uploadMedia;
import org.telegram.tlgen.TLMethod_stickers_addStickerToSet;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;
import org.telegram.tlgen.TLMethod_stickers_replaceSticker;
public final class gfb extends FrameLayout implements tw7 {
    public volatile boolean E;
    public dfb F;
    public float G;
    public boolean H;
    public dfb[] I;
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
    public wzb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public efb a0;
    public final gn b;
    public final k0c b0;
    public final gn c;
    public peb c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public ht3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final o78 i0;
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

    public gfb(ContextThemeWrapper contextThemeWrapper, k0c k0cVar) {
        super(contextThemeWrapper);
        this.a = -1;
        a73 a73Var = a73.h;
        this.b = new gn(0.0f, (View) null, 0L, 420L, a73Var);
        this.c = new gn(0.0f, (View) null, 0L, 420L, a73Var);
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
        this.b0 = k0cVar;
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
        addView(textView, n6f.e(-2, -2, 17));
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
        o78 o78Var = new o78(contextThemeWrapper);
        this.i0 = o78Var;
        o78Var.setAlpha(0.0f);
        o78Var.setTranslationX(-bm.M(18.0f));
        o78Var.b(0.33f, 10.0f);
        o78Var.setBrushWeight(this.G);
        o78Var.setValueOverride(new hm8(this, (byte) 22));
        o78Var.setTranslationX(-bm.M(18.0f));
        o78Var.setAlpha(0.0f);
        addView(o78Var, n6f.c(-1.0f, -1));
    }

    public static void d(dfb dfbVar, int i, int i2) {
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
        int width = dfbVar.e().getWidth();
        int height = dfbVar.e().getHeight();
        float max = Math.max(width, height);
        if (hqa.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((dfbVar.c / 90) % 2 != 0) {
            width = dfbVar.e().getHeight();
            height = dfbVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (dfbVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(dfbVar.c, dfbVar.e().getWidth() / 2.0f, dfbVar.d.getHeight() / 2.0f);
            if ((dfbVar.c / 90) % 2 != 0) {
                float height2 = (dfbVar.e().getHeight() - dfbVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(dfbVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(dfbVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        cfb cfbVar = null;
        cfb cfbVar2 = null;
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
                    cfbVar2 = new cfb(min, width3, width2);
                }
                if (cfbVar == null && z9 && iArr[i6] != 0) {
                    cfbVar = new cfb(min, width3, width2);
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
                    cfbVar2 = new cfb(min, width3, width2);
                }
                if (cfbVar != null) {
                    arrayList.add(cfbVar);
                }
                if (cfbVar2 != null) {
                    arrayList2.add(cfbVar2);
                }
                cfbVar = null;
                cfbVar2 = null;
            }
            if (z10 && z6) {
                cfbVar = new cfb(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        cfb cfbVar3 = null;
        cfb cfbVar4 = null;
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
                    cfbVar4 = new cfb(min, height4, height5);
                }
                if (cfbVar3 == null && z5 && iArr[width5] != 0) {
                    cfbVar3 = new cfb(min, height4, height5);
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
                    cfbVar4 = new cfb(min, height4, height5);
                }
                if (cfbVar3 != null) {
                    arrayList3.add(cfbVar3);
                }
                if (cfbVar4 != null) {
                    arrayList4.add(cfbVar4);
                }
                cfbVar3 = null;
                cfbVar4 = null;
            }
            if (z3 && z) {
                cfbVar3 = new cfb(min, height4, height5);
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
            cfb cfbVar5 = (cfb) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) cfbVar5).x, ((Point) cfbVar5).y);
            } else {
                path.lineTo(((Point) cfbVar5).x, ((Point) cfbVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                cfb cfbVar6 = (cfb) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) cfbVar6).x, ((Point) cfbVar6).y);
                } else {
                    path2.lineTo(((Point) cfbVar6).x, ((Point) cfbVar6).y);
                }
                i9 += 2;
            } else {
                dfb.a(dfbVar).reset();
                dfb.a(dfbVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                dfbVar.j = f10 * min2;
                dfbVar.k = f13 * min2;
                dfb.a(dfbVar).offset((-dfbVar.j) / f11, (-dfbVar.k) / f11);
                dfbVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((cfb) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            cfb cfbVar = (cfb) arrayList.get(i - 1);
            cfb cfbVar2 = (cfb) arrayList.get(i);
            i++;
            cfb cfbVar3 = (cfb) arrayList.get(i);
            int i2 = ((Point) cfbVar2).x;
            int i3 = ((Point) cfbVar).x;
            int i4 = ((Point) cfbVar3).y;
            int i5 = ((Point) cfbVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) cfbVar3).x - i3) * (((Point) cfbVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(cfbVar2);
            }
        }
        arrayList2.add((cfb) o40.h(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final efb efbVar = this.a0;
        if (efbVar != null) {
            final int i = znc.t0;
            efbVar.o = true;
            if (efbVar.m != null) {
                i();
                efbVar.m.a(efbVar.b, efbVar.e.document);
                bm.h3(new g4b((byte) 4), 250L);
            } else if (efbVar.k != null) {
                TLMethod_stickers_replaceSticker tLMethod_stickers_replaceSticker = new TLMethod_stickers_replaceSticker();
                tLMethod_stickers_replaceSticker.sticker = uz6.d0(efbVar.k, efbVar.c).document;
                tLMethod_stickers_replaceSticker.new_sticker = efbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_stickers_replaceSticker, new RequestDelegate(this) {
                    public final gfb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final gfb gfbVar = this.b;
                                final int i2 = i;
                                final efb efbVar2 = efbVar;
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final efb efbVar3 = efbVar2;
                                        int i3 = i2;
                                        final gfb gfbVar2 = gfbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    uz6.e0(i3).N1(tL_messages_stickerSet, true);
                                                    if (!uz6.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                                                        uz6.e0(i3).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var = gfbVar2.e0;
                                                    if (ht3Var != null) {
                                                        ht3Var.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar4 = efbVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            gfb gfbVar3 = gfbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar4.f.document;
                                                                    String str = efbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject3, document, str, bool);
                                                                    gfbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject3, efbVar4.f.document, efbVar4.l, Boolean.TRUE);
                                                                    gfbVar3.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar4.f.document;
                                                                    String str2 = efbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject3, document2, str2, bool2);
                                                                    gfbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar2.n(tL_error2);
                                                    gfbVar2.i();
                                                }
                                                nx1 nx1Var = efbVar3.n;
                                                if (nx1Var != null) {
                                                    nx1Var.a(Boolean.valueOf(z));
                                                    efbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    uz6.e0(i3).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    uz6.e0(i3).j2(null, tLObject3, 2, null, false, false);
                                                    ht3 ht3Var2 = gfbVar2.e0;
                                                    if (ht3Var2 != null) {
                                                        ht3Var2.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar4 = efbVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            gfb gfbVar3 = gfbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar4.f.document;
                                                                    String str = efbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar4.f.document, efbVar4.l, Boolean.TRUE);
                                                                    gfbVar3.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar4.f.document;
                                                                    String str2 = efbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    gfbVar2.n(tL_error2);
                                                    gfbVar2.i();
                                                }
                                                nx1 nx1Var2 = efbVar3.n;
                                                if (nx1Var2 != null) {
                                                    nx1Var2.a(Boolean.valueOf(z));
                                                    efbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    uz6.e0(i3).N1(tL_messages_stickerSet2, true);
                                                    if (!uz6.e0(i3).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        uz6.e0(i3).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var3 = gfbVar2.e0;
                                                    if (ht3Var3 != null) {
                                                        ht3Var3.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar4 = efbVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            gfb gfbVar3 = gfbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar4.f.document;
                                                                    String str = efbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar4.f.document, efbVar4.l, Boolean.TRUE);
                                                                    gfbVar3.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar4.f.document;
                                                                    String str2 = efbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar2.n(tL_error2);
                                                    gfbVar2.i();
                                                }
                                                nx1 nx1Var3 = efbVar3.n;
                                                if (nx1Var3 != null) {
                                                    nx1Var3.a(Boolean.valueOf(z));
                                                    efbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final gfb gfbVar2 = this.b;
                                final int i3 = i;
                                final efb efbVar3 = efbVar;
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final efb efbVar32 = efbVar3;
                                        int i32 = i3;
                                        final gfb gfbVar22 = gfbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var = gfbVar22.e0;
                                                    if (ht3Var != null) {
                                                        ht3Var.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar4 = efbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            gfb gfbVar3 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar4.f.document;
                                                                    String str = efbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar4.f.document, efbVar4.l, Boolean.TRUE);
                                                                    gfbVar3.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar4.f.document;
                                                                    String str2 = efbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var = efbVar32.n;
                                                if (nx1Var != null) {
                                                    nx1Var.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    uz6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    uz6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    ht3 ht3Var2 = gfbVar22.e0;
                                                    if (ht3Var2 != null) {
                                                        ht3Var2.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar4 = efbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            gfb gfbVar3 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar4.f.document;
                                                                    String str = efbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar4.f.document, efbVar4.l, Boolean.TRUE);
                                                                    gfbVar3.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar4.f.document;
                                                                    String str2 = efbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var2 = efbVar32.n;
                                                if (nx1Var2 != null) {
                                                    nx1Var2.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var3 = gfbVar22.e0;
                                                    if (ht3Var3 != null) {
                                                        ht3Var3.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar4 = efbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            gfb gfbVar3 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar4.f.document;
                                                                    String str = efbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar4.f.document, efbVar4.l, Boolean.TRUE);
                                                                    gfbVar3.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar4.f.document;
                                                                    String str2 = efbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var3 = efbVar32.n;
                                                if (nx1Var3 != null) {
                                                    nx1Var3.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final gfb gfbVar3 = this.b;
                                final int i4 = i;
                                final efb efbVar4 = efbVar;
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final efb efbVar32 = efbVar4;
                                        int i32 = i4;
                                        final gfb gfbVar22 = gfbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var = gfbVar22.e0;
                                                    if (ht3Var != null) {
                                                        ht3Var.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var = efbVar32.n;
                                                if (nx1Var != null) {
                                                    nx1Var.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    uz6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    uz6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    ht3 ht3Var2 = gfbVar22.e0;
                                                    if (ht3Var2 != null) {
                                                        ht3Var2.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var2 = efbVar32.n;
                                                if (nx1Var2 != null) {
                                                    nx1Var2.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var3 = gfbVar22.e0;
                                                    if (ht3Var3 != null) {
                                                        ht3Var3.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var3 = efbVar32.n;
                                                if (nx1Var3 != null) {
                                                    nx1Var3.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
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
            } else if (efbVar.d != null) {
                TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet = new TLMethod_stickers_createStickerSet();
                tLMethod_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tLMethod_stickers_createStickerSet.title = efbVar.d.toString();
                tLMethod_stickers_createStickerSet.short_name = "";
                tLMethod_stickers_createStickerSet.stickers.add(efbVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_stickers_createStickerSet, new RequestDelegate(this) {
                    public final gfb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final gfb gfbVar = this.b;
                                final int i2 = i;
                                final efb efbVar2 = efbVar;
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final efb efbVar32 = efbVar2;
                                        int i32 = i2;
                                        final gfb gfbVar22 = gfbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var = gfbVar22.e0;
                                                    if (ht3Var != null) {
                                                        ht3Var.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var = efbVar32.n;
                                                if (nx1Var != null) {
                                                    nx1Var.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    uz6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    uz6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    ht3 ht3Var2 = gfbVar22.e0;
                                                    if (ht3Var2 != null) {
                                                        ht3Var2.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var2 = efbVar32.n;
                                                if (nx1Var2 != null) {
                                                    nx1Var2.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var3 = gfbVar22.e0;
                                                    if (ht3Var3 != null) {
                                                        ht3Var3.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var3 = efbVar32.n;
                                                if (nx1Var3 != null) {
                                                    nx1Var3.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final gfb gfbVar2 = this.b;
                                final int i3 = i;
                                final efb efbVar3 = efbVar;
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final efb efbVar32 = efbVar3;
                                        int i32 = i3;
                                        final gfb gfbVar22 = gfbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var = gfbVar22.e0;
                                                    if (ht3Var != null) {
                                                        ht3Var.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var = efbVar32.n;
                                                if (nx1Var != null) {
                                                    nx1Var.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    uz6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    uz6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    ht3 ht3Var2 = gfbVar22.e0;
                                                    if (ht3Var2 != null) {
                                                        ht3Var2.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var2 = efbVar32.n;
                                                if (nx1Var2 != null) {
                                                    nx1Var2.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var3 = gfbVar22.e0;
                                                    if (ht3Var3 != null) {
                                                        ht3Var3.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var3 = efbVar32.n;
                                                if (nx1Var3 != null) {
                                                    nx1Var3.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final gfb gfbVar3 = this.b;
                                final int i4 = i;
                                final efb efbVar4 = efbVar;
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final efb efbVar32 = efbVar4;
                                        int i32 = i4;
                                        final gfb gfbVar22 = gfbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var = gfbVar22.e0;
                                                    if (ht3Var != null) {
                                                        ht3Var.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var = efbVar32.n;
                                                if (nx1Var != null) {
                                                    nx1Var.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    uz6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    uz6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    ht3 ht3Var2 = gfbVar22.e0;
                                                    if (ht3Var2 != null) {
                                                        ht3Var2.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var2 = efbVar32.n;
                                                if (nx1Var2 != null) {
                                                    nx1Var2.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var3 = gfbVar22.e0;
                                                    if (ht3Var3 != null) {
                                                        ht3Var3.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var3 = efbVar32.n;
                                                if (nx1Var3 != null) {
                                                    nx1Var3.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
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
            } else if (efbVar.h) {
                i();
                xw7.f(i).m(xw7.y3, Boolean.FALSE);
                bm.h3(new mcb(efbVar, (byte) 4), 350L);
                nx1 nx1Var = efbVar.n;
                if (nx1Var != null) {
                    nx1Var.a(Boolean.TRUE);
                }
            } else if (efbVar.i != 0) {
                pia.B(i).t0(efbVar.f.document, null, efbVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                ht3 ht3Var = this.e0;
                if (ht3Var != null) {
                    ht3Var.setProgress(1.0f);
                }
                bm.h3(new cm7(this, i, (byte) 25), 450L);
                nx1 nx1Var2 = efbVar.n;
                if (nx1Var2 != null) {
                    nx1Var2.a(Boolean.TRUE);
                    efbVar.n = null;
                }
            } else if (efbVar.j != null) {
                TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet = new TLMethod_stickers_addStickerToSet();
                tLMethod_stickers_addStickerToSet.stickerset = uz6.c0(efbVar.j);
                tLMethod_stickers_addStickerToSet.sticker = efbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_stickers_addStickerToSet, new RequestDelegate(this) {
                    public final gfb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final gfb gfbVar = this.b;
                                final int i2 = i;
                                final efb efbVar2 = efbVar;
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final efb efbVar32 = efbVar2;
                                        int i32 = i2;
                                        final gfb gfbVar22 = gfbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var2 = gfbVar22.e0;
                                                    if (ht3Var2 != null) {
                                                        ht3Var2.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var3 = efbVar32.n;
                                                if (nx1Var3 != null) {
                                                    nx1Var3.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    uz6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    uz6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    ht3 ht3Var22 = gfbVar22.e0;
                                                    if (ht3Var22 != null) {
                                                        ht3Var22.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var22 = efbVar32.n;
                                                if (nx1Var22 != null) {
                                                    nx1Var22.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var3 = gfbVar22.e0;
                                                    if (ht3Var3 != null) {
                                                        ht3Var3.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var32 = efbVar32.n;
                                                if (nx1Var32 != null) {
                                                    nx1Var32.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final gfb gfbVar2 = this.b;
                                final int i3 = i;
                                final efb efbVar3 = efbVar;
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final efb efbVar32 = efbVar3;
                                        int i32 = i3;
                                        final gfb gfbVar22 = gfbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var2 = gfbVar22.e0;
                                                    if (ht3Var2 != null) {
                                                        ht3Var2.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var3 = efbVar32.n;
                                                if (nx1Var3 != null) {
                                                    nx1Var3.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    uz6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    uz6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    ht3 ht3Var22 = gfbVar22.e0;
                                                    if (ht3Var22 != null) {
                                                        ht3Var22.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var22 = efbVar32.n;
                                                if (nx1Var22 != null) {
                                                    nx1Var22.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var3 = gfbVar22.e0;
                                                    if (ht3Var3 != null) {
                                                        ht3Var3.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var32 = efbVar32.n;
                                                if (nx1Var32 != null) {
                                                    nx1Var32.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final gfb gfbVar3 = this.b;
                                final int i4 = i;
                                final efb efbVar4 = efbVar;
                                bm.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final efb efbVar32 = efbVar4;
                                        int i32 = i4;
                                        final gfb gfbVar22 = gfbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var2 = gfbVar22.e0;
                                                    if (ht3Var2 != null) {
                                                        ht3Var2.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var3 = efbVar32.n;
                                                if (nx1Var3 != null) {
                                                    nx1Var3.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    uz6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    uz6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    ht3 ht3Var22 = gfbVar22.e0;
                                                    if (ht3Var22 != null) {
                                                        ht3Var22.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var22 = efbVar32.n;
                                                if (nx1Var22 != null) {
                                                    nx1Var22.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    uz6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!uz6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        uz6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ht3 ht3Var3 = gfbVar22.e0;
                                                    if (ht3Var3 != null) {
                                                        ht3Var3.setProgress(1.0f);
                                                    }
                                                    bm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            efb efbVar42 = efbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            gfb gfbVar32 = gfbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    xw7 f = xw7.f(znc.t0);
                                                                    TLRPC.Document document = efbVar42.f.document;
                                                                    String str = efbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    gfbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    xw7.f(znc.t0).m(222, Boolean.FALSE, tLObject32, efbVar42.f.document, efbVar42.l, Boolean.TRUE);
                                                                    gfbVar32.i();
                                                                    return;
                                                                default:
                                                                    xw7 f2 = xw7.f(znc.t0);
                                                                    TLRPC.Document document2 = efbVar42.f.document;
                                                                    String str2 = efbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    gfbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    gfbVar22.n(tL_error2);
                                                    gfbVar22.i();
                                                }
                                                nx1 nx1Var32 = efbVar32.n;
                                                if (nx1Var32 != null) {
                                                    nx1Var32.a(Boolean.valueOf(z));
                                                    efbVar32.n = null;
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
                dfb[] dfbVarArr = this.I;
                if (i >= dfbVarArr.length) {
                    break;
                }
                dfb dfbVar = dfbVarArr[i];
                if (dfbVar != null) {
                    dfbVar.h();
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
        efb efbVar = this.a0;
        if (efbVar != null) {
            if (!efbVar.o) {
                efbVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        efb efbVar;
        if (i == xw7.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            efb efbVar2 = this.a0;
            if (efbVar2 != null && str.equalsIgnoreCase(efbVar2.b)) {
                efb efbVar3 = this.a0;
                efbVar3.g = inputFile;
                TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia = new TLMethod_messages_uploadMedia();
                tLMethod_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tLMethod_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = efbVar3.g;
                if (efbVar3.s != null) {
                    tL_inputMediaUploadedDocument.mime_type = "video/webm";
                } else {
                    tL_inputMediaUploadedDocument.mime_type = "image/webp";
                }
                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                tL_documentAttributeSticker.alt = efbVar3.c;
                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                tLMethod_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
                ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_messages_uploadMedia, new nwa(this, efbVar3, (byte) 9), 2);
            }
        } else if (i == xw7.Y1) {
            String str2 = (String) objArr[0];
            efb efbVar4 = this.a0;
            if (efbVar4 != null && str2.equalsIgnoreCase(efbVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    efb efbVar5 = this.a0;
                    efbVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, efbVar5.u);
                    ht3 ht3Var = this.e0;
                    if (ht3Var != null) {
                        ht3Var.setProgress(this.a0.b());
                    }
                }
            }
        } else if (i == xw7.X1) {
            String str3 = (String) objArr[0];
            efb efbVar6 = this.a0;
            if (efbVar6 != null && str3.equalsIgnoreCase(efbVar6.b)) {
                i();
            }
        } else if (i == xw7.c2) {
            efb efbVar7 = this.a0;
            if (efbVar7 != null && objArr[0] == efbVar7.r) {
                uf4.I(znc.t0).k0(false, 67108864, this.a0.b, true);
            }
        } else if (i == xw7.d2) {
            efb efbVar8 = this.a0;
            if (efbVar8 != null && objArr[0] == efbVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.a0.r.r0.X = true;
                uf4.I(this.a).p(str4, false, Math.max(1L, longValue3), longValue4, f);
                efb efbVar9 = this.a0;
                efbVar9.t = Math.max(efbVar9.t, floatValue);
                ht3 ht3Var2 = this.e0;
                if (ht3Var2 != null) {
                    ht3Var2.setProgress(this.a0.b());
                }
            }
        } else if (i == xw7.e2 && (efbVar = this.a0) != null && objArr[0] == efbVar.r) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gfb.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        dfb dfbVar = this.F;
        if (dfbVar != null) {
            this.L = bitmap;
            if (dfbVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                dfb dfbVar2 = this.F;
                if (dfbVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    dfb dfbVar3 = this.F;
                    matrix.postRotate(dfbVar3.c, dfbVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
                    dfb dfbVar4 = this.F;
                    if ((dfbVar4.c / 90) % 2 != 0) {
                        float height = (dfbVar4.e().getHeight() - this.F.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.F.d().getHeight(), bitmap.getHeight() / this.F.d().getWidth());
                    canvas.drawBitmap(this.F.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(dfbVar2.d(), (Rect) null, rect, paint);
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void g() {
        this.b.f(false, 0.0f);
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.O = null;
        }
        setOnClickListener(null);
        setClickable(false);
        TextView textView = this.N;
        textView.animate().cancel();
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(a73.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.Q;
    }

    public float getSegmentBorderImageWidth() {
        return this.P;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        dfb dfbVar;
        if (this.M && (dfbVar = this.F) != null) {
            return dfbVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public wzb getThanosEffect() {
        if (!wzb.c()) {
            return null;
        }
        if (this.T == null) {
            wzb wzbVar = new wzb(getContext(), new web(this, (byte) 0));
            this.T = wzbVar;
            addView(wzbVar, n6f.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        boolean z3;
        float e;
        gn gnVar = this.c;
        gnVar.a = viewGroup;
        boolean z4 = this.j0;
        if (z4 || gnVar.c > 0.0f) {
            if (viewGroup == null) {
                e = 1.0f;
            } else {
                if (z4 && !z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                e = gnVar.e(z3);
            }
            dfb[] dfbVarArr = this.I;
            if (dfbVarArr != null) {
                for (dfb dfbVar : dfbVarArr) {
                    if (dfbVar != null && dfbVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            dfbVar.c(f, e, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        ht3 ht3Var = this.e0;
        if (ht3Var != null) {
            ht3Var.a();
            this.e0 = null;
        }
    }

    public final dfb j(float f, float f2) {
        int width;
        int height;
        if (this.J != null) {
            int i = 0;
            while (true) {
                dfb[] dfbVarArr = this.I;
                if (i < dfbVarArr.length) {
                    dfb dfbVar = dfbVarArr[i];
                    if (dfbVar != null) {
                        int i2 = (dfbVar.c / 90) % 2;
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
                            return dfbVar;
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
        dfb[] dfbVarArr = this.I;
        if (dfbVarArr != null) {
            for (dfb dfbVar : dfbVarArr) {
                if (dfbVar != null && (bitmap = dfbVar.e) != null) {
                    bitmap.recycle();
                    dfbVar.e = null;
                    Bitmap bitmap2 = dfbVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        dfbVar.g = null;
                    }
                    d(dfbVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, mk8 mk8Var) {
        int i4;
        int i5;
        iq7 iq7Var;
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
            r71 r71Var = new r71(this, i, mk8Var, (byte) 6);
            this.y = true;
            r10 r10Var = new r10();
            r10Var.b = true;
            r10Var.c = true;
            p6e a = eef.a(new rqb(r10Var));
            if (b64.k(getContext()).h()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.J;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, p0c.zm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                r71Var.a(arrayList);
                return;
            }
            fx5 a2 = fx5.a(i, bitmap);
            a.d(a2).addOnSuccessListener(new eea(r71Var, (byte) 17)).addOnFailureListener(new yg(this, bitmap, i, mk8Var, r71Var));
            if (this.d0 == null) {
                it5 it5Var = it5.b;
                raf.i(it5Var, "options cannot be null");
                synchronized (iq7.class) {
                    iq7Var = (iq7) eo7.c().a(iq7.class);
                }
                x79 x79Var = (x79) iq7Var.a.get(it5.class);
                raf.h(x79Var);
                o6e o6eVar = (o6e) x79Var.get();
                o6eVar.getClass();
                cnf cnfVar = o6eVar.c;
                ?? obj2 = new Object();
                obj2.c = vbf.TYPE_THIN;
                m0c.c(1, new ne1(cnfVar, new oy((eq) obj2, 1), gcf.ON_DEVICE_IMAGE_LABEL_CREATE, cnfVar.b(), (byte) 4));
                new ht5((bq6) o6eVar.a.c(it5Var), (Executor) o6eVar.b.a.get(), new vb4("vision.ica", 1L)).d(a2).addOnSuccessListener(new eea(this, (byte) 18)).addOnFailureListener(new ila((byte) 18));
            }
            ArrayList arrayList2 = uz6.e0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                sy3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
            }
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error != null && !"PACK_TITLE_INVALID".equals(tL_error.text)) {
            new j41((FrameLayout) getParent(), this.b0).t(tL_error.text, null).j();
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
        xw7.f(this.a).b(this, xw7.W1);
        xw7.f(this.a).b(this, xw7.Y1);
        xw7.f(this.a).b(this, xw7.X1);
        xw7.f(this.a).b(this, xw7.e2);
        xw7.f(this.a).b(this, xw7.c2);
        xw7.f(this.a).b(this, xw7.d2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            xw7.f(i).n(this, xw7.W1);
            xw7.f(this.a).n(this, xw7.Y1);
            xw7.f(this.a).n(this, xw7.X1);
            xw7.f(this.a).n(this, xw7.e2);
            xw7.f(this.a).n(this, xw7.c2);
            xw7.f(this.a).n(this, xw7.d2);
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

    public final void p(final String str, final fsc fscVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final nx1 nx1Var, final c cVar) {
        bm.h3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                efb efbVar;
                gfb gfbVar = gfb.this;
                nx1 nx1Var2 = nx1Var;
                if (nx1Var2 != null && (efbVar = gfbVar.a0) != null && efbVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    efb efbVar2 = gfbVar.a0;
                    if (efbVar2 != null) {
                        efbVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    gfbVar.a0 = obj;
                }
                efb efbVar3 = gfbVar.a0;
                efbVar3.c = str2;
                String str4 = str;
                efbVar3.b = str4;
                efbVar3.a = str4;
                efbVar3.d = charSequence;
                efbVar3.h = z;
                efbVar3.i = j;
                efbVar3.j = stickerSet;
                efbVar3.k = document;
                fsc fscVar2 = fscVar;
                efbVar3.s = fscVar2;
                efbVar3.l = str3;
                efbVar3.n = nx1Var2;
                efbVar3.m = cVar;
                ArrayList arrayList = efbVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    efbVar3.p.add(new File(efbVar3.b));
                }
                if (!TextUtils.isEmpty(efbVar3.a) && !TextUtils.equals(efbVar3.a, efbVar3.b)) {
                    arrayList.add(new File(efbVar3.a));
                }
                if (!TextUtils.isEmpty(efbVar3.l)) {
                    arrayList.add(new File(efbVar3.l));
                }
                if (!z2) {
                    gfbVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        efb efbVar4 = gfbVar.a0;
                        efbVar4.e = uz6.d0(document3, efbVar4.c);
                        gfbVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = gfbVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        gfbVar.b();
                    } else if (fscVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        efb efbVar5 = gfbVar.a0;
                        String absolutePath = hkb.w(znc.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        efbVar5.b = absolutePath;
                        gfbVar.a0.r = new fc7(znc.t0, tL_message, null, false, false);
                        gfbVar.a0.r.r0 = fscVar2;
                        MediaController.y().e0(gfbVar.a0.r, false, false, false);
                    } else {
                        uf4.I(gfbVar.a).k0(false, 67108864, str4, true);
                    }
                }
                if (nx1Var2 == null) {
                    ht3 ht3Var = gfbVar.e0;
                    if (ht3Var == null) {
                        ht3Var = new ht3(gfbVar.getContext(), wi6.M0(2131746513, null));
                        gfbVar.e0 = ht3Var;
                    }
                    ht3Var.setOnCancelListener(new web(gfbVar, (byte) 1));
                    if (gfbVar.e0.getParent() == null) {
                        gfbVar.addView(gfbVar.e0, n6f.e(-1, -1, 17));
                    }
                    ht3 ht3Var2 = gfbVar.e0;
                    ht3Var2.F = true;
                    ht3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = xw7.d2;
            int i4 = xw7.c2;
            int i5 = xw7.e2;
            int i6 = xw7.X1;
            int i7 = xw7.Y1;
            int i8 = xw7.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                xw7.f(this.a).n(this, i8);
                xw7.f(this.a).n(this, i7);
                xw7.f(this.a).n(this, i6);
                xw7.f(this.a).n(this, i5);
                xw7.f(this.a).n(this, i4);
                xw7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                xw7.f(this.a).b(this, i8);
                xw7.f(this.a).b(this, i7);
                xw7.f(this.a).b(this, i6);
                xw7.f(this.a).b(this, i5);
                xw7.f(this.a).b(this, i4);
                xw7.f(this.a).b(this, i3);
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
            alpha.translationX(f2).setInterpolator(a73.h).setDuration(320L).start();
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

    public void setStickerCutOutBtn(peb pebVar) {
        this.c0 = pebVar;
    }
}
