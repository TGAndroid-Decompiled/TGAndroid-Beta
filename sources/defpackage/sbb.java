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
public final class sbb extends FrameLayout implements nu7 {
    public volatile boolean E;
    public pbb F;
    public float G;
    public boolean H;
    public pbb[] I;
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
    public rvb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public qbb a0;
    public final fn b;
    public final ewb b0;
    public final fn c;
    public cbb c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public ns3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final p48 i0;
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

    public sbb(ContextThemeWrapper contextThemeWrapper, ewb ewbVar) {
        super(contextThemeWrapper);
        this.a = -1;
        r63 r63Var = r63.h;
        this.b = new fn(0.0f, (View) null, 0L, 420L, r63Var);
        this.c = new fn(0.0f, (View) null, 0L, 420L, r63Var);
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
        this.b0 = ewbVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(am.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{am.M(5.0f), am.M(10.0f)}, 0.5f));
        paint.setShadowLayer(am.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(140);
        TextView textView = new TextView(contextThemeWrapper);
        this.N = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, b1f.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(am.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(am.M(20.0f)));
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(am.M(4.0f), blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(am.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(am.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(am.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        p48 p48Var = new p48(contextThemeWrapper);
        this.i0 = p48Var;
        p48Var.setAlpha(0.0f);
        p48Var.setTranslationX(-am.M(18.0f));
        p48Var.b(0.33f, 10.0f);
        p48Var.setBrushWeight(this.G);
        p48Var.setValueOverride(new uj9(this, (byte) 11));
        p48Var.setTranslationX(-am.M(18.0f));
        p48Var.setAlpha(0.0f);
        addView(p48Var, b1f.c(-1.0f, -1));
    }

    public static void d(pbb pbbVar, int i, int i2) {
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
        int width = pbbVar.e().getWidth();
        int height = pbbVar.e().getHeight();
        float max = Math.max(width, height);
        if (uma.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((pbbVar.c / 90) % 2 != 0) {
            width = pbbVar.e().getHeight();
            height = pbbVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (pbbVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(pbbVar.c, pbbVar.e().getWidth() / 2.0f, pbbVar.d.getHeight() / 2.0f);
            if ((pbbVar.c / 90) % 2 != 0) {
                float height2 = (pbbVar.e().getHeight() - pbbVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(pbbVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(pbbVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        obb obbVar = null;
        obb obbVar2 = null;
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
                    obbVar2 = new obb(min, width3, width2);
                }
                if (obbVar == null && z9 && iArr[i6] != 0) {
                    obbVar = new obb(min, width3, width2);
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
                    obbVar2 = new obb(min, width3, width2);
                }
                if (obbVar != null) {
                    arrayList.add(obbVar);
                }
                if (obbVar2 != null) {
                    arrayList2.add(obbVar2);
                }
                obbVar = null;
                obbVar2 = null;
            }
            if (z10 && z6) {
                obbVar = new obb(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        obb obbVar3 = null;
        obb obbVar4 = null;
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
                    obbVar4 = new obb(min, height4, height5);
                }
                if (obbVar3 == null && z5 && iArr[width5] != 0) {
                    obbVar3 = new obb(min, height4, height5);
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
                    obbVar4 = new obb(min, height4, height5);
                }
                if (obbVar3 != null) {
                    arrayList3.add(obbVar3);
                }
                if (obbVar4 != null) {
                    arrayList4.add(obbVar4);
                }
                obbVar3 = null;
                obbVar4 = null;
            }
            if (z3 && z) {
                obbVar3 = new obb(min, height4, height5);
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
            obb obbVar5 = (obb) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) obbVar5).x, ((Point) obbVar5).y);
            } else {
                path.lineTo(((Point) obbVar5).x, ((Point) obbVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                obb obbVar6 = (obb) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) obbVar6).x, ((Point) obbVar6).y);
                } else {
                    path2.lineTo(((Point) obbVar6).x, ((Point) obbVar6).y);
                }
                i9 += 2;
            } else {
                pbb.a(pbbVar).reset();
                pbb.a(pbbVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                pbbVar.j = f10 * min2;
                pbbVar.k = f13 * min2;
                pbb.a(pbbVar).offset((-pbbVar.j) / f11, (-pbbVar.k) / f11);
                pbbVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((obb) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            obb obbVar = (obb) arrayList.get(i - 1);
            obb obbVar2 = (obb) arrayList.get(i);
            i++;
            obb obbVar3 = (obb) arrayList.get(i);
            int i2 = ((Point) obbVar2).x;
            int i3 = ((Point) obbVar).x;
            int i4 = ((Point) obbVar3).y;
            int i5 = ((Point) obbVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) obbVar3).x - i3) * (((Point) obbVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(obbVar2);
            }
        }
        arrayList2.add((obb) j10.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final qbb qbbVar = this.a0;
        if (qbbVar != null) {
            final int i = djc.t0;
            qbbVar.o = true;
            if (qbbVar.m != null) {
                i();
                qbbVar.m.a(qbbVar.b, qbbVar.e.document);
                am.g3(new fta((byte) 6), 250L);
            } else if (qbbVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = rx6.c0(qbbVar.k, qbbVar.c).document;
                tL_stickers_replaceSticker.new_sticker = qbbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) {
                    public final sbb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final sbb sbbVar = this.b;
                                final int i2 = i;
                                final qbb qbbVar2 = qbbVar;
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qbb qbbVar3 = qbbVar2;
                                        int i3 = i2;
                                        final sbb sbbVar2 = sbbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    rx6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!rx6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        rx6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var = sbbVar2.e0;
                                                    if (ns3Var != null) {
                                                        ns3Var.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar4 = qbbVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            sbb sbbVar3 = sbbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar4.f.document;
                                                                    String str = qbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject3, document, str, bool);
                                                                    sbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject3, qbbVar4.f.document, qbbVar4.l, Boolean.TRUE);
                                                                    sbbVar3.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar4.f.document;
                                                                    String str2 = qbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject3, document2, str2, bool2);
                                                                    sbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar2.n(tL_error2);
                                                    sbbVar2.i();
                                                }
                                                tx1 tx1Var = qbbVar3.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    qbbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    rx6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    rx6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    ns3 ns3Var2 = sbbVar2.e0;
                                                    if (ns3Var2 != null) {
                                                        ns3Var2.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar4 = qbbVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            sbb sbbVar3 = sbbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar4.f.document;
                                                                    String str = qbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar4.f.document, qbbVar4.l, Boolean.TRUE);
                                                                    sbbVar3.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar4.f.document;
                                                                    String str2 = qbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sbbVar2.n(tL_error2);
                                                    sbbVar2.i();
                                                }
                                                tx1 tx1Var2 = qbbVar3.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z));
                                                    qbbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    rx6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!rx6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        rx6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var3 = sbbVar2.e0;
                                                    if (ns3Var3 != null) {
                                                        ns3Var3.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar4 = qbbVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            sbb sbbVar3 = sbbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar4.f.document;
                                                                    String str = qbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar4.f.document, qbbVar4.l, Boolean.TRUE);
                                                                    sbbVar3.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar4.f.document;
                                                                    String str2 = qbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar2.n(tL_error2);
                                                    sbbVar2.i();
                                                }
                                                tx1 tx1Var3 = qbbVar3.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z));
                                                    qbbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final sbb sbbVar2 = this.b;
                                final int i3 = i;
                                final qbb qbbVar3 = qbbVar;
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qbb qbbVar32 = qbbVar3;
                                        int i32 = i3;
                                        final sbb sbbVar22 = sbbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var = sbbVar22.e0;
                                                    if (ns3Var != null) {
                                                        ns3Var.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar4 = qbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sbb sbbVar3 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar4.f.document;
                                                                    String str = qbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar4.f.document, qbbVar4.l, Boolean.TRUE);
                                                                    sbbVar3.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar4.f.document;
                                                                    String str2 = qbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var = qbbVar32.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    rx6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    rx6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ns3 ns3Var2 = sbbVar22.e0;
                                                    if (ns3Var2 != null) {
                                                        ns3Var2.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar4 = qbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sbb sbbVar3 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar4.f.document;
                                                                    String str = qbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar4.f.document, qbbVar4.l, Boolean.TRUE);
                                                                    sbbVar3.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar4.f.document;
                                                                    String str2 = qbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var2 = qbbVar32.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var3 = sbbVar22.e0;
                                                    if (ns3Var3 != null) {
                                                        ns3Var3.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar4 = qbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sbb sbbVar3 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar4.f.document;
                                                                    String str = qbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar4.f.document, qbbVar4.l, Boolean.TRUE);
                                                                    sbbVar3.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar4.f.document;
                                                                    String str2 = qbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var3 = qbbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final sbb sbbVar3 = this.b;
                                final int i4 = i;
                                final qbb qbbVar4 = qbbVar;
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qbb qbbVar32 = qbbVar4;
                                        int i32 = i4;
                                        final sbb sbbVar22 = sbbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var = sbbVar22.e0;
                                                    if (ns3Var != null) {
                                                        ns3Var.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var = qbbVar32.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    rx6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    rx6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ns3 ns3Var2 = sbbVar22.e0;
                                                    if (ns3Var2 != null) {
                                                        ns3Var2.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var2 = qbbVar32.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var3 = sbbVar22.e0;
                                                    if (ns3Var3 != null) {
                                                        ns3Var3.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var3 = qbbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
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
            } else if (qbbVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = qbbVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(qbbVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) {
                    public final sbb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final sbb sbbVar = this.b;
                                final int i2 = i;
                                final qbb qbbVar2 = qbbVar;
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qbb qbbVar32 = qbbVar2;
                                        int i32 = i2;
                                        final sbb sbbVar22 = sbbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var = sbbVar22.e0;
                                                    if (ns3Var != null) {
                                                        ns3Var.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var = qbbVar32.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    rx6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    rx6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ns3 ns3Var2 = sbbVar22.e0;
                                                    if (ns3Var2 != null) {
                                                        ns3Var2.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var2 = qbbVar32.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var3 = sbbVar22.e0;
                                                    if (ns3Var3 != null) {
                                                        ns3Var3.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var3 = qbbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final sbb sbbVar2 = this.b;
                                final int i3 = i;
                                final qbb qbbVar3 = qbbVar;
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qbb qbbVar32 = qbbVar3;
                                        int i32 = i3;
                                        final sbb sbbVar22 = sbbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var = sbbVar22.e0;
                                                    if (ns3Var != null) {
                                                        ns3Var.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var = qbbVar32.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    rx6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    rx6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ns3 ns3Var2 = sbbVar22.e0;
                                                    if (ns3Var2 != null) {
                                                        ns3Var2.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var2 = qbbVar32.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var3 = sbbVar22.e0;
                                                    if (ns3Var3 != null) {
                                                        ns3Var3.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var3 = qbbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final sbb sbbVar3 = this.b;
                                final int i4 = i;
                                final qbb qbbVar4 = qbbVar;
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qbb qbbVar32 = qbbVar4;
                                        int i32 = i4;
                                        final sbb sbbVar22 = sbbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var = sbbVar22.e0;
                                                    if (ns3Var != null) {
                                                        ns3Var.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var = qbbVar32.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    rx6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    rx6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ns3 ns3Var2 = sbbVar22.e0;
                                                    if (ns3Var2 != null) {
                                                        ns3Var2.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var2 = qbbVar32.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var3 = sbbVar22.e0;
                                                    if (ns3Var3 != null) {
                                                        ns3Var3.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var3 = qbbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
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
            } else if (qbbVar.h) {
                i();
                ru7.f(i).m(ru7.v3, Boolean.FALSE);
                am.g3(new lab(qbbVar, (byte) 3), 350L);
                tx1 tx1Var = qbbVar.n;
                if (tx1Var != null) {
                    tx1Var.a(Boolean.TRUE);
                }
            } else if (qbbVar.i != 0) {
                ifa.B(i).t0(qbbVar.f.document, null, qbbVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                ns3 ns3Var = this.e0;
                if (ns3Var != null) {
                    ns3Var.setProgress(1.0f);
                }
                am.g3(new jh7(this, i, (byte) 25), 450L);
                tx1 tx1Var2 = qbbVar.n;
                if (tx1Var2 != null) {
                    tx1Var2.a(Boolean.TRUE);
                    qbbVar.n = null;
                }
            } else if (qbbVar.j != null) {
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                tL_stickers_addStickerToSet.stickerset = rx6.b0(qbbVar.j);
                tL_stickers_addStickerToSet.sticker = qbbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) {
                    public final sbb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final sbb sbbVar = this.b;
                                final int i2 = i;
                                final qbb qbbVar2 = qbbVar;
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qbb qbbVar32 = qbbVar2;
                                        int i32 = i2;
                                        final sbb sbbVar22 = sbbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var2 = sbbVar22.e0;
                                                    if (ns3Var2 != null) {
                                                        ns3Var2.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var3 = qbbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    rx6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    rx6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ns3 ns3Var22 = sbbVar22.e0;
                                                    if (ns3Var22 != null) {
                                                        ns3Var22.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var22 = qbbVar32.n;
                                                if (tx1Var22 != null) {
                                                    tx1Var22.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var3 = sbbVar22.e0;
                                                    if (ns3Var3 != null) {
                                                        ns3Var3.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var32 = qbbVar32.n;
                                                if (tx1Var32 != null) {
                                                    tx1Var32.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final sbb sbbVar2 = this.b;
                                final int i3 = i;
                                final qbb qbbVar3 = qbbVar;
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qbb qbbVar32 = qbbVar3;
                                        int i32 = i3;
                                        final sbb sbbVar22 = sbbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var2 = sbbVar22.e0;
                                                    if (ns3Var2 != null) {
                                                        ns3Var2.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var3 = qbbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    rx6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    rx6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ns3 ns3Var22 = sbbVar22.e0;
                                                    if (ns3Var22 != null) {
                                                        ns3Var22.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var22 = qbbVar32.n;
                                                if (tx1Var22 != null) {
                                                    tx1Var22.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var3 = sbbVar22.e0;
                                                    if (ns3Var3 != null) {
                                                        ns3Var3.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var32 = qbbVar32.n;
                                                if (tx1Var32 != null) {
                                                    tx1Var32.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final sbb sbbVar3 = this.b;
                                final int i4 = i;
                                final qbb qbbVar4 = qbbVar;
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final qbb qbbVar32 = qbbVar4;
                                        int i32 = i4;
                                        final sbb sbbVar22 = sbbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var2 = sbbVar22.e0;
                                                    if (ns3Var2 != null) {
                                                        ns3Var2.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var3 = qbbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    rx6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    rx6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ns3 ns3Var22 = sbbVar22.e0;
                                                    if (ns3Var22 != null) {
                                                        ns3Var22.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var22 = qbbVar32.n;
                                                if (tx1Var22 != null) {
                                                    tx1Var22.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    rx6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!rx6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        rx6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ns3 ns3Var3 = sbbVar22.e0;
                                                    if (ns3Var3 != null) {
                                                        ns3Var3.setProgress(1.0f);
                                                    }
                                                    am.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            qbb qbbVar42 = qbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            sbb sbbVar32 = sbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    ru7 f = ru7.f(djc.t0);
                                                                    TLRPC.Document document = qbbVar42.f.document;
                                                                    String str = qbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    sbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    ru7.f(djc.t0).m(219, Boolean.FALSE, tLObject32, qbbVar42.f.document, qbbVar42.l, Boolean.TRUE);
                                                                    sbbVar32.i();
                                                                    return;
                                                                default:
                                                                    ru7 f2 = ru7.f(djc.t0);
                                                                    TLRPC.Document document2 = qbbVar42.f.document;
                                                                    String str2 = qbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    sbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    sbbVar22.n(tL_error2);
                                                    sbbVar22.i();
                                                }
                                                tx1 tx1Var32 = qbbVar32.n;
                                                if (tx1Var32 != null) {
                                                    tx1Var32.a(Boolean.valueOf(z));
                                                    qbbVar32.n = null;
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
                pbb[] pbbVarArr = this.I;
                if (i >= pbbVarArr.length) {
                    break;
                }
                pbb pbbVar = pbbVarArr[i];
                if (pbbVar != null) {
                    pbbVar.h();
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
        qbb qbbVar = this.a0;
        if (qbbVar != null) {
            if (!qbbVar.o) {
                qbbVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qbb qbbVar;
        if (i == ru7.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            qbb qbbVar2 = this.a0;
            if (qbbVar2 != null && str.equalsIgnoreCase(qbbVar2.b)) {
                qbb qbbVar3 = this.a0;
                qbbVar3.g = inputFile;
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = qbbVar3.g;
                if (qbbVar3.s != null) {
                    tL_inputMediaUploadedDocument.mime_type = "video/webm";
                } else {
                    tL_inputMediaUploadedDocument.mime_type = "image/webp";
                }
                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                tL_documentAttributeSticker.alt = qbbVar3.c;
                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
                ConnectionsManager.getInstance(djc.t0).sendRequest(tL_messages_uploadMedia, new g1b(this, qbbVar3, (byte) 4), 2);
            }
        } else if (i == ru7.Y1) {
            String str2 = (String) objArr[0];
            qbb qbbVar4 = this.a0;
            if (qbbVar4 != null && str2.equalsIgnoreCase(qbbVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    qbb qbbVar5 = this.a0;
                    qbbVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, qbbVar5.u);
                    ns3 ns3Var = this.e0;
                    if (ns3Var != null) {
                        ns3Var.setProgress(this.a0.b());
                    }
                }
            }
        } else if (i == ru7.X1) {
            String str3 = (String) objArr[0];
            qbb qbbVar6 = this.a0;
            if (qbbVar6 != null && str3.equalsIgnoreCase(qbbVar6.b)) {
                i();
            }
        } else if (i == ru7.c2) {
            qbb qbbVar7 = this.a0;
            if (qbbVar7 != null && objArr[0] == qbbVar7.r) {
                gf4.H(djc.t0).j0(false, 67108864, this.a0.b, true);
            }
        } else if (i == ru7.d2) {
            qbb qbbVar8 = this.a0;
            if (qbbVar8 != null && objArr[0] == qbbVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.a0.r.r0.X = true;
                gf4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
                qbb qbbVar9 = this.a0;
                qbbVar9.t = Math.max(qbbVar9.t, floatValue);
                ns3 ns3Var2 = this.e0;
                if (ns3Var2 != null) {
                    ns3Var2.setProgress(this.a0.b());
                }
            }
        } else if (i == ru7.e2 && (qbbVar = this.a0) != null && objArr[0] == qbbVar.r) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sbb.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        pbb pbbVar = this.F;
        if (pbbVar != null) {
            this.L = bitmap;
            if (pbbVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                pbb pbbVar2 = this.F;
                if (pbbVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    pbb pbbVar3 = this.F;
                    matrix.postRotate(pbbVar3.c, pbbVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
                    pbb pbbVar4 = this.F;
                    if ((pbbVar4.c / 90) % 2 != 0) {
                        float height = (pbbVar4.e().getHeight() - this.F.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.F.d().getHeight(), bitmap.getHeight() / this.F.d().getWidth());
                    canvas.drawBitmap(this.F.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(pbbVar2.d(), (Rect) null, rect, paint);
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
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(r63.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.Q;
    }

    public float getSegmentBorderImageWidth() {
        return this.P;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        pbb pbbVar;
        if (this.M && (pbbVar = this.F) != null) {
            return pbbVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public rvb getThanosEffect() {
        if (!rvb.c()) {
            return null;
        }
        if (this.T == null) {
            rvb rvbVar = new rvb(getContext(), new jbb(this, (byte) 0));
            this.T = rvbVar;
            addView(rvbVar, b1f.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        boolean z3;
        float d;
        fn fnVar = this.c;
        fnVar.a = viewGroup;
        boolean z4 = this.j0;
        if (z4 || fnVar.c > 0.0f) {
            if (viewGroup == null) {
                d = 1.0f;
            } else {
                if (z4 && !z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d = fnVar.d(z3);
            }
            pbb[] pbbVarArr = this.I;
            if (pbbVarArr != null) {
                for (pbb pbbVar : pbbVarArr) {
                    if (pbbVar != null && pbbVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            pbbVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        ns3 ns3Var = this.e0;
        if (ns3Var != null) {
            ns3Var.a();
            this.e0 = null;
        }
    }

    public final pbb j(float f, float f2) {
        int width;
        int height;
        if (this.J != null) {
            int i = 0;
            while (true) {
                pbb[] pbbVarArr = this.I;
                if (i < pbbVarArr.length) {
                    pbb pbbVar = pbbVarArr[i];
                    if (pbbVar != null) {
                        int i2 = (pbbVar.c / 90) % 2;
                        Bitmap bitmap = this.J;
                        if (i2 != 0) {
                            width = bitmap.getHeight();
                            height = this.J.getWidth();
                        } else {
                            width = bitmap.getWidth();
                            height = this.J.getHeight();
                        }
                        RectF rectF = am.P;
                        RectF rectF2 = this.I[i].i;
                        float f3 = width;
                        float f4 = this.g0;
                        float f5 = height;
                        float f6 = this.h0;
                        rectF.set((rectF2.left / f3) * f4, (rectF2.top / f5) * f6, (rectF2.right / f3) * f4, (rectF2.bottom / f5) * f6);
                        this.f0.mapRect(rectF);
                        if (rectF.contains(f, f2)) {
                            return pbbVar;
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
        pbb[] pbbVarArr = this.I;
        if (pbbVarArr != null) {
            for (pbb pbbVar : pbbVarArr) {
                if (pbbVar != null && (bitmap = pbbVar.e) != null) {
                    bitmap.recycle();
                    pbbVar.e = null;
                    Bitmap bitmap2 = pbbVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        pbbVar.g = null;
                    }
                    d(pbbVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, qh8 qh8Var) {
        int i4;
        int i5;
        eo7 eo7Var;
        if (i2 <= 0) {
            i4 = am.q.x;
        } else {
            i4 = i2;
        }
        if (i3 <= 0) {
            i5 = am.q.y;
        } else {
            i5 = i3;
        }
        this.U = i4;
        this.V = i5;
        if (!this.E && !this.y && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            this.J = bitmap;
            this.K = i;
            this.d0 = null;
            r71 r71Var = new r71(this, i, qh8Var, (byte) 5);
            this.y = true;
            r10 r10Var = new r10();
            r10Var.b = true;
            r10Var.c = true;
            a1e a = r8f.a(new mmb(r10Var));
            if (m54.l(getContext()).h()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.J;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, jwb.Fm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                r71Var.a(arrayList);
                return;
            }
            vv5 a2 = vv5.a(i, bitmap);
            a.c(a2).addOnSuccessListener(new una(r71Var, (byte) 14)).addOnFailureListener(new xg(this, bitmap, i, qh8Var, r71Var));
            if (this.d0 == null) {
                xr5 xr5Var = xr5.b;
                f5f.i(xr5Var, "options cannot be null");
                synchronized (eo7.class) {
                    eo7Var = (eo7) zl7.c().a(eo7.class);
                }
                v49 v49Var = (v49) eo7Var.a.get(xr5.class);
                f5f.h(v49Var);
                z0e z0eVar = (z0e) v49Var.get();
                z0eVar.getClass();
                ohf ohfVar = z0eVar.c;
                ?? obj2 = new Object();
                obj2.c = g6f.TYPE_THIN;
                gwb.c(1, new ne1(ohfVar, new ny((dq) obj2, 1), r6f.ON_DEVICE_IMAGE_LABEL_CREATE, ohfVar.b(), (byte) 4));
                new wr5((mo6) z0eVar.a.c(xr5Var), (Executor) z0eVar.b.a.get(), new hb4("vision.ica", 1L)).c(a2).addOnSuccessListener(new una(this, (byte) 15)).addOnFailureListener(new sma((byte) 16));
            }
            ArrayList arrayList2 = rx6.d0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                ay3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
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
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.m0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.l0.addPath(this.m0, this.k0);
        this.l0.computeBounds(this.n0, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.a).b(this, ru7.W1);
        ru7.f(this.a).b(this, ru7.Y1);
        ru7.f(this.a).b(this, ru7.X1);
        ru7.f(this.a).b(this, ru7.e2);
        ru7.f(this.a).b(this, ru7.c2);
        ru7.f(this.a).b(this, ru7.d2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            ru7.f(i).n(this, ru7.W1);
            ru7.f(this.a).n(this, ru7.Y1);
            ru7.f(this.a).n(this, ru7.X1);
            ru7.f(this.a).n(this, ru7.e2);
            ru7.f(this.a).n(this, ru7.c2);
            ru7.f(this.a).n(this, ru7.d2);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = am.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = am.P;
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
        rectF.inset(am.M(-1.0f), am.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.N.setTranslationY(-((getMeasuredWidth() / 2.0f) + am.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.q0;
            arrayList.clear();
            if (this.j0) {
                Rect rect = this.r0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, am.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final wmc wmcVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final tx1 tx1Var, final c cVar) {
        am.g3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                qbb qbbVar;
                sbb sbbVar = sbb.this;
                tx1 tx1Var2 = tx1Var;
                if (tx1Var2 != null && (qbbVar = sbbVar.a0) != null && qbbVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    qbb qbbVar2 = sbbVar.a0;
                    if (qbbVar2 != null) {
                        qbbVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    sbbVar.a0 = obj;
                }
                qbb qbbVar3 = sbbVar.a0;
                qbbVar3.c = str2;
                String str4 = str;
                qbbVar3.b = str4;
                qbbVar3.a = str4;
                qbbVar3.d = charSequence;
                qbbVar3.h = z;
                qbbVar3.i = j;
                qbbVar3.j = stickerSet;
                qbbVar3.k = document;
                wmc wmcVar2 = wmcVar;
                qbbVar3.s = wmcVar2;
                qbbVar3.l = str3;
                qbbVar3.n = tx1Var2;
                qbbVar3.m = cVar;
                ArrayList arrayList = qbbVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    qbbVar3.p.add(new File(qbbVar3.b));
                }
                if (!TextUtils.isEmpty(qbbVar3.a) && !TextUtils.equals(qbbVar3.a, qbbVar3.b)) {
                    arrayList.add(new File(qbbVar3.a));
                }
                if (!TextUtils.isEmpty(qbbVar3.l)) {
                    arrayList.add(new File(qbbVar3.l));
                }
                if (!z2) {
                    sbbVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        qbb qbbVar4 = sbbVar.a0;
                        qbbVar4.e = rx6.c0(document3, qbbVar4.c);
                        sbbVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = sbbVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        sbbVar.b();
                    } else if (wmcVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        qbb qbbVar5 = sbbVar.a0;
                        String absolutePath = kgb.w(djc.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        qbbVar5.b = absolutePath;
                        sbbVar.a0.r = new ca7(djc.t0, tL_message, null, false, false);
                        sbbVar.a0.r.r0 = wmcVar2;
                        MediaController.y().f0(sbbVar.a0.r, false, false, false);
                    } else {
                        gf4.H(sbbVar.a).j0(false, 67108864, str4, true);
                    }
                }
                if (tx1Var2 == null) {
                    ns3 ns3Var = sbbVar.e0;
                    if (ns3Var == null) {
                        ns3Var = new ns3(sbbVar.getContext(), jh6.M0(2131746579, null));
                        sbbVar.e0 = ns3Var;
                    }
                    ns3Var.setOnCancelListener(new jbb(sbbVar, (byte) 1));
                    if (sbbVar.e0.getParent() == null) {
                        sbbVar.addView(sbbVar.e0, b1f.e(-1, -1, 17));
                    }
                    ns3 ns3Var2 = sbbVar.e0;
                    ns3Var2.F = true;
                    ns3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = ru7.d2;
            int i4 = ru7.c2;
            int i5 = ru7.e2;
            int i6 = ru7.X1;
            int i7 = ru7.Y1;
            int i8 = ru7.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                ru7.f(this.a).n(this, i8);
                ru7.f(this.a).n(this, i7);
                ru7.f(this.a).n(this, i6);
                ru7.f(this.a).n(this, i5);
                ru7.f(this.a).n(this, i4);
                ru7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                ru7.f(this.a).b(this, i8);
                ru7.f(this.a).b(this, i7);
                ru7.f(this.a).b(this, i6);
                ru7.f(this.a).b(this, i5);
                ru7.f(this.a).b(this, i4);
                ru7.f(this.a).b(this, i3);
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
                f2 = am.M(-18.0f);
            }
            alpha.translationX(f2).setInterpolator(r63.h).setDuration(320L).start();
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, am.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(cbb cbbVar) {
        this.c0 = cbbVar;
    }
}
