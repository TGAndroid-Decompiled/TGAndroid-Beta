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
public final class dlb extends FrameLayout implements r18 {
    public volatile boolean H;
    public alb I;
    public float J;
    public boolean K;
    public alb[] L;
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
    public r5c W;
    public int a;
    public int a0;
    public final hn b;
    public int b0;
    public final hn c;
    public boolean c0;
    public final Paint d;
    public blb d0;
    public final Paint e;
    public final f6c e0;
    public final Paint f;
    public nkb f0;
    public String g0;
    public final Paint h;
    public uv3 h0;
    public final Matrix i0;
    public float j0;
    public float k0;
    public final lc8 l0;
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

    public dlb(ContextThemeWrapper contextThemeWrapper, f6c f6cVar) {
        super(contextThemeWrapper);
        this.a = -1;
        i83 i83Var = i83.h;
        this.b = new hn(0.0f, (View) null, 0L, 420L, i83Var);
        this.c = new hn(0.0f, (View) null, 0L, 420L, i83Var);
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
        this.e0 = f6cVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(cm.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{cm.M(5.0f), cm.M(10.0f)}, 0.5f));
        paint.setShadowLayer(cm.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(140);
        TextView textView = new TextView(contextThemeWrapper);
        this.Q = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, zdf.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(cm.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(cm.M(20.0f)));
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(cm.M(4.0f), blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(cm.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(cm.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(cm.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        lc8 lc8Var = new lc8(contextThemeWrapper);
        this.l0 = lc8Var;
        lc8Var.setAlpha(0.0f);
        lc8Var.setTranslationX(-cm.M(18.0f));
        lc8Var.b(0.33f, 10.0f);
        lc8Var.setBrushWeight(this.J);
        lc8Var.setValueOverride(new it8(this, (byte) 21));
        lc8Var.setTranslationX(-cm.M(18.0f));
        lc8Var.setAlpha(0.0f);
        addView(lc8Var, zdf.c(-1.0f, -1));
    }

    public static void d(alb albVar, int i, int i2) {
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
        int width = albVar.e().getWidth();
        int height = albVar.e().getHeight();
        float max = Math.max(width, height);
        if (hwa.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((albVar.c / 90) % 2 != 0) {
            width = albVar.e().getHeight();
            height = albVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (albVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(albVar.c, albVar.e().getWidth() / 2.0f, albVar.d.getHeight() / 2.0f);
            if ((albVar.c / 90) % 2 != 0) {
                float height2 = (albVar.e().getHeight() - albVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(albVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(albVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        zkb zkbVar = null;
        zkb zkbVar2 = null;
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
                    zkbVar2 = new zkb(min, width3, width2);
                }
                if (zkbVar == null && z9 && iArr[i6] != 0) {
                    zkbVar = new zkb(min, width3, width2);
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
                    zkbVar2 = new zkb(min, width3, width2);
                }
                if (zkbVar != null) {
                    arrayList.add(zkbVar);
                }
                if (zkbVar2 != null) {
                    arrayList2.add(zkbVar2);
                }
                zkbVar = null;
                zkbVar2 = null;
            }
            if (z10 && z6) {
                zkbVar = new zkb(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        zkb zkbVar3 = null;
        zkb zkbVar4 = null;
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
                    zkbVar4 = new zkb(min, height4, height5);
                }
                if (zkbVar3 == null && z5 && iArr[width5] != 0) {
                    zkbVar3 = new zkb(min, height4, height5);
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
                    zkbVar4 = new zkb(min, height4, height5);
                }
                if (zkbVar3 != null) {
                    arrayList3.add(zkbVar3);
                }
                if (zkbVar4 != null) {
                    arrayList4.add(zkbVar4);
                }
                zkbVar3 = null;
                zkbVar4 = null;
            }
            if (z3 && z) {
                zkbVar3 = new zkb(min, height4, height5);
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
            zkb zkbVar5 = (zkb) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) zkbVar5).x, ((Point) zkbVar5).y);
            } else {
                path.lineTo(((Point) zkbVar5).x, ((Point) zkbVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                zkb zkbVar6 = (zkb) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) zkbVar6).x, ((Point) zkbVar6).y);
                } else {
                    path2.lineTo(((Point) zkbVar6).x, ((Point) zkbVar6).y);
                }
                i9 += 2;
            } else {
                alb.a(albVar).reset();
                alb.a(albVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                albVar.j = f10 * min2;
                albVar.k = f13 * min2;
                alb.a(albVar).offset((-albVar.j) / f11, (-albVar.k) / f11);
                albVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((zkb) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            zkb zkbVar = (zkb) arrayList.get(i - 1);
            zkb zkbVar2 = (zkb) arrayList.get(i);
            i++;
            zkb zkbVar3 = (zkb) arrayList.get(i);
            int i2 = ((Point) zkbVar2).x;
            int i3 = ((Point) zkbVar).x;
            int i4 = ((Point) zkbVar3).y;
            int i5 = ((Point) zkbVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) zkbVar3).x - i3) * (((Point) zkbVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(zkbVar2);
            }
        }
        arrayList2.add((zkb) y40.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final blb blbVar = this.d0;
        if (blbVar != null) {
            final int i = ztc.w0;
            blbVar.o = true;
            if (blbVar.m != null) {
                i();
                blbVar.m.a(blbVar.b, blbVar.e.document);
                cm.g3(new f5b((byte) 5), 250L);
            } else if (blbVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = l47.c0(blbVar.k, blbVar.c).document;
                tL_stickers_replaceSticker.new_sticker = blbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) {
                    public final dlb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final dlb dlbVar = this.b;
                                final int i2 = i;
                                final blb blbVar2 = blbVar;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final blb blbVar3 = blbVar2;
                                        int i3 = i2;
                                        final dlb dlbVar2 = dlbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    l47.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!l47.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        l47.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var = dlbVar2.h0;
                                                    if (uv3Var != null) {
                                                        uv3Var.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar4 = blbVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            dlb dlbVar3 = dlbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar4.f.document;
                                                                    String str = blbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject3, document, str, bool);
                                                                    dlbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject3, blbVar4.f.document, blbVar4.l, Boolean.TRUE);
                                                                    dlbVar3.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar4.f.document;
                                                                    String str2 = blbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject3, document2, str2, bool2);
                                                                    dlbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar2.n(tL_error2);
                                                    dlbVar2.i();
                                                }
                                                py1 py1Var = blbVar3.n;
                                                if (py1Var != null) {
                                                    py1Var.a(Boolean.valueOf(z));
                                                    blbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    l47.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    l47.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    uv3 uv3Var2 = dlbVar2.h0;
                                                    if (uv3Var2 != null) {
                                                        uv3Var2.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar4 = blbVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            dlb dlbVar3 = dlbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar4.f.document;
                                                                    String str = blbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar4.f.document, blbVar4.l, Boolean.TRUE);
                                                                    dlbVar3.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar4.f.document;
                                                                    String str2 = blbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    dlbVar2.n(tL_error2);
                                                    dlbVar2.i();
                                                }
                                                py1 py1Var2 = blbVar3.n;
                                                if (py1Var2 != null) {
                                                    py1Var2.a(Boolean.valueOf(z));
                                                    blbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    l47.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!l47.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        l47.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var3 = dlbVar2.h0;
                                                    if (uv3Var3 != null) {
                                                        uv3Var3.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar4 = blbVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            dlb dlbVar3 = dlbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar4.f.document;
                                                                    String str = blbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar4.f.document, blbVar4.l, Boolean.TRUE);
                                                                    dlbVar3.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar4.f.document;
                                                                    String str2 = blbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar2.n(tL_error2);
                                                    dlbVar2.i();
                                                }
                                                py1 py1Var3 = blbVar3.n;
                                                if (py1Var3 != null) {
                                                    py1Var3.a(Boolean.valueOf(z));
                                                    blbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final dlb dlbVar2 = this.b;
                                final int i3 = i;
                                final blb blbVar3 = blbVar;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final blb blbVar32 = blbVar3;
                                        int i32 = i3;
                                        final dlb dlbVar22 = dlbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    l47.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var = dlbVar22.h0;
                                                    if (uv3Var != null) {
                                                        uv3Var.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar4 = blbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            dlb dlbVar3 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar4.f.document;
                                                                    String str = blbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar4.f.document, blbVar4.l, Boolean.TRUE);
                                                                    dlbVar3.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar4.f.document;
                                                                    String str2 = blbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var = blbVar32.n;
                                                if (py1Var != null) {
                                                    py1Var.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    l47.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    l47.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    uv3 uv3Var2 = dlbVar22.h0;
                                                    if (uv3Var2 != null) {
                                                        uv3Var2.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar4 = blbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            dlb dlbVar3 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar4.f.document;
                                                                    String str = blbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar4.f.document, blbVar4.l, Boolean.TRUE);
                                                                    dlbVar3.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar4.f.document;
                                                                    String str2 = blbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var2 = blbVar32.n;
                                                if (py1Var2 != null) {
                                                    py1Var2.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    l47.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var3 = dlbVar22.h0;
                                                    if (uv3Var3 != null) {
                                                        uv3Var3.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar4 = blbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            dlb dlbVar3 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar4.f.document;
                                                                    String str = blbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar4.f.document, blbVar4.l, Boolean.TRUE);
                                                                    dlbVar3.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar4.f.document;
                                                                    String str2 = blbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var3 = blbVar32.n;
                                                if (py1Var3 != null) {
                                                    py1Var3.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final dlb dlbVar3 = this.b;
                                final int i4 = i;
                                final blb blbVar4 = blbVar;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final blb blbVar32 = blbVar4;
                                        int i32 = i4;
                                        final dlb dlbVar22 = dlbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    l47.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var = dlbVar22.h0;
                                                    if (uv3Var != null) {
                                                        uv3Var.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var = blbVar32.n;
                                                if (py1Var != null) {
                                                    py1Var.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    l47.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    l47.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    uv3 uv3Var2 = dlbVar22.h0;
                                                    if (uv3Var2 != null) {
                                                        uv3Var2.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var2 = blbVar32.n;
                                                if (py1Var2 != null) {
                                                    py1Var2.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    l47.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var3 = dlbVar22.h0;
                                                    if (uv3Var3 != null) {
                                                        uv3Var3.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var3 = blbVar32.n;
                                                if (py1Var3 != null) {
                                                    py1Var3.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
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
            } else if (blbVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = blbVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(blbVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) {
                    public final dlb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final dlb dlbVar = this.b;
                                final int i2 = i;
                                final blb blbVar2 = blbVar;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final blb blbVar32 = blbVar2;
                                        int i32 = i2;
                                        final dlb dlbVar22 = dlbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    l47.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var = dlbVar22.h0;
                                                    if (uv3Var != null) {
                                                        uv3Var.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var = blbVar32.n;
                                                if (py1Var != null) {
                                                    py1Var.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    l47.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    l47.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    uv3 uv3Var2 = dlbVar22.h0;
                                                    if (uv3Var2 != null) {
                                                        uv3Var2.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var2 = blbVar32.n;
                                                if (py1Var2 != null) {
                                                    py1Var2.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    l47.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var3 = dlbVar22.h0;
                                                    if (uv3Var3 != null) {
                                                        uv3Var3.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var3 = blbVar32.n;
                                                if (py1Var3 != null) {
                                                    py1Var3.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final dlb dlbVar2 = this.b;
                                final int i3 = i;
                                final blb blbVar3 = blbVar;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final blb blbVar32 = blbVar3;
                                        int i32 = i3;
                                        final dlb dlbVar22 = dlbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    l47.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var = dlbVar22.h0;
                                                    if (uv3Var != null) {
                                                        uv3Var.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var = blbVar32.n;
                                                if (py1Var != null) {
                                                    py1Var.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    l47.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    l47.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    uv3 uv3Var2 = dlbVar22.h0;
                                                    if (uv3Var2 != null) {
                                                        uv3Var2.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var2 = blbVar32.n;
                                                if (py1Var2 != null) {
                                                    py1Var2.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    l47.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var3 = dlbVar22.h0;
                                                    if (uv3Var3 != null) {
                                                        uv3Var3.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var3 = blbVar32.n;
                                                if (py1Var3 != null) {
                                                    py1Var3.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final dlb dlbVar3 = this.b;
                                final int i4 = i;
                                final blb blbVar4 = blbVar;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final blb blbVar32 = blbVar4;
                                        int i32 = i4;
                                        final dlb dlbVar22 = dlbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    l47.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var = dlbVar22.h0;
                                                    if (uv3Var != null) {
                                                        uv3Var.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var = blbVar32.n;
                                                if (py1Var != null) {
                                                    py1Var.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    l47.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    l47.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    uv3 uv3Var2 = dlbVar22.h0;
                                                    if (uv3Var2 != null) {
                                                        uv3Var2.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var2 = blbVar32.n;
                                                if (py1Var2 != null) {
                                                    py1Var2.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    l47.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var3 = dlbVar22.h0;
                                                    if (uv3Var3 != null) {
                                                        uv3Var3.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var3 = blbVar32.n;
                                                if (py1Var3 != null) {
                                                    py1Var3.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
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
            } else if (blbVar.h) {
                i();
                v18.f(i).m(v18.v3, Boolean.FALSE);
                cm.g3(new ibb(blbVar, (byte) 12), 350L);
                py1 py1Var = blbVar.n;
                if (py1Var != null) {
                    py1Var.a(Boolean.TRUE);
                }
            } else if (blbVar.i != 0) {
                noa.B(i).t0(blbVar.f.document, null, blbVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                uv3 uv3Var = this.h0;
                if (uv3Var != null) {
                    uv3Var.setProgress(1.0f);
                }
                cm.g3(new do7(this, i, (byte) 25), 450L);
                py1 py1Var2 = blbVar.n;
                if (py1Var2 != null) {
                    py1Var2.a(Boolean.TRUE);
                    blbVar.n = null;
                }
            } else if (blbVar.j != null) {
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                tL_stickers_addStickerToSet.stickerset = l47.b0(blbVar.j);
                tL_stickers_addStickerToSet.sticker = blbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) {
                    public final dlb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final dlb dlbVar = this.b;
                                final int i2 = i;
                                final blb blbVar2 = blbVar;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final blb blbVar32 = blbVar2;
                                        int i32 = i2;
                                        final dlb dlbVar22 = dlbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    l47.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var2 = dlbVar22.h0;
                                                    if (uv3Var2 != null) {
                                                        uv3Var2.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var3 = blbVar32.n;
                                                if (py1Var3 != null) {
                                                    py1Var3.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    l47.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    l47.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    uv3 uv3Var22 = dlbVar22.h0;
                                                    if (uv3Var22 != null) {
                                                        uv3Var22.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var22 = blbVar32.n;
                                                if (py1Var22 != null) {
                                                    py1Var22.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    l47.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var3 = dlbVar22.h0;
                                                    if (uv3Var3 != null) {
                                                        uv3Var3.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var32 = blbVar32.n;
                                                if (py1Var32 != null) {
                                                    py1Var32.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final dlb dlbVar2 = this.b;
                                final int i3 = i;
                                final blb blbVar3 = blbVar;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final blb blbVar32 = blbVar3;
                                        int i32 = i3;
                                        final dlb dlbVar22 = dlbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    l47.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var2 = dlbVar22.h0;
                                                    if (uv3Var2 != null) {
                                                        uv3Var2.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var3 = blbVar32.n;
                                                if (py1Var3 != null) {
                                                    py1Var3.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    l47.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    l47.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    uv3 uv3Var22 = dlbVar22.h0;
                                                    if (uv3Var22 != null) {
                                                        uv3Var22.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var22 = blbVar32.n;
                                                if (py1Var22 != null) {
                                                    py1Var22.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    l47.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var3 = dlbVar22.h0;
                                                    if (uv3Var3 != null) {
                                                        uv3Var3.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var32 = blbVar32.n;
                                                if (py1Var32 != null) {
                                                    py1Var32.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final dlb dlbVar3 = this.b;
                                final int i4 = i;
                                final blb blbVar4 = blbVar;
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final blb blbVar32 = blbVar4;
                                        int i32 = i4;
                                        final dlb dlbVar22 = dlbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    l47.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var2 = dlbVar22.h0;
                                                    if (uv3Var2 != null) {
                                                        uv3Var2.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var3 = blbVar32.n;
                                                if (py1Var3 != null) {
                                                    py1Var3.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    l47.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    l47.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    uv3 uv3Var22 = dlbVar22.h0;
                                                    if (uv3Var22 != null) {
                                                        uv3Var22.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var22 = blbVar32.n;
                                                if (py1Var22 != null) {
                                                    py1Var22.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    l47.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!l47.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        l47.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uv3 uv3Var3 = dlbVar22.h0;
                                                    if (uv3Var3 != null) {
                                                        uv3Var3.setProgress(1.0f);
                                                    }
                                                    cm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            blb blbVar42 = blbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            dlb dlbVar32 = dlbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v18 f = v18.f(ztc.w0);
                                                                    TLRPC.Document document = blbVar42.f.document;
                                                                    String str = blbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    dlbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v18.f(ztc.w0).m(219, Boolean.FALSE, tLObject32, blbVar42.f.document, blbVar42.l, Boolean.TRUE);
                                                                    dlbVar32.i();
                                                                    return;
                                                                default:
                                                                    v18 f2 = v18.f(ztc.w0);
                                                                    TLRPC.Document document2 = blbVar42.f.document;
                                                                    String str2 = blbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    dlbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    dlbVar22.n(tL_error2);
                                                    dlbVar22.i();
                                                }
                                                py1 py1Var32 = blbVar32.n;
                                                if (py1Var32 != null) {
                                                    py1Var32.a(Boolean.valueOf(z));
                                                    blbVar32.n = null;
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
                alb[] albVarArr = this.L;
                if (i >= albVarArr.length) {
                    break;
                }
                alb albVar = albVarArr[i];
                if (albVar != null) {
                    albVar.h();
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
        blb blbVar = this.d0;
        if (blbVar != null) {
            if (!blbVar.o) {
                blbVar.a();
            }
            this.d0 = null;
        }
        i();
        this.c0 = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        blb blbVar;
        if (i == v18.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            blb blbVar2 = this.d0;
            if (blbVar2 != null && str.equalsIgnoreCase(blbVar2.b)) {
                blb blbVar3 = this.d0;
                blbVar3.g = inputFile;
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = blbVar3.g;
                if (blbVar3.s != null) {
                    tL_inputMediaUploadedDocument.mime_type = "video/webm";
                } else {
                    tL_inputMediaUploadedDocument.mime_type = "image/webp";
                }
                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                tL_documentAttributeSticker.alt = blbVar3.c;
                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
                ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_messages_uploadMedia, new x9b(this, blbVar3, (byte) 5), 2);
            }
        } else if (i == v18.Y1) {
            String str2 = (String) objArr[0];
            blb blbVar4 = this.d0;
            if (blbVar4 != null && str2.equalsIgnoreCase(blbVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    blb blbVar5 = this.d0;
                    blbVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, blbVar5.u);
                    uv3 uv3Var = this.h0;
                    if (uv3Var != null) {
                        uv3Var.setProgress(this.d0.b());
                    }
                }
            }
        } else if (i == v18.X1) {
            String str3 = (String) objArr[0];
            blb blbVar6 = this.d0;
            if (blbVar6 != null && str3.equalsIgnoreCase(blbVar6.b)) {
                i();
            }
        } else if (i == v18.c2) {
            blb blbVar7 = this.d0;
            if (blbVar7 != null && objArr[0] == blbVar7.r) {
                kj4.H(ztc.w0).j0(false, 67108864, this.d0.b, true);
            }
        } else if (i == v18.d2) {
            blb blbVar8 = this.d0;
            if (blbVar8 != null && objArr[0] == blbVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.d0.r.r0.Y = true;
                kj4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
                blb blbVar9 = this.d0;
                blbVar9.t = Math.max(blbVar9.t, floatValue);
                uv3 uv3Var2 = this.h0;
                if (uv3Var2 != null) {
                    uv3Var2.setProgress(this.d0.b());
                }
            }
        } else if (i == v18.e2 && (blbVar = this.d0) != null && objArr[0] == blbVar.r) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dlb.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        alb albVar = this.I;
        if (albVar != null) {
            this.O = bitmap;
            if (albVar.f != null && this.P) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                alb albVar2 = this.I;
                if (albVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    alb albVar3 = this.I;
                    matrix.postRotate(albVar3.c, albVar3.d().getWidth() / 2.0f, this.I.d().getHeight() / 2.0f);
                    alb albVar4 = this.I;
                    if ((albVar4.c / 90) % 2 != 0) {
                        float height = (albVar4.e().getHeight() - this.I.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.I.d().getHeight(), bitmap.getHeight() / this.I.d().getWidth());
                    canvas.drawBitmap(this.I.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(albVar2.d(), (Rect) null, rect, paint);
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void g() {
        this.b.e(false, 0.0f);
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.R = null;
        }
        setOnClickListener(null);
        setClickable(false);
        TextView textView = this.Q;
        textView.animate().cancel();
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(i83.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.T;
    }

    public float getSegmentBorderImageWidth() {
        return this.S;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        alb albVar;
        if (this.P && (albVar = this.I) != null) {
            return albVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.M;
    }

    public r5c getThanosEffect() {
        if (!r5c.c()) {
            return null;
        }
        if (this.W == null) {
            r5c r5cVar = new r5c(getContext(), new ukb(this, (byte) 0));
            this.W = r5cVar;
            addView(r5cVar, zdf.c(-1.0f, -1));
        }
        return this.W;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        boolean z3;
        float d;
        hn hnVar = this.c;
        hnVar.a = viewGroup;
        boolean z4 = this.m0;
        if (z4 || hnVar.c > 0.0f) {
            if (viewGroup == null) {
                d = 1.0f;
            } else {
                if (z4 && !z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d = hnVar.d(z3);
            }
            alb[] albVarArr = this.L;
            if (albVarArr != null) {
                for (alb albVar : albVarArr) {
                    if (albVar != null && albVar == this.I) {
                        float f = this.J;
                        if (f > 0.0f) {
                            albVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        uv3 uv3Var = this.h0;
        if (uv3Var != null) {
            uv3Var.a();
            this.h0 = null;
        }
    }

    public final alb j(float f, float f2) {
        int width;
        int height;
        if (this.M != null) {
            int i = 0;
            while (true) {
                alb[] albVarArr = this.L;
                if (i < albVarArr.length) {
                    alb albVar = albVarArr[i];
                    if (albVar != null) {
                        int i2 = (albVar.c / 90) % 2;
                        Bitmap bitmap = this.M;
                        if (i2 != 0) {
                            width = bitmap.getHeight();
                            height = this.M.getWidth();
                        } else {
                            width = bitmap.getWidth();
                            height = this.M.getHeight();
                        }
                        RectF rectF = cm.P;
                        RectF rectF2 = this.L[i].i;
                        float f3 = width;
                        float f4 = this.j0;
                        float f5 = height;
                        float f6 = this.k0;
                        rectF.set((rectF2.left / f3) * f4, (rectF2.top / f5) * f6, (rectF2.right / f3) * f4, (rectF2.bottom / f5) * f6);
                        this.i0.mapRect(rectF);
                        if (rectF.contains(f, f2)) {
                            return albVar;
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
        alb[] albVarArr = this.L;
        if (albVarArr != null) {
            for (alb albVar : albVarArr) {
                if (albVar != null && (bitmap = albVar.e) != null) {
                    bitmap.recycle();
                    albVar.e = null;
                    Bitmap bitmap2 = albVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        albVar.g = null;
                    }
                    d(albVar, this.a0, this.b0);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, np8 np8Var) {
        int i4;
        int i5;
        bv7 bv7Var;
        if (i2 <= 0) {
            i4 = cm.q.x;
        } else {
            i4 = i2;
        }
        if (i3 <= 0) {
            i5 = cm.q.y;
        } else {
            i5 = i3;
        }
        this.a0 = i4;
        this.b0 = i5;
        if (!this.H && !this.y && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            this.M = bitmap;
            this.N = i;
            this.g0 = null;
            l81 l81Var = new l81(this, i, np8Var, (byte) 5);
            this.y = true;
            b20 b20Var = new b20();
            b20Var.b = true;
            b20Var.c = true;
            lde a = olf.a(new kwb(b20Var));
            if (w84.l(getContext()).i()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.M;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, j6c.zm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                l81Var.a(arrayList);
                return;
            }
            q16 a2 = q16.a(i, bitmap);
            a.c(a2).addOnSuccessListener(new uva(l81Var, (byte) 15)).addOnFailureListener(new zg(this, bitmap, i, np8Var, l81Var));
            if (this.g0 == null) {
                sx5 sx5Var = sx5.b;
                mif.i(sx5Var, "options cannot be null");
                synchronized (bv7.class) {
                    bv7Var = (bv7) ts7.c().a(bv7.class);
                }
                vc9 vc9Var = (vc9) bv7Var.a.get(sx5.class);
                mif.h(vc9Var);
                kde kdeVar = (kde) vc9Var.get();
                kdeVar.getClass();
                auf aufVar = kdeVar.c;
                ?? obj2 = new Object();
                obj2.c = uif.TYPE_THIN;
                mke.a(1, new if1(aufVar, new ty((fq) obj2, 1), fjf.ON_DEVICE_IMAGE_LABEL_CREATE, aufVar.b(), (byte) 4));
                new rx5((tu6) kdeVar.a.c(sx5Var), (Executor) kdeVar.b.a.get(), new lf4("vision.ica", 1L)).c(a2).addOnSuccessListener(new uva(this, (byte) 16)).addOnFailureListener(new ffa((byte) 23));
            }
            ArrayList arrayList2 = l47.d0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                m14.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
            }
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error != null && !"PACK_TITLE_INVALID".equals(tL_error.text)) {
            new d51((FrameLayout) getParent(), this.e0).t(tL_error.text, null).j();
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
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.p0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.o0.addPath(this.p0, this.n0);
        this.o0.computeBounds(this.q0, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.W1);
        v18.f(this.a).b(this, v18.Y1);
        v18.f(this.a).b(this, v18.X1);
        v18.f(this.a).b(this, v18.e2);
        v18.f(this.a).b(this, v18.c2);
        v18.f(this.a).b(this, v18.d2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            v18.f(i).n(this, v18.W1);
            v18.f(this.a).n(this, v18.Y1);
            v18.f(this.a).n(this, v18.X1);
            v18.f(this.a).n(this, v18.e2);
            v18.f(this.a).n(this, v18.c2);
            v18.f(this.a).n(this, v18.d2);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = cm.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = cm.P;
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
        rectF.inset(cm.M(-1.0f), cm.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.Q.setTranslationY(-((getMeasuredWidth() / 2.0f) + cm.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.t0;
            arrayList.clear();
            if (this.m0) {
                Rect rect = this.u0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, cm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final byc bycVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final py1 py1Var, final c cVar) {
        cm.g3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                blb blbVar;
                dlb dlbVar = dlb.this;
                py1 py1Var2 = py1Var;
                if (py1Var2 != null && (blbVar = dlbVar.d0) != null && blbVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    blb blbVar2 = dlbVar.d0;
                    if (blbVar2 != null) {
                        blbVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    dlbVar.d0 = obj;
                }
                blb blbVar3 = dlbVar.d0;
                blbVar3.c = str2;
                String str4 = str;
                blbVar3.b = str4;
                blbVar3.a = str4;
                blbVar3.d = charSequence;
                blbVar3.h = z;
                blbVar3.i = j;
                blbVar3.j = stickerSet;
                blbVar3.k = document;
                byc bycVar2 = bycVar;
                blbVar3.s = bycVar2;
                blbVar3.l = str3;
                blbVar3.n = py1Var2;
                blbVar3.m = cVar;
                ArrayList arrayList = blbVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    blbVar3.p.add(new File(blbVar3.b));
                }
                if (!TextUtils.isEmpty(blbVar3.a) && !TextUtils.equals(blbVar3.a, blbVar3.b)) {
                    arrayList.add(new File(blbVar3.a));
                }
                if (!TextUtils.isEmpty(blbVar3.l)) {
                    arrayList.add(new File(blbVar3.l));
                }
                if (!z2) {
                    dlbVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        blb blbVar4 = dlbVar.d0;
                        blbVar4.e = l47.c0(document3, blbVar4.c);
                        dlbVar.d0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = dlbVar.d0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        dlbVar.b();
                    } else if (bycVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        blb blbVar5 = dlbVar.d0;
                        String absolutePath = aqb.w(ztc.w0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        blbVar5.b = absolutePath;
                        dlbVar.d0.r = new ug7(ztc.w0, tL_message, null, false, false);
                        dlbVar.d0.r.r0 = bycVar2;
                        MediaController.x().e0(dlbVar.d0.r, false, false, false);
                    } else {
                        kj4.H(dlbVar.a).j0(false, 67108864, str4, true);
                    }
                }
                if (py1Var2 == null) {
                    uv3 uv3Var = dlbVar.h0;
                    if (uv3Var == null) {
                        uv3Var = new uv3(dlbVar.getContext(), on6.M0(2131746527, null));
                        dlbVar.h0 = uv3Var;
                    }
                    uv3Var.setOnCancelListener(new ukb(dlbVar, (byte) 1));
                    if (dlbVar.h0.getParent() == null) {
                        dlbVar.addView(dlbVar.h0, zdf.e(-1, -1, 17));
                    }
                    uv3 uv3Var2 = dlbVar.h0;
                    uv3Var2.I = true;
                    uv3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = v18.d2;
            int i4 = v18.c2;
            int i5 = v18.e2;
            int i6 = v18.X1;
            int i7 = v18.Y1;
            int i8 = v18.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                v18.f(this.a).n(this, i8);
                v18.f(this.a).n(this, i7);
                v18.f(this.a).n(this, i6);
                v18.f(this.a).n(this, i5);
                v18.f(this.a).n(this, i4);
                v18.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                v18.f(this.a).b(this, i8);
                v18.f(this.a).b(this, i7);
                v18.f(this.a).b(this, i6);
                v18.f(this.a).b(this, i5);
                v18.f(this.a).b(this, i4);
                v18.f(this.a).b(this, i3);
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
                f2 = cm.M(-18.0f);
            }
            alpha.translationX(f2).setInterpolator(i83.h).setDuration(320L).start();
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, cm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(nkb nkbVar) {
        this.f0 = nkbVar;
    }
}
