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
public final class h6b extends FrameLayout implements kp7 {
    public volatile boolean E;
    public e6b F;
    public float G;
    public boolean H;
    public e6b[] I;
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
    public iqb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public f6b a0;
    public final mn b;
    public final wqb b0;
    public final mn c;
    public r5b c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public lr3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final pz7 i0;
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

    public h6b(ContextThemeWrapper contextThemeWrapper, wqb wqbVar) {
        super(contextThemeWrapper);
        this.a = -1;
        r53 r53Var = r53.h;
        this.b = new mn(0.0f, (View) null, 0L, 420L, r53Var);
        this.c = new mn(0.0f, (View) null, 0L, 420L, r53Var);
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
        this.b0 = wqbVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(hm.L(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{hm.L(5.0f), hm.L(10.0f)}, 0.5f));
        paint.setShadowLayer(hm.N(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(140);
        TextView textView = new TextView(contextThemeWrapper);
        this.N = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, dve.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(hm.L(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(hm.L(20.0f)));
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(hm.L(4.0f), blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(hm.L(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(hm.L(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(hm.L(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        pz7 pz7Var = new pz7(contextThemeWrapper);
        this.i0 = pz7Var;
        pz7Var.setAlpha(0.0f);
        pz7Var.setTranslationX(-hm.L(18.0f));
        pz7Var.b(0.33f, 10.0f);
        pz7Var.setBrushWeight(this.G);
        pz7Var.setValueOverride(new et8(this, (byte) 16));
        pz7Var.setTranslationX(-hm.L(18.0f));
        pz7Var.setAlpha(0.0f);
        addView(pz7Var, dve.c(-1.0f, -1));
    }

    public static void d(e6b e6bVar, int i, int i2) {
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
        int width = e6bVar.e().getWidth();
        int height = e6bVar.e().getHeight();
        float max = Math.max(width, height);
        if (rha.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((e6bVar.c / 90) % 2 != 0) {
            width = e6bVar.e().getHeight();
            height = e6bVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (e6bVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(e6bVar.c, e6bVar.e().getWidth() / 2.0f, e6bVar.d.getHeight() / 2.0f);
            if ((e6bVar.c / 90) % 2 != 0) {
                float height2 = (e6bVar.e().getHeight() - e6bVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(e6bVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(e6bVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        d6b d6bVar = null;
        d6b d6bVar2 = null;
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
                    d6bVar2 = new d6b(min, width3, width2);
                }
                if (d6bVar == null && z9 && iArr[i6] != 0) {
                    d6bVar = new d6b(min, width3, width2);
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
                    d6bVar2 = new d6b(min, width3, width2);
                }
                if (d6bVar != null) {
                    arrayList.add(d6bVar);
                }
                if (d6bVar2 != null) {
                    arrayList2.add(d6bVar2);
                }
                d6bVar = null;
                d6bVar2 = null;
            }
            if (z10 && z6) {
                d6bVar = new d6b(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        d6b d6bVar3 = null;
        d6b d6bVar4 = null;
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
                    d6bVar4 = new d6b(min, height4, height5);
                }
                if (d6bVar3 == null && z5 && iArr[width5] != 0) {
                    d6bVar3 = new d6b(min, height4, height5);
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
                    d6bVar4 = new d6b(min, height4, height5);
                }
                if (d6bVar3 != null) {
                    arrayList3.add(d6bVar3);
                }
                if (d6bVar4 != null) {
                    arrayList4.add(d6bVar4);
                }
                d6bVar3 = null;
                d6bVar4 = null;
            }
            if (z3 && z) {
                d6bVar3 = new d6b(min, height4, height5);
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
            d6b d6bVar5 = (d6b) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) d6bVar5).x, ((Point) d6bVar5).y);
            } else {
                path.lineTo(((Point) d6bVar5).x, ((Point) d6bVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                d6b d6bVar6 = (d6b) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) d6bVar6).x, ((Point) d6bVar6).y);
                } else {
                    path2.lineTo(((Point) d6bVar6).x, ((Point) d6bVar6).y);
                }
                i9 += 2;
            } else {
                e6b.a(e6bVar).reset();
                e6b.a(e6bVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                e6bVar.j = f10 * min2;
                e6bVar.k = f13 * min2;
                e6b.a(e6bVar).offset((-e6bVar.j) / f11, (-e6bVar.k) / f11);
                e6bVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((d6b) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            d6b d6bVar = (d6b) arrayList.get(i - 1);
            d6b d6bVar2 = (d6b) arrayList.get(i);
            i++;
            d6b d6bVar3 = (d6b) arrayList.get(i);
            int i2 = ((Point) d6bVar2).x;
            int i3 = ((Point) d6bVar).x;
            int i4 = ((Point) d6bVar3).y;
            int i5 = ((Point) d6bVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) d6bVar3).x - i3) * (((Point) d6bVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(d6bVar2);
            }
        }
        arrayList2.add((d6b) b10.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final f6b f6bVar = this.a0;
        if (f6bVar != null) {
            final int i = aec.t0;
            f6bVar.o = true;
            if (f6bVar.m != null) {
                i();
                f6bVar.m.a(f6bVar.b, f6bVar.e.document);
                hm.d3(new jva((byte) 3), 250L);
            } else if (f6bVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = iu6.c0(f6bVar.k, f6bVar.c).document;
                tL_stickers_replaceSticker.new_sticker = f6bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) {
                    public final h6b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final h6b h6bVar = this.b;
                                final int i2 = i;
                                final f6b f6bVar2 = f6bVar;
                                hm.c3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final f6b f6bVar3 = f6bVar2;
                                        int i3 = i2;
                                        final h6b h6bVar2 = h6bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    iu6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!iu6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        iu6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = h6bVar2.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar4 = f6bVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            h6b h6bVar3 = h6bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar4.f.document;
                                                                    String str = f6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject3, document, str, bool);
                                                                    h6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject3, f6bVar4.f.document, f6bVar4.l, Boolean.TRUE);
                                                                    h6bVar3.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar4.f.document;
                                                                    String str2 = f6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject3, document2, str2, bool2);
                                                                    h6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar2.n(tL_error2);
                                                    h6bVar2.i();
                                                }
                                                ox1 ox1Var = f6bVar3.n;
                                                if (ox1Var != null) {
                                                    ox1Var.a(Boolean.valueOf(z));
                                                    f6bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    iu6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    iu6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = h6bVar2.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar4 = f6bVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            h6b h6bVar3 = h6bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar4.f.document;
                                                                    String str = f6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar4.f.document, f6bVar4.l, Boolean.TRUE);
                                                                    h6bVar3.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar4.f.document;
                                                                    String str2 = f6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    h6bVar2.n(tL_error2);
                                                    h6bVar2.i();
                                                }
                                                ox1 ox1Var2 = f6bVar3.n;
                                                if (ox1Var2 != null) {
                                                    ox1Var2.a(Boolean.valueOf(z));
                                                    f6bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    iu6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!iu6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        iu6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = h6bVar2.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar4 = f6bVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            h6b h6bVar3 = h6bVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar4.f.document;
                                                                    String str = f6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar4.f.document, f6bVar4.l, Boolean.TRUE);
                                                                    h6bVar3.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar4.f.document;
                                                                    String str2 = f6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar2.n(tL_error2);
                                                    h6bVar2.i();
                                                }
                                                ox1 ox1Var3 = f6bVar3.n;
                                                if (ox1Var3 != null) {
                                                    ox1Var3.a(Boolean.valueOf(z));
                                                    f6bVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final h6b h6bVar2 = this.b;
                                final int i3 = i;
                                final f6b f6bVar3 = f6bVar;
                                hm.c3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final f6b f6bVar32 = f6bVar3;
                                        int i32 = i3;
                                        final h6b h6bVar22 = h6bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = h6bVar22.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar4 = f6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            h6b h6bVar3 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar4.f.document;
                                                                    String str = f6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar4.f.document, f6bVar4.l, Boolean.TRUE);
                                                                    h6bVar3.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar4.f.document;
                                                                    String str2 = f6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var = f6bVar32.n;
                                                if (ox1Var != null) {
                                                    ox1Var.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    iu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    iu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = h6bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar4 = f6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            h6b h6bVar3 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar4.f.document;
                                                                    String str = f6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar4.f.document, f6bVar4.l, Boolean.TRUE);
                                                                    h6bVar3.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar4.f.document;
                                                                    String str2 = f6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var2 = f6bVar32.n;
                                                if (ox1Var2 != null) {
                                                    ox1Var2.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = h6bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar4 = f6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            h6b h6bVar3 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar4.f.document;
                                                                    String str = f6bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar3.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar4.f.document, f6bVar4.l, Boolean.TRUE);
                                                                    h6bVar3.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar4.f.document;
                                                                    String str2 = f6bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var3 = f6bVar32.n;
                                                if (ox1Var3 != null) {
                                                    ox1Var3.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final h6b h6bVar3 = this.b;
                                final int i4 = i;
                                final f6b f6bVar4 = f6bVar;
                                hm.c3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final f6b f6bVar32 = f6bVar4;
                                        int i32 = i4;
                                        final h6b h6bVar22 = h6bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = h6bVar22.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var = f6bVar32.n;
                                                if (ox1Var != null) {
                                                    ox1Var.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    iu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    iu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = h6bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var2 = f6bVar32.n;
                                                if (ox1Var2 != null) {
                                                    ox1Var2.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = h6bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var3 = f6bVar32.n;
                                                if (ox1Var3 != null) {
                                                    ox1Var3.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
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
            } else if (f6bVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = f6bVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(f6bVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) {
                    public final h6b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final h6b h6bVar = this.b;
                                final int i2 = i;
                                final f6b f6bVar2 = f6bVar;
                                hm.c3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final f6b f6bVar32 = f6bVar2;
                                        int i32 = i2;
                                        final h6b h6bVar22 = h6bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = h6bVar22.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var = f6bVar32.n;
                                                if (ox1Var != null) {
                                                    ox1Var.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    iu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    iu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = h6bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var2 = f6bVar32.n;
                                                if (ox1Var2 != null) {
                                                    ox1Var2.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = h6bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var3 = f6bVar32.n;
                                                if (ox1Var3 != null) {
                                                    ox1Var3.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final h6b h6bVar2 = this.b;
                                final int i3 = i;
                                final f6b f6bVar3 = f6bVar;
                                hm.c3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final f6b f6bVar32 = f6bVar3;
                                        int i32 = i3;
                                        final h6b h6bVar22 = h6bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = h6bVar22.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var = f6bVar32.n;
                                                if (ox1Var != null) {
                                                    ox1Var.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    iu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    iu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = h6bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var2 = f6bVar32.n;
                                                if (ox1Var2 != null) {
                                                    ox1Var2.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = h6bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var3 = f6bVar32.n;
                                                if (ox1Var3 != null) {
                                                    ox1Var3.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final h6b h6bVar3 = this.b;
                                final int i4 = i;
                                final f6b f6bVar4 = f6bVar;
                                hm.c3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final f6b f6bVar32 = f6bVar4;
                                        int i32 = i4;
                                        final h6b h6bVar22 = h6bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = h6bVar22.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var = f6bVar32.n;
                                                if (ox1Var != null) {
                                                    ox1Var.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    iu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    iu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = h6bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var2 = f6bVar32.n;
                                                if (ox1Var2 != null) {
                                                    ox1Var2.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = h6bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var3 = f6bVar32.n;
                                                if (ox1Var3 != null) {
                                                    ox1Var3.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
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
            } else if (f6bVar.h) {
                i();
                op7.f(i).m(op7.t3, Boolean.FALSE);
                hm.d3(new mma(f6bVar, (byte) 22), 350L);
                ox1 ox1Var = f6bVar.n;
                if (ox1Var != null) {
                    ox1Var.a(Boolean.TRUE);
                }
            } else if (f6bVar.i != 0) {
                jaa.B(i).t0(f6bVar.f.document, null, f6bVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                lr3 lr3Var = this.e0;
                if (lr3Var != null) {
                    lr3Var.setProgress(1.0f);
                }
                hm.d3(new rg7(this, i, (byte) 19), 450L);
                ox1 ox1Var2 = f6bVar.n;
                if (ox1Var2 != null) {
                    ox1Var2.a(Boolean.TRUE);
                    f6bVar.n = null;
                }
            } else if (f6bVar.j != null) {
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                tL_stickers_addStickerToSet.stickerset = iu6.b0(f6bVar.j);
                tL_stickers_addStickerToSet.sticker = f6bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) {
                    public final h6b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final h6b h6bVar = this.b;
                                final int i2 = i;
                                final f6b f6bVar2 = f6bVar;
                                hm.c3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final f6b f6bVar32 = f6bVar2;
                                        int i32 = i2;
                                        final h6b h6bVar22 = h6bVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var2 = h6bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var3 = f6bVar32.n;
                                                if (ox1Var3 != null) {
                                                    ox1Var3.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    iu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    iu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var22 = h6bVar22.e0;
                                                    if (lr3Var22 != null) {
                                                        lr3Var22.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var22 = f6bVar32.n;
                                                if (ox1Var22 != null) {
                                                    ox1Var22.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = h6bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var32 = f6bVar32.n;
                                                if (ox1Var32 != null) {
                                                    ox1Var32.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final h6b h6bVar2 = this.b;
                                final int i3 = i;
                                final f6b f6bVar3 = f6bVar;
                                hm.c3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final f6b f6bVar32 = f6bVar3;
                                        int i32 = i3;
                                        final h6b h6bVar22 = h6bVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var2 = h6bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var3 = f6bVar32.n;
                                                if (ox1Var3 != null) {
                                                    ox1Var3.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    iu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    iu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var22 = h6bVar22.e0;
                                                    if (lr3Var22 != null) {
                                                        lr3Var22.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var22 = f6bVar32.n;
                                                if (ox1Var22 != null) {
                                                    ox1Var22.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = h6bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var32 = f6bVar32.n;
                                                if (ox1Var32 != null) {
                                                    ox1Var32.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final h6b h6bVar3 = this.b;
                                final int i4 = i;
                                final f6b f6bVar4 = f6bVar;
                                hm.c3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final f6b f6bVar32 = f6bVar4;
                                        int i32 = i4;
                                        final h6b h6bVar22 = h6bVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var2 = h6bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var3 = f6bVar32.n;
                                                if (ox1Var3 != null) {
                                                    ox1Var3.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    iu6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    iu6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var22 = h6bVar22.e0;
                                                    if (lr3Var22 != null) {
                                                        lr3Var22.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var22 = f6bVar32.n;
                                                if (ox1Var22 != null) {
                                                    ox1Var22.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    iu6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!iu6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        iu6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = h6bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    hm.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            f6b f6bVar42 = f6bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            h6b h6bVar32 = h6bVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    op7 f = op7.f(aec.t0);
                                                                    TLRPC.Document document = f6bVar42.f.document;
                                                                    String str = f6bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(217, bool, tLObject32, document, str, bool);
                                                                    h6bVar32.i();
                                                                    return;
                                                                case 1:
                                                                    op7.f(aec.t0).m(217, Boolean.FALSE, tLObject32, f6bVar42.f.document, f6bVar42.l, Boolean.TRUE);
                                                                    h6bVar32.i();
                                                                    return;
                                                                default:
                                                                    op7 f2 = op7.f(aec.t0);
                                                                    TLRPC.Document document2 = f6bVar42.f.document;
                                                                    String str2 = f6bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(217, bool2, tLObject32, document2, str2, bool2);
                                                                    h6bVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    h6bVar22.n(tL_error2);
                                                    h6bVar22.i();
                                                }
                                                ox1 ox1Var32 = f6bVar32.n;
                                                if (ox1Var32 != null) {
                                                    ox1Var32.a(Boolean.valueOf(z));
                                                    f6bVar32.n = null;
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
                e6b[] e6bVarArr = this.I;
                if (i >= e6bVarArr.length) {
                    break;
                }
                e6b e6bVar = e6bVarArr[i];
                if (e6bVar != null) {
                    e6bVar.h();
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
        f6b f6bVar = this.a0;
        if (f6bVar != null) {
            if (!f6bVar.o) {
                f6bVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f6b f6bVar;
        if (i == op7.U1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            f6b f6bVar2 = this.a0;
            if (f6bVar2 != null && str.equalsIgnoreCase(f6bVar2.b)) {
                f6b f6bVar3 = this.a0;
                f6bVar3.g = inputFile;
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = f6bVar3.g;
                if (f6bVar3.s != null) {
                    tL_inputMediaUploadedDocument.mime_type = "video/webm";
                } else {
                    tL_inputMediaUploadedDocument.mime_type = "image/webp";
                }
                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                tL_documentAttributeSticker.alt = f6bVar3.c;
                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
                ConnectionsManager.getInstance(aec.t0).sendRequest(tL_messages_uploadMedia, new dva(this, f6bVar3, (byte) 5), 2);
            }
        } else if (i == op7.W1) {
            String str2 = (String) objArr[0];
            f6b f6bVar4 = this.a0;
            if (f6bVar4 != null && str2.equalsIgnoreCase(f6bVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    f6b f6bVar5 = this.a0;
                    f6bVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, f6bVar5.u);
                    lr3 lr3Var = this.e0;
                    if (lr3Var != null) {
                        lr3Var.setProgress(this.a0.b());
                    }
                }
            }
        } else if (i == op7.V1) {
            String str3 = (String) objArr[0];
            f6b f6bVar6 = this.a0;
            if (f6bVar6 != null && str3.equalsIgnoreCase(f6bVar6.b)) {
                i();
            }
        } else if (i == op7.a2) {
            f6b f6bVar7 = this.a0;
            if (f6bVar7 != null && objArr[0] == f6bVar7.r) {
                ad4.G(aec.t0).h0(false, 67108864, this.a0.b, true);
            }
        } else if (i == op7.b2) {
            f6b f6bVar8 = this.a0;
            if (f6bVar8 != null && objArr[0] == f6bVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.a0.r.r0.X = true;
                ad4.G(this.a).n(str4, false, Math.max(1L, longValue3), longValue4, f);
                f6b f6bVar9 = this.a0;
                f6bVar9.t = Math.max(f6bVar9.t, floatValue);
                lr3 lr3Var2 = this.e0;
                if (lr3Var2 != null) {
                    lr3Var2.setProgress(this.a0.b());
                }
            }
        } else if (i == op7.c2 && (f6bVar = this.a0) != null && objArr[0] == f6bVar.r) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6b.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        e6b e6bVar = this.F;
        if (e6bVar != null) {
            this.L = bitmap;
            if (e6bVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                e6b e6bVar2 = this.F;
                if (e6bVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    e6b e6bVar3 = this.F;
                    matrix.postRotate(e6bVar3.c, e6bVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
                    e6b e6bVar4 = this.F;
                    if ((e6bVar4.c / 90) % 2 != 0) {
                        float height = (e6bVar4.e().getHeight() - this.F.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.F.d().getHeight(), bitmap.getHeight() / this.F.d().getWidth());
                    canvas.drawBitmap(this.F.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(e6bVar2.d(), (Rect) null, rect, paint);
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
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(r53.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.Q;
    }

    public float getSegmentBorderImageWidth() {
        return this.P;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        e6b e6bVar;
        if (this.M && (e6bVar = this.F) != null) {
            return e6bVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public iqb getThanosEffect() {
        if (!iqb.c()) {
            return null;
        }
        if (this.T == null) {
            iqb iqbVar = new iqb(getContext(), new y5b(this, (byte) 0));
            this.T = iqbVar;
            addView(iqbVar, dve.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        boolean z3;
        float d;
        mn mnVar = this.c;
        mnVar.a = viewGroup;
        boolean z4 = this.j0;
        if (z4 || mnVar.c > 0.0f) {
            if (viewGroup == null) {
                d = 1.0f;
            } else {
                if (z4 && !z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d = mnVar.d(z3);
            }
            e6b[] e6bVarArr = this.I;
            if (e6bVarArr != null) {
                for (e6b e6bVar : e6bVarArr) {
                    if (e6bVar != null && e6bVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            e6bVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        lr3 lr3Var = this.e0;
        if (lr3Var != null) {
            lr3Var.a();
            this.e0 = null;
        }
    }

    public final e6b j(float f, float f2) {
        int width;
        int height;
        if (this.J != null) {
            int i = 0;
            while (true) {
                e6b[] e6bVarArr = this.I;
                if (i < e6bVarArr.length) {
                    e6b e6bVar = e6bVarArr[i];
                    if (e6bVar != null) {
                        int i2 = (e6bVar.c / 90) % 2;
                        Bitmap bitmap = this.J;
                        if (i2 != 0) {
                            width = bitmap.getHeight();
                            height = this.J.getWidth();
                        } else {
                            width = bitmap.getWidth();
                            height = this.J.getHeight();
                        }
                        RectF rectF = hm.P;
                        RectF rectF2 = this.I[i].i;
                        float f3 = width;
                        float f4 = this.g0;
                        float f5 = height;
                        float f6 = this.h0;
                        rectF.set((rectF2.left / f3) * f4, (rectF2.top / f5) * f6, (rectF2.right / f3) * f4, (rectF2.bottom / f5) * f6);
                        this.f0.mapRect(rectF);
                        if (rectF.contains(f, f2)) {
                            return e6bVar;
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
        e6b[] e6bVarArr = this.I;
        if (e6bVarArr != null) {
            for (e6b e6bVar : e6bVarArr) {
                if (e6bVar != null && (bitmap = e6bVar.e) != null) {
                    bitmap.recycle();
                    e6bVar.e = null;
                    Bitmap bitmap2 = e6bVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        e6bVar.g = null;
                    }
                    d(e6bVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, nc8 nc8Var) {
        int i4;
        int i5;
        wk7 wk7Var;
        if (i2 <= 0) {
            i4 = hm.q.x;
        } else {
            i4 = i2;
        }
        if (i3 <= 0) {
            i5 = hm.q.y;
        } else {
            i5 = i3;
        }
        this.U = i4;
        this.V = i5;
        if (!this.E && !this.y && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            this.J = bitmap;
            this.K = i;
            this.d0 = null;
            i71 i71Var = new i71(this, i, nc8Var, (byte) 5);
            this.y = true;
            j10 j10Var = new j10();
            j10Var.b = true;
            j10Var.c = true;
            lvd a = w2f.a(new ehb(j10Var));
            if (h44.l(getContext()).h()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.J;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, brb.Hm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                i71Var.a(arrayList);
                return;
            }
            es5 a2 = es5.a(i, bitmap);
            a.c(a2).addOnSuccessListener(new eha(i71Var, (byte) 15)).addOnFailureListener(new eh(this, bitmap, i, nc8Var, i71Var));
            if (this.d0 == null) {
                fo5 fo5Var = fo5.b;
                hze.i(fo5Var, "options cannot be null");
                synchronized (wk7.class) {
                    wk7Var = (wk7) ni7.c().a(wk7.class);
                }
                kz8 kz8Var = (kz8) wk7Var.a.get(fo5.class);
                hze.h(kz8Var);
                kvd kvdVar = (kvd) kz8Var.get();
                kvdVar.getClass();
                zbf zbfVar = kvdVar.c;
                ?? obj2 = new Object();
                obj2.c = t0f.TYPE_THIN;
                yqb.c(1, new ee1(zbfVar, new ry((eq) obj2, 1), e1f.ON_DEVICE_IMAGE_LABEL_CREATE, zbfVar.b(), (byte) 3));
                new eo5((qk6) kvdVar.a.c(fo5Var), (Executor) kvdVar.b.a.get(), new da4("vision.ica", 1L)).c(a2).addOnSuccessListener(new eha(this, (byte) 16)).addOnFailureListener(new vpa((byte) 7));
            }
            ArrayList arrayList2 = iu6.d0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                uw3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
            }
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error != null && !"PACK_TITLE_INVALID".equals(tL_error.text)) {
            new d41((FrameLayout) getParent(), this.b0).t(tL_error.text, null).j();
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
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.m0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.l0.addPath(this.m0, this.k0);
        this.l0.computeBounds(this.n0, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).b(this, op7.U1);
        op7.f(this.a).b(this, op7.W1);
        op7.f(this.a).b(this, op7.V1);
        op7.f(this.a).b(this, op7.c2);
        op7.f(this.a).b(this, op7.a2);
        op7.f(this.a).b(this, op7.b2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            op7.f(i).n(this, op7.U1);
            op7.f(this.a).n(this, op7.W1);
            op7.f(this.a).n(this, op7.V1);
            op7.f(this.a).n(this, op7.c2);
            op7.f(this.a).n(this, op7.a2);
            op7.f(this.a).n(this, op7.b2);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float L = hm.L(10.0f);
        float f = L * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = hm.P;
        float f3 = measuredWidth + L;
        rectF.set(L, L, f3, f3);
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
        rectF.inset(hm.L(-1.0f), hm.L(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.N.setTranslationY(-((getMeasuredWidth() / 2.0f) + hm.L(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.q0;
            arrayList.clear();
            if (this.j0) {
                Rect rect = this.r0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, hm.L(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final qhc qhcVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final ox1 ox1Var, final c cVar) {
        hm.d3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                f6b f6bVar;
                h6b h6bVar = h6b.this;
                ox1 ox1Var2 = ox1Var;
                if (ox1Var2 != null && (f6bVar = h6bVar.a0) != null && f6bVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    f6b f6bVar2 = h6bVar.a0;
                    if (f6bVar2 != null) {
                        f6bVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    h6bVar.a0 = obj;
                }
                f6b f6bVar3 = h6bVar.a0;
                f6bVar3.c = str2;
                String str4 = str;
                f6bVar3.b = str4;
                f6bVar3.a = str4;
                f6bVar3.d = charSequence;
                f6bVar3.h = z;
                f6bVar3.i = j;
                f6bVar3.j = stickerSet;
                f6bVar3.k = document;
                qhc qhcVar2 = qhcVar;
                f6bVar3.s = qhcVar2;
                f6bVar3.l = str3;
                f6bVar3.n = ox1Var2;
                f6bVar3.m = cVar;
                ArrayList arrayList = f6bVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    f6bVar3.p.add(new File(f6bVar3.b));
                }
                if (!TextUtils.isEmpty(f6bVar3.a) && !TextUtils.equals(f6bVar3.a, f6bVar3.b)) {
                    arrayList.add(new File(f6bVar3.a));
                }
                if (!TextUtils.isEmpty(f6bVar3.l)) {
                    arrayList.add(new File(f6bVar3.l));
                }
                if (!z2) {
                    h6bVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        f6b f6bVar4 = h6bVar.a0;
                        f6bVar4.e = iu6.c0(document3, f6bVar4.c);
                        h6bVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = h6bVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        h6bVar.b();
                    } else if (qhcVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        f6b f6bVar5 = h6bVar.a0;
                        String absolutePath = zab.w(aec.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        f6bVar5.b = absolutePath;
                        h6bVar.a0.r = new s67(aec.t0, tL_message, null, false, false);
                        h6bVar.a0.r.r0 = qhcVar2;
                        MediaController.z().j0(h6bVar.a0.r, false, false, false);
                    } else {
                        ad4.G(h6bVar.a).h0(false, 67108864, str4, true);
                    }
                }
                if (ox1Var2 == null) {
                    lr3 lr3Var = h6bVar.e0;
                    if (lr3Var == null) {
                        lr3Var = new lr3(h6bVar.getContext(), nd6.M0(2131746616, null));
                        h6bVar.e0 = lr3Var;
                    }
                    lr3Var.setOnCancelListener(new y5b(h6bVar, (byte) 1));
                    if (h6bVar.e0.getParent() == null) {
                        h6bVar.addView(h6bVar.e0, dve.e(-1, -1, 17));
                    }
                    lr3 lr3Var2 = h6bVar.e0;
                    lr3Var2.F = true;
                    lr3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = op7.b2;
            int i4 = op7.a2;
            int i5 = op7.c2;
            int i6 = op7.V1;
            int i7 = op7.W1;
            int i8 = op7.U1;
            if (i2 >= 0 && isAttachedToWindow()) {
                op7.f(this.a).n(this, i8);
                op7.f(this.a).n(this, i7);
                op7.f(this.a).n(this, i6);
                op7.f(this.a).n(this, i5);
                op7.f(this.a).n(this, i4);
                op7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                op7.f(this.a).b(this, i8);
                op7.f(this.a).b(this, i7);
                op7.f(this.a).b(this, i6);
                op7.f(this.a).b(this, i5);
                op7.f(this.a).b(this, i4);
                op7.f(this.a).b(this, i3);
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
                f2 = hm.L(-18.0f);
            }
            alpha.translationX(f2).setInterpolator(r53.h).setDuration(320L).start();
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, hm.L(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(r5b r5bVar) {
        this.c0 = r5bVar;
    }
}
