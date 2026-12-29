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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class auf extends View {
    public static final int M1 = 0;
    public float A0;
    public an5 A1;
    public float B0;
    public an5 B1;
    public float C0;
    public final le C1;
    public float D0;
    public final ec D1;
    public float E0;
    public final qtf E1;
    public float F0;
    public final qtf F1;
    public float G0;
    public long G1;
    public final Paint H;
    public float H0;
    public boolean H1;
    public final RectF I;
    public float I0;
    public final vtf I1;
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
    public final utf P;
    public boolean P0;
    public final ttf Q;
    public long Q0;
    public final ytf R;
    public long R0;
    public final ytf S;
    public VelocityTracker S0;
    public final ytf T;
    public String T0;
    public final ytf U;
    public String U0;
    public final ytf V;
    public long V0;
    public final ArrayList W;
    public ztf W0;
    public ztf X0;
    public float Y0;
    public float Z0;
    public final e a;
    private final Path a0;
    public float a1;
    public final boolean b;
    public final Paint b0;
    public boolean b1;
    public final isf c;
    public final LinearGradient c0;
    public float c1;
    public final uk9 d;
    public final Matrix d0;
    public float d1;
    public final SharedPreferences e;
    public float e0;
    public boolean e1;
    public final LinkedHashMap f;
    public float f0;
    public TL_wallet.card f1;
    public final ytf g0;
    public String g1;
    public final ArrayList h;
    public final Paint h0;
    public boolean h1;
    public final ic9 i0;
    public boolean i1;
    public boolean j0;
    public int j1;
    public ztf k0;
    public final qtf k1;
    public ztf l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public final ArrayList n;
    public final Paint n0;
    public boolean n1;
    public final Paint o0;
    public ztf o1;
    public final Paint p0;
    public otf p1;
    public boolean q0;
    public float[] q1;
    public final Matrix r;
    public boolean r0;
    public float r1;
    public final Matrix s;
    public boolean s0;
    public final float[] s1;
    public boolean t0;
    public final ytf t1;
    public boolean u0;
    public final ytf u1;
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

    public auf(e eVar, isf isfVar, uk9 uk9Var, TL_wallet.card cardVar) {
        super(eVar.getContext());
        SharedPreferences sharedPreferences;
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
        this.R = new ytf(0.0f, 260.0f, 0.78f);
        this.S = new ytf(0.0f, 420.0f, 0.72f);
        this.T = new ytf(1.0f, 420.0f, 0.38f);
        this.U = new ytf(0.0f, 170.0f, 0.42f);
        this.V = new ytf(0.0f, 170.0f, 0.42f);
        this.W = new ArrayList();
        this.a0 = new Path();
        Paint paint3 = new Paint(1);
        this.b0 = paint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, 16777215, 352321535, 16777215, 16777215}, new float[]{0.0f, 0.36f, 0.5f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.c0 = linearGradient;
        this.d0 = new Matrix();
        this.g0 = new ytf(0.0f, 120.0f, 1.0f);
        this.h0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new Paint(1);
        this.Y0 = 1.0f;
        this.Z0 = 0.5f;
        this.a1 = 0.5f;
        this.k1 = new qtf(this, (byte) 1);
        this.s1 = new float[3];
        this.t1 = new ytf(0.0f, 260.0f, 1.0f);
        this.u1 = new ytf(0.0f, 220.0f, 1.0f);
        Paint paint4 = new Paint(1);
        this.v1 = paint4;
        Paint paint5 = new Paint(1);
        this.w1 = paint5;
        this.x1 = new Matrix();
        this.y1 = new Path();
        this.z1 = new RectF();
        this.C1 = new le(this, (byte) 3);
        this.D1 = new ec(this, (byte) 15);
        this.E1 = new qtf(this, (byte) 2);
        this.F1 = new qtf(this, (byte) 3);
        this.I1 = new vtf(this);
        this.J1 = new RectF();
        Paint paint6 = new Paint(1);
        this.K1 = paint6;
        paint6.setColor(-16777216);
        paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.L1 = new Rect();
        this.a = eVar;
        boolean z = cardVar != null;
        this.b = z;
        ic9 ic9Var = new ic9(2131624373, nm.M(42.0f), nm.M(42.0f), true, null);
        this.i0 = ic9Var;
        ic9Var.N(this);
        this.c = isfVar;
        this.d = uk9Var;
        paint3.setShader(linearGradient);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        if (z) {
            sharedPreferences = null;
        } else {
            sharedPreferences = getContext().getSharedPreferences("wallet_card_stickers_" + eVar.getCurrentAccount() + "_" + c.F(eVar.getCurrentAccount()).A(), 0);
        }
        this.e = sharedPreferences;
        this.T0 = z ? null : sharedPreferences.getString("style", null);
        this.l1 = (z || mk7.g1().getBoolean("walletcardstickerhint", false)) ? false : true;
        Paint.Style style = Paint.Style.STROKE;
        paint4.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint4.setStrokeCap(cap);
        paint4.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(-1);
        setImportantForAccessibility(2);
        setTranslationZ(nm.M(24.0f));
        paint.setStyle(style);
        paint.setStrokeCap(cap);
        paint2.setTypeface(nm.o());
        ttf ttfVar = new ttf(this, getContext());
        this.Q = ttfVar;
        utf utfVar = new utf(this, getContext());
        this.P = utfVar;
        ttfVar.setTag(csf.r0);
        isfVar.getFrontFace().addView(ttfVar, 0, euh.c(-1.0f, -1));
        isfVar.getFrontFace().addView(utfVar, isfVar.getStickerLayerIndex(), euh.c(-1.0f, -1));
        if (z) {
            utfVar.addOnLayoutChangeListener(new fm1(this, (byte) 14));
            d(cardVar);
            return;
        }
        int currentAccount = eVar.getCurrentAccount();
        mk7 w1 = mk7.w1(currentAccount);
        long e = t9f.h(currentAccount).e();
        l2d c2 = w1.c2(e);
        if (c2 != null) {
            this.G1 = SystemClock.elapsedRealtime();
            TL_wallet.card cardVar2 = c2.wallet_card;
            d(cardVar2 == null ? new TL_wallet.card() : cardVar2);
            return;
        }
        w1.i3(w1.b2(Long.valueOf(e)), 0, true, new nof(this, (byte) 1));
    }

    public static boolean G(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int lastIndexOf = str.lastIndexOf(45);
        Set set = (Set) mk7.w1(i).r4.G0.g;
        if (set != null) {
            if (lastIndexOf > 0) {
                str = str.substring(0, lastIndexOf);
            }
            if (set.contains(str)) {
                return true;
            }
        }
        return false;
    }

    public static Path I(ztf ztfVar) {
        Bitmap bitmap;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        if (ztfVar != null && ztfVar.F == null && (bitmap = ztfVar.u) != null) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 128, 128, true);
            int[] iArr = new int[16384];
            createScaledBitmap.getPixels(iArr, 0, 128, 0, 0, 128, 128);
            if (createScaledBitmap != ztfVar.u) {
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
                    ztfVar.F = path;
                    return path;
                }
                return null;
            }
            return null;
        } else if (ztfVar == null) {
            return null;
        } else {
            return ztfVar.F;
        }
    }

    public static void K(an5 an5Var, float f, float f2) {
        o(an5Var, 3);
        an5Var.q(0.0f, f - an5Var.getPaddingLeft());
        an5Var.setTranslationY(f2 - an5Var.getLayoutParams().height);
        an5Var.invalidate();
    }

    public static double O(float f) {
        return Math.round(f * 100.0f) / 100.0d;
    }

    public static String U(TL_wallet.card cardVar) {
        String str;
        StringBuilder sb = new StringBuilder();
        ArrayList<tld> arrayList = cardVar.stickers;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                tld tldVar = arrayList.get(i);
                i++;
                tld tldVar2 = tldVar;
                TL_wallet.nftItem nftitem = tldVar2.nft;
                if (nftitem != null) {
                    sb.append(nftitem.address);
                    sb.append(':');
                    sb.append(z(tldVar2.coordinates));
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

    public static boolean b(ztf ztfVar) {
        TL_wallet.nftItem nftitem;
        if (ztfVar != null && (nftitem = ztfVar.b) != null && nftitem.gift != null) {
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
        l2d c2 = mk7.w1(i).c2(t9f.h(i).e());
        if (c2 == null) {
            return;
        }
        c2.wallet_card = cardVar;
        cn7.c0(i).r2(c2, false);
    }

    public static float n(RectF rectF, RectF rectF2) {
        float min = Math.min(rectF.right, rectF2.right) - Math.max(rectF.left, rectF2.left);
        float min2 = Math.min(rectF.bottom, rectF2.bottom) - Math.max(rectF.top, rectF2.top);
        if (min <= 0.0f || min2 <= 0.0f || rectF2.width() <= 0.0f || rectF2.height() <= 0.0f) {
            return 0.0f;
        }
        return Utilities.l(((min * min2) / (rectF2.height() * rectF2.width())) * 4.0f);
    }

    public static void o(an5 an5Var, int i) {
        if ((an5Var.getTag() instanceof Integer) && ((Integer) an5Var.getTag()).intValue() == i) {
            return;
        }
        an5Var.setTag(Integer.valueOf(i));
        an5Var.a = i;
        an5Var.q(1.0f, 0.0f);
    }

    public static float v(float f, float f2, float f3) {
        float l = Utilities.l((f - f2) / (f3 - f2));
        return mob.B(l, 2.0f, 3.0f, l * l);
    }

    public static String z(ndc ndcVar) {
        if (ndcVar == null) {
            return "";
        }
        return String.format(Locale.US, "%.2f,%.2f,%.2f,%.2f", Double.valueOf(ndcVar.x), Double.valueOf(ndcVar.y), Double.valueOf(ndcVar.w), Double.valueOf(ndcVar.rotation % 360.0d));
    }

    public final boolean A(otf otfVar) {
        if (otfVar.isShown()) {
            Rect rect = this.L1;
            if (otfVar.getGlobalVisibleRect(rect) && rect.width() >= otfVar.getWidth() - 1 && rect.height() >= otfVar.getHeight() - 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean B() {
        isf isfVar = this.c;
        this.c1 = isfVar.getFrontFace().getWidth();
        float height = isfVar.getFrontFace().getHeight();
        this.d1 = height;
        if (this.c1 > 0.0f && height > 0.0f) {
            Matrix matrix = this.r;
            if (isfVar.g(this, matrix) && matrix.invert(this.s)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final an5 C(int i, boolean z) {
        float f;
        an5 an5Var = new an5(getContext(), 3);
        an5Var.r(true);
        if (z) {
            f = 15.0f;
        } else {
            f = 11.0f;
        }
        an5Var.o(11.0f, 6.0f, f, 7.0f);
        an5Var.j(z);
        an5Var.O = Layout.Alignment.ALIGN_NORMAL;
        an5Var.s(12.0f);
        an5Var.d = -1L;
        String M0 = fj6.M0(i, null);
        an5Var.h = an5.a(M0, an5Var.getTextPaint());
        an5Var.v(M0);
        an5Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        an5Var.setTranslationZ(getTranslationZ() + 1.0f);
        ((ViewGroup) getParent()).addView(an5Var, euh.e(-1, 150, 48));
        return an5Var;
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

    public final void F(ztf ztfVar) {
        float f;
        float f2;
        float f3;
        float f4;
        ztfVar.J = 0L;
        ytf ytfVar = ztfVar.h;
        ytf ytfVar2 = ztfVar.f;
        ytf ytfVar3 = ztfVar.e;
        if (ztfVar.a.equals(this.T0)) {
            l();
        }
        if (ztfVar.b()) {
            float[] M = M(ytfVar3.a, ytfVar2.a);
            ytfVar3.a(M[0]);
            ytfVar2.a(M[1]);
        }
        ztfVar.H = (byte) 4;
        ztfVar.W = 0.0f;
        ztfVar.X = ytfVar3.a;
        ztfVar.Y = ytfVar2.a;
        ztfVar.Z = ztfVar.g.a * ytfVar.a;
        ztfVar.a0 = ztfVar.i.a;
        if (this.A0 > nm.M(650.0f)) {
            f = 0.32f;
        } else {
            f = 0.44f;
        }
        ztfVar.b0 = f;
        this.A0 = 0.0f;
        otf j = j(ztfVar);
        if (j != null) {
            j.animate().cancel();
            j.o();
            f2 = j.getScaleX();
        } else {
            f2 = 1.0f;
        }
        ztfVar.c0 = f2;
        RectF b0 = b0(ztfVar);
        if (b0 != null) {
            float centerX = b0.centerX() - ztfVar.X;
            float centerY = b0.centerY() - ztfVar.Y;
            float hypot = (float) Math.hypot(centerX, centerY);
            if (hypot > nm.M(6.0f)) {
                f3 = centerX / hypot;
            } else {
                f3 = 0.0f;
            }
            ztfVar.U = f3;
            if (hypot > nm.M(6.0f)) {
                f4 = centerY / hypot;
            } else {
                f4 = 1.0f;
            }
            ztfVar.V = f4;
        }
        ztfVar.l.a(0.0f);
        ytfVar.a(1.0f);
        long j2 = this.R0 + 1;
        this.R0 = j2;
        ztfVar.I = j2;
        P();
        h0();
    }

    public final ArrayList H() {
        ArrayList arrayList = new ArrayList(this.f.values());
        List.EL.sort(arrayList, Comparator$CC.comparingLong(new pf((byte) 5)));
        return arrayList;
    }

    public final void J(ztf ztfVar, float[] fArr, float[] fArr2, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        long j = ztfVar.J;
        ytf ytfVar = ztfVar.o;
        ytf ytfVar2 = ztfVar.n;
        if (j == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            ztfVar.J = j2;
            ArrayList arrayList = new ArrayList();
            for (ztf ztfVar2 : this.f.values()) {
                if (ztfVar2 != ztfVar && ztfVar2.b()) {
                    arrayList.add(ztfVar2);
                }
            }
            if (arrayList.size() >= 10) {
                List.EL.sort(arrayList, Comparator$CC.comparingLong(new pf((byte) 6)));
                for (int i = 0; i <= arrayList.size() - 10; i++) {
                    ztf ztfVar3 = (ztf) arrayList.get(i);
                    if (this.d.z0()) {
                        F(ztfVar3);
                    } else {
                        W(ztfVar3);
                    }
                }
                k();
            }
        }
        ztfVar.H = (byte) 1;
        ztfVar.Q = false;
        ztfVar.M = false;
        ztfVar.L = false;
        ztfVar.P = z;
        ztfVar.O = z;
        long j3 = this.R0 + 1;
        this.R0 = j3;
        ztfVar.I = j3;
        ytfVar2.a(0.0f);
        ytfVar.a(0.0f);
        ytf ytfVar3 = ztfVar.e;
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
        ytfVar3.d = f;
        ytfVar3.e = f2;
        ytfVar3.a(fArr[0]);
        ytfVar3.b = fArr2[0];
        ytf ytfVar4 = ztfVar.f;
        if (z) {
            f5 = 150.0f;
        } else {
            f6 = 1.0f;
        }
        ytfVar4.d = f5;
        ytfVar4.e = f6;
        ytfVar4.a(fArr[1]);
        float f9 = fArr2[1];
        ytfVar4.b = f9;
        ztfVar.h.b = fArr2[2];
        ytf ytfVar5 = ztfVar.g;
        ytfVar5.d = 300.0f;
        ytfVar5.e = 0.5f;
        ytfVar5.b = 1.0f;
        ytf ytfVar6 = ztfVar.j;
        if (z) {
            f7 = 110.0f;
        }
        ytfVar6.d = f7;
        ytfVar6.e = 0.9f;
        ytfVar6.b = 0.0f;
        ztfVar.m.b = 1.0f;
        ztfVar.l.b = 0.0f;
        float f10 = fArr2[0] - fArr[0];
        float f11 = f9 - fArr[1];
        float max = Math.max(1.0f, (float) Math.hypot(f10, f11));
        if (max > nm.M(6.0f)) {
            f3 = f10 / max;
        } else {
            f3 = 0.0f;
        }
        ztfVar.U = f3;
        if (max > nm.M(6.0f)) {
            f4 = f11 / max;
        } else {
            f4 = 1.0f;
        }
        ztfVar.V = f4;
        ytf ytfVar7 = ztfVar.k;
        ytfVar7.a(0.9f);
        ytfVar7.b = 0.0f;
        if (z) {
            float min = Math.min(nm.M(110.0f), 0.32f * max);
            if (f10 >= 0.0f) {
                f8 = -1.0f;
            }
            ytfVar2.a(0.0f);
            ytfVar2.c = ((-f11) / max) * min * f8 * 20.0f;
            ytfVar.a(0.0f);
            ytfVar.c = mob.B(min, 0.5f, (f10 / max) * min * f8, 20.0f);
        }
        P();
        h0();
    }

    public final void L(ztf ztfVar, ndc ndcVar, boolean z) {
        ztfVar.h.a((float) (ndcVar.w / 23.100000381469727d));
        ztfVar.i.a(c((float) ndcVar.rotation));
        ztfVar.N = z;
        ztfVar.e.a((((float) ndcVar.x) / 100.0f) * this.c1);
        ztfVar.f.a((((float) ndcVar.y) / 100.0f) * this.d1);
        ztfVar.g.a(1.0f);
        ztfVar.j.a(0.0f);
        ztfVar.k.a(0.0f);
        ztfVar.n.a(0.0f);
        ztfVar.o.a(0.0f);
        ztfVar.l.a(0.0f);
        ztfVar.H = (byte) 2;
        long j = this.R0 + 1;
        this.R0 = j;
        ztfVar.I = j;
        ztfVar.m.a(1.0f);
        if (ztfVar.J == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            ztfVar.J = j2;
        }
        if (ztfVar.a.equals(this.T0)) {
            this.X0 = ztfVar;
            this.W0 = ztfVar;
            this.Y0 = 1.0f;
            e();
        }
    }

    public final float[] M(float f, float f2) {
        float[] fArr = {f, f2};
        this.r.mapPoints(fArr);
        return fArr;
    }

    public final void N(ztf ztfVar, float f, float f2) {
        float z;
        ytf ytfVar = ztfVar.e;
        ytf ytfVar2 = ztfVar.h;
        float[] M = M(ytfVar.a, ztfVar.f.a);
        boolean z2 = false;
        float u = Utilities.u(f, f2, M[0], M[1]);
        if (Float.isNaN(this.I0)) {
            this.I0 = u;
            this.J0 = ytfVar2.b;
        }
        if (Math.abs(u - this.I0) > nm.M(5.0f)) {
            ytf ytfVar3 = ztfVar.q;
            ytfVar3.d = 700.0f;
            ytfVar3.e = 1.0f;
            ytfVar3.b = 1.0f;
        }
        float M2 = nm.M(32.0f) / V();
        boolean z3 = this.m0;
        float f3 = this.J0;
        float f4 = this.I0;
        if (z3) {
            z = (f3 * u) / Math.max(1.0f, f4);
        } else {
            z = sh4.z(1.21f, M2, (u - f4) / nm.M(110.0f), f3);
        }
        ytfVar2.d = 900.0f;
        ytfVar2.e = 1.0f;
        ytfVar2.b = Math.max(M2, Math.min(1.21f, z));
        if (u < nm.M(14.0f)) {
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
        ytf ytfVar4 = ztfVar.i;
        ytfVar4.d = 900.0f;
        ytfVar4.e = 0.95f;
        if (z2) {
            f5 = round;
        }
        ytfVar4.b = f5;
    }

    public final void P() {
        if (!this.b && this.c1 > 0.0f && this.d1 > 0.0f) {
            SharedPreferences.Editor edit = this.e.edit();
            for (ztf ztfVar : this.f.values()) {
                boolean b = ztfVar.b();
                String str = ztfVar.a;
                if (b) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", ztfVar.e.b / this.c1);
                        jSONObject.put("y", ztfVar.f.b / this.d1);
                        jSONObject.put("r", ztfVar.i.b);
                        jSONObject.put("s", ztfVar.h.b);
                        jSONObject.put("q", ztfVar.N);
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

    public final float Q(ztf ztfVar) {
        return (((1.0f - (ztfVar.q.a * 0.9f)) * ztfVar.l.a * 0.04f) + 1.0f) * V() * ztfVar.g.a * ztfVar.h.a;
    }

    public final void R() {
        if (!this.h1 || this.j1 != 0) {
            return;
        }
        if (!this.e1 && (this.t0 || !B())) {
            nm.i3(this.k1, 1000L);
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
            ztf ztfVar = (ztf) obj;
            boolean b = ztfVar.b();
            String str2 = ztfVar.a;
            if (b) {
                sb.append(str2);
                sb.append(':');
                sb.append(z(c0(ztfVar)));
                sb.append(';');
                if (str2.equals(this.T0) && m(ztfVar)) {
                    str = str2;
                }
            }
        }
        if (h50.k(sb, "bg:", str).equals(this.g1)) {
            this.h1 = false;
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.stickers = new ArrayList<>();
        ArrayList H2 = H();
        int size2 = H2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = H2.get(i2);
            i2++;
            ztf ztfVar2 = (ztf) obj2;
            boolean b2 = ztfVar2.b();
            String str3 = ztfVar2.a;
            if (b2) {
                ?? tLObject = new TLObject();
                tLObject.nft_address = str3;
                tLObject.coordinates = c0(ztfVar2);
                tLMethod.stickers.add(tLObject);
                if (str3.equals(this.T0) && m(ztfVar2)) {
                    tLMethod.bg_nft_address = str3;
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
        ArrayList<dcc> arrayList = tLMethod.stickers;
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            dcc dccVar = arrayList.get(i3);
            i3++;
            dcc dccVar2 = dccVar;
            ztf ztfVar3 = (ztf) this.f.get(dccVar2.nft_address);
            if (ztfVar3 != null && ztfVar3.b != null) {
                ?? tLObject2 = new TLObject();
                tLObject2.nft = ztfVar3.b;
                tLObject2.coordinates = dccVar2.coordinates;
                cardVar2.stickers.add(tLObject2);
                if (dccVar2.nft_address.equals(tLMethod.bg_nft_address)) {
                    cardVar2.bg_nft_item = ztfVar3.b;
                }
            }
        }
        g0(currentAccount, cardVar2);
        this.j1 = ConnectionsManager.getInstance(currentAccount).sendRequestTyped(tLMethod, new lc((byte) 0), new ap1(this, currentAccount, cardVar, (byte) 5));
    }

    public final tld S(String str) {
        ArrayList<tld> arrayList;
        TL_wallet.card cardVar = this.f1;
        if (cardVar != null && (arrayList = cardVar.stickers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                tld tldVar = arrayList.get(i);
                i++;
                tld tldVar2 = tldVar;
                TL_wallet.nftItem nftitem = tldVar2.nft;
                if (nftitem != null && str.equals(nftitem.address)) {
                    return tldVar2;
                }
            }
        }
        return null;
    }

    public final void T(otf otfVar) {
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
        otfVar.animate().cancel();
        otfVar.n(otfVar.getScaleX() * otfVar.D0);
        otfVar.setScaleX(1.0f);
        otfVar.setScaleY(1.0f);
        otfVar.m(1.0f, 150L, null);
        final ztf w = w(otfVar.B0);
        String str = w.a;
        if (!b(w) && !w.b()) {
            this.w0 = false;
            return;
        }
        h16 K = h16.K(this.a, otfVar);
        if (m(w) || str.equals(this.T0)) {
            if (str.equals(this.T0)) {
                i = 2131742510;
            } else {
                i = 2131742516;
            }
            K.b(2131232112, fj6.M0(i, null), new Runnable(this) {
                public final auf b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    ztf ztfVar = w;
                    auf aufVar = this.b;
                    switch (b) {
                        case 0:
                            aufVar.e0(ztfVar);
                            return;
                        default:
                            aufVar.d0(ztfVar.b);
                            return;
                    }
                }
            }, false);
        }
        if (w.b()) {
            i2 = 2131742509;
        } else {
            i2 = 2131742517;
        }
        K.b(2131232397, fj6.M0(i2, null), new Runnable(this) {
            public final auf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                ztf ztfVar = w;
                auf aufVar = this.b;
                switch (b) {
                    case 0:
                        aufVar.e0(ztfVar);
                        return;
                    default:
                        aufVar.d0(ztfVar.b);
                        return;
                }
            }
        }, false);
        K.p = new qtf(this, (byte) 0);
        ((wrf) this.d.c).g1(K, otfVar);
        performHapticFeedback(0);
    }

    public final float V() {
        return this.c1 * 0.231f;
    }

    public final void W(ztf ztfVar) {
        if (ztfVar.a.equals(this.T0)) {
            l();
        }
        ztfVar.N = false;
        g(ztfVar);
        otf j = j(ztfVar);
        if (j != null) {
            j.setScaleX(0.93f);
            j.setScaleY(0.93f);
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
        }
        performHapticFeedback(3);
        P();
        h0();
    }

    public final void X(ztf ztfVar, float f, float f2) {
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
            if (ztfVar == this.o1 && !z) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.m1 = z2;
            this.n1 = false;
            this.l1 = false;
            mk7.g1().edit().putBoolean("walletcardstickerhint", true).apply();
        }
        boolean z3 = ztfVar.N;
        ytf ytfVar = ztfVar.m;
        ytf ytfVar2 = ztfVar.f;
        ytf ytfVar3 = ztfVar.e;
        float f3 = 1.0f;
        if (z3) {
            ztfVar.N = false;
            ytf ytfVar4 = ztfVar.h;
            ytfVar4.d = 420.0f;
            ytfVar4.e = 0.8f;
            ytfVar4.b = 1.0f;
        }
        otf j = j(ztfVar);
        if (j != null) {
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
        }
        this.x0 = false;
        if (this.s0) {
            fArr = M(ytfVar3.a, ytfVar2.a);
        } else {
            RectF b0 = b0(ztfVar);
            if (b0 == null) {
                return;
            }
            float[] fArr2 = {b0.centerX(), b0.centerY()};
            ytf ytfVar5 = ztfVar.g;
            ytfVar5.d = 500.0f;
            ytfVar5.e = 0.75f;
            ytfVar5.a((f(ztfVar) * b0.width()) / V());
            ytfVar.a(0.0f);
            ((wrf) this.d.c).f1(0L);
            fArr = fArr2;
        }
        ytfVar3.d = 1100.0f;
        ytfVar3.e = 0.9f;
        ytfVar3.a(fArr[0]);
        ytfVar2.d = 1100.0f;
        ytfVar2.e = 0.9f;
        ytfVar2.a(fArr[1]);
        ztfVar.H = (byte) 3;
        long j2 = this.R0 + 1;
        this.R0 = j2;
        ztfVar.I = j2;
        ytfVar.b = 1.0f;
        ytf ytfVar6 = ztfVar.j;
        ytfVar6.d = 320.0f;
        ytfVar6.e = 0.75f;
        ytfVar6.b = 1.0f;
        ztfVar.l.a(0.0f);
        this.D0 = fArr[0] - f;
        this.E0 = fArr[1] - f2;
        if (!this.s0) {
            f3 = 0.0f;
        }
        this.R.b = f3;
        performHapticFeedback(3);
    }

    public final void Y(ztf ztfVar, boolean z) {
        this.W0 = this.X0;
        this.X0 = ztfVar;
        this.Y0 = 0.0f;
        this.b1 = z;
        if (ztfVar != null) {
            this.Z0 = ztfVar.e.b / this.c1;
            this.a1 = ztfVar.f.b / this.d1;
        }
        h0();
    }

    public final boolean Z(float r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.auf.Z(float):boolean");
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

    public final void a0(defpackage.ka5 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.auf.a0(ka5):void");
    }

    public final RectF b0(ztf ztfVar) {
        otf j = j(ztfVar);
        if (j != null && j.isShown()) {
            Matrix matrix = this.w;
            isf.l(j, matrix);
            Matrix matrix2 = this.x;
            isf.l(this, matrix2);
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

    public final odc c0(ztf ztfVar) {
        ?? tLObject = new TLObject();
        float V = V() * ztfVar.h.b;
        tLObject.x = O((ztfVar.e.b / this.c1) * 100.0f);
        tLObject.y = O((ztfVar.f.b / this.d1) * 100.0f);
        tLObject.w = O((V / this.c1) * 100.0f);
        tLObject.h = O((V / this.d1) * 100.0f);
        float f = ztfVar.i.b % 360.0f;
        if (f < 0.0f) {
            f += 360.0f;
        }
        tLObject.rotation = O(f);
        return tLObject;
    }

    public final void d(TL_wallet.card cardVar) {
        String str;
        ztf ztfVar;
        ztf ztfVar2;
        byte b;
        this.f1 = cardVar;
        this.g1 = U(cardVar);
        if (!this.h1 && this.j1 == 0 && !this.t0) {
            TL_wallet.nftItem nftitem = cardVar.bg_nft_item;
            ztf ztfVar3 = null;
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
            ArrayList<tld> arrayList = cardVar.stickers;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    tld tldVar = arrayList.get(i);
                    i++;
                    TL_wallet.nftItem nftitem2 = tldVar.nft;
                    if (nftitem2 != null && nftitem2.gift != null) {
                        w(nftitem2);
                    }
                }
            }
            if (this.b) {
                TL_wallet.nftItem nftitem3 = cardVar.bg_nft_item;
                if (nftitem3 != null && nftitem3.gift != null) {
                    ztfVar3 = w(nftitem3);
                }
                this.W0 = ztfVar3;
                this.X0 = ztfVar3;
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
                    ztf ztfVar4 = (ztf) obj;
                    if (ztfVar4.K && (b = ztfVar4.H) != 3 && b != 4 && b != 5) {
                        tld S = S(ztfVar4.a);
                        if (S != null) {
                            if (!ztfVar4.b() || !z(c0(ztfVar4)).equals(z(S.coordinates))) {
                                L(ztfVar4, S.coordinates, ztfVar4.N);
                            }
                        } else if (ztfVar4.b()) {
                            F(ztfVar4);
                        }
                    }
                }
                ArrayList<tld> arrayList2 = cardVar.stickers;
                LinkedHashMap linkedHashMap = this.f;
                if (arrayList2 != null) {
                    int size3 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        tld tldVar2 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem4 = tldVar2.nft;
                        if (nftitem4 == null) {
                            ztfVar2 = null;
                        } else {
                            ztfVar2 = (ztf) linkedHashMap.get(nftitem4.address);
                        }
                        if (ztfVar2 != null && ztfVar2.H == 2) {
                            long j = this.R0 + 1;
                            this.R0 = j;
                            ztfVar2.I = j;
                        }
                    }
                }
                if (!equals) {
                    String str2 = this.T0;
                    if (str2 == null) {
                        ztfVar = null;
                    } else {
                        ztfVar = (ztf) linkedHashMap.get(str2);
                    }
                    if (ztfVar != null && ztfVar.b()) {
                        Y(ztfVar, false);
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
        ztf w = w(nftitem);
        if (w.b()) {
            if (this.d.z0()) {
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
        jsc jscVar;
        jsc jscVar2;
        float pow;
        jsc jscVar3;
        jsc jscVar4;
        ztf ztfVar = this.W0;
        if (ztfVar == null) {
            jscVar = null;
        } else {
            jscVar = ztfVar.t;
        }
        float[] j = ptf.j(jscVar);
        ztf ztfVar2 = this.X0;
        if (ztfVar2 == null) {
            jscVar2 = null;
        } else {
            jscVar2 = ztfVar2.t;
        }
        float[] j2 = ptf.j(jscVar2);
        boolean z = this.b1;
        float f = this.Y0;
        float f2 = 1.0f;
        if (z) {
            pow = mob.B(f, 2.0f, 3.0f, f * f);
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
        ztf ztfVar3 = this.W0;
        if (ztfVar3 == null) {
            jscVar3 = null;
        } else {
            jscVar3 = ztfVar3.t;
        }
        ptf.n(fArr, 0, jscVar3);
        ztf ztfVar4 = this.X0;
        if (ztfVar4 == null) {
            jscVar4 = null;
        } else {
            jscVar4 = ztfVar4.t;
        }
        ptf.n(fArr, 1, jscVar4);
        this.c.setStickerStyle(fArr);
    }

    public final void e0(ztf ztfVar) {
        String str = ztfVar.a;
        if (str.equals(this.T0)) {
            l();
        } else if (m(ztfVar)) {
            this.T0 = str;
            if (ztfVar.b()) {
                Y(ztfVar, false);
                k();
            } else {
                this.U0 = str;
                f0(ztfVar);
                if (ztfVar.H == 0) {
                    this.U0 = null;
                    this.T0 = null;
                } else {
                    k();
                }
            }
            P();
        }
    }

    public final float f(ztf ztfVar) {
        otf j = j(ztfVar);
        if (j != null) {
            cg0 cg0Var = j.H;
            if (j.getWidth() > 0 && cg0Var.getWidth() > 0) {
                return ((cg0Var.getWidth() / j.getWidth()) * 288.0f) / 268.0f;
            }
            return 0.77f;
        }
        return 0.77f;
    }

    public final void f0(ztf ztfVar) {
        ((wrf) this.d.c).f1(2600L);
        if (B()) {
            float[] y = y(ztfVar, Float.NaN, Float.NaN, true);
            RectF b0 = b0(ztfVar);
            if (y != null && b0 != null) {
                ztfVar.g.a((f(ztfVar) * b0.width()) / V());
                ztfVar.m.a(0.0f);
                ztfVar.j.a(1.0f);
                float[] fArr = {b0.centerX(), b0.centerY()};
                this.s.mapPoints(fArr);
                J(ztfVar, fArr, y, true);
                performHapticFeedback(3);
                return;
            }
            otf j = j(ztfVar);
            if (j != null) {
                j.animate().rotation(3.0f).setDuration(90L).withEndAction(new rtf(j, (byte) 0)).start();
            }
        }
    }

    public final void g(ztf ztfVar) {
        ztfVar.H = (byte) 0;
        ztfVar.J = 0L;
        ztfVar.g.a(1.0f);
        ztfVar.h.a(1.0f);
        ztfVar.i.a(0.0f);
        ztfVar.m.a(0.0f);
        ztfVar.j.a(0.0f);
        ztfVar.k.a(0.0f);
        otf j = j(ztfVar);
        if (j != null) {
            j.animate().cancel();
            j.setScaleX(1.0f);
            j.setScaleY(1.0f);
        }
    }

    public final float h() {
        return (getHeight() - nm.M(64.0f)) - nm.n;
    }

    public final void h0() {
        if (!this.e1 && isAttachedToWindow()) {
            vtf vtfVar = this.I1;
            removeCallbacks(vtfVar);
            postOnAnimation(vtfVar);
        }
    }

    public final void i(otf otfVar) {
        float f;
        ArrayList arrayList = this.h;
        if (!arrayList.contains(otfVar)) {
            arrayList.add(otfVar);
        }
        ztf w = w(otfVar.B0);
        if (w.H == 0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        otfVar.k(w.R, false, f);
        h0();
    }

    public final otf j(ztf ztfVar) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            otf otfVar = (otf) obj;
            if (otfVar.isAttachedToWindow() && otfVar.B0.address.equals(ztfVar.a)) {
                return otfVar;
            }
        }
        return null;
    }

    public final void k() {
        if (!this.b && !this.i1) {
            this.h1 = true;
            qtf qtfVar = this.k1;
            nm.r(qtfVar);
            nm.i3(qtfVar, 1500L);
        }
    }

    public final void l() {
        this.U0 = null;
        this.T0 = null;
        Y(null, true);
        P();
        k();
    }

    public final boolean m(ztf ztfVar) {
        if (b(ztfVar) && G(this.a.getCurrentAccount(), ztfVar.b.gift.slug)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.C1);
        getViewTreeObserver().addOnPreDrawListener(this.D1);
        for (ztf ztfVar : this.f.values()) {
            ztfVar.c.H();
            ztfVar.d.H();
        }
        h0();
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this.C1);
        getViewTreeObserver().removeOnPreDrawListener(this.D1);
        removeCallbacks(this.I1);
        removeCallbacks(this.E1);
        for (ztf ztfVar : this.f.values()) {
            ztfVar.c.J();
            ztfVar.d.J();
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
        ztf ztfVar;
        auf aufVar = this;
        Canvas canvas2 = canvas;
        if (aufVar.B()) {
            float f8 = aufVar.R.a;
            int i3 = (f8 > 0.01f ? 1 : (f8 == 0.01f ? 0 : -1));
            RectF rectF2 = aufVar.L;
            ?? r10 = 0;
            Paint paint2 = aufVar.y;
            if (i3 < 0) {
                f2 = 0.0f;
                i = 0;
                f = 0.4f;
                f3 = 2.0f;
                f4 = 0.6f;
            } else {
                float max = Math.max(0.0f, Math.min(1.2f, aufVar.S.a));
                float l = Utilities.l(max);
                f = 0.4f;
                Paint paint3 = aufVar.K;
                paint3.setTextSize(nm.M(15.0f));
                f2 = 0.0f;
                f3 = 2.0f;
                float measureText = (((paint3.measureText(fj6.M0(2131745852, null)) + nm.M(72.0f)) - nm.M(56.0f)) * max) + nm.M(56.0f);
                canvas2.save();
                f4 = 0.6f;
                canvas2.translate(aufVar.getWidth() / 2.0f, ((1.0f - f8) * nm.M(90.0f)) + aufVar.h());
                float f9 = (f8 * 0.4f) + 0.6f;
                canvas2.scale(f9, f9);
                int i4 = yle.X5;
                e eVar = aufVar.a;
                paint2.setColor(so2.f(l, yle.u0(i4, eVar.getResourceProvider()), -1750963));
                paint2.setAlpha((int) (Utilities.l(f8) * 255.0f));
                float f10 = (-measureText) / 2.0f;
                float f11 = measureText / 2.0f;
                rectF2.set(f10, -nm.M(28.0f), f11, nm.M(28.0f));
                canvas2.drawRoundRect(rectF2, nm.M(28.0f), nm.M(28.0f), paint2);
                float M = (f10 + nm.M(30.0f)) * l;
                float M2 = nm.M(21.0f);
                int round = Math.round(aufVar.g0.a);
                ic9 ic9Var = aufVar.i0;
                ic9Var.J(round, false, false);
                float f12 = M - M2;
                i = 0;
                float f13 = -M2;
                float f14 = M + M2;
                ic9Var.setBounds((int) f12, (int) f13, (int) f14, (int) M2);
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(so2.f(l, yle.u0(yle.A6, eVar.getResourceProvider()), -1), PorterDuff.Mode.SRC_IN);
                Paint paint4 = aufVar.h0;
                paint4.setColorFilter(porterDuffColorFilter);
                paint4.setAlpha((int) (Utilities.l(f8) * 255.0f));
                canvas2 = canvas;
                int saveLayer = canvas2.saveLayer(f12, f13, f14, M2, paint4);
                ic9Var.draw(canvas2);
                canvas2.restoreToCount(saveLayer);
                if (l > 0.02f) {
                    paint3.setColor(-1);
                    paint3.setAlpha((int) (Utilities.l((l - 0.4f) / 0.6f) * 255.0f));
                    Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                    canvas2.save();
                    canvas2.clipRect(nm.M(22.0f) + M, -nm.M(28.0f), f11 - nm.M(16.0f), nm.M(28.0f));
                    canvas2.drawText(fj6.M0(2131745852, null), M + nm.M(22.0f), (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f, paint3);
                    canvas2.restore();
                }
                canvas2.restore();
                r10 = 0;
            }
            paint2.setShader(r10);
            paint2.setColorFilter(r10);
            paint2.setAlpha(255);
            ArrayList H = aufVar.H();
            int size = H.size();
            int i5 = i;
            while (i5 < size) {
                int i6 = i5 + 1;
                ztf ztfVar2 = (ztf) H.get(i5);
                ytf ytfVar = ztfVar2.e;
                ytf ytfVar2 = ztfVar2.i;
                float f15 = ytfVar.a;
                float f16 = ztfVar2.f.a;
                float V = aufVar.V() * ztfVar2.g.a * ztfVar2.h.a;
                float f17 = ztfVar2.j.a;
                byte b = ztfVar2.H;
                if (b == 1 && ztfVar2.O && f17 > 0.3f) {
                    float[] M3 = aufVar.M(f15 + ztfVar2.n.a, f16 + ztfVar2.o.a);
                    float f18 = M3[i];
                    float f19 = M3[1];
                    V = mob.A(f17, 0.15f, 1.0f, V);
                    f5 = f19;
                    f15 = f18;
                } else if (b == 3 || b == 4 || b == 5) {
                    f5 = f16;
                } else {
                    i5 = i6;
                }
                float f20 = V;
                Bitmap a = ztfVar2.a();
                if (a != null) {
                    if (f20 >= 1.0f) {
                        canvas2.save();
                        canvas2.rotate(ytfVar2.a, f15, f5);
                        Paint paint5 = paint2;
                        aufVar.u(canvas2, ztfVar2, f15, (nm.M(5.0f) * f17) + nm.M(1.5f) + f5, mob.A(f17, 0.04f, 1.0f, f20), f17, 0.0f, 1.0f);
                        canvas.restore();
                        float l2 = Utilities.l(ztfVar2.m.a);
                        if (ztfVar2.H == 4 && ztfVar2.W > f4 && aufVar.j(ztfVar2) != null) {
                            float l3 = Utilities.l((ztfVar2.W - f4) / f);
                            float f21 = (1.0f - ((3.0f - (l3 * f3)) * (l3 * l3))) * 0.45f;
                            float l4 = (1.0f - (Utilities.l(-ztfVar2.V) * f4)) * 0.55f;
                            if (l2 < 1.0f) {
                                paint5.setAlpha((int) ((1.0f - l2) * 255.0f));
                                i2 = size;
                                paint = paint5;
                                f7 = f20;
                                arrayList = H;
                                rectF = rectF2;
                                f6 = f5;
                                ztfVar = ztfVar2;
                                aufVar.r(canvas, ztfVar2.v, f15, f6, f7, f21, l4, ytfVar2.a, ztfVar2.U, ztfVar2.V);
                            } else {
                                f6 = f5;
                                i2 = size;
                                f7 = f20;
                                ztfVar = ztfVar2;
                                paint = paint5;
                                arrayList = H;
                                rectF = rectF2;
                            }
                            if (l2 > f2) {
                                paint.setAlpha((int) (l2 * 255.0f));
                                canvas2 = canvas;
                                r(canvas2, a, f15, f6, f7, f21, l4, ytfVar2.a, ztfVar.U, ztfVar.V);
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
                            canvas2.rotate(ytfVar2.a, f15, f22);
                            float f23 = f20 / f3;
                            rectF.set(f15 - f23, f22 - f23, f15 + f23, f23 + f22);
                            if (l2 < 1.0f) {
                                paint.setAlpha((int) ((1.0f - l2) * 255.0f));
                                rect = null;
                                canvas2.drawBitmap(ztfVar2.v, (Rect) null, rectF, paint);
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
                        aufVar = this;
                    }
                } else {
                    aufVar = this;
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
        nm.F2(this.A1);
        nm.F2(this.B1);
        this.B1 = null;
        this.A1 = null;
        P();
        nm.r(this.k1);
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
        for (ztf ztfVar : this.f.values()) {
            ztfVar.c.J();
            ztfVar.d.J();
        }
        this.h.clear();
    }

    public final void q(defpackage.ztf r12, float r13, float r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.auf.q(ztf, float, float):void");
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
                    fArr[i5 + 1] = oq1.g(f22, f7, f21 * f8, f26, f2) - (f24 * 0.15f);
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
        isf isfVar;
        Paint paint;
        RectF rectF6;
        int i2;
        auf aufVar;
        Canvas canvas2;
        int i3;
        int i4;
        float f7;
        auf aufVar2 = this;
        Canvas canvas3 = canvas;
        if (aufVar2.c1 > 0.0f) {
            Paint paint2 = aufVar2.y;
            paint2.setShader(null);
            paint2.setColorFilter(null);
            ArrayList arrayList = aufVar2.W;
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
                xtf xtfVar = (xtf) obj;
                float f8 = xtfVar.h / xtfVar.f;
                if (f8 < 0.1f) {
                    f7 = f8 / 0.1f;
                } else {
                    float f9 = 1.0f - ((f8 - 0.1f) / 0.9f);
                    f7 = f9 * f9;
                }
                float A = mob.A(f7, 0.4f, 0.6f, xtfVar.e);
                paint2.setColor(-1);
                paint2.setAlpha((int) (Utilities.l(f7) * 130.0f));
                canvas3.save();
                canvas3.translate(xtfVar.a, xtfVar.b);
                canvas3.rotate(xtfVar.g);
                aufVar2.a0.rewind();
                float f10 = -A;
                float f11 = f10 * 2.0f;
                aufVar2.a0.moveTo(0.0f, f11);
                float f12 = A * 0.35f;
                float f13 = f10 * 0.35f;
                aufVar2.a0.lineTo(f12, f13);
                float f14 = A * 2.0f;
                aufVar2.a0.lineTo(f14, 0.0f);
                aufVar2.a0.lineTo(f12, f12);
                aufVar2.a0.lineTo(0.0f, f14);
                aufVar2.a0.lineTo(f13, f12);
                aufVar2.a0.lineTo(f11, 0.0f);
                aufVar2.a0.lineTo(f13, f13);
                aufVar2.a0.close();
                canvas3.drawPath(aufVar2.a0, paint2);
                canvas3.restore();
            }
            paint2.setAlpha(255);
            ArrayList arrayList2 = aufVar2.n;
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                wtf wtfVar = (wtf) obj2;
                float l = f2 - Utilities.l(wtfVar.c / 0.42f);
                float f15 = oq1.f(l, l, l, f2);
                Paint paint3 = aufVar2.J;
                paint3.setColor(i);
                paint3.setAlpha((int) (l * 90.0f));
                paint3.setStrokeWidth(nm.M(2.4f) * l);
                canvas3.drawCircle(wtfVar.a, wtfVar.b, mob.A(f15, 0.43f, 0.42f, aufVar2.V()), paint3);
                f = f;
                i = -1;
                f2 = 1.0f;
            }
            float f16 = f;
            float l2 = Utilities.l(aufVar2.u1.a);
            if (l2 >= 0.01f && aufVar2.D()) {
                Paint paint4 = aufVar2.w1;
                paint4.setAlpha((int) (22.0f * l2));
                canvas3.drawPath(aufVar2.y1, paint4);
                float M = nm.M(6.0f);
                float M2 = nm.M(4.5f);
                float f17 = M + M2;
                DashPathEffect dashPathEffect = new DashPathEffect(new float[]{M, M2}, f17 - ((aufVar2.r1 * nm.M(18.0f)) % f17));
                Paint paint5 = aufVar2.v1;
                paint5.setPathEffect(dashPathEffect);
                paint5.setStrokeWidth(nm.M(3.2f));
                paint5.setColor(Color.argb((int) (40.0f * l2), 0, 18, 48));
                canvas3.drawPath(aufVar2.y1, paint5);
                paint5.setStrokeWidth(nm.M(1.8f));
                paint5.setColor(Color.argb((int) (l2 * 180.0f), 255, 255, 255));
                canvas3.drawPath(aufVar2.y1, paint5);
            }
            float A2 = h50.A(aufVar2.e0, 0.6f, aufVar2.f0, 10.0f);
            Matrix matrix = aufVar2.d0;
            matrix.setScale(aufVar2.c1 * 1.5f, 1.0f);
            matrix.postRotate(-24.0f);
            float f18 = aufVar2.c1;
            matrix.postTranslate(h50.y(A2, f18, 0.45f, (-f18) * 0.25f), 0.0f);
            aufVar2.c0.setLocalMatrix(matrix);
            isf isfVar2 = aufVar2.c;
            ArrayList<RectF> stickerObstacles = isfVar2.getStickerObstacles();
            RectF rectF7 = stickerObstacles.get(0);
            RectF rectF8 = stickerObstacles.get(1);
            RectF rectF9 = stickerObstacles.get(2);
            RectF rectF10 = stickerObstacles.get(3);
            RectF rectF11 = stickerObstacles.get(4);
            RectF rectF12 = stickerObstacles.get(5);
            ArrayList H = aufVar2.H();
            int size3 = H.size();
            int i7 = 0;
            float f19 = 0.0f;
            float f20 = 0.0f;
            float f21 = 0.0f;
            float f22 = 0.0f;
            while (i7 < size3) {
                int i8 = i7 + 1;
                ztf ztfVar = (ztf) H.get(i7);
                byte b = ztfVar.H;
                ytf ytfVar = ztfVar.f;
                ArrayList arrayList3 = H;
                ytf ytfVar2 = ztfVar.e;
                isf isfVar3 = isfVar2;
                ytf ytfVar3 = ztfVar.j;
                int i9 = size3;
                ytf ytfVar4 = ztfVar.i;
                Paint paint6 = paint2;
                ytf ytfVar5 = ztfVar.k;
                ytf ytfVar6 = ztfVar.p;
                if (b != 2 && (b != 1 || (ztfVar.O && ytfVar3.a > 0.3f))) {
                    rectF2 = rectF12;
                    rectF3 = rectF8;
                    rectF = rectF9;
                    rectF4 = rectF10;
                    rectF5 = rectF11;
                    rectF6 = rectF7;
                    isfVar = isfVar3;
                    paint = paint6;
                    aufVar = aufVar2;
                    canvas2 = canvas;
                } else {
                    Bitmap a = ztfVar.a();
                    float f23 = ztfVar.l.a;
                    float l3 = Utilities.l(ztfVar.r.a);
                    rectF = rectF9;
                    rectF2 = rectF12;
                    float A3 = mob.A(l3, 0.2f, 0.8f, (((1.0f - (ztfVar.q.a * 0.9f)) * 0.04f * f23) + 1.0f) * aufVar2.V() * ztfVar.g.a * ztfVar.h.a);
                    if (a != null && A3 >= 1.0f) {
                        float max = Math.max(ytfVar3.a, 0.7f * f23);
                        float M3 = (nm.M(9.0f) * max) + nm.M(1.5f);
                        RectF rectF13 = rectF8;
                        float sin = ((float) Math.sin(Math.toRadians(aufVar2.f0))) * M3 * 2.2f;
                        float sin2 = ((float) Math.sin(Math.toRadians(aufVar2.e0))) * M3 * 2.2f;
                        float f24 = ytfVar2.a + ztfVar.n.a + sin;
                        float M4 = ((ytfVar.a + ztfVar.o.a) + sin2) - (nm.M(4.0f) * max);
                        float f25 = ytfVar2.a - (sin * 0.3f);
                        float f26 = (M3 * 0.22f) + (ytfVar.a - (sin2 * 0.3f));
                        float l4 = Utilities.l((f23 * 1.5f) + (3.0f * max) + ytfVar6.a + ytfVar5.a);
                        RectF rectF14 = aufVar2.J1;
                        rectF14.set(Math.min(f24, f25) - A3, Math.min(M4, f26) - A3, Math.max(f24, f25) + A3, Math.max(M4, f26) + A3);
                        boolean intersects = RectF.intersects(rectF14, rectF10);
                        float f27 = A3 * f16;
                        rectF4 = rectF10;
                        RectF rectF15 = aufVar2.L;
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
                        canvas.rotate(ytfVar4.a, f25, f26);
                        rectF3 = rectF13;
                        float f28 = ytfVar6.a;
                        rectF2 = rectF2;
                        rectF5 = rectF11;
                        int i10 = i2;
                        u(canvas, ztfVar, f25, f26, mob.A(f28, 0.07f, (0.08f * max) + 0.97f, A3), Math.max(max, ytfVar5.a * 0.5f), ytfVar6.a, l4 * l3);
                        canvas.restore();
                        float f29 = f24 - A3;
                        float f30 = M4 - A3;
                        float f31 = f24 + A3;
                        float f32 = M4 + A3;
                        int saveLayer = canvas.saveLayer(f29, f30, f31, f32, null);
                        paint6.setAlpha((int) (l3 * 255.0f));
                        float f33 = ytfVar5.a;
                        if (f33 > 0.004f) {
                            paint = paint6;
                            isfVar = isfVar3;
                            rectF6 = rectF7;
                            r(canvas, a, f24, M4, A3, f33, 1.0f, ytfVar4.a, ztfVar.U, ztfVar.V);
                            aufVar = this;
                            canvas2 = canvas;
                            i3 = saveLayer;
                            i4 = i10;
                        } else {
                            aufVar = this;
                            canvas2 = canvas;
                            paint = paint6;
                            i3 = saveLayer;
                            i4 = i10;
                            isfVar = isfVar3;
                            rectF6 = rectF7;
                            canvas2.save();
                            canvas2.rotate(ytfVar4.a, f24, M4);
                            float f34 = A3 / 2.0f;
                            rectF15.set(f24 - f34, M4 - f34, f24 + f34, f34 + M4);
                            canvas2.drawBitmap(a, (Rect) null, rectF15, paint);
                            canvas2.restore();
                        }
                        paint.setAlpha(255);
                        canvas2.drawRect(f29, f30, f31, f32, aufVar.b0);
                        canvas2.restoreToCount(i3);
                        if (intersects) {
                            if (intersects) {
                                isfVar.h(aufVar.c1, aufVar.d1, aufVar.M);
                                canvas2.drawPath(aufVar.M, aufVar.K1);
                            }
                            canvas2.restoreToCount(i4);
                        }
                    } else {
                        rectF3 = rectF8;
                        rectF4 = rectF10;
                        rectF5 = rectF11;
                        isfVar = isfVar3;
                        paint = paint6;
                        rectF6 = rectF7;
                        canvas3 = canvas;
                        f22 = f22;
                        aufVar2 = aufVar2;
                        f20 = f20;
                        isfVar2 = isfVar;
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
                aufVar2 = aufVar;
                isfVar2 = isfVar;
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
            auf aufVar3 = aufVar2;
            Canvas canvas4 = canvas3;
            isf isfVar4 = isfVar2;
            float f35 = f20;
            float f36 = f22;
            ztf ztfVar2 = aufVar3.l0;
            if (ztfVar2 != null && ztfVar2.H == 2) {
                float f37 = ztfVar2.e.a + ztfVar2.n.a;
                float f38 = ztfVar2.f.a + ztfVar2.o.a;
                float Q = (aufVar3.Q(ztfVar2) * 0.5f) + nm.M(9.0f);
                Paint paint7 = aufVar3.n0;
                paint7.setColor(-1);
                Paint.Style style = Paint.Style.STROKE;
                paint7.setStyle(style);
                paint7.setStrokeCap(Paint.Cap.ROUND);
                paint7.setStrokeWidth(nm.M(2.0f));
                if (paint7.getPathEffect() == null) {
                    paint7.setPathEffect(new DashPathEffect(new float[]{nm.M(10.0f), nm.M(10.0f)}, 0.5f));
                }
                paint7.setShadowLayer(nm.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint8 = aufVar3.p0;
                f3 = f36;
                paint8.setColor(-1);
                paint8.setStyle(style);
                paint8.setStrokeWidth(nm.M(2.66f));
                paint8.setShadowLayer(nm.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint9 = aufVar3.o0;
                paint9.setColor(-15033089);
                canvas4.save();
                canvas4.rotate(ztfVar2.i.a, f37, f38);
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
                    canvas.drawCircle(f43, f38, nm.M(5.66f), paint8);
                    canvas.drawCircle(f43, f38, nm.M(4.66f), paint9);
                }
                canvas.restore();
            } else {
                f3 = f36;
                f4 = f35;
                f5 = f21;
            }
            fsf fsfVar = isfVar4.R;
            float round = Math.round(f3 * 20.0f) / 20.0f;
            if (round != isfVar4.N) {
                isfVar4.N = round;
                isfVar4.L.invalidate();
            }
            if (Math.max(f5, f19) > 0.0f) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            if (f6 != isfVar4.h) {
                isfVar4.h = f6;
                fsfVar.invalidate();
            }
            float round2 = Math.round(f19 * 20.0f) / 20.0f;
            float round3 = Math.round(f4 * 20.0f) / 20.0f;
            if (round2 != isfVar4.i0) {
                isfVar4.i0 = round2;
                fsfVar.invalidate();
                isfVar4.S.invalidate();
            }
            if (round3 != isfVar4.j0) {
                isfVar4.j0 = round3;
                isfVar4.K.invalidate();
            }
        }
    }

    public final void t(Canvas canvas, ztf ztfVar, float f, float f2, boolean z) {
        float f3;
        ImageReceiver imageReceiver = ztfVar.d;
        jsc jscVar = ztfVar.t;
        Bitmap m = imageReceiver.m();
        if (m != null && jscVar != null) {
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
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(jscVar.pattern_color | (-16777216), PorterDuff.Mode.SRC_IN);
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
                    float B = f * f11 * mob.B(l, 2.0f, 3.0f, l * l);
                    if (i6 >= 0) {
                        float l2 = Utilities.l((f2 - Utilities.u(f9, f10, this.Z0 * this.c1, this.a1 * this.d1)) / nm.M(120.0f));
                        if (z) {
                            f12 = mob.B(l2, 0.8f, 1.0f, f12);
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

    public final void u(Canvas canvas, ztf ztfVar, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 > 0.01f && ztfVar.w != null) {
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
            float l = Utilities.l(ztfVar.m.a);
            paint.setAlpha((int) (l * Utilities.l((f5 * 0.12f) + (f4 * (-0.049999997f)) + 0.16f) * 255.0f * f6));
            canvas.drawBitmap(ztfVar.w, (Rect) null, rectF, paint);
            paint.setColor(-1);
            paint.setAlpha(alpha);
        }
    }

    public final ztf w(TL_wallet.nftItem nftitem) {
        String str = nftitem.address;
        LinkedHashMap linkedHashMap = this.f;
        ztf ztfVar = (ztf) linkedHashMap.get(str);
        if (ztfVar == null) {
            ztfVar = new ztf(this, nftitem);
            linkedHashMap.put(nftitem.address, ztfVar);
        }
        ztfVar.b = nftitem;
        return ztfVar;
    }

    public final void x(float r19, float r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.auf.x(float, float, boolean):void");
    }

    public final float[] y(ztf ztfVar, float f, float f2, boolean z) {
        float f3;
        float f4;
        float f5;
        ArrayList arrayList;
        float nextFloat;
        if (!z) {
            ztfVar.N = false;
            return new float[]{f, f2, ztfVar.h.b};
        }
        ArrayList<RectF> stickerObstacles = this.c.getStickerObstacles();
        float f6 = this.c1 * 0.012f;
        int size = stickerObstacles.size();
        int i = 0;
        while (i < size) {
            RectF rectF = stickerObstacles.get(i);
            i++;
            float f7 = -f6;
            rectF.inset(f7, f7);
        }
        stickerObstacles.get(2).left -= this.c1 * 0.035f;
        float M = nm.M(32.0f) / V();
        float f8 = ztfVar.h.b;
        ztfVar.N = false;
        ArrayList arrayList2 = new ArrayList();
        for (ztf ztfVar2 : this.f.values()) {
            if (ztfVar2 != ztfVar && ztfVar2.b()) {
                arrayList2.add(ztfVar2);
            }
        }
        boolean z2 = (Float.isNaN(f) || Float.isNaN(f2)) ? false : true;
        if (z2 || ztfVar != this.o1 || this.q1 == null || !arrayList2.isEmpty()) {
            if (z2) {
                f3 = f;
                f4 = f2;
            } else {
                f3 = this.c1 * 0.6f;
                f4 = this.d1 * 0.68f;
            }
            Random random = new Random((System.nanoTime() / 400000000) + (arrayList2.size() * 31) + (ztfVar.a.hashCode() * 7919));
            float f9 = nu8.f(random, 0.04f, 0.05f);
            float f10 = 0.5f;
            float nextFloat2 = (((random.nextFloat() - 0.5f) * 0.08f) + 0.5f) * this.c1;
            float nextFloat3 = this.d1 * (((random.nextFloat() - 0.5f) * 0.08f) + 0.55f);
            float V = V() * M * 0.5f;
            float f11 = -3.4028235E38f;
            float[] fArr = null;
            float f12 = V;
            while (f12 <= this.d1 - V) {
                float f13 = f10;
                float f14 = V;
                while (true) {
                    float f15 = this.c1;
                    if (f14 <= f15 - V) {
                        float min = Math.min(Math.min(f14, f15 - f14), Math.min(f12, this.d1 - f12));
                        float f16 = f9;
                        float min2 = Math.min(Math.max(0.74f, 1.0f - (arrayList2.size() * f9)) * f8, min / (V() * f13));
                        int size2 = stickerObstacles.size();
                        float f17 = M;
                        float f18 = f8;
                        int i2 = 0;
                        float f19 = Float.MAX_VALUE;
                        while (i2 < size2) {
                            ArrayList<RectF> arrayList3 = stickerObstacles;
                            RectF rectF2 = stickerObstacles.get(i2);
                            f19 = Math.min(f19, Utilities.u(f14, f12, Math.max(rectF2.left, Math.min(rectF2.right, f14)), Math.max(rectF2.top, Math.min(rectF2.bottom, f12))));
                            i2++;
                            stickerObstacles = arrayList3;
                            z2 = z2;
                        }
                        ArrayList<RectF> arrayList4 = stickerObstacles;
                        boolean z3 = z2;
                        float min3 = Math.min(min2, f19 / (V() * 0.44f));
                        int i3 = 0;
                        for (int size3 = arrayList2.size(); i3 < size3; size3 = size3) {
                            Object obj = arrayList2.get(i3);
                            i3++;
                            ztf ztfVar3 = (ztf) obj;
                            min3 = Math.min(min3, (Utilities.u(f14, f12, ztfVar3.e.b, ztfVar3.f.b) / (V() * 0.29f)) - ztfVar3.h.b);
                        }
                        float l = ((Utilities.l((min - ((V() * f13) * min3)) / nm.M(14.0f)) * 0.1f) + 0.9f) * min3;
                        if (l < f17) {
                            arrayList = arrayList2;
                        } else {
                            if (arrayList2.isEmpty()) {
                                float f20 = this.c1 * 0.6f;
                                float z4 = sh4.z(f3, f20, 0.2f, f20);
                                float f21 = this.d1 * 0.68f;
                                nextFloat = (random.nextFloat() * nm.M(5.0f)) + (V() * 1.1f * l) + (Utilities.u(f14, f12, z4, sh4.z(f4, f21, 0.2f, f21)) * (-0.45f));
                                f5 = l;
                                arrayList = arrayList2;
                            } else {
                                float f22 = f12 * l * l;
                                float f23 = l * l;
                                int size4 = arrayList2.size();
                                float f24 = f14 * l * l;
                                int i4 = 0;
                                float f25 = Float.MAX_VALUE;
                                float f26 = 0.0f;
                                while (i4 < size4) {
                                    Object obj2 = arrayList2.get(i4);
                                    int i5 = i4 + 1;
                                    ztf ztfVar4 = (ztf) obj2;
                                    float f27 = l;
                                    ytf ytfVar = ztfVar4.e;
                                    int i6 = size4;
                                    ytf ytfVar2 = ztfVar4.h;
                                    ArrayList arrayList5 = arrayList2;
                                    ytf ytfVar3 = ztfVar4.f;
                                    f25 = Math.min(f25, Utilities.u(f14, f12, ytfVar.b, ytfVar3.b) - ((ytfVar2.b + f27) * (V() * 0.4f)));
                                    float f28 = ytfVar2.b;
                                    float f29 = f28 * f28;
                                    float f30 = ztfVar4.e.b;
                                    f24 = (f30 * f29) + f24;
                                    f22 = (ytfVar3.b * f29) + f22;
                                    f23 += f29;
                                    f26 = Math.max(0.0f, 1.0f - (Math.abs(ytfVar3.b - f12) / (V() * 0.12f))) + Math.max(0.0f, 1.0f - (Math.abs(f30 - f14) / (V() * 0.12f))) + f26;
                                    l = f27;
                                    i4 = i5;
                                    size4 = i6;
                                    arrayList2 = arrayList5;
                                }
                                f5 = l;
                                arrayList = arrayList2;
                                nextFloat = ((random.nextFloat() * nm.M(10.0f)) + (((((Math.min(Math.min(min, f19), V()) * 0.2f) + ((V() * (f5 * 0.9f)) + ((f25 < 0.0f ? f25 * 2.5f : Math.min(f25, V() * 0.3f)) * 1.2f))) - (Utilities.u(f24 / f23, f22 / f23, nextFloat2, nextFloat3) * 0.35f)) - ((V() * f26) * 0.08f)) - (Utilities.u(f14, f12, this.c1 * f13, this.d1 * 0.55f) * 0.04f))) - (z3 ? Utilities.u(f14, f12, f3, f4) * 0.04f : 0.0f);
                            }
                            if (nextFloat > f11) {
                                f11 = nextFloat;
                                fArr = new float[]{f14, f12, f5};
                            }
                        }
                        f14 += nm.M(5.0f);
                        f9 = f16;
                        M = f17;
                        f8 = f18;
                        stickerObstacles = arrayList4;
                        z2 = z3;
                        arrayList2 = arrayList;
                    }
                }
                f12 += nm.M(5.0f);
                f10 = f13;
                f9 = f9;
            }
            return fArr;
        }
        return (float[]) this.q1.clone();
    }
}
