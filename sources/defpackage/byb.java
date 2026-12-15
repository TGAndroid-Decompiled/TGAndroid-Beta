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
public final class byb implements nv7 {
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
    public xxb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public byb(byb bybVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = bybVar.a;
        this.b = bybVar.b;
        this.c = bybVar.c;
        this.d = bybVar.d;
        this.e = bybVar.e;
        this.f = bybVar.f;
        this.h = bybVar.h;
        this.n = bybVar.n;
        this.r = bybVar.r;
        this.s = bybVar.s;
        this.w = bybVar.w;
        this.x = bybVar.x;
        this.y = bybVar.y;
        this.E = bybVar.E;
        this.F = bybVar.F;
        this.G = bybVar.G;
        this.H = bybVar.H;
        this.I = bybVar.I;
        this.J = bybVar.J;
        this.K = bybVar.K;
        this.L = bybVar.L;
        this.M = bybVar.M;
        this.N = bybVar.N;
        this.O = bybVar.O;
        this.P = bybVar.P;
        this.Q = bybVar.Q;
        this.R = bybVar.R;
        this.S = bybVar.S;
        this.T = bybVar.T;
        this.U = bybVar.U;
        this.V = bybVar.V;
        this.W = bybVar.W;
        this.X = bybVar.X;
        this.Y = bybVar.Y;
        this.Z = bybVar.Z;
        this.a0 = bybVar.a0;
        this.b0 = bybVar.b0;
        this.c0 = bybVar.c0;
        this.d0 = bybVar.d0;
        this.g0 = bybVar.g0;
        this.h0 = bybVar.h0;
        this.i0 = bybVar.i0;
        this.j0 = bybVar.j0;
    }

    public static boolean a(ayb aybVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = cyb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = cyb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = cyb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = cyb.Y0(i9);
            }
            i6 = bm.t1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != aybVar.c && themeSettings.outbox_accent_color == aybVar.d && i == aybVar.e && i2 == aybVar.f && i3 == aybVar.g && i4 == aybVar.h && themeSettings.message_colors_animated == aybVar.i && i5 == aybVar.j && j == aybVar.k && j4 == aybVar.l && j3 == aybVar.m && i6 == aybVar.n && TextUtils.equals(str, aybVar.o) && Math.abs(f - aybVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != aybVar.c) {
        }
        return z;
    }

    public static byb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            byb bybVar = new byb();
            bybVar.a = jSONObject.getString("name");
            bybVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                bybVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                bybVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                bybVar.H = jSONObject.getBoolean("loaded");
            }
            return bybVar;
        } catch (Exception e) {
            bg4.g(e, true);
            return null;
        }
    }

    public static byb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        byb bybVar = new byb();
        bybVar.a = split[0];
        bybVar.b = split[1];
        return bybVar;
    }

    public static void g(ayb aybVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        aybVar.c = themeSettings.accent_color;
        aybVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        aybVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        aybVar.f = i2;
        if (aybVar.e == i2) {
            aybVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        aybVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        aybVar.h = i4;
        aybVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                aybVar.j = 4294967296L;
            } else {
                aybVar.j = cyb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                aybVar.k = 4294967296L;
            } else {
                aybVar.k = cyb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                aybVar.l = 4294967296L;
            } else {
                aybVar.l = cyb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                aybVar.m = 4294967296L;
            } else {
                aybVar.m = cyb.Y0(wallPaperSettings4.fourth_background_color);
            }
            aybVar.n = bm.t1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                aybVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                aybVar.p = wallPaperSettings5.intensity / 100.0f;
                aybVar.q = wallPaperSettings5.motion;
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
                    W0 = xn7.g(this.r, this.s, i, this.x);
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
            return d6d.c(g1, compressFormat, new File(str));
        } catch (Throwable th) {
            bg4.g(th, true);
            return false;
        }
    }

    public final ayb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            ayb aybVar = (ayb) longSparseArray.get(j);
            if (aybVar != null) {
                return aybVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            ayb aybVar2 = new ayb();
            g(aybVar2, themeSettings);
            aybVar2.b = this;
            aybVar2.a = i2;
            aybVar2.r = tL_theme;
            aybVar2.t = i;
            longSparseArray.put(i2, aybVar2);
            return aybVar2;
        }
        ayb aybVar3 = (ayb) this.d0.get(j);
        if (aybVar3 != null) {
            return aybVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        ayb aybVar4 = new ayb();
        g(aybVar4, themeSettings);
        aybVar4.b = this;
        aybVar4.a = i3;
        aybVar4.r = tL_theme;
        aybVar4.t = i;
        this.b0.put(i3, aybVar4);
        this.c0.add(0, aybVar4);
        cyb.I1(this);
        this.d0.put(j, aybVar4);
        return aybVar4;
    }

    public final ayb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = rv7.a2;
        if (i == i3 || i == rv7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.b(new gsb(this, (File) objArr[1], (byte) 1));
                } else if (str.equals(wf4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        byb i0 = cyb.i0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(i0.F).sendRequest(getwallpaper, new t2b(this, i0, (byte) 12));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(ayb aybVar, boolean z) {
        String o;
        String k;
        if (aybVar == null) {
            aybVar = i(false);
        }
        if (aybVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                k = ps9.k(sb, aybVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                k = ps9.k(sb2, aybVar.a, "_wp");
            }
            return k + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            o = io4.o(str2, "_wp_o");
        } else {
            o = io4.o(str2, "_wp");
        }
        return o + Utilities.b.nextInt() + ".jpg";
    }

    public final ayb i(boolean z) {
        ayb aybVar;
        if (this.c0 == null || (aybVar = (ayb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            ayb aybVar2 = new ayb();
            aybVar2.c = aybVar.c;
            aybVar2.d = aybVar.d;
            aybVar2.e = aybVar.e;
            aybVar2.f = aybVar.f;
            aybVar2.g = aybVar.g;
            aybVar2.h = aybVar.h;
            aybVar2.i = aybVar.i;
            aybVar2.j = aybVar.j;
            aybVar2.k = aybVar.k;
            aybVar2.l = aybVar.l;
            aybVar2.m = aybVar.m;
            aybVar2.n = aybVar.n;
            aybVar2.o = aybVar.o;
            aybVar2.p = aybVar.p;
            aybVar2.q = aybVar.q;
            aybVar2.b = this;
            xxb xxbVar = this.j0;
            if (xxbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = xxbVar.c;
                obj.d = xxbVar.d;
                obj.e = xxbVar.e;
                obj.f = xxbVar.f;
                obj.g = xxbVar.g;
                obj.h = xxbVar.h;
                obj.i = xxbVar.i;
                obj.j = xxbVar.j;
                obj.k = xxbVar.k;
                obj.p = this;
                obj.q = aybVar2;
                if (!TextUtils.isEmpty(xxbVar.a)) {
                    try {
                        File e = d6d.e(xxbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        d6d.a(e, d6d.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        bg4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(xxbVar.b)) {
                    if (!xxbVar.b.equals(xxbVar.a)) {
                        try {
                            File e3 = d6d.e(xxbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            d6d.a(e3, d6d.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            bg4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                aybVar2.y = obj;
            }
            this.a0 = this.Z;
            aybVar2.a = i;
            this.Z = i;
            this.j0 = aybVar2.y;
            this.b0.put(i, aybVar2);
            this.c0.add(0, aybVar2);
            cyb.I1(this);
            return aybVar2;
        }
        return aybVar;
    }

    public final int j(int i) {
        ayb aybVar = (ayb) this.b0.get(i);
        if (aybVar != null) {
            return aybVar.c;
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
            return hi6.M0(2131743742, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return hi6.M0(2131743739, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return hi6.M0(2131743743, null);
        }
        if ("Day".equals(this.a)) {
            return hi6.M0(2131743738, null);
        }
        if ("Night".equals(this.a)) {
            return hi6.M0(2131743731, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == cyb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == cyb.n) {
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
            cyb.D(cyb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, ayb aybVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                xxb xxbVar = new xxb();
                xxbVar.a = jSONObject.getString("wall");
                xxbVar.b = jSONObject.getString("owall");
                xxbVar.d = jSONObject.getInt("pColor");
                xxbVar.e = jSONObject.getInt("pGrColor");
                xxbVar.f = jSONObject.optInt("pGrColor2");
                xxbVar.g = jSONObject.optInt("pGrColor3");
                xxbVar.h = jSONObject.getInt("pGrAngle");
                xxbVar.c = jSONObject.getString("wallSlug");
                xxbVar.i = jSONObject.getBoolean("wBlur");
                xxbVar.j = jSONObject.getBoolean("wMotion");
                xxbVar.k = (float) jSONObject.getDouble("pIntensity");
                xxbVar.p = this;
                xxbVar.q = aybVar;
                if (aybVar != null) {
                    aybVar.y = xxbVar;
                } else {
                    this.j0 = xxbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    xxbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                ayb aybVar = (ayb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, aybVar, ps9.k(sb, aybVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, o40.l(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        cyb.w1(true, false);
        if (this == cyb.I && cyb.M == null) {
            if (this != cyb.J) {
                z = false;
            }
            cyb.J1(this, z, -1, null);
        }
    }

    public final void s() {
        rv7.f(this.F).n(this, rv7.a2);
        rv7.f(this.F).n(this, rv7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            ayb aybVar = new ayb();
            aybVar.a = iArr8[i];
            if (cyb.j1(aybVar)) {
                aybVar.z = true;
            }
            aybVar.c = iArr[i];
            aybVar.b = this;
            aybVar.e = iArr2[i];
            aybVar.f = iArr3[i];
            long j = iArr4[i];
            aybVar.j = j;
            boolean z = this.T;
            if (z && aybVar.a == cyb.n) {
                aybVar.j = 4294967296L;
            } else {
                aybVar.j = j;
            }
            if (z && aybVar.a == cyb.n) {
                aybVar.k = 4294967296L;
            } else {
                aybVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && aybVar.a == cyb.n) {
                    aybVar.l = 4294967296L;
                } else {
                    aybVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && aybVar.a == cyb.n) {
                    aybVar.m = 4294967296L;
                } else {
                    aybVar.m = iArr7[i];
                }
            }
            aybVar.p = iArr10[i] / 100.0f;
            aybVar.n = iArr9[i];
            aybVar.o = strArr[i];
            if ((cyb.j1(aybVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                aybVar.e = -14316059;
                aybVar.f = -12422433;
                aybVar.g = -8304937;
                aybVar.h = -6340950;
                if (this.a.equals("Night")) {
                    aybVar.p = -0.57f;
                    aybVar.j = -9666650L;
                    aybVar.k = -13749173L;
                    aybVar.l = -8883033L;
                    aybVar.m = -13421992L;
                }
            }
            this.b0.put(aybVar.a, aybVar);
            this.c0.add(aybVar);
        }
        this.Y = ((ayb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        ayb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(xxb xxbVar) {
        if (this.j0 != xxbVar) {
            ayb i = i(false);
            xxb xxbVar2 = this.j0;
            if (xxbVar2 != null) {
                xxbVar2.a();
            }
            if (xxbVar != null) {
                xxbVar.q = i;
                xxbVar.p = this;
                xxbVar.c();
            }
            this.j0 = xxbVar;
            if (i != null) {
                i.y = xxbVar;
            }
        }
    }

    public byb() {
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
