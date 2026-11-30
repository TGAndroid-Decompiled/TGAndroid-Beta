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
public final class oqb implements ap7 {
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
    public jqb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public oqb(oqb oqbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = oqbVar.a;
        this.b = oqbVar.b;
        this.c = oqbVar.c;
        this.d = oqbVar.d;
        this.e = oqbVar.e;
        this.f = oqbVar.f;
        this.h = oqbVar.h;
        this.n = oqbVar.n;
        this.r = oqbVar.r;
        this.s = oqbVar.s;
        this.w = oqbVar.w;
        this.x = oqbVar.x;
        this.y = oqbVar.y;
        this.E = oqbVar.E;
        this.F = oqbVar.F;
        this.G = oqbVar.G;
        this.H = oqbVar.H;
        this.I = oqbVar.I;
        this.J = oqbVar.J;
        this.K = oqbVar.K;
        this.L = oqbVar.L;
        this.M = oqbVar.M;
        this.N = oqbVar.N;
        this.O = oqbVar.O;
        this.P = oqbVar.P;
        this.Q = oqbVar.Q;
        this.R = oqbVar.R;
        this.S = oqbVar.S;
        this.T = oqbVar.T;
        this.U = oqbVar.U;
        this.V = oqbVar.V;
        this.W = oqbVar.W;
        this.X = oqbVar.X;
        this.Y = oqbVar.Y;
        this.Z = oqbVar.Z;
        this.a0 = oqbVar.a0;
        this.b0 = oqbVar.b0;
        this.c0 = oqbVar.c0;
        this.d0 = oqbVar.d0;
        this.g0 = oqbVar.g0;
        this.h0 = oqbVar.h0;
        this.i0 = oqbVar.i0;
        this.j0 = oqbVar.j0;
    }

    public static boolean a(nqb nqbVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = pqb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = pqb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = pqb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = pqb.Y0(i9);
            }
            i6 = gl.r1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != nqbVar.c && themeSettings.outbox_accent_color == nqbVar.d && i == nqbVar.e && i2 == nqbVar.f && i3 == nqbVar.g && i4 == nqbVar.h && themeSettings.message_colors_animated == nqbVar.i && i5 == nqbVar.j && j == nqbVar.k && j4 == nqbVar.l && j3 == nqbVar.m && i6 == nqbVar.n && TextUtils.equals(str, nqbVar.o) && Math.abs(f - nqbVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != nqbVar.c) {
        }
        return z;
    }

    public static oqb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            oqb oqbVar = new oqb();
            oqbVar.a = jSONObject.getString("name");
            oqbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                oqbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                oqbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                oqbVar.H = jSONObject.getBoolean("loaded");
            }
            return oqbVar;
        } catch (Exception e) {
            yc4.g(e, true);
            return null;
        }
    }

    public static oqb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        oqb oqbVar = new oqb();
        oqbVar.a = split[0];
        oqbVar.b = split[1];
        return oqbVar;
    }

    public static void g(nqb nqbVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        nqbVar.c = themeSettings.accent_color;
        nqbVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        nqbVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        nqbVar.f = i2;
        if (nqbVar.e == i2) {
            nqbVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        nqbVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        nqbVar.h = i4;
        nqbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                nqbVar.j = 4294967296L;
            } else {
                nqbVar.j = pqb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                nqbVar.k = 4294967296L;
            } else {
                nqbVar.k = pqb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                nqbVar.l = 4294967296L;
            } else {
                nqbVar.l = pqb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                nqbVar.m = 4294967296L;
            } else {
                nqbVar.m = pqb.Y0(wallPaperSettings4.fourth_background_color);
            }
            nqbVar.n = gl.r1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                nqbVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                nqbVar.p = wallPaperSettings5.intensity / 100.0f;
                nqbVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int V0;
        try {
            Bitmap e1 = gl.e1(gl.M(640.0f), gl.M(360.0f), file.getAbsolutePath(), null, 0);
            if (e1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(e1.getWidth(), e1.getHeight(), e1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    V0 = pi7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        V0 = gl.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(yd0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        V0 = gl.V0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(V0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.E / 100.0f) * 255.0f));
                canvas.drawBitmap(e1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                e1 = createBitmap;
            }
            if (this.h) {
                e1 = Utilities.e(e1);
            }
            if (this.w != 0) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else {
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
            return byc.c(e1, compressFormat, new File(str));
        } catch (Throwable th) {
            yc4.g(th, true);
            return false;
        }
    }

    public final nqb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            nqb nqbVar = (nqb) longSparseArray.get(j);
            if (nqbVar != null) {
                return nqbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            nqb nqbVar2 = new nqb();
            g(nqbVar2, themeSettings);
            nqbVar2.b = this;
            nqbVar2.a = i2;
            nqbVar2.r = tL_theme;
            nqbVar2.t = i;
            longSparseArray.put(i2, nqbVar2);
            return nqbVar2;
        }
        nqb nqbVar3 = (nqb) this.d0.get(j);
        if (nqbVar3 != null) {
            return nqbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        nqb nqbVar4 = new nqb();
        g(nqbVar4, themeSettings);
        nqbVar4.b = this;
        nqbVar4.a = i3;
        nqbVar4.r = tL_theme;
        nqbVar4.t = i;
        this.b0.put(i3, nqbVar4);
        this.c0.add(0, nqbVar4);
        pqb.H1(this);
        this.d0.put(j, nqbVar4);
        return nqbVar4;
    }

    public final nqb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = ep7.Y1;
        if (i == i3 || i == ep7.Z1) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.c(new pbb(this, (File) objArr[1], (byte) 8));
                } else if (str.equals(tc4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        oqb k0 = pqb.k0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new tua(this, k0, (byte) 13));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(nqb nqbVar, boolean z) {
        String o;
        String l;
        if (nqbVar == null) {
            nqbVar = i(false);
        }
        if (nqbVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                l = ck9.l(sb, nqbVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                l = ck9.l(sb2, nqbVar.a, "_wp");
            }
            return l + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            o = me4.o(str2, "_wp_o");
        } else {
            o = me4.o(str2, "_wp");
        }
        return o + Utilities.b.nextInt() + ".jpg";
    }

    public final nqb i(boolean z) {
        nqb nqbVar;
        if (this.c0 == null || (nqbVar = (nqb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            nqb nqbVar2 = new nqb();
            nqbVar2.c = nqbVar.c;
            nqbVar2.d = nqbVar.d;
            nqbVar2.e = nqbVar.e;
            nqbVar2.f = nqbVar.f;
            nqbVar2.g = nqbVar.g;
            nqbVar2.h = nqbVar.h;
            nqbVar2.i = nqbVar.i;
            nqbVar2.j = nqbVar.j;
            nqbVar2.k = nqbVar.k;
            nqbVar2.l = nqbVar.l;
            nqbVar2.m = nqbVar.m;
            nqbVar2.n = nqbVar.n;
            nqbVar2.o = nqbVar.o;
            nqbVar2.p = nqbVar.p;
            nqbVar2.q = nqbVar.q;
            nqbVar2.b = this;
            jqb jqbVar = this.j0;
            if (jqbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = jqbVar.c;
                obj.d = jqbVar.d;
                obj.e = jqbVar.e;
                obj.f = jqbVar.f;
                obj.g = jqbVar.g;
                obj.h = jqbVar.h;
                obj.i = jqbVar.i;
                obj.j = jqbVar.j;
                obj.k = jqbVar.k;
                obj.p = this;
                obj.q = nqbVar2;
                if (!TextUtils.isEmpty(jqbVar.a)) {
                    try {
                        File e = byc.e(jqbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        byc.a(e, byc.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        yc4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(jqbVar.b)) {
                    if (!jqbVar.b.equals(jqbVar.a)) {
                        try {
                            File e3 = byc.e(jqbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            byc.a(e3, byc.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            yc4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                nqbVar2.y = obj;
            }
            this.a0 = this.Z;
            nqbVar2.a = i;
            this.Z = i;
            this.j0 = nqbVar2.y;
            this.b0.put(i, nqbVar2);
            this.c0.add(0, nqbVar2);
            pqb.H1(this);
            return nqbVar2;
        }
        return nqbVar;
    }

    public final int j(int i) {
        nqb nqbVar = (nqb) this.b0.get(i);
        if (nqbVar != null) {
            return nqbVar.c;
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
            return sc6.M0(2131743831, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return sc6.M0(2131743828, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return sc6.M0(2131743832, null);
        }
        if ("Day".equals(this.a)) {
            return sc6.M0(2131743827, null);
        }
        if ("Night".equals(this.a)) {
            return sc6.M0(2131743820, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == pqb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == pqb.n) {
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
            pqb.G(pqb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, nqb nqbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                jqb jqbVar = new jqb();
                jqbVar.a = jSONObject.getString("wall");
                jqbVar.b = jSONObject.getString("owall");
                jqbVar.d = jSONObject.getInt("pColor");
                jqbVar.e = jSONObject.getInt("pGrColor");
                jqbVar.f = jSONObject.optInt("pGrColor2");
                jqbVar.g = jSONObject.optInt("pGrColor3");
                jqbVar.h = jSONObject.getInt("pGrAngle");
                jqbVar.c = jSONObject.getString("wallSlug");
                jqbVar.i = jSONObject.getBoolean("wBlur");
                jqbVar.j = jSONObject.getBoolean("wMotion");
                jqbVar.k = (float) jSONObject.getDouble("pIntensity");
                jqbVar.p = this;
                jqbVar.q = nqbVar;
                if (nqbVar != null) {
                    nqbVar.y = jqbVar;
                } else {
                    this.j0 = jqbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    jqbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                nqb nqbVar = (nqb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, nqbVar, ck9.l(sb, nqbVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, b00.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        pqb.w1(true, false);
        if (this == pqb.I && pqb.M == null) {
            if (this != pqb.J) {
                z = false;
            }
            pqb.I1(this, z, -1, null);
        }
    }

    public final void s() {
        ep7.f(this.F).n(this, ep7.Y1);
        ep7.f(this.F).n(this, ep7.Z1);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            nqb nqbVar = new nqb();
            nqbVar.a = iArr8[i];
            if (pqb.j1(nqbVar)) {
                nqbVar.z = true;
            }
            nqbVar.c = iArr[i];
            nqbVar.b = this;
            nqbVar.e = iArr2[i];
            nqbVar.f = iArr3[i];
            long j = iArr4[i];
            nqbVar.j = j;
            boolean z = this.T;
            if (z && nqbVar.a == pqb.n) {
                nqbVar.j = 4294967296L;
            } else {
                nqbVar.j = j;
            }
            if (z && nqbVar.a == pqb.n) {
                nqbVar.k = 4294967296L;
            } else {
                nqbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && nqbVar.a == pqb.n) {
                    nqbVar.l = 4294967296L;
                } else {
                    nqbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && nqbVar.a == pqb.n) {
                    nqbVar.m = 4294967296L;
                } else {
                    nqbVar.m = iArr7[i];
                }
            }
            nqbVar.p = iArr10[i] / 100.0f;
            nqbVar.n = iArr9[i];
            nqbVar.o = strArr[i];
            if ((pqb.j1(nqbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                nqbVar.e = -14316059;
                nqbVar.f = -12422433;
                nqbVar.g = -8304937;
                nqbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    nqbVar.p = -0.57f;
                    nqbVar.j = -9666650L;
                    nqbVar.k = -13749173L;
                    nqbVar.l = -8883033L;
                    nqbVar.m = -13421992L;
                }
            }
            this.b0.put(nqbVar.a, nqbVar);
            this.c0.add(nqbVar);
        }
        this.Y = ((nqb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        nqb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(jqb jqbVar) {
        if (this.j0 != jqbVar) {
            nqb i = i(false);
            jqb jqbVar2 = this.j0;
            if (jqbVar2 != null) {
                jqbVar2.a();
            }
            if (jqbVar != null) {
                jqbVar.q = i;
                jqbVar.p = this;
                jqbVar.c();
            }
            this.j0 = jqbVar;
            if (i != null) {
                i.y = jqbVar;
            }
        }
    }

    public oqb() {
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
