package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Surface;
import android.widget.TextView;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public class sq implements ka4 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sq(byte b) {
        switch (b) {
            case 1:
                Paint paint = new Paint(1);
                this.a = paint;
                this.d = new RectF();
                this.f = new Matrix();
                Bitmap createBitmap = Bitmap.createBitmap(30, 40, Bitmap.Config.ARGB_8888);
                this.c = createBitmap;
                this.b = new Canvas(createBitmap);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
                u();
                return;
            case 2:
                this.a = new RectF();
                this.b = new RectF();
                this.c = new RectF();
                this.d = new RectF();
                return;
            case 6:
                this.a = new bn3((byte) 7);
                this.c = new IdentityHashMap();
                this.d = new ArrayList();
                this.e = new ArrayList();
                return;
            case 10:
                this.a = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.f = new ArrayList();
                return;
            default:
                this.a = new int[]{2131230859, 2131230857, 2131230783};
                this.b = new int[]{2131230807, 2131230842, 2131230814, 2131230809, 2131230810, 2131230813, 2131230812};
                this.c = new int[]{2131230856, 2131230858, 2131230800, 2131230852, 2131230853, 2131230854, 2131230855};
                this.d = new int[]{2131230832, 2131230798, 2131230831};
                this.e = new int[]{2131230850, 2131230860};
                this.f = new int[]{2131230786, 2131230792, 2131230787, 2131230793};
                return;
        }
    }

    public static boolean b(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList e(Context context, int i) {
        int c = xxe.c(context, 2130968728);
        return new ColorStateList(new int[][]{xxe.b, xxe.d, xxe.c, xxe.f}, new int[]{xxe.b(context, 2130968726), en2.l(c, i), en2.l(c, i), i});
    }

    public static k37 h(e84 e84Var, vr5 vr5Var, k37 k37Var, wye wyeVar) {
        Object l;
        int i;
        zye y0 = e84Var.y0();
        int A = e84Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!e84Var.m() && !y0.p()) {
            i = y0.f(A, wyeVar, false).b(pjf.X(e84Var.k()) - wyeVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < vr5Var.size(); i3++) {
            k37 k37Var2 = (k37) vr5Var.get(i3);
            if (l(k37Var2, l, e84Var.m(), e84Var.k0(), e84Var.L(), i2)) {
                return k37Var2;
            }
        }
        if (!vr5Var.isEmpty() || k37Var == null || !l(k37Var, l, e84Var.m(), e84Var.k0(), e84Var.L(), i2)) {
            return null;
        }
        return k37Var;
    }

    public static LayerDrawable j(ci9 ci9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = ci9Var.g(context, 2131230846);
        Drawable g2 = ci9Var.g(context, 2131230847);
        if ((g instanceof BitmapDrawable) && g.getIntrinsicWidth() == dimensionPixelSize && g.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) g;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            g.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            g.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((g2 instanceof BitmapDrawable) && g2.getIntrinsicWidth() == dimensionPixelSize && g2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) g2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            g2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            g2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, 16908288);
        layerDrawable.setId(1, 16908303);
        layerDrawable.setId(2, 16908301);
        return layerDrawable;
    }

    public static boolean l(k37 k37Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = k37Var.a;
        int i4 = k37Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || k37Var.c != i2) {
            if (z || i4 != -1 || k37Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void p(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = dt3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = tq.b;
        }
        PorterDuff.Mode mode2 = tq.b;
        synchronized (tq.class) {
            h = ci9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        ((TextView) this.b).setAlpha(pm.V1(0.5f, 1.0f, ((zn0) this.e).e));
        ((xu1) this.f).c(this);
    }

    public final void a(yq yqVar, k37 k37Var, zye zyeVar) {
        if (k37Var != null) {
            if (zyeVar.b(k37Var.a) != -1) {
                yqVar.y(k37Var, zyeVar);
                return;
            }
            zye zyeVar2 = (zye) ((be9) this.c).get(k37Var);
            if (zyeVar2 != null) {
                yqVar.y(k37Var, zyeVar2);
            }
        }
    }

    public final void c(nt1 nt1Var, int i, int i2, long j) {
        e0d e0dVar;
        e0d e0dVar2;
        mfc mfcVar;
        final sq sqVar = this;
        ArrayList arrayList = (ArrayList) sqVar.f;
        ArrayList arrayList2 = (ArrayList) sqVar.d;
        ArrayList arrayList3 = (ArrayList) sqVar.c;
        ArrayList arrayList4 = (ArrayList) sqVar.b;
        ArrayList G = nt1Var.G();
        wu1 wu1Var = (wu1) sqVar.a;
        if (!wu1Var.f8() && i >= 0 && i2 >= 0) {
            int i3 = nt1Var.N;
            int i4 = (i2 - i3) - 10;
            int i5 = (i - i3) + 10;
            int i6 = 0;
            if (i4 < 0) {
                i4 = 0;
            }
            if (i5 > G.size()) {
                i5 = G.size();
            }
            arrayList4.clear();
            arrayList3.clear();
            arrayList2.clear();
            while (i4 < i5) {
                z77 z77Var = (z77) G.get(i4);
                if (wu1Var.q4 != z77Var && z77Var.j1() > 0 && ((z77Var.k.action == null || z77Var.z()) && j - z77Var.E > 15000)) {
                    z77Var.E = j;
                    arrayList4.add(z77Var);
                }
                if (wu1Var.q4 != z77Var && z77Var.j1() > 0 && ((z77Var.B2() || ((mfcVar = z77Var.k.media) != null && (mfcVar instanceof egc) && !mfcVar.extended_media.isEmpty() && (z77Var.k.media.extended_media.get(i6) instanceof ifc))) && j - z77Var.F > 30000)) {
                    z77Var.F = j;
                    arrayList3.add(z77Var);
                }
                int i7 = z77Var.D;
                if (i7 == 23 || i7 == 24 || z77Var.k.replyStory != null) {
                    if (i7 != 23 && i7 != 24) {
                        e0dVar2 = z77Var.k.replyStory;
                    } else {
                        e0dVar2 = z77Var.k.media.storyItem;
                    }
                    if (e0dVar2 != null && !(e0dVar2 instanceof g0d) && j - e0dVar2.lastUpdateTime > 300000) {
                        e0dVar2.lastUpdateTime = j;
                        arrayList2.add(z77Var);
                    }
                }
                i4++;
                i6 = 0;
            }
            long a = wu1Var.a();
            ArrayList arrayList5 = (ArrayList) sqVar.e;
            if (!arrayList4.isEmpty()) {
                ?? tLMethod = new TLMethod();
                tLMethod.id = new ArrayList<>();
                tLMethod.peer = wu1Var.getMessagesController().n1(a);
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    tLMethod.id.add(Integer.valueOf(((z77) arrayList4.get(i8)).j1()));
                }
                arrayList5.add(Integer.valueOf(wu1Var.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate(sqVar) {
                    public final sq b;

                    {
                        this.b = sqVar;
                    }

                    @Override
                    public final void run(TLObject tLObject, jxb jxbVar) {
                        byte b = r2;
                        sq sqVar2 = this.b;
                        switch (b) {
                            case 0:
                                if (jxbVar == null) {
                                    ((wu1) sqVar2.a).getMessagesController().d4((g8d) tLObject, false);
                                    return;
                                }
                                return;
                            default:
                                if (jxbVar == null) {
                                    g8d g8dVar = (g8d) tLObject;
                                    for (int i9 = 0; i9 < g8dVar.updates.size(); i9++) {
                                        if (g8dVar.updates.get(i9) instanceof y4d) {
                                            ((y4d) g8dVar.updates.get(i9)).updateUnreadState = false;
                                        }
                                    }
                                    ((wu1) sqVar2.a).getMessagesController().d4(g8dVar, false);
                                    return;
                                }
                                return;
                        }
                    }
                })));
                if (arrayList5.size() > 5) {
                    wu1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), true);
                }
            }
            long a2 = wu1Var.a();
            if (!arrayList3.isEmpty()) {
                iae iaeVar = new iae();
                iaeVar.peer = wu1Var.getMessagesController().n1(a2);
                for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                    iaeVar.id.add(Integer.valueOf(((z77) arrayList3.get(i9)).j1()));
                }
                arrayList.add(Integer.valueOf(wu1Var.getConnectionsManager().sendRequest(iaeVar, new RequestDelegate(sqVar) {
                    public final sq b;

                    {
                        this.b = sqVar;
                    }

                    @Override
                    public final void run(TLObject tLObject, jxb jxbVar) {
                        byte b = r2;
                        sq sqVar2 = this.b;
                        switch (b) {
                            case 0:
                                if (jxbVar == null) {
                                    ((wu1) sqVar2.a).getMessagesController().d4((g8d) tLObject, false);
                                    return;
                                }
                                return;
                            default:
                                if (jxbVar == null) {
                                    g8d g8dVar = (g8d) tLObject;
                                    for (int i92 = 0; i92 < g8dVar.updates.size(); i92++) {
                                        if (g8dVar.updates.get(i92) instanceof y4d) {
                                            ((y4d) g8dVar.updates.get(i92)).updateUnreadState = false;
                                        }
                                    }
                                    ((wu1) sqVar2.a).getMessagesController().d4(g8dVar, false);
                                    return;
                                }
                                return;
                        }
                    }
                })));
                if (arrayList.size() > 10) {
                    wu1Var.getConnectionsManager().cancelRequest(((Integer) arrayList.remove(0)).intValue(), false);
                }
            }
            if (!arrayList2.isEmpty()) {
                int i10 = 0;
                while (i10 < arrayList2.size()) {
                    lme lmeVar = new lme();
                    z77 z77Var2 = (z77) arrayList2.get(i10);
                    new e0d();
                    int i11 = z77Var2.D;
                    if (i11 != 23 && i11 != 24) {
                        fac facVar = z77Var2.k;
                        ihc ihcVar = facVar.reply_to;
                        if (ihcVar != null) {
                            e0dVar = facVar.replyStory;
                            e0dVar.dialogId = nth.n(ihcVar.peer);
                        } else {
                            i10++;
                            sqVar = this;
                        }
                    } else {
                        mfc mfcVar2 = z77Var2.k.media;
                        e0d e0dVar3 = mfcVar2.storyItem;
                        e0dVar3.dialogId = mfcVar2.user_id;
                        e0dVar = e0dVar3;
                    }
                    long j2 = e0dVar.dialogId;
                    lmeVar.peer = wu1Var.getMessagesController().n1(j2);
                    lmeVar.id.add(Integer.valueOf(e0dVar.id));
                    arrayList.add(Integer.valueOf(wu1Var.getConnectionsManager().sendRequest(lmeVar, new ai(sqVar, e0dVar.id, z77Var2, j2, (byte) 2))));
                    i10++;
                    sqVar = this;
                }
                if (arrayList.size() > 10) {
                    wu1Var.getConnectionsManager().cancelRequest(((Integer) arrayList.remove(0)).intValue(), false);
                }
            }
        }
    }

    public final void d() {
        ((LocationManager) this.b).removeUpdates((gh6) this.c);
        ((LocationManager) this.b).removeUpdates((gh6) this.d);
        this.f = null;
        this.e = null;
    }

    public final void f(Canvas canvas, float f) {
        int i;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        byte b;
        float f8;
        Paint paint = (Paint) this.b;
        Paint paint2 = (Paint) this.c;
        Paint paint3 = (Paint) this.a;
        vxe vxeVar = (vxe) this.f;
        ImageReceiver imageReceiver = vxeVar.T;
        float f9 = vxeVar.e;
        c77 c77Var = vxeVar.W;
        c77 c77Var2 = vxeVar.V;
        float f10 = vxeVar.d;
        float f11 = vxeVar.c;
        byte b2 = vxeVar.O;
        RectF rectF = vxeVar.w;
        if (!vxeVar.d0 && vxeVar.H == null) {
            f2 = f9;
            f3 = f10;
        } else {
            ve2 ve2Var = vxeVar.K;
            d14 d14Var = (d14) ve2Var.a.f.get(ve2Var.c);
            if (vxeVar.K.a.m()) {
                i = ave.u0(ave.xi, vxeVar.y);
            } else {
                i = d14Var.j;
            }
            paint3.setColor(i);
            paint3.setAlpha((int) (vxeVar.Q * f * 255.0f));
            f2 = f9;
            f3 = f10;
            float A = of4.A(1.0f, vxeVar.Q, pm.M(4.0f), paint3.getStrokeWidth() * 0.5f);
            rectF.set(A, A, vxeVar.getWidth() - A, vxeVar.getHeight() - A);
            float f12 = vxeVar.a;
            canvas.drawRoundRect(rectF, f12, f12, paint3);
        }
        int i2 = (int) (f * 255.0f);
        paint.setAlpha(i2);
        paint2.setAlpha(i2);
        rectF.set(f11, f11, vxeVar.getWidth() - f11, vxeVar.getHeight() - f11);
        e14 e14Var = vxeVar.K.a;
        if (e14Var != null) {
            if (e14Var.m()) {
                vxeVar.K.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    vxeVar.K.getClass();
                    return;
                }
                float M = pm.M(8.0f) + f11;
                if (b2 == 3) {
                    f4 = 5.0f;
                } else {
                    f4 = 22.0f;
                }
                float M2 = pm.M(f4) + f11;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * vxeVar.getMeasuredHeight();
                    f5 = 5.0f;
                    rectF.set(vxeVar.getMeasuredWidth() - (vxeVar.getMeasuredWidth() * 0.65f), M, vxeVar.getMeasuredWidth() - (vxeVar.getMeasuredWidth() * 0.1f), vxeVar.getMeasuredHeight() * 0.32f);
                } else {
                    f5 = 5.0f;
                    if (b2 == 3) {
                        f6 = 1.2f;
                    } else {
                        f6 = 1.0f;
                    }
                    rectF.set(M2, M, (f6 * f2) + M2, M + f3);
                }
                if (b2 == 3) {
                    paint = paint2;
                }
                if (b2 != 0 && b2 != 3) {
                    f7 = 2.0f;
                    c77Var2.setBounds((int) rectF.left, ((int) rectF.top) - pm.M(2.0f), pm.M(4.0f) + ((int) rectF.right), pm.M(2.0f) + ((int) rectF.bottom));
                    c77Var2.Q = (int) (rectF.height() * 0.5f);
                    c77Var2.c(canvas, paint);
                } else {
                    f7 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, paint);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(vxeVar.getMeasuredWidth() * 0.1f, vxeVar.getMeasuredHeight() * 0.35f, vxeVar.getMeasuredWidth() * 0.65f, vxeVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f11 + pm.M(f5);
                    float M4 = f3 + pm.M(4.0f) + M;
                    b = 3;
                    if (b2 == 3) {
                        f8 = 0.8f;
                    } else {
                        f8 = 1.0f;
                    }
                    rectF.set(M3, M4, (f2 * f8) + M3, M4 + f3);
                }
                if (b2 != 0 && b2 != b) {
                    c77Var.setBounds(((int) rectF.left) - pm.M(4.0f), ((int) rectF.top) - pm.M(f7), (int) rectF.right, pm.M(f7) + ((int) rectF.bottom));
                    c77Var.Q = (int) (rectF.height() * 0.5f);
                    c77Var.c(canvas, paint2);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, paint2);
                if (vxeVar.b0 != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f7) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f7);
                    rectF.set(height - pm.M(8.0f), centerY - pm.M(8.0f), height + pm.M(8.0f), pm.M(8.0f) + centerY);
                    imageReceiver.i0(rectF);
                    imageReceiver.g(canvas);
                    Drawable drawable = (Drawable) this.e;
                    if (drawable == null) {
                        drawable = vxeVar.getContext().getDrawable(2131231982).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - pm.M(8.0f), i4 - pm.M(8.0f), pm.M(8.0f) + i3, pm.M(8.0f) + i4);
                    ((Drawable) this.e).draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (vxeVar.a0 == null) {
            float f13 = vxeVar.b;
            canvas.drawRoundRect(rectF, f13, f13, vxeVar.s);
            canvas.save();
            StaticLayout b3 = vxe.b(vxeVar);
            canvas.translate((vxeVar.getWidth() - b3.getWidth()) * 0.5f, pm.M(18.0f));
            b3.draw(canvas);
            canvas.restore();
        }
    }

    public final void g(Canvas canvas, float f) {
        e14 e14Var;
        int[] iArr;
        int i;
        vxe vxeVar = (vxe) this.f;
        float f2 = vxeVar.b;
        Paint paint = vxeVar.r;
        if (((Drawable) this.d) != null) {
            canvas.save();
            canvas.clipPath(vxe.a(vxeVar));
            Drawable drawable = (Drawable) this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = ((Drawable) this.d).getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > vxeVar.getWidth() / vxeVar.getHeight()) {
                    int width = (int) ((vxeVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - vxeVar.getWidth()) / 2;
                    ((Drawable) this.d).setBounds(width2, 0, width + width2, vxeVar.getHeight());
                } else {
                    int height = (int) ((vxeVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (vxeVar.getHeight() - height) / 2;
                    ((Drawable) this.d).setBounds(0, height2, vxeVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, vxeVar.getWidth(), vxeVar.getHeight());
            }
            ((Drawable) this.d).setAlpha((int) (255.0f * f));
            ((Drawable) this.d).draw(canvas);
            Drawable drawable2 = (Drawable) this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof vk7) && (i = (iArr = ((vk7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = vxeVar.c;
                RectF rectF = pm.P;
                rectF.set(f3, f3, vxeVar.getWidth() - f3, vxeVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        ve2 ve2Var = vxeVar.K;
        if (ve2Var != null && (e14Var = ve2Var.a) != null && e14Var.m() && vxeVar.R != null) {
            return;
        }
        canvas.drawRoundRect(vxeVar.w, f2, f2, vxeVar.s);
    }

    public final ur6 i(ur6 ur6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (ur6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ur6 ur6Var2 = (ur6) arrayList.get(i);
                if (ur6Var2 == ur6Var || (ur6Var2.a == ur6Var.a && ur6Var2.b == ur6Var.b)) {
                    return ur6Var2;
                }
            }
            return null;
        }
        return null;
    }

    public final ColorStateList k(Context context, int i) {
        if (i == 2131230803) {
            return re.g(context, 2131099669);
        }
        if (i == 2131230849) {
            return re.g(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = xxe.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = xxe.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = xxe.e;
                iArr2[1] = xxe.c(context, 2130968727);
                iArr[2] = xxe.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = xxe.b;
                iArr2[0] = xxe.b(context, 2130968734);
                iArr[1] = xxe.e;
                iArr2[1] = xxe.c(context, 2130968727);
                iArr[2] = xxe.f;
                iArr2[2] = xxe.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return e(context, xxe.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return e(context, 0);
            }
            if (i == 2131230790) {
                return e(context, xxe.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return xxe.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return re.g(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return re.g(context, 2131099667);
                }
                if (i == 2131230841) {
                    return re.g(context, 2131099670);
                }
                return null;
            }
            return re.g(context, 2131099671);
        }
    }

    public final void m(float f, float f2, float f3, float f4) {
        RectF rectF = pm.P;
        rectF.set(f, f2, f3, f4);
        RectF rectF2 = (RectF) this.d;
        if (rectF2.top == rectF.top && rectF2.bottom == rectF.bottom && rectF2.left == rectF.left && rectF2.right == rectF.right) {
            return;
        }
        rectF2.set(rectF);
        u();
    }

    public final void n(String str, Bundle bundle, boolean z) {
        String str2;
        String str3;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        rk4 rk4Var = (rk4) this.a;
        rk4Var.a();
        bundle.putString("gmp_app_id", rk4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((hj7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((hj7) this.b).a());
        hj7 hj7Var = (hj7) this.b;
        synchronized (hj7Var) {
            if (((String) hj7Var.e) == null) {
                hj7Var.f();
            }
            str2 = (String) hj7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        rk4 rk4Var2 = (rk4) this.a;
        rk4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(rk4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            rk4 rk4Var3 = (rk4) this.a;
            rk4Var3.a();
            bundle.putString("Goog-Api-Key", rk4Var3.c.a);
        }
        try {
            String str4 = ((wb0) Tasks.await(((zk4) ((al4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((zk4) ((al4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        dj5 dj5Var = (dj5) ((x19) this.e).get();
        re3 re3Var = (re3) ((x19) this.d).get();
        if (dj5Var != null && re3Var != null) {
            int a = ((jc3) dj5Var).a();
            int i = 1;
            if (a != 1) {
                if (a != 1) {
                    if (a != 2) {
                        i = 3;
                        if (a != 3) {
                            if (a != 4) {
                                throw null;
                            }
                        } else {
                            i = 2;
                        }
                    }
                } else {
                    i = 0;
                }
                bundle.putString("Firebase-Client-Log-Type", Integer.toString(i));
                bundle.putString("Firebase-Client", re3Var.a());
            }
        }
    }

    public final void o(float f, float f2, float f3, float f4) {
        Matrix matrix = (Matrix) this.f;
        matrix.reset();
        Bitmap bitmap = (Bitmap) this.c;
        matrix.postRotate(f4, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        matrix.postScale(f3, f3);
        matrix.postTranslate(f, f2);
        ((BitmapShader) this.e).setLocalMatrix(matrix);
    }

    public final void q() {
        LocationManager locationManager = (LocationManager) this.b;
        if (locationManager == null) {
            locationManager = (LocationManager) a.b.getSystemService("location");
            this.b = locationManager;
        }
        try {
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (gh6) this.c);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (gh6) this.d);
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            qe4.g(e3, true);
        }
        d5a d5aVar = (d5a) this.e;
        if (d5aVar != null) {
            pm.r(d5aVar);
        }
        d5a d5aVar2 = new d5a(this, (byte) 10);
        this.e = d5aVar2;
        pm.i3(d5aVar2, 5000L);
    }

    public void r() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        d5a d5aVar = (d5a) this.e;
        if (d5aVar != null) {
            pm.r(d5aVar);
        }
        d();
    }

    public final void s(boolean z) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.b;
        ArrayList arrayList3 = (ArrayList) this.a;
        for (int i = 0; i < arrayList3.size(); i++) {
            ((ValueAnimator) arrayList3.get(i)).cancel();
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) ((ArrayList) this.d).get(i)).floatValue(), 0.0f);
                ofFloat.addUpdateListener(new k7b(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new k7b(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new k7b(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean t(yw4 yw4Var, qw4 qw4Var) {
        ur6 ur6Var;
        if (yw4Var != null && yw4Var != ((yw4) this.b)) {
            this.b = yw4Var;
            ((bn3) this.a).E(yw4Var, qw4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = w(yw4Var.h, identityHashMap);
            this.e = w(yw4Var.i, identityHashMap);
            this.c = identityHashMap;
            wv4 wv4Var = yw4Var.e;
            if (wv4Var != null) {
                ur6Var = (ur6) identityHashMap.get(wv4Var);
            } else {
                ur6Var = null;
            }
            this.f = ur6Var;
            wv4 wv4Var2 = yw4Var.f;
            if (wv4Var2 != null) {
                ur6 ur6Var2 = (ur6) identityHashMap.get(wv4Var2);
            }
            wv4 wv4Var3 = yw4Var.g;
            if (wv4Var3 != null) {
                ur6 ur6Var3 = (ur6) identityHashMap.get(wv4Var3);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void u() {
        Bitmap bitmap = (Bitmap) this.c;
        RectF rectF = (RectF) this.d;
        Matrix matrix = (Matrix) this.f;
        BitmapShader bitmapShader = (BitmapShader) this.e;
        if (bitmapShader == null) {
            return;
        }
        float width = rectF.width() / bitmap.getWidth();
        float height = rectF.height() / bitmap.getHeight();
        matrix.reset();
        matrix.postTranslate(rectF.left, rectF.top);
        matrix.preScale(width, height);
        bitmapShader.setLocalMatrix(matrix);
    }

    public final void v(zye zyeVar) {
        vr5 vr5Var;
        yq yqVar = new yq(4, (byte) 6);
        if (((vr5) this.b).isEmpty()) {
            a(yqVar, (k37) this.e, zyeVar);
            if (!Objects.equals((k37) this.f, (k37) this.e)) {
                a(yqVar, (k37) this.f, zyeVar);
            }
            if (!Objects.equals((k37) this.d, (k37) this.e) && !Objects.equals((k37) this.d, (k37) this.f)) {
                a(yqVar, (k37) this.d, zyeVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((vr5) this.b).size();
                vr5Var = (vr5) this.b;
                if (i >= size) {
                    break;
                }
                a(yqVar, (k37) vr5Var.get(i), zyeVar);
                i++;
            }
            if (!vr5Var.contains((k37) this.d)) {
                a(yqVar, (k37) this.d, zyeVar);
            }
        }
        this.c = yqVar.e(true);
    }

    public final ArrayList w(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            wv4 wv4Var = (wv4) list.get(i);
            ur6 ur6Var = (ur6) ((IdentityHashMap) this.c).get(wv4Var);
            if (ur6Var == null) {
                ur6Var = new ur6(wv4Var, (bn3) this.a);
            }
            identityHashMap.put(wv4Var, ur6Var);
            arrayList.add(ur6Var);
        }
        return arrayList;
    }

    @Override
    public final void G0(float f, int i) {
    }

    public sq(int i, int i2) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.d = new RectF();
        this.f = new Matrix();
        Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, i), Math.max(1, i2), Bitmap.Config.ARGB_8888);
        this.c = createBitmap;
        this.b = new Canvas(createBitmap);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
        this.e = bitmapShader;
        paint.setShader(bitmapShader);
        u();
    }

    public sq(sq6 sq6Var, MediaFormat mediaFormat, qq4 qq4Var, Surface surface, MediaCrypto mediaCrypto, hm6 hm6Var) {
        this.a = sq6Var;
        this.b = mediaFormat;
        this.c = qq4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = hm6Var;
    }

    public sq(xu1 xu1Var) {
        this.f = xu1Var;
        t43 t43Var = t43.h;
        this.d = new zn0(0, this, t43Var, 320L, true);
        this.e = new zn0(1, this, t43Var, 320L, true);
    }

    public sq(vxe vxeVar) {
        this.f = vxeVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
    }

    public sq(dba dbaVar) {
        this.c = new gh6(this, (byte) 1);
        this.d = new gh6(this, (byte) 1);
        this.a = dbaVar;
    }
}
