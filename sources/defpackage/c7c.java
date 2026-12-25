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
public final class c7c implements r28 {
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
    public y6c m0;
    public boolean n;
    public int n0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public c7c(c7c c7cVar) {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
        this.a = c7cVar.a;
        this.b = c7cVar.b;
        this.c = c7cVar.c;
        this.d = c7cVar.d;
        this.e = c7cVar.e;
        this.f = c7cVar.f;
        this.h = c7cVar.h;
        this.n = c7cVar.n;
        this.r = c7cVar.r;
        this.s = c7cVar.s;
        this.w = c7cVar.w;
        this.x = c7cVar.x;
        this.y = c7cVar.y;
        this.H = c7cVar.H;
        this.I = c7cVar.I;
        this.J = c7cVar.J;
        this.K = c7cVar.K;
        this.L = c7cVar.L;
        this.M = c7cVar.M;
        this.N = c7cVar.N;
        this.O = c7cVar.O;
        this.P = c7cVar.P;
        this.Q = c7cVar.Q;
        this.R = c7cVar.R;
        this.S = c7cVar.S;
        this.T = c7cVar.T;
        this.U = c7cVar.U;
        this.V = c7cVar.V;
        this.W = c7cVar.W;
        this.X = c7cVar.X;
        this.Y = c7cVar.Y;
        this.Z = c7cVar.Z;
        this.a0 = c7cVar.a0;
        this.b0 = c7cVar.b0;
        this.c0 = c7cVar.c0;
        this.d0 = c7cVar.d0;
        this.e0 = c7cVar.e0;
        this.f0 = c7cVar.f0;
        this.g0 = c7cVar.g0;
        this.j0 = c7cVar.j0;
        this.k0 = c7cVar.k0;
        this.l0 = c7cVar.l0;
        this.m0 = c7cVar.m0;
    }

    public static boolean a(b7c b7cVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = d7c.a1(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = d7c.a1(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = d7c.a1(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = d7c.a1(i9);
            }
            i6 = cn.u1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != b7cVar.c && themeSettings.outbox_accent_color == b7cVar.d && i == b7cVar.e && i2 == b7cVar.f && i3 == b7cVar.g && i4 == b7cVar.h && themeSettings.message_colors_animated == b7cVar.i && i5 == b7cVar.j && j == b7cVar.k && j4 == b7cVar.l && j3 == b7cVar.m && i6 == b7cVar.n && TextUtils.equals(str, b7cVar.o) && Math.abs(f - b7cVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != b7cVar.c) {
        }
        return z;
    }

    public static c7c e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            c7c c7cVar = new c7c();
            c7cVar.a = jSONObject.getString("name");
            c7cVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                c7cVar.I = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                c7cVar.J = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                c7cVar.K = jSONObject.getBoolean("loaded");
            }
            return c7cVar;
        } catch (Exception e) {
            rk4.g(e, true);
            return null;
        }
    }

    public static c7c f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        c7c c7cVar = new c7c();
        c7cVar.a = split[0];
        c7cVar.b = split[1];
        return c7cVar;
    }

    public static void g(b7c b7cVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        b7cVar.c = themeSettings.accent_color;
        b7cVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        b7cVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        b7cVar.f = i2;
        if (b7cVar.e == i2) {
            b7cVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        b7cVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        b7cVar.h = i4;
        b7cVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                b7cVar.j = 4294967296L;
            } else {
                b7cVar.j = d7c.a1(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                b7cVar.k = 4294967296L;
            } else {
                b7cVar.k = d7c.a1(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                b7cVar.l = 4294967296L;
            } else {
                b7cVar.l = d7c.a1(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                b7cVar.m = 4294967296L;
            } else {
                b7cVar.m = d7c.a1(wallPaperSettings4.fourth_background_color);
            }
            b7cVar.n = cn.u1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                b7cVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                b7cVar.p = wallPaperSettings5.intensity / 100.0f;
                b7cVar.q = wallPaperSettings5.motion;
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
                    X0 = pu7.g(this.r, this.s, i, this.x);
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
            return uhd.c(h1, compressFormat, new File(str));
        } catch (Throwable th) {
            rk4.g(th, true);
            return false;
        }
    }

    public final b7c c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.h0;
            b7c b7cVar = (b7c) longSparseArray.get(j);
            if (b7cVar != null) {
                return b7cVar;
            }
            int i2 = this.i0 + 1;
            this.i0 = i2;
            b7c b7cVar2 = new b7c();
            g(b7cVar2, themeSettings);
            b7cVar2.b = this;
            b7cVar2.a = i2;
            b7cVar2.r = tL_theme;
            b7cVar2.t = i;
            longSparseArray.put(i2, b7cVar2);
            return b7cVar2;
        }
        b7c b7cVar3 = (b7c) this.g0.get(j);
        if (b7cVar3 != null) {
            return b7cVar3;
        }
        int i3 = this.j0 + 1;
        this.j0 = i3;
        b7c b7cVar4 = new b7c();
        g(b7cVar4, themeSettings);
        b7cVar4.b = this;
        b7cVar4.a = i3;
        b7cVar4.r = tL_theme;
        b7cVar4.t = i;
        this.e0.put(i3, b7cVar4);
        this.f0.add(0, b7cVar4);
        d7c.J1(this);
        this.g0.put(j, b7cVar4);
        return b7cVar4;
    }

    public final b7c d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = v28.a2;
        if (i == i3 || i == v28.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.J;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.k0)) {
                    this.k0 = null;
                    Utilities.e.b(new epb(this, (File) objArr[1], (byte) 23));
                } else if (str.equals(mk4.t(null, this.J.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.J;
                        c7c j0 = d7c.j0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(j0.I).sendRequest(tLMethod_account_getWallPaper, new g3b(this, j0, (byte) 16));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(b7c b7cVar, boolean z) {
        String q;
        String j;
        if (b7cVar == null) {
            b7cVar = i(false);
        }
        if (b7cVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                j = bxb.j(sb, b7cVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                j = bxb.j(sb2, b7cVar.a, "_wp");
            }
            return j + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            q = pl4.q(str2, "_wp_o");
        } else {
            q = pl4.q(str2, "_wp");
        }
        return q + Utilities.b.nextInt() + ".jpg";
    }

    public final b7c i(boolean z) {
        b7c b7cVar;
        if (this.f0 == null || (b7cVar = (b7c) this.e0.get(this.c0)) == null) {
            return null;
        }
        if (z) {
            int i = this.j0 + 1;
            this.j0 = i;
            b7c b7cVar2 = new b7c();
            b7cVar2.c = b7cVar.c;
            b7cVar2.d = b7cVar.d;
            b7cVar2.e = b7cVar.e;
            b7cVar2.f = b7cVar.f;
            b7cVar2.g = b7cVar.g;
            b7cVar2.h = b7cVar.h;
            b7cVar2.i = b7cVar.i;
            b7cVar2.j = b7cVar.j;
            b7cVar2.k = b7cVar.k;
            b7cVar2.l = b7cVar.l;
            b7cVar2.m = b7cVar.m;
            b7cVar2.n = b7cVar.n;
            b7cVar2.o = b7cVar.o;
            b7cVar2.p = b7cVar.p;
            b7cVar2.q = b7cVar.q;
            b7cVar2.b = this;
            y6c y6cVar = this.m0;
            if (y6cVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = y6cVar.c;
                obj.d = y6cVar.d;
                obj.e = y6cVar.e;
                obj.f = y6cVar.f;
                obj.g = y6cVar.g;
                obj.h = y6cVar.h;
                obj.i = y6cVar.i;
                obj.j = y6cVar.j;
                obj.k = y6cVar.k;
                obj.p = this;
                obj.q = b7cVar2;
                if (!TextUtils.isEmpty(y6cVar.a)) {
                    try {
                        File e = uhd.e(y6cVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        uhd.a(e, uhd.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        rk4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(y6cVar.b)) {
                    if (!y6cVar.b.equals(y6cVar.a)) {
                        try {
                            File e3 = uhd.e(y6cVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            uhd.a(e3, uhd.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            rk4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                b7cVar2.y = obj;
            }
            this.d0 = this.c0;
            b7cVar2.a = i;
            this.c0 = i;
            this.m0 = b7cVar2.y;
            this.e0.put(i, b7cVar2);
            this.f0.add(0, b7cVar2);
            d7c.J1(this);
            return b7cVar2;
        }
        return b7cVar;
    }

    public final int j(int i) {
        b7c b7cVar = (b7c) this.e0.get(i);
        if (b7cVar != null) {
            return b7cVar.c;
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
            return uo6.M0(2131743635, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return uo6.M0(2131743632, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return uo6.M0(2131743636, null);
        }
        if ("Day".equals(this.a)) {
            return uo6.M0(2131743631, null);
        }
        if ("Night".equals(this.a)) {
            return uo6.M0(2131743624, null);
        }
        TLRPC.TL_theme tL_theme = this.J;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.W && this.c0 == d7c.n) {
            return -3155485;
        }
        return this.P;
    }

    public final int n() {
        if (this.W && this.c0 == d7c.n) {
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
            d7c.D(d7c.T0(new File(this.b), null, new String[1]), this);
        }
        if (this.n0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, b7c b7cVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                y6c y6cVar = new y6c();
                y6cVar.a = jSONObject.getString("wall");
                y6cVar.b = jSONObject.getString("owall");
                y6cVar.d = jSONObject.getInt("pColor");
                y6cVar.e = jSONObject.getInt("pGrColor");
                y6cVar.f = jSONObject.optInt("pGrColor2");
                y6cVar.g = jSONObject.optInt("pGrColor3");
                y6cVar.h = jSONObject.getInt("pGrAngle");
                y6cVar.c = jSONObject.getString("wallSlug");
                y6cVar.i = jSONObject.getBoolean("wBlur");
                y6cVar.j = jSONObject.getBoolean("wMotion");
                y6cVar.k = (float) jSONObject.getDouble("pIntensity");
                y6cVar.p = this;
                y6cVar.q = b7cVar;
                if (b7cVar != null) {
                    b7cVar.y = y6cVar;
                } else {
                    this.m0 = y6cVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    y6cVar.c = "d";
                }
            }
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.f0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.f0.size();
            for (int i = 0; i < size; i++) {
                b7c b7cVar = (b7c) this.f0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, b7cVar, bxb.j(sb, b7cVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, y50.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.K = true;
        this.X = false;
        d7c.x1(true, false);
        if (this == d7c.I && d7c.M == null) {
            if (this != d7c.J) {
                z = false;
            }
            d7c.K1(this, z, -1, null);
        }
    }

    public final void s() {
        v28.f(this.I).n(this, v28.a2);
        v28.f(this.I).n(this, v28.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.a0 = iArr.length;
        this.f0 = new ArrayList();
        this.e0 = new SparseArray();
        this.g0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            b7c b7cVar = new b7c();
            b7cVar.a = iArr8[i];
            if (d7c.k1(b7cVar)) {
                b7cVar.z = true;
            }
            b7cVar.c = iArr[i];
            b7cVar.b = this;
            b7cVar.e = iArr2[i];
            b7cVar.f = iArr3[i];
            long j = iArr4[i];
            b7cVar.j = j;
            boolean z = this.W;
            if (z && b7cVar.a == d7c.n) {
                b7cVar.j = 4294967296L;
            } else {
                b7cVar.j = j;
            }
            if (z && b7cVar.a == d7c.n) {
                b7cVar.k = 4294967296L;
            } else {
                b7cVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && b7cVar.a == d7c.n) {
                    b7cVar.l = 4294967296L;
                } else {
                    b7cVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && b7cVar.a == d7c.n) {
                    b7cVar.m = 4294967296L;
                } else {
                    b7cVar.m = iArr7[i];
                }
            }
            b7cVar.p = iArr10[i] / 100.0f;
            b7cVar.n = iArr9[i];
            b7cVar.o = strArr[i];
            if ((d7c.k1(b7cVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                b7cVar.e = -14316059;
                b7cVar.f = -12422433;
                b7cVar.g = -8304937;
                b7cVar.h = -6340950;
                if (this.a.equals("Night")) {
                    b7cVar.p = -0.57f;
                    b7cVar.j = -9666650L;
                    b7cVar.k = -13749173L;
                    b7cVar.l = -8883033L;
                    b7cVar.m = -13421992L;
                }
            }
            this.e0.put(b7cVar.a, b7cVar);
            this.f0.add(b7cVar);
        }
        this.b0 = ((b7c) this.e0.get(0)).c;
    }

    public final void u(int i) {
        this.c0 = i;
        b7c i2 = i(false);
        if (i2 != null) {
            this.m0 = i2.y;
        }
    }

    public final void v(y6c y6cVar) {
        if (this.m0 != y6cVar) {
            b7c i = i(false);
            y6c y6cVar2 = this.m0;
            if (y6cVar2 != null) {
                y6cVar2.a();
            }
            if (y6cVar != null) {
                y6cVar.q = i;
                y6cVar.p = this;
                y6cVar.c();
            }
            this.m0 = y6cVar;
            if (i != null) {
                i.y = y6cVar;
            }
        }
    }

    public c7c() {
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
