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
public final class sab extends FrameLayout implements nt7 {
    public volatile boolean E;
    public pab F;
    public float G;
    public boolean H;
    public pab[] I;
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
    public tub T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public qab a0;
    public final um b;
    public final hvb b0;
    public final um c;
    public cab c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public hs3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final m38 i0;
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

    public sab(ContextThemeWrapper contextThemeWrapper, hvb hvbVar) {
        super(contextThemeWrapper);
        this.a = -1;
        j63 j63Var = j63.h;
        this.b = new um(0.0f, (View) null, 0L, 420L, j63Var);
        this.c = new um(0.0f, (View) null, 0L, 420L, j63Var);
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
        this.b0 = hvbVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(pl.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{pl.M(5.0f), pl.M(10.0f)}, 0.5f));
        paint.setShadowLayer(pl.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(140);
        TextView textView = new TextView(contextThemeWrapper);
        this.N = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, j0f.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(pl.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(pl.M(20.0f)));
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(pl.M(4.0f), blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(pl.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(pl.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(pl.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        m38 m38Var = new m38(contextThemeWrapper);
        this.i0 = m38Var;
        m38Var.setAlpha(0.0f);
        m38Var.setTranslationX(-pl.M(18.0f));
        m38Var.b(0.33f, 10.0f);
        m38Var.setBrushWeight(this.G);
        m38Var.setValueOverride(new mc9(this, (byte) 13));
        m38Var.setTranslationX(-pl.M(18.0f));
        m38Var.setAlpha(0.0f);
        addView(m38Var, j0f.c(-1.0f, -1));
    }

    public static void d(pab pabVar, int i, int i2) {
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
        int width = pabVar.e().getWidth();
        int height = pabVar.e().getHeight();
        float max = Math.max(width, height);
        if (tla.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((pabVar.c / 90) % 2 != 0) {
            width = pabVar.e().getHeight();
            height = pabVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (pabVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(pabVar.c, pabVar.e().getWidth() / 2.0f, pabVar.d.getHeight() / 2.0f);
            if ((pabVar.c / 90) % 2 != 0) {
                float height2 = (pabVar.e().getHeight() - pabVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(pabVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(pabVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        oab oabVar = null;
        oab oabVar2 = null;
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
                    oabVar2 = new oab(min, width3, width2);
                }
                if (oabVar == null && z9 && iArr[i6] != 0) {
                    oabVar = new oab(min, width3, width2);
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
                    oabVar2 = new oab(min, width3, width2);
                }
                if (oabVar != null) {
                    arrayList.add(oabVar);
                }
                if (oabVar2 != null) {
                    arrayList2.add(oabVar2);
                }
                oabVar = null;
                oabVar2 = null;
            }
            if (z10 && z6) {
                oabVar = new oab(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        oab oabVar3 = null;
        oab oabVar4 = null;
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
                    oabVar4 = new oab(min, height4, height5);
                }
                if (oabVar3 == null && z5 && iArr[width5] != 0) {
                    oabVar3 = new oab(min, height4, height5);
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
                    oabVar4 = new oab(min, height4, height5);
                }
                if (oabVar3 != null) {
                    arrayList3.add(oabVar3);
                }
                if (oabVar4 != null) {
                    arrayList4.add(oabVar4);
                }
                oabVar3 = null;
                oabVar4 = null;
            }
            if (z3 && z) {
                oabVar3 = new oab(min, height4, height5);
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
            oab oabVar5 = (oab) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) oabVar5).x, ((Point) oabVar5).y);
            } else {
                path.lineTo(((Point) oabVar5).x, ((Point) oabVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                oab oabVar6 = (oab) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) oabVar6).x, ((Point) oabVar6).y);
                } else {
                    path2.lineTo(((Point) oabVar6).x, ((Point) oabVar6).y);
                }
                i9 += 2;
            } else {
                pab.a(pabVar).reset();
                pab.a(pabVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                pabVar.j = f10 * min2;
                pabVar.k = f13 * min2;
                pab.a(pabVar).offset((-pabVar.j) / f11, (-pabVar.k) / f11);
                pabVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((oab) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            oab oabVar = (oab) arrayList.get(i - 1);
            oab oabVar2 = (oab) arrayList.get(i);
            i++;
            oab oabVar3 = (oab) arrayList.get(i);
            int i2 = ((Point) oabVar2).x;
            int i3 = ((Point) oabVar).x;
            int i4 = ((Point) oabVar3).y;
            int i5 = ((Point) oabVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) oabVar3).x - i3) * (((Point) oabVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(oabVar2);
            }
        }
        arrayList2.add((oab) a10.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final qab qabVar = this.a0;
        if (qabVar != null) {
            final int i = nic.t0;
            qabVar.o = true;
            if (qabVar.m != null) {
                i();
                qabVar.m.a(qabVar.b, qabVar.e.document);
                pl.f3(new wua((byte) 5), 250L);
            } else if (qabVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = sw6.c0(qabVar.k, qabVar.c).document;
                tL_stickers_replaceSticker.new_sticker = qabVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) {
                    public final sab b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final sab sabVar = this.b;
                                final int i2 = i;
                                final qab qabVar2 = qabVar;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qab qabVar3 = qabVar2;
                                        int i3 = i2;
                                        final sab sabVar2 = sabVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sw6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!sw6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        sw6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var = sabVar2.e0;
                                                    if (hs3Var != null) {
                                                        hs3Var.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar4 = qabVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            sab sabVar3 = sabVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar4.f.document;
                                                                    String str = qabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject3, document, str, bool);
                                                                    sabVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject3, qabVar4.f.document, qabVar4.l, Boolean.TRUE);
                                                                    sabVar3.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar4.f.document;
                                                                    String str2 = qabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject3, document2, str2, bool2);
                                                                    sabVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar2.n(tL_error2);
                                                    sabVar2.i();
                                                }
                                                ty1 ty1Var = qabVar3.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    qabVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sw6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sw6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    hs3 hs3Var2 = sabVar2.e0;
                                                    if (hs3Var2 != null) {
                                                        hs3Var2.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar4 = qabVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            sab sabVar3 = sabVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar4.f.document;
                                                                    String str = qabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar4.f.document, qabVar4.l, Boolean.TRUE);
                                                                    sabVar3.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar4.f.document;
                                                                    String str2 = qabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sabVar2.n(tL_error2);
                                                    sabVar2.i();
                                                }
                                                ty1 ty1Var2 = qabVar3.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    qabVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sw6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!sw6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        sw6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var3 = sabVar2.e0;
                                                    if (hs3Var3 != null) {
                                                        hs3Var3.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar4 = qabVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            sab sabVar3 = sabVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar4.f.document;
                                                                    String str = qabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar4.f.document, qabVar4.l, Boolean.TRUE);
                                                                    sabVar3.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar4.f.document;
                                                                    String str2 = qabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar2.n(tL_error2);
                                                    sabVar2.i();
                                                }
                                                ty1 ty1Var3 = qabVar3.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    qabVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final sab sabVar2 = this.b;
                                final int i3 = i;
                                final qab qabVar3 = qabVar;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qab qabVar32 = qabVar3;
                                        int i32 = i3;
                                        final sab sabVar22 = sabVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var = sabVar22.e0;
                                                    if (hs3Var != null) {
                                                        hs3Var.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar4 = qabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sab sabVar3 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar4.f.document;
                                                                    String str = qabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar4.f.document, qabVar4.l, Boolean.TRUE);
                                                                    sabVar3.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar4.f.document;
                                                                    String str2 = qabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var = qabVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    hs3 hs3Var2 = sabVar22.e0;
                                                    if (hs3Var2 != null) {
                                                        hs3Var2.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar4 = qabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sab sabVar3 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar4.f.document;
                                                                    String str = qabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar4.f.document, qabVar4.l, Boolean.TRUE);
                                                                    sabVar3.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar4.f.document;
                                                                    String str2 = qabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var2 = qabVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var3 = sabVar22.e0;
                                                    if (hs3Var3 != null) {
                                                        hs3Var3.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar4 = qabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sab sabVar3 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar4.f.document;
                                                                    String str = qabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar3.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar4.f.document, qabVar4.l, Boolean.TRUE);
                                                                    sabVar3.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar4.f.document;
                                                                    String str2 = qabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var3 = qabVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final sab sabVar3 = this.b;
                                final int i4 = i;
                                final qab qabVar4 = qabVar;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qab qabVar32 = qabVar4;
                                        int i32 = i4;
                                        final sab sabVar22 = sabVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var = sabVar22.e0;
                                                    if (hs3Var != null) {
                                                        hs3Var.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var = qabVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    hs3 hs3Var2 = sabVar22.e0;
                                                    if (hs3Var2 != null) {
                                                        hs3Var2.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var2 = qabVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var3 = sabVar22.e0;
                                                    if (hs3Var3 != null) {
                                                        hs3Var3.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var3 = qabVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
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
            } else if (qabVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = qabVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(qabVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) {
                    public final sab b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final sab sabVar = this.b;
                                final int i2 = i;
                                final qab qabVar2 = qabVar;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qab qabVar32 = qabVar2;
                                        int i32 = i2;
                                        final sab sabVar22 = sabVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var = sabVar22.e0;
                                                    if (hs3Var != null) {
                                                        hs3Var.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var = qabVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    hs3 hs3Var2 = sabVar22.e0;
                                                    if (hs3Var2 != null) {
                                                        hs3Var2.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var2 = qabVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var3 = sabVar22.e0;
                                                    if (hs3Var3 != null) {
                                                        hs3Var3.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var3 = qabVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final sab sabVar2 = this.b;
                                final int i3 = i;
                                final qab qabVar3 = qabVar;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qab qabVar32 = qabVar3;
                                        int i32 = i3;
                                        final sab sabVar22 = sabVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var = sabVar22.e0;
                                                    if (hs3Var != null) {
                                                        hs3Var.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var = qabVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    hs3 hs3Var2 = sabVar22.e0;
                                                    if (hs3Var2 != null) {
                                                        hs3Var2.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var2 = qabVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var3 = sabVar22.e0;
                                                    if (hs3Var3 != null) {
                                                        hs3Var3.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var3 = qabVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final sab sabVar3 = this.b;
                                final int i4 = i;
                                final qab qabVar4 = qabVar;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qab qabVar32 = qabVar4;
                                        int i32 = i4;
                                        final sab sabVar22 = sabVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var = sabVar22.e0;
                                                    if (hs3Var != null) {
                                                        hs3Var.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var = qabVar32.n;
                                                if (ty1Var != null) {
                                                    ty1Var.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    hs3 hs3Var2 = sabVar22.e0;
                                                    if (hs3Var2 != null) {
                                                        hs3Var2.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var2 = qabVar32.n;
                                                if (ty1Var2 != null) {
                                                    ty1Var2.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var3 = sabVar22.e0;
                                                    if (hs3Var3 != null) {
                                                        hs3Var3.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var3 = qabVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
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
            } else if (qabVar.h) {
                i();
                rt7.f(i).m(rt7.v3, Boolean.FALSE);
                pl.f3(new yma(qabVar, (byte) 29), 350L);
                ty1 ty1Var = qabVar.n;
                if (ty1Var != null) {
                    ty1Var.a(Boolean.TRUE);
                }
            } else if (qabVar.i != 0) {
                kea.B(i).t0(qabVar.f.document, null, qabVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                hs3 hs3Var = this.e0;
                if (hs3Var != null) {
                    hs3Var.setProgress(1.0f);
                }
                pl.f3(new yi7(this, i, (byte) 24), 450L);
                ty1 ty1Var2 = qabVar.n;
                if (ty1Var2 != null) {
                    ty1Var2.a(Boolean.TRUE);
                    qabVar.n = null;
                }
            } else if (qabVar.j != null) {
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                tL_stickers_addStickerToSet.stickerset = sw6.b0(qabVar.j);
                tL_stickers_addStickerToSet.sticker = qabVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) {
                    public final sab b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final sab sabVar = this.b;
                                final int i2 = i;
                                final qab qabVar2 = qabVar;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qab qabVar32 = qabVar2;
                                        int i32 = i2;
                                        final sab sabVar22 = sabVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var2 = sabVar22.e0;
                                                    if (hs3Var2 != null) {
                                                        hs3Var2.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var3 = qabVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    hs3 hs3Var22 = sabVar22.e0;
                                                    if (hs3Var22 != null) {
                                                        hs3Var22.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var22 = qabVar32.n;
                                                if (ty1Var22 != null) {
                                                    ty1Var22.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var3 = sabVar22.e0;
                                                    if (hs3Var3 != null) {
                                                        hs3Var3.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var32 = qabVar32.n;
                                                if (ty1Var32 != null) {
                                                    ty1Var32.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final sab sabVar2 = this.b;
                                final int i3 = i;
                                final qab qabVar3 = qabVar;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qab qabVar32 = qabVar3;
                                        int i32 = i3;
                                        final sab sabVar22 = sabVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var2 = sabVar22.e0;
                                                    if (hs3Var2 != null) {
                                                        hs3Var2.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var3 = qabVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    hs3 hs3Var22 = sabVar22.e0;
                                                    if (hs3Var22 != null) {
                                                        hs3Var22.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var22 = qabVar32.n;
                                                if (ty1Var22 != null) {
                                                    ty1Var22.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var3 = sabVar22.e0;
                                                    if (hs3Var3 != null) {
                                                        hs3Var3.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var32 = qabVar32.n;
                                                if (ty1Var32 != null) {
                                                    ty1Var32.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final sab sabVar3 = this.b;
                                final int i4 = i;
                                final qab qabVar4 = qabVar;
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qab qabVar32 = qabVar4;
                                        int i32 = i4;
                                        final sab sabVar22 = sabVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var2 = sabVar22.e0;
                                                    if (hs3Var2 != null) {
                                                        hs3Var2.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var3 = qabVar32.n;
                                                if (ty1Var3 != null) {
                                                    ty1Var3.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    hs3 hs3Var22 = sabVar22.e0;
                                                    if (hs3Var22 != null) {
                                                        hs3Var22.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var22 = qabVar32.n;
                                                if (ty1Var22 != null) {
                                                    ty1Var22.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!sw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        sw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    hs3 hs3Var3 = sabVar22.e0;
                                                    if (hs3Var3 != null) {
                                                        hs3Var3.setProgress(1.0f);
                                                    }
                                                    pl.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qab qabVar42 = qabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sab sabVar32 = sabVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    rt7 f = rt7.f(nic.t0);
                                                                    TLRPC.Document document = qabVar42.f.document;
                                                                    String str = qabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sabVar32.i();
                                                                    return;
                                                                case 1:
                                                                    rt7.f(nic.t0).m(219, Boolean.FALSE, tLObject32, qabVar42.f.document, qabVar42.l, Boolean.TRUE);
                                                                    sabVar32.i();
                                                                    return;
                                                                default:
                                                                    rt7 f2 = rt7.f(nic.t0);
                                                                    TLRPC.Document document2 = qabVar42.f.document;
                                                                    String str2 = qabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sabVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sabVar22.n(tL_error2);
                                                    sabVar22.i();
                                                }
                                                ty1 ty1Var32 = qabVar32.n;
                                                if (ty1Var32 != null) {
                                                    ty1Var32.a(Boolean.valueOf(z));
                                                    qabVar32.n = null;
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
                pab[] pabVarArr = this.I;
                if (i >= pabVarArr.length) {
                    break;
                }
                pab pabVar = pabVarArr[i];
                if (pabVar != null) {
                    pabVar.h();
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
        qab qabVar = this.a0;
        if (qabVar != null) {
            if (!qabVar.o) {
                qabVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qab qabVar;
        if (i == rt7.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            qab qabVar2 = this.a0;
            if (qabVar2 != null && str.equalsIgnoreCase(qabVar2.b)) {
                qab qabVar3 = this.a0;
                qabVar3.g = inputFile;
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = qabVar3.g;
                if (qabVar3.s != null) {
                    tL_inputMediaUploadedDocument.mime_type = "video/webm";
                } else {
                    tL_inputMediaUploadedDocument.mime_type = "image/webp";
                }
                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                tL_documentAttributeSticker.alt = qabVar3.c;
                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
                ConnectionsManager.getInstance(nic.t0).sendRequest(tL_messages_uploadMedia, new oza(this, qabVar3, (byte) 5), 2);
            }
        } else if (i == rt7.Y1) {
            String str2 = (String) objArr[0];
            qab qabVar4 = this.a0;
            if (qabVar4 != null && str2.equalsIgnoreCase(qabVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    qab qabVar5 = this.a0;
                    qabVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, qabVar5.u);
                    hs3 hs3Var = this.e0;
                    if (hs3Var != null) {
                        hs3Var.setProgress(this.a0.b());
                    }
                }
            }
        } else if (i == rt7.X1) {
            String str3 = (String) objArr[0];
            qab qabVar6 = this.a0;
            if (qabVar6 != null && str3.equalsIgnoreCase(qabVar6.b)) {
                i();
            }
        } else if (i == rt7.c2) {
            qab qabVar7 = this.a0;
            if (qabVar7 != null && objArr[0] == qabVar7.r) {
                ze4.H(nic.t0).j0(false, 67108864, this.a0.b, true);
            }
        } else if (i == rt7.d2) {
            qab qabVar8 = this.a0;
            if (qabVar8 != null && objArr[0] == qabVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.a0.r.r0.X = true;
                ze4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
                qab qabVar9 = this.a0;
                qabVar9.t = Math.max(qabVar9.t, floatValue);
                hs3 hs3Var2 = this.e0;
                if (hs3Var2 != null) {
                    hs3Var2.setProgress(this.a0.b());
                }
            }
        } else if (i == rt7.e2 && (qabVar = this.a0) != null && objArr[0] == qabVar.r) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sab.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        pab pabVar = this.F;
        if (pabVar != null) {
            this.L = bitmap;
            if (pabVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                pab pabVar2 = this.F;
                if (pabVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    pab pabVar3 = this.F;
                    matrix.postRotate(pabVar3.c, pabVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
                    pab pabVar4 = this.F;
                    if ((pabVar4.c / 90) % 2 != 0) {
                        float height = (pabVar4.e().getHeight() - this.F.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.F.d().getHeight(), bitmap.getHeight() / this.F.d().getWidth());
                    canvas.drawBitmap(this.F.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(pabVar2.d(), (Rect) null, rect, paint);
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
        pab pabVar;
        if (this.M && (pabVar = this.F) != null) {
            return pabVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public tub getThanosEffect() {
        if (!tub.c()) {
            return null;
        }
        if (this.T == null) {
            tub tubVar = new tub(getContext(), new jab(this, (byte) 0));
            this.T = tubVar;
            addView(tubVar, j0f.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        boolean z3;
        float d;
        um umVar = this.c;
        umVar.a = viewGroup;
        boolean z4 = this.j0;
        if (z4 || umVar.c > 0.0f) {
            if (viewGroup == null) {
                d = 1.0f;
            } else {
                if (z4 && !z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d = umVar.d(z3);
            }
            pab[] pabVarArr = this.I;
            if (pabVarArr != null) {
                for (pab pabVar : pabVarArr) {
                    if (pabVar != null && pabVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            pabVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        hs3 hs3Var = this.e0;
        if (hs3Var != null) {
            hs3Var.a();
            this.e0 = null;
        }
    }

    public final pab j(float f, float f2) {
        int width;
        int height;
        if (this.J != null) {
            int i = 0;
            while (true) {
                pab[] pabVarArr = this.I;
                if (i < pabVarArr.length) {
                    pab pabVar = pabVarArr[i];
                    if (pabVar != null) {
                        int i2 = (pabVar.c / 90) % 2;
                        Bitmap bitmap = this.J;
                        if (i2 != 0) {
                            width = bitmap.getHeight();
                            height = this.J.getWidth();
                        } else {
                            width = bitmap.getWidth();
                            height = this.J.getHeight();
                        }
                        RectF rectF = pl.P;
                        RectF rectF2 = this.I[i].i;
                        float f3 = width;
                        float f4 = this.g0;
                        float f5 = height;
                        float f6 = this.h0;
                        rectF.set((rectF2.left / f3) * f4, (rectF2.top / f5) * f6, (rectF2.right / f3) * f4, (rectF2.bottom / f5) * f6);
                        this.f0.mapRect(rectF);
                        if (rectF.contains(f, f2)) {
                            return pabVar;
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
        pab[] pabVarArr = this.I;
        if (pabVarArr != null) {
            for (pab pabVar : pabVarArr) {
                if (pabVar != null && (bitmap = pabVar.e) != null) {
                    bitmap.recycle();
                    pabVar.e = null;
                    Bitmap bitmap2 = pabVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        pabVar.g = null;
                    }
                    d(pabVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, ng8 ng8Var) {
        int i4;
        int i5;
        en7 en7Var;
        if (i2 <= 0) {
            i4 = pl.q.x;
        } else {
            i4 = i2;
        }
        if (i3 <= 0) {
            i5 = pl.q.y;
        } else {
            i5 = i3;
        }
        this.U = i4;
        this.V = i5;
        if (!this.E && !this.y && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            this.J = bitmap;
            this.K = i;
            this.d0 = null;
            h71 h71Var = new h71(this, i, ng8Var, (byte) 6);
            this.y = true;
            i10 i10Var = new i10();
            i10Var.b = true;
            i10Var.c = true;
            k0e a = z7f.a(new nlb(i10Var));
            if (g54.l(getContext()).h()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.J;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, lvb.Hm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                h71Var.a(arrayList);
                return;
            }
            lu5 a2 = lu5.a(i, bitmap);
            a.c(a2).addOnSuccessListener(new eqa(h71Var, (byte) 12)).addOnFailureListener(new mg(this, bitmap, i, ng8Var, h71Var));
            if (this.d0 == null) {
                nq5 nq5Var = nq5.b;
                n4f.i(nq5Var, "options cannot be null");
                synchronized (en7.class) {
                    en7Var = (en7) al7.c().a(en7.class);
                }
                m39 m39Var = (m39) en7Var.a.get(nq5.class);
                n4f.h(m39Var);
                j0e j0eVar = (j0e) m39Var.get();
                j0eVar.getClass();
                xgf xgfVar = j0eVar.c;
                ?? obj2 = new Object();
                obj2.c = r5f.TYPE_THIN;
                wub.c(1, new ee1(xgfVar, new ey((rp) obj2, 1), c6f.ON_DEVICE_IMAGE_LABEL_CREATE, xgfVar.b(), (byte) 4));
                new mq5((cn6) j0eVar.a.c(nq5Var), (Executor) j0eVar.b.a.get(), new ab4("vision.ica", 1L)).c(a2).addOnSuccessListener(new eqa(this, (byte) 13)).addOnFailureListener(new rla((byte) 16));
            }
            ArrayList arrayList2 = sw6.d0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                ux3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
            }
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error != null && !"PACK_TITLE_INVALID".equals(tL_error.text)) {
            new c41((FrameLayout) getParent(), this.b0).t(tL_error.text, null).j();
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
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.m0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.l0.addPath(this.m0, this.k0);
        this.l0.computeBounds(this.n0, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.a).b(this, rt7.W1);
        rt7.f(this.a).b(this, rt7.Y1);
        rt7.f(this.a).b(this, rt7.X1);
        rt7.f(this.a).b(this, rt7.e2);
        rt7.f(this.a).b(this, rt7.c2);
        rt7.f(this.a).b(this, rt7.d2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            rt7.f(i).n(this, rt7.W1);
            rt7.f(this.a).n(this, rt7.Y1);
            rt7.f(this.a).n(this, rt7.X1);
            rt7.f(this.a).n(this, rt7.e2);
            rt7.f(this.a).n(this, rt7.c2);
            rt7.f(this.a).n(this, rt7.d2);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = pl.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = pl.P;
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
        rectF.inset(pl.M(-1.0f), pl.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.N.setTranslationY(-((getMeasuredWidth() / 2.0f) + pl.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.q0;
            arrayList.clear();
            if (this.j0) {
                Rect rect = this.r0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, pl.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final emc emcVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final ty1 ty1Var, final c cVar) {
        pl.f3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                qab qabVar;
                sab sabVar = sab.this;
                ty1 ty1Var2 = ty1Var;
                if (ty1Var2 != null && (qabVar = sabVar.a0) != null && qabVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    qab qabVar2 = sabVar.a0;
                    if (qabVar2 != null) {
                        qabVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    sabVar.a0 = obj;
                }
                qab qabVar3 = sabVar.a0;
                qabVar3.c = str2;
                String str4 = str;
                qabVar3.b = str4;
                qabVar3.a = str4;
                qabVar3.d = charSequence;
                qabVar3.h = z;
                qabVar3.i = j;
                qabVar3.j = stickerSet;
                qabVar3.k = document;
                emc emcVar2 = emcVar;
                qabVar3.s = emcVar2;
                qabVar3.l = str3;
                qabVar3.n = ty1Var2;
                qabVar3.m = cVar;
                ArrayList arrayList = qabVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    qabVar3.p.add(new File(qabVar3.b));
                }
                if (!TextUtils.isEmpty(qabVar3.a) && !TextUtils.equals(qabVar3.a, qabVar3.b)) {
                    arrayList.add(new File(qabVar3.a));
                }
                if (!TextUtils.isEmpty(qabVar3.l)) {
                    arrayList.add(new File(qabVar3.l));
                }
                if (!z2) {
                    sabVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        qab qabVar4 = sabVar.a0;
                        qabVar4.e = sw6.c0(document3, qabVar4.c);
                        sabVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = sabVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        sabVar.b();
                    } else if (emcVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        qab qabVar5 = sabVar.a0;
                        String absolutePath = lfb.w(nic.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        qabVar5.b = absolutePath;
                        sabVar.a0.r = new e97(nic.t0, tL_message, null, false, false);
                        sabVar.a0.r.r0 = emcVar2;
                        MediaController.z().j0(sabVar.a0.r, false, false, false);
                    } else {
                        ze4.H(sabVar.a).j0(false, 67108864, str4, true);
                    }
                }
                if (ty1Var2 == null) {
                    hs3 hs3Var = sabVar.e0;
                    if (hs3Var == null) {
                        hs3Var = new hs3(sabVar.getContext(), ag6.M0(2131746595, null));
                        sabVar.e0 = hs3Var;
                    }
                    hs3Var.setOnCancelListener(new jab(sabVar, (byte) 1));
                    if (sabVar.e0.getParent() == null) {
                        sabVar.addView(sabVar.e0, j0f.e(-1, -1, 17));
                    }
                    hs3 hs3Var2 = sabVar.e0;
                    hs3Var2.F = true;
                    hs3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = rt7.d2;
            int i4 = rt7.c2;
            int i5 = rt7.e2;
            int i6 = rt7.X1;
            int i7 = rt7.Y1;
            int i8 = rt7.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                rt7.f(this.a).n(this, i8);
                rt7.f(this.a).n(this, i7);
                rt7.f(this.a).n(this, i6);
                rt7.f(this.a).n(this, i5);
                rt7.f(this.a).n(this, i4);
                rt7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                rt7.f(this.a).b(this, i8);
                rt7.f(this.a).b(this, i7);
                rt7.f(this.a).b(this, i6);
                rt7.f(this.a).b(this, i5);
                rt7.f(this.a).b(this, i4);
                rt7.f(this.a).b(this, i3);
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
                f2 = pl.M(-18.0f);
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, pl.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(cab cabVar) {
        this.c0 = cabVar;
    }
}
