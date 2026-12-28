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
public final class hqf extends View {
    public static final int M1 = 0;
    public float A0;
    public ym5 A1;
    public float B0;
    public ym5 B1;
    public float C0;
    public final le C1;
    public float D0;
    public final ec D1;
    public float E0;
    public final wpf E1;
    public float F0;
    public final wpf F1;
    public float G0;
    public long G1;
    public final Paint H;
    public float H0;
    public boolean H1;
    public final RectF I;
    public float I0;
    public final bqf I1;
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
    public final aqf P;
    public boolean P0;
    public final zpf Q;
    public long Q0;
    public final eqf R;
    public long R0;
    public final eqf S;
    public VelocityTracker S0;
    public final eqf T;
    public String T0;
    public final eqf U;
    public String U0;
    public final eqf V;
    public long V0;
    public final ArrayList W;
    public gqf W0;
    public gqf X0;
    public float Y0;
    public float Z0;
    public final e a;
    private final Path a0;
    public float a1;
    public final boolean b;
    public final Paint b0;
    public boolean b1;
    public final oof c;
    public final LinearGradient c0;
    public float c1;
    public final cj9 d;
    public final Matrix d0;
    public float d1;
    public final SharedPreferences e;
    public float e0;
    public boolean e1;
    public final LinkedHashMap f;
    public float f0;
    public TL_wallet.card f1;
    public final eqf g0;
    public String g1;
    public final ArrayList h;
    public final Paint h0;
    public boolean h1;
    public final pa9 i0;
    public boolean i1;
    public boolean j0;
    public int j1;
    public gqf k0;
    public final wpf k1;
    public gqf l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public final ArrayList n;
    public final Paint n0;
    public boolean n1;
    public final Paint o0;
    public gqf o1;
    public final Paint p0;
    public upf p1;
    public boolean q0;
    public float[] q1;
    public final Matrix r;
    public boolean r0;
    public float r1;
    public final Matrix s;
    public boolean s0;
    public final float[] s1;
    public boolean t0;
    public final eqf t1;
    public boolean u0;
    public final eqf u1;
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

    public hqf(e eVar, oof oofVar, cj9 cj9Var, TL_wallet.card cardVar) {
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
        this.R = new eqf(0.0f, 260.0f, 0.78f);
        this.S = new eqf(0.0f, 420.0f, 0.72f);
        this.T = new eqf(1.0f, 420.0f, 0.38f);
        this.U = new eqf(0.0f, 170.0f, 0.42f);
        this.V = new eqf(0.0f, 170.0f, 0.42f);
        this.W = new ArrayList();
        this.a0 = new Path();
        Paint paint3 = new Paint(1);
        this.b0 = paint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, 16777215, 352321535, 16777215, 16777215}, new float[]{0.0f, 0.36f, 0.5f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.c0 = linearGradient;
        this.d0 = new Matrix();
        this.g0 = new eqf(0.0f, 120.0f, 1.0f);
        this.h0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new Paint(1);
        this.Y0 = 1.0f;
        this.Z0 = 0.5f;
        this.a1 = 0.5f;
        this.k1 = new wpf(this, (byte) 1);
        this.s1 = new float[3];
        this.t1 = new eqf(0.0f, 260.0f, 1.0f);
        this.u1 = new eqf(0.0f, 220.0f, 1.0f);
        Paint paint4 = new Paint(1);
        this.v1 = paint4;
        Paint paint5 = new Paint(1);
        this.w1 = paint5;
        this.x1 = new Matrix();
        this.y1 = new Path();
        this.z1 = new RectF();
        this.C1 = new le(this, (byte) 3);
        this.D1 = new ec(this, (byte) 14);
        this.E1 = new wpf(this, (byte) 2);
        this.F1 = new wpf(this, (byte) 3);
        this.I1 = new bqf(this);
        this.J1 = new RectF();
        Paint paint6 = new Paint(1);
        this.K1 = paint6;
        paint6.setColor(-16777216);
        paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.L1 = new Rect();
        this.a = eVar;
        boolean z = cardVar != null;
        this.b = z;
        pa9 pa9Var = new pa9(2131624373, nm.M(42.0f), nm.M(42.0f), true, null);
        this.i0 = pa9Var;
        pa9Var.N(this);
        this.c = oofVar;
        this.d = cj9Var;
        paint3.setShader(linearGradient);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        if (z) {
            sharedPreferences = null;
        } else {
            sharedPreferences = getContext().getSharedPreferences("wallet_card_stickers_" + eVar.getCurrentAccount() + "_" + c.F(eVar.getCurrentAccount()).A(), 0);
        }
        this.e = sharedPreferences;
        this.T0 = z ? null : sharedPreferences.getString("style", null);
        this.l1 = (z || gj7.g1().getBoolean("walletcardstickerhint", false)) ? false : true;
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
        zpf zpfVar = new zpf(this, getContext());
        this.Q = zpfVar;
        aqf aqfVar = new aqf(this, getContext());
        this.P = aqfVar;
        zpfVar.setTag(iof.r0);
        oofVar.getFrontFace().addView(zpfVar, 0, nqh.c(-1.0f, -1));
        oofVar.getFrontFace().addView(aqfVar, oofVar.getStickerLayerIndex(), nqh.c(-1.0f, -1));
        if (z) {
            aqfVar.addOnLayoutChangeListener(new em1(this, (byte) 14));
            d(cardVar);
            return;
        }
        int currentAccount = eVar.getCurrentAccount();
        gj7 w1 = gj7.w1(currentAccount);
        long e = b6f.h(currentAccount).e();
        rzc c2 = w1.c2(e);
        if (c2 != null) {
            this.G1 = SystemClock.elapsedRealtime();
            TL_wallet.card cardVar2 = c2.wallet_card;
            d(cardVar2 == null ? new TL_wallet.card() : cardVar2);
            return;
        }
        w1.k3(w1.b2(Long.valueOf(e)), 0, true, new tkf(this, (byte) 1));
    }

    public static boolean G(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int lastIndexOf = str.lastIndexOf(45);
        Set set = (Set) gj7.w1(i).r4.F0.g;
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

    public static Path I(gqf gqfVar) {
        Bitmap bitmap;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        if (gqfVar != null && gqfVar.F == null && (bitmap = gqfVar.u) != null) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 128, 128, true);
            int[] iArr = new int[16384];
            createScaledBitmap.getPixels(iArr, 0, 128, 0, 0, 128, 128);
            if (createScaledBitmap != gqfVar.u) {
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
                    gqfVar.F = path;
                    return path;
                }
                return null;
            }
            return null;
        } else if (gqfVar == null) {
            return null;
        } else {
            return gqfVar.F;
        }
    }

    public static void K(ym5 ym5Var, float f, float f2) {
        o(ym5Var, 3);
        ym5Var.q(0.0f, f - ym5Var.getPaddingLeft());
        ym5Var.setTranslationY(f2 - ym5Var.getLayoutParams().height);
        ym5Var.invalidate();
    }

    public static double O(float f) {
        return Math.round(f * 100.0f) / 100.0d;
    }

    public static String U(TL_wallet.card cardVar) {
        String str;
        StringBuilder sb = new StringBuilder();
        ArrayList<zid> arrayList = cardVar.stickers;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                zid zidVar = arrayList.get(i);
                i++;
                zid zidVar2 = zidVar;
                TL_wallet.nftItem nftitem = zidVar2.nft;
                if (nftitem != null) {
                    sb.append(nftitem.address);
                    sb.append(':');
                    sb.append(z(zidVar2.coordinates));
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

    public static boolean b(gqf gqfVar) {
        TL_wallet.nftItem nftitem;
        if (gqfVar != null && (nftitem = gqfVar.b) != null && nftitem.gift != null) {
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
        rzc c2 = gj7.w1(i).c2(b6f.h(i).e());
        if (c2 == null) {
            return;
        }
        c2.wallet_card = cardVar;
        xl7.b0(i).q2(c2, false);
    }

    public static float n(RectF rectF, RectF rectF2) {
        float min = Math.min(rectF.right, rectF2.right) - Math.max(rectF.left, rectF2.left);
        float min2 = Math.min(rectF.bottom, rectF2.bottom) - Math.max(rectF.top, rectF2.top);
        if (min <= 0.0f || min2 <= 0.0f || rectF2.width() <= 0.0f || rectF2.height() <= 0.0f) {
            return 0.0f;
        }
        return Utilities.l(((min * min2) / (rectF2.height() * rectF2.width())) * 4.0f);
    }

    public static void o(ym5 ym5Var, int i) {
        if ((ym5Var.getTag() instanceof Integer) && ((Integer) ym5Var.getTag()).intValue() == i) {
            return;
        }
        ym5Var.setTag(Integer.valueOf(i));
        ym5Var.a = i;
        ym5Var.q(1.0f, 0.0f);
    }

    public static float v(float f, float f2, float f3) {
        float l = Utilities.l((f - f2) / (f3 - f2));
        return emb.B(l, 2.0f, 3.0f, l * l);
    }

    public static String z(vac vacVar) {
        if (vacVar == null) {
            return "";
        }
        return String.format(Locale.US, "%.2f,%.2f,%.2f,%.2f", Double.valueOf(vacVar.x), Double.valueOf(vacVar.y), Double.valueOf(vacVar.w), Double.valueOf(vacVar.rotation % 360.0d));
    }

    public final boolean A(upf upfVar) {
        if (upfVar.isShown()) {
            Rect rect = this.L1;
            if (upfVar.getGlobalVisibleRect(rect) && rect.width() >= upfVar.getWidth() - 1 && rect.height() >= upfVar.getHeight() - 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean B() {
        oof oofVar = this.c;
        this.c1 = oofVar.getFrontFace().getWidth();
        float height = oofVar.getFrontFace().getHeight();
        this.d1 = height;
        if (this.c1 > 0.0f && height > 0.0f) {
            Matrix matrix = this.r;
            if (oofVar.g(this, matrix) && matrix.invert(this.s)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final ym5 C(int i, boolean z) {
        float f;
        ym5 ym5Var = new ym5(getContext(), 3);
        ym5Var.r(true);
        if (z) {
            f = 15.0f;
        } else {
            f = 11.0f;
        }
        ym5Var.o(11.0f, 6.0f, f, 7.0f);
        ym5Var.j(z);
        ym5Var.O = Layout.Alignment.ALIGN_NORMAL;
        ym5Var.s(12.0f);
        ym5Var.d = -1L;
        String M0 = ki6.M0(i, null);
        ym5Var.h = ym5.a(M0, ym5Var.getTextPaint());
        ym5Var.v(M0);
        ym5Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        ym5Var.setTranslationZ(getTranslationZ() + 1.0f);
        ((ViewGroup) getParent()).addView(ym5Var, nqh.e(-1, 150, 48));
        return ym5Var;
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

    public final void F(gqf gqfVar) {
        float f;
        float f2;
        float f3;
        float f4;
        gqfVar.J = 0L;
        eqf eqfVar = gqfVar.h;
        eqf eqfVar2 = gqfVar.f;
        eqf eqfVar3 = gqfVar.e;
        if (gqfVar.a.equals(this.T0)) {
            l();
        }
        if (gqfVar.b()) {
            float[] M = M(eqfVar3.a, eqfVar2.a);
            eqfVar3.a(M[0]);
            eqfVar2.a(M[1]);
        }
        gqfVar.H = (byte) 4;
        gqfVar.W = 0.0f;
        gqfVar.X = eqfVar3.a;
        gqfVar.Y = eqfVar2.a;
        gqfVar.Z = gqfVar.g.a * eqfVar.a;
        gqfVar.a0 = gqfVar.i.a;
        if (this.A0 > nm.M(650.0f)) {
            f = 0.32f;
        } else {
            f = 0.44f;
        }
        gqfVar.b0 = f;
        this.A0 = 0.0f;
        upf j = j(gqfVar);
        if (j != null) {
            j.animate().cancel();
            j.o();
            f2 = j.getScaleX();
        } else {
            f2 = 1.0f;
        }
        gqfVar.c0 = f2;
        RectF b0 = b0(gqfVar);
        if (b0 != null) {
            float centerX = b0.centerX() - gqfVar.X;
            float centerY = b0.centerY() - gqfVar.Y;
            float hypot = (float) Math.hypot(centerX, centerY);
            if (hypot > nm.M(6.0f)) {
                f3 = centerX / hypot;
            } else {
                f3 = 0.0f;
            }
            gqfVar.U = f3;
            if (hypot > nm.M(6.0f)) {
                f4 = centerY / hypot;
            } else {
                f4 = 1.0f;
            }
            gqfVar.V = f4;
        }
        gqfVar.l.a(0.0f);
        eqfVar.a(1.0f);
        long j2 = this.R0 + 1;
        this.R0 = j2;
        gqfVar.I = j2;
        P();
        h0();
    }

    public final ArrayList H() {
        ArrayList arrayList = new ArrayList(this.f.values());
        List.EL.sort(arrayList, Comparator$CC.comparingLong(new pf((byte) 5)));
        return arrayList;
    }

    public final void J(gqf gqfVar, float[] fArr, float[] fArr2, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        long j = gqfVar.J;
        eqf eqfVar = gqfVar.o;
        eqf eqfVar2 = gqfVar.n;
        if (j == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            gqfVar.J = j2;
            ArrayList arrayList = new ArrayList();
            for (gqf gqfVar2 : this.f.values()) {
                if (gqfVar2 != gqfVar && gqfVar2.b()) {
                    arrayList.add(gqfVar2);
                }
            }
            if (arrayList.size() >= 10) {
                List.EL.sort(arrayList, Comparator$CC.comparingLong(new pf((byte) 6)));
                for (int i = 0; i <= arrayList.size() - 10; i++) {
                    gqf gqfVar3 = (gqf) arrayList.get(i);
                    if (this.d.A0()) {
                        F(gqfVar3);
                    } else {
                        W(gqfVar3);
                    }
                }
                k();
            }
        }
        gqfVar.H = (byte) 1;
        gqfVar.Q = false;
        gqfVar.M = false;
        gqfVar.L = false;
        gqfVar.P = z;
        gqfVar.O = z;
        long j3 = this.R0 + 1;
        this.R0 = j3;
        gqfVar.I = j3;
        eqfVar2.a(0.0f);
        eqfVar.a(0.0f);
        eqf eqfVar3 = gqfVar.e;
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
        eqfVar3.d = f;
        eqfVar3.e = f2;
        eqfVar3.a(fArr[0]);
        eqfVar3.b = fArr2[0];
        eqf eqfVar4 = gqfVar.f;
        if (z) {
            f5 = 150.0f;
        } else {
            f6 = 1.0f;
        }
        eqfVar4.d = f5;
        eqfVar4.e = f6;
        eqfVar4.a(fArr[1]);
        float f9 = fArr2[1];
        eqfVar4.b = f9;
        gqfVar.h.b = fArr2[2];
        eqf eqfVar5 = gqfVar.g;
        eqfVar5.d = 300.0f;
        eqfVar5.e = 0.5f;
        eqfVar5.b = 1.0f;
        eqf eqfVar6 = gqfVar.j;
        if (z) {
            f7 = 110.0f;
        }
        eqfVar6.d = f7;
        eqfVar6.e = 0.9f;
        eqfVar6.b = 0.0f;
        gqfVar.m.b = 1.0f;
        gqfVar.l.b = 0.0f;
        float f10 = fArr2[0] - fArr[0];
        float f11 = f9 - fArr[1];
        float max = Math.max(1.0f, (float) Math.hypot(f10, f11));
        if (max > nm.M(6.0f)) {
            f3 = f10 / max;
        } else {
            f3 = 0.0f;
        }
        gqfVar.U = f3;
        if (max > nm.M(6.0f)) {
            f4 = f11 / max;
        } else {
            f4 = 1.0f;
        }
        gqfVar.V = f4;
        eqf eqfVar7 = gqfVar.k;
        eqfVar7.a(0.9f);
        eqfVar7.b = 0.0f;
        if (z) {
            float min = Math.min(nm.M(110.0f), 0.32f * max);
            if (f10 >= 0.0f) {
                f8 = -1.0f;
            }
            eqfVar2.a(0.0f);
            eqfVar2.c = ((-f11) / max) * min * f8 * 20.0f;
            eqfVar.a(0.0f);
            eqfVar.c = emb.B(min, 0.5f, (f10 / max) * min * f8, 20.0f);
        }
        P();
        h0();
    }

    public final void L(gqf gqfVar, vac vacVar, boolean z) {
        gqfVar.h.a((float) (vacVar.w / 23.100000381469727d));
        gqfVar.i.a(c((float) vacVar.rotation));
        gqfVar.N = z;
        gqfVar.e.a((((float) vacVar.x) / 100.0f) * this.c1);
        gqfVar.f.a((((float) vacVar.y) / 100.0f) * this.d1);
        gqfVar.g.a(1.0f);
        gqfVar.j.a(0.0f);
        gqfVar.k.a(0.0f);
        gqfVar.n.a(0.0f);
        gqfVar.o.a(0.0f);
        gqfVar.l.a(0.0f);
        gqfVar.H = (byte) 2;
        long j = this.R0 + 1;
        this.R0 = j;
        gqfVar.I = j;
        gqfVar.m.a(1.0f);
        if (gqfVar.J == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            gqfVar.J = j2;
        }
        if (gqfVar.a.equals(this.T0)) {
            this.X0 = gqfVar;
            this.W0 = gqfVar;
            this.Y0 = 1.0f;
            e();
        }
    }

    public final float[] M(float f, float f2) {
        float[] fArr = {f, f2};
        this.r.mapPoints(fArr);
        return fArr;
    }

    public final void N(gqf gqfVar, float f, float f2) {
        float z;
        eqf eqfVar = gqfVar.e;
        eqf eqfVar2 = gqfVar.h;
        float[] M = M(eqfVar.a, gqfVar.f.a);
        boolean z2 = false;
        float u = Utilities.u(f, f2, M[0], M[1]);
        if (Float.isNaN(this.I0)) {
            this.I0 = u;
            this.J0 = eqfVar2.b;
        }
        if (Math.abs(u - this.I0) > nm.M(5.0f)) {
            eqf eqfVar3 = gqfVar.q;
            eqfVar3.d = 700.0f;
            eqfVar3.e = 1.0f;
            eqfVar3.b = 1.0f;
        }
        float M2 = nm.M(32.0f) / V();
        boolean z3 = this.m0;
        float f3 = this.J0;
        float f4 = this.I0;
        if (z3) {
            z = (f3 * u) / Math.max(1.0f, f4);
        } else {
            z = rh4.z(1.21f, M2, (u - f4) / nm.M(110.0f), f3);
        }
        eqfVar2.d = 900.0f;
        eqfVar2.e = 1.0f;
        eqfVar2.b = Math.max(M2, Math.min(1.21f, z));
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
        eqf eqfVar4 = gqfVar.i;
        eqfVar4.d = 900.0f;
        eqfVar4.e = 0.95f;
        if (z2) {
            f5 = round;
        }
        eqfVar4.b = f5;
    }

    public final void P() {
        if (!this.b && this.c1 > 0.0f && this.d1 > 0.0f) {
            SharedPreferences.Editor edit = this.e.edit();
            for (gqf gqfVar : this.f.values()) {
                boolean b = gqfVar.b();
                String str = gqfVar.a;
                if (b) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", gqfVar.e.b / this.c1);
                        jSONObject.put("y", gqfVar.f.b / this.d1);
                        jSONObject.put("r", gqfVar.i.b);
                        jSONObject.put("s", gqfVar.h.b);
                        jSONObject.put("q", gqfVar.N);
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

    public final float Q(gqf gqfVar) {
        return (((1.0f - (gqfVar.q.a * 0.9f)) * gqfVar.l.a * 0.04f) + 1.0f) * V() * gqfVar.g.a * gqfVar.h.a;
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
            gqf gqfVar = (gqf) obj;
            boolean b = gqfVar.b();
            String str2 = gqfVar.a;
            if (b) {
                sb.append(str2);
                sb.append(':');
                sb.append(z(c0(gqfVar)));
                sb.append(';');
                if (str2.equals(this.T0) && m(gqfVar)) {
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
            gqf gqfVar2 = (gqf) obj2;
            boolean b2 = gqfVar2.b();
            String str3 = gqfVar2.a;
            if (b2) {
                ?? tLObject = new TLObject();
                tLObject.nft_address = str3;
                tLObject.coordinates = c0(gqfVar2);
                tLMethod.stickers.add(tLObject);
                if (str3.equals(this.T0) && m(gqfVar2)) {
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
        ArrayList<m9c> arrayList = tLMethod.stickers;
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            m9c m9cVar = arrayList.get(i3);
            i3++;
            m9c m9cVar2 = m9cVar;
            gqf gqfVar3 = (gqf) this.f.get(m9cVar2.nft_address);
            if (gqfVar3 != null && gqfVar3.b != null) {
                ?? tLObject2 = new TLObject();
                tLObject2.nft = gqfVar3.b;
                tLObject2.coordinates = m9cVar2.coordinates;
                cardVar2.stickers.add(tLObject2);
                if (m9cVar2.nft_address.equals(tLMethod.bg_nft_address)) {
                    cardVar2.bg_nft_item = gqfVar3.b;
                }
            }
        }
        g0(currentAccount, cardVar2);
        this.j1 = ConnectionsManager.getInstance(currentAccount).sendRequestTyped(tLMethod, new lc((byte) 0), new wo1(this, currentAccount, cardVar, (byte) 5));
    }

    public final zid S(String str) {
        ArrayList<zid> arrayList;
        TL_wallet.card cardVar = this.f1;
        if (cardVar != null && (arrayList = cardVar.stickers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                zid zidVar = arrayList.get(i);
                i++;
                zid zidVar2 = zidVar;
                TL_wallet.nftItem nftitem = zidVar2.nft;
                if (nftitem != null && str.equals(nftitem.address)) {
                    return zidVar2;
                }
            }
        }
        return null;
    }

    public final void T(upf upfVar) {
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
        upfVar.animate().cancel();
        upfVar.n(upfVar.getScaleX() * upfVar.D0);
        upfVar.setScaleX(1.0f);
        upfVar.setScaleY(1.0f);
        upfVar.m(1.0f, 150L, null);
        final gqf w = w(upfVar.B0);
        String str = w.a;
        if (!b(w) && !w.b()) {
            this.w0 = false;
            return;
        }
        g16 K = g16.K(this.a, upfVar);
        if (m(w) || str.equals(this.T0)) {
            if (str.equals(this.T0)) {
                i = 2131742545;
            } else {
                i = 2131742551;
            }
            K.b(2131232112, ki6.M0(i, null), new Runnable(this) {
                public final hqf b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    gqf gqfVar = w;
                    hqf hqfVar = this.b;
                    switch (b) {
                        case 0:
                            hqfVar.e0(gqfVar);
                            return;
                        default:
                            hqfVar.d0(gqfVar.b);
                            return;
                    }
                }
            }, false);
        }
        if (w.b()) {
            i2 = 2131742544;
        } else {
            i2 = 2131742552;
        }
        K.b(2131232397, ki6.M0(i2, null), new Runnable(this) {
            public final hqf b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                gqf gqfVar = w;
                hqf hqfVar = this.b;
                switch (b) {
                    case 0:
                        hqfVar.e0(gqfVar);
                        return;
                    default:
                        hqfVar.d0(gqfVar.b);
                        return;
                }
            }
        }, false);
        K.p = new wpf(this, (byte) 0);
        ((cof) this.d.c).g1(K, upfVar);
        performHapticFeedback(0);
    }

    public final float V() {
        return this.c1 * 0.231f;
    }

    public final void W(gqf gqfVar) {
        if (gqfVar.a.equals(this.T0)) {
            l();
        }
        gqfVar.N = false;
        g(gqfVar);
        upf j = j(gqfVar);
        if (j != null) {
            j.setScaleX(0.93f);
            j.setScaleY(0.93f);
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
        }
        performHapticFeedback(3);
        P();
        h0();
    }

    public final void X(gqf gqfVar, float f, float f2) {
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
            if (gqfVar == this.o1 && !z) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.m1 = z2;
            this.n1 = false;
            this.l1 = false;
            gj7.g1().edit().putBoolean("walletcardstickerhint", true).apply();
        }
        boolean z3 = gqfVar.N;
        eqf eqfVar = gqfVar.m;
        eqf eqfVar2 = gqfVar.f;
        eqf eqfVar3 = gqfVar.e;
        float f3 = 1.0f;
        if (z3) {
            gqfVar.N = false;
            eqf eqfVar4 = gqfVar.h;
            eqfVar4.d = 420.0f;
            eqfVar4.e = 0.8f;
            eqfVar4.b = 1.0f;
        }
        upf j = j(gqfVar);
        if (j != null) {
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
        }
        this.x0 = false;
        if (this.s0) {
            fArr = M(eqfVar3.a, eqfVar2.a);
        } else {
            RectF b0 = b0(gqfVar);
            if (b0 == null) {
                return;
            }
            float[] fArr2 = {b0.centerX(), b0.centerY()};
            eqf eqfVar5 = gqfVar.g;
            eqfVar5.d = 500.0f;
            eqfVar5.e = 0.75f;
            eqfVar5.a((f(gqfVar) * b0.width()) / V());
            eqfVar.a(0.0f);
            ((cof) this.d.c).f1(0L);
            fArr = fArr2;
        }
        eqfVar3.d = 1100.0f;
        eqfVar3.e = 0.9f;
        eqfVar3.a(fArr[0]);
        eqfVar2.d = 1100.0f;
        eqfVar2.e = 0.9f;
        eqfVar2.a(fArr[1]);
        gqfVar.H = (byte) 3;
        long j2 = this.R0 + 1;
        this.R0 = j2;
        gqfVar.I = j2;
        eqfVar.b = 1.0f;
        eqf eqfVar6 = gqfVar.j;
        eqfVar6.d = 320.0f;
        eqfVar6.e = 0.75f;
        eqfVar6.b = 1.0f;
        gqfVar.l.a(0.0f);
        this.D0 = fArr[0] - f;
        this.E0 = fArr[1] - f2;
        if (!this.s0) {
            f3 = 0.0f;
        }
        this.R.b = f3;
        performHapticFeedback(3);
    }

    public final void Y(gqf gqfVar, boolean z) {
        this.W0 = this.X0;
        this.X0 = gqfVar;
        this.Y0 = 0.0f;
        this.b1 = z;
        if (gqfVar != null) {
            this.Z0 = gqfVar.e.b / this.c1;
            this.a1 = gqfVar.f.b / this.d1;
        }
        h0();
    }

    public final boolean Z(float r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hqf.Z(float):boolean");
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

    public final void a0(defpackage.ja5 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hqf.a0(ja5):void");
    }

    public final RectF b0(gqf gqfVar) {
        upf j = j(gqfVar);
        if (j != null && j.isShown()) {
            Matrix matrix = this.w;
            oof.l(j, matrix);
            Matrix matrix2 = this.x;
            oof.l(this, matrix2);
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

    public final wac c0(gqf gqfVar) {
        ?? tLObject = new TLObject();
        float V = V() * gqfVar.h.b;
        tLObject.x = O((gqfVar.e.b / this.c1) * 100.0f);
        tLObject.y = O((gqfVar.f.b / this.d1) * 100.0f);
        tLObject.w = O((V / this.c1) * 100.0f);
        tLObject.h = O((V / this.d1) * 100.0f);
        float f = gqfVar.i.b % 360.0f;
        if (f < 0.0f) {
            f += 360.0f;
        }
        tLObject.rotation = O(f);
        return tLObject;
    }

    public final void d(TL_wallet.card cardVar) {
        String str;
        gqf gqfVar;
        gqf gqfVar2;
        byte b;
        this.f1 = cardVar;
        this.g1 = U(cardVar);
        if (!this.h1 && this.j1 == 0 && !this.t0) {
            TL_wallet.nftItem nftitem = cardVar.bg_nft_item;
            gqf gqfVar3 = null;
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
            ArrayList<zid> arrayList = cardVar.stickers;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    zid zidVar = arrayList.get(i);
                    i++;
                    TL_wallet.nftItem nftitem2 = zidVar.nft;
                    if (nftitem2 != null && nftitem2.gift != null) {
                        w(nftitem2);
                    }
                }
            }
            if (this.b) {
                TL_wallet.nftItem nftitem3 = cardVar.bg_nft_item;
                if (nftitem3 != null && nftitem3.gift != null) {
                    gqfVar3 = w(nftitem3);
                }
                this.W0 = gqfVar3;
                this.X0 = gqfVar3;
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
                    gqf gqfVar4 = (gqf) obj;
                    if (gqfVar4.K && (b = gqfVar4.H) != 3 && b != 4 && b != 5) {
                        zid S = S(gqfVar4.a);
                        if (S != null) {
                            if (!gqfVar4.b() || !z(c0(gqfVar4)).equals(z(S.coordinates))) {
                                L(gqfVar4, S.coordinates, gqfVar4.N);
                            }
                        } else if (gqfVar4.b()) {
                            F(gqfVar4);
                        }
                    }
                }
                ArrayList<zid> arrayList2 = cardVar.stickers;
                LinkedHashMap linkedHashMap = this.f;
                if (arrayList2 != null) {
                    int size3 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        zid zidVar2 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem4 = zidVar2.nft;
                        if (nftitem4 == null) {
                            gqfVar2 = null;
                        } else {
                            gqfVar2 = (gqf) linkedHashMap.get(nftitem4.address);
                        }
                        if (gqfVar2 != null && gqfVar2.H == 2) {
                            long j = this.R0 + 1;
                            this.R0 = j;
                            gqfVar2.I = j;
                        }
                    }
                }
                if (!equals) {
                    String str2 = this.T0;
                    if (str2 == null) {
                        gqfVar = null;
                    } else {
                        gqfVar = (gqf) linkedHashMap.get(str2);
                    }
                    if (gqfVar != null && gqfVar.b()) {
                        Y(gqfVar, false);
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
        gqf w = w(nftitem);
        if (w.b()) {
            if (this.d.A0()) {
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
        rpc rpcVar;
        rpc rpcVar2;
        float pow;
        rpc rpcVar3;
        rpc rpcVar4;
        gqf gqfVar = this.W0;
        if (gqfVar == null) {
            rpcVar = null;
        } else {
            rpcVar = gqfVar.t;
        }
        float[] j = vpf.j(rpcVar);
        gqf gqfVar2 = this.X0;
        if (gqfVar2 == null) {
            rpcVar2 = null;
        } else {
            rpcVar2 = gqfVar2.t;
        }
        float[] j2 = vpf.j(rpcVar2);
        boolean z = this.b1;
        float f = this.Y0;
        float f2 = 1.0f;
        if (z) {
            pow = emb.B(f, 2.0f, 3.0f, f * f);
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
        gqf gqfVar3 = this.W0;
        if (gqfVar3 == null) {
            rpcVar3 = null;
        } else {
            rpcVar3 = gqfVar3.t;
        }
        vpf.n(fArr, 0, rpcVar3);
        gqf gqfVar4 = this.X0;
        if (gqfVar4 == null) {
            rpcVar4 = null;
        } else {
            rpcVar4 = gqfVar4.t;
        }
        vpf.n(fArr, 1, rpcVar4);
        this.c.setStickerStyle(fArr);
    }

    public final void e0(gqf gqfVar) {
        String str = gqfVar.a;
        if (str.equals(this.T0)) {
            l();
        } else if (m(gqfVar)) {
            this.T0 = str;
            if (gqfVar.b()) {
                Y(gqfVar, false);
                k();
            } else {
                this.U0 = str;
                f0(gqfVar);
                if (gqfVar.H == 0) {
                    this.U0 = null;
                    this.T0 = null;
                } else {
                    k();
                }
            }
            P();
        }
    }

    public final float f(gqf gqfVar) {
        upf j = j(gqfVar);
        if (j != null) {
            cg0 cg0Var = j.H;
            if (j.getWidth() > 0 && cg0Var.getWidth() > 0) {
                return ((cg0Var.getWidth() / j.getWidth()) * 288.0f) / 268.0f;
            }
            return 0.77f;
        }
        return 0.77f;
    }

    public final void f0(gqf gqfVar) {
        ((cof) this.d.c).f1(2600L);
        if (B()) {
            float[] y = y(gqfVar, Float.NaN, Float.NaN, true);
            RectF b0 = b0(gqfVar);
            if (y != null && b0 != null) {
                gqfVar.g.a((f(gqfVar) * b0.width()) / V());
                gqfVar.m.a(0.0f);
                gqfVar.j.a(1.0f);
                float[] fArr = {b0.centerX(), b0.centerY()};
                this.s.mapPoints(fArr);
                J(gqfVar, fArr, y, true);
                performHapticFeedback(3);
                return;
            }
            upf j = j(gqfVar);
            if (j != null) {
                j.animate().rotation(3.0f).setDuration(90L).withEndAction(new xpf(j, (byte) 0)).start();
            }
        }
    }

    public final void g(gqf gqfVar) {
        gqfVar.H = (byte) 0;
        gqfVar.J = 0L;
        gqfVar.g.a(1.0f);
        gqfVar.h.a(1.0f);
        gqfVar.i.a(0.0f);
        gqfVar.m.a(0.0f);
        gqfVar.j.a(0.0f);
        gqfVar.k.a(0.0f);
        upf j = j(gqfVar);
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
            bqf bqfVar = this.I1;
            removeCallbacks(bqfVar);
            postOnAnimation(bqfVar);
        }
    }

    public final void i(upf upfVar) {
        float f;
        ArrayList arrayList = this.h;
        if (!arrayList.contains(upfVar)) {
            arrayList.add(upfVar);
        }
        gqf w = w(upfVar.B0);
        if (w.H == 0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        upfVar.k(w.R, false, f);
        h0();
    }

    public final upf j(gqf gqfVar) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            upf upfVar = (upf) obj;
            if (upfVar.isAttachedToWindow() && upfVar.B0.address.equals(gqfVar.a)) {
                return upfVar;
            }
        }
        return null;
    }

    public final void k() {
        if (!this.b && !this.i1) {
            this.h1 = true;
            wpf wpfVar = this.k1;
            nm.r(wpfVar);
            nm.i3(wpfVar, 1500L);
        }
    }

    public final void l() {
        this.U0 = null;
        this.T0 = null;
        Y(null, true);
        P();
        k();
    }

    public final boolean m(gqf gqfVar) {
        if (b(gqfVar) && G(this.a.getCurrentAccount(), gqfVar.b.gift.slug)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.C1);
        getViewTreeObserver().addOnPreDrawListener(this.D1);
        for (gqf gqfVar : this.f.values()) {
            gqfVar.c.H();
            gqfVar.d.H();
        }
        h0();
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this.C1);
        getViewTreeObserver().removeOnPreDrawListener(this.D1);
        removeCallbacks(this.I1);
        removeCallbacks(this.E1);
        for (gqf gqfVar : this.f.values()) {
            gqfVar.c.J();
            gqfVar.d.J();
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
        gqf gqfVar;
        hqf hqfVar = this;
        Canvas canvas2 = canvas;
        if (hqfVar.B()) {
            float f8 = hqfVar.R.a;
            int i3 = (f8 > 0.01f ? 1 : (f8 == 0.01f ? 0 : -1));
            RectF rectF2 = hqfVar.L;
            ?? r10 = 0;
            Paint paint2 = hqfVar.y;
            if (i3 < 0) {
                f2 = 0.0f;
                i = 0;
                f = 0.4f;
                f3 = 2.0f;
                f4 = 0.6f;
            } else {
                float max = Math.max(0.0f, Math.min(1.2f, hqfVar.S.a));
                float l = Utilities.l(max);
                f = 0.4f;
                Paint paint3 = hqfVar.K;
                paint3.setTextSize(nm.M(15.0f));
                f2 = 0.0f;
                f3 = 2.0f;
                float measureText = (((paint3.measureText(ki6.M0(2131745885, null)) + nm.M(72.0f)) - nm.M(56.0f)) * max) + nm.M(56.0f);
                canvas2.save();
                f4 = 0.6f;
                canvas2.translate(hqfVar.getWidth() / 2.0f, ((1.0f - f8) * nm.M(90.0f)) + hqfVar.h());
                float f9 = (f8 * 0.4f) + 0.6f;
                canvas2.scale(f9, f9);
                int i4 = aje.X5;
                e eVar = hqfVar.a;
                paint2.setColor(ro2.f(l, aje.u0(i4, eVar.getResourceProvider()), -1750963));
                paint2.setAlpha((int) (Utilities.l(f8) * 255.0f));
                float f10 = (-measureText) / 2.0f;
                float f11 = measureText / 2.0f;
                rectF2.set(f10, -nm.M(28.0f), f11, nm.M(28.0f));
                canvas2.drawRoundRect(rectF2, nm.M(28.0f), nm.M(28.0f), paint2);
                float M = (f10 + nm.M(30.0f)) * l;
                float M2 = nm.M(21.0f);
                int round = Math.round(hqfVar.g0.a);
                pa9 pa9Var = hqfVar.i0;
                pa9Var.J(round, false, false);
                float f12 = M - M2;
                i = 0;
                float f13 = -M2;
                float f14 = M + M2;
                pa9Var.setBounds((int) f12, (int) f13, (int) f14, (int) M2);
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(ro2.f(l, aje.u0(aje.A6, eVar.getResourceProvider()), -1), PorterDuff.Mode.SRC_IN);
                Paint paint4 = hqfVar.h0;
                paint4.setColorFilter(porterDuffColorFilter);
                paint4.setAlpha((int) (Utilities.l(f8) * 255.0f));
                canvas2 = canvas;
                int saveLayer = canvas2.saveLayer(f12, f13, f14, M2, paint4);
                pa9Var.draw(canvas2);
                canvas2.restoreToCount(saveLayer);
                if (l > 0.02f) {
                    paint3.setColor(-1);
                    paint3.setAlpha((int) (Utilities.l((l - 0.4f) / 0.6f) * 255.0f));
                    Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                    canvas2.save();
                    canvas2.clipRect(nm.M(22.0f) + M, -nm.M(28.0f), f11 - nm.M(16.0f), nm.M(28.0f));
                    canvas2.drawText(ki6.M0(2131745885, null), M + nm.M(22.0f), (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f, paint3);
                    canvas2.restore();
                }
                canvas2.restore();
                r10 = 0;
            }
            paint2.setShader(r10);
            paint2.setColorFilter(r10);
            paint2.setAlpha(255);
            ArrayList H = hqfVar.H();
            int size = H.size();
            int i5 = i;
            while (i5 < size) {
                int i6 = i5 + 1;
                gqf gqfVar2 = (gqf) H.get(i5);
                eqf eqfVar = gqfVar2.e;
                eqf eqfVar2 = gqfVar2.i;
                float f15 = eqfVar.a;
                float f16 = gqfVar2.f.a;
                float V = hqfVar.V() * gqfVar2.g.a * gqfVar2.h.a;
                float f17 = gqfVar2.j.a;
                byte b = gqfVar2.H;
                if (b == 1 && gqfVar2.O && f17 > 0.3f) {
                    float[] M3 = hqfVar.M(f15 + gqfVar2.n.a, f16 + gqfVar2.o.a);
                    float f18 = M3[i];
                    float f19 = M3[1];
                    V = emb.A(f17, 0.15f, 1.0f, V);
                    f5 = f19;
                    f15 = f18;
                } else if (b == 3 || b == 4 || b == 5) {
                    f5 = f16;
                } else {
                    i5 = i6;
                }
                float f20 = V;
                Bitmap a = gqfVar2.a();
                if (a != null) {
                    if (f20 >= 1.0f) {
                        canvas2.save();
                        canvas2.rotate(eqfVar2.a, f15, f5);
                        Paint paint5 = paint2;
                        hqfVar.u(canvas2, gqfVar2, f15, (nm.M(5.0f) * f17) + nm.M(1.5f) + f5, emb.A(f17, 0.04f, 1.0f, f20), f17, 0.0f, 1.0f);
                        canvas.restore();
                        float l2 = Utilities.l(gqfVar2.m.a);
                        if (gqfVar2.H == 4 && gqfVar2.W > f4 && hqfVar.j(gqfVar2) != null) {
                            float l3 = Utilities.l((gqfVar2.W - f4) / f);
                            float f21 = (1.0f - ((3.0f - (l3 * f3)) * (l3 * l3))) * 0.45f;
                            float l4 = (1.0f - (Utilities.l(-gqfVar2.V) * f4)) * 0.55f;
                            if (l2 < 1.0f) {
                                paint5.setAlpha((int) ((1.0f - l2) * 255.0f));
                                i2 = size;
                                paint = paint5;
                                f7 = f20;
                                arrayList = H;
                                rectF = rectF2;
                                f6 = f5;
                                gqfVar = gqfVar2;
                                hqfVar.r(canvas, gqfVar2.v, f15, f6, f7, f21, l4, eqfVar2.a, gqfVar2.U, gqfVar2.V);
                            } else {
                                f6 = f5;
                                i2 = size;
                                f7 = f20;
                                gqfVar = gqfVar2;
                                paint = paint5;
                                arrayList = H;
                                rectF = rectF2;
                            }
                            if (l2 > f2) {
                                paint.setAlpha((int) (l2 * 255.0f));
                                canvas2 = canvas;
                                r(canvas2, a, f15, f6, f7, f21, l4, eqfVar2.a, gqfVar.U, gqfVar.V);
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
                            canvas2.rotate(eqfVar2.a, f15, f22);
                            float f23 = f20 / f3;
                            rectF.set(f15 - f23, f22 - f23, f15 + f23, f23 + f22);
                            if (l2 < 1.0f) {
                                paint.setAlpha((int) ((1.0f - l2) * 255.0f));
                                rect = null;
                                canvas2.drawBitmap(gqfVar2.v, (Rect) null, rectF, paint);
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
                        hqfVar = this;
                    }
                } else {
                    hqfVar = this;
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
        for (gqf gqfVar : this.f.values()) {
            gqfVar.c.J();
            gqfVar.d.J();
        }
        this.h.clear();
    }

    public final void q(defpackage.gqf r12, float r13, float r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hqf.q(gqf, float, float):void");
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
                    fArr[i5 + 1] = mq1.g(f22, f7, f21 * f8, f26, f2) - (f24 * 0.15f);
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
        oof oofVar;
        Paint paint;
        RectF rectF6;
        int i2;
        hqf hqfVar;
        Canvas canvas2;
        int i3;
        int i4;
        float f7;
        hqf hqfVar2 = this;
        Canvas canvas3 = canvas;
        if (hqfVar2.c1 > 0.0f) {
            Paint paint2 = hqfVar2.y;
            paint2.setShader(null);
            paint2.setColorFilter(null);
            ArrayList arrayList = hqfVar2.W;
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
                dqf dqfVar = (dqf) obj;
                float f8 = dqfVar.h / dqfVar.f;
                if (f8 < 0.1f) {
                    f7 = f8 / 0.1f;
                } else {
                    float f9 = 1.0f - ((f8 - 0.1f) / 0.9f);
                    f7 = f9 * f9;
                }
                float A = emb.A(f7, 0.4f, 0.6f, dqfVar.e);
                paint2.setColor(-1);
                paint2.setAlpha((int) (Utilities.l(f7) * 130.0f));
                canvas3.save();
                canvas3.translate(dqfVar.a, dqfVar.b);
                canvas3.rotate(dqfVar.g);
                hqfVar2.a0.rewind();
                float f10 = -A;
                float f11 = f10 * 2.0f;
                hqfVar2.a0.moveTo(0.0f, f11);
                float f12 = A * 0.35f;
                float f13 = f10 * 0.35f;
                hqfVar2.a0.lineTo(f12, f13);
                float f14 = A * 2.0f;
                hqfVar2.a0.lineTo(f14, 0.0f);
                hqfVar2.a0.lineTo(f12, f12);
                hqfVar2.a0.lineTo(0.0f, f14);
                hqfVar2.a0.lineTo(f13, f12);
                hqfVar2.a0.lineTo(f11, 0.0f);
                hqfVar2.a0.lineTo(f13, f13);
                hqfVar2.a0.close();
                canvas3.drawPath(hqfVar2.a0, paint2);
                canvas3.restore();
            }
            paint2.setAlpha(255);
            ArrayList arrayList2 = hqfVar2.n;
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                cqf cqfVar = (cqf) obj2;
                float l = f2 - Utilities.l(cqfVar.c / 0.42f);
                float f15 = mq1.f(l, l, l, f2);
                Paint paint3 = hqfVar2.J;
                paint3.setColor(i);
                paint3.setAlpha((int) (l * 90.0f));
                paint3.setStrokeWidth(nm.M(2.4f) * l);
                canvas3.drawCircle(cqfVar.a, cqfVar.b, emb.A(f15, 0.43f, 0.42f, hqfVar2.V()), paint3);
                f = f;
                i = -1;
                f2 = 1.0f;
            }
            float f16 = f;
            float l2 = Utilities.l(hqfVar2.u1.a);
            if (l2 >= 0.01f && hqfVar2.D()) {
                Paint paint4 = hqfVar2.w1;
                paint4.setAlpha((int) (22.0f * l2));
                canvas3.drawPath(hqfVar2.y1, paint4);
                float M = nm.M(6.0f);
                float M2 = nm.M(4.5f);
                float f17 = M + M2;
                DashPathEffect dashPathEffect = new DashPathEffect(new float[]{M, M2}, f17 - ((hqfVar2.r1 * nm.M(18.0f)) % f17));
                Paint paint5 = hqfVar2.v1;
                paint5.setPathEffect(dashPathEffect);
                paint5.setStrokeWidth(nm.M(3.2f));
                paint5.setColor(Color.argb((int) (40.0f * l2), 0, 18, 48));
                canvas3.drawPath(hqfVar2.y1, paint5);
                paint5.setStrokeWidth(nm.M(1.8f));
                paint5.setColor(Color.argb((int) (l2 * 180.0f), 255, 255, 255));
                canvas3.drawPath(hqfVar2.y1, paint5);
            }
            float A2 = h50.A(hqfVar2.e0, 0.6f, hqfVar2.f0, 10.0f);
            Matrix matrix = hqfVar2.d0;
            matrix.setScale(hqfVar2.c1 * 1.5f, 1.0f);
            matrix.postRotate(-24.0f);
            float f18 = hqfVar2.c1;
            matrix.postTranslate(h50.y(A2, f18, 0.45f, (-f18) * 0.25f), 0.0f);
            hqfVar2.c0.setLocalMatrix(matrix);
            oof oofVar2 = hqfVar2.c;
            ArrayList<RectF> stickerObstacles = oofVar2.getStickerObstacles();
            RectF rectF7 = stickerObstacles.get(0);
            RectF rectF8 = stickerObstacles.get(1);
            RectF rectF9 = stickerObstacles.get(2);
            RectF rectF10 = stickerObstacles.get(3);
            RectF rectF11 = stickerObstacles.get(4);
            RectF rectF12 = stickerObstacles.get(5);
            ArrayList H = hqfVar2.H();
            int size3 = H.size();
            int i7 = 0;
            float f19 = 0.0f;
            float f20 = 0.0f;
            float f21 = 0.0f;
            float f22 = 0.0f;
            while (i7 < size3) {
                int i8 = i7 + 1;
                gqf gqfVar = (gqf) H.get(i7);
                byte b = gqfVar.H;
                eqf eqfVar = gqfVar.f;
                ArrayList arrayList3 = H;
                eqf eqfVar2 = gqfVar.e;
                oof oofVar3 = oofVar2;
                eqf eqfVar3 = gqfVar.j;
                int i9 = size3;
                eqf eqfVar4 = gqfVar.i;
                Paint paint6 = paint2;
                eqf eqfVar5 = gqfVar.k;
                eqf eqfVar6 = gqfVar.p;
                if (b != 2 && (b != 1 || (gqfVar.O && eqfVar3.a > 0.3f))) {
                    rectF2 = rectF12;
                    rectF3 = rectF8;
                    rectF = rectF9;
                    rectF4 = rectF10;
                    rectF5 = rectF11;
                    rectF6 = rectF7;
                    oofVar = oofVar3;
                    paint = paint6;
                    hqfVar = hqfVar2;
                    canvas2 = canvas;
                } else {
                    Bitmap a = gqfVar.a();
                    float f23 = gqfVar.l.a;
                    float l3 = Utilities.l(gqfVar.r.a);
                    rectF = rectF9;
                    rectF2 = rectF12;
                    float A3 = emb.A(l3, 0.2f, 0.8f, (((1.0f - (gqfVar.q.a * 0.9f)) * 0.04f * f23) + 1.0f) * hqfVar2.V() * gqfVar.g.a * gqfVar.h.a);
                    if (a != null && A3 >= 1.0f) {
                        float max = Math.max(eqfVar3.a, 0.7f * f23);
                        float M3 = (nm.M(9.0f) * max) + nm.M(1.5f);
                        RectF rectF13 = rectF8;
                        float sin = ((float) Math.sin(Math.toRadians(hqfVar2.f0))) * M3 * 2.2f;
                        float sin2 = ((float) Math.sin(Math.toRadians(hqfVar2.e0))) * M3 * 2.2f;
                        float f24 = eqfVar2.a + gqfVar.n.a + sin;
                        float M4 = ((eqfVar.a + gqfVar.o.a) + sin2) - (nm.M(4.0f) * max);
                        float f25 = eqfVar2.a - (sin * 0.3f);
                        float f26 = (M3 * 0.22f) + (eqfVar.a - (sin2 * 0.3f));
                        float l4 = Utilities.l((f23 * 1.5f) + (3.0f * max) + eqfVar6.a + eqfVar5.a);
                        RectF rectF14 = hqfVar2.J1;
                        rectF14.set(Math.min(f24, f25) - A3, Math.min(M4, f26) - A3, Math.max(f24, f25) + A3, Math.max(M4, f26) + A3);
                        boolean intersects = RectF.intersects(rectF14, rectF10);
                        float f27 = A3 * f16;
                        rectF4 = rectF10;
                        RectF rectF15 = hqfVar2.L;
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
                        canvas.rotate(eqfVar4.a, f25, f26);
                        rectF3 = rectF13;
                        float f28 = eqfVar6.a;
                        rectF2 = rectF2;
                        rectF5 = rectF11;
                        int i10 = i2;
                        u(canvas, gqfVar, f25, f26, emb.A(f28, 0.07f, (0.08f * max) + 0.97f, A3), Math.max(max, eqfVar5.a * 0.5f), eqfVar6.a, l4 * l3);
                        canvas.restore();
                        float f29 = f24 - A3;
                        float f30 = M4 - A3;
                        float f31 = f24 + A3;
                        float f32 = M4 + A3;
                        int saveLayer = canvas.saveLayer(f29, f30, f31, f32, null);
                        paint6.setAlpha((int) (l3 * 255.0f));
                        float f33 = eqfVar5.a;
                        if (f33 > 0.004f) {
                            paint = paint6;
                            oofVar = oofVar3;
                            rectF6 = rectF7;
                            r(canvas, a, f24, M4, A3, f33, 1.0f, eqfVar4.a, gqfVar.U, gqfVar.V);
                            hqfVar = this;
                            canvas2 = canvas;
                            i3 = saveLayer;
                            i4 = i10;
                        } else {
                            hqfVar = this;
                            canvas2 = canvas;
                            paint = paint6;
                            i3 = saveLayer;
                            i4 = i10;
                            oofVar = oofVar3;
                            rectF6 = rectF7;
                            canvas2.save();
                            canvas2.rotate(eqfVar4.a, f24, M4);
                            float f34 = A3 / 2.0f;
                            rectF15.set(f24 - f34, M4 - f34, f24 + f34, f34 + M4);
                            canvas2.drawBitmap(a, (Rect) null, rectF15, paint);
                            canvas2.restore();
                        }
                        paint.setAlpha(255);
                        canvas2.drawRect(f29, f30, f31, f32, hqfVar.b0);
                        canvas2.restoreToCount(i3);
                        if (intersects) {
                            if (intersects) {
                                oofVar.h(hqfVar.c1, hqfVar.d1, hqfVar.M);
                                canvas2.drawPath(hqfVar.M, hqfVar.K1);
                            }
                            canvas2.restoreToCount(i4);
                        }
                    } else {
                        rectF3 = rectF8;
                        rectF4 = rectF10;
                        rectF5 = rectF11;
                        oofVar = oofVar3;
                        paint = paint6;
                        rectF6 = rectF7;
                        canvas3 = canvas;
                        f22 = f22;
                        hqfVar2 = hqfVar2;
                        f20 = f20;
                        oofVar2 = oofVar;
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
                hqfVar2 = hqfVar;
                oofVar2 = oofVar;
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
            hqf hqfVar3 = hqfVar2;
            Canvas canvas4 = canvas3;
            oof oofVar4 = oofVar2;
            float f35 = f20;
            float f36 = f22;
            gqf gqfVar2 = hqfVar3.l0;
            if (gqfVar2 != null && gqfVar2.H == 2) {
                float f37 = gqfVar2.e.a + gqfVar2.n.a;
                float f38 = gqfVar2.f.a + gqfVar2.o.a;
                float Q = (hqfVar3.Q(gqfVar2) * 0.5f) + nm.M(9.0f);
                Paint paint7 = hqfVar3.n0;
                paint7.setColor(-1);
                Paint.Style style = Paint.Style.STROKE;
                paint7.setStyle(style);
                paint7.setStrokeCap(Paint.Cap.ROUND);
                paint7.setStrokeWidth(nm.M(2.0f));
                if (paint7.getPathEffect() == null) {
                    paint7.setPathEffect(new DashPathEffect(new float[]{nm.M(10.0f), nm.M(10.0f)}, 0.5f));
                }
                paint7.setShadowLayer(nm.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint8 = hqfVar3.p0;
                f3 = f36;
                paint8.setColor(-1);
                paint8.setStyle(style);
                paint8.setStrokeWidth(nm.M(2.66f));
                paint8.setShadowLayer(nm.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint9 = hqfVar3.o0;
                paint9.setColor(-15033089);
                canvas4.save();
                canvas4.rotate(gqfVar2.i.a, f37, f38);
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
            lof lofVar = oofVar4.R;
            float round = Math.round(f3 * 20.0f) / 20.0f;
            if (round != oofVar4.N) {
                oofVar4.N = round;
                oofVar4.L.invalidate();
            }
            if (Math.max(f5, f19) > 0.0f) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            if (f6 != oofVar4.h) {
                oofVar4.h = f6;
                lofVar.invalidate();
            }
            float round2 = Math.round(f19 * 20.0f) / 20.0f;
            float round3 = Math.round(f4 * 20.0f) / 20.0f;
            if (round2 != oofVar4.i0) {
                oofVar4.i0 = round2;
                lofVar.invalidate();
                oofVar4.S.invalidate();
            }
            if (round3 != oofVar4.j0) {
                oofVar4.j0 = round3;
                oofVar4.K.invalidate();
            }
        }
    }

    public final void t(Canvas canvas, gqf gqfVar, float f, float f2, boolean z) {
        float f3;
        ImageReceiver imageReceiver = gqfVar.d;
        rpc rpcVar = gqfVar.t;
        Bitmap m = imageReceiver.m();
        if (m != null && rpcVar != null) {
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
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(rpcVar.pattern_color | (-16777216), PorterDuff.Mode.SRC_IN);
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
                    float B = f * f11 * emb.B(l, 2.0f, 3.0f, l * l);
                    if (i6 >= 0) {
                        float l2 = Utilities.l((f2 - Utilities.u(f9, f10, this.Z0 * this.c1, this.a1 * this.d1)) / nm.M(120.0f));
                        if (z) {
                            f12 = emb.B(l2, 0.8f, 1.0f, f12);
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

    public final void u(Canvas canvas, gqf gqfVar, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 > 0.01f && gqfVar.w != null) {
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
            float l = Utilities.l(gqfVar.m.a);
            paint.setAlpha((int) (l * Utilities.l((f5 * 0.12f) + (f4 * (-0.049999997f)) + 0.16f) * 255.0f * f6));
            canvas.drawBitmap(gqfVar.w, (Rect) null, rectF, paint);
            paint.setColor(-1);
            paint.setAlpha(alpha);
        }
    }

    public final gqf w(TL_wallet.nftItem nftitem) {
        String str = nftitem.address;
        LinkedHashMap linkedHashMap = this.f;
        gqf gqfVar = (gqf) linkedHashMap.get(str);
        if (gqfVar == null) {
            gqfVar = new gqf(this, nftitem);
            linkedHashMap.put(nftitem.address, gqfVar);
        }
        gqfVar.b = nftitem;
        return gqfVar;
    }

    public final void x(float r19, float r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hqf.x(float, float, boolean):void");
    }

    public final float[] y(gqf gqfVar, float f, float f2, boolean z) {
        float f3;
        float f4;
        float f5;
        ArrayList arrayList;
        float nextFloat;
        if (!z) {
            gqfVar.N = false;
            return new float[]{f, f2, gqfVar.h.b};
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
        float f8 = gqfVar.h.b;
        gqfVar.N = false;
        ArrayList arrayList2 = new ArrayList();
        for (gqf gqfVar2 : this.f.values()) {
            if (gqfVar2 != gqfVar && gqfVar2.b()) {
                arrayList2.add(gqfVar2);
            }
        }
        boolean z2 = (Float.isNaN(f) || Float.isNaN(f2)) ? false : true;
        if (z2 || gqfVar != this.o1 || this.q1 == null || !arrayList2.isEmpty()) {
            if (z2) {
                f3 = f;
                f4 = f2;
            } else {
                f3 = this.c1 * 0.6f;
                f4 = this.d1 * 0.68f;
            }
            Random random = new Random((System.nanoTime() / 400000000) + (arrayList2.size() * 31) + (gqfVar.a.hashCode() * 7919));
            float f9 = vs8.f(random, 0.04f, 0.05f);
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
                            gqf gqfVar3 = (gqf) obj;
                            min3 = Math.min(min3, (Utilities.u(f14, f12, gqfVar3.e.b, gqfVar3.f.b) / (V() * 0.29f)) - gqfVar3.h.b);
                        }
                        float l = ((Utilities.l((min - ((V() * f13) * min3)) / nm.M(14.0f)) * 0.1f) + 0.9f) * min3;
                        if (l < f17) {
                            arrayList = arrayList2;
                        } else {
                            if (arrayList2.isEmpty()) {
                                float f20 = this.c1 * 0.6f;
                                float z4 = rh4.z(f3, f20, 0.2f, f20);
                                float f21 = this.d1 * 0.68f;
                                nextFloat = (random.nextFloat() * nm.M(5.0f)) + (V() * 1.1f * l) + (Utilities.u(f14, f12, z4, rh4.z(f4, f21, 0.2f, f21)) * (-0.45f));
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
                                    gqf gqfVar4 = (gqf) obj2;
                                    float f27 = l;
                                    eqf eqfVar = gqfVar4.e;
                                    int i6 = size4;
                                    eqf eqfVar2 = gqfVar4.h;
                                    ArrayList arrayList5 = arrayList2;
                                    eqf eqfVar3 = gqfVar4.f;
                                    f25 = Math.min(f25, Utilities.u(f14, f12, eqfVar.b, eqfVar3.b) - ((eqfVar2.b + f27) * (V() * 0.4f)));
                                    float f28 = eqfVar2.b;
                                    float f29 = f28 * f28;
                                    float f30 = gqfVar4.e.b;
                                    f24 = (f30 * f29) + f24;
                                    f22 = (eqfVar3.b * f29) + f22;
                                    f23 += f29;
                                    f26 = Math.max(0.0f, 1.0f - (Math.abs(eqfVar3.b - f12) / (V() * 0.12f))) + Math.max(0.0f, 1.0f - (Math.abs(f30 - f14) / (V() * 0.12f))) + f26;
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
