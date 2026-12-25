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
public final class cmb extends FrameLayout implements r28 {
    public volatile boolean H;
    public zlb I;
    public float J;
    public boolean K;
    public zlb[] L;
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
    public m6c W;
    public int a;
    public int a0;
    public final io b;
    public int b0;
    public final io c;
    public boolean c0;
    public final Paint d;
    public amb d0;
    public final Paint e;
    public final z6c e0;
    public final Paint f;
    public llb f0;
    public String g0;
    public final Paint h;
    public zw3 h0;
    public final Matrix i0;
    public float j0;
    public float k0;
    public final ad8 l0;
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

    public cmb(ContextThemeWrapper contextThemeWrapper, z6c z6cVar) {
        super(contextThemeWrapper);
        this.a = -1;
        k93 k93Var = k93.h;
        this.b = new io(0.0f, (View) null, 0L, 420L, k93Var);
        this.c = new io(0.0f, (View) null, 0L, 420L, k93Var);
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
        this.e0 = z6cVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(cn.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{cn.M(5.0f), cn.M(10.0f)}, 0.5f));
        paint.setShadowLayer(cn.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(140);
        TextView textView = new TextView(contextThemeWrapper);
        this.Q = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, eff.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(cn.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(cn.M(20.0f)));
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(cn.M(4.0f), blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(cn.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(cn.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(cn.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        ad8 ad8Var = new ad8(contextThemeWrapper);
        this.l0 = ad8Var;
        ad8Var.setAlpha(0.0f);
        ad8Var.setTranslationX(-cn.M(18.0f));
        ad8Var.b(0.33f, 10.0f);
        ad8Var.setBrushWeight(this.J);
        ad8Var.setValueOverride(new dv8(this, (byte) 22));
        ad8Var.setTranslationX(-cn.M(18.0f));
        ad8Var.setAlpha(0.0f);
        addView(ad8Var, eff.c(-1.0f, -1));
    }

    public static void d(zlb zlbVar, int i, int i2) {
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
        int width = zlbVar.e().getWidth();
        int height = zlbVar.e().getHeight();
        float max = Math.max(width, height);
        if (xwa.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((zlbVar.c / 90) % 2 != 0) {
            width = zlbVar.e().getHeight();
            height = zlbVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (zlbVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(zlbVar.c, zlbVar.e().getWidth() / 2.0f, zlbVar.d.getHeight() / 2.0f);
            if ((zlbVar.c / 90) % 2 != 0) {
                float height2 = (zlbVar.e().getHeight() - zlbVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(zlbVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(zlbVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        ylb ylbVar = null;
        ylb ylbVar2 = null;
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
                    ylbVar2 = new ylb(min, width3, width2);
                }
                if (ylbVar == null && z9 && iArr[i6] != 0) {
                    ylbVar = new ylb(min, width3, width2);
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
                    ylbVar2 = new ylb(min, width3, width2);
                }
                if (ylbVar != null) {
                    arrayList.add(ylbVar);
                }
                if (ylbVar2 != null) {
                    arrayList2.add(ylbVar2);
                }
                ylbVar = null;
                ylbVar2 = null;
            }
            if (z10 && z6) {
                ylbVar = new ylb(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ylb ylbVar3 = null;
        ylb ylbVar4 = null;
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
                    ylbVar4 = new ylb(min, height4, height5);
                }
                if (ylbVar3 == null && z5 && iArr[width5] != 0) {
                    ylbVar3 = new ylb(min, height4, height5);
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
                    ylbVar4 = new ylb(min, height4, height5);
                }
                if (ylbVar3 != null) {
                    arrayList3.add(ylbVar3);
                }
                if (ylbVar4 != null) {
                    arrayList4.add(ylbVar4);
                }
                ylbVar3 = null;
                ylbVar4 = null;
            }
            if (z3 && z) {
                ylbVar3 = new ylb(min, height4, height5);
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
            ylb ylbVar5 = (ylb) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) ylbVar5).x, ((Point) ylbVar5).y);
            } else {
                path.lineTo(((Point) ylbVar5).x, ((Point) ylbVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                ylb ylbVar6 = (ylb) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) ylbVar6).x, ((Point) ylbVar6).y);
                } else {
                    path2.lineTo(((Point) ylbVar6).x, ((Point) ylbVar6).y);
                }
                i9 += 2;
            } else {
                zlb.a(zlbVar).reset();
                zlb.a(zlbVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                zlbVar.j = f10 * min2;
                zlbVar.k = f13 * min2;
                zlb.a(zlbVar).offset((-zlbVar.j) / f11, (-zlbVar.k) / f11);
                zlbVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((ylb) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            ylb ylbVar = (ylb) arrayList.get(i - 1);
            ylb ylbVar2 = (ylb) arrayList.get(i);
            i++;
            ylb ylbVar3 = (ylb) arrayList.get(i);
            int i2 = ((Point) ylbVar2).x;
            int i3 = ((Point) ylbVar).x;
            int i4 = ((Point) ylbVar3).y;
            int i5 = ((Point) ylbVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) ylbVar3).x - i3) * (((Point) ylbVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(ylbVar2);
            }
        }
        arrayList2.add((ylb) y50.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final amb ambVar = this.d0;
        if (ambVar != null) {
            final int i = yuc.w0;
            ambVar.o = true;
            if (ambVar.m != null) {
                i();
                ambVar.m.a(ambVar.b, ambVar.e.document);
                cn.h3(new ebb((byte) 4), 250L);
            } else if (ambVar.k != null) {
                TLMethod_stickers_replaceSticker tLMethod_stickers_replaceSticker = new TLMethod_stickers_replaceSticker();
                tLMethod_stickers_replaceSticker.sticker = i57.d0(ambVar.k, ambVar.c).document;
                tLMethod_stickers_replaceSticker.new_sticker = ambVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_stickers_replaceSticker, new RequestDelegate(this) {
                    public final cmb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final cmb cmbVar = this.b;
                                final int i2 = i;
                                final amb ambVar2 = ambVar;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final amb ambVar3 = ambVar2;
                                        int i3 = i2;
                                        final cmb cmbVar2 = cmbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    i57.e0(i3).N1(tL_messages_stickerSet, true);
                                                    if (!i57.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                                                        i57.e0(i3).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var = cmbVar2.h0;
                                                    if (zw3Var != null) {
                                                        zw3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar4 = ambVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            cmb cmbVar3 = cmbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar4.f.document;
                                                                    String str = ambVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject3, document, str, bool);
                                                                    cmbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject3, ambVar4.f.document, ambVar4.l, Boolean.TRUE);
                                                                    cmbVar3.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar4.f.document;
                                                                    String str2 = ambVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject3, document2, str2, bool2);
                                                                    cmbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar2.n(tL_error2);
                                                    cmbVar2.i();
                                                }
                                                uw1 uw1Var = ambVar3.n;
                                                if (uw1Var != null) {
                                                    uw1Var.a(Boolean.valueOf(z));
                                                    ambVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    i57.e0(i3).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    i57.e0(i3).j2(null, tLObject3, 2, null, false, false);
                                                    zw3 zw3Var2 = cmbVar2.h0;
                                                    if (zw3Var2 != null) {
                                                        zw3Var2.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar4 = ambVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            cmb cmbVar3 = cmbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar4.f.document;
                                                                    String str = ambVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar4.f.document, ambVar4.l, Boolean.TRUE);
                                                                    cmbVar3.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar4.f.document;
                                                                    String str2 = ambVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    cmbVar2.n(tL_error2);
                                                    cmbVar2.i();
                                                }
                                                uw1 uw1Var2 = ambVar3.n;
                                                if (uw1Var2 != null) {
                                                    uw1Var2.a(Boolean.valueOf(z));
                                                    ambVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    i57.e0(i3).N1(tL_messages_stickerSet2, true);
                                                    if (!i57.e0(i3).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        i57.e0(i3).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var3 = cmbVar2.h0;
                                                    if (zw3Var3 != null) {
                                                        zw3Var3.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar4 = ambVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            cmb cmbVar3 = cmbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar4.f.document;
                                                                    String str = ambVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar4.f.document, ambVar4.l, Boolean.TRUE);
                                                                    cmbVar3.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar4.f.document;
                                                                    String str2 = ambVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar2.n(tL_error2);
                                                    cmbVar2.i();
                                                }
                                                uw1 uw1Var3 = ambVar3.n;
                                                if (uw1Var3 != null) {
                                                    uw1Var3.a(Boolean.valueOf(z));
                                                    ambVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final cmb cmbVar2 = this.b;
                                final int i3 = i;
                                final amb ambVar3 = ambVar;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final amb ambVar32 = ambVar3;
                                        int i32 = i3;
                                        final cmb cmbVar22 = cmbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    i57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var = cmbVar22.h0;
                                                    if (zw3Var != null) {
                                                        zw3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar4 = ambVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            cmb cmbVar3 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar4.f.document;
                                                                    String str = ambVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar4.f.document, ambVar4.l, Boolean.TRUE);
                                                                    cmbVar3.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar4.f.document;
                                                                    String str2 = ambVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var = ambVar32.n;
                                                if (uw1Var != null) {
                                                    uw1Var.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    i57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    i57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    zw3 zw3Var2 = cmbVar22.h0;
                                                    if (zw3Var2 != null) {
                                                        zw3Var2.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar4 = ambVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            cmb cmbVar3 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar4.f.document;
                                                                    String str = ambVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar4.f.document, ambVar4.l, Boolean.TRUE);
                                                                    cmbVar3.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar4.f.document;
                                                                    String str2 = ambVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var2 = ambVar32.n;
                                                if (uw1Var2 != null) {
                                                    uw1Var2.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    i57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var3 = cmbVar22.h0;
                                                    if (zw3Var3 != null) {
                                                        zw3Var3.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar4 = ambVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            cmb cmbVar3 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar4.f.document;
                                                                    String str = ambVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar4.f.document, ambVar4.l, Boolean.TRUE);
                                                                    cmbVar3.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar4.f.document;
                                                                    String str2 = ambVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var3 = ambVar32.n;
                                                if (uw1Var3 != null) {
                                                    uw1Var3.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final cmb cmbVar3 = this.b;
                                final int i4 = i;
                                final amb ambVar4 = ambVar;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final amb ambVar32 = ambVar4;
                                        int i32 = i4;
                                        final cmb cmbVar22 = cmbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    i57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var = cmbVar22.h0;
                                                    if (zw3Var != null) {
                                                        zw3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var = ambVar32.n;
                                                if (uw1Var != null) {
                                                    uw1Var.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    i57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    i57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    zw3 zw3Var2 = cmbVar22.h0;
                                                    if (zw3Var2 != null) {
                                                        zw3Var2.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var2 = ambVar32.n;
                                                if (uw1Var2 != null) {
                                                    uw1Var2.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    i57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var3 = cmbVar22.h0;
                                                    if (zw3Var3 != null) {
                                                        zw3Var3.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var3 = ambVar32.n;
                                                if (uw1Var3 != null) {
                                                    uw1Var3.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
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
            } else if (ambVar.d != null) {
                TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet = new TLMethod_stickers_createStickerSet();
                tLMethod_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tLMethod_stickers_createStickerSet.title = ambVar.d.toString();
                tLMethod_stickers_createStickerSet.short_name = "";
                tLMethod_stickers_createStickerSet.stickers.add(ambVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_stickers_createStickerSet, new RequestDelegate(this) {
                    public final cmb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final cmb cmbVar = this.b;
                                final int i2 = i;
                                final amb ambVar2 = ambVar;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final amb ambVar32 = ambVar2;
                                        int i32 = i2;
                                        final cmb cmbVar22 = cmbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    i57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var = cmbVar22.h0;
                                                    if (zw3Var != null) {
                                                        zw3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var = ambVar32.n;
                                                if (uw1Var != null) {
                                                    uw1Var.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    i57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    i57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    zw3 zw3Var2 = cmbVar22.h0;
                                                    if (zw3Var2 != null) {
                                                        zw3Var2.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var2 = ambVar32.n;
                                                if (uw1Var2 != null) {
                                                    uw1Var2.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    i57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var3 = cmbVar22.h0;
                                                    if (zw3Var3 != null) {
                                                        zw3Var3.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var3 = ambVar32.n;
                                                if (uw1Var3 != null) {
                                                    uw1Var3.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final cmb cmbVar2 = this.b;
                                final int i3 = i;
                                final amb ambVar3 = ambVar;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final amb ambVar32 = ambVar3;
                                        int i32 = i3;
                                        final cmb cmbVar22 = cmbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    i57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var = cmbVar22.h0;
                                                    if (zw3Var != null) {
                                                        zw3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var = ambVar32.n;
                                                if (uw1Var != null) {
                                                    uw1Var.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    i57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    i57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    zw3 zw3Var2 = cmbVar22.h0;
                                                    if (zw3Var2 != null) {
                                                        zw3Var2.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var2 = ambVar32.n;
                                                if (uw1Var2 != null) {
                                                    uw1Var2.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    i57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var3 = cmbVar22.h0;
                                                    if (zw3Var3 != null) {
                                                        zw3Var3.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var3 = ambVar32.n;
                                                if (uw1Var3 != null) {
                                                    uw1Var3.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final cmb cmbVar3 = this.b;
                                final int i4 = i;
                                final amb ambVar4 = ambVar;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final amb ambVar32 = ambVar4;
                                        int i32 = i4;
                                        final cmb cmbVar22 = cmbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    i57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var = cmbVar22.h0;
                                                    if (zw3Var != null) {
                                                        zw3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var = ambVar32.n;
                                                if (uw1Var != null) {
                                                    uw1Var.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    i57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    i57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    zw3 zw3Var2 = cmbVar22.h0;
                                                    if (zw3Var2 != null) {
                                                        zw3Var2.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var2 = ambVar32.n;
                                                if (uw1Var2 != null) {
                                                    uw1Var2.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    i57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var3 = cmbVar22.h0;
                                                    if (zw3Var3 != null) {
                                                        zw3Var3.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var3 = ambVar32.n;
                                                if (uw1Var3 != null) {
                                                    uw1Var3.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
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
            } else if (ambVar.h) {
                i();
                v28.f(i).m(v28.y3, Boolean.FALSE);
                cn.h3(new gab(ambVar, (byte) 17), 350L);
                uw1 uw1Var = ambVar.n;
                if (uw1Var != null) {
                    uw1Var.a(Boolean.TRUE);
                }
            } else if (ambVar.i != 0) {
                epa.B(i).t0(ambVar.f.document, null, ambVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                zw3 zw3Var = this.h0;
                if (zw3Var != null) {
                    zw3Var.setProgress(1.0f);
                }
                cn.h3(new pr7(this, i, (byte) 25), 450L);
                uw1 uw1Var2 = ambVar.n;
                if (uw1Var2 != null) {
                    uw1Var2.a(Boolean.TRUE);
                    ambVar.n = null;
                }
            } else if (ambVar.j != null) {
                TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet = new TLMethod_stickers_addStickerToSet();
                tLMethod_stickers_addStickerToSet.stickerset = i57.c0(ambVar.j);
                tLMethod_stickers_addStickerToSet.sticker = ambVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_stickers_addStickerToSet, new RequestDelegate(this) {
                    public final cmb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final cmb cmbVar = this.b;
                                final int i2 = i;
                                final amb ambVar2 = ambVar;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final amb ambVar32 = ambVar2;
                                        int i32 = i2;
                                        final cmb cmbVar22 = cmbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    i57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var2 = cmbVar22.h0;
                                                    if (zw3Var2 != null) {
                                                        zw3Var2.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var3 = ambVar32.n;
                                                if (uw1Var3 != null) {
                                                    uw1Var3.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    i57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    i57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    zw3 zw3Var22 = cmbVar22.h0;
                                                    if (zw3Var22 != null) {
                                                        zw3Var22.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var22 = ambVar32.n;
                                                if (uw1Var22 != null) {
                                                    uw1Var22.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    i57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var3 = cmbVar22.h0;
                                                    if (zw3Var3 != null) {
                                                        zw3Var3.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var32 = ambVar32.n;
                                                if (uw1Var32 != null) {
                                                    uw1Var32.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final cmb cmbVar2 = this.b;
                                final int i3 = i;
                                final amb ambVar3 = ambVar;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final amb ambVar32 = ambVar3;
                                        int i32 = i3;
                                        final cmb cmbVar22 = cmbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    i57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var2 = cmbVar22.h0;
                                                    if (zw3Var2 != null) {
                                                        zw3Var2.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var3 = ambVar32.n;
                                                if (uw1Var3 != null) {
                                                    uw1Var3.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    i57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    i57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    zw3 zw3Var22 = cmbVar22.h0;
                                                    if (zw3Var22 != null) {
                                                        zw3Var22.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var22 = ambVar32.n;
                                                if (uw1Var22 != null) {
                                                    uw1Var22.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    i57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var3 = cmbVar22.h0;
                                                    if (zw3Var3 != null) {
                                                        zw3Var3.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var32 = ambVar32.n;
                                                if (uw1Var32 != null) {
                                                    uw1Var32.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final cmb cmbVar3 = this.b;
                                final int i4 = i;
                                final amb ambVar4 = ambVar;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final amb ambVar32 = ambVar4;
                                        int i32 = i4;
                                        final cmb cmbVar22 = cmbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    i57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var2 = cmbVar22.h0;
                                                    if (zw3Var2 != null) {
                                                        zw3Var2.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var3 = ambVar32.n;
                                                if (uw1Var3 != null) {
                                                    uw1Var3.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    i57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    i57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    zw3 zw3Var22 = cmbVar22.h0;
                                                    if (zw3Var22 != null) {
                                                        zw3Var22.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var22 = ambVar32.n;
                                                if (uw1Var22 != null) {
                                                    uw1Var22.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    i57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!i57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        i57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    zw3 zw3Var3 = cmbVar22.h0;
                                                    if (zw3Var3 != null) {
                                                        zw3Var3.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            amb ambVar42 = ambVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            cmb cmbVar32 = cmbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    v28 f = v28.f(yuc.w0);
                                                                    TLRPC.Document document = ambVar42.f.document;
                                                                    String str = ambVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(222, bool, tLObject32, document, str, bool);
                                                                    cmbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    v28.f(yuc.w0).m(222, Boolean.FALSE, tLObject32, ambVar42.f.document, ambVar42.l, Boolean.TRUE);
                                                                    cmbVar32.i();
                                                                    return;
                                                                default:
                                                                    v28 f2 = v28.f(yuc.w0);
                                                                    TLRPC.Document document2 = ambVar42.f.document;
                                                                    String str2 = ambVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(222, bool2, tLObject32, document2, str2, bool2);
                                                                    cmbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    cmbVar22.n(tL_error2);
                                                    cmbVar22.i();
                                                }
                                                uw1 uw1Var32 = ambVar32.n;
                                                if (uw1Var32 != null) {
                                                    uw1Var32.a(Boolean.valueOf(z));
                                                    ambVar32.n = null;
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
                zlb[] zlbVarArr = this.L;
                if (i >= zlbVarArr.length) {
                    break;
                }
                zlb zlbVar = zlbVarArr[i];
                if (zlbVar != null) {
                    zlbVar.h();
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
        amb ambVar = this.d0;
        if (ambVar != null) {
            if (!ambVar.o) {
                ambVar.a();
            }
            this.d0 = null;
        }
        i();
        this.c0 = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        amb ambVar;
        if (i == v28.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            amb ambVar2 = this.d0;
            if (ambVar2 != null && str.equalsIgnoreCase(ambVar2.b)) {
                amb ambVar3 = this.d0;
                ambVar3.g = inputFile;
                TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia = new TLMethod_messages_uploadMedia();
                tLMethod_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tLMethod_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = ambVar3.g;
                if (ambVar3.s != null) {
                    tL_inputMediaUploadedDocument.mime_type = "video/webm";
                } else {
                    tL_inputMediaUploadedDocument.mime_type = "image/webp";
                }
                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                tL_documentAttributeSticker.alt = ambVar3.c;
                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                tLMethod_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
                ConnectionsManager.getInstance(yuc.w0).sendRequest(tLMethod_messages_uploadMedia, new g3b(this, ambVar3, (byte) 8), 2);
            }
        } else if (i == v28.Y1) {
            String str2 = (String) objArr[0];
            amb ambVar4 = this.d0;
            if (ambVar4 != null && str2.equalsIgnoreCase(ambVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    amb ambVar5 = this.d0;
                    ambVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, ambVar5.u);
                    zw3 zw3Var = this.h0;
                    if (zw3Var != null) {
                        zw3Var.setProgress(this.d0.b());
                    }
                }
            }
        } else if (i == v28.X1) {
            String str3 = (String) objArr[0];
            amb ambVar6 = this.d0;
            if (ambVar6 != null && str3.equalsIgnoreCase(ambVar6.b)) {
                i();
            }
        } else if (i == v28.c2) {
            amb ambVar7 = this.d0;
            if (ambVar7 != null && objArr[0] == ambVar7.r) {
                mk4.I(yuc.w0).k0(false, 67108864, this.d0.b, true);
            }
        } else if (i == v28.d2) {
            amb ambVar8 = this.d0;
            if (ambVar8 != null && objArr[0] == ambVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.d0.r.r0.Y = true;
                mk4.I(this.a).p(str4, false, Math.max(1L, longValue3), longValue4, f);
                amb ambVar9 = this.d0;
                ambVar9.t = Math.max(ambVar9.t, floatValue);
                zw3 zw3Var2 = this.h0;
                if (zw3Var2 != null) {
                    zw3Var2.setProgress(this.d0.b());
                }
            }
        } else if (i == v28.e2 && (ambVar = this.d0) != null && objArr[0] == ambVar.r) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cmb.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        zlb zlbVar = this.I;
        if (zlbVar != null) {
            this.O = bitmap;
            if (zlbVar.f != null && this.P) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                zlb zlbVar2 = this.I;
                if (zlbVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    zlb zlbVar3 = this.I;
                    matrix.postRotate(zlbVar3.c, zlbVar3.d().getWidth() / 2.0f, this.I.d().getHeight() / 2.0f);
                    zlb zlbVar4 = this.I;
                    if ((zlbVar4.c / 90) % 2 != 0) {
                        float height = (zlbVar4.e().getHeight() - this.I.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.I.d().getHeight(), bitmap.getHeight() / this.I.d().getWidth());
                    canvas.drawBitmap(this.I.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(zlbVar2.d(), (Rect) null, rect, paint);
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
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(k93.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.T;
    }

    public float getSegmentBorderImageWidth() {
        return this.S;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        zlb zlbVar;
        if (this.P && (zlbVar = this.I) != null) {
            return zlbVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.M;
    }

    public m6c getThanosEffect() {
        if (!m6c.c()) {
            return null;
        }
        if (this.W == null) {
            m6c m6cVar = new m6c(getContext(), new slb(this, (byte) 0));
            this.W = m6cVar;
            addView(m6cVar, eff.c(-1.0f, -1));
        }
        return this.W;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        boolean z3;
        float e;
        io ioVar = this.c;
        ioVar.a = viewGroup;
        boolean z4 = this.m0;
        if (z4 || ioVar.c > 0.0f) {
            if (viewGroup == null) {
                e = 1.0f;
            } else {
                if (z4 && !z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                e = ioVar.e(z3);
            }
            zlb[] zlbVarArr = this.L;
            if (zlbVarArr != null) {
                for (zlb zlbVar : zlbVarArr) {
                    if (zlbVar != null && zlbVar == this.I) {
                        float f = this.J;
                        if (f > 0.0f) {
                            zlbVar.c(f, e, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        zw3 zw3Var = this.h0;
        if (zw3Var != null) {
            zw3Var.a();
            this.h0 = null;
        }
    }

    public final zlb j(float f, float f2) {
        int width;
        int height;
        if (this.M != null) {
            int i = 0;
            while (true) {
                zlb[] zlbVarArr = this.L;
                if (i < zlbVarArr.length) {
                    zlb zlbVar = zlbVarArr[i];
                    if (zlbVar != null) {
                        int i2 = (zlbVar.c / 90) % 2;
                        Bitmap bitmap = this.M;
                        if (i2 != 0) {
                            width = bitmap.getHeight();
                            height = this.M.getWidth();
                        } else {
                            width = bitmap.getWidth();
                            height = this.M.getHeight();
                        }
                        RectF rectF = cn.P;
                        RectF rectF2 = this.L[i].i;
                        float f3 = width;
                        float f4 = this.j0;
                        float f5 = height;
                        float f6 = this.k0;
                        rectF.set((rectF2.left / f3) * f4, (rectF2.top / f5) * f6, (rectF2.right / f3) * f4, (rectF2.bottom / f5) * f6);
                        this.i0.mapRect(rectF);
                        if (rectF.contains(f, f2)) {
                            return zlbVar;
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
        zlb[] zlbVarArr = this.L;
        if (zlbVarArr != null) {
            for (zlb zlbVar : zlbVarArr) {
                if (zlbVar != null && (bitmap = zlbVar.e) != null) {
                    bitmap.recycle();
                    zlbVar.e = null;
                    Bitmap bitmap2 = zlbVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        zlbVar.g = null;
                    }
                    d(zlbVar, this.a0, this.b0);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, bq8 bq8Var) {
        int i4;
        int i5;
        yv7 yv7Var;
        if (i2 <= 0) {
            i4 = cn.q.x;
        } else {
            i4 = i2;
        }
        if (i3 <= 0) {
            i5 = cn.q.y;
        } else {
            i5 = i3;
        }
        this.a0 = i4;
        this.b0 = i5;
        if (!this.H && !this.y && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            this.M = bitmap;
            this.N = i;
            this.g0 = null;
            j91 j91Var = new j91(this, i, bq8Var, (byte) 6);
            this.y = true;
            c30 c30Var = new c30();
            c30Var.b = true;
            c30Var.c = true;
            tee a = vmf.a(new gxb(c30Var));
            if (ba4.l(getContext()).i()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.M;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, d7c.zm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                j91Var.a(arrayList);
                return;
            }
            t26 a2 = t26.a(i, bitmap);
            a.d(a2).addOnSuccessListener(new cka(j91Var, (byte) 18)).addOnFailureListener(new zh(this, bitmap, i, bq8Var, j91Var));
            if (this.g0 == null) {
                vy5 vy5Var = vy5.b;
                rjf.i(vy5Var, "options cannot be null");
                synchronized (yv7.class) {
                    yv7Var = (yv7) rt7.c().a(yv7.class);
                }
                od9 od9Var = (od9) yv7Var.a.get(vy5.class);
                rjf.h(od9Var);
                see seeVar = (see) od9Var.get();
                seeVar.getClass();
                evf evfVar = seeVar.c;
                ?? obj2 = new Object();
                obj2.c = yjf.TYPE_THIN;
                u9e.a(1, new gg1(evfVar, new tz((fr) obj2, 1), jkf.ON_DEVICE_IMAGE_LABEL_CREATE, evfVar.b(), (byte) 4));
                new uy5((aw6) seeVar.a.c(vy5Var), (Executor) seeVar.b.a.get(), new ng4("vision.ica", 1L)).d(a2).addOnSuccessListener(new cka(this, (byte) 19)).addOnFailureListener(new wfa((byte) 23));
            }
            ArrayList arrayList2 = i57.e0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                s24.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
            }
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error != null && !"PACK_TITLE_INVALID".equals(tL_error.text)) {
            new b61((FrameLayout) getParent(), this.e0).t(tL_error.text, null).j();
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
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.p0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.o0.addPath(this.p0, this.n0);
        this.o0.computeBounds(this.q0, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.a).b(this, v28.W1);
        v28.f(this.a).b(this, v28.Y1);
        v28.f(this.a).b(this, v28.X1);
        v28.f(this.a).b(this, v28.e2);
        v28.f(this.a).b(this, v28.c2);
        v28.f(this.a).b(this, v28.d2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            v28.f(i).n(this, v28.W1);
            v28.f(this.a).n(this, v28.Y1);
            v28.f(this.a).n(this, v28.X1);
            v28.f(this.a).n(this, v28.e2);
            v28.f(this.a).n(this, v28.c2);
            v28.f(this.a).n(this, v28.d2);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = cn.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = cn.P;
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
        rectF.inset(cn.M(-1.0f), cn.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.Q.setTranslationY(-((getMeasuredWidth() / 2.0f) + cn.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.t0;
            arrayList.clear();
            if (this.m0) {
                Rect rect = this.u0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, cn.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final bzc bzcVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final uw1 uw1Var, final c cVar) {
        cn.h3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                amb ambVar;
                cmb cmbVar = cmb.this;
                uw1 uw1Var2 = uw1Var;
                if (uw1Var2 != null && (ambVar = cmbVar.d0) != null && ambVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    amb ambVar2 = cmbVar.d0;
                    if (ambVar2 != null) {
                        ambVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    cmbVar.d0 = obj;
                }
                amb ambVar3 = cmbVar.d0;
                ambVar3.c = str2;
                String str4 = str;
                ambVar3.b = str4;
                ambVar3.a = str4;
                ambVar3.d = charSequence;
                ambVar3.h = z;
                ambVar3.i = j;
                ambVar3.j = stickerSet;
                ambVar3.k = document;
                bzc bzcVar2 = bzcVar;
                ambVar3.s = bzcVar2;
                ambVar3.l = str3;
                ambVar3.n = uw1Var2;
                ambVar3.m = cVar;
                ArrayList arrayList = ambVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    ambVar3.p.add(new File(ambVar3.b));
                }
                if (!TextUtils.isEmpty(ambVar3.a) && !TextUtils.equals(ambVar3.a, ambVar3.b)) {
                    arrayList.add(new File(ambVar3.a));
                }
                if (!TextUtils.isEmpty(ambVar3.l)) {
                    arrayList.add(new File(ambVar3.l));
                }
                if (!z2) {
                    cmbVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        amb ambVar4 = cmbVar.d0;
                        ambVar4.e = i57.d0(document3, ambVar4.c);
                        cmbVar.d0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = cmbVar.d0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        cmbVar.b();
                    } else if (bzcVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        amb ambVar5 = cmbVar.d0;
                        String absolutePath = crb.w(yuc.w0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        ambVar5.b = absolutePath;
                        cmbVar.d0.r = new qh7(yuc.w0, tL_message, null, false, false);
                        cmbVar.d0.r.r0 = bzcVar2;
                        MediaController.x().e0(cmbVar.d0.r, false, false, false);
                    } else {
                        mk4.I(cmbVar.a).k0(false, 67108864, str4, true);
                    }
                }
                if (uw1Var2 == null) {
                    zw3 zw3Var = cmbVar.h0;
                    if (zw3Var == null) {
                        zw3Var = new zw3(cmbVar.getContext(), uo6.M0(2131746485, null));
                        cmbVar.h0 = zw3Var;
                    }
                    zw3Var.setOnCancelListener(new slb(cmbVar, (byte) 1));
                    if (cmbVar.h0.getParent() == null) {
                        cmbVar.addView(cmbVar.h0, eff.e(-1, -1, 17));
                    }
                    zw3 zw3Var2 = cmbVar.h0;
                    zw3Var2.I = true;
                    zw3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = v28.d2;
            int i4 = v28.c2;
            int i5 = v28.e2;
            int i6 = v28.X1;
            int i7 = v28.Y1;
            int i8 = v28.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                v28.f(this.a).n(this, i8);
                v28.f(this.a).n(this, i7);
                v28.f(this.a).n(this, i6);
                v28.f(this.a).n(this, i5);
                v28.f(this.a).n(this, i4);
                v28.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                v28.f(this.a).b(this, i8);
                v28.f(this.a).b(this, i7);
                v28.f(this.a).b(this, i6);
                v28.f(this.a).b(this, i5);
                v28.f(this.a).b(this, i4);
                v28.f(this.a).b(this, i3);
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
                f2 = cn.M(-18.0f);
            }
            alpha.translationX(f2).setInterpolator(k93.h).setDuration(320L).start();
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, cn.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(llb llbVar) {
        this.f0 = llbVar;
    }
}
