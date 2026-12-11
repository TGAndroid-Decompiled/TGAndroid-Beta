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
public final class iwb implements nu7 {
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
    public dwb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public iwb(iwb iwbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = iwbVar.a;
        this.b = iwbVar.b;
        this.c = iwbVar.c;
        this.d = iwbVar.d;
        this.e = iwbVar.e;
        this.f = iwbVar.f;
        this.h = iwbVar.h;
        this.n = iwbVar.n;
        this.r = iwbVar.r;
        this.s = iwbVar.s;
        this.w = iwbVar.w;
        this.x = iwbVar.x;
        this.y = iwbVar.y;
        this.E = iwbVar.E;
        this.F = iwbVar.F;
        this.G = iwbVar.G;
        this.H = iwbVar.H;
        this.I = iwbVar.I;
        this.J = iwbVar.J;
        this.K = iwbVar.K;
        this.L = iwbVar.L;
        this.M = iwbVar.M;
        this.N = iwbVar.N;
        this.O = iwbVar.O;
        this.P = iwbVar.P;
        this.Q = iwbVar.Q;
        this.R = iwbVar.R;
        this.S = iwbVar.S;
        this.T = iwbVar.T;
        this.U = iwbVar.U;
        this.V = iwbVar.V;
        this.W = iwbVar.W;
        this.X = iwbVar.X;
        this.Y = iwbVar.Y;
        this.Z = iwbVar.Z;
        this.a0 = iwbVar.a0;
        this.b0 = iwbVar.b0;
        this.c0 = iwbVar.c0;
        this.d0 = iwbVar.d0;
        this.g0 = iwbVar.g0;
        this.h0 = iwbVar.h0;
        this.i0 = iwbVar.i0;
        this.j0 = iwbVar.j0;
    }

    public static boolean a(hwb hwbVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = jwb.Z0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = jwb.Z0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = jwb.Z0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = jwb.Z0(i9);
            }
            i6 = am.t1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != hwbVar.c && themeSettings.outbox_accent_color == hwbVar.d && i == hwbVar.e && i2 == hwbVar.f && i3 == hwbVar.g && i4 == hwbVar.h && themeSettings.message_colors_animated == hwbVar.i && i5 == hwbVar.j && j == hwbVar.k && j4 == hwbVar.l && j3 == hwbVar.m && i6 == hwbVar.n && TextUtils.equals(str, hwbVar.o) && Math.abs(f - hwbVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != hwbVar.c) {
        }
        return z;
    }

    public static iwb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            iwb iwbVar = new iwb();
            iwbVar.a = jSONObject.getString("name");
            iwbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                iwbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                iwbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                iwbVar.H = jSONObject.getBoolean("loaded");
            }
            return iwbVar;
        } catch (Exception e) {
            lf4.g(e, true);
            return null;
        }
    }

    public static iwb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        iwb iwbVar = new iwb();
        iwbVar.a = split[0];
        iwbVar.b = split[1];
        return iwbVar;
    }

    public static void g(hwb hwbVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        hwbVar.c = themeSettings.accent_color;
        hwbVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        hwbVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        hwbVar.f = i2;
        if (hwbVar.e == i2) {
            hwbVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        hwbVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        hwbVar.h = i4;
        hwbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                hwbVar.j = 4294967296L;
            } else {
                hwbVar.j = jwb.Z0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                hwbVar.k = 4294967296L;
            } else {
                hwbVar.k = jwb.Z0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                hwbVar.l = 4294967296L;
            } else {
                hwbVar.l = jwb.Z0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                hwbVar.m = 4294967296L;
            } else {
                hwbVar.m = jwb.Z0(wallPaperSettings4.fourth_background_color);
            }
            hwbVar.n = am.t1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                hwbVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                hwbVar.p = wallPaperSettings5.intensity / 100.0f;
                hwbVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int W0;
        try {
            Bitmap g1 = am.g1(am.M(640.0f), am.M(360.0f), file.getAbsolutePath(), null, 0);
            if (g1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(g1.getWidth(), g1.getHeight(), g1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    W0 = xm7.f(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        W0 = am.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(gf0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        W0 = am.W0(i3, false);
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
            return a4d.c(g1, compressFormat, new File(str));
        } catch (Throwable th) {
            lf4.g(th, true);
            return false;
        }
    }

    public final hwb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            hwb hwbVar = (hwb) longSparseArray.get(j);
            if (hwbVar != null) {
                return hwbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            hwb hwbVar2 = new hwb();
            g(hwbVar2, themeSettings);
            hwbVar2.b = this;
            hwbVar2.a = i2;
            hwbVar2.r = tL_theme;
            hwbVar2.t = i;
            longSparseArray.put(i2, hwbVar2);
            return hwbVar2;
        }
        hwb hwbVar3 = (hwb) this.d0.get(j);
        if (hwbVar3 != null) {
            return hwbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        hwb hwbVar4 = new hwb();
        g(hwbVar4, themeSettings);
        hwbVar4.b = this;
        hwbVar4.a = i3;
        hwbVar4.r = tL_theme;
        hwbVar4.t = i;
        this.b0.put(i3, hwbVar4);
        this.c0.add(0, hwbVar4);
        jwb.J1(this);
        this.d0.put(j, hwbVar4);
        return hwbVar4;
    }

    public final hwb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = ru7.a2;
        if (i == i3 || i == ru7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.b(new nqb(this, (File) objArr[1], (byte) 1));
                } else if (str.equals(gf4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        iwb k0 = jwb.k0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new g1b(this, k0, (byte) 12));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(hwb hwbVar, boolean z) {
        String o;
        String l;
        if (hwbVar == null) {
            hwbVar = i(false);
        }
        if (hwbVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                l = gp9.l(sb, hwbVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                l = gp9.l(sb2, hwbVar.a, "_wp");
            }
            return l + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            o = ah4.o(str2, "_wp_o");
        } else {
            o = ah4.o(str2, "_wp");
        }
        return o + Utilities.b.nextInt() + ".jpg";
    }

    public final hwb i(boolean z) {
        hwb hwbVar;
        if (this.c0 == null || (hwbVar = (hwb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            hwb hwbVar2 = new hwb();
            hwbVar2.c = hwbVar.c;
            hwbVar2.d = hwbVar.d;
            hwbVar2.e = hwbVar.e;
            hwbVar2.f = hwbVar.f;
            hwbVar2.g = hwbVar.g;
            hwbVar2.h = hwbVar.h;
            hwbVar2.i = hwbVar.i;
            hwbVar2.j = hwbVar.j;
            hwbVar2.k = hwbVar.k;
            hwbVar2.l = hwbVar.l;
            hwbVar2.m = hwbVar.m;
            hwbVar2.n = hwbVar.n;
            hwbVar2.o = hwbVar.o;
            hwbVar2.p = hwbVar.p;
            hwbVar2.q = hwbVar.q;
            hwbVar2.b = this;
            dwb dwbVar = this.j0;
            if (dwbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = dwbVar.c;
                obj.d = dwbVar.d;
                obj.e = dwbVar.e;
                obj.f = dwbVar.f;
                obj.g = dwbVar.g;
                obj.h = dwbVar.h;
                obj.i = dwbVar.i;
                obj.j = dwbVar.j;
                obj.k = dwbVar.k;
                obj.p = this;
                obj.q = hwbVar2;
                if (!TextUtils.isEmpty(dwbVar.a)) {
                    try {
                        File e = a4d.e(dwbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        a4d.a(e, a4d.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        lf4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(dwbVar.b)) {
                    if (!dwbVar.b.equals(dwbVar.a)) {
                        try {
                            File e3 = a4d.e(dwbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            a4d.a(e3, a4d.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            lf4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                hwbVar2.y = obj;
            }
            this.a0 = this.Z;
            hwbVar2.a = i;
            this.Z = i;
            this.j0 = hwbVar2.y;
            this.b0.put(i, hwbVar2);
            this.c0.add(0, hwbVar2);
            jwb.J1(this);
            return hwbVar2;
        }
        return hwbVar;
    }

    public final int j(int i) {
        hwb hwbVar = (hwb) this.b0.get(i);
        if (hwbVar != null) {
            return hwbVar.c;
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
            return jh6.M0(2131743758, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return jh6.M0(2131743755, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return jh6.M0(2131743759, null);
        }
        if ("Day".equals(this.a)) {
            return jh6.M0(2131743754, null);
        }
        if ("Night".equals(this.a)) {
            return jh6.M0(2131743747, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == jwb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == jwb.n) {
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
            jwb.G(jwb.S0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, hwb hwbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                dwb dwbVar = new dwb();
                dwbVar.a = jSONObject.getString("wall");
                dwbVar.b = jSONObject.getString("owall");
                dwbVar.d = jSONObject.getInt("pColor");
                dwbVar.e = jSONObject.getInt("pGrColor");
                dwbVar.f = jSONObject.optInt("pGrColor2");
                dwbVar.g = jSONObject.optInt("pGrColor3");
                dwbVar.h = jSONObject.getInt("pGrAngle");
                dwbVar.c = jSONObject.getString("wallSlug");
                dwbVar.i = jSONObject.getBoolean("wBlur");
                dwbVar.j = jSONObject.getBoolean("wMotion");
                dwbVar.k = (float) jSONObject.getDouble("pIntensity");
                dwbVar.p = this;
                dwbVar.q = hwbVar;
                if (hwbVar != null) {
                    hwbVar.y = dwbVar;
                } else {
                    this.j0 = dwbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    dwbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                hwb hwbVar = (hwb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, hwbVar, gp9.l(sb, hwbVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, j10.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        jwb.y1(true, false);
        if (this == jwb.I && jwb.M == null) {
            if (this != jwb.J) {
                z = false;
            }
            jwb.K1(this, z, -1, null);
        }
    }

    public final void s() {
        ru7.f(this.F).n(this, ru7.a2);
        ru7.f(this.F).n(this, ru7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            hwb hwbVar = new hwb();
            hwbVar.a = iArr8[i];
            if (jwb.l1(hwbVar)) {
                hwbVar.z = true;
            }
            hwbVar.c = iArr[i];
            hwbVar.b = this;
            hwbVar.e = iArr2[i];
            hwbVar.f = iArr3[i];
            long j = iArr4[i];
            hwbVar.j = j;
            boolean z = this.T;
            if (z && hwbVar.a == jwb.n) {
                hwbVar.j = 4294967296L;
            } else {
                hwbVar.j = j;
            }
            if (z && hwbVar.a == jwb.n) {
                hwbVar.k = 4294967296L;
            } else {
                hwbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && hwbVar.a == jwb.n) {
                    hwbVar.l = 4294967296L;
                } else {
                    hwbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && hwbVar.a == jwb.n) {
                    hwbVar.m = 4294967296L;
                } else {
                    hwbVar.m = iArr7[i];
                }
            }
            hwbVar.p = iArr10[i] / 100.0f;
            hwbVar.n = iArr9[i];
            hwbVar.o = strArr[i];
            if ((jwb.l1(hwbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                hwbVar.e = -14316059;
                hwbVar.f = -12422433;
                hwbVar.g = -8304937;
                hwbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    hwbVar.p = -0.57f;
                    hwbVar.j = -9666650L;
                    hwbVar.k = -13749173L;
                    hwbVar.l = -8883033L;
                    hwbVar.m = -13421992L;
                }
            }
            this.b0.put(hwbVar.a, hwbVar);
            this.c0.add(hwbVar);
        }
        this.Y = ((hwb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        hwb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(dwb dwbVar) {
        if (this.j0 != dwbVar) {
            hwb i = i(false);
            dwb dwbVar2 = this.j0;
            if (dwbVar2 != null) {
                dwbVar2.a();
            }
            if (dwbVar != null) {
                dwbVar.q = i;
                dwbVar.p = this;
                dwbVar.c();
            }
            this.j0 = dwbVar;
            if (i != null) {
                i.y = dwbVar;
            }
        }
    }

    public iwb() {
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
