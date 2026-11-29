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
public final class arb implements kp7 {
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
    public vqb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public arb(arb arbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = arbVar.a;
        this.b = arbVar.b;
        this.c = arbVar.c;
        this.d = arbVar.d;
        this.e = arbVar.e;
        this.f = arbVar.f;
        this.h = arbVar.h;
        this.n = arbVar.n;
        this.r = arbVar.r;
        this.s = arbVar.s;
        this.w = arbVar.w;
        this.x = arbVar.x;
        this.y = arbVar.y;
        this.E = arbVar.E;
        this.F = arbVar.F;
        this.G = arbVar.G;
        this.H = arbVar.H;
        this.I = arbVar.I;
        this.J = arbVar.J;
        this.K = arbVar.K;
        this.L = arbVar.L;
        this.M = arbVar.M;
        this.N = arbVar.N;
        this.O = arbVar.O;
        this.P = arbVar.P;
        this.Q = arbVar.Q;
        this.R = arbVar.R;
        this.S = arbVar.S;
        this.T = arbVar.T;
        this.U = arbVar.U;
        this.V = arbVar.V;
        this.W = arbVar.W;
        this.X = arbVar.X;
        this.Y = arbVar.Y;
        this.Z = arbVar.Z;
        this.a0 = arbVar.a0;
        this.b0 = arbVar.b0;
        this.c0 = arbVar.c0;
        this.d0 = arbVar.d0;
        this.g0 = arbVar.g0;
        this.h0 = arbVar.h0;
        this.i0 = arbVar.i0;
        this.j0 = arbVar.j0;
    }

    public static boolean a(zqb zqbVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = brb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = brb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = brb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = brb.Y0(i9);
            }
            i6 = hm.q1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != zqbVar.c && themeSettings.outbox_accent_color == zqbVar.d && i == zqbVar.e && i2 == zqbVar.f && i3 == zqbVar.g && i4 == zqbVar.h && themeSettings.message_colors_animated == zqbVar.i && i5 == zqbVar.j && j == zqbVar.k && j4 == zqbVar.l && j3 == zqbVar.m && i6 == zqbVar.n && TextUtils.equals(str, zqbVar.o) && Math.abs(f - zqbVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != zqbVar.c) {
        }
        return z;
    }

    public static arb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            arb arbVar = new arb();
            arbVar.a = jSONObject.getString("name");
            arbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                arbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                arbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                arbVar.H = jSONObject.getBoolean("loaded");
            }
            return arbVar;
        } catch (Exception e) {
            fd4.g(e, true);
            return null;
        }
    }

    public static arb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        arb arbVar = new arb();
        arbVar.a = split[0];
        arbVar.b = split[1];
        return arbVar;
    }

    public static void g(zqb zqbVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        zqbVar.c = themeSettings.accent_color;
        zqbVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        zqbVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        zqbVar.f = i2;
        if (zqbVar.e == i2) {
            zqbVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        zqbVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        zqbVar.h = i4;
        zqbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                zqbVar.j = 4294967296L;
            } else {
                zqbVar.j = brb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                zqbVar.k = 4294967296L;
            } else {
                zqbVar.k = brb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                zqbVar.l = 4294967296L;
            } else {
                zqbVar.l = brb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                zqbVar.m = 4294967296L;
            } else {
                zqbVar.m = brb.Y0(wallPaperSettings4.fourth_background_color);
            }
            zqbVar.n = hm.q1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                zqbVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                zqbVar.p = wallPaperSettings5.intensity / 100.0f;
                zqbVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int U0;
        try {
            Bitmap d1 = hm.d1(hm.L(640.0f), hm.L(360.0f), file.getAbsolutePath(), null, 0);
            if (d1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(d1.getWidth(), d1.getHeight(), d1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    U0 = lj7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        U0 = hm.w0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(ye0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        U0 = hm.U0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.E / 100.0f) * 255.0f));
                canvas.drawBitmap(d1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                d1 = createBitmap;
            }
            if (this.h) {
                d1 = Utilities.e(d1);
            }
            if (this.w != 0) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else {
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
            return lyc.c(d1, compressFormat, new File(str));
        } catch (Throwable th) {
            fd4.g(th, true);
            return false;
        }
    }

    public final zqb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            zqb zqbVar = (zqb) longSparseArray.get(j);
            if (zqbVar != null) {
                return zqbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            zqb zqbVar2 = new zqb();
            g(zqbVar2, themeSettings);
            zqbVar2.b = this;
            zqbVar2.a = i2;
            zqbVar2.r = tL_theme;
            zqbVar2.t = i;
            longSparseArray.put(i2, zqbVar2);
            return zqbVar2;
        }
        zqb zqbVar3 = (zqb) this.d0.get(j);
        if (zqbVar3 != null) {
            return zqbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        zqb zqbVar4 = new zqb();
        g(zqbVar4, themeSettings);
        zqbVar4.b = this;
        zqbVar4.a = i3;
        zqbVar4.r = tL_theme;
        zqbVar4.t = i;
        this.b0.put(i3, zqbVar4);
        this.c0.add(0, zqbVar4);
        brb.H1(this);
        this.d0.put(j, zqbVar4);
        return zqbVar4;
    }

    public final zqb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = op7.Y1;
        if (i == i3 || i == op7.Z1) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.c(new wbb(this, (File) objArr[1], (byte) 6));
                } else if (str.equals(ad4.r(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        arb k0 = brb.k0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new dva(this, k0, (byte) 13));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(zqb zqbVar, boolean z) {
        String o;
        String l;
        if (zqbVar == null) {
            zqbVar = i(false);
        }
        if (zqbVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                l = mk9.l(sb, zqbVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                l = mk9.l(sb2, zqbVar.a, "_wp");
            }
            return l + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            o = te4.o(str2, "_wp_o");
        } else {
            o = te4.o(str2, "_wp");
        }
        return o + Utilities.b.nextInt() + ".jpg";
    }

    public final zqb i(boolean z) {
        zqb zqbVar;
        if (this.c0 == null || (zqbVar = (zqb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            zqb zqbVar2 = new zqb();
            zqbVar2.c = zqbVar.c;
            zqbVar2.d = zqbVar.d;
            zqbVar2.e = zqbVar.e;
            zqbVar2.f = zqbVar.f;
            zqbVar2.g = zqbVar.g;
            zqbVar2.h = zqbVar.h;
            zqbVar2.i = zqbVar.i;
            zqbVar2.j = zqbVar.j;
            zqbVar2.k = zqbVar.k;
            zqbVar2.l = zqbVar.l;
            zqbVar2.m = zqbVar.m;
            zqbVar2.n = zqbVar.n;
            zqbVar2.o = zqbVar.o;
            zqbVar2.p = zqbVar.p;
            zqbVar2.q = zqbVar.q;
            zqbVar2.b = this;
            vqb vqbVar = this.j0;
            if (vqbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = vqbVar.c;
                obj.d = vqbVar.d;
                obj.e = vqbVar.e;
                obj.f = vqbVar.f;
                obj.g = vqbVar.g;
                obj.h = vqbVar.h;
                obj.i = vqbVar.i;
                obj.j = vqbVar.j;
                obj.k = vqbVar.k;
                obj.p = this;
                obj.q = zqbVar2;
                if (!TextUtils.isEmpty(vqbVar.a)) {
                    try {
                        File e = lyc.e(vqbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        lyc.a(e, lyc.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        fd4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(vqbVar.b)) {
                    if (!vqbVar.b.equals(vqbVar.a)) {
                        try {
                            File e3 = lyc.e(vqbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            lyc.a(e3, lyc.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            fd4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                zqbVar2.y = obj;
            }
            this.a0 = this.Z;
            zqbVar2.a = i;
            this.Z = i;
            this.j0 = zqbVar2.y;
            this.b0.put(i, zqbVar2);
            this.c0.add(0, zqbVar2);
            brb.H1(this);
            return zqbVar2;
        }
        return zqbVar;
    }

    public final int j(int i) {
        zqb zqbVar = (zqb) this.b0.get(i);
        if (zqbVar != null) {
            return zqbVar.c;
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
            return nd6.M0(2131743807, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return nd6.M0(2131743804, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return nd6.M0(2131743808, null);
        }
        if ("Day".equals(this.a)) {
            return nd6.M0(2131743803, null);
        }
        if ("Night".equals(this.a)) {
            return nd6.M0(2131743796, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == brb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == brb.n) {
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
            brb.G(brb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, zqb zqbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                vqb vqbVar = new vqb();
                vqbVar.a = jSONObject.getString("wall");
                vqbVar.b = jSONObject.getString("owall");
                vqbVar.d = jSONObject.getInt("pColor");
                vqbVar.e = jSONObject.getInt("pGrColor");
                vqbVar.f = jSONObject.optInt("pGrColor2");
                vqbVar.g = jSONObject.optInt("pGrColor3");
                vqbVar.h = jSONObject.getInt("pGrAngle");
                vqbVar.c = jSONObject.getString("wallSlug");
                vqbVar.i = jSONObject.getBoolean("wBlur");
                vqbVar.j = jSONObject.getBoolean("wMotion");
                vqbVar.k = (float) jSONObject.getDouble("pIntensity");
                vqbVar.p = this;
                vqbVar.q = zqbVar;
                if (zqbVar != null) {
                    zqbVar.y = vqbVar;
                } else {
                    this.j0 = vqbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    vqbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                zqb zqbVar = (zqb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, zqbVar, mk9.l(sb, zqbVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, b10.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        brb.w1(true, false);
        if (this == brb.I && brb.M == null) {
            if (this != brb.J) {
                z = false;
            }
            brb.I1(this, z, -1, null);
        }
    }

    public final void s() {
        op7.f(this.F).n(this, op7.Y1);
        op7.f(this.F).n(this, op7.Z1);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            zqb zqbVar = new zqb();
            zqbVar.a = iArr8[i];
            if (brb.j1(zqbVar)) {
                zqbVar.z = true;
            }
            zqbVar.c = iArr[i];
            zqbVar.b = this;
            zqbVar.e = iArr2[i];
            zqbVar.f = iArr3[i];
            long j = iArr4[i];
            zqbVar.j = j;
            boolean z = this.T;
            if (z && zqbVar.a == brb.n) {
                zqbVar.j = 4294967296L;
            } else {
                zqbVar.j = j;
            }
            if (z && zqbVar.a == brb.n) {
                zqbVar.k = 4294967296L;
            } else {
                zqbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && zqbVar.a == brb.n) {
                    zqbVar.l = 4294967296L;
                } else {
                    zqbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && zqbVar.a == brb.n) {
                    zqbVar.m = 4294967296L;
                } else {
                    zqbVar.m = iArr7[i];
                }
            }
            zqbVar.p = iArr10[i] / 100.0f;
            zqbVar.n = iArr9[i];
            zqbVar.o = strArr[i];
            if ((brb.j1(zqbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                zqbVar.e = -14316059;
                zqbVar.f = -12422433;
                zqbVar.g = -8304937;
                zqbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    zqbVar.p = -0.57f;
                    zqbVar.j = -9666650L;
                    zqbVar.k = -13749173L;
                    zqbVar.l = -8883033L;
                    zqbVar.m = -13421992L;
                }
            }
            this.b0.put(zqbVar.a, zqbVar);
            this.c0.add(zqbVar);
        }
        this.Y = ((zqb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        zqb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(vqb vqbVar) {
        if (this.j0 != vqbVar) {
            zqb i = i(false);
            vqb vqbVar2 = this.j0;
            if (vqbVar2 != null) {
                vqbVar2.a();
            }
            if (vqbVar != null) {
                vqbVar.q = i;
                vqbVar.p = this;
                vqbVar.c();
            }
            this.j0 = vqbVar;
            if (i != null) {
                i.y = vqbVar;
            }
        }
    }

    public arb() {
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
