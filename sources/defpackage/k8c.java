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
import org.telegram.tlgen.TLMethod_account_getWallPaper;
public final class k8c implements f38 {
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
    public g8c m0;
    public boolean n;
    public int n0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public k8c(k8c k8cVar) {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
        this.a = k8cVar.a;
        this.b = k8cVar.b;
        this.c = k8cVar.c;
        this.d = k8cVar.d;
        this.e = k8cVar.e;
        this.f = k8cVar.f;
        this.h = k8cVar.h;
        this.n = k8cVar.n;
        this.r = k8cVar.r;
        this.s = k8cVar.s;
        this.w = k8cVar.w;
        this.x = k8cVar.x;
        this.y = k8cVar.y;
        this.H = k8cVar.H;
        this.I = k8cVar.I;
        this.J = k8cVar.J;
        this.K = k8cVar.K;
        this.L = k8cVar.L;
        this.M = k8cVar.M;
        this.N = k8cVar.N;
        this.O = k8cVar.O;
        this.P = k8cVar.P;
        this.Q = k8cVar.Q;
        this.R = k8cVar.R;
        this.S = k8cVar.S;
        this.T = k8cVar.T;
        this.U = k8cVar.U;
        this.V = k8cVar.V;
        this.W = k8cVar.W;
        this.X = k8cVar.X;
        this.Y = k8cVar.Y;
        this.Z = k8cVar.Z;
        this.a0 = k8cVar.a0;
        this.b0 = k8cVar.b0;
        this.c0 = k8cVar.c0;
        this.d0 = k8cVar.d0;
        this.e0 = k8cVar.e0;
        this.f0 = k8cVar.f0;
        this.g0 = k8cVar.g0;
        this.j0 = k8cVar.j0;
        this.k0 = k8cVar.k0;
        this.l0 = k8cVar.l0;
        this.m0 = k8cVar.m0;
    }

    public static boolean a(j8c j8cVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = l8c.a1(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = l8c.a1(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = l8c.a1(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = l8c.a1(i9);
            }
            i6 = cn.u1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != j8cVar.c && themeSettings.outbox_accent_color == j8cVar.d && i == j8cVar.e && i2 == j8cVar.f && i3 == j8cVar.g && i4 == j8cVar.h && themeSettings.message_colors_animated == j8cVar.i && i5 == j8cVar.j && j == j8cVar.k && j4 == j8cVar.l && j3 == j8cVar.m && i6 == j8cVar.n && TextUtils.equals(str, j8cVar.o) && Math.abs(f - j8cVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != j8cVar.c) {
        }
        return z;
    }

    public static k8c e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            k8c k8cVar = new k8c();
            k8cVar.a = jSONObject.getString("name");
            k8cVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                k8cVar.I = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                k8cVar.J = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                k8cVar.K = jSONObject.getBoolean("loaded");
            }
            return k8cVar;
        } catch (Exception e) {
            tk4.g(e, true);
            return null;
        }
    }

    public static k8c f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        k8c k8cVar = new k8c();
        k8cVar.a = split[0];
        k8cVar.b = split[1];
        return k8cVar;
    }

    public static void g(j8c j8cVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        j8cVar.c = themeSettings.accent_color;
        j8cVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        j8cVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        j8cVar.f = i2;
        if (j8cVar.e == i2) {
            j8cVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        j8cVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        j8cVar.h = i4;
        j8cVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                j8cVar.j = 4294967296L;
            } else {
                j8cVar.j = l8c.a1(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                j8cVar.k = 4294967296L;
            } else {
                j8cVar.k = l8c.a1(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                j8cVar.l = 4294967296L;
            } else {
                j8cVar.l = l8c.a1(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                j8cVar.m = 4294967296L;
            } else {
                j8cVar.m = l8c.a1(wallPaperSettings4.fourth_background_color);
            }
            j8cVar.n = cn.u1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                j8cVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                j8cVar.p = wallPaperSettings5.intensity / 100.0f;
                j8cVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int X0;
        try {
            Bitmap h1 = cn.h1(cn.M(640.0f), cn.M(360.0f), file.getAbsolutePath(), null, 0);
            if (h1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(h1.getWidth(), h1.getHeight(), h1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    X0 = dv7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        X0 = cn.y0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(sg0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        X0 = cn.X0(i3, false);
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
            return ejd.c(h1, compressFormat, new File(str));
        } catch (Throwable th) {
            tk4.g(th, true);
            return false;
        }
    }

    public final j8c c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.h0;
            j8c j8cVar = (j8c) longSparseArray.get(j);
            if (j8cVar != null) {
                return j8cVar;
            }
            int i2 = this.i0 + 1;
            this.i0 = i2;
            j8c j8cVar2 = new j8c();
            g(j8cVar2, themeSettings);
            j8cVar2.b = this;
            j8cVar2.a = i2;
            j8cVar2.r = tL_theme;
            j8cVar2.t = i;
            longSparseArray.put(i2, j8cVar2);
            return j8cVar2;
        }
        j8c j8cVar3 = (j8c) this.g0.get(j);
        if (j8cVar3 != null) {
            return j8cVar3;
        }
        int i3 = this.j0 + 1;
        this.j0 = i3;
        j8c j8cVar4 = new j8c();
        g(j8cVar4, themeSettings);
        j8cVar4.b = this;
        j8cVar4.a = i3;
        j8cVar4.r = tL_theme;
        j8cVar4.t = i;
        this.e0.put(i3, j8cVar4);
        this.f0.add(0, j8cVar4);
        l8c.J1(this);
        this.g0.put(j, j8cVar4);
        return j8cVar4;
    }

    public final j8c d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = j38.a2;
        if (i == i3 || i == j38.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.J;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.k0)) {
                    this.k0 = null;
                    Utilities.e.b(new rpb(this, (File) objArr[1], (byte) 27));
                } else if (str.equals(ok4.t(null, this.J.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.J;
                        k8c j0 = l8c.j0(file, tL_theme2.title, tL_theme2);
                        if (j0 != null && j0.c != null && !new File(j0.c).exists()) {
                            this.r = j0.r;
                            this.s = j0.s;
                            this.w = j0.w;
                            this.x = j0.x;
                            this.y = j0.y;
                            this.h = j0.h;
                            this.H = j0.H;
                            this.l0 = j0.c;
                            TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
                            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                            tL_inputWallPaperSlug.slug = j0.e;
                            tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
                            ConnectionsManager.getInstance(j0.I).sendRequest(tLMethod_account_getWallPaper, new f4b(this, j0, (byte) 17));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(j8c j8cVar, boolean z) {
        String q;
        String i;
        if (j8cVar == null) {
            j8cVar = i(false);
        }
        if (j8cVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                i = xyb.i(sb, j8cVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                i = xyb.i(sb2, j8cVar.a, "_wp");
            }
            return i + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            q = rl4.q(str2, "_wp_o");
        } else {
            q = rl4.q(str2, "_wp");
        }
        return q + Utilities.b.nextInt() + ".jpg";
    }

    public final j8c i(boolean z) {
        j8c j8cVar;
        if (this.f0 == null || (j8cVar = (j8c) this.e0.get(this.c0)) == null) {
            return null;
        }
        if (z) {
            int i = this.j0 + 1;
            this.j0 = i;
            j8c j8cVar2 = new j8c();
            j8cVar2.c = j8cVar.c;
            j8cVar2.d = j8cVar.d;
            j8cVar2.e = j8cVar.e;
            j8cVar2.f = j8cVar.f;
            j8cVar2.g = j8cVar.g;
            j8cVar2.h = j8cVar.h;
            j8cVar2.i = j8cVar.i;
            j8cVar2.j = j8cVar.j;
            j8cVar2.k = j8cVar.k;
            j8cVar2.l = j8cVar.l;
            j8cVar2.m = j8cVar.m;
            j8cVar2.n = j8cVar.n;
            j8cVar2.o = j8cVar.o;
            j8cVar2.p = j8cVar.p;
            j8cVar2.q = j8cVar.q;
            j8cVar2.b = this;
            g8c g8cVar = this.m0;
            if (g8cVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = g8cVar.c;
                obj.d = g8cVar.d;
                obj.e = g8cVar.e;
                obj.f = g8cVar.f;
                obj.g = g8cVar.g;
                obj.h = g8cVar.h;
                obj.i = g8cVar.i;
                obj.j = g8cVar.j;
                obj.k = g8cVar.k;
                obj.p = this;
                obj.q = j8cVar2;
                if (!TextUtils.isEmpty(g8cVar.a)) {
                    try {
                        File e = ejd.e(g8cVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        ejd.a(e, ejd.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        tk4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(g8cVar.b)) {
                    if (!g8cVar.b.equals(g8cVar.a)) {
                        try {
                            File e3 = ejd.e(g8cVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            ejd.a(e3, ejd.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            tk4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                j8cVar2.y = obj;
            }
            this.d0 = this.c0;
            j8cVar2.a = i;
            this.c0 = i;
            this.m0 = j8cVar2.y;
            this.e0.put(i, j8cVar2);
            this.f0.add(0, j8cVar2);
            l8c.J1(this);
            return j8cVar2;
        }
        return j8cVar;
    }

    public final int j(int i) {
        j8c j8cVar = (j8c) this.e0.get(i);
        if (j8cVar != null) {
            return j8cVar.c;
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
            return xo6.M0(2131743632, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return xo6.M0(2131743629, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return xo6.M0(2131743633, null);
        }
        if ("Day".equals(this.a)) {
            return xo6.M0(2131743628, null);
        }
        if ("Night".equals(this.a)) {
            return xo6.M0(2131743621, null);
        }
        TLRPC.TL_theme tL_theme = this.J;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.W && this.c0 == l8c.n) {
            return -3155485;
        }
        return this.P;
    }

    public final int n() {
        if (this.W && this.c0 == l8c.n) {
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
            l8c.D(l8c.T0(new File(this.b), null, new String[1]), this);
        }
        if (this.n0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, j8c j8cVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                g8c g8cVar = new g8c();
                g8cVar.a = jSONObject.getString("wall");
                g8cVar.b = jSONObject.getString("owall");
                g8cVar.d = jSONObject.getInt("pColor");
                g8cVar.e = jSONObject.getInt("pGrColor");
                g8cVar.f = jSONObject.optInt("pGrColor2");
                g8cVar.g = jSONObject.optInt("pGrColor3");
                g8cVar.h = jSONObject.getInt("pGrAngle");
                g8cVar.c = jSONObject.getString("wallSlug");
                g8cVar.i = jSONObject.getBoolean("wBlur");
                g8cVar.j = jSONObject.getBoolean("wMotion");
                g8cVar.k = (float) jSONObject.getDouble("pIntensity");
                g8cVar.p = this;
                g8cVar.q = j8cVar;
                if (j8cVar != null) {
                    j8cVar.y = g8cVar;
                } else {
                    this.m0 = g8cVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    g8cVar.c = "d";
                }
            }
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.f0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.f0.size();
            for (int i = 0; i < size; i++) {
                j8c j8cVar = (j8c) this.f0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, j8cVar, xyb.i(sb, j8cVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, y50.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.K = true;
        this.X = false;
        l8c.x1(true, false);
        if (this == l8c.I && l8c.M == null) {
            if (this != l8c.J) {
                z = false;
            }
            l8c.K1(this, z, -1, null);
        }
    }

    public final void s() {
        j38.f(this.I).n(this, j38.a2);
        j38.f(this.I).n(this, j38.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.a0 = iArr.length;
        this.f0 = new ArrayList();
        this.e0 = new SparseArray();
        this.g0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            j8c j8cVar = new j8c();
            j8cVar.a = iArr8[i];
            if (l8c.k1(j8cVar)) {
                j8cVar.z = true;
            }
            j8cVar.c = iArr[i];
            j8cVar.b = this;
            j8cVar.e = iArr2[i];
            j8cVar.f = iArr3[i];
            long j = iArr4[i];
            j8cVar.j = j;
            boolean z = this.W;
            if (z && j8cVar.a == l8c.n) {
                j8cVar.j = 4294967296L;
            } else {
                j8cVar.j = j;
            }
            if (z && j8cVar.a == l8c.n) {
                j8cVar.k = 4294967296L;
            } else {
                j8cVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && j8cVar.a == l8c.n) {
                    j8cVar.l = 4294967296L;
                } else {
                    j8cVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && j8cVar.a == l8c.n) {
                    j8cVar.m = 4294967296L;
                } else {
                    j8cVar.m = iArr7[i];
                }
            }
            j8cVar.p = iArr10[i] / 100.0f;
            j8cVar.n = iArr9[i];
            j8cVar.o = strArr[i];
            if ((l8c.k1(j8cVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                j8cVar.e = -14316059;
                j8cVar.f = -12422433;
                j8cVar.g = -8304937;
                j8cVar.h = -6340950;
                if (this.a.equals("Night")) {
                    j8cVar.p = -0.57f;
                    j8cVar.j = -9666650L;
                    j8cVar.k = -13749173L;
                    j8cVar.l = -8883033L;
                    j8cVar.m = -13421992L;
                }
            }
            this.e0.put(j8cVar.a, j8cVar);
            this.f0.add(j8cVar);
        }
        this.b0 = ((j8c) this.e0.get(0)).c;
    }

    public final void u(int i) {
        this.c0 = i;
        j8c i2 = i(false);
        if (i2 != null) {
            this.m0 = i2.y;
        }
    }

    public final void v(g8c g8cVar) {
        if (this.m0 != g8cVar) {
            j8c i = i(false);
            g8c g8cVar2 = this.m0;
            if (g8cVar2 != null) {
                g8cVar2.a();
            }
            if (g8cVar != null) {
                g8cVar.q = i;
                g8cVar.p = this;
                g8cVar.c();
            }
            this.m0 = g8cVar;
            if (i != null) {
                i.y = g8cVar;
            }
        }
    }

    public k8c() {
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
