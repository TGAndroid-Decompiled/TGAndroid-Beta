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
public final class vtb implements zr7 {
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
    public qtb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public vtb(vtb vtbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = vtbVar.a;
        this.b = vtbVar.b;
        this.c = vtbVar.c;
        this.d = vtbVar.d;
        this.e = vtbVar.e;
        this.f = vtbVar.f;
        this.h = vtbVar.h;
        this.n = vtbVar.n;
        this.r = vtbVar.r;
        this.s = vtbVar.s;
        this.w = vtbVar.w;
        this.x = vtbVar.x;
        this.y = vtbVar.y;
        this.E = vtbVar.E;
        this.F = vtbVar.F;
        this.G = vtbVar.G;
        this.H = vtbVar.H;
        this.I = vtbVar.I;
        this.J = vtbVar.J;
        this.K = vtbVar.K;
        this.L = vtbVar.L;
        this.M = vtbVar.M;
        this.N = vtbVar.N;
        this.O = vtbVar.O;
        this.P = vtbVar.P;
        this.Q = vtbVar.Q;
        this.R = vtbVar.R;
        this.S = vtbVar.S;
        this.T = vtbVar.T;
        this.U = vtbVar.U;
        this.V = vtbVar.V;
        this.W = vtbVar.W;
        this.X = vtbVar.X;
        this.Y = vtbVar.Y;
        this.Z = vtbVar.Z;
        this.a0 = vtbVar.a0;
        this.b0 = vtbVar.b0;
        this.c0 = vtbVar.c0;
        this.d0 = vtbVar.d0;
        this.g0 = vtbVar.g0;
        this.h0 = vtbVar.h0;
        this.i0 = vtbVar.i0;
        this.j0 = vtbVar.j0;
    }

    public static boolean a(utb utbVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = wtb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = wtb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = wtb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = wtb.Y0(i9);
            }
            i6 = ol.r1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != utbVar.c && themeSettings.outbox_accent_color == utbVar.d && i == utbVar.e && i2 == utbVar.f && i3 == utbVar.g && i4 == utbVar.h && themeSettings.message_colors_animated == utbVar.i && i5 == utbVar.j && j == utbVar.k && j4 == utbVar.l && j3 == utbVar.m && i6 == utbVar.n && TextUtils.equals(str, utbVar.o) && Math.abs(f - utbVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != utbVar.c) {
        }
        return z;
    }

    public static vtb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            vtb vtbVar = new vtb();
            vtbVar.a = jSONObject.getString("name");
            vtbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                vtbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                vtbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                vtbVar.H = jSONObject.getBoolean("loaded");
            }
            return vtbVar;
        } catch (Exception e) {
            ue4.g(e, true);
            return null;
        }
    }

    public static vtb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        vtb vtbVar = new vtb();
        vtbVar.a = split[0];
        vtbVar.b = split[1];
        return vtbVar;
    }

    public static void g(utb utbVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        utbVar.c = themeSettings.accent_color;
        utbVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        utbVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        utbVar.f = i2;
        if (utbVar.e == i2) {
            utbVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        utbVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        utbVar.h = i4;
        utbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                utbVar.j = 4294967296L;
            } else {
                utbVar.j = wtb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                utbVar.k = 4294967296L;
            } else {
                utbVar.k = wtb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                utbVar.l = 4294967296L;
            } else {
                utbVar.l = wtb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                utbVar.m = 4294967296L;
            } else {
                utbVar.m = wtb.Y0(wallPaperSettings4.fourth_background_color);
            }
            utbVar.n = ol.r1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                utbVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                utbVar.p = wallPaperSettings5.intensity / 100.0f;
                utbVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int V0;
        try {
            Bitmap e1 = ol.e1(ol.M(640.0f), ol.M(360.0f), file.getAbsolutePath(), null, 0);
            if (e1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(e1.getWidth(), e1.getHeight(), e1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    V0 = ml7.f(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        V0 = ol.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(ve0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        V0 = ol.V0(i3, false);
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
            return r1d.c(e1, compressFormat, new File(str));
        } catch (Throwable th) {
            ue4.g(th, true);
            return false;
        }
    }

    public final utb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            utb utbVar = (utb) longSparseArray.get(j);
            if (utbVar != null) {
                return utbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            utb utbVar2 = new utb();
            g(utbVar2, themeSettings);
            utbVar2.b = this;
            utbVar2.a = i2;
            utbVar2.r = tL_theme;
            utbVar2.t = i;
            longSparseArray.put(i2, utbVar2);
            return utbVar2;
        }
        utb utbVar3 = (utb) this.d0.get(j);
        if (utbVar3 != null) {
            return utbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        utb utbVar4 = new utb();
        g(utbVar4, themeSettings);
        utbVar4.b = this;
        utbVar4.a = i3;
        utbVar4.r = tL_theme;
        utbVar4.t = i;
        this.b0.put(i3, utbVar4);
        this.c0.add(0, utbVar4);
        wtb.H1(this);
        this.d0.put(j, utbVar4);
        return utbVar4;
    }

    public final utb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = ds7.Y1;
        if (i == i3 || i == ds7.Z1) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.c(new heb(this, (File) objArr[1], (byte) 10));
                } else if (str.equals(pe4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        vtb k0 = wtb.k0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new yxa(this, k0, (byte) 13));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(utb utbVar, boolean z) {
        String o;
        String l;
        if (utbVar == null) {
            utbVar = i(false);
        }
        if (utbVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                l = cn9.l(sb, utbVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                l = cn9.l(sb2, utbVar.a, "_wp");
            }
            return l + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            o = ig4.o(str2, "_wp_o");
        } else {
            o = ig4.o(str2, "_wp");
        }
        return o + Utilities.b.nextInt() + ".jpg";
    }

    public final utb i(boolean z) {
        utb utbVar;
        if (this.c0 == null || (utbVar = (utb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            utb utbVar2 = new utb();
            utbVar2.c = utbVar.c;
            utbVar2.d = utbVar.d;
            utbVar2.e = utbVar.e;
            utbVar2.f = utbVar.f;
            utbVar2.g = utbVar.g;
            utbVar2.h = utbVar.h;
            utbVar2.i = utbVar.i;
            utbVar2.j = utbVar.j;
            utbVar2.k = utbVar.k;
            utbVar2.l = utbVar.l;
            utbVar2.m = utbVar.m;
            utbVar2.n = utbVar.n;
            utbVar2.o = utbVar.o;
            utbVar2.p = utbVar.p;
            utbVar2.q = utbVar.q;
            utbVar2.b = this;
            qtb qtbVar = this.j0;
            if (qtbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = qtbVar.c;
                obj.d = qtbVar.d;
                obj.e = qtbVar.e;
                obj.f = qtbVar.f;
                obj.g = qtbVar.g;
                obj.h = qtbVar.h;
                obj.i = qtbVar.i;
                obj.j = qtbVar.j;
                obj.k = qtbVar.k;
                obj.p = this;
                obj.q = utbVar2;
                if (!TextUtils.isEmpty(qtbVar.a)) {
                    try {
                        File e = r1d.e(qtbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        r1d.a(e, r1d.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        ue4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(qtbVar.b)) {
                    if (!qtbVar.b.equals(qtbVar.a)) {
                        try {
                            File e3 = r1d.e(qtbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            r1d.a(e3, r1d.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            ue4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                utbVar2.y = obj;
            }
            this.a0 = this.Z;
            utbVar2.a = i;
            this.Z = i;
            this.j0 = utbVar2.y;
            this.b0.put(i, utbVar2);
            this.c0.add(0, utbVar2);
            wtb.H1(this);
            return utbVar2;
        }
        return utbVar;
    }

    public final int j(int i) {
        utb utbVar = (utb) this.b0.get(i);
        if (utbVar != null) {
            return utbVar.c;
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
            return of6.M0(2131743825, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return of6.M0(2131743822, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return of6.M0(2131743826, null);
        }
        if ("Day".equals(this.a)) {
            return of6.M0(2131743821, null);
        }
        if ("Night".equals(this.a)) {
            return of6.M0(2131743814, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == wtb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == wtb.n) {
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
            wtb.G(wtb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, utb utbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                qtb qtbVar = new qtb();
                qtbVar.a = jSONObject.getString("wall");
                qtbVar.b = jSONObject.getString("owall");
                qtbVar.d = jSONObject.getInt("pColor");
                qtbVar.e = jSONObject.getInt("pGrColor");
                qtbVar.f = jSONObject.optInt("pGrColor2");
                qtbVar.g = jSONObject.optInt("pGrColor3");
                qtbVar.h = jSONObject.getInt("pGrAngle");
                qtbVar.c = jSONObject.getString("wallSlug");
                qtbVar.i = jSONObject.getBoolean("wBlur");
                qtbVar.j = jSONObject.getBoolean("wMotion");
                qtbVar.k = (float) jSONObject.getDouble("pIntensity");
                qtbVar.p = this;
                qtbVar.q = utbVar;
                if (utbVar != null) {
                    utbVar.y = qtbVar;
                } else {
                    this.j0 = qtbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    qtbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                utb utbVar = (utb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, utbVar, cn9.l(sb, utbVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, z00.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        wtb.w1(true, false);
        if (this == wtb.I && wtb.M == null) {
            if (this != wtb.J) {
                z = false;
            }
            wtb.I1(this, z, -1, null);
        }
    }

    public final void s() {
        ds7.f(this.F).n(this, ds7.Y1);
        ds7.f(this.F).n(this, ds7.Z1);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            utb utbVar = new utb();
            utbVar.a = iArr8[i];
            if (wtb.j1(utbVar)) {
                utbVar.z = true;
            }
            utbVar.c = iArr[i];
            utbVar.b = this;
            utbVar.e = iArr2[i];
            utbVar.f = iArr3[i];
            long j = iArr4[i];
            utbVar.j = j;
            boolean z = this.T;
            if (z && utbVar.a == wtb.n) {
                utbVar.j = 4294967296L;
            } else {
                utbVar.j = j;
            }
            if (z && utbVar.a == wtb.n) {
                utbVar.k = 4294967296L;
            } else {
                utbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && utbVar.a == wtb.n) {
                    utbVar.l = 4294967296L;
                } else {
                    utbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && utbVar.a == wtb.n) {
                    utbVar.m = 4294967296L;
                } else {
                    utbVar.m = iArr7[i];
                }
            }
            utbVar.p = iArr10[i] / 100.0f;
            utbVar.n = iArr9[i];
            utbVar.o = strArr[i];
            if ((wtb.j1(utbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                utbVar.e = -14316059;
                utbVar.f = -12422433;
                utbVar.g = -8304937;
                utbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    utbVar.p = -0.57f;
                    utbVar.j = -9666650L;
                    utbVar.k = -13749173L;
                    utbVar.l = -8883033L;
                    utbVar.m = -13421992L;
                }
            }
            this.b0.put(utbVar.a, utbVar);
            this.c0.add(utbVar);
        }
        this.Y = ((utb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        utb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(qtb qtbVar) {
        if (this.j0 != qtbVar) {
            utb i = i(false);
            qtb qtbVar2 = this.j0;
            if (qtbVar2 != null) {
                qtbVar2.a();
            }
            if (qtbVar != null) {
                qtbVar.q = i;
                qtbVar.p = this;
                qtbVar.c();
            }
            this.j0 = qtbVar;
            if (i != null) {
                i.y = qtbVar;
            }
        }
    }

    public vtb() {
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
