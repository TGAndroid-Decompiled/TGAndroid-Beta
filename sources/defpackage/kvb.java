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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class kvb implements nt7 {
    public int E;
    public int F;
    public TLRPC.TL_theme G;
    public boolean H;
    public String I;
    public String J;
    public TLRPC.InputFile K;
    public TLRPC.InputFile L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public byte W;
    public int X;
    public int Y;
    public int Z;
    public String a;
    public int a0;
    public String b;
    public SparseArray b0;
    public String c;
    public ArrayList c0;
    public String d;
    public LongSparseArray d0;
    public String e;
    public final LongSparseArray e0;
    public boolean f;
    public int f0;
    public int g0;
    public boolean h;
    public String h0;
    public String i0;
    public gvb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public kvb(kvb kvbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = kvbVar.a;
        this.b = kvbVar.b;
        this.c = kvbVar.c;
        this.d = kvbVar.d;
        this.e = kvbVar.e;
        this.f = kvbVar.f;
        this.h = kvbVar.h;
        this.n = kvbVar.n;
        this.r = kvbVar.r;
        this.s = kvbVar.s;
        this.w = kvbVar.w;
        this.x = kvbVar.x;
        this.y = kvbVar.y;
        this.E = kvbVar.E;
        this.F = kvbVar.F;
        this.G = kvbVar.G;
        this.H = kvbVar.H;
        this.I = kvbVar.I;
        this.J = kvbVar.J;
        this.K = kvbVar.K;
        this.L = kvbVar.L;
        this.M = kvbVar.M;
        this.N = kvbVar.N;
        this.O = kvbVar.O;
        this.P = kvbVar.P;
        this.Q = kvbVar.Q;
        this.R = kvbVar.R;
        this.S = kvbVar.S;
        this.T = kvbVar.T;
        this.U = kvbVar.U;
        this.V = kvbVar.V;
        this.W = kvbVar.W;
        this.X = kvbVar.X;
        this.Y = kvbVar.Y;
        this.Z = kvbVar.Z;
        this.a0 = kvbVar.a0;
        this.b0 = kvbVar.b0;
        this.c0 = kvbVar.c0;
        this.d0 = kvbVar.d0;
        this.g0 = kvbVar.g0;
        this.h0 = kvbVar.h0;
        this.i0 = kvbVar.i0;
        this.j0 = kvbVar.j0;
    }

    public static boolean a(jvb jvbVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = lvb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = lvb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = lvb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = lvb.Y0(i9);
            }
            i6 = pl.s1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != jvbVar.c && themeSettings.outbox_accent_color == jvbVar.d && i == jvbVar.e && i2 == jvbVar.f && i3 == jvbVar.g && i4 == jvbVar.h && themeSettings.message_colors_animated == jvbVar.i && i5 == jvbVar.j && j == jvbVar.k && j4 == jvbVar.l && j3 == jvbVar.m && i6 == jvbVar.n && TextUtils.equals(str, jvbVar.o) && Math.abs(f - jvbVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != jvbVar.c) {
        }
        return z;
    }

    public static kvb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            kvb kvbVar = new kvb();
            kvbVar.a = jSONObject.getString("name");
            kvbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                kvbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                kvbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                kvbVar.H = jSONObject.getBoolean("loaded");
            }
            return kvbVar;
        } catch (Exception e) {
            ef4.g(e, true);
            return null;
        }
    }

    public static kvb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        kvb kvbVar = new kvb();
        kvbVar.a = split[0];
        kvbVar.b = split[1];
        return kvbVar;
    }

    public static void g(jvb jvbVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        jvbVar.c = themeSettings.accent_color;
        jvbVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        jvbVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        jvbVar.f = i2;
        if (jvbVar.e == i2) {
            jvbVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        jvbVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        jvbVar.h = i4;
        jvbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                jvbVar.j = 4294967296L;
            } else {
                jvbVar.j = lvb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                jvbVar.k = 4294967296L;
            } else {
                jvbVar.k = lvb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                jvbVar.l = 4294967296L;
            } else {
                jvbVar.l = lvb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                jvbVar.m = 4294967296L;
            } else {
                jvbVar.m = lvb.Y0(wallPaperSettings4.fourth_background_color);
            }
            jvbVar.n = pl.s1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                jvbVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                jvbVar.p = wallPaperSettings5.intensity / 100.0f;
                jvbVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int V0;
        try {
            Bitmap f1 = pl.f1(pl.M(640.0f), pl.M(360.0f), file.getAbsolutePath(), null, 0);
            if (f1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(f1.getWidth(), f1.getHeight(), f1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    V0 = yl7.f(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        V0 = pl.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(we0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        V0 = pl.V0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(V0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.E / 100.0f) * 255.0f));
                canvas.drawBitmap(f1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                f1 = createBitmap;
            }
            if (this.h) {
                f1 = Utilities.e(f1);
            }
            if (this.w != 0) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else {
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
            return i3d.c(f1, compressFormat, new File(str));
        } catch (Throwable th) {
            ef4.g(th, true);
            return false;
        }
    }

    public final jvb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            jvb jvbVar = (jvb) longSparseArray.get(j);
            if (jvbVar != null) {
                return jvbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            jvb jvbVar2 = new jvb();
            g(jvbVar2, themeSettings);
            jvbVar2.b = this;
            jvbVar2.a = i2;
            jvbVar2.r = tL_theme;
            jvbVar2.t = i;
            longSparseArray.put(i2, jvbVar2);
            return jvbVar2;
        }
        jvb jvbVar3 = (jvb) this.d0.get(j);
        if (jvbVar3 != null) {
            return jvbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        jvb jvbVar4 = new jvb();
        g(jvbVar4, themeSettings);
        jvbVar4.b = this;
        jvbVar4.a = i3;
        jvbVar4.r = tL_theme;
        jvbVar4.t = i;
        this.b0.put(i3, jvbVar4);
        this.c0.add(0, jvbVar4);
        lvb.H1(this);
        this.d0.put(j, jvbVar4);
        return jvbVar4;
    }

    public final jvb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = rt7.a2;
        if (i == i3 || i == rt7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.b(new xdb(this, (File) objArr[1], (byte) 21));
                } else if (str.equals(ze4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        kvb k0 = lvb.k0(file, tL_theme2.title, tL_theme2);
                        if (k0 != null && k0.c != null && !new File(k0.c).exists()) {
                            this.r = k0.r;
                            this.s = k0.s;
                            this.w = k0.w;
                            this.x = k0.x;
                            this.y = k0.y;
                            this.h = k0.h;
                            this.E = k0.E;
                            this.i0 = k0.c;
                            TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                            tL_inputWallPaperSlug.slug = k0.e;
                            getwallpaper.wallpaper = tL_inputWallPaperSlug;
                            ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new oza(this, k0, (byte) 13));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(jvb jvbVar, boolean z) {
        String p;
        String k;
        if (jvbVar == null) {
            jvbVar = i(false);
        }
        if (jvbVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                k = io9.k(sb, jvbVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                k = io9.k(sb2, jvbVar.a, "_wp");
            }
            return k + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            p = tg4.p(str2, "_wp_o");
        } else {
            p = tg4.p(str2, "_wp");
        }
        return p + Utilities.b.nextInt() + ".jpg";
    }

    public final jvb i(boolean z) {
        jvb jvbVar;
        if (this.c0 == null || (jvbVar = (jvb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            jvb jvbVar2 = new jvb();
            jvbVar2.c = jvbVar.c;
            jvbVar2.d = jvbVar.d;
            jvbVar2.e = jvbVar.e;
            jvbVar2.f = jvbVar.f;
            jvbVar2.g = jvbVar.g;
            jvbVar2.h = jvbVar.h;
            jvbVar2.i = jvbVar.i;
            jvbVar2.j = jvbVar.j;
            jvbVar2.k = jvbVar.k;
            jvbVar2.l = jvbVar.l;
            jvbVar2.m = jvbVar.m;
            jvbVar2.n = jvbVar.n;
            jvbVar2.o = jvbVar.o;
            jvbVar2.p = jvbVar.p;
            jvbVar2.q = jvbVar.q;
            jvbVar2.b = this;
            gvb gvbVar = this.j0;
            if (gvbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = gvbVar.c;
                obj.d = gvbVar.d;
                obj.e = gvbVar.e;
                obj.f = gvbVar.f;
                obj.g = gvbVar.g;
                obj.h = gvbVar.h;
                obj.i = gvbVar.i;
                obj.j = gvbVar.j;
                obj.k = gvbVar.k;
                obj.p = this;
                obj.q = jvbVar2;
                if (!TextUtils.isEmpty(gvbVar.a)) {
                    try {
                        File e = i3d.e(gvbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        i3d.a(e, i3d.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        ef4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(gvbVar.b)) {
                    if (!gvbVar.b.equals(gvbVar.a)) {
                        try {
                            File e3 = i3d.e(gvbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            i3d.a(e3, i3d.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            ef4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                jvbVar2.y = obj;
            }
            this.a0 = this.Z;
            jvbVar2.a = i;
            this.Z = i;
            this.j0 = jvbVar2.y;
            this.b0.put(i, jvbVar2);
            this.c0.add(0, jvbVar2);
            lvb.H1(this);
            return jvbVar2;
        }
        return jvbVar;
    }

    public final int j(int i) {
        jvb jvbVar = (jvb) this.b0.get(i);
        if (jvbVar != null) {
            return jvbVar.c;
        }
        return 0;
    }

    public final String k() {
        if (this.G != null) {
            return "remote" + this.G.id;
        }
        return this.a;
    }

    public final String l() {
        if ("Blue".equals(this.a)) {
            return ag6.M0(2131743780, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return ag6.M0(2131743777, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return ag6.M0(2131743781, null);
        }
        if ("Day".equals(this.a)) {
            return ag6.M0(2131743776, null);
        }
        if ("Night".equals(this.a)) {
            return ag6.M0(2131743769, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == lvb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == lvb.n) {
            return -983328;
        }
        return this.S;
    }

    public final boolean o() {
        int i = this.k0;
        if (i != -1) {
            if (i != 1) {
                return false;
            }
            return true;
        }
        if (!"Dark Blue".equals(this.a) && !"Night".equals(this.a)) {
            if ("Blue".equals(this.a) || "Arctic Blue".equals(this.a) || "Day".equals(this.a)) {
                this.k0 = 0;
            }
        } else {
            this.k0 = 1;
        }
        if (this.k0 == -1) {
            lvb.G(lvb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, jvb jvbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                gvb gvbVar = new gvb();
                gvbVar.a = jSONObject.getString("wall");
                gvbVar.b = jSONObject.getString("owall");
                gvbVar.d = jSONObject.getInt("pColor");
                gvbVar.e = jSONObject.getInt("pGrColor");
                gvbVar.f = jSONObject.optInt("pGrColor2");
                gvbVar.g = jSONObject.optInt("pGrColor3");
                gvbVar.h = jSONObject.getInt("pGrAngle");
                gvbVar.c = jSONObject.getString("wallSlug");
                gvbVar.i = jSONObject.getBoolean("wBlur");
                gvbVar.j = jSONObject.getBoolean("wMotion");
                gvbVar.k = (float) jSONObject.getDouble("pIntensity");
                gvbVar.p = this;
                gvbVar.q = jvbVar;
                if (jvbVar != null) {
                    jvbVar.y = gvbVar;
                } else {
                    this.j0 = gvbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    gvbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                jvb jvbVar = (jvb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, jvbVar, io9.k(sb, jvbVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, a10.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        lvb.w1(true, false);
        if (this == lvb.I && lvb.M == null) {
            if (this != lvb.J) {
                z = false;
            }
            lvb.I1(this, z, -1, null);
        }
    }

    public final void s() {
        rt7.f(this.F).n(this, rt7.a2);
        rt7.f(this.F).n(this, rt7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            jvb jvbVar = new jvb();
            jvbVar.a = iArr8[i];
            if (lvb.j1(jvbVar)) {
                jvbVar.z = true;
            }
            jvbVar.c = iArr[i];
            jvbVar.b = this;
            jvbVar.e = iArr2[i];
            jvbVar.f = iArr3[i];
            long j = iArr4[i];
            jvbVar.j = j;
            boolean z = this.T;
            if (z && jvbVar.a == lvb.n) {
                jvbVar.j = 4294967296L;
            } else {
                jvbVar.j = j;
            }
            if (z && jvbVar.a == lvb.n) {
                jvbVar.k = 4294967296L;
            } else {
                jvbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && jvbVar.a == lvb.n) {
                    jvbVar.l = 4294967296L;
                } else {
                    jvbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && jvbVar.a == lvb.n) {
                    jvbVar.m = 4294967296L;
                } else {
                    jvbVar.m = iArr7[i];
                }
            }
            jvbVar.p = iArr10[i] / 100.0f;
            jvbVar.n = iArr9[i];
            jvbVar.o = strArr[i];
            if ((lvb.j1(jvbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                jvbVar.e = -14316059;
                jvbVar.f = -12422433;
                jvbVar.g = -8304937;
                jvbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    jvbVar.p = -0.57f;
                    jvbVar.j = -9666650L;
                    jvbVar.k = -13749173L;
                    jvbVar.l = -8883033L;
                    jvbVar.m = -13421992L;
                }
            }
            this.b0.put(jvbVar.a, jvbVar);
            this.c0.add(jvbVar);
        }
        this.Y = ((jvb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        jvb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(gvb gvbVar) {
        if (this.j0 != gvbVar) {
            jvb i = i(false);
            gvb gvbVar2 = this.j0;
            if (gvbVar2 != null) {
                gvbVar2.a();
            }
            if (gvbVar != null) {
                gvbVar.q = i;
                gvbVar.p = this;
                gvbVar.c();
            }
            this.j0 = gvbVar;
            if (i != null) {
                i.y = gvbVar;
            }
        }
    }

    public kvb() {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
    }
}
