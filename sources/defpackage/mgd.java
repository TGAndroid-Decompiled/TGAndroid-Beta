package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextUtils;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import j$.util.Comparator$CC;
import j$.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_setCardStickers;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class mgd extends View {
    public static final int M1 = 0;
    public float A0;
    public ws5 A1;
    public float B0;
    public ws5 B1;
    public float C0;
    public final pe C1;
    public float D0;
    public final gc D1;
    public float E0;
    public final cgd E1;
    public float F0;
    public final cgd F1;
    public float G0;
    public long G1;
    public final Paint H;
    public float H0;
    public boolean H1;
    public final RectF I;
    public float I0;
    public final hgd I1;
    public final Paint J;
    public float J0;
    public final RectF J1;
    public final Paint K;
    public float K0;
    public final Paint K1;
    public final RectF L;
    public float L0;
    public final Rect L1;
    private final Path M;
    public float M0;
    public final float[] N;
    public float N0;
    public final int[] O;
    public byte O0;
    public final ggd P;
    public boolean P0;
    public final fgd Q;
    public long Q0;
    public final kgd R;
    public long R0;
    public final kgd S;
    public VelocityTracker S0;
    public final kgd T;
    public String T0;
    public final kgd U;
    public String U0;
    public final kgd V;
    public long V0;
    public final ArrayList W;
    public lgd W0;
    public lgd X0;
    public float Y0;
    public float Z0;
    public final e a;
    private final Path a0;
    public float a1;
    public final boolean b;
    public final Paint b0;
    public boolean b1;
    public final ved c;
    public final LinearGradient c0;
    public float c1;
    public final s8b d;
    public final Matrix d0;
    public float d1;
    public final SharedPreferences e;
    public float e0;
    public boolean e1;
    public final LinkedHashMap f;
    public float f0;
    public TL_wallet.card f1;
    public final kgd g0;
    public String g1;
    public final ArrayList h;
    public final Paint h0;
    public boolean h1;
    public final vj9 i0;
    public boolean i1;
    public boolean j0;
    public int j1;
    public lgd k0;
    public final cgd k1;
    public lgd l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public final ArrayList n;
    public final Paint n0;
    public boolean n1;
    public final Paint o0;
    public lgd o1;
    public final Paint p0;
    public agd p1;
    public boolean q0;
    public float[] q1;
    public final Matrix r;
    public boolean r0;
    public float r1;
    public final Matrix s;
    public boolean s0;
    public final float[] s1;
    public boolean t0;
    public final kgd t1;
    public boolean u0;
    public final kgd u1;
    public boolean v0;
    public final Paint v1;
    public final Matrix w;
    public boolean w0;
    public final Paint w1;
    public final Matrix x;
    public boolean x0;
    public final Matrix x1;
    public final Paint y;
    public boolean y0;
    private final Path y1;
    public int z0;
    public final RectF z1;

    public mgd(e eVar, ved vedVar, s8b s8bVar, TL_wallet.card cardVar) {
        super(eVar.getContext());
        boolean z;
        SharedPreferences sharedPreferences;
        boolean z2;
        this.f = new LinkedHashMap();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new Matrix();
        this.s = new Matrix();
        this.w = new Matrix();
        this.x = new Matrix();
        this.y = new Paint(3);
        this.H = new Paint(3);
        this.I = new RectF();
        Paint paint = new Paint(1);
        this.J = paint;
        Paint paint2 = new Paint(1);
        this.K = paint2;
        this.L = new RectF();
        this.M = new Path();
        this.N = new float[450];
        this.O = new int[225];
        this.R = new kgd(0.0f, 260.0f, 0.78f);
        this.S = new kgd(0.0f, 420.0f, 0.72f);
        this.T = new kgd(1.0f, 420.0f, 0.38f);
        this.U = new kgd(0.0f, 170.0f, 0.42f);
        this.V = new kgd(0.0f, 170.0f, 0.42f);
        this.W = new ArrayList();
        this.a0 = new Path();
        Paint paint3 = new Paint(1);
        this.b0 = paint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, 16777215, 352321535, 16777215, 16777215}, new float[]{0.0f, 0.36f, 0.5f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.c0 = linearGradient;
        this.d0 = new Matrix();
        this.g0 = new kgd(0.0f, 120.0f, 1.0f);
        this.h0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new Paint(1);
        this.Y0 = 1.0f;
        this.Z0 = 0.5f;
        this.a1 = 0.5f;
        this.k1 = new cgd(this, (byte) 1);
        this.s1 = new float[3];
        this.t1 = new kgd(0.0f, 260.0f, 1.0f);
        this.u1 = new kgd(0.0f, 220.0f, 1.0f);
        Paint paint4 = new Paint(1);
        this.v1 = paint4;
        Paint paint5 = new Paint(1);
        this.w1 = paint5;
        this.x1 = new Matrix();
        this.y1 = new Path();
        this.z1 = new RectF();
        this.C1 = new pe(this, (byte) 3);
        this.D1 = new gc(this, (byte) 14);
        this.E1 = new cgd(this, (byte) 2);
        this.F1 = new cgd(this, (byte) 3);
        this.I1 = new hgd(this);
        this.J1 = new RectF();
        Paint paint6 = new Paint(1);
        this.K1 = paint6;
        paint6.setColor(-16777216);
        paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.L1 = new Rect();
        this.a = eVar;
        if (cardVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        vj9 vj9Var = new vj9(2131624373, cn.M(42.0f), cn.M(42.0f), true, null);
        this.i0 = vj9Var;
        vj9Var.N(this);
        this.c = vedVar;
        this.d = s8bVar;
        paint3.setShader(linearGradient);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        if (z) {
            sharedPreferences = null;
        } else {
            sharedPreferences = getContext().getSharedPreferences("wallet_card_stickers_" + eVar.getCurrentAccount() + "_" + c.F(eVar.getCurrentAccount()).A(), 0);
        }
        this.e = sharedPreferences;
        this.T0 = z ? null : sharedPreferences.getString("style", null);
        if (!z && !pq7.f1().getBoolean("walletcardstickerhint", false)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l1 = z2;
        Paint.Style style = Paint.Style.STROKE;
        paint4.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint4.setStrokeCap(cap);
        paint4.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(-1);
        setImportantForAccessibility(2);
        setTranslationZ(cn.M(24.0f));
        paint.setStyle(style);
        paint.setStrokeCap(cap);
        paint2.setTypeface(cn.o());
        fgd fgdVar = new fgd(this, getContext());
        this.Q = fgdVar;
        ggd ggdVar = new ggd(this, getContext());
        this.P = ggdVar;
        fgdVar.setTag(oed.r0);
        vedVar.getFrontFace().addView(fgdVar, 0, mgf.c(-1.0f, -1));
        vedVar.getFrontFace().addView(ggdVar, vedVar.getStickerLayerIndex(), mgf.c(-1.0f, -1));
        if (z) {
            ggdVar.addOnLayoutChangeListener(new vn1(this, (byte) 14));
            d(cardVar);
            return;
        }
        int currentAccount = eVar.getCurrentAccount();
        pq7 v1 = pq7.v1(currentAccount);
        long e = hwc.h(currentAccount).e();
        TLRPC.UserFull b2 = v1.b2(e);
        if (b2 != null) {
            this.G1 = SystemClock.elapsedRealtime();
            TL_wallet.card cardVar2 = b2.wallet_card;
            d(cardVar2 == null ? new TL_wallet.card() : cardVar2);
            return;
        }
        v1.j3(v1.a2(Long.valueOf(e)), 0, true, new x8d(this, (byte) 2));
    }

    public static boolean G(int i, String str) {
        if (!TextUtils.isEmpty(str)) {
            int lastIndexOf = str.lastIndexOf(45);
            Set set = pq7.v1(i).r4.E0.f;
            if (set != null) {
                if (lastIndexOf > 0) {
                    str = str.substring(0, lastIndexOf);
                }
                if (set.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Path I(lgd lgdVar) {
        Bitmap bitmap;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        if (lgdVar != null && lgdVar.F == null && (bitmap = lgdVar.u) != null) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 128, 128, true);
            int[] iArr = new int[16384];
            createScaledBitmap.getPixels(iArr, 0, 128, 0, 0, 128, 128);
            if (createScaledBitmap != lgdVar.u) {
                createScaledBitmap.recycle();
            }
            boolean[] zArr = new boolean[16384];
            int i4 = -1;
            for (int i5 = 0; i5 < 16384; i5++) {
                if ((iArr[i5] >>> 24) >= 110) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zArr[i5] = z2;
                if (i4 < 0 && z2) {
                    i4 = i5;
                }
            }
            if (i4 >= 0) {
                int i6 = 8;
                int[] iArr2 = {-1, -1, 0, 1, 1, 1, 0, -1};
                int[] iArr3 = {0, -1, -1, -1, 0, 1, 1, 1};
                int i7 = i4 % 128;
                int i8 = i4 / 128;
                int i9 = i7 - 1;
                float[] fArr = new float[512];
                int i10 = i8;
                int i11 = i10;
                int i12 = i7;
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    if (i13 < 20000) {
                        int i15 = i14 << 1;
                        i = 0;
                        if (i15 + 2 > fArr.length) {
                            fArr = Arrays.copyOf(fArr, fArr.length << 1);
                        }
                        fArr[i15] = i12 + 0.5f;
                        fArr[i15 + 1] = i10 + 0.5f;
                        i14++;
                        int i16 = 0;
                        while (i16 < i6 && (iArr2[i16] != i9 - i12 || iArr3[i16] != i11 - i10)) {
                            i16++;
                        }
                        int i17 = 1;
                        while (true) {
                            if (i17 <= i6) {
                                int i18 = (i16 + i17) % i6;
                                i2 = i6;
                                int i19 = i12 + iArr2[i18];
                                int i20 = i16;
                                int i21 = i10 + iArr3[i18];
                                if (i19 >= 0 && i21 >= 0) {
                                    i3 = i17;
                                    if (i19 < 128 && i21 < 128 && zArr[(i21 << 7) + i19]) {
                                        int i22 = (i18 + 7) % 8;
                                        i11 = i10 + iArr3[i22];
                                        i10 = i21;
                                        i9 = i12 + iArr2[i22];
                                        i12 = i19;
                                        z = true;
                                        break;
                                    }
                                } else {
                                    i3 = i17;
                                }
                                i17 = i3 + 1;
                                i6 = i2;
                                i16 = i20;
                            } else {
                                i2 = i6;
                                z = false;
                                break;
                            }
                        }
                        if (!z || (i12 == i7 && i10 == i8)) {
                            break;
                        }
                        i13++;
                        i6 = i2;
                    } else {
                        i = 0;
                        break;
                    }
                }
                int i23 = (i14 + 1) / 2;
                if (i23 >= 3) {
                    float[] fArr2 = new float[i23 << 1];
                    for (int i24 = i; i24 < i14; i24 += 2) {
                        float f = 0.0f;
                        float f2 = 0.0f;
                        for (int i25 = -3; i25 <= 3; i25++) {
                            int i26 = ((((i24 + i25) % i14) + i14) % i14) << 1;
                            f += fArr[i26];
                            f2 += fArr[i26 + 1];
                        }
                        fArr2[i24] = ((f / 7.0f) / 128.0f) - 0.5f;
                        fArr2[i24 + 1] = ((f2 / 7.0f) / 128.0f) - 0.5f;
                    }
                    Path path = new Path();
                    path.moveTo((fArr2[i] + fArr2[2]) / 2.0f, (fArr2[1] + fArr2[3]) / 2.0f);
                    int i27 = 1;
                    while (i27 <= i23) {
                        int i28 = i27 % i23;
                        i27++;
                        int i29 = i28 << 1;
                        float f3 = fArr2[i29];
                        float f4 = fArr2[i29 + 1];
                        int i30 = (i27 % i23) << 1;
                        path.quadTo(f3, f4, (fArr2[i30] + f3) / 2.0f, (fArr2[i30 + 1] + f4) / 2.0f);
                    }
                    path.close();
                    lgdVar.F = path;
                    return path;
                }
                return null;
            }
            return null;
        } else if (lgdVar == null) {
            return null;
        } else {
            return lgdVar.F;
        }
    }

    public static void K(ws5 ws5Var, float f, float f2) {
        o(ws5Var, 3);
        ws5Var.q(0.0f, f - ws5Var.getPaddingLeft());
        ws5Var.setTranslationY(f2 - ws5Var.getLayoutParams().height);
        ws5Var.invalidate();
    }

    public static double O(float f) {
        return Math.round(f * 100.0f) / 100.0d;
    }

    public static String U(TL_wallet.card cardVar) {
        String str;
        StringBuilder sb = new StringBuilder();
        ArrayList<TL_wallet.cardSticker> arrayList = cardVar.stickers;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TL_wallet.cardSticker cardsticker = arrayList.get(i);
                i++;
                TL_wallet.cardSticker cardsticker2 = cardsticker;
                TL_wallet.nftItem nftitem = cardsticker2.nft;
                if (nftitem != null) {
                    sb.append(nftitem.address);
                    sb.append(':');
                    sb.append(z(cardsticker2.coordinates));
                    sb.append(';');
                }
            }
        }
        sb.append("bg:");
        TL_wallet.nftItem nftitem2 = cardVar.bg_nft_item;
        if (nftitem2 == null) {
            str = null;
        } else {
            str = nftitem2.address;
        }
        sb.append(str);
        return sb.toString();
    }

    public static boolean b(lgd lgdVar) {
        TL_wallet.nftItem nftitem;
        if (lgdVar != null && (nftitem = lgdVar.b) != null && nftitem.gift != null) {
            return true;
        }
        return false;
    }

    public static float c(float f) {
        float f2 = f % 360.0f;
        if (f2 > 180.0f) {
            f2 -= 360.0f;
        }
        if (f2 < -180.0f) {
            return f2 + 360.0f;
        }
        return f2;
    }

    public static void g0(int i, TL_wallet.card cardVar) {
        TLRPC.UserFull b2 = pq7.v1(i).b2(hwc.h(i).e());
        if (b2 == null) {
            return;
        }
        b2.wallet_card = cardVar;
        et7.a0(i).p2(b2, false);
    }

    public static float n(RectF rectF, RectF rectF2) {
        float min = Math.min(rectF.right, rectF2.right) - Math.max(rectF.left, rectF2.left);
        float min2 = Math.min(rectF.bottom, rectF2.bottom) - Math.max(rectF.top, rectF2.top);
        if (min <= 0.0f || min2 <= 0.0f || rectF2.width() <= 0.0f || rectF2.height() <= 0.0f) {
            return 0.0f;
        }
        return Utilities.l(((min * min2) / (rectF2.height() * rectF2.width())) * 4.0f);
    }

    public static void o(ws5 ws5Var, int i) {
        if ((ws5Var.getTag() instanceof Integer) && ((Integer) ws5Var.getTag()).intValue() == i) {
            return;
        }
        ws5Var.setTag(Integer.valueOf(i));
        ws5Var.a = i;
        ws5Var.q(1.0f, 0.0f);
    }

    public static float v(float f, float f2, float f3) {
        float l = Utilities.l((f - f2) / (f3 - f2));
        return xyb.B(l, 2.0f, 3.0f, l * l);
    }

    public static String z(TL_stories.MediaAreaCoordinates mediaAreaCoordinates) {
        if (mediaAreaCoordinates == null) {
            return "";
        }
        return String.format(Locale.US, "%.2f,%.2f,%.2f,%.2f", Double.valueOf(mediaAreaCoordinates.x), Double.valueOf(mediaAreaCoordinates.y), Double.valueOf(mediaAreaCoordinates.w), Double.valueOf(mediaAreaCoordinates.rotation % 360.0d));
    }

    public final boolean A(agd agdVar) {
        if (agdVar.isShown()) {
            Rect rect = this.L1;
            if (agdVar.getGlobalVisibleRect(rect) && rect.width() >= agdVar.getWidth() - 1 && rect.height() >= agdVar.getHeight() - 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean B() {
        ved vedVar = this.c;
        this.c1 = vedVar.getFrontFace().getWidth();
        float height = vedVar.getFrontFace().getHeight();
        this.d1 = height;
        if (this.c1 > 0.0f && height > 0.0f) {
            Matrix matrix = this.r;
            if (vedVar.g(this, matrix) && matrix.invert(this.s)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final ws5 C(int i, boolean z) {
        float f;
        ws5 ws5Var = new ws5(getContext(), 3);
        ws5Var.r(true);
        if (z) {
            f = 15.0f;
        } else {
            f = 11.0f;
        }
        ws5Var.o(11.0f, 6.0f, f, 7.0f);
        ws5Var.j(z);
        ws5Var.O = Layout.Alignment.ALIGN_NORMAL;
        ws5Var.s(12.0f);
        ws5Var.d = -1L;
        String M0 = xo6.M0(i, null);
        ws5Var.h = ws5.a(M0, ws5Var.getTextPaint());
        ws5Var.v(M0);
        ws5Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        ws5Var.setTranslationZ(getTranslationZ() + 1.0f);
        ((ViewGroup) getParent()).addView(ws5Var, mgf.e(-1, 150, 48));
        return ws5Var;
    }

    public final boolean D() {
        Path I;
        if (this.q1 == null) {
            I = null;
        } else {
            I = I(this.o1);
        }
        if (I == null) {
            return false;
        }
        float V = V() * this.q1[2];
        Matrix matrix = this.x1;
        matrix.setScale(V, V);
        float[] fArr = this.q1;
        matrix.postTranslate(fArr[0], fArr[1]);
        I.transform(matrix, this.y1);
        return true;
    }

    public final float[] E(float f) {
        float[] fArr = this.s1;
        fArr[0] = (v(f, 0.45f, 0.82f) - v(f, 1.3f, 1.72f)) * 0.9f;
        fArr[1] = (((float) Math.sin(Utilities.l((f - 0.92f) / 0.26f) * 3.141592653589793d)) * 0.035f) + (v(f, 0.6f, 0.92f) - v(f, 1.18f, 1.46f));
        fArr[2] = v(f, 1.58f, 1.7f) - v(f, 1.7f, 1.92f);
        return fArr;
    }

    public final void F(lgd lgdVar) {
        float f;
        float f2;
        float f3;
        float f4;
        lgdVar.J = 0L;
        kgd kgdVar = lgdVar.h;
        kgd kgdVar2 = lgdVar.f;
        kgd kgdVar3 = lgdVar.e;
        if (lgdVar.a.equals(this.T0)) {
            l();
        }
        if (lgdVar.b()) {
            float[] M = M(kgdVar3.a, kgdVar2.a);
            kgdVar3.a(M[0]);
            kgdVar2.a(M[1]);
        }
        lgdVar.H = (byte) 4;
        lgdVar.W = 0.0f;
        lgdVar.X = kgdVar3.a;
        lgdVar.Y = kgdVar2.a;
        lgdVar.Z = lgdVar.g.a * kgdVar.a;
        lgdVar.a0 = lgdVar.i.a;
        if (this.A0 > cn.M(650.0f)) {
            f = 0.32f;
        } else {
            f = 0.44f;
        }
        lgdVar.b0 = f;
        this.A0 = 0.0f;
        agd j = j(lgdVar);
        if (j != null) {
            j.animate().cancel();
            j.o();
            f2 = j.getScaleX();
        } else {
            f2 = 1.0f;
        }
        lgdVar.c0 = f2;
        RectF b0 = b0(lgdVar);
        if (b0 != null) {
            float centerX = b0.centerX() - lgdVar.X;
            float centerY = b0.centerY() - lgdVar.Y;
            float hypot = (float) Math.hypot(centerX, centerY);
            if (hypot > cn.M(6.0f)) {
                f3 = centerX / hypot;
            } else {
                f3 = 0.0f;
            }
            lgdVar.U = f3;
            if (hypot > cn.M(6.0f)) {
                f4 = centerY / hypot;
            } else {
                f4 = 1.0f;
            }
            lgdVar.V = f4;
        }
        lgdVar.l.a(0.0f);
        kgdVar.a(1.0f);
        long j2 = this.R0 + 1;
        this.R0 = j2;
        lgdVar.I = j2;
        P();
        h0();
    }

    public final ArrayList H() {
        ArrayList arrayList = new ArrayList(this.f.values());
        List.EL.sort(arrayList, Comparator$CC.comparingLong(new aj((byte) 5)));
        return arrayList;
    }

    public final void J(lgd lgdVar, float[] fArr, float[] fArr2, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        long j = lgdVar.J;
        kgd kgdVar = lgdVar.o;
        kgd kgdVar2 = lgdVar.n;
        if (j == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            lgdVar.J = j2;
            ArrayList arrayList = new ArrayList();
            for (lgd lgdVar2 : this.f.values()) {
                if (lgdVar2 != lgdVar && lgdVar2.b()) {
                    arrayList.add(lgdVar2);
                }
            }
            if (arrayList.size() >= 10) {
                List.EL.sort(arrayList, Comparator$CC.comparingLong(new aj((byte) 6)));
                for (int i = 0; i <= arrayList.size() - 10; i++) {
                    lgd lgdVar3 = (lgd) arrayList.get(i);
                    if (this.d.y()) {
                        F(lgdVar3);
                    } else {
                        W(lgdVar3);
                    }
                }
                k();
            }
        }
        lgdVar.H = (byte) 1;
        lgdVar.Q = false;
        lgdVar.M = false;
        lgdVar.L = false;
        lgdVar.P = z;
        lgdVar.O = z;
        long j3 = this.R0 + 1;
        this.R0 = j3;
        lgdVar.I = j3;
        kgdVar2.a(0.0f);
        kgdVar.a(0.0f);
        kgd kgdVar3 = lgdVar.e;
        float f5 = 500.0f;
        float f6 = 0.82f;
        float f7 = 150.0f;
        float f8 = 1.0f;
        if (z) {
            f2 = 0.82f;
            f = 150.0f;
        } else {
            f = 500.0f;
            f2 = 1.0f;
        }
        kgdVar3.d = f;
        kgdVar3.e = f2;
        kgdVar3.a(fArr[0]);
        kgdVar3.b = fArr2[0];
        kgd kgdVar4 = lgdVar.f;
        if (z) {
            f5 = 150.0f;
        } else {
            f6 = 1.0f;
        }
        kgdVar4.d = f5;
        kgdVar4.e = f6;
        kgdVar4.a(fArr[1]);
        float f9 = fArr2[1];
        kgdVar4.b = f9;
        lgdVar.h.b = fArr2[2];
        kgd kgdVar5 = lgdVar.g;
        kgdVar5.d = 300.0f;
        kgdVar5.e = 0.5f;
        kgdVar5.b = 1.0f;
        kgd kgdVar6 = lgdVar.j;
        if (z) {
            f7 = 110.0f;
        }
        kgdVar6.d = f7;
        kgdVar6.e = 0.9f;
        kgdVar6.b = 0.0f;
        lgdVar.m.b = 1.0f;
        lgdVar.l.b = 0.0f;
        float f10 = fArr2[0] - fArr[0];
        float f11 = f9 - fArr[1];
        float max = Math.max(1.0f, (float) Math.hypot(f10, f11));
        if (max > cn.M(6.0f)) {
            f3 = f10 / max;
        } else {
            f3 = 0.0f;
        }
        lgdVar.U = f3;
        if (max > cn.M(6.0f)) {
            f4 = f11 / max;
        } else {
            f4 = 1.0f;
        }
        lgdVar.V = f4;
        kgd kgdVar7 = lgdVar.k;
        kgdVar7.a(0.9f);
        kgdVar7.b = 0.0f;
        if (z) {
            float min = Math.min(cn.M(110.0f), 0.32f * max);
            if (f10 >= 0.0f) {
                f8 = -1.0f;
            }
            kgdVar2.a(0.0f);
            kgdVar2.c = ((-f11) / max) * min * f8 * 20.0f;
            kgdVar.a(0.0f);
            kgdVar.c = xyb.B(min, 0.5f, (f10 / max) * min * f8, 20.0f);
        }
        P();
        h0();
    }

    public final void L(lgd lgdVar, TL_stories.MediaAreaCoordinates mediaAreaCoordinates, boolean z) {
        lgdVar.h.a((float) (mediaAreaCoordinates.w / 23.100000381469727d));
        lgdVar.i.a(c((float) mediaAreaCoordinates.rotation));
        lgdVar.N = z;
        lgdVar.e.a((((float) mediaAreaCoordinates.x) / 100.0f) * this.c1);
        lgdVar.f.a((((float) mediaAreaCoordinates.y) / 100.0f) * this.d1);
        lgdVar.g.a(1.0f);
        lgdVar.j.a(0.0f);
        lgdVar.k.a(0.0f);
        lgdVar.n.a(0.0f);
        lgdVar.o.a(0.0f);
        lgdVar.l.a(0.0f);
        lgdVar.H = (byte) 2;
        long j = this.R0 + 1;
        this.R0 = j;
        lgdVar.I = j;
        lgdVar.m.a(1.0f);
        if (lgdVar.J == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            lgdVar.J = j2;
        }
        if (lgdVar.a.equals(this.T0)) {
            this.X0 = lgdVar;
            this.W0 = lgdVar;
            this.Y0 = 1.0f;
            e();
        }
    }

    public final float[] M(float f, float f2) {
        float[] fArr = {f, f2};
        this.r.mapPoints(fArr);
        return fArr;
    }

    public final void N(lgd lgdVar, float f, float f2) {
        float z;
        kgd kgdVar = lgdVar.e;
        kgd kgdVar2 = lgdVar.h;
        float[] M = M(kgdVar.a, lgdVar.f.a);
        boolean z2 = false;
        float t = Utilities.t(f, f2, M[0], M[1]);
        if (Float.isNaN(this.I0)) {
            this.I0 = t;
            this.J0 = kgdVar2.b;
        }
        if (Math.abs(t - this.I0) > cn.M(5.0f)) {
            kgd kgdVar3 = lgdVar.q;
            kgdVar3.d = 700.0f;
            kgdVar3.e = 1.0f;
            kgdVar3.b = 1.0f;
        }
        float M2 = cn.M(32.0f) / V();
        boolean z3 = this.m0;
        float f3 = this.J0;
        float f4 = this.I0;
        if (z3) {
            z = (f3 * t) / Math.max(1.0f, f4);
        } else {
            z = rl4.z(1.21f, M2, (t - f4) / cn.M(110.0f), f3);
        }
        kgdVar2.d = 900.0f;
        kgdVar2.e = 1.0f;
        kgdVar2.b = Math.max(M2, Math.min(1.21f, z));
        if (t < cn.M(14.0f)) {
            this.F0 = Float.NaN;
            return;
        }
        float degrees = (float) Math.toDegrees(Math.atan2(f2 - M[1], f - M[0]));
        if (!Float.isNaN(this.F0)) {
            this.G0 = c(degrees - this.F0) + this.G0;
        }
        this.F0 = degrees;
        float f5 = this.H0 + this.G0;
        float round = Math.round(f5 / 90.0f) * 90;
        if (Math.abs(f5 - round) < 5.0f) {
            z2 = true;
        }
        if (z2 && !this.P0) {
            performHapticFeedback(4);
        }
        this.P0 = z2;
        kgd kgdVar4 = lgdVar.i;
        kgdVar4.d = 900.0f;
        kgdVar4.e = 0.95f;
        if (z2) {
            f5 = round;
        }
        kgdVar4.b = f5;
    }

    public final void P() {
        if (!this.b && this.c1 > 0.0f && this.d1 > 0.0f) {
            SharedPreferences.Editor edit = this.e.edit();
            for (lgd lgdVar : this.f.values()) {
                boolean b = lgdVar.b();
                String str = lgdVar.a;
                if (b) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", lgdVar.e.b / this.c1);
                        jSONObject.put("y", lgdVar.f.b / this.d1);
                        jSONObject.put("r", lgdVar.i.b);
                        jSONObject.put("s", lgdVar.h.b);
                        jSONObject.put("q", lgdVar.N);
                        edit.putString(str, jSONObject.toString());
                    } catch (Exception unused) {
                    }
                } else {
                    edit.remove(str);
                }
            }
            String str2 = this.T0;
            if (str2 == null) {
                edit.remove("style");
            } else {
                edit.putString("style", str2);
            }
            edit.apply();
        }
    }

    public final float Q(lgd lgdVar) {
        return (((1.0f - (lgdVar.q.a * 0.9f)) * lgdVar.l.a * 0.04f) + 1.0f) * V() * lgdVar.g.a * lgdVar.h.a;
    }

    public final void R() {
        if (!this.h1 || this.j1 != 0) {
            return;
        }
        if (!this.e1 && (this.t0 || !B())) {
            cn.h3(this.k1, 1000L);
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList H = H();
        int size = H.size();
        String str = null;
        int i = 0;
        while (i < size) {
            Object obj = H.get(i);
            i++;
            lgd lgdVar = (lgd) obj;
            boolean b = lgdVar.b();
            String str2 = lgdVar.a;
            if (b) {
                sb.append(str2);
                sb.append(':');
                sb.append(z(c0(lgdVar)));
                sb.append(';');
                if (str2.equals(this.T0) && m(lgdVar)) {
                    str = str2;
                }
            }
        }
        if (y50.k(sb, "bg:", str).equals(this.g1)) {
            this.h1 = false;
            return;
        }
        TLMethod_wallet_setCardStickers tLMethod_wallet_setCardStickers = new TLMethod_wallet_setCardStickers();
        ArrayList H2 = H();
        int size2 = H2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = H2.get(i2);
            i2++;
            lgd lgdVar2 = (lgd) obj2;
            boolean b2 = lgdVar2.b();
            String str3 = lgdVar2.a;
            if (b2) {
                TL_wallet.inputWalletCardSticker inputwalletcardsticker = new TL_wallet.inputWalletCardSticker();
                inputwalletcardsticker.nft_address = str3;
                inputwalletcardsticker.coordinates = c0(lgdVar2);
                tLMethod_wallet_setCardStickers.stickers.add(inputwalletcardsticker);
                if (str3.equals(this.T0) && m(lgdVar2)) {
                    tLMethod_wallet_setCardStickers.bg_nft_address = str3;
                }
            }
        }
        this.h1 = false;
        int currentAccount = this.a.getCurrentAccount();
        TL_wallet.card cardVar = this.f1;
        TL_wallet.card cardVar2 = new TL_wallet.card();
        TL_wallet.card cardVar3 = this.f1;
        if (cardVar3 != null) {
            cardVar2.address = cardVar3.address;
            cardVar2.balance = cardVar3.balance;
            cardVar2.setStakedBalance(cardVar3.hasStakedBalance(), this.f1.staked_balance);
            cardVar2.setMonthlyProfit(this.f1.hasMonthlyProfit(), this.f1.monthly_profit);
        }
        ArrayList<TL_wallet.inputWalletCardSticker> arrayList = tLMethod_wallet_setCardStickers.stickers;
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            TL_wallet.inputWalletCardSticker inputwalletcardsticker2 = arrayList.get(i3);
            i3++;
            TL_wallet.inputWalletCardSticker inputwalletcardsticker3 = inputwalletcardsticker2;
            lgd lgdVar3 = (lgd) this.f.get(inputwalletcardsticker3.nft_address);
            if (lgdVar3 != null && lgdVar3.b != null) {
                TL_wallet.cardSticker cardsticker = new TL_wallet.cardSticker();
                cardsticker.nft = lgdVar3.b;
                cardsticker.coordinates = inputwalletcardsticker3.coordinates;
                cardVar2.stickers.add(cardsticker);
                if (inputwalletcardsticker3.nft_address.equals(tLMethod_wallet_setCardStickers.bg_nft_address)) {
                    cardVar2.bg_nft_item = lgdVar3.b;
                }
            }
        }
        g0(currentAccount, cardVar2);
        this.j1 = ConnectionsManager.getInstance(currentAccount).sendRequestTyped(tLMethod_wallet_setCardStickers, new oc((byte) 0), new nq1(this, currentAccount, cardVar, (byte) 5));
    }

    public final TL_wallet.cardSticker S(String str) {
        ArrayList<TL_wallet.cardSticker> arrayList;
        TL_wallet.card cardVar = this.f1;
        if (cardVar != null && (arrayList = cardVar.stickers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TL_wallet.cardSticker cardsticker = arrayList.get(i);
                i++;
                TL_wallet.cardSticker cardsticker2 = cardsticker;
                TL_wallet.nftItem nftitem = cardsticker2.nft;
                if (nftitem != null && str.equals(nftitem.address)) {
                    return cardsticker2;
                }
            }
        }
        return null;
    }

    public final void T(agd agdVar) {
        int i;
        int i2;
        removeCallbacks(this.E1);
        this.w0 = true;
        this.t0 = false;
        getParent().requestDisallowInterceptTouchEvent(false);
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
        agdVar.animate().cancel();
        agdVar.n(agdVar.getScaleX() * agdVar.D0);
        agdVar.setScaleX(1.0f);
        agdVar.setScaleY(1.0f);
        agdVar.m(1.0f, 150L, null);
        final lgd w = w(agdVar.B0);
        String str = w.a;
        if (!b(w) && !w.b()) {
            this.w0 = false;
            return;
        }
        g76 L = g76.L(this.a, agdVar);
        L.s = (short) 51;
        if (m(w) || str.equals(this.T0)) {
            if (str.equals(this.T0)) {
                i = 2131742542;
            } else {
                i = 2131742548;
            }
            L.b(2131232112, xo6.M0(i, null), new Runnable(this) {
                public final mgd b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    lgd lgdVar = w;
                    mgd mgdVar = this.b;
                    switch (b) {
                        case 0:
                            mgdVar.e0(lgdVar);
                            return;
                        default:
                            mgdVar.d0(lgdVar.b);
                            return;
                    }
                }
            }, false);
        }
        if (w.b()) {
            i2 = 2131742541;
        } else {
            i2 = 2131742549;
        }
        L.b(2131232397, xo6.M0(i2, null), new Runnable(this) {
            public final mgd b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                lgd lgdVar = w;
                mgd mgdVar = this.b;
                switch (b) {
                    case 0:
                        mgdVar.e0(lgdVar);
                        return;
                    default:
                        mgdVar.d0(lgdVar.b);
                        return;
                }
            }
        }, false);
        L.p = new cgd(this, (byte) 0);
        L.c0();
        performHapticFeedback(0);
    }

    public final float V() {
        return this.c1 * 0.231f;
    }

    public final void W(lgd lgdVar) {
        if (lgdVar.a.equals(this.T0)) {
            l();
        }
        lgdVar.N = false;
        g(lgdVar);
        agd j = j(lgdVar);
        if (j != null) {
            j.setScaleX(0.93f);
            j.setScaleY(0.93f);
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
        }
        performHapticFeedback(3);
        P();
        h0();
    }

    public final void X(lgd lgdVar, float f, float f2) {
        boolean z;
        float[] fArr;
        boolean z2;
        this.l0 = null;
        this.q0 = true;
        if (this.O0 == 2) {
            z = true;
        } else {
            z = false;
        }
        this.s0 = z;
        if (this.l1) {
            if (lgdVar == this.o1 && !z) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.m1 = z2;
            this.n1 = false;
            this.l1 = false;
            pq7.f1().edit().putBoolean("walletcardstickerhint", true).apply();
        }
        boolean z3 = lgdVar.N;
        kgd kgdVar = lgdVar.m;
        kgd kgdVar2 = lgdVar.f;
        kgd kgdVar3 = lgdVar.e;
        float f3 = 1.0f;
        if (z3) {
            lgdVar.N = false;
            kgd kgdVar4 = lgdVar.h;
            kgdVar4.d = 420.0f;
            kgdVar4.e = 0.8f;
            kgdVar4.b = 1.0f;
        }
        agd j = j(lgdVar);
        if (j != null) {
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
        }
        this.x0 = false;
        if (this.s0) {
            fArr = M(kgdVar3.a, kgdVar2.a);
        } else {
            RectF b0 = b0(lgdVar);
            if (b0 == null) {
                return;
            }
            float[] fArr2 = {b0.centerX(), b0.centerY()};
            kgd kgdVar5 = lgdVar.g;
            kgdVar5.d = 500.0f;
            kgdVar5.e = 0.75f;
            kgdVar5.a((f(lgdVar) * b0.width()) / V());
            kgdVar.a(0.0f);
            ((ied) this.d.c).d1(0L);
            fArr = fArr2;
        }
        kgdVar3.d = 1100.0f;
        kgdVar3.e = 0.9f;
        kgdVar3.a(fArr[0]);
        kgdVar2.d = 1100.0f;
        kgdVar2.e = 0.9f;
        kgdVar2.a(fArr[1]);
        lgdVar.H = (byte) 3;
        long j2 = this.R0 + 1;
        this.R0 = j2;
        lgdVar.I = j2;
        kgdVar.b = 1.0f;
        kgd kgdVar6 = lgdVar.j;
        kgdVar6.d = 320.0f;
        kgdVar6.e = 0.75f;
        kgdVar6.b = 1.0f;
        lgdVar.l.a(0.0f);
        this.D0 = fArr[0] - f;
        this.E0 = fArr[1] - f2;
        if (!this.s0) {
            f3 = 0.0f;
        }
        this.R.b = f3;
        performHapticFeedback(3);
    }

    public final void Y(lgd lgdVar, boolean z) {
        this.W0 = this.X0;
        this.X0 = lgdVar;
        this.Y0 = 0.0f;
        this.b1 = z;
        if (lgdVar != null) {
            this.Z0 = lgdVar.e.b / this.c1;
            this.a1 = lgdVar.f.b / this.d1;
        }
        h0();
    }

    public final boolean Z(float r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgd.Z(float):boolean");
    }

    public final void a() {
        this.u0 = false;
        removeCallbacks(this.F1);
        removeCallbacks(this.E1);
        this.k0 = null;
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
        h0();
    }

    public final void a0(defpackage.te5 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgd.a0(te5):void");
    }

    public final RectF b0(lgd lgdVar) {
        agd j = j(lgdVar);
        if (j != null && j.isShown()) {
            Matrix matrix = this.w;
            ved.l(j, matrix);
            Matrix matrix2 = this.x;
            ved.l(this, matrix2);
            if (!matrix2.invert(matrix2)) {
                return null;
            }
            matrix.postConcat(matrix2);
            RectF rectF = new RectF(0.0f, 0.0f, j.getWidth(), j.getHeight());
            matrix.mapRect(rectF);
            if (rectF.bottom > 0.0f && rectF.top < getHeight()) {
                return rectF;
            }
        }
        return null;
    }

    public final TL_stories.TL_mediaAreaCoordinates c0(lgd lgdVar) {
        TL_stories.TL_mediaAreaCoordinates tL_mediaAreaCoordinates = new TL_stories.TL_mediaAreaCoordinates();
        float V = V() * lgdVar.h.b;
        tL_mediaAreaCoordinates.x = O((lgdVar.e.b / this.c1) * 100.0f);
        tL_mediaAreaCoordinates.y = O((lgdVar.f.b / this.d1) * 100.0f);
        tL_mediaAreaCoordinates.w = O((V / this.c1) * 100.0f);
        tL_mediaAreaCoordinates.h = O((V / this.d1) * 100.0f);
        float f = lgdVar.i.b % 360.0f;
        if (f < 0.0f) {
            f += 360.0f;
        }
        tL_mediaAreaCoordinates.rotation = O(f);
        return tL_mediaAreaCoordinates;
    }

    public final void d(TL_wallet.card cardVar) {
        String str;
        lgd lgdVar;
        lgd lgdVar2;
        byte b;
        this.f1 = cardVar;
        this.g1 = U(cardVar);
        if (!this.h1 && this.j1 == 0 && !this.t0) {
            TL_wallet.nftItem nftitem = cardVar.bg_nft_item;
            lgd lgdVar3 = null;
            if (nftitem == null) {
                str = null;
            } else {
                str = nftitem.address;
            }
            boolean equals = TextUtils.equals(str, this.T0);
            if (!equals) {
                this.T0 = str;
                this.U0 = null;
            }
            ArrayList<TL_wallet.cardSticker> arrayList = cardVar.stickers;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    TL_wallet.cardSticker cardsticker = arrayList.get(i);
                    i++;
                    TL_wallet.nftItem nftitem2 = cardsticker.nft;
                    if (nftitem2 != null && nftitem2.gift != null) {
                        w(nftitem2);
                    }
                }
            }
            if (this.b) {
                TL_wallet.nftItem nftitem3 = cardVar.bg_nft_item;
                if (nftitem3 != null && nftitem3.gift != null) {
                    lgdVar3 = w(nftitem3);
                }
                this.W0 = lgdVar3;
                this.X0 = lgdVar3;
                this.Y0 = 1.0f;
                e();
                h0();
            } else if (!B()) {
                h0();
            } else {
                this.i1 = true;
                ArrayList H = H();
                int size2 = H.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = H.get(i2);
                    i2++;
                    lgd lgdVar4 = (lgd) obj;
                    if (lgdVar4.K && (b = lgdVar4.H) != 3 && b != 4 && b != 5) {
                        TL_wallet.cardSticker S = S(lgdVar4.a);
                        if (S != null) {
                            if (!lgdVar4.b() || !z(c0(lgdVar4)).equals(z(S.coordinates))) {
                                L(lgdVar4, S.coordinates, lgdVar4.N);
                            }
                        } else if (lgdVar4.b()) {
                            F(lgdVar4);
                        }
                    }
                }
                ArrayList<TL_wallet.cardSticker> arrayList2 = cardVar.stickers;
                LinkedHashMap linkedHashMap = this.f;
                if (arrayList2 != null) {
                    int size3 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        TL_wallet.cardSticker cardsticker2 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem4 = cardsticker2.nft;
                        if (nftitem4 == null) {
                            lgdVar2 = null;
                        } else {
                            lgdVar2 = (lgd) linkedHashMap.get(nftitem4.address);
                        }
                        if (lgdVar2 != null && lgdVar2.H == 2) {
                            long j = this.R0 + 1;
                            this.R0 = j;
                            lgdVar2.I = j;
                        }
                    }
                }
                if (!equals) {
                    String str2 = this.T0;
                    if (str2 == null) {
                        lgdVar = null;
                    } else {
                        lgdVar = (lgd) linkedHashMap.get(str2);
                    }
                    if (lgdVar != null && lgdVar.b()) {
                        Y(lgdVar, false);
                    } else {
                        Y(null, true);
                    }
                }
                this.i1 = false;
                P();
                h0();
            }
        }
    }

    public final void d0(TL_wallet.nftItem nftitem) {
        if (!B()) {
            return;
        }
        lgd w = w(nftitem);
        if (w.b()) {
            if (this.d.y()) {
                F(w);
            } else {
                W(w);
            }
        } else if (w.H == 0 && b(w)) {
            f0(w);
        }
        k();
    }

    public final void e() {
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2;
        float pow;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4;
        lgd lgdVar = this.W0;
        if (lgdVar == null) {
            stargiftattributebackdrop = null;
        } else {
            stargiftattributebackdrop = lgdVar.t;
        }
        float[] j = bgd.j(stargiftattributebackdrop);
        lgd lgdVar2 = this.X0;
        if (lgdVar2 == null) {
            stargiftattributebackdrop2 = null;
        } else {
            stargiftattributebackdrop2 = lgdVar2.t;
        }
        float[] j2 = bgd.j(stargiftattributebackdrop2);
        boolean z = this.b1;
        float f = this.Y0;
        float f2 = 1.0f;
        if (z) {
            pow = xyb.B(f, 2.0f, 3.0f, f * f);
        } else {
            pow = 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
        }
        float[] fArr = new float[18];
        float f3 = j[0];
        float f4 = j[1];
        float f5 = j[2];
        float f6 = j2[0];
        float f7 = j2[1];
        float f8 = j2[2];
        float f9 = this.Z0;
        float f10 = this.a1;
        if (!this.b1) {
            f2 = 0.0f;
        }
        System.arraycopy(new float[]{f3, f4, f5, f6, f7, f8, f9, f10, pow, f2}, 0, fArr, 0, 10);
        lgd lgdVar3 = this.W0;
        if (lgdVar3 == null) {
            stargiftattributebackdrop3 = null;
        } else {
            stargiftattributebackdrop3 = lgdVar3.t;
        }
        bgd.n(fArr, 0, stargiftattributebackdrop3);
        lgd lgdVar4 = this.X0;
        if (lgdVar4 == null) {
            stargiftattributebackdrop4 = null;
        } else {
            stargiftattributebackdrop4 = lgdVar4.t;
        }
        bgd.n(fArr, 1, stargiftattributebackdrop4);
        this.c.setStickerStyle(fArr);
    }

    public final void e0(lgd lgdVar) {
        String str = lgdVar.a;
        if (str.equals(this.T0)) {
            l();
        } else if (m(lgdVar)) {
            this.T0 = str;
            if (lgdVar.b()) {
                Y(lgdVar, false);
                k();
            } else {
                this.U0 = str;
                f0(lgdVar);
                if (lgdVar.H == 0) {
                    this.U0 = null;
                    this.T0 = null;
                } else {
                    k();
                }
            }
            P();
        }
    }

    public final float f(lgd lgdVar) {
        agd j = j(lgdVar);
        if (j != null) {
            yg0 yg0Var = j.H;
            if (j.getWidth() > 0 && yg0Var.getWidth() > 0) {
                return ((yg0Var.getWidth() / j.getWidth()) * 288.0f) / 268.0f;
            }
            return 0.77f;
        }
        return 0.77f;
    }

    public final void f0(lgd lgdVar) {
        ((ied) this.d.c).d1(2600L);
        if (B()) {
            float[] y = y(lgdVar, Float.NaN, Float.NaN, true);
            RectF b0 = b0(lgdVar);
            if (y != null && b0 != null) {
                lgdVar.g.a((f(lgdVar) * b0.width()) / V());
                lgdVar.m.a(0.0f);
                lgdVar.j.a(1.0f);
                float[] fArr = {b0.centerX(), b0.centerY()};
                this.s.mapPoints(fArr);
                J(lgdVar, fArr, y, true);
                performHapticFeedback(3);
                return;
            }
            agd j = j(lgdVar);
            if (j != null) {
                j.animate().rotation(3.0f).setDuration(90L).withEndAction(new dgd(j, (byte) 0)).start();
            }
        }
    }

    public final void g(lgd lgdVar) {
        lgdVar.H = (byte) 0;
        lgdVar.J = 0L;
        lgdVar.g.a(1.0f);
        lgdVar.h.a(1.0f);
        lgdVar.i.a(0.0f);
        lgdVar.m.a(0.0f);
        lgdVar.j.a(0.0f);
        lgdVar.k.a(0.0f);
        agd j = j(lgdVar);
        if (j != null) {
            j.animate().cancel();
            j.setScaleX(1.0f);
            j.setScaleY(1.0f);
        }
    }

    public final float h() {
        return (getHeight() - cn.M(64.0f)) - cn.n;
    }

    public final void h0() {
        if (!this.e1 && isAttachedToWindow()) {
            hgd hgdVar = this.I1;
            removeCallbacks(hgdVar);
            postOnAnimation(hgdVar);
        }
    }

    public final void i(agd agdVar) {
        float f;
        ArrayList arrayList = this.h;
        if (!arrayList.contains(agdVar)) {
            arrayList.add(agdVar);
        }
        lgd w = w(agdVar.B0);
        if (w.H == 0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        agdVar.k(w.R, false, f);
        h0();
    }

    public final agd j(lgd lgdVar) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            agd agdVar = (agd) obj;
            if (agdVar.isAttachedToWindow() && agdVar.B0.address.equals(lgdVar.a)) {
                return agdVar;
            }
        }
        return null;
    }

    public final void k() {
        if (!this.b && !this.i1) {
            this.h1 = true;
            cgd cgdVar = this.k1;
            cn.r(cgdVar);
            cn.h3(cgdVar, 1500L);
        }
    }

    public final void l() {
        this.U0 = null;
        this.T0 = null;
        Y(null, true);
        P();
        k();
    }

    public final boolean m(lgd lgdVar) {
        if (b(lgdVar) && G(this.a.getCurrentAccount(), lgdVar.b.gift.slug)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.C1);
        getViewTreeObserver().addOnPreDrawListener(this.D1);
        for (lgd lgdVar : this.f.values()) {
            lgdVar.c.H();
            lgdVar.d.H();
        }
        h0();
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this.C1);
        getViewTreeObserver().removeOnPreDrawListener(this.D1);
        removeCallbacks(this.I1);
        removeCallbacks(this.E1);
        for (lgd lgdVar : this.f.values()) {
            lgdVar.c.J();
            lgdVar.d.J();
        }
        this.Q0 = 0L;
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        int i2;
        Paint paint;
        ArrayList arrayList;
        RectF rectF;
        Rect rect;
        float f6;
        float f7;
        lgd lgdVar;
        mgd mgdVar = this;
        Canvas canvas2 = canvas;
        if (mgdVar.B()) {
            float f8 = mgdVar.R.a;
            int i3 = (f8 > 0.01f ? 1 : (f8 == 0.01f ? 0 : -1));
            RectF rectF2 = mgdVar.L;
            ?? r10 = 0;
            Paint paint2 = mgdVar.y;
            if (i3 < 0) {
                f2 = 0.0f;
                i = 0;
                f = 0.4f;
                f3 = 2.0f;
                f4 = 0.6f;
            } else {
                float max = Math.max(0.0f, Math.min(1.2f, mgdVar.S.a));
                float l = Utilities.l(max);
                f = 0.4f;
                Paint paint3 = mgdVar.K;
                paint3.setTextSize(cn.M(15.0f));
                f2 = 0.0f;
                f3 = 2.0f;
                float measureText = (((paint3.measureText(xo6.M0(2131745882, null)) + cn.M(72.0f)) - cn.M(56.0f)) * max) + cn.M(56.0f);
                canvas2.save();
                f4 = 0.6f;
                canvas2.translate(mgdVar.getWidth() / 2.0f, ((1.0f - f8) * cn.M(90.0f)) + mgdVar.h());
                float f9 = (f8 * 0.4f) + 0.6f;
                canvas2.scale(f9, f9);
                int i4 = l8c.X5;
                e eVar = mgdVar.a;
                paint2.setColor(or2.f(l, l8c.u0(i4, eVar.getResourceProvider()), -1750963));
                paint2.setAlpha((int) (Utilities.l(f8) * 255.0f));
                float f10 = (-measureText) / 2.0f;
                float f11 = measureText / 2.0f;
                rectF2.set(f10, -cn.M(28.0f), f11, cn.M(28.0f));
                canvas2.drawRoundRect(rectF2, cn.M(28.0f), cn.M(28.0f), paint2);
                float M = (f10 + cn.M(30.0f)) * l;
                float M2 = cn.M(21.0f);
                int round = Math.round(mgdVar.g0.a);
                vj9 vj9Var = mgdVar.i0;
                vj9Var.J(round, false, false);
                float f12 = M - M2;
                i = 0;
                float f13 = -M2;
                float f14 = M + M2;
                vj9Var.setBounds((int) f12, (int) f13, (int) f14, (int) M2);
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(or2.f(l, l8c.u0(l8c.A6, eVar.getResourceProvider()), -1), PorterDuff.Mode.SRC_IN);
                Paint paint4 = mgdVar.h0;
                paint4.setColorFilter(porterDuffColorFilter);
                paint4.setAlpha((int) (Utilities.l(f8) * 255.0f));
                canvas2 = canvas;
                int saveLayer = canvas2.saveLayer(f12, f13, f14, M2, paint4);
                vj9Var.draw(canvas2);
                canvas2.restoreToCount(saveLayer);
                if (l > 0.02f) {
                    paint3.setColor(-1);
                    paint3.setAlpha((int) (Utilities.l((l - 0.4f) / 0.6f) * 255.0f));
                    Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                    canvas2.save();
                    canvas2.clipRect(cn.M(22.0f) + M, -cn.M(28.0f), f11 - cn.M(16.0f), cn.M(28.0f));
                    canvas2.drawText(xo6.M0(2131745882, null), M + cn.M(22.0f), (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f, paint3);
                    canvas2.restore();
                }
                canvas2.restore();
                r10 = 0;
            }
            paint2.setShader(r10);
            paint2.setColorFilter(r10);
            paint2.setAlpha(255);
            ArrayList H = mgdVar.H();
            int size = H.size();
            int i5 = i;
            while (i5 < size) {
                int i6 = i5 + 1;
                lgd lgdVar2 = (lgd) H.get(i5);
                kgd kgdVar = lgdVar2.e;
                kgd kgdVar2 = lgdVar2.i;
                float f15 = kgdVar.a;
                float f16 = lgdVar2.f.a;
                float V = mgdVar.V() * lgdVar2.g.a * lgdVar2.h.a;
                float f17 = lgdVar2.j.a;
                byte b = lgdVar2.H;
                if (b == 1 && lgdVar2.O && f17 > 0.3f) {
                    float[] M3 = mgdVar.M(f15 + lgdVar2.n.a, f16 + lgdVar2.o.a);
                    float f18 = M3[i];
                    float f19 = M3[1];
                    V = xyb.A(f17, 0.15f, 1.0f, V);
                    f5 = f19;
                    f15 = f18;
                } else if (b == 3 || b == 4 || b == 5) {
                    f5 = f16;
                } else {
                    i5 = i6;
                }
                float f20 = V;
                Bitmap a = lgdVar2.a();
                if (a != null) {
                    if (f20 >= 1.0f) {
                        canvas2.save();
                        canvas2.rotate(kgdVar2.a, f15, f5);
                        Paint paint5 = paint2;
                        mgdVar.u(canvas2, lgdVar2, f15, (cn.M(5.0f) * f17) + cn.M(1.5f) + f5, xyb.A(f17, 0.04f, 1.0f, f20), f17, 0.0f, 1.0f);
                        canvas.restore();
                        float l2 = Utilities.l(lgdVar2.m.a);
                        if (lgdVar2.H == 4 && lgdVar2.W > f4 && mgdVar.j(lgdVar2) != null) {
                            float l3 = Utilities.l((lgdVar2.W - f4) / f);
                            float f21 = (1.0f - ((3.0f - (l3 * f3)) * (l3 * l3))) * 0.45f;
                            float l4 = (1.0f - (Utilities.l(-lgdVar2.V) * f4)) * 0.55f;
                            if (l2 < 1.0f) {
                                paint5.setAlpha((int) ((1.0f - l2) * 255.0f));
                                i2 = size;
                                paint = paint5;
                                f7 = f20;
                                arrayList = H;
                                rectF = rectF2;
                                f6 = f5;
                                lgdVar = lgdVar2;
                                mgdVar.r(canvas, lgdVar2.v, f15, f6, f7, f21, l4, kgdVar2.a, lgdVar2.U, lgdVar2.V);
                            } else {
                                f6 = f5;
                                i2 = size;
                                f7 = f20;
                                lgdVar = lgdVar2;
                                paint = paint5;
                                arrayList = H;
                                rectF = rectF2;
                            }
                            if (l2 > f2) {
                                paint.setAlpha((int) (l2 * 255.0f));
                                canvas2 = canvas;
                                r(canvas2, a, f15, f6, f7, f21, l4, kgdVar2.a, lgdVar.U, lgdVar.V);
                            } else {
                                canvas2 = canvas;
                            }
                            paint.setAlpha(255);
                        } else {
                            float f22 = f5;
                            i2 = size;
                            paint = paint5;
                            arrayList = H;
                            canvas2 = canvas;
                            rectF = rectF2;
                            canvas2.save();
                            canvas2.rotate(kgdVar2.a, f15, f22);
                            float f23 = f20 / f3;
                            rectF.set(f15 - f23, f22 - f23, f15 + f23, f23 + f22);
                            if (l2 < 1.0f) {
                                paint.setAlpha((int) ((1.0f - l2) * 255.0f));
                                rect = null;
                                canvas2.drawBitmap(lgdVar2.v, (Rect) null, rectF, paint);
                            } else {
                                rect = null;
                            }
                            if (l2 > f2) {
                                paint.setAlpha((int) (l2 * 255.0f));
                                canvas2.drawBitmap(a, rect, rectF, paint);
                            }
                            paint.setAlpha(255);
                            canvas2.restore();
                        }
                        rectF2 = rectF;
                        paint2 = paint;
                        i5 = i6;
                        H = arrayList;
                        size = i2;
                        mgdVar = this;
                    }
                } else {
                    mgdVar = this;
                }
                i5 = i6;
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h0();
    }

    public final void p() {
        cn.F2(this.A1);
        cn.F2(this.B1);
        this.B1 = null;
        this.A1 = null;
        P();
        cn.r(this.k1);
        this.l0 = null;
        this.e1 = true;
        if (this.h1) {
            R();
        }
        this.i0.y(false);
        removeCallbacks(this.I1);
        removeCallbacks(this.E1);
        removeCallbacks(this.F1);
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
        for (lgd lgdVar : this.f.values()) {
            lgdVar.c.J();
            lgdVar.d.J();
        }
        this.h.clear();
    }

    public final void q(defpackage.lgd r12, float r13, float r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgd.q(lgd, float, float):void");
    }

    public final void r(Canvas canvas, Bitmap bitmap, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9;
        float f10;
        float f11 = f3;
        float f12 = (f11 * f4) + ((-f11) / 2.0f);
        float f13 = 0.3f * f11;
        float f14 = 3.2f * f11;
        float f15 = 0.72f * f5;
        float f16 = f13 * f15;
        double d = f6;
        float cos = (float) Math.cos(Math.toRadians(d));
        float sin = (float) Math.sin(Math.toRadians(d));
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i <= 14) {
                int i3 = 0;
                for (int i4 = 14; i3 <= i4; i4 = 14) {
                    float f17 = ((i3 / 14.0f) - 0.5f) * f11;
                    float f18 = ((i / 14.0f) - 0.5f) * f11;
                    float f19 = (f17 * cos) - (f18 * sin);
                    float f20 = (f18 * cos) + (f17 * sin);
                    float f21 = (f20 * f8) + (f19 * f7);
                    float f22 = (f20 * f7) + ((-f19) * f8);
                    float f23 = f12 - f21;
                    float f24 = 0.0f;
                    float f25 = 1.0f;
                    if (f23 > 0.0f) {
                        float min = Math.min(f15, f23 / f13);
                        float max = Math.max(0.0f, f23 - f16);
                        f9 = f13;
                        f10 = f12;
                        double d2 = min;
                        float sin2 = (f10 - (((float) Math.sin(d2)) * f9)) - (((float) Math.cos(d2)) * max);
                        float sin3 = (max * ((float) Math.sin(d2))) + ((1.0f - ((float) Math.cos(d2))) * f9);
                        f25 = (((float) Math.cos(d2)) * 0.38f) + 0.62f;
                        f21 = sin2;
                        f24 = sin3;
                    } else {
                        f9 = f13;
                        f10 = f12;
                    }
                    float f26 = f14 / (f14 - f24);
                    int i5 = i2 << 1;
                    float[] fArr = this.N;
                    fArr[i5] = (((f21 * f7) - (f22 * f8)) * f26) + f;
                    fArr[i5 + 1] = ds1.g(f22, f7, f21 * f8, f26, f2) - (f24 * 0.15f);
                    int i6 = (int) (255.0f * f25);
                    this.O[i2] = Color.rgb(i6, i6, i6);
                    i3++;
                    f11 = f3;
                    i2++;
                    f12 = f10;
                    f13 = f9;
                }
                i++;
                f11 = f3;
                f12 = f12;
            } else {
                canvas.drawBitmapMesh(bitmap, 14, 14, this.N, 0, this.O, 0, this.y);
                return;
            }
        }
    }

    public final void s(Canvas canvas) {
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        RectF rectF4;
        RectF rectF5;
        ved vedVar;
        Paint paint;
        RectF rectF6;
        int i2;
        mgd mgdVar;
        Canvas canvas2;
        int i3;
        int i4;
        float f7;
        mgd mgdVar2 = this;
        Canvas canvas3 = canvas;
        if (mgdVar2.c1 > 0.0f) {
            Paint paint2 = mgdVar2.y;
            paint2.setShader(null);
            paint2.setColorFilter(null);
            ArrayList arrayList = mgdVar2.W;
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                f = 0.4f;
                i = -1;
                f2 = 1.0f;
                if (i5 >= size) {
                    break;
                }
                Object obj = arrayList.get(i5);
                i5++;
                jgd jgdVar = (jgd) obj;
                float f8 = jgdVar.h / jgdVar.f;
                if (f8 < 0.1f) {
                    f7 = f8 / 0.1f;
                } else {
                    float f9 = 1.0f - ((f8 - 0.1f) / 0.9f);
                    f7 = f9 * f9;
                }
                float A = xyb.A(f7, 0.4f, 0.6f, jgdVar.e);
                paint2.setColor(-1);
                paint2.setAlpha((int) (Utilities.l(f7) * 130.0f));
                canvas3.save();
                canvas3.translate(jgdVar.a, jgdVar.b);
                canvas3.rotate(jgdVar.g);
                mgdVar2.a0.rewind();
                float f10 = -A;
                float f11 = f10 * 2.0f;
                mgdVar2.a0.moveTo(0.0f, f11);
                float f12 = A * 0.35f;
                float f13 = f10 * 0.35f;
                mgdVar2.a0.lineTo(f12, f13);
                float f14 = A * 2.0f;
                mgdVar2.a0.lineTo(f14, 0.0f);
                mgdVar2.a0.lineTo(f12, f12);
                mgdVar2.a0.lineTo(0.0f, f14);
                mgdVar2.a0.lineTo(f13, f12);
                mgdVar2.a0.lineTo(f11, 0.0f);
                mgdVar2.a0.lineTo(f13, f13);
                mgdVar2.a0.close();
                canvas3.drawPath(mgdVar2.a0, paint2);
                canvas3.restore();
            }
            paint2.setAlpha(255);
            ArrayList arrayList2 = mgdVar2.n;
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                igd igdVar = (igd) obj2;
                float l = f2 - Utilities.l(igdVar.c / 0.42f);
                float f15 = ds1.f(l, l, l, f2);
                Paint paint3 = mgdVar2.J;
                paint3.setColor(i);
                paint3.setAlpha((int) (l * 90.0f));
                paint3.setStrokeWidth(cn.M(2.4f) * l);
                canvas3.drawCircle(igdVar.a, igdVar.b, xyb.A(f15, 0.43f, 0.42f, mgdVar2.V()), paint3);
                f = f;
                i = -1;
                f2 = 1.0f;
            }
            float f16 = f;
            float l2 = Utilities.l(mgdVar2.u1.a);
            if (l2 >= 0.01f && mgdVar2.D()) {
                Paint paint4 = mgdVar2.w1;
                paint4.setAlpha((int) (22.0f * l2));
                canvas3.drawPath(mgdVar2.y1, paint4);
                float M = cn.M(6.0f);
                float M2 = cn.M(4.5f);
                float f17 = M + M2;
                DashPathEffect dashPathEffect = new DashPathEffect(new float[]{M, M2}, f17 - ((mgdVar2.r1 * cn.M(18.0f)) % f17));
                Paint paint5 = mgdVar2.v1;
                paint5.setPathEffect(dashPathEffect);
                paint5.setStrokeWidth(cn.M(3.2f));
                paint5.setColor(Color.argb((int) (40.0f * l2), 0, 18, 48));
                canvas3.drawPath(mgdVar2.y1, paint5);
                paint5.setStrokeWidth(cn.M(1.8f));
                paint5.setColor(Color.argb((int) (l2 * 180.0f), 255, 255, 255));
                canvas3.drawPath(mgdVar2.y1, paint5);
            }
            float A2 = y50.A(mgdVar2.e0, 0.6f, mgdVar2.f0, 10.0f);
            Matrix matrix = mgdVar2.d0;
            matrix.setScale(mgdVar2.c1 * 1.5f, 1.0f);
            matrix.postRotate(-24.0f);
            float f18 = mgdVar2.c1;
            matrix.postTranslate(y50.y(A2, f18, 0.45f, (-f18) * 0.25f), 0.0f);
            mgdVar2.c0.setLocalMatrix(matrix);
            ved vedVar2 = mgdVar2.c;
            ArrayList<RectF> stickerObstacles = vedVar2.getStickerObstacles();
            RectF rectF7 = stickerObstacles.get(0);
            RectF rectF8 = stickerObstacles.get(1);
            RectF rectF9 = stickerObstacles.get(2);
            RectF rectF10 = stickerObstacles.get(3);
            RectF rectF11 = stickerObstacles.get(4);
            RectF rectF12 = stickerObstacles.get(5);
            ArrayList H = mgdVar2.H();
            int size3 = H.size();
            int i7 = 0;
            float f19 = 0.0f;
            float f20 = 0.0f;
            float f21 = 0.0f;
            float f22 = 0.0f;
            while (i7 < size3) {
                int i8 = i7 + 1;
                lgd lgdVar = (lgd) H.get(i7);
                byte b = lgdVar.H;
                kgd kgdVar = lgdVar.f;
                ArrayList arrayList3 = H;
                kgd kgdVar2 = lgdVar.e;
                ved vedVar3 = vedVar2;
                kgd kgdVar3 = lgdVar.j;
                int i9 = size3;
                kgd kgdVar4 = lgdVar.i;
                Paint paint6 = paint2;
                kgd kgdVar5 = lgdVar.k;
                kgd kgdVar6 = lgdVar.p;
                if (b != 2 && (b != 1 || (lgdVar.O && kgdVar3.a > 0.3f))) {
                    rectF2 = rectF12;
                    rectF3 = rectF8;
                    rectF = rectF9;
                    rectF4 = rectF10;
                    rectF5 = rectF11;
                    rectF6 = rectF7;
                    vedVar = vedVar3;
                    paint = paint6;
                    mgdVar = mgdVar2;
                    canvas2 = canvas;
                } else {
                    Bitmap a = lgdVar.a();
                    float f23 = lgdVar.l.a;
                    float l3 = Utilities.l(lgdVar.r.a);
                    rectF = rectF9;
                    rectF2 = rectF12;
                    float A3 = xyb.A(l3, 0.2f, 0.8f, (((1.0f - (lgdVar.q.a * 0.9f)) * 0.04f * f23) + 1.0f) * mgdVar2.V() * lgdVar.g.a * lgdVar.h.a);
                    if (a != null && A3 >= 1.0f) {
                        float max = Math.max(kgdVar3.a, 0.7f * f23);
                        float M3 = (cn.M(9.0f) * max) + cn.M(1.5f);
                        RectF rectF13 = rectF8;
                        float sin = ((float) Math.sin(Math.toRadians(mgdVar2.f0))) * M3 * 2.2f;
                        float sin2 = ((float) Math.sin(Math.toRadians(mgdVar2.e0))) * M3 * 2.2f;
                        float f24 = kgdVar2.a + lgdVar.n.a + sin;
                        float M4 = ((kgdVar.a + lgdVar.o.a) + sin2) - (cn.M(4.0f) * max);
                        float f25 = kgdVar2.a - (sin * 0.3f);
                        float f26 = (M3 * 0.22f) + (kgdVar.a - (sin2 * 0.3f));
                        float l4 = Utilities.l((f23 * 1.5f) + (3.0f * max) + kgdVar6.a + kgdVar5.a);
                        RectF rectF14 = mgdVar2.J1;
                        rectF14.set(Math.min(f24, f25) - A3, Math.min(M4, f26) - A3, Math.max(f24, f25) + A3, Math.max(M4, f26) + A3);
                        boolean intersects = RectF.intersects(rectF14, rectF10);
                        float f27 = A3 * f16;
                        rectF4 = rectF10;
                        RectF rectF15 = mgdVar2.L;
                        rectF15.set(f24 - f27, M4 - f27, f24 + f27, M4 + f27);
                        f19 = Math.max(f19, Math.max(n(rectF15, rectF7), n(rectF15, rectF11)) * l3);
                        f20 = Math.max(f20, n(rectF15, rectF13) * l3);
                        f21 = Math.max(f21, n(rectF15, rectF2) * l3);
                        f22 = Math.max(f22, n(rectF15, rectF) * l3);
                        if (intersects) {
                            i2 = canvas.saveLayer(rectF14, null);
                        } else {
                            i2 = -1;
                        }
                        canvas.save();
                        canvas.rotate(kgdVar4.a, f25, f26);
                        rectF3 = rectF13;
                        float f28 = kgdVar6.a;
                        rectF2 = rectF2;
                        rectF5 = rectF11;
                        int i10 = i2;
                        u(canvas, lgdVar, f25, f26, xyb.A(f28, 0.07f, (0.08f * max) + 0.97f, A3), Math.max(max, kgdVar5.a * 0.5f), kgdVar6.a, l4 * l3);
                        canvas.restore();
                        float f29 = f24 - A3;
                        float f30 = M4 - A3;
                        float f31 = f24 + A3;
                        float f32 = M4 + A3;
                        int saveLayer = canvas.saveLayer(f29, f30, f31, f32, null);
                        paint6.setAlpha((int) (l3 * 255.0f));
                        float f33 = kgdVar5.a;
                        if (f33 > 0.004f) {
                            paint = paint6;
                            vedVar = vedVar3;
                            rectF6 = rectF7;
                            r(canvas, a, f24, M4, A3, f33, 1.0f, kgdVar4.a, lgdVar.U, lgdVar.V);
                            mgdVar = this;
                            canvas2 = canvas;
                            i3 = saveLayer;
                            i4 = i10;
                        } else {
                            mgdVar = this;
                            canvas2 = canvas;
                            paint = paint6;
                            i3 = saveLayer;
                            i4 = i10;
                            vedVar = vedVar3;
                            rectF6 = rectF7;
                            canvas2.save();
                            canvas2.rotate(kgdVar4.a, f24, M4);
                            float f34 = A3 / 2.0f;
                            rectF15.set(f24 - f34, M4 - f34, f24 + f34, f34 + M4);
                            canvas2.drawBitmap(a, (Rect) null, rectF15, paint);
                            canvas2.restore();
                        }
                        paint.setAlpha(255);
                        canvas2.drawRect(f29, f30, f31, f32, mgdVar.b0);
                        canvas2.restoreToCount(i3);
                        if (intersects) {
                            if (intersects) {
                                vedVar.h(mgdVar.c1, mgdVar.d1, mgdVar.M);
                                canvas2.drawPath(mgdVar.M, mgdVar.K1);
                            }
                            canvas2.restoreToCount(i4);
                        }
                    } else {
                        rectF3 = rectF8;
                        rectF4 = rectF10;
                        rectF5 = rectF11;
                        vedVar = vedVar3;
                        paint = paint6;
                        rectF6 = rectF7;
                        canvas3 = canvas;
                        f22 = f22;
                        mgdVar2 = mgdVar2;
                        f20 = f20;
                        vedVar2 = vedVar;
                        paint2 = paint;
                        rectF11 = rectF5;
                        rectF7 = rectF6;
                        i7 = i8;
                        H = arrayList3;
                        size3 = i9;
                        rectF9 = rectF;
                        rectF12 = rectF2;
                        rectF8 = rectF3;
                        rectF10 = rectF4;
                    }
                }
                canvas3 = canvas2;
                mgdVar2 = mgdVar;
                vedVar2 = vedVar;
                paint2 = paint;
                rectF11 = rectF5;
                rectF7 = rectF6;
                i7 = i8;
                H = arrayList3;
                size3 = i9;
                rectF9 = rectF;
                rectF12 = rectF2;
                rectF8 = rectF3;
                rectF10 = rectF4;
            }
            mgd mgdVar3 = mgdVar2;
            Canvas canvas4 = canvas3;
            ved vedVar4 = vedVar2;
            float f35 = f20;
            float f36 = f22;
            lgd lgdVar2 = mgdVar3.l0;
            if (lgdVar2 != null && lgdVar2.H == 2) {
                float f37 = lgdVar2.e.a + lgdVar2.n.a;
                float f38 = lgdVar2.f.a + lgdVar2.o.a;
                float Q = (mgdVar3.Q(lgdVar2) * 0.5f) + cn.M(9.0f);
                Paint paint7 = mgdVar3.n0;
                paint7.setColor(-1);
                Paint.Style style = Paint.Style.STROKE;
                paint7.setStyle(style);
                paint7.setStrokeCap(Paint.Cap.ROUND);
                paint7.setStrokeWidth(cn.M(2.0f));
                if (paint7.getPathEffect() == null) {
                    paint7.setPathEffect(new DashPathEffect(new float[]{cn.M(10.0f), cn.M(10.0f)}, 0.5f));
                }
                paint7.setShadowLayer(cn.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint8 = mgdVar3.p0;
                f3 = f36;
                paint8.setColor(-1);
                paint8.setStyle(style);
                paint8.setStrokeWidth(cn.M(2.66f));
                paint8.setShadowLayer(cn.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint9 = mgdVar3.o0;
                paint9.setColor(-15033089);
                canvas4.save();
                canvas4.rotate(lgdVar2.i.a, f37, f38);
                float f39 = f37 - Q;
                float f40 = f38 - Q;
                float f41 = f37 + Q;
                float f42 = f38 + Q;
                f4 = f35;
                f5 = f21;
                canvas4.drawArc(f39, f40, f41, f42, 0.0f, 180.0f, false, paint7);
                canvas.drawArc(f39, f40, f41, f42, 180.0f, 180.0f, false, paint7);
                for (int i11 = -1; i11 <= 1; i11 += 2) {
                    float f43 = (i11 * Q) + f37;
                    canvas.drawCircle(f43, f38, cn.M(5.66f), paint8);
                    canvas.drawCircle(f43, f38, cn.M(4.66f), paint9);
                }
                canvas.restore();
            } else {
                f3 = f36;
                f4 = f35;
                f5 = f21;
            }
            sed sedVar = vedVar4.R;
            float round = Math.round(f3 * 20.0f) / 20.0f;
            if (round != vedVar4.N) {
                vedVar4.N = round;
                vedVar4.L.invalidate();
            }
            if (Math.max(f5, f19) > 0.0f) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            if (f6 != vedVar4.h) {
                vedVar4.h = f6;
                sedVar.invalidate();
            }
            float round2 = Math.round(f19 * 20.0f) / 20.0f;
            float round3 = Math.round(f4 * 20.0f) / 20.0f;
            if (round2 != vedVar4.i0) {
                vedVar4.i0 = round2;
                sedVar.invalidate();
                vedVar4.S.invalidate();
            }
            if (round3 != vedVar4.j0) {
                vedVar4.j0 = round3;
                vedVar4.K.invalidate();
            }
        }
    }

    public final void t(Canvas canvas, lgd lgdVar, float f, float f2, boolean z) {
        float f3;
        ImageReceiver imageReceiver = lgdVar.d;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = lgdVar.t;
        Bitmap m = imageReceiver.m();
        if (m != null && stargiftattributebackdrop != null) {
            canvas.save();
            Path path = this.M;
            float f4 = this.c1;
            float f5 = this.d1;
            path.rewind();
            float f6 = 0.15f;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(0.0f, 0.0f, f4, f5, (f4 * 0.15f) / 2.0f, (f5 * 0.15f) / 1.212122f, direction);
            canvas.clipPath(this.M);
            this.c.h(this.c1, this.d1, this.M);
            canvas.clipPath(this.M, Region.Op.DIFFERENCE);
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            if (i >= 0 && !z) {
                this.M.rewind();
                this.M.addCircle(this.Z0 * this.c1, this.a1 * this.d1, f2, direction);
                canvas.clipPath(this.M);
            }
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(stargiftattributebackdrop.pattern_color | (-16777216), PorterDuff.Mode.SRC_IN);
            Paint paint = this.y;
            paint.setColorFilter(porterDuffColorFilter);
            float f7 = this.c1 / 336.0f;
            float f8 = this.d1 / 205.0f;
            int i2 = 16;
            int i3 = 0;
            int i4 = 16;
            while (i4 < 336) {
                int i5 = ((i3 % 2) * 18) + i2;
                while (i5 < 205) {
                    float f9 = i4 * f7;
                    float f10 = i5 * f8;
                    float f11 = f6;
                    float f12 = f7 * 12.0f;
                    float l = Utilities.l(Math.min(Math.min(i4, 336 - i4), Math.min(i5, 205 - i5)) / 48.0f);
                    int i6 = i;
                    float B = f * f11 * xyb.B(l, 2.0f, 3.0f, l * l);
                    if (i6 >= 0) {
                        float l2 = Utilities.l((f2 - Utilities.t(f9, f10, this.Z0 * this.c1, this.a1 * this.d1)) / cn.M(120.0f));
                        if (z) {
                            f12 = xyb.B(l2, 0.8f, 1.0f, f12);
                            B *= 1.0f - Utilities.l(l2 * 1.6f);
                        } else {
                            f3 = f9;
                            f12 *= (((((float) Math.sin(l2 * 3.141592653589793d)) * 0.28f) + l2) * 0.8f) + 0.2f;
                            B *= Utilities.l(l2 * 1.6f);
                            paint.setAlpha((int) (B * 255.0f));
                            float f13 = f12 / 2.0f;
                            RectF rectF = this.L;
                            rectF.set(f3 - f13, f10 - f13, f3 + f13, f10 + f13);
                            canvas.drawBitmap(m, (Rect) null, rectF, paint);
                            i5 += 37;
                            f6 = f11;
                            i = i6;
                        }
                    }
                    f3 = f9;
                    paint.setAlpha((int) (B * 255.0f));
                    float f132 = f12 / 2.0f;
                    RectF rectF2 = this.L;
                    rectF2.set(f3 - f132, f10 - f132, f3 + f132, f10 + f132);
                    canvas.drawBitmap(m, (Rect) null, rectF2, paint);
                    i5 += 37;
                    f6 = f11;
                    i = i6;
                }
                i4 += 33;
                i3++;
                i2 = 16;
            }
            paint.setColorFilter(null);
            paint.setAlpha(255);
            canvas.restore();
        }
    }

    public final void u(Canvas canvas, lgd lgdVar, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 > 0.01f && lgdVar.w != null) {
            float f7 = (((0.05f * f4) + 1.0f) * ((f3 * 176.0f) / 128.0f)) / 2.0f;
            float f8 = f - f7;
            float f9 = f2 - f7;
            float f10 = f + f7;
            float f11 = f2 + f7;
            RectF rectF = this.L;
            rectF.set(f8, f9, f10, f11);
            Paint paint = this.y;
            int alpha = paint.getAlpha();
            paint.setColor(-16044452);
            float l = Utilities.l(lgdVar.m.a);
            paint.setAlpha((int) (l * Utilities.l((f5 * 0.12f) + (f4 * (-0.049999997f)) + 0.16f) * 255.0f * f6));
            canvas.drawBitmap(lgdVar.w, (Rect) null, rectF, paint);
            paint.setColor(-1);
            paint.setAlpha(alpha);
        }
    }

    public final lgd w(TL_wallet.nftItem nftitem) {
        String str = nftitem.address;
        LinkedHashMap linkedHashMap = this.f;
        lgd lgdVar = (lgd) linkedHashMap.get(str);
        if (lgdVar == null) {
            lgdVar = new lgd(this, nftitem);
            linkedHashMap.put(nftitem.address, lgdVar);
        }
        lgdVar.b = nftitem;
        return lgdVar;
    }

    public final void x(float r19, float r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgd.x(float, float, boolean):void");
    }

    public final float[] y(lgd lgdVar, float f, float f2, boolean z) {
        boolean z2;
        float f3;
        float f4;
        float f5;
        ArrayList arrayList;
        float min;
        float f6;
        float f7;
        if (!z) {
            lgdVar.N = false;
            return new float[]{f, f2, lgdVar.h.b};
        }
        ArrayList<RectF> stickerObstacles = this.c.getStickerObstacles();
        float f8 = this.c1 * 0.012f;
        int size = stickerObstacles.size();
        int i = 0;
        while (i < size) {
            RectF rectF = stickerObstacles.get(i);
            i++;
            float f9 = -f8;
            rectF.inset(f9, f9);
        }
        stickerObstacles.get(2).left -= this.c1 * 0.035f;
        float M = cn.M(32.0f) / V();
        float f10 = lgdVar.h.b;
        lgdVar.N = false;
        ArrayList arrayList2 = new ArrayList();
        for (lgd lgdVar2 : this.f.values()) {
            if (lgdVar2 != lgdVar && lgdVar2.b()) {
                arrayList2.add(lgdVar2);
            }
        }
        if (!Float.isNaN(f) && !Float.isNaN(f2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && lgdVar == this.o1 && this.q1 != null && arrayList2.isEmpty()) {
            return (float[]) this.q1.clone();
        }
        if (!z2) {
            f3 = this.c1 * 0.6f;
            f4 = this.d1 * 0.68f;
        } else {
            f3 = f;
            f4 = f2;
        }
        Random random = new Random((System.nanoTime() / 400000000) + (arrayList2.size() * 31) + (lgdVar.a.hashCode() * 7919));
        float f11 = j19.f(random, 0.04f, 0.05f);
        float f12 = 0.5f;
        float nextFloat = (((random.nextFloat() - 0.5f) * 0.08f) + 0.5f) * this.c1;
        float nextFloat2 = this.d1 * (((random.nextFloat() - 0.5f) * 0.08f) + 0.55f);
        float V = V() * M * 0.5f;
        float f13 = -3.4028235E38f;
        float[] fArr = null;
        float f14 = V;
        while (f14 <= this.d1 - V) {
            float f15 = f12;
            float f16 = V;
            while (true) {
                float f17 = this.c1;
                if (f16 <= f17 - V) {
                    float min2 = Math.min(Math.min(f16, f17 - f16), Math.min(f14, this.d1 - f14));
                    float f18 = f11;
                    float min3 = Math.min(Math.max(0.74f, 1.0f - (arrayList2.size() * f11)) * f10, min2 / (V() * f15));
                    int size2 = stickerObstacles.size();
                    float f19 = M;
                    float f20 = f10;
                    int i2 = 0;
                    float f21 = Float.MAX_VALUE;
                    while (i2 < size2) {
                        ArrayList<RectF> arrayList3 = stickerObstacles;
                        RectF rectF2 = stickerObstacles.get(i2);
                        f21 = Math.min(f21, Utilities.t(f16, f14, Math.max(rectF2.left, Math.min(rectF2.right, f16)), Math.max(rectF2.top, Math.min(rectF2.bottom, f14))));
                        i2++;
                        stickerObstacles = arrayList3;
                        z2 = z2;
                    }
                    ArrayList<RectF> arrayList4 = stickerObstacles;
                    boolean z3 = z2;
                    float min4 = Math.min(min3, f21 / (V() * 0.44f));
                    int i3 = 0;
                    for (int size3 = arrayList2.size(); i3 < size3; size3 = size3) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        lgd lgdVar3 = (lgd) obj;
                        min4 = Math.min(min4, (Utilities.t(f16, f14, lgdVar3.e.b, lgdVar3.f.b) / (V() * 0.29f)) - lgdVar3.h.b);
                    }
                    float l = ((Utilities.l((min2 - ((V() * f15) * min4)) / cn.M(14.0f)) * 0.1f) + 0.9f) * min4;
                    if (l < f19) {
                        arrayList = arrayList2;
                    } else {
                        if (arrayList2.isEmpty()) {
                            float f22 = this.c1 * 0.6f;
                            float z4 = rl4.z(f3, f22, 0.2f, f22);
                            float f23 = this.d1 * 0.68f;
                            f7 = (random.nextFloat() * cn.M(5.0f)) + (V() * 1.1f * l) + (Utilities.t(f16, f14, z4, rl4.z(f4, f23, 0.2f, f23)) * (-0.45f));
                            f5 = l;
                            arrayList = arrayList2;
                        } else {
                            float f24 = f14 * l * l;
                            float f25 = l * l;
                            int size4 = arrayList2.size();
                            float f26 = f16 * l * l;
                            int i4 = 0;
                            float f27 = Float.MAX_VALUE;
                            float f28 = 0.0f;
                            while (i4 < size4) {
                                Object obj2 = arrayList2.get(i4);
                                int i5 = i4 + 1;
                                lgd lgdVar4 = (lgd) obj2;
                                float f29 = l;
                                kgd kgdVar = lgdVar4.e;
                                int i6 = size4;
                                kgd kgdVar2 = lgdVar4.h;
                                ArrayList arrayList5 = arrayList2;
                                kgd kgdVar3 = lgdVar4.f;
                                f27 = Math.min(f27, Utilities.t(f16, f14, kgdVar.b, kgdVar3.b) - ((kgdVar2.b + f29) * (V() * 0.4f)));
                                float f30 = kgdVar2.b;
                                float f31 = f30 * f30;
                                float f32 = lgdVar4.e.b;
                                f26 = (f32 * f31) + f26;
                                f24 = (kgdVar3.b * f31) + f24;
                                f25 += f31;
                                f28 = Math.max(0.0f, 1.0f - (Math.abs(kgdVar3.b - f14) / (V() * 0.12f))) + Math.max(0.0f, 1.0f - (Math.abs(f32 - f16) / (V() * 0.12f))) + f28;
                                l = f29;
                                i4 = i5;
                                size4 = i6;
                                arrayList2 = arrayList5;
                            }
                            f5 = l;
                            arrayList = arrayList2;
                            float f33 = f24;
                            if (f27 < 0.0f) {
                                min = f27 * 2.5f;
                            } else {
                                min = Math.min(f27, V() * 0.3f);
                            }
                            float nextFloat3 = (random.nextFloat() * cn.M(10.0f)) + (((((Math.min(Math.min(min2, f21), V()) * 0.2f) + ((V() * (f5 * 0.9f)) + (min * 1.2f))) - (Utilities.t(f26 / f25, f33 / f25, nextFloat, nextFloat2) * 0.35f)) - ((V() * f28) * 0.08f)) - (Utilities.t(f16, f14, this.c1 * f15, this.d1 * 0.55f) * 0.04f));
                            if (z3) {
                                f6 = Utilities.t(f16, f14, f3, f4) * 0.04f;
                            } else {
                                f6 = 0.0f;
                            }
                            f7 = nextFloat3 - f6;
                        }
                        if (f7 > f13) {
                            f13 = f7;
                            fArr = new float[]{f16, f14, f5};
                        }
                    }
                    f16 += cn.M(5.0f);
                    f11 = f18;
                    M = f19;
                    f10 = f20;
                    stickerObstacles = arrayList4;
                    z2 = z3;
                    arrayList2 = arrayList;
                }
            }
            f14 += cn.M(5.0f);
            f12 = f15;
            f11 = f11;
        }
        return fArr;
    }
}
