package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class nrd implements a38 {
    public int H;
    public int I;
    public TLRPC.TL_theme J;
    public boolean K;
    public String L;
    public String M;
    public TLRPC.InputFile N;
    public TLRPC.InputFile O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public byte Z;
    public String a;
    public int a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public int d0;
    public String e;
    public SparseArray e0;
    public boolean f;
    public ArrayList f0;
    public LongSparseArray g0;
    public boolean h;
    public final LongSparseArray h0;
    public int i0;
    public int j0;
    public String k0;
    public String l0;
    public jrd m0;
    public boolean n;
    public int n0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public nrd(nrd nrdVar) {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
        this.a = nrdVar.a;
        this.b = nrdVar.b;
        this.c = nrdVar.c;
        this.d = nrdVar.d;
        this.e = nrdVar.e;
        this.f = nrdVar.f;
        this.h = nrdVar.h;
        this.n = nrdVar.n;
        this.r = nrdVar.r;
        this.s = nrdVar.s;
        this.w = nrdVar.w;
        this.x = nrdVar.x;
        this.y = nrdVar.y;
        this.H = nrdVar.H;
        this.I = nrdVar.I;
        this.J = nrdVar.J;
        this.K = nrdVar.K;
        this.L = nrdVar.L;
        this.M = nrdVar.M;
        this.N = nrdVar.N;
        this.O = nrdVar.O;
        this.P = nrdVar.P;
        this.Q = nrdVar.Q;
        this.R = nrdVar.R;
        this.S = nrdVar.S;
        this.T = nrdVar.T;
        this.U = nrdVar.U;
        this.V = nrdVar.V;
        this.W = nrdVar.W;
        this.X = nrdVar.X;
        this.Y = nrdVar.Y;
        this.Z = nrdVar.Z;
        this.a0 = nrdVar.a0;
        this.b0 = nrdVar.b0;
        this.c0 = nrdVar.c0;
        this.d0 = nrdVar.d0;
        this.e0 = nrdVar.e0;
        this.f0 = nrdVar.f0;
        this.g0 = nrdVar.g0;
        this.j0 = nrdVar.j0;
        this.k0 = nrdVar.k0;
        this.l0 = nrdVar.l0;
        this.m0 = nrdVar.m0;
    }

    public static boolean a(mrd mrdVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        long j;
        long j2;
        long j3;
        int i5;
        int i6;
        String str;
        float f;
        TLRPC.WallPaperSettings wallPaperSettings;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        if (i == i2) {
            i2 = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            i5 = ord.a1(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = ord.a1(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = ord.a1(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = ord.a1(i9);
            }
            i6 = an.u1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != mrdVar.c && themeSettings.outbox_accent_color == mrdVar.d && i == mrdVar.e && i2 == mrdVar.f && i3 == mrdVar.g && i4 == mrdVar.h && themeSettings.message_colors_animated == mrdVar.i && i5 == mrdVar.j && j == mrdVar.k && j4 == mrdVar.l && j3 == mrdVar.m && i6 == mrdVar.n && TextUtils.equals(str, mrdVar.o) && Math.abs(f - mrdVar.p) < 0.001d) {
                    return z2;
                }
                return z;
            }
        } else {
            z = false;
            z2 = true;
            j = 0;
            j2 = 0;
            j3 = 0;
            i5 = 0;
            i6 = 0;
        }
        str = null;
        f = 0.0f;
        long j42 = j2;
        if (themeSettings.accent_color != mrdVar.c) {
        }
        return z;
    }

    public static nrd e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            nrd nrdVar = new nrd();
            nrdVar.a = jSONObject.getString("name");
            nrdVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                nrdVar.I = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                nrdVar.J = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                nrdVar.K = jSONObject.getBoolean("loaded");
            }
            return nrdVar;
        } catch (Exception e) {
            mk4.g(e, true);
            return null;
        }
    }

    public static nrd f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        nrd nrdVar = new nrd();
        nrdVar.a = split[0];
        nrdVar.b = split[1];
        return nrdVar;
    }

    public static void g(mrd mrdVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        mrdVar.c = themeSettings.accent_color;
        mrdVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        mrdVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        mrdVar.f = i2;
        if (mrdVar.e == i2) {
            mrdVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        mrdVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        mrdVar.h = i4;
        mrdVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                mrdVar.j = 4294967296L;
            } else {
                mrdVar.j = ord.a1(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                mrdVar.k = 4294967296L;
            } else {
                mrdVar.k = ord.a1(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                mrdVar.l = 4294967296L;
            } else {
                mrdVar.l = ord.a1(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                mrdVar.m = 4294967296L;
            } else {
                mrdVar.m = ord.a1(wallPaperSettings4.fourth_background_color);
            }
            mrdVar.n = an.u1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                mrdVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                mrdVar.p = wallPaperSettings5.intensity / 100.0f;
                mrdVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int X0;
        try {
            Bitmap h1 = an.h1(an.M(640.0f), an.M(360.0f), file.getAbsolutePath(), null, 0);
            if (h1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(h1.getWidth(), h1.getHeight(), h1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    X0 = zu7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        X0 = an.y0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(pg0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        X0 = an.X0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(X0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.H / 100.0f) * 255.0f));
                canvas.drawBitmap(h1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                h1 = createBitmap;
            }
            if (this.h) {
                h1 = Utilities.e(h1);
            }
            if (this.w != 0) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else {
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
            return l2f.c(h1, compressFormat, new File(str));
        } catch (Throwable th) {
            mk4.g(th, true);
            return false;
        }
    }

    public final mrd c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.h0;
            mrd mrdVar = (mrd) longSparseArray.get(j);
            if (mrdVar != null) {
                return mrdVar;
            }
            int i2 = this.i0 + 1;
            this.i0 = i2;
            mrd mrdVar2 = new mrd();
            g(mrdVar2, themeSettings);
            mrdVar2.b = this;
            mrdVar2.a = i2;
            mrdVar2.r = tL_theme;
            mrdVar2.t = i;
            longSparseArray.put(i2, mrdVar2);
            return mrdVar2;
        }
        mrd mrdVar3 = (mrd) this.g0.get(j);
        if (mrdVar3 != null) {
            return mrdVar3;
        }
        int i3 = this.j0 + 1;
        this.j0 = i3;
        mrd mrdVar4 = new mrd();
        g(mrdVar4, themeSettings);
        mrdVar4.b = this;
        mrdVar4.a = i3;
        mrdVar4.r = tL_theme;
        mrdVar4.t = i;
        this.e0.put(i3, mrdVar4);
        this.f0.add(0, mrdVar4);
        ord.J1(this);
        this.g0.put(j, mrdVar4);
        return mrdVar4;
    }

    public final mrd d(TLRPC.TL_theme tL_theme, int i, int i2) {
        TLRPC.ThemeSettings themeSettings = null;
        if (tL_theme == null) {
            return null;
        }
        if (i2 < tL_theme.settings.size()) {
            themeSettings = tL_theme.settings.get(i2);
        }
        return c(tL_theme.id, themeSettings, tL_theme, i, false);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.a2;
        if (i == i3 || i == e38.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.J;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.k0)) {
                    this.k0 = null;
                    Utilities.e.b(new lpb(this, (File) objArr[1], (byte) 25));
                } else if (str.equals(hk4.t(null, this.J.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.J;
                        nrd j0 = ord.j0(file, tL_theme2.title, tL_theme2);
                        if (j0 != null && j0.c != null && !new File(j0.c).exists()) {
                            this.r = j0.r;
                            this.s = j0.s;
                            this.w = j0.w;
                            this.x = j0.x;
                            this.y = j0.y;
                            this.h = j0.h;
                            this.H = j0.H;
                            this.l0 = j0.c;
                            ?? tLMethod = new TLMethod();
                            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                            tL_inputWallPaperSlug.slug = j0.e;
                            tLMethod.wallpaper = tL_inputWallPaperSlug;
                            ConnectionsManager.getInstance(j0.I).sendRequest(tLMethod, new x3b(this, j0, (byte) 17));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(mrd mrdVar, boolean z) {
        String q;
        String j;
        if (mrdVar == null) {
            mrdVar = i(false);
        }
        if (mrdVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                j = ayb.j(sb, mrdVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                j = ayb.j(sb2, mrdVar.a, "_wp");
            }
            return j + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            q = kl4.q(str2, "_wp_o");
        } else {
            q = kl4.q(str2, "_wp");
        }
        return q + Utilities.b.nextInt() + ".jpg";
    }

    public final mrd i(boolean z) {
        mrd mrdVar;
        if (this.f0 == null || (mrdVar = (mrd) this.e0.get(this.c0)) == null) {
            return null;
        }
        if (z) {
            int i = this.j0 + 1;
            this.j0 = i;
            mrd mrdVar2 = new mrd();
            mrdVar2.c = mrdVar.c;
            mrdVar2.d = mrdVar.d;
            mrdVar2.e = mrdVar.e;
            mrdVar2.f = mrdVar.f;
            mrdVar2.g = mrdVar.g;
            mrdVar2.h = mrdVar.h;
            mrdVar2.i = mrdVar.i;
            mrdVar2.j = mrdVar.j;
            mrdVar2.k = mrdVar.k;
            mrdVar2.l = mrdVar.l;
            mrdVar2.m = mrdVar.m;
            mrdVar2.n = mrdVar.n;
            mrdVar2.o = mrdVar.o;
            mrdVar2.p = mrdVar.p;
            mrdVar2.q = mrdVar.q;
            mrdVar2.b = this;
            jrd jrdVar = this.m0;
            if (jrdVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = jrdVar.c;
                obj.d = jrdVar.d;
                obj.e = jrdVar.e;
                obj.f = jrdVar.f;
                obj.g = jrdVar.g;
                obj.h = jrdVar.h;
                obj.i = jrdVar.i;
                obj.j = jrdVar.j;
                obj.k = jrdVar.k;
                obj.p = this;
                obj.q = mrdVar2;
                if (!TextUtils.isEmpty(jrdVar.a)) {
                    try {
                        File e = l2f.e(jrdVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        l2f.a(e, l2f.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        mk4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(jrdVar.b)) {
                    if (!jrdVar.b.equals(jrdVar.a)) {
                        try {
                            File e3 = l2f.e(jrdVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            l2f.a(e3, l2f.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            mk4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                mrdVar2.y = obj;
            }
            this.d0 = this.c0;
            mrdVar2.a = i;
            this.c0 = i;
            this.m0 = mrdVar2.y;
            this.e0.put(i, mrdVar2);
            this.f0.add(0, mrdVar2);
            ord.J1(this);
            return mrdVar2;
        }
        return mrdVar;
    }

    public final int j(int i) {
        mrd mrdVar = (mrd) this.e0.get(i);
        if (mrdVar != null) {
            return mrdVar.c;
        }
        return 0;
    }

    public final String k() {
        if (this.J != null) {
            return "remote" + this.J.id;
        }
        return this.a;
    }

    public final String l() {
        if ("Blue".equals(this.a)) {
            return qo6.M0(2131743635, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return qo6.M0(2131743632, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return qo6.M0(2131743636, null);
        }
        if ("Day".equals(this.a)) {
            return qo6.M0(2131743631, null);
        }
        if ("Night".equals(this.a)) {
            return qo6.M0(2131743624, null);
        }
        TLRPC.TL_theme tL_theme = this.J;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.W && this.c0 == ord.n) {
            return -3155485;
        }
        return this.P;
    }

    public final int n() {
        if (this.W && this.c0 == ord.n) {
            return -983328;
        }
        return this.V;
    }

    public final boolean o() {
        int i = this.n0;
        if (i != -1) {
            if (i != 1) {
                return false;
            }
            return true;
        }
        if (!"Dark Blue".equals(this.a) && !"Night".equals(this.a)) {
            if ("Blue".equals(this.a) || "Arctic Blue".equals(this.a) || "Day".equals(this.a)) {
                this.n0 = 0;
            }
        } else {
            this.n0 = 1;
        }
        if (this.n0 == -1) {
            ord.D(ord.T0(new File(this.b), null, new String[1]), this);
        }
        if (this.n0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, mrd mrdVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                jrd jrdVar = new jrd();
                jrdVar.a = jSONObject.getString("wall");
                jrdVar.b = jSONObject.getString("owall");
                jrdVar.d = jSONObject.getInt("pColor");
                jrdVar.e = jSONObject.getInt("pGrColor");
                jrdVar.f = jSONObject.optInt("pGrColor2");
                jrdVar.g = jSONObject.optInt("pGrColor3");
                jrdVar.h = jSONObject.getInt("pGrAngle");
                jrdVar.c = jSONObject.getString("wallSlug");
                jrdVar.i = jSONObject.getBoolean("wBlur");
                jrdVar.j = jSONObject.getBoolean("wMotion");
                jrdVar.k = (float) jSONObject.getDouble("pIntensity");
                jrdVar.p = this;
                jrdVar.q = mrdVar;
                if (mrdVar != null) {
                    mrdVar.y = jrdVar;
                } else {
                    this.m0 = jrdVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    jrdVar.c = "d";
                }
            }
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.f0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.f0.size();
            for (int i = 0; i < size; i++) {
                mrd mrdVar = (mrd) this.f0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, mrdVar, ayb.j(sb, mrdVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, w50.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.K = true;
        this.X = false;
        ord.x1(true, false);
        if (this == ord.I && ord.M == null) {
            if (this != ord.J) {
                z = false;
            }
            ord.K1(this, z, -1, null);
        }
    }

    public final void s() {
        e38.f(this.I).n(this, e38.a2);
        e38.f(this.I).n(this, e38.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.a0 = iArr.length;
        this.f0 = new ArrayList();
        this.e0 = new SparseArray();
        this.g0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            mrd mrdVar = new mrd();
            mrdVar.a = iArr8[i];
            if (ord.k1(mrdVar)) {
                mrdVar.z = true;
            }
            mrdVar.c = iArr[i];
            mrdVar.b = this;
            mrdVar.e = iArr2[i];
            mrdVar.f = iArr3[i];
            long j = iArr4[i];
            mrdVar.j = j;
            boolean z = this.W;
            if (z && mrdVar.a == ord.n) {
                mrdVar.j = 4294967296L;
            } else {
                mrdVar.j = j;
            }
            if (z && mrdVar.a == ord.n) {
                mrdVar.k = 4294967296L;
            } else {
                mrdVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && mrdVar.a == ord.n) {
                    mrdVar.l = 4294967296L;
                } else {
                    mrdVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && mrdVar.a == ord.n) {
                    mrdVar.m = 4294967296L;
                } else {
                    mrdVar.m = iArr7[i];
                }
            }
            mrdVar.p = iArr10[i] / 100.0f;
            mrdVar.n = iArr9[i];
            mrdVar.o = strArr[i];
            if ((ord.k1(mrdVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                mrdVar.e = -14316059;
                mrdVar.f = -12422433;
                mrdVar.g = -8304937;
                mrdVar.h = -6340950;
                if (this.a.equals("Night")) {
                    mrdVar.p = -0.57f;
                    mrdVar.j = -9666650L;
                    mrdVar.k = -13749173L;
                    mrdVar.l = -8883033L;
                    mrdVar.m = -13421992L;
                }
            }
            this.e0.put(mrdVar.a, mrdVar);
            this.f0.add(mrdVar);
        }
        this.b0 = ((mrd) this.e0.get(0)).c;
    }

    public final void u(int i) {
        this.c0 = i;
        mrd i2 = i(false);
        if (i2 != null) {
            this.m0 = i2.y;
        }
    }

    public final void v(jrd jrdVar) {
        if (this.m0 != jrdVar) {
            mrd i = i(false);
            jrd jrdVar2 = this.m0;
            if (jrdVar2 != null) {
                jrdVar2.a();
            }
            if (jrdVar != null) {
                jrdVar.q = i;
                jrdVar.p = this;
                jrdVar.c();
            }
            this.m0 = jrdVar;
            if (i != null) {
                i.y = jrdVar;
            }
        }
    }

    public nrd() {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
    }
}
