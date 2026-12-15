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
public final class dyb implements ov7 {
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
    public zxb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public dyb(dyb dybVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = dybVar.a;
        this.b = dybVar.b;
        this.c = dybVar.c;
        this.d = dybVar.d;
        this.e = dybVar.e;
        this.f = dybVar.f;
        this.h = dybVar.h;
        this.n = dybVar.n;
        this.r = dybVar.r;
        this.s = dybVar.s;
        this.w = dybVar.w;
        this.x = dybVar.x;
        this.y = dybVar.y;
        this.E = dybVar.E;
        this.F = dybVar.F;
        this.G = dybVar.G;
        this.H = dybVar.H;
        this.I = dybVar.I;
        this.J = dybVar.J;
        this.K = dybVar.K;
        this.L = dybVar.L;
        this.M = dybVar.M;
        this.N = dybVar.N;
        this.O = dybVar.O;
        this.P = dybVar.P;
        this.Q = dybVar.Q;
        this.R = dybVar.R;
        this.S = dybVar.S;
        this.T = dybVar.T;
        this.U = dybVar.U;
        this.V = dybVar.V;
        this.W = dybVar.W;
        this.X = dybVar.X;
        this.Y = dybVar.Y;
        this.Z = dybVar.Z;
        this.a0 = dybVar.a0;
        this.b0 = dybVar.b0;
        this.c0 = dybVar.c0;
        this.d0 = dybVar.d0;
        this.g0 = dybVar.g0;
        this.h0 = dybVar.h0;
        this.i0 = dybVar.i0;
        this.j0 = dybVar.j0;
    }

    public static boolean a(cyb cybVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = eyb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = eyb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = eyb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = eyb.Y0(i9);
            }
            i6 = bm.t1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != cybVar.c && themeSettings.outbox_accent_color == cybVar.d && i == cybVar.e && i2 == cybVar.f && i3 == cybVar.g && i4 == cybVar.h && themeSettings.message_colors_animated == cybVar.i && i5 == cybVar.j && j == cybVar.k && j4 == cybVar.l && j3 == cybVar.m && i6 == cybVar.n && TextUtils.equals(str, cybVar.o) && Math.abs(f - cybVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != cybVar.c) {
        }
        return z;
    }

    public static dyb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            dyb dybVar = new dyb();
            dybVar.a = jSONObject.getString("name");
            dybVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                dybVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                dybVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                dybVar.H = jSONObject.getBoolean("loaded");
            }
            return dybVar;
        } catch (Exception e) {
            cg4.g(e, true);
            return null;
        }
    }

    public static dyb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        dyb dybVar = new dyb();
        dybVar.a = split[0];
        dybVar.b = split[1];
        return dybVar;
    }

    public static void g(cyb cybVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        cybVar.c = themeSettings.accent_color;
        cybVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        cybVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        cybVar.f = i2;
        if (cybVar.e == i2) {
            cybVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        cybVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        cybVar.h = i4;
        cybVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                cybVar.j = 4294967296L;
            } else {
                cybVar.j = eyb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                cybVar.k = 4294967296L;
            } else {
                cybVar.k = eyb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                cybVar.l = 4294967296L;
            } else {
                cybVar.l = eyb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                cybVar.m = 4294967296L;
            } else {
                cybVar.m = eyb.Y0(wallPaperSettings4.fourth_background_color);
            }
            cybVar.n = bm.t1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                cybVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                cybVar.p = wallPaperSettings5.intensity / 100.0f;
                cybVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int W0;
        try {
            Bitmap g1 = bm.g1(bm.M(640.0f), bm.M(360.0f), file.getAbsolutePath(), null, 0);
            if (g1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(g1.getWidth(), g1.getHeight(), g1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    W0 = yn7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        W0 = bm.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(hf0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        W0 = bm.W0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(W0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.E / 100.0f) * 255.0f));
                canvas.drawBitmap(g1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                g1 = createBitmap;
            }
            if (this.h) {
                g1 = Utilities.e(g1);
            }
            if (this.w != 0) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else {
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
            return f6d.c(g1, compressFormat, new File(str));
        } catch (Throwable th) {
            cg4.g(th, true);
            return false;
        }
    }

    public final cyb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            cyb cybVar = (cyb) longSparseArray.get(j);
            if (cybVar != null) {
                return cybVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            cyb cybVar2 = new cyb();
            g(cybVar2, themeSettings);
            cybVar2.b = this;
            cybVar2.a = i2;
            cybVar2.r = tL_theme;
            cybVar2.t = i;
            longSparseArray.put(i2, cybVar2);
            return cybVar2;
        }
        cyb cybVar3 = (cyb) this.d0.get(j);
        if (cybVar3 != null) {
            return cybVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        cyb cybVar4 = new cyb();
        g(cybVar4, themeSettings);
        cybVar4.b = this;
        cybVar4.a = i3;
        cybVar4.r = tL_theme;
        cybVar4.t = i;
        this.b0.put(i3, cybVar4);
        this.c0.add(0, cybVar4);
        eyb.I1(this);
        this.d0.put(j, cybVar4);
        return cybVar4;
    }

    public final cyb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = sv7.a2;
        if (i == i3 || i == sv7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.b(new apb(this, (File) objArr[1], (byte) 2));
                } else if (str.equals(xf4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        dyb i0 = eyb.i0(file, tL_theme2.title, tL_theme2);
                        if (i0 != null && i0.c != null && !new File(i0.c).exists()) {
                            this.r = i0.r;
                            this.s = i0.s;
                            this.w = i0.w;
                            this.x = i0.x;
                            this.y = i0.y;
                            this.h = i0.h;
                            this.E = i0.E;
                            this.i0 = i0.c;
                            TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                            tL_inputWallPaperSlug.slug = i0.e;
                            getwallpaper.wallpaper = tL_inputWallPaperSlug;
                            ConnectionsManager.getInstance(i0.F).sendRequest(getwallpaper, new u2b(this, i0, (byte) 12));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(cyb cybVar, boolean z) {
        String o;
        String k;
        if (cybVar == null) {
            cybVar = i(false);
        }
        if (cybVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                k = qs9.k(sb, cybVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                k = qs9.k(sb2, cybVar.a, "_wp");
            }
            return k + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            o = jo4.o(str2, "_wp_o");
        } else {
            o = jo4.o(str2, "_wp");
        }
        return o + Utilities.b.nextInt() + ".jpg";
    }

    public final cyb i(boolean z) {
        cyb cybVar;
        if (this.c0 == null || (cybVar = (cyb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            cyb cybVar2 = new cyb();
            cybVar2.c = cybVar.c;
            cybVar2.d = cybVar.d;
            cybVar2.e = cybVar.e;
            cybVar2.f = cybVar.f;
            cybVar2.g = cybVar.g;
            cybVar2.h = cybVar.h;
            cybVar2.i = cybVar.i;
            cybVar2.j = cybVar.j;
            cybVar2.k = cybVar.k;
            cybVar2.l = cybVar.l;
            cybVar2.m = cybVar.m;
            cybVar2.n = cybVar.n;
            cybVar2.o = cybVar.o;
            cybVar2.p = cybVar.p;
            cybVar2.q = cybVar.q;
            cybVar2.b = this;
            zxb zxbVar = this.j0;
            if (zxbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = zxbVar.c;
                obj.d = zxbVar.d;
                obj.e = zxbVar.e;
                obj.f = zxbVar.f;
                obj.g = zxbVar.g;
                obj.h = zxbVar.h;
                obj.i = zxbVar.i;
                obj.j = zxbVar.j;
                obj.k = zxbVar.k;
                obj.p = this;
                obj.q = cybVar2;
                if (!TextUtils.isEmpty(zxbVar.a)) {
                    try {
                        File e = f6d.e(zxbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        f6d.a(e, f6d.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        cg4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(zxbVar.b)) {
                    if (!zxbVar.b.equals(zxbVar.a)) {
                        try {
                            File e3 = f6d.e(zxbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            f6d.a(e3, f6d.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            cg4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                cybVar2.y = obj;
            }
            this.a0 = this.Z;
            cybVar2.a = i;
            this.Z = i;
            this.j0 = cybVar2.y;
            this.b0.put(i, cybVar2);
            this.c0.add(0, cybVar2);
            eyb.I1(this);
            return cybVar2;
        }
        return cybVar;
    }

    public final int j(int i) {
        cyb cybVar = (cyb) this.b0.get(i);
        if (cybVar != null) {
            return cybVar.c;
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
            return ii6.M0(2131743742, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return ii6.M0(2131743739, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return ii6.M0(2131743743, null);
        }
        if ("Day".equals(this.a)) {
            return ii6.M0(2131743738, null);
        }
        if ("Night".equals(this.a)) {
            return ii6.M0(2131743731, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == eyb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == eyb.n) {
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
            eyb.D(eyb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, cyb cybVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                zxb zxbVar = new zxb();
                zxbVar.a = jSONObject.getString("wall");
                zxbVar.b = jSONObject.getString("owall");
                zxbVar.d = jSONObject.getInt("pColor");
                zxbVar.e = jSONObject.getInt("pGrColor");
                zxbVar.f = jSONObject.optInt("pGrColor2");
                zxbVar.g = jSONObject.optInt("pGrColor3");
                zxbVar.h = jSONObject.getInt("pGrAngle");
                zxbVar.c = jSONObject.getString("wallSlug");
                zxbVar.i = jSONObject.getBoolean("wBlur");
                zxbVar.j = jSONObject.getBoolean("wMotion");
                zxbVar.k = (float) jSONObject.getDouble("pIntensity");
                zxbVar.p = this;
                zxbVar.q = cybVar;
                if (cybVar != null) {
                    cybVar.y = zxbVar;
                } else {
                    this.j0 = zxbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    zxbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                cyb cybVar = (cyb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, cybVar, qs9.k(sb, cybVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, o40.l(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        eyb.w1(true, false);
        if (this == eyb.I && eyb.M == null) {
            if (this != eyb.J) {
                z = false;
            }
            eyb.J1(this, z, -1, null);
        }
    }

    public final void s() {
        sv7.f(this.F).n(this, sv7.a2);
        sv7.f(this.F).n(this, sv7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            cyb cybVar = new cyb();
            cybVar.a = iArr8[i];
            if (eyb.j1(cybVar)) {
                cybVar.z = true;
            }
            cybVar.c = iArr[i];
            cybVar.b = this;
            cybVar.e = iArr2[i];
            cybVar.f = iArr3[i];
            long j = iArr4[i];
            cybVar.j = j;
            boolean z = this.T;
            if (z && cybVar.a == eyb.n) {
                cybVar.j = 4294967296L;
            } else {
                cybVar.j = j;
            }
            if (z && cybVar.a == eyb.n) {
                cybVar.k = 4294967296L;
            } else {
                cybVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && cybVar.a == eyb.n) {
                    cybVar.l = 4294967296L;
                } else {
                    cybVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && cybVar.a == eyb.n) {
                    cybVar.m = 4294967296L;
                } else {
                    cybVar.m = iArr7[i];
                }
            }
            cybVar.p = iArr10[i] / 100.0f;
            cybVar.n = iArr9[i];
            cybVar.o = strArr[i];
            if ((eyb.j1(cybVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                cybVar.e = -14316059;
                cybVar.f = -12422433;
                cybVar.g = -8304937;
                cybVar.h = -6340950;
                if (this.a.equals("Night")) {
                    cybVar.p = -0.57f;
                    cybVar.j = -9666650L;
                    cybVar.k = -13749173L;
                    cybVar.l = -8883033L;
                    cybVar.m = -13421992L;
                }
            }
            this.b0.put(cybVar.a, cybVar);
            this.c0.add(cybVar);
        }
        this.Y = ((cyb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        cyb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(zxb zxbVar) {
        if (this.j0 != zxbVar) {
            cyb i = i(false);
            zxb zxbVar2 = this.j0;
            if (zxbVar2 != null) {
                zxbVar2.a();
            }
            if (zxbVar != null) {
                zxbVar.q = i;
                zxbVar.p = this;
                zxbVar.c();
            }
            this.j0 = zxbVar;
            if (i != null) {
                i.y = zxbVar;
            }
        }
    }

    public dyb() {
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
