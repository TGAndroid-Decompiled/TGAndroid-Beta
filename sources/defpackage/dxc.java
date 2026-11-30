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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class dxc extends View {
    public static final int J1 = 0;
    public float A0;
    public final gs1 A1;
    public float B0;
    public final twc B1;
    public float C0;
    public final twc C1;
    public float D0;
    public long D1;
    public final Paint E;
    public float E0;
    public boolean E1;
    public final RectF F;
    public float F0;
    public final ywc F1;
    public final Paint G;
    public float G0;
    public final RectF G1;
    public final Paint H;
    public float H0;
    public final Paint H1;
    public final RectF I;
    public float I0;
    public final Rect I1;
    private final Path J;
    public float J0;
    public final float[] K;
    public float K0;
    public final int[] L;
    public byte L0;
    public final xwc M;
    public boolean M0;
    public final wwc N;
    public long N0;
    public final bxc O;
    public long O0;
    public final bxc P;
    public VelocityTracker P0;
    public final bxc Q;
    public String Q0;
    public final bxc R;
    public String R0;
    public final bxc S;
    public long S0;
    public final ArrayList T;
    public cxc T0;
    private final Path U;
    public cxc U0;
    public final Paint V;
    public float V0;
    public final LinearGradient W;
    public float W0;
    public float X0;
    public boolean Y0;
    public float Z0;
    public final e a;
    public final Matrix a0;
    public float a1;
    public final boolean b;
    public float b0;
    public boolean b1;
    public final lvc c;
    public float c0;
    public TL_wallet.card c1;
    public final gbb d;
    public final bxc d0;
    public String d1;
    public final SharedPreferences e;
    public final Paint e0;
    public boolean e1;
    public final LinkedHashMap f;
    public final p59 f0;
    public boolean f1;
    public boolean g0;
    public int g1;
    public final ArrayList h;
    public cxc h0;
    public final twc h1;
    public cxc i0;
    public boolean i1;
    public boolean j0;
    public boolean j1;
    public final Paint k0;
    public boolean k1;
    public final Paint l0;
    public cxc l1;
    public final Paint m0;
    public rwc m1;
    public final ArrayList n;
    public boolean n0;
    public float[] n1;
    public boolean o0;
    public float o1;
    public boolean p0;
    public final float[] p1;
    public boolean q0;
    public final bxc q1;
    public final Matrix r;
    public boolean r0;
    public final bxc r1;
    public final Matrix s;
    public boolean s0;
    public final Paint s1;
    public boolean t0;
    public final Paint t1;
    public boolean u0;
    public final Matrix u1;
    public boolean v0;
    private final Path v1;
    public final Matrix w;
    public int w0;
    public final RectF w1;
    public final Matrix x;
    public float x0;
    public ni5 x1;
    public final Paint y;
    public float y0;
    public ni5 y1;
    public float z0;
    public final cd z1;

    public dxc(e eVar, lvc lvcVar, gbb gbbVar, TL_wallet.card cardVar) {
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
        this.E = new Paint(3);
        this.F = new RectF();
        Paint paint = new Paint(1);
        this.G = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        this.I = new RectF();
        this.J = new Path();
        this.K = new float[450];
        this.L = new int[225];
        this.O = new bxc(0.0f, 260.0f, 0.78f);
        this.P = new bxc(0.0f, 420.0f, 0.72f);
        this.Q = new bxc(1.0f, 420.0f, 0.38f);
        this.R = new bxc(0.0f, 170.0f, 0.42f);
        this.S = new bxc(0.0f, 170.0f, 0.42f);
        this.T = new ArrayList();
        this.U = new Path();
        Paint paint3 = new Paint(1);
        this.V = paint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, 16777215, 352321535, 16777215, 16777215}, new float[]{0.0f, 0.36f, 0.5f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.W = linearGradient;
        this.a0 = new Matrix();
        this.d0 = new bxc(0.0f, 120.0f, 1.0f);
        this.e0 = new Paint(1);
        this.k0 = new Paint(1);
        this.l0 = new Paint(1);
        this.m0 = new Paint(1);
        this.V0 = 1.0f;
        this.W0 = 0.5f;
        this.X0 = 0.5f;
        this.h1 = new twc(this, (byte) 1);
        this.p1 = new float[3];
        this.q1 = new bxc(0.0f, 260.0f, 1.0f);
        this.r1 = new bxc(0.0f, 220.0f, 1.0f);
        Paint paint4 = new Paint(1);
        this.s1 = paint4;
        Paint paint5 = new Paint(1);
        this.t1 = paint5;
        this.u1 = new Matrix();
        this.v1 = new Path();
        this.w1 = new RectF();
        this.z1 = new cd(this, (byte) 3);
        this.A1 = new gs1(this, (byte) 9);
        this.B1 = new twc(this, (byte) 2);
        this.C1 = new twc(this, (byte) 3);
        this.F1 = new ywc(this);
        this.G1 = new RectF();
        Paint paint6 = new Paint(1);
        this.H1 = paint6;
        paint6.setColor(-16777216);
        paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.I1 = new Rect();
        this.a = eVar;
        if (cardVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        p59 p59Var = new p59(2131624355, hl.M(42.0f), hl.M(42.0f), true, null);
        this.f0 = p59Var;
        p59Var.M(this);
        this.c = lvcVar;
        this.d = gbbVar;
        paint3.setShader(linearGradient);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        if (z) {
            sharedPreferences = null;
        } else {
            sharedPreferences = getContext().getSharedPreferences("wallet_card_stickers_" + eVar.getCurrentAccount() + "_" + c.D(eVar.getCurrentAccount()).y(), 0);
        }
        this.e = sharedPreferences;
        this.Q0 = z ? null : sharedPreferences.getString("style", null);
        if (!z && !ef7.e1().getBoolean("walletcardstickerhint", false)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.i1 = z2;
        Paint.Style style = Paint.Style.STROKE;
        paint4.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint4.setStrokeCap(cap);
        paint4.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(-1);
        setImportantForAccessibility(2);
        setTranslationZ(hl.M(24.0f));
        paint.setStyle(style);
        paint.setStrokeCap(cap);
        paint2.setTypeface(hl.o());
        wwc wwcVar = new wwc(this, getContext());
        this.N = wwcVar;
        xwc xwcVar = new xwc(this, getContext());
        this.M = xwcVar;
        wwcVar.setTag(fvc.o0);
        lvcVar.getFrontFace().addView(wwcVar, 0, rwe.c(-1.0f, -1));
        lvcVar.getFrontFace().addView(xwcVar, lvcVar.getStickerLayerIndex(), rwe.c(-1.0f, -1));
        if (z) {
            xwcVar.addOnLayoutChangeListener(new rk1(this, (byte) 9));
            d(cardVar);
            return;
        }
        int currentAccount = eVar.getCurrentAccount();
        ef7 s1 = ef7.s1(currentAccount);
        long e = wec.h(currentAccount).e();
        TLRPC.UserFull Y1 = s1.Y1(e);
        if (Y1 != null) {
            this.D1 = SystemClock.elapsedRealtime();
            TL_wallet.card cardVar2 = Y1.wallet_card;
            d(cardVar2 == null ? new TL_wallet.card() : cardVar2);
            return;
        }
        s1.f3(s1.X1(Long.valueOf(e)), 0, true, new hl9(this, (byte) 27));
    }

    public static boolean G(int i, String str) {
        if (!TextUtils.isEmpty(str)) {
            int lastIndexOf = str.lastIndexOf(45);
            Set set = ef7.s1(i).l4.y0.f;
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

    public static Path I(cxc cxcVar) {
        Bitmap bitmap;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        if (cxcVar != null && cxcVar.F == null && (bitmap = cxcVar.u) != null) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 128, 128, true);
            int[] iArr = new int[16384];
            createScaledBitmap.getPixels(iArr, 0, 128, 0, 0, 128, 128);
            if (createScaledBitmap != cxcVar.u) {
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
                    cxcVar.F = path;
                    return path;
                }
                return null;
            }
            return null;
        } else if (cxcVar == null) {
            return null;
        } else {
            return cxcVar.F;
        }
    }

    public static void K(ni5 ni5Var, float f, float f2) {
        o(ni5Var, 3);
        ni5Var.p(0.0f, f - ni5Var.getPaddingLeft());
        ni5Var.setTranslationY(f2 - ni5Var.getLayoutParams().height);
        ni5Var.invalidate();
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

    public static boolean b(cxc cxcVar) {
        TL_wallet.nftItem nftitem;
        if (cxcVar != null && (nftitem = cxcVar.b) != null && nftitem.gift != null) {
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
        TLRPC.UserFull Y1 = ef7.s1(i).Y1(wec.h(i).e());
        if (Y1 == null) {
            return;
        }
        Y1.wallet_card = cardVar;
        uh7.a0(i).l2(Y1, false);
    }

    public static float n(RectF rectF, RectF rectF2) {
        float min = Math.min(rectF.right, rectF2.right) - Math.max(rectF.left, rectF2.left);
        float min2 = Math.min(rectF.bottom, rectF2.bottom) - Math.max(rectF.top, rectF2.top);
        if (min <= 0.0f || min2 <= 0.0f || rectF2.width() <= 0.0f || rectF2.height() <= 0.0f) {
            return 0.0f;
        }
        return Utilities.l(((min * min2) / (rectF2.height() * rectF2.width())) * 4.0f);
    }

    public static void o(ni5 ni5Var, int i) {
        if ((ni5Var.getTag() instanceof Integer) && ((Integer) ni5Var.getTag()).intValue() == i) {
            return;
        }
        ni5Var.setTag(Integer.valueOf(i));
        ni5Var.a = i;
        ni5Var.p(1.0f, 0.0f);
    }

    public static float v(float f, float f2, float f3) {
        float l = Utilities.l((f - f2) / (f3 - f2));
        return irb.B(l, 2.0f, 3.0f, l * l);
    }

    public static String z(TL_stories.MediaAreaCoordinates mediaAreaCoordinates) {
        if (mediaAreaCoordinates == null) {
            return "";
        }
        return String.format(Locale.US, "%.2f,%.2f,%.2f,%.2f", Double.valueOf(mediaAreaCoordinates.x), Double.valueOf(mediaAreaCoordinates.y), Double.valueOf(mediaAreaCoordinates.w), Double.valueOf(mediaAreaCoordinates.rotation % 360.0d));
    }

    public final boolean A(rwc rwcVar) {
        if (rwcVar.isShown()) {
            Rect rect = this.I1;
            if (rwcVar.getGlobalVisibleRect(rect) && rect.width() >= rwcVar.getWidth() - 1 && rect.height() >= rwcVar.getHeight() - 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean B() {
        lvc lvcVar = this.c;
        this.Z0 = lvcVar.getFrontFace().getWidth();
        float height = lvcVar.getFrontFace().getHeight();
        this.a1 = height;
        if (this.Z0 > 0.0f && height > 0.0f) {
            Matrix matrix = this.r;
            if (lvcVar.g(this, matrix) && matrix.invert(this.s)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final ni5 C(int i, boolean z) {
        float f;
        ni5 ni5Var = new ni5(getContext(), 3);
        ni5Var.q(true);
        if (z) {
            f = 15.0f;
        } else {
            f = 11.0f;
        }
        ni5Var.n(11.0f, 6.0f, f, 7.0f);
        ni5Var.j(z);
        ni5Var.L = Layout.Alignment.ALIGN_NORMAL;
        ni5Var.r(12.0f);
        ni5Var.d = -1L;
        String M0 = xd6.M0(i, null);
        ni5Var.h = ni5.a(M0, ni5Var.getTextPaint());
        ni5Var.u(M0);
        ni5Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        ni5Var.setTranslationZ(getTranslationZ() + 1.0f);
        ((ViewGroup) getParent()).addView(ni5Var, rwe.e(-1, 150, 48));
        return ni5Var;
    }

    public final boolean D() {
        Path I;
        if (this.n1 == null) {
            I = null;
        } else {
            I = I(this.l1);
        }
        if (I == null) {
            return false;
        }
        float V = V() * this.n1[2];
        Matrix matrix = this.u1;
        matrix.setScale(V, V);
        float[] fArr = this.n1;
        matrix.postTranslate(fArr[0], fArr[1]);
        I.transform(matrix, this.v1);
        return true;
    }

    public final float[] E(float f) {
        float[] fArr = this.p1;
        fArr[0] = (v(f, 0.45f, 0.82f) - v(f, 1.3f, 1.72f)) * 0.9f;
        fArr[1] = (((float) Math.sin(Utilities.l((f - 0.92f) / 0.26f) * 3.141592653589793d)) * 0.035f) + (v(f, 0.6f, 0.92f) - v(f, 1.18f, 1.46f));
        fArr[2] = v(f, 1.58f, 1.7f) - v(f, 1.7f, 1.92f);
        return fArr;
    }

    public final void F(cxc cxcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        cxcVar.J = 0L;
        bxc bxcVar = cxcVar.h;
        bxc bxcVar2 = cxcVar.f;
        bxc bxcVar3 = cxcVar.e;
        if (cxcVar.a.equals(this.Q0)) {
            l();
        }
        if (cxcVar.b()) {
            float[] M = M(bxcVar3.a, bxcVar2.a);
            bxcVar3.a(M[0]);
            bxcVar2.a(M[1]);
        }
        cxcVar.H = (byte) 4;
        cxcVar.W = 0.0f;
        cxcVar.X = bxcVar3.a;
        cxcVar.Y = bxcVar2.a;
        cxcVar.Z = cxcVar.g.a * bxcVar.a;
        cxcVar.a0 = cxcVar.i.a;
        if (this.x0 > hl.M(650.0f)) {
            f = 0.32f;
        } else {
            f = 0.44f;
        }
        cxcVar.b0 = f;
        this.x0 = 0.0f;
        rwc j = j(cxcVar);
        if (j != null) {
            j.animate().cancel();
            j.o();
            f2 = j.getScaleX();
        } else {
            f2 = 1.0f;
        }
        cxcVar.c0 = f2;
        RectF b0 = b0(cxcVar);
        if (b0 != null) {
            float centerX = b0.centerX() - cxcVar.X;
            float centerY = b0.centerY() - cxcVar.Y;
            float hypot = (float) Math.hypot(centerX, centerY);
            if (hypot > hl.M(6.0f)) {
                f3 = centerX / hypot;
            } else {
                f3 = 0.0f;
            }
            cxcVar.U = f3;
            if (hypot > hl.M(6.0f)) {
                f4 = centerY / hypot;
            } else {
                f4 = 1.0f;
            }
            cxcVar.V = f4;
        }
        cxcVar.l.a(0.0f);
        bxcVar.a(1.0f);
        long j2 = this.O0 + 1;
        this.O0 = j2;
        cxcVar.I = j2;
        P();
        h0();
    }

    public final ArrayList H() {
        ArrayList arrayList = new ArrayList(this.f.values());
        List.EL.sort(arrayList, Comparator$CC.comparingLong(new fh((byte) 5)));
        return arrayList;
    }

    public final void J(cxc cxcVar, float[] fArr, float[] fArr2, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        long j = cxcVar.J;
        bxc bxcVar = cxcVar.o;
        bxc bxcVar2 = cxcVar.n;
        if (j == 0) {
            long j2 = this.S0 + 1;
            this.S0 = j2;
            cxcVar.J = j2;
            ArrayList arrayList = new ArrayList();
            for (cxc cxcVar2 : this.f.values()) {
                if (cxcVar2 != cxcVar && cxcVar2.b()) {
                    arrayList.add(cxcVar2);
                }
            }
            if (arrayList.size() >= 10) {
                List.EL.sort(arrayList, Comparator$CC.comparingLong(new fh((byte) 6)));
                for (int i = 0; i <= arrayList.size() - 10; i++) {
                    cxc cxcVar3 = (cxc) arrayList.get(i);
                    if (this.d.o()) {
                        F(cxcVar3);
                    } else {
                        W(cxcVar3);
                    }
                }
                k();
            }
        }
        cxcVar.H = (byte) 1;
        cxcVar.Q = false;
        cxcVar.M = false;
        cxcVar.L = false;
        cxcVar.P = z;
        cxcVar.O = z;
        long j3 = this.O0 + 1;
        this.O0 = j3;
        cxcVar.I = j3;
        bxcVar2.a(0.0f);
        bxcVar.a(0.0f);
        bxc bxcVar3 = cxcVar.e;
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
        bxcVar3.d = f;
        bxcVar3.e = f2;
        bxcVar3.a(fArr[0]);
        bxcVar3.b = fArr2[0];
        bxc bxcVar4 = cxcVar.f;
        if (z) {
            f5 = 150.0f;
        } else {
            f6 = 1.0f;
        }
        bxcVar4.d = f5;
        bxcVar4.e = f6;
        bxcVar4.a(fArr[1]);
        float f9 = fArr2[1];
        bxcVar4.b = f9;
        cxcVar.h.b = fArr2[2];
        bxc bxcVar5 = cxcVar.g;
        bxcVar5.d = 300.0f;
        bxcVar5.e = 0.5f;
        bxcVar5.b = 1.0f;
        bxc bxcVar6 = cxcVar.j;
        if (z) {
            f7 = 110.0f;
        }
        bxcVar6.d = f7;
        bxcVar6.e = 0.9f;
        bxcVar6.b = 0.0f;
        cxcVar.m.b = 1.0f;
        cxcVar.l.b = 0.0f;
        float f10 = fArr2[0] - fArr[0];
        float f11 = f9 - fArr[1];
        float max = Math.max(1.0f, (float) Math.hypot(f10, f11));
        if (max > hl.M(6.0f)) {
            f3 = f10 / max;
        } else {
            f3 = 0.0f;
        }
        cxcVar.U = f3;
        if (max > hl.M(6.0f)) {
            f4 = f11 / max;
        } else {
            f4 = 1.0f;
        }
        cxcVar.V = f4;
        bxc bxcVar7 = cxcVar.k;
        bxcVar7.a(0.9f);
        bxcVar7.b = 0.0f;
        if (z) {
            float min = Math.min(hl.M(110.0f), 0.32f * max);
            if (f10 >= 0.0f) {
                f8 = -1.0f;
            }
            bxcVar2.a(0.0f);
            bxcVar2.c = ((-f11) / max) * min * f8 * 20.0f;
            bxcVar.a(0.0f);
            bxcVar.c = irb.B(min, 0.5f, (f10 / max) * min * f8, 20.0f);
        }
        P();
        h0();
    }

    public final void L(cxc cxcVar, TL_stories.MediaAreaCoordinates mediaAreaCoordinates, boolean z) {
        cxcVar.h.a((float) (mediaAreaCoordinates.w / 23.100000381469727d));
        cxcVar.i.a(c((float) mediaAreaCoordinates.rotation));
        cxcVar.N = z;
        cxcVar.e.a((((float) mediaAreaCoordinates.x) / 100.0f) * this.Z0);
        cxcVar.f.a((((float) mediaAreaCoordinates.y) / 100.0f) * this.a1);
        cxcVar.g.a(1.0f);
        cxcVar.j.a(0.0f);
        cxcVar.k.a(0.0f);
        cxcVar.n.a(0.0f);
        cxcVar.o.a(0.0f);
        cxcVar.l.a(0.0f);
        cxcVar.H = (byte) 2;
        long j = this.O0 + 1;
        this.O0 = j;
        cxcVar.I = j;
        cxcVar.m.a(1.0f);
        if (cxcVar.J == 0) {
            long j2 = this.S0 + 1;
            this.S0 = j2;
            cxcVar.J = j2;
        }
        if (cxcVar.a.equals(this.Q0)) {
            this.U0 = cxcVar;
            this.T0 = cxcVar;
            this.V0 = 1.0f;
            e();
        }
    }

    public final float[] M(float f, float f2) {
        float[] fArr = {f, f2};
        this.r.mapPoints(fArr);
        return fArr;
    }

    public final void N(cxc cxcVar, float f, float f2) {
        float A;
        bxc bxcVar = cxcVar.e;
        bxc bxcVar2 = cxcVar.h;
        float[] M = M(bxcVar.a, cxcVar.f.a);
        boolean z = false;
        float t = Utilities.t(f, f2, M[0], M[1]);
        if (Float.isNaN(this.F0)) {
            this.F0 = t;
            this.G0 = bxcVar2.b;
        }
        if (Math.abs(t - this.F0) > hl.M(5.0f)) {
            bxc bxcVar3 = cxcVar.q;
            bxcVar3.d = 700.0f;
            bxcVar3.e = 1.0f;
            bxcVar3.b = 1.0f;
        }
        float M2 = hl.M(32.0f) / V();
        boolean z2 = this.j0;
        float f3 = this.G0;
        float f4 = this.F0;
        if (z2) {
            A = (f3 * t) / Math.max(1.0f, f4);
        } else {
            A = se4.A(1.21f, M2, (t - f4) / hl.M(110.0f), f3);
        }
        bxcVar2.d = 900.0f;
        bxcVar2.e = 1.0f;
        bxcVar2.b = Math.max(M2, Math.min(1.21f, A));
        if (t < hl.M(14.0f)) {
            this.C0 = Float.NaN;
            return;
        }
        float degrees = (float) Math.toDegrees(Math.atan2(f2 - M[1], f - M[0]));
        if (!Float.isNaN(this.C0)) {
            this.D0 = c(degrees - this.C0) + this.D0;
        }
        this.C0 = degrees;
        float f5 = this.E0 + this.D0;
        float round = Math.round(f5 / 90.0f) * 90;
        if (Math.abs(f5 - round) < 5.0f) {
            z = true;
        }
        if (z && !this.M0) {
            performHapticFeedback(4);
        }
        this.M0 = z;
        bxc bxcVar4 = cxcVar.i;
        bxcVar4.d = 900.0f;
        bxcVar4.e = 0.95f;
        if (z) {
            f5 = round;
        }
        bxcVar4.b = f5;
    }

    public final void P() {
        if (!this.b && this.Z0 > 0.0f && this.a1 > 0.0f) {
            SharedPreferences.Editor edit = this.e.edit();
            for (cxc cxcVar : this.f.values()) {
                boolean b = cxcVar.b();
                String str = cxcVar.a;
                if (b) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", cxcVar.e.b / this.Z0);
                        jSONObject.put("y", cxcVar.f.b / this.a1);
                        jSONObject.put("r", cxcVar.i.b);
                        jSONObject.put("s", cxcVar.h.b);
                        jSONObject.put("q", cxcVar.N);
                        edit.putString(str, jSONObject.toString());
                    } catch (Exception unused) {
                    }
                } else {
                    edit.remove(str);
                }
            }
            String str2 = this.Q0;
            if (str2 == null) {
                edit.remove("style");
            } else {
                edit.putString("style", str2);
            }
            edit.apply();
        }
    }

    public final float Q(cxc cxcVar) {
        return (((1.0f - (cxcVar.q.a * 0.9f)) * cxcVar.l.a * 0.04f) + 1.0f) * V() * cxcVar.g.a * cxcVar.h.a;
    }

    public final void R() {
        if (!this.e1 || this.g1 != 0) {
            return;
        }
        if (!this.b1 && (this.q0 || !B())) {
            hl.e3(this.h1, 1000L);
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
            cxc cxcVar = (cxc) obj;
            boolean b = cxcVar.b();
            String str2 = cxcVar.a;
            if (b) {
                sb.append(str2);
                sb.append(':');
                sb.append(z(c0(cxcVar)));
                sb.append(';');
                if (str2.equals(this.Q0) && m(cxcVar)) {
                    str = str2;
                }
            }
        }
        if (b00.k(sb, "bg:", str).equals(this.d1)) {
            this.e1 = false;
            return;
        }
        TL_wallet.setCardStickers setcardstickers = new TL_wallet.setCardStickers();
        ArrayList H2 = H();
        int size2 = H2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = H2.get(i2);
            i2++;
            cxc cxcVar2 = (cxc) obj2;
            boolean b2 = cxcVar2.b();
            String str3 = cxcVar2.a;
            if (b2) {
                TL_wallet.inputWalletCardSticker inputwalletcardsticker = new TL_wallet.inputWalletCardSticker();
                inputwalletcardsticker.nft_address = str3;
                inputwalletcardsticker.coordinates = c0(cxcVar2);
                setcardstickers.stickers.add(inputwalletcardsticker);
                if (str3.equals(this.Q0) && m(cxcVar2)) {
                    setcardstickers.bg_nft_address = str3;
                }
            }
        }
        this.e1 = false;
        int currentAccount = this.a.getCurrentAccount();
        TL_wallet.card cardVar = this.c1;
        TL_wallet.card cardVar2 = new TL_wallet.card();
        TL_wallet.card cardVar3 = this.c1;
        if (cardVar3 != null) {
            cardVar2.address = cardVar3.address;
            cardVar2.balance = cardVar3.balance;
        }
        ArrayList<TL_wallet.inputWalletCardSticker> arrayList = setcardstickers.stickers;
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            TL_wallet.inputWalletCardSticker inputwalletcardsticker2 = arrayList.get(i3);
            i3++;
            TL_wallet.inputWalletCardSticker inputwalletcardsticker3 = inputwalletcardsticker2;
            cxc cxcVar3 = (cxc) this.f.get(inputwalletcardsticker3.nft_address);
            if (cxcVar3 != null && cxcVar3.b != null) {
                TL_wallet.cardSticker cardsticker = new TL_wallet.cardSticker();
                cardsticker.nft = cxcVar3.b;
                cardsticker.coordinates = inputwalletcardsticker3.coordinates;
                cardVar2.stickers.add(cardsticker);
                if (inputwalletcardsticker3.nft_address.equals(setcardstickers.bg_nft_address)) {
                    cardVar2.bg_nft_item = cxcVar3.b;
                }
            }
        }
        g0(currentAccount, cardVar2);
        this.g1 = ConnectionsManager.getInstance(currentAccount).sendRequestTyped(setcardstickers, new ic((byte) 0), new rn1(this, currentAccount, cardVar, (byte) 5));
    }

    public final TL_wallet.cardSticker S(String str) {
        ArrayList<TL_wallet.cardSticker> arrayList;
        TL_wallet.card cardVar = this.c1;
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

    public final void T(rwc rwcVar) {
        int i;
        int i2;
        removeCallbacks(this.B1);
        this.t0 = true;
        this.q0 = false;
        getParent().requestDisallowInterceptTouchEvent(false);
        VelocityTracker velocityTracker = this.P0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.P0 = null;
        }
        rwcVar.animate().cancel();
        rwcVar.n(rwcVar.getScaleX() * rwcVar.z0);
        rwcVar.setScaleX(1.0f);
        rwcVar.setScaleY(1.0f);
        rwcVar.m(1.0f, 150L, null);
        final cxc w = w(rwcVar.x0);
        String str = w.a;
        if (!b(w) && !w.b()) {
            this.t0 = false;
            return;
        }
        jw5 L = jw5.L(this.a, rwcVar);
        L.s = (short) 51;
        if (m(w) || str.equals(this.Q0)) {
            if (str.equals(this.Q0)) {
                i = 2131742745;
            } else {
                i = 2131742751;
            }
            L.b(2131232105, xd6.M0(i, null), new Runnable(this) {
                public final dxc b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    cxc cxcVar = w;
                    dxc dxcVar = this.b;
                    switch (b) {
                        case 0:
                            dxcVar.e0(cxcVar);
                            return;
                        default:
                            dxcVar.d0(cxcVar.b);
                            return;
                    }
                }
            }, false);
        }
        if (w.b()) {
            i2 = 2131742744;
        } else {
            i2 = 2131742752;
        }
        L.b(2131232390, xd6.M0(i2, null), new Runnable(this) {
            public final dxc b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                cxc cxcVar = w;
                dxc dxcVar = this.b;
                switch (b) {
                    case 0:
                        dxcVar.e0(cxcVar);
                        return;
                    default:
                        dxcVar.d0(cxcVar.b);
                        return;
                }
            }
        }, false);
        L.p = new twc(this, (byte) 0);
        L.c0();
        performHapticFeedback(0);
    }

    public final float V() {
        return this.Z0 * 0.231f;
    }

    public final void W(cxc cxcVar) {
        if (cxcVar.a.equals(this.Q0)) {
            l();
        }
        cxcVar.N = false;
        g(cxcVar);
        rwc j = j(cxcVar);
        if (j != null) {
            j.setScaleX(0.93f);
            j.setScaleY(0.93f);
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
        }
        performHapticFeedback(3);
        P();
        h0();
    }

    public final void X(cxc cxcVar, float f, float f2) {
        boolean z;
        float[] fArr;
        boolean z2;
        this.i0 = null;
        this.n0 = true;
        if (this.L0 == 2) {
            z = true;
        } else {
            z = false;
        }
        this.p0 = z;
        if (this.i1) {
            if (cxcVar == this.l1 && !z) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.j1 = z2;
            this.k1 = false;
            this.i1 = false;
            ef7.e1().edit().putBoolean("walletcardstickerhint", true).apply();
        }
        boolean z3 = cxcVar.N;
        bxc bxcVar = cxcVar.m;
        bxc bxcVar2 = cxcVar.f;
        bxc bxcVar3 = cxcVar.e;
        float f3 = 1.0f;
        if (z3) {
            cxcVar.N = false;
            bxc bxcVar4 = cxcVar.h;
            bxcVar4.d = 420.0f;
            bxcVar4.e = 0.8f;
            bxcVar4.b = 1.0f;
        }
        rwc j = j(cxcVar);
        if (j != null) {
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
        }
        this.u0 = false;
        if (this.p0) {
            fArr = M(bxcVar3.a, bxcVar2.a);
        } else {
            RectF b0 = b0(cxcVar);
            if (b0 == null) {
                return;
            }
            float[] fArr2 = {b0.centerX(), b0.centerY()};
            bxc bxcVar5 = cxcVar.g;
            bxcVar5.d = 500.0f;
            bxcVar5.e = 0.75f;
            bxcVar5.a((f(cxcVar) * b0.width()) / V());
            bxcVar.a(0.0f);
            ((zuc) this.d.c).U0(0L);
            fArr = fArr2;
        }
        bxcVar3.d = 1100.0f;
        bxcVar3.e = 0.9f;
        bxcVar3.a(fArr[0]);
        bxcVar2.d = 1100.0f;
        bxcVar2.e = 0.9f;
        bxcVar2.a(fArr[1]);
        cxcVar.H = (byte) 3;
        long j2 = this.O0 + 1;
        this.O0 = j2;
        cxcVar.I = j2;
        bxcVar.b = 1.0f;
        bxc bxcVar6 = cxcVar.j;
        bxcVar6.d = 320.0f;
        bxcVar6.e = 0.75f;
        bxcVar6.b = 1.0f;
        cxcVar.l.a(0.0f);
        this.A0 = fArr[0] - f;
        this.B0 = fArr[1] - f2;
        if (!this.p0) {
            f3 = 0.0f;
        }
        this.O.b = f3;
        performHapticFeedback(3);
    }

    public final void Y(cxc cxcVar, boolean z) {
        this.T0 = this.U0;
        this.U0 = cxcVar;
        this.V0 = 0.0f;
        this.Y0 = z;
        if (cxcVar != null) {
            this.W0 = cxcVar.e.b / this.Z0;
            this.X0 = cxcVar.f.b / this.a1;
        }
        h0();
    }

    public final boolean Z(float r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dxc.Z(float):boolean");
    }

    public final void a() {
        this.r0 = false;
        removeCallbacks(this.C1);
        removeCallbacks(this.B1);
        this.h0 = null;
        VelocityTracker velocityTracker = this.P0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.P0 = null;
        }
        h0();
    }

    public final void a0(defpackage.p45 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dxc.a0(p45):void");
    }

    public final RectF b0(cxc cxcVar) {
        rwc j = j(cxcVar);
        if (j != null && j.isShown()) {
            Matrix matrix = this.w;
            lvc.k(j, matrix);
            Matrix matrix2 = this.x;
            lvc.k(this, matrix2);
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

    public final TL_stories.TL_mediaAreaCoordinates c0(cxc cxcVar) {
        TL_stories.TL_mediaAreaCoordinates tL_mediaAreaCoordinates = new TL_stories.TL_mediaAreaCoordinates();
        float V = V() * cxcVar.h.b;
        tL_mediaAreaCoordinates.x = O((cxcVar.e.b / this.Z0) * 100.0f);
        tL_mediaAreaCoordinates.y = O((cxcVar.f.b / this.a1) * 100.0f);
        tL_mediaAreaCoordinates.w = O((V / this.Z0) * 100.0f);
        tL_mediaAreaCoordinates.h = O((V / this.a1) * 100.0f);
        float f = cxcVar.i.b % 360.0f;
        if (f < 0.0f) {
            f += 360.0f;
        }
        tL_mediaAreaCoordinates.rotation = O(f);
        return tL_mediaAreaCoordinates;
    }

    public final void d(TL_wallet.card cardVar) {
        String str;
        cxc cxcVar;
        cxc cxcVar2;
        byte b;
        this.c1 = cardVar;
        this.d1 = U(cardVar);
        if (!this.e1 && this.g1 == 0 && !this.q0) {
            TL_wallet.nftItem nftitem = cardVar.bg_nft_item;
            cxc cxcVar3 = null;
            if (nftitem == null) {
                str = null;
            } else {
                str = nftitem.address;
            }
            boolean equals = TextUtils.equals(str, this.Q0);
            if (!equals) {
                this.Q0 = str;
                this.R0 = null;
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
                    cxcVar3 = w(nftitem3);
                }
                this.T0 = cxcVar3;
                this.U0 = cxcVar3;
                this.V0 = 1.0f;
                e();
                h0();
            } else if (!B()) {
                h0();
            } else {
                this.f1 = true;
                ArrayList H = H();
                int size2 = H.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = H.get(i2);
                    i2++;
                    cxc cxcVar4 = (cxc) obj;
                    if (cxcVar4.K && (b = cxcVar4.H) != 3 && b != 4 && b != 5) {
                        TL_wallet.cardSticker S = S(cxcVar4.a);
                        if (S != null) {
                            if (!cxcVar4.b() || !z(c0(cxcVar4)).equals(z(S.coordinates))) {
                                L(cxcVar4, S.coordinates, cxcVar4.N);
                            }
                        } else if (cxcVar4.b()) {
                            F(cxcVar4);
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
                            cxcVar2 = null;
                        } else {
                            cxcVar2 = (cxc) linkedHashMap.get(nftitem4.address);
                        }
                        if (cxcVar2 != null && cxcVar2.H == 2) {
                            long j = this.O0 + 1;
                            this.O0 = j;
                            cxcVar2.I = j;
                        }
                    }
                }
                if (!equals) {
                    String str2 = this.Q0;
                    if (str2 == null) {
                        cxcVar = null;
                    } else {
                        cxcVar = (cxc) linkedHashMap.get(str2);
                    }
                    if (cxcVar != null && cxcVar.b()) {
                        Y(cxcVar, false);
                    } else {
                        Y(null, true);
                    }
                }
                this.f1 = false;
                P();
                h0();
            }
        }
    }

    public final void d0(TL_wallet.nftItem nftitem) {
        if (!B()) {
            return;
        }
        cxc w = w(nftitem);
        if (w.b()) {
            if (this.d.o()) {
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
        cxc cxcVar = this.T0;
        if (cxcVar == null) {
            stargiftattributebackdrop = null;
        } else {
            stargiftattributebackdrop = cxcVar.t;
        }
        float[] i = swc.i(stargiftattributebackdrop);
        cxc cxcVar2 = this.U0;
        if (cxcVar2 == null) {
            stargiftattributebackdrop2 = null;
        } else {
            stargiftattributebackdrop2 = cxcVar2.t;
        }
        float[] i2 = swc.i(stargiftattributebackdrop2);
        boolean z = this.Y0;
        float f = this.V0;
        float f2 = 1.0f;
        if (z) {
            pow = irb.B(f, 2.0f, 3.0f, f * f);
        } else {
            pow = 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
        }
        float[] fArr = new float[18];
        float f3 = i[0];
        float f4 = i[1];
        float f5 = i[2];
        float f6 = i2[0];
        float f7 = i2[1];
        float f8 = i2[2];
        float f9 = this.W0;
        float f10 = this.X0;
        if (!this.Y0) {
            f2 = 0.0f;
        }
        System.arraycopy(new float[]{f3, f4, f5, f6, f7, f8, f9, f10, pow, f2}, 0, fArr, 0, 10);
        cxc cxcVar3 = this.T0;
        if (cxcVar3 == null) {
            stargiftattributebackdrop3 = null;
        } else {
            stargiftattributebackdrop3 = cxcVar3.t;
        }
        swc.m(fArr, 0, stargiftattributebackdrop3);
        cxc cxcVar4 = this.U0;
        if (cxcVar4 == null) {
            stargiftattributebackdrop4 = null;
        } else {
            stargiftattributebackdrop4 = cxcVar4.t;
        }
        swc.m(fArr, 1, stargiftattributebackdrop4);
        this.c.setStickerStyle(fArr);
    }

    public final void e0(cxc cxcVar) {
        String str = cxcVar.a;
        if (str.equals(this.Q0)) {
            l();
        } else if (m(cxcVar)) {
            this.Q0 = str;
            if (cxcVar.b()) {
                Y(cxcVar, false);
                k();
            } else {
                this.R0 = str;
                f0(cxcVar);
                if (cxcVar.H == 0) {
                    this.R0 = null;
                    this.Q0 = null;
                } else {
                    k();
                }
            }
            P();
        }
    }

    public final float f(cxc cxcVar) {
        rwc j = j(cxcVar);
        if (j != null) {
            de0 de0Var = j.E;
            if (j.getWidth() > 0 && de0Var.getWidth() > 0) {
                return ((de0Var.getWidth() / j.getWidth()) * 288.0f) / 268.0f;
            }
            return 0.77f;
        }
        return 0.77f;
    }

    public final void f0(cxc cxcVar) {
        ((zuc) this.d.c).U0(2600L);
        if (B()) {
            float[] y = y(cxcVar, Float.NaN, Float.NaN, true);
            RectF b0 = b0(cxcVar);
            if (y != null && b0 != null) {
                cxcVar.g.a((f(cxcVar) * b0.width()) / V());
                cxcVar.m.a(0.0f);
                cxcVar.j.a(1.0f);
                float[] fArr = {b0.centerX(), b0.centerY()};
                this.s.mapPoints(fArr);
                J(cxcVar, fArr, y, true);
                performHapticFeedback(3);
                return;
            }
            rwc j = j(cxcVar);
            if (j != null) {
                j.animate().rotation(3.0f).setDuration(90L).withEndAction(new uwc(j, (byte) 0)).start();
            }
        }
    }

    public final void g(cxc cxcVar) {
        cxcVar.H = (byte) 0;
        cxcVar.J = 0L;
        cxcVar.g.a(1.0f);
        cxcVar.h.a(1.0f);
        cxcVar.i.a(0.0f);
        cxcVar.m.a(0.0f);
        cxcVar.j.a(0.0f);
        cxcVar.k.a(0.0f);
        rwc j = j(cxcVar);
        if (j != null) {
            j.animate().cancel();
            j.setScaleX(1.0f);
            j.setScaleY(1.0f);
        }
    }

    public final float h() {
        return (getHeight() - hl.M(64.0f)) - hl.n;
    }

    public final void h0() {
        if (!this.b1 && isAttachedToWindow()) {
            ywc ywcVar = this.F1;
            removeCallbacks(ywcVar);
            postOnAnimation(ywcVar);
        }
    }

    public final void i(rwc rwcVar) {
        float f;
        ArrayList arrayList = this.h;
        if (!arrayList.contains(rwcVar)) {
            arrayList.add(rwcVar);
        }
        cxc w = w(rwcVar.x0);
        if (w.H == 0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        rwcVar.k(w.R, false, f);
        h0();
    }

    public final rwc j(cxc cxcVar) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rwc rwcVar = (rwc) obj;
            if (rwcVar.isAttachedToWindow() && rwcVar.x0.address.equals(cxcVar.a)) {
                return rwcVar;
            }
        }
        return null;
    }

    public final void k() {
        if (!this.b && !this.f1) {
            this.e1 = true;
            twc twcVar = this.h1;
            hl.r(twcVar);
            hl.e3(twcVar, 1500L);
        }
    }

    public final void l() {
        this.R0 = null;
        this.Q0 = null;
        Y(null, true);
        P();
        k();
    }

    public final boolean m(cxc cxcVar) {
        if (b(cxcVar) && G(this.a.getCurrentAccount(), cxcVar.b.gift.slug)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.z1);
        getViewTreeObserver().addOnPreDrawListener(this.A1);
        for (cxc cxcVar : this.f.values()) {
            cxcVar.c.I();
            cxcVar.d.I();
        }
        h0();
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this.z1);
        getViewTreeObserver().removeOnPreDrawListener(this.A1);
        removeCallbacks(this.F1);
        removeCallbacks(this.B1);
        for (cxc cxcVar : this.f.values()) {
            cxcVar.c.K();
            cxcVar.d.K();
        }
        this.N0 = 0L;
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
        cxc cxcVar;
        dxc dxcVar = this;
        Canvas canvas2 = canvas;
        if (dxcVar.B()) {
            float f8 = dxcVar.O.a;
            int i3 = (f8 > 0.01f ? 1 : (f8 == 0.01f ? 0 : -1));
            RectF rectF2 = dxcVar.I;
            ?? r10 = 0;
            Paint paint2 = dxcVar.y;
            if (i3 < 0) {
                f2 = 0.0f;
                i = 0;
                f = 0.4f;
                f3 = 2.0f;
                f4 = 0.6f;
            } else {
                float max = Math.max(0.0f, Math.min(1.2f, dxcVar.P.a));
                float l = Utilities.l(max);
                f = 0.4f;
                Paint paint3 = dxcVar.H;
                paint3.setTextSize(hl.M(15.0f));
                f2 = 0.0f;
                f3 = 2.0f;
                float measureText = (((paint3.measureText(xd6.M0(2131746040, null)) + hl.M(72.0f)) - hl.M(56.0f)) * max) + hl.M(56.0f);
                canvas2.save();
                f4 = 0.6f;
                canvas2.translate(dxcVar.getWidth() / 2.0f, ((1.0f - f8) * hl.M(90.0f)) + dxcVar.h());
                float f9 = (f8 * 0.4f) + 0.6f;
                canvas2.scale(f9, f9);
                int i4 = xrb.d6;
                e eVar = dxcVar.a;
                paint2.setColor(fn2.f(l, xrb.v0(i4, eVar.getResourceProvider()), -1750963));
                paint2.setAlpha((int) (Utilities.l(f8) * 255.0f));
                float f10 = (-measureText) / 2.0f;
                float f11 = measureText / 2.0f;
                rectF2.set(f10, -hl.M(28.0f), f11, hl.M(28.0f));
                canvas2.drawRoundRect(rectF2, hl.M(28.0f), hl.M(28.0f), paint2);
                float M = (f10 + hl.M(30.0f)) * l;
                float M2 = hl.M(21.0f);
                int round = Math.round(dxcVar.d0.a);
                p59 p59Var = dxcVar.f0;
                p59Var.I(round, false, false);
                float f12 = M - M2;
                i = 0;
                float f13 = -M2;
                float f14 = M + M2;
                p59Var.setBounds((int) f12, (int) f13, (int) f14, (int) M2);
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(fn2.f(l, xrb.v0(xrb.G6, eVar.getResourceProvider()), -1), PorterDuff.Mode.SRC_IN);
                Paint paint4 = dxcVar.e0;
                paint4.setColorFilter(porterDuffColorFilter);
                paint4.setAlpha((int) (Utilities.l(f8) * 255.0f));
                canvas2 = canvas;
                int saveLayer = canvas2.saveLayer(f12, f13, f14, M2, paint4);
                p59Var.draw(canvas2);
                canvas2.restoreToCount(saveLayer);
                if (l > 0.02f) {
                    paint3.setColor(-1);
                    paint3.setAlpha((int) (Utilities.l((l - 0.4f) / 0.6f) * 255.0f));
                    Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                    canvas2.save();
                    canvas2.clipRect(hl.M(22.0f) + M, -hl.M(28.0f), f11 - hl.M(16.0f), hl.M(28.0f));
                    canvas2.drawText(xd6.M0(2131746040, null), M + hl.M(22.0f), (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f, paint3);
                    canvas2.restore();
                }
                canvas2.restore();
                r10 = 0;
            }
            paint2.setShader(r10);
            paint2.setColorFilter(r10);
            paint2.setAlpha(255);
            ArrayList H = dxcVar.H();
            int size = H.size();
            int i5 = i;
            while (i5 < size) {
                int i6 = i5 + 1;
                cxc cxcVar2 = (cxc) H.get(i5);
                bxc bxcVar = cxcVar2.e;
                bxc bxcVar2 = cxcVar2.i;
                float f15 = bxcVar.a;
                float f16 = cxcVar2.f.a;
                float V = dxcVar.V() * cxcVar2.g.a * cxcVar2.h.a;
                float f17 = cxcVar2.j.a;
                byte b = cxcVar2.H;
                if (b == 1 && cxcVar2.O && f17 > 0.3f) {
                    float[] M3 = dxcVar.M(f15 + cxcVar2.n.a, f16 + cxcVar2.o.a);
                    float f18 = M3[i];
                    float f19 = M3[1];
                    V = irb.A(f17, 0.15f, 1.0f, V);
                    f5 = f19;
                    f15 = f18;
                } else if (b == 3 || b == 4 || b == 5) {
                    f5 = f16;
                } else {
                    i5 = i6;
                }
                float f20 = V;
                Bitmap a = cxcVar2.a();
                if (a != null) {
                    if (f20 >= 1.0f) {
                        canvas2.save();
                        canvas2.rotate(bxcVar2.a, f15, f5);
                        Paint paint5 = paint2;
                        dxcVar.u(canvas2, cxcVar2, f15, (hl.M(5.0f) * f17) + hl.M(1.5f) + f5, irb.A(f17, 0.04f, 1.0f, f20), f17, 0.0f, 1.0f);
                        canvas.restore();
                        float l2 = Utilities.l(cxcVar2.m.a);
                        if (cxcVar2.H == 4 && cxcVar2.W > f4 && dxcVar.j(cxcVar2) != null) {
                            float l3 = Utilities.l((cxcVar2.W - f4) / f);
                            float f21 = (1.0f - ((3.0f - (l3 * f3)) * (l3 * l3))) * 0.45f;
                            float l4 = (1.0f - (Utilities.l(-cxcVar2.V) * f4)) * 0.55f;
                            if (l2 < 1.0f) {
                                paint5.setAlpha((int) ((1.0f - l2) * 255.0f));
                                i2 = size;
                                paint = paint5;
                                f7 = f20;
                                arrayList = H;
                                rectF = rectF2;
                                f6 = f5;
                                cxcVar = cxcVar2;
                                dxcVar.r(canvas, cxcVar2.v, f15, f6, f7, f21, l4, bxcVar2.a, cxcVar2.U, cxcVar2.V);
                            } else {
                                f6 = f5;
                                i2 = size;
                                f7 = f20;
                                cxcVar = cxcVar2;
                                paint = paint5;
                                arrayList = H;
                                rectF = rectF2;
                            }
                            if (l2 > f2) {
                                paint.setAlpha((int) (l2 * 255.0f));
                                canvas2 = canvas;
                                r(canvas2, a, f15, f6, f7, f21, l4, bxcVar2.a, cxcVar.U, cxcVar.V);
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
                            canvas2.rotate(bxcVar2.a, f15, f22);
                            float f23 = f20 / f3;
                            rectF.set(f15 - f23, f22 - f23, f15 + f23, f23 + f22);
                            if (l2 < 1.0f) {
                                paint.setAlpha((int) ((1.0f - l2) * 255.0f));
                                rect = null;
                                canvas2.drawBitmap(cxcVar2.v, (Rect) null, rectF, paint);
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
                        dxcVar = this;
                    }
                } else {
                    dxcVar = this;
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
        hl.C2(this.x1);
        hl.C2(this.y1);
        this.y1 = null;
        this.x1 = null;
        P();
        hl.r(this.h1);
        this.i0 = null;
        this.b1 = true;
        if (this.e1) {
            R();
        }
        this.f0.x(false);
        removeCallbacks(this.F1);
        removeCallbacks(this.B1);
        removeCallbacks(this.C1);
        VelocityTracker velocityTracker = this.P0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.P0 = null;
        }
        for (cxc cxcVar : this.f.values()) {
            cxcVar.c.K();
            cxcVar.d.K();
        }
        this.h.clear();
    }

    public final void q(defpackage.cxc r12, float r13, float r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dxc.q(cxc, float, float):void");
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
                    float[] fArr = this.K;
                    fArr[i5] = (((f21 * f7) - (f22 * f8)) * f26) + f;
                    fArr[i5 + 1] = dp1.g(f22, f7, f21 * f8, f26, f2) - (f24 * 0.15f);
                    int i6 = (int) (255.0f * f25);
                    this.L[i2] = Color.rgb(i6, i6, i6);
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
                canvas.drawBitmapMesh(bitmap, 14, 14, this.K, 0, this.L, 0, this.y);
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
        lvc lvcVar;
        Paint paint;
        RectF rectF6;
        int i2;
        dxc dxcVar;
        Canvas canvas2;
        int i3;
        int i4;
        float f7;
        dxc dxcVar2 = this;
        Canvas canvas3 = canvas;
        if (dxcVar2.Z0 > 0.0f) {
            Paint paint2 = dxcVar2.y;
            paint2.setShader(null);
            paint2.setColorFilter(null);
            ArrayList arrayList = dxcVar2.T;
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
                axc axcVar = (axc) obj;
                float f8 = axcVar.h / axcVar.f;
                if (f8 < 0.1f) {
                    f7 = f8 / 0.1f;
                } else {
                    float f9 = 1.0f - ((f8 - 0.1f) / 0.9f);
                    f7 = f9 * f9;
                }
                float A = irb.A(f7, 0.4f, 0.6f, axcVar.e);
                paint2.setColor(-1);
                paint2.setAlpha((int) (Utilities.l(f7) * 130.0f));
                canvas3.save();
                canvas3.translate(axcVar.a, axcVar.b);
                canvas3.rotate(axcVar.g);
                dxcVar2.U.rewind();
                float f10 = -A;
                float f11 = f10 * 2.0f;
                dxcVar2.U.moveTo(0.0f, f11);
                float f12 = A * 0.35f;
                float f13 = f10 * 0.35f;
                dxcVar2.U.lineTo(f12, f13);
                float f14 = A * 2.0f;
                dxcVar2.U.lineTo(f14, 0.0f);
                dxcVar2.U.lineTo(f12, f12);
                dxcVar2.U.lineTo(0.0f, f14);
                dxcVar2.U.lineTo(f13, f12);
                dxcVar2.U.lineTo(f11, 0.0f);
                dxcVar2.U.lineTo(f13, f13);
                dxcVar2.U.close();
                canvas3.drawPath(dxcVar2.U, paint2);
                canvas3.restore();
            }
            paint2.setAlpha(255);
            ArrayList arrayList2 = dxcVar2.n;
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                zwc zwcVar = (zwc) obj2;
                float l = f2 - Utilities.l(zwcVar.c / 0.42f);
                float v = dp1.v(l, l, l, f2);
                Paint paint3 = dxcVar2.G;
                paint3.setColor(i);
                paint3.setAlpha((int) (l * 90.0f));
                paint3.setStrokeWidth(hl.M(2.4f) * l);
                canvas3.drawCircle(zwcVar.a, zwcVar.b, irb.A(v, 0.43f, 0.42f, dxcVar2.V()), paint3);
                f = f;
                i = -1;
                f2 = 1.0f;
            }
            float f15 = f;
            float l2 = Utilities.l(dxcVar2.r1.a);
            if (l2 >= 0.01f && dxcVar2.D()) {
                Paint paint4 = dxcVar2.t1;
                paint4.setAlpha((int) (22.0f * l2));
                canvas3.drawPath(dxcVar2.v1, paint4);
                float M = hl.M(6.0f);
                float M2 = hl.M(4.5f);
                float f16 = M + M2;
                DashPathEffect dashPathEffect = new DashPathEffect(new float[]{M, M2}, f16 - ((dxcVar2.o1 * hl.M(18.0f)) % f16));
                Paint paint5 = dxcVar2.s1;
                paint5.setPathEffect(dashPathEffect);
                paint5.setStrokeWidth(hl.M(3.2f));
                paint5.setColor(Color.argb((int) (40.0f * l2), 0, 18, 48));
                canvas3.drawPath(dxcVar2.v1, paint5);
                paint5.setStrokeWidth(hl.M(1.8f));
                paint5.setColor(Color.argb((int) (l2 * 180.0f), 255, 255, 255));
                canvas3.drawPath(dxcVar2.v1, paint5);
            }
            float z = b00.z(dxcVar2.b0, 0.6f, dxcVar2.c0, 10.0f);
            Matrix matrix = dxcVar2.a0;
            matrix.setScale(dxcVar2.Z0 * 1.5f, 1.0f);
            matrix.postRotate(-24.0f);
            float f17 = dxcVar2.Z0;
            matrix.postTranslate(b00.x(z, f17, 0.45f, (-f17) * 0.25f), 0.0f);
            dxcVar2.W.setLocalMatrix(matrix);
            lvc lvcVar2 = dxcVar2.c;
            ArrayList<RectF> stickerObstacles = lvcVar2.getStickerObstacles();
            RectF rectF7 = stickerObstacles.get(0);
            RectF rectF8 = stickerObstacles.get(1);
            RectF rectF9 = stickerObstacles.get(2);
            RectF rectF10 = stickerObstacles.get(3);
            RectF rectF11 = stickerObstacles.get(4);
            RectF rectF12 = stickerObstacles.get(5);
            ArrayList H = dxcVar2.H();
            int size3 = H.size();
            int i7 = 0;
            float f18 = 0.0f;
            float f19 = 0.0f;
            float f20 = 0.0f;
            float f21 = 0.0f;
            while (i7 < size3) {
                int i8 = i7 + 1;
                cxc cxcVar = (cxc) H.get(i7);
                byte b = cxcVar.H;
                bxc bxcVar = cxcVar.f;
                ArrayList arrayList3 = H;
                bxc bxcVar2 = cxcVar.e;
                lvc lvcVar3 = lvcVar2;
                bxc bxcVar3 = cxcVar.j;
                int i9 = size3;
                bxc bxcVar4 = cxcVar.i;
                Paint paint6 = paint2;
                bxc bxcVar5 = cxcVar.k;
                bxc bxcVar6 = cxcVar.p;
                if (b != 2 && (b != 1 || (cxcVar.O && bxcVar3.a > 0.3f))) {
                    rectF2 = rectF12;
                    rectF3 = rectF8;
                    rectF = rectF9;
                    rectF4 = rectF10;
                    rectF5 = rectF11;
                    rectF6 = rectF7;
                    lvcVar = lvcVar3;
                    paint = paint6;
                    dxcVar = dxcVar2;
                    canvas2 = canvas;
                } else {
                    Bitmap a = cxcVar.a();
                    float f22 = cxcVar.l.a;
                    float l3 = Utilities.l(cxcVar.r.a);
                    rectF = rectF9;
                    rectF2 = rectF12;
                    float A2 = irb.A(l3, 0.2f, 0.8f, (((1.0f - (cxcVar.q.a * 0.9f)) * 0.04f * f22) + 1.0f) * dxcVar2.V() * cxcVar.g.a * cxcVar.h.a);
                    if (a != null && A2 >= 1.0f) {
                        float max = Math.max(bxcVar3.a, 0.7f * f22);
                        float M3 = (hl.M(9.0f) * max) + hl.M(1.5f);
                        RectF rectF13 = rectF8;
                        float sin = ((float) Math.sin(Math.toRadians(dxcVar2.c0))) * M3 * 2.2f;
                        float sin2 = ((float) Math.sin(Math.toRadians(dxcVar2.b0))) * M3 * 2.2f;
                        float f23 = bxcVar2.a + cxcVar.n.a + sin;
                        float M4 = ((bxcVar.a + cxcVar.o.a) + sin2) - (hl.M(4.0f) * max);
                        float f24 = bxcVar2.a - (sin * 0.3f);
                        float f25 = (M3 * 0.22f) + (bxcVar.a - (sin2 * 0.3f));
                        float l4 = Utilities.l((f22 * 1.5f) + (3.0f * max) + bxcVar6.a + bxcVar5.a);
                        RectF rectF14 = dxcVar2.G1;
                        rectF14.set(Math.min(f23, f24) - A2, Math.min(M4, f25) - A2, Math.max(f23, f24) + A2, Math.max(M4, f25) + A2);
                        boolean intersects = RectF.intersects(rectF14, rectF10);
                        float f26 = A2 * f15;
                        rectF4 = rectF10;
                        RectF rectF15 = dxcVar2.I;
                        rectF15.set(f23 - f26, M4 - f26, f23 + f26, M4 + f26);
                        f18 = Math.max(f18, Math.max(n(rectF15, rectF7), n(rectF15, rectF11)) * l3);
                        f19 = Math.max(f19, n(rectF15, rectF13) * l3);
                        f20 = Math.max(f20, n(rectF15, rectF2) * l3);
                        f21 = Math.max(f21, n(rectF15, rectF) * l3);
                        if (intersects) {
                            i2 = canvas.saveLayer(rectF14, null);
                        } else {
                            i2 = -1;
                        }
                        canvas.save();
                        canvas.rotate(bxcVar4.a, f24, f25);
                        rectF3 = rectF13;
                        float f27 = bxcVar6.a;
                        rectF2 = rectF2;
                        rectF5 = rectF11;
                        int i10 = i2;
                        u(canvas, cxcVar, f24, f25, irb.A(f27, 0.07f, (0.08f * max) + 0.97f, A2), Math.max(max, bxcVar5.a * 0.5f), bxcVar6.a, l4 * l3);
                        canvas.restore();
                        float f28 = f23 - A2;
                        float f29 = M4 - A2;
                        float f30 = f23 + A2;
                        float f31 = M4 + A2;
                        int saveLayer = canvas.saveLayer(f28, f29, f30, f31, null);
                        paint6.setAlpha((int) (l3 * 255.0f));
                        float f32 = bxcVar5.a;
                        if (f32 > 0.004f) {
                            paint = paint6;
                            lvcVar = lvcVar3;
                            rectF6 = rectF7;
                            r(canvas, a, f23, M4, A2, f32, 1.0f, bxcVar4.a, cxcVar.U, cxcVar.V);
                            dxcVar = this;
                            canvas2 = canvas;
                            i3 = saveLayer;
                            i4 = i10;
                        } else {
                            dxcVar = this;
                            canvas2 = canvas;
                            paint = paint6;
                            i3 = saveLayer;
                            i4 = i10;
                            lvcVar = lvcVar3;
                            rectF6 = rectF7;
                            canvas2.save();
                            canvas2.rotate(bxcVar4.a, f23, M4);
                            float f33 = A2 / 2.0f;
                            rectF15.set(f23 - f33, M4 - f33, f23 + f33, f33 + M4);
                            canvas2.drawBitmap(a, (Rect) null, rectF15, paint);
                            canvas2.restore();
                        }
                        paint.setAlpha(255);
                        canvas2.drawRect(f28, f29, f30, f31, dxcVar.V);
                        canvas2.restoreToCount(i3);
                        if (intersects) {
                            if (intersects) {
                                lvcVar.h(dxcVar.Z0, dxcVar.a1, dxcVar.J);
                                canvas2.drawPath(dxcVar.J, dxcVar.H1);
                            }
                            canvas2.restoreToCount(i4);
                        }
                    } else {
                        rectF3 = rectF8;
                        rectF4 = rectF10;
                        rectF5 = rectF11;
                        lvcVar = lvcVar3;
                        paint = paint6;
                        rectF6 = rectF7;
                        canvas3 = canvas;
                        f21 = f21;
                        dxcVar2 = dxcVar2;
                        f19 = f19;
                        lvcVar2 = lvcVar;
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
                dxcVar2 = dxcVar;
                lvcVar2 = lvcVar;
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
            dxc dxcVar3 = dxcVar2;
            Canvas canvas4 = canvas3;
            lvc lvcVar4 = lvcVar2;
            float f34 = f19;
            float f35 = f21;
            cxc cxcVar2 = dxcVar3.i0;
            if (cxcVar2 != null && cxcVar2.H == 2) {
                float f36 = cxcVar2.e.a + cxcVar2.n.a;
                float f37 = cxcVar2.f.a + cxcVar2.o.a;
                float Q = (dxcVar3.Q(cxcVar2) * 0.5f) + hl.M(9.0f);
                Paint paint7 = dxcVar3.k0;
                paint7.setColor(-1);
                Paint.Style style = Paint.Style.STROKE;
                paint7.setStyle(style);
                paint7.setStrokeCap(Paint.Cap.ROUND);
                paint7.setStrokeWidth(hl.M(2.0f));
                if (paint7.getPathEffect() == null) {
                    paint7.setPathEffect(new DashPathEffect(new float[]{hl.M(10.0f), hl.M(10.0f)}, 0.5f));
                }
                paint7.setShadowLayer(hl.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint8 = dxcVar3.m0;
                f3 = f35;
                paint8.setColor(-1);
                paint8.setStyle(style);
                paint8.setStrokeWidth(hl.M(2.66f));
                paint8.setShadowLayer(hl.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint9 = dxcVar3.l0;
                paint9.setColor(-15033089);
                canvas4.save();
                canvas4.rotate(cxcVar2.i.a, f36, f37);
                float f38 = f36 - Q;
                float f39 = f37 - Q;
                float f40 = f36 + Q;
                float f41 = f37 + Q;
                f4 = f34;
                f5 = f20;
                canvas4.drawArc(f38, f39, f40, f41, 0.0f, 180.0f, false, paint7);
                canvas.drawArc(f38, f39, f40, f41, 180.0f, 180.0f, false, paint7);
                for (int i11 = -1; i11 <= 1; i11 += 2) {
                    float f42 = (i11 * Q) + f36;
                    canvas.drawCircle(f42, f37, hl.M(5.66f), paint8);
                    canvas.drawCircle(f42, f37, hl.M(4.66f), paint9);
                }
                canvas.restore();
            } else {
                f3 = f35;
                f4 = f34;
                f5 = f20;
            }
            ivc ivcVar = lvcVar4.O;
            float round = Math.round(f3 * 20.0f) / 20.0f;
            if (round != lvcVar4.K) {
                lvcVar4.K = round;
                lvcVar4.I.invalidate();
            }
            if (Math.max(f5, f18) > 0.0f) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            if (f6 != lvcVar4.h) {
                lvcVar4.h = f6;
                ivcVar.invalidate();
            }
            float round2 = Math.round(f18 * 20.0f) / 20.0f;
            float round3 = Math.round(f4 * 20.0f) / 20.0f;
            if (round2 != lvcVar4.e0) {
                lvcVar4.e0 = round2;
                ivcVar.invalidate();
                lvcVar4.P.invalidate();
            }
            if (round3 != lvcVar4.f0) {
                lvcVar4.f0 = round3;
                lvcVar4.H.invalidate();
            }
        }
    }

    public final void t(Canvas canvas, cxc cxcVar, float f, float f2, boolean z) {
        float f3;
        ImageReceiver imageReceiver = cxcVar.d;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = cxcVar.t;
        Bitmap n = imageReceiver.n();
        if (n != null && stargiftattributebackdrop != null) {
            canvas.save();
            Path path = this.J;
            float f4 = this.Z0;
            float f5 = this.a1;
            path.rewind();
            float f6 = 0.15f;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(0.0f, 0.0f, f4, f5, (f4 * 0.15f) / 2.0f, (f5 * 0.15f) / 1.212122f, direction);
            canvas.clipPath(this.J);
            this.c.h(this.Z0, this.a1, this.J);
            canvas.clipPath(this.J, Region.Op.DIFFERENCE);
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            if (i >= 0 && !z) {
                this.J.rewind();
                this.J.addCircle(this.W0 * this.Z0, this.X0 * this.a1, f2, direction);
                canvas.clipPath(this.J);
            }
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(stargiftattributebackdrop.pattern_color | (-16777216), PorterDuff.Mode.SRC_IN);
            Paint paint = this.y;
            paint.setColorFilter(porterDuffColorFilter);
            float f7 = this.Z0 / 336.0f;
            float f8 = this.a1 / 205.0f;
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
                    float B = f * f11 * irb.B(l, 2.0f, 3.0f, l * l);
                    if (i6 >= 0) {
                        float l2 = Utilities.l((f2 - Utilities.t(f9, f10, this.W0 * this.Z0, this.X0 * this.a1)) / hl.M(120.0f));
                        if (z) {
                            f12 = irb.B(l2, 0.8f, 1.0f, f12);
                            B *= 1.0f - Utilities.l(l2 * 1.6f);
                        } else {
                            f3 = f9;
                            f12 *= (((((float) Math.sin(l2 * 3.141592653589793d)) * 0.28f) + l2) * 0.8f) + 0.2f;
                            B *= Utilities.l(l2 * 1.6f);
                            paint.setAlpha((int) (B * 255.0f));
                            float f13 = f12 / 2.0f;
                            RectF rectF = this.I;
                            rectF.set(f3 - f13, f10 - f13, f3 + f13, f10 + f13);
                            canvas.drawBitmap(n, (Rect) null, rectF, paint);
                            i5 += 37;
                            f6 = f11;
                            i = i6;
                        }
                    }
                    f3 = f9;
                    paint.setAlpha((int) (B * 255.0f));
                    float f132 = f12 / 2.0f;
                    RectF rectF2 = this.I;
                    rectF2.set(f3 - f132, f10 - f132, f3 + f132, f10 + f132);
                    canvas.drawBitmap(n, (Rect) null, rectF2, paint);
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

    public final void u(Canvas canvas, cxc cxcVar, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 > 0.01f && cxcVar.w != null) {
            float f7 = (((0.05f * f4) + 1.0f) * ((f3 * 176.0f) / 128.0f)) / 2.0f;
            float f8 = f - f7;
            float f9 = f2 - f7;
            float f10 = f + f7;
            float f11 = f2 + f7;
            RectF rectF = this.I;
            rectF.set(f8, f9, f10, f11);
            Paint paint = this.y;
            int alpha = paint.getAlpha();
            paint.setColor(-16044452);
            float l = Utilities.l(cxcVar.m.a);
            paint.setAlpha((int) (l * Utilities.l((f5 * 0.12f) + (f4 * (-0.049999997f)) + 0.16f) * 255.0f * f6));
            canvas.drawBitmap(cxcVar.w, (Rect) null, rectF, paint);
            paint.setColor(-1);
            paint.setAlpha(alpha);
        }
    }

    public final cxc w(TL_wallet.nftItem nftitem) {
        String str = nftitem.address;
        LinkedHashMap linkedHashMap = this.f;
        cxc cxcVar = (cxc) linkedHashMap.get(str);
        if (cxcVar == null) {
            cxcVar = new cxc(this, nftitem);
            linkedHashMap.put(nftitem.address, cxcVar);
        }
        cxcVar.b = nftitem;
        return cxcVar;
    }

    public final void x(float r19, float r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dxc.x(float, float, boolean):void");
    }

    public final float[] y(cxc cxcVar, float f, float f2, boolean z) {
        boolean z2;
        float f3;
        float f4;
        float f5;
        ArrayList arrayList;
        float min;
        float f6;
        float f7;
        if (!z) {
            cxcVar.N = false;
            return new float[]{f, f2, cxcVar.h.b};
        }
        ArrayList<RectF> stickerObstacles = this.c.getStickerObstacles();
        float f8 = this.Z0 * 0.012f;
        int size = stickerObstacles.size();
        int i = 0;
        while (i < size) {
            RectF rectF = stickerObstacles.get(i);
            i++;
            float f9 = -f8;
            rectF.inset(f9, f9);
        }
        stickerObstacles.get(2).left -= this.Z0 * 0.035f;
        float M = hl.M(32.0f) / V();
        float f10 = cxcVar.h.b;
        cxcVar.N = false;
        ArrayList arrayList2 = new ArrayList();
        for (cxc cxcVar2 : this.f.values()) {
            if (cxcVar2 != cxcVar && cxcVar2.b()) {
                arrayList2.add(cxcVar2);
            }
        }
        if (!Float.isNaN(f) && !Float.isNaN(f2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && cxcVar == this.l1 && this.n1 != null && arrayList2.isEmpty()) {
            return (float[]) this.n1.clone();
        }
        if (!z2) {
            f3 = this.Z0 * 0.6f;
            f4 = this.a1 * 0.68f;
        } else {
            f3 = f;
            f4 = f2;
        }
        Random random = new Random((System.nanoTime() / 400000000) + (arrayList2.size() * 31) + (cxcVar.a.hashCode() * 7919));
        float e = tn8.e(random, 0.04f, 0.05f);
        float f11 = 0.5f;
        float nextFloat = (((random.nextFloat() - 0.5f) * 0.08f) + 0.5f) * this.Z0;
        float nextFloat2 = this.a1 * (((random.nextFloat() - 0.5f) * 0.08f) + 0.55f);
        float V = V() * M * 0.5f;
        float f12 = -3.4028235E38f;
        float[] fArr = null;
        float f13 = V;
        while (f13 <= this.a1 - V) {
            float f14 = f11;
            float f15 = V;
            while (true) {
                float f16 = this.Z0;
                if (f15 <= f16 - V) {
                    float min2 = Math.min(Math.min(f15, f16 - f15), Math.min(f13, this.a1 - f13));
                    float f17 = e;
                    float min3 = Math.min(Math.max(0.74f, 1.0f - (arrayList2.size() * e)) * f10, min2 / (V() * f14));
                    int size2 = stickerObstacles.size();
                    float f18 = M;
                    float f19 = f10;
                    int i2 = 0;
                    float f20 = Float.MAX_VALUE;
                    while (i2 < size2) {
                        ArrayList<RectF> arrayList3 = stickerObstacles;
                        RectF rectF2 = stickerObstacles.get(i2);
                        f20 = Math.min(f20, Utilities.t(f15, f13, Math.max(rectF2.left, Math.min(rectF2.right, f15)), Math.max(rectF2.top, Math.min(rectF2.bottom, f13))));
                        i2++;
                        stickerObstacles = arrayList3;
                        z2 = z2;
                    }
                    ArrayList<RectF> arrayList4 = stickerObstacles;
                    boolean z3 = z2;
                    float min4 = Math.min(min3, f20 / (V() * 0.44f));
                    int i3 = 0;
                    for (int size3 = arrayList2.size(); i3 < size3; size3 = size3) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        cxc cxcVar3 = (cxc) obj;
                        min4 = Math.min(min4, (Utilities.t(f15, f13, cxcVar3.e.b, cxcVar3.f.b) / (V() * 0.29f)) - cxcVar3.h.b);
                    }
                    float l = ((Utilities.l((min2 - ((V() * f14) * min4)) / hl.M(14.0f)) * 0.1f) + 0.9f) * min4;
                    if (l < f18) {
                        arrayList = arrayList2;
                    } else {
                        if (arrayList2.isEmpty()) {
                            float f21 = this.Z0 * 0.6f;
                            float A = se4.A(f3, f21, 0.2f, f21);
                            float f22 = this.a1 * 0.68f;
                            f7 = (random.nextFloat() * hl.M(5.0f)) + (V() * 1.1f * l) + (Utilities.t(f15, f13, A, se4.A(f4, f22, 0.2f, f22)) * (-0.45f));
                            f5 = l;
                            arrayList = arrayList2;
                        } else {
                            float f23 = f13 * l * l;
                            float f24 = l * l;
                            int size4 = arrayList2.size();
                            float f25 = f15 * l * l;
                            int i4 = 0;
                            float f26 = Float.MAX_VALUE;
                            float f27 = 0.0f;
                            while (i4 < size4) {
                                Object obj2 = arrayList2.get(i4);
                                int i5 = i4 + 1;
                                cxc cxcVar4 = (cxc) obj2;
                                float f28 = l;
                                bxc bxcVar = cxcVar4.e;
                                int i6 = size4;
                                bxc bxcVar2 = cxcVar4.h;
                                ArrayList arrayList5 = arrayList2;
                                bxc bxcVar3 = cxcVar4.f;
                                f26 = Math.min(f26, Utilities.t(f15, f13, bxcVar.b, bxcVar3.b) - ((bxcVar2.b + f28) * (V() * 0.4f)));
                                float f29 = bxcVar2.b;
                                float f30 = f29 * f29;
                                float f31 = cxcVar4.e.b;
                                f25 = (f31 * f30) + f25;
                                f23 = (bxcVar3.b * f30) + f23;
                                f24 += f30;
                                f27 = Math.max(0.0f, 1.0f - (Math.abs(bxcVar3.b - f13) / (V() * 0.12f))) + Math.max(0.0f, 1.0f - (Math.abs(f31 - f15) / (V() * 0.12f))) + f27;
                                l = f28;
                                i4 = i5;
                                size4 = i6;
                                arrayList2 = arrayList5;
                            }
                            f5 = l;
                            arrayList = arrayList2;
                            float f32 = f23;
                            if (f26 < 0.0f) {
                                min = f26 * 2.5f;
                            } else {
                                min = Math.min(f26, V() * 0.3f);
                            }
                            float nextFloat3 = (random.nextFloat() * hl.M(10.0f)) + (((((Math.min(Math.min(min2, f20), V()) * 0.2f) + ((V() * (f5 * 0.9f)) + (min * 1.2f))) - (Utilities.t(f25 / f24, f32 / f24, nextFloat, nextFloat2) * 0.35f)) - ((V() * f27) * 0.08f)) - (Utilities.t(f15, f13, this.Z0 * f14, this.a1 * 0.55f) * 0.04f));
                            if (z3) {
                                f6 = Utilities.t(f15, f13, f3, f4) * 0.04f;
                            } else {
                                f6 = 0.0f;
                            }
                            f7 = nextFloat3 - f6;
                        }
                        if (f7 > f12) {
                            f12 = f7;
                            fArr = new float[]{f15, f13, f5};
                        }
                    }
                    f15 += hl.M(5.0f);
                    e = f17;
                    M = f18;
                    f10 = f19;
                    stickerObstacles = arrayList4;
                    z2 = z3;
                    arrayList2 = arrayList;
                }
            }
            f13 += hl.M(5.0f);
            f11 = f14;
            e = e;
        }
        return fArr;
    }
}
