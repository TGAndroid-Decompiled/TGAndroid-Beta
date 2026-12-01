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
public final class dtb implements kr7 {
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
    public zsb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public dtb(dtb dtbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = dtbVar.a;
        this.b = dtbVar.b;
        this.c = dtbVar.c;
        this.d = dtbVar.d;
        this.e = dtbVar.e;
        this.f = dtbVar.f;
        this.h = dtbVar.h;
        this.n = dtbVar.n;
        this.r = dtbVar.r;
        this.s = dtbVar.s;
        this.w = dtbVar.w;
        this.x = dtbVar.x;
        this.y = dtbVar.y;
        this.E = dtbVar.E;
        this.F = dtbVar.F;
        this.G = dtbVar.G;
        this.H = dtbVar.H;
        this.I = dtbVar.I;
        this.J = dtbVar.J;
        this.K = dtbVar.K;
        this.L = dtbVar.L;
        this.M = dtbVar.M;
        this.N = dtbVar.N;
        this.O = dtbVar.O;
        this.P = dtbVar.P;
        this.Q = dtbVar.Q;
        this.R = dtbVar.R;
        this.S = dtbVar.S;
        this.T = dtbVar.T;
        this.U = dtbVar.U;
        this.V = dtbVar.V;
        this.W = dtbVar.W;
        this.X = dtbVar.X;
        this.Y = dtbVar.Y;
        this.Z = dtbVar.Z;
        this.a0 = dtbVar.a0;
        this.b0 = dtbVar.b0;
        this.c0 = dtbVar.c0;
        this.d0 = dtbVar.d0;
        this.g0 = dtbVar.g0;
        this.h0 = dtbVar.h0;
        this.i0 = dtbVar.i0;
        this.j0 = dtbVar.j0;
    }

    public static boolean a(ctb ctbVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = etb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = etb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = etb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = etb.Y0(i9);
            }
            i6 = gl.r1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != ctbVar.c && themeSettings.outbox_accent_color == ctbVar.d && i == ctbVar.e && i2 == ctbVar.f && i3 == ctbVar.g && i4 == ctbVar.h && themeSettings.message_colors_animated == ctbVar.i && i5 == ctbVar.j && j == ctbVar.k && j4 == ctbVar.l && j3 == ctbVar.m && i6 == ctbVar.n && TextUtils.equals(str, ctbVar.o) && Math.abs(f - ctbVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != ctbVar.c) {
        }
        return z;
    }

    public static dtb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            dtb dtbVar = new dtb();
            dtbVar.a = jSONObject.getString("name");
            dtbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                dtbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                dtbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                dtbVar.H = jSONObject.getBoolean("loaded");
            }
            return dtbVar;
        } catch (Exception e) {
            zd4.g(e, true);
            return null;
        }
    }

    public static dtb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        dtb dtbVar = new dtb();
        dtbVar.a = split[0];
        dtbVar.b = split[1];
        return dtbVar;
    }

    public static void g(ctb ctbVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        ctbVar.c = themeSettings.accent_color;
        ctbVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        ctbVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        ctbVar.f = i2;
        if (ctbVar.e == i2) {
            ctbVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        ctbVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        ctbVar.h = i4;
        ctbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                ctbVar.j = 4294967296L;
            } else {
                ctbVar.j = etb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                ctbVar.k = 4294967296L;
            } else {
                ctbVar.k = etb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                ctbVar.l = 4294967296L;
            } else {
                ctbVar.l = etb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                ctbVar.m = 4294967296L;
            } else {
                ctbVar.m = etb.Y0(wallPaperSettings4.fourth_background_color);
            }
            ctbVar.n = gl.r1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                ctbVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                ctbVar.p = wallPaperSettings5.intensity / 100.0f;
                ctbVar.q = wallPaperSettings5.motion;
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
                    V0 = tk7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        V0 = gl.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(ie0.c(this.y), new int[]{this.r, this.s});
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
            return x0d.c(e1, compressFormat, new File(str));
        } catch (Throwable th) {
            zd4.g(th, true);
            return false;
        }
    }

    public final ctb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            ctb ctbVar = (ctb) longSparseArray.get(j);
            if (ctbVar != null) {
                return ctbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            ctb ctbVar2 = new ctb();
            g(ctbVar2, themeSettings);
            ctbVar2.b = this;
            ctbVar2.a = i2;
            ctbVar2.r = tL_theme;
            ctbVar2.t = i;
            longSparseArray.put(i2, ctbVar2);
            return ctbVar2;
        }
        ctb ctbVar3 = (ctb) this.d0.get(j);
        if (ctbVar3 != null) {
            return ctbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        ctb ctbVar4 = new ctb();
        g(ctbVar4, themeSettings);
        ctbVar4.b = this;
        ctbVar4.a = i3;
        ctbVar4.r = tL_theme;
        ctbVar4.t = i;
        this.b0.put(i3, ctbVar4);
        this.c0.add(0, ctbVar4);
        etb.H1(this);
        this.d0.put(j, ctbVar4);
        return ctbVar4;
    }

    public final ctb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = or7.Y1;
        if (i == i3 || i == or7.Z1) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.c(new pdb(this, (File) objArr[1], (byte) 10));
                } else if (str.equals(ud4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        dtb k0 = etb.k0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new gxa(this, k0, (byte) 13));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(ctb ctbVar, boolean z) {
        String p;
        String k;
        if (ctbVar == null) {
            ctbVar = i(false);
        }
        if (ctbVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                k = nm9.k(sb, ctbVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                k = nm9.k(sb2, ctbVar.a, "_wp");
            }
            return k + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            p = nf4.p(str2, "_wp_o");
        } else {
            p = nf4.p(str2, "_wp");
        }
        return p + Utilities.b.nextInt() + ".jpg";
    }

    public final ctb i(boolean z) {
        ctb ctbVar;
        if (this.c0 == null || (ctbVar = (ctb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            ctb ctbVar2 = new ctb();
            ctbVar2.c = ctbVar.c;
            ctbVar2.d = ctbVar.d;
            ctbVar2.e = ctbVar.e;
            ctbVar2.f = ctbVar.f;
            ctbVar2.g = ctbVar.g;
            ctbVar2.h = ctbVar.h;
            ctbVar2.i = ctbVar.i;
            ctbVar2.j = ctbVar.j;
            ctbVar2.k = ctbVar.k;
            ctbVar2.l = ctbVar.l;
            ctbVar2.m = ctbVar.m;
            ctbVar2.n = ctbVar.n;
            ctbVar2.o = ctbVar.o;
            ctbVar2.p = ctbVar.p;
            ctbVar2.q = ctbVar.q;
            ctbVar2.b = this;
            zsb zsbVar = this.j0;
            if (zsbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = zsbVar.c;
                obj.d = zsbVar.d;
                obj.e = zsbVar.e;
                obj.f = zsbVar.f;
                obj.g = zsbVar.g;
                obj.h = zsbVar.h;
                obj.i = zsbVar.i;
                obj.j = zsbVar.j;
                obj.k = zsbVar.k;
                obj.p = this;
                obj.q = ctbVar2;
                if (!TextUtils.isEmpty(zsbVar.a)) {
                    try {
                        File e = x0d.e(zsbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        x0d.a(e, x0d.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        zd4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(zsbVar.b)) {
                    if (!zsbVar.b.equals(zsbVar.a)) {
                        try {
                            File e3 = x0d.e(zsbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            x0d.a(e3, x0d.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            zd4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                ctbVar2.y = obj;
            }
            this.a0 = this.Z;
            ctbVar2.a = i;
            this.Z = i;
            this.j0 = ctbVar2.y;
            this.b0.put(i, ctbVar2);
            this.c0.add(0, ctbVar2);
            etb.H1(this);
            return ctbVar2;
        }
        return ctbVar;
    }

    public final int j(int i) {
        ctb ctbVar = (ctb) this.b0.get(i);
        if (ctbVar != null) {
            return ctbVar.c;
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
            return ue6.M0(2131743829, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return ue6.M0(2131743826, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return ue6.M0(2131743830, null);
        }
        if ("Day".equals(this.a)) {
            return ue6.M0(2131743825, null);
        }
        if ("Night".equals(this.a)) {
            return ue6.M0(2131743818, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == etb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == etb.n) {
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
            etb.G(etb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, ctb ctbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                zsb zsbVar = new zsb();
                zsbVar.a = jSONObject.getString("wall");
                zsbVar.b = jSONObject.getString("owall");
                zsbVar.d = jSONObject.getInt("pColor");
                zsbVar.e = jSONObject.getInt("pGrColor");
                zsbVar.f = jSONObject.optInt("pGrColor2");
                zsbVar.g = jSONObject.optInt("pGrColor3");
                zsbVar.h = jSONObject.getInt("pGrAngle");
                zsbVar.c = jSONObject.getString("wallSlug");
                zsbVar.i = jSONObject.getBoolean("wBlur");
                zsbVar.j = jSONObject.getBoolean("wMotion");
                zsbVar.k = (float) jSONObject.getDouble("pIntensity");
                zsbVar.p = this;
                zsbVar.q = ctbVar;
                if (ctbVar != null) {
                    ctbVar.y = zsbVar;
                } else {
                    this.j0 = zsbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    zsbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                ctb ctbVar = (ctb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, ctbVar, nm9.k(sb, ctbVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, m00.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        etb.w1(true, false);
        if (this == etb.I && etb.M == null) {
            if (this != etb.J) {
                z = false;
            }
            etb.I1(this, z, -1, null);
        }
    }

    public final void s() {
        or7.f(this.F).n(this, or7.Y1);
        or7.f(this.F).n(this, or7.Z1);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            ctb ctbVar = new ctb();
            ctbVar.a = iArr8[i];
            if (etb.j1(ctbVar)) {
                ctbVar.z = true;
            }
            ctbVar.c = iArr[i];
            ctbVar.b = this;
            ctbVar.e = iArr2[i];
            ctbVar.f = iArr3[i];
            long j = iArr4[i];
            ctbVar.j = j;
            boolean z = this.T;
            if (z && ctbVar.a == etb.n) {
                ctbVar.j = 4294967296L;
            } else {
                ctbVar.j = j;
            }
            if (z && ctbVar.a == etb.n) {
                ctbVar.k = 4294967296L;
            } else {
                ctbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && ctbVar.a == etb.n) {
                    ctbVar.l = 4294967296L;
                } else {
                    ctbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && ctbVar.a == etb.n) {
                    ctbVar.m = 4294967296L;
                } else {
                    ctbVar.m = iArr7[i];
                }
            }
            ctbVar.p = iArr10[i] / 100.0f;
            ctbVar.n = iArr9[i];
            ctbVar.o = strArr[i];
            if ((etb.j1(ctbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                ctbVar.e = -14316059;
                ctbVar.f = -12422433;
                ctbVar.g = -8304937;
                ctbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    ctbVar.p = -0.57f;
                    ctbVar.j = -9666650L;
                    ctbVar.k = -13749173L;
                    ctbVar.l = -8883033L;
                    ctbVar.m = -13421992L;
                }
            }
            this.b0.put(ctbVar.a, ctbVar);
            this.c0.add(ctbVar);
        }
        this.Y = ((ctb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        ctb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(zsb zsbVar) {
        if (this.j0 != zsbVar) {
            ctb i = i(false);
            zsb zsbVar2 = this.j0;
            if (zsbVar2 != null) {
                zsbVar2.a();
            }
            if (zsbVar != null) {
                zsbVar.q = i;
                zsbVar.p = this;
                zsbVar.c();
            }
            this.j0 = zsbVar;
            if (i != null) {
                i.y = zsbVar;
            }
        }
    }

    public dtb() {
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
