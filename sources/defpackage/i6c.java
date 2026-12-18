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
public final class i6c implements r18 {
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
    public e6c m0;
    public boolean n;
    public int n0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public i6c(i6c i6cVar) {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
        this.a = i6cVar.a;
        this.b = i6cVar.b;
        this.c = i6cVar.c;
        this.d = i6cVar.d;
        this.e = i6cVar.e;
        this.f = i6cVar.f;
        this.h = i6cVar.h;
        this.n = i6cVar.n;
        this.r = i6cVar.r;
        this.s = i6cVar.s;
        this.w = i6cVar.w;
        this.x = i6cVar.x;
        this.y = i6cVar.y;
        this.H = i6cVar.H;
        this.I = i6cVar.I;
        this.J = i6cVar.J;
        this.K = i6cVar.K;
        this.L = i6cVar.L;
        this.M = i6cVar.M;
        this.N = i6cVar.N;
        this.O = i6cVar.O;
        this.P = i6cVar.P;
        this.Q = i6cVar.Q;
        this.R = i6cVar.R;
        this.S = i6cVar.S;
        this.T = i6cVar.T;
        this.U = i6cVar.U;
        this.V = i6cVar.V;
        this.W = i6cVar.W;
        this.X = i6cVar.X;
        this.Y = i6cVar.Y;
        this.Z = i6cVar.Z;
        this.a0 = i6cVar.a0;
        this.b0 = i6cVar.b0;
        this.c0 = i6cVar.c0;
        this.d0 = i6cVar.d0;
        this.e0 = i6cVar.e0;
        this.f0 = i6cVar.f0;
        this.g0 = i6cVar.g0;
        this.j0 = i6cVar.j0;
        this.k0 = i6cVar.k0;
        this.l0 = i6cVar.l0;
        this.m0 = i6cVar.m0;
    }

    public static boolean a(h6c h6cVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = j6c.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = j6c.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = j6c.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = j6c.Y0(i9);
            }
            i6 = cm.t1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != h6cVar.c && themeSettings.outbox_accent_color == h6cVar.d && i == h6cVar.e && i2 == h6cVar.f && i3 == h6cVar.g && i4 == h6cVar.h && themeSettings.message_colors_animated == h6cVar.i && i5 == h6cVar.j && j == h6cVar.k && j4 == h6cVar.l && j3 == h6cVar.m && i6 == h6cVar.n && TextUtils.equals(str, h6cVar.o) && Math.abs(f - h6cVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != h6cVar.c) {
        }
        return z;
    }

    public static i6c e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            i6c i6cVar = new i6c();
            i6cVar.a = jSONObject.getString("name");
            i6cVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                i6cVar.I = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                i6cVar.J = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                i6cVar.K = jSONObject.getBoolean("loaded");
            }
            return i6cVar;
        } catch (Exception e) {
            pj4.g(e, true);
            return null;
        }
    }

    public static i6c f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        i6c i6cVar = new i6c();
        i6cVar.a = split[0];
        i6cVar.b = split[1];
        return i6cVar;
    }

    public static void g(h6c h6cVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        h6cVar.c = themeSettings.accent_color;
        h6cVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        h6cVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        h6cVar.f = i2;
        if (h6cVar.e == i2) {
            h6cVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        h6cVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        h6cVar.h = i4;
        h6cVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                h6cVar.j = 4294967296L;
            } else {
                h6cVar.j = j6c.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                h6cVar.k = 4294967296L;
            } else {
                h6cVar.k = j6c.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                h6cVar.l = 4294967296L;
            } else {
                h6cVar.l = j6c.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                h6cVar.m = 4294967296L;
            } else {
                h6cVar.m = j6c.Y0(wallPaperSettings4.fourth_background_color);
            }
            h6cVar.n = cm.t1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                h6cVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                h6cVar.p = wallPaperSettings5.intensity / 100.0f;
                h6cVar.q = wallPaperSettings5.motion;
            }
        }
    }

    public final boolean b(File file, String str) {
        Bitmap.CompressFormat compressFormat;
        int W0;
        try {
            Bitmap g1 = cm.g1(cm.M(640.0f), cm.M(360.0f), file.getAbsolutePath(), null, 0);
            if (g1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(g1.getWidth(), g1.getHeight(), g1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    W0 = rt7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        W0 = cm.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(sf0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        W0 = cm.W0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(W0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.H / 100.0f) * 255.0f));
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
            return pgd.c(g1, compressFormat, new File(str));
        } catch (Throwable th) {
            pj4.g(th, true);
            return false;
        }
    }

    public final h6c c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.h0;
            h6c h6cVar = (h6c) longSparseArray.get(j);
            if (h6cVar != null) {
                return h6cVar;
            }
            int i2 = this.i0 + 1;
            this.i0 = i2;
            h6c h6cVar2 = new h6c();
            g(h6cVar2, themeSettings);
            h6cVar2.b = this;
            h6cVar2.a = i2;
            h6cVar2.r = tL_theme;
            h6cVar2.t = i;
            longSparseArray.put(i2, h6cVar2);
            return h6cVar2;
        }
        h6c h6cVar3 = (h6c) this.g0.get(j);
        if (h6cVar3 != null) {
            return h6cVar3;
        }
        int i3 = this.j0 + 1;
        this.j0 = i3;
        h6c h6cVar4 = new h6c();
        g(h6cVar4, themeSettings);
        h6cVar4.b = this;
        h6cVar4.a = i3;
        h6cVar4.r = tL_theme;
        h6cVar4.t = i;
        this.e0.put(i3, h6cVar4);
        this.f0.add(0, h6cVar4);
        j6c.I1(this);
        this.g0.put(j, h6cVar4);
        return h6cVar4;
    }

    public final h6c d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = v18.a2;
        if (i == i3 || i == v18.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.J;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.k0)) {
                    this.k0 = null;
                    Utilities.e.b(new hob(this, (File) objArr[1], (byte) 17));
                } else if (str.equals(kj4.s(null, this.J.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.J;
                        i6c i0 = j6c.i0(file, tL_theme2.title, tL_theme2);
                        if (i0 != null && i0.c != null && !new File(i0.c).exists()) {
                            this.r = i0.r;
                            this.s = i0.s;
                            this.w = i0.w;
                            this.x = i0.x;
                            this.y = i0.y;
                            this.h = i0.h;
                            this.H = i0.H;
                            this.l0 = i0.c;
                            TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                            tL_inputWallPaperSlug.slug = i0.e;
                            getwallpaper.wallpaper = tL_inputWallPaperSlug;
                            ConnectionsManager.getInstance(i0.I).sendRequest(getwallpaper, new x9b(this, i0, (byte) 13));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(h6c h6cVar, boolean z) {
        String q;
        String h;
        if (h6cVar == null) {
            h6cVar = i(false);
        }
        if (h6cVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                h = cyb.h(sb, h6cVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                h = cyb.h(sb2, h6cVar.a, "_wp");
            }
            return h + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            q = nk4.q(str2, "_wp_o");
        } else {
            q = nk4.q(str2, "_wp");
        }
        return q + Utilities.b.nextInt() + ".jpg";
    }

    public final h6c i(boolean z) {
        h6c h6cVar;
        if (this.f0 == null || (h6cVar = (h6c) this.e0.get(this.c0)) == null) {
            return null;
        }
        if (z) {
            int i = this.j0 + 1;
            this.j0 = i;
            h6c h6cVar2 = new h6c();
            h6cVar2.c = h6cVar.c;
            h6cVar2.d = h6cVar.d;
            h6cVar2.e = h6cVar.e;
            h6cVar2.f = h6cVar.f;
            h6cVar2.g = h6cVar.g;
            h6cVar2.h = h6cVar.h;
            h6cVar2.i = h6cVar.i;
            h6cVar2.j = h6cVar.j;
            h6cVar2.k = h6cVar.k;
            h6cVar2.l = h6cVar.l;
            h6cVar2.m = h6cVar.m;
            h6cVar2.n = h6cVar.n;
            h6cVar2.o = h6cVar.o;
            h6cVar2.p = h6cVar.p;
            h6cVar2.q = h6cVar.q;
            h6cVar2.b = this;
            e6c e6cVar = this.m0;
            if (e6cVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = e6cVar.c;
                obj.d = e6cVar.d;
                obj.e = e6cVar.e;
                obj.f = e6cVar.f;
                obj.g = e6cVar.g;
                obj.h = e6cVar.h;
                obj.i = e6cVar.i;
                obj.j = e6cVar.j;
                obj.k = e6cVar.k;
                obj.p = this;
                obj.q = h6cVar2;
                if (!TextUtils.isEmpty(e6cVar.a)) {
                    try {
                        File e = pgd.e(e6cVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        pgd.a(e, pgd.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        pj4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(e6cVar.b)) {
                    if (!e6cVar.b.equals(e6cVar.a)) {
                        try {
                            File e3 = pgd.e(e6cVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            pgd.a(e3, pgd.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            pj4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                h6cVar2.y = obj;
            }
            this.d0 = this.c0;
            h6cVar2.a = i;
            this.c0 = i;
            this.m0 = h6cVar2.y;
            this.e0.put(i, h6cVar2);
            this.f0.add(0, h6cVar2);
            j6c.I1(this);
            return h6cVar2;
        }
        return h6cVar;
    }

    public final int j(int i) {
        h6c h6cVar = (h6c) this.e0.get(i);
        if (h6cVar != null) {
            return h6cVar.c;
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
            return on6.M0(2131743706, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return on6.M0(2131743703, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return on6.M0(2131743707, null);
        }
        if ("Day".equals(this.a)) {
            return on6.M0(2131743702, null);
        }
        if ("Night".equals(this.a)) {
            return on6.M0(2131743695, null);
        }
        TLRPC.TL_theme tL_theme = this.J;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.W && this.c0 == j6c.n) {
            return -3155485;
        }
        return this.P;
    }

    public final int n() {
        if (this.W && this.c0 == j6c.n) {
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
            j6c.D(j6c.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.n0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, h6c h6cVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                e6c e6cVar = new e6c();
                e6cVar.a = jSONObject.getString("wall");
                e6cVar.b = jSONObject.getString("owall");
                e6cVar.d = jSONObject.getInt("pColor");
                e6cVar.e = jSONObject.getInt("pGrColor");
                e6cVar.f = jSONObject.optInt("pGrColor2");
                e6cVar.g = jSONObject.optInt("pGrColor3");
                e6cVar.h = jSONObject.getInt("pGrAngle");
                e6cVar.c = jSONObject.getString("wallSlug");
                e6cVar.i = jSONObject.getBoolean("wBlur");
                e6cVar.j = jSONObject.getBoolean("wMotion");
                e6cVar.k = (float) jSONObject.getDouble("pIntensity");
                e6cVar.p = this;
                e6cVar.q = h6cVar;
                if (h6cVar != null) {
                    h6cVar.y = e6cVar;
                } else {
                    this.m0 = e6cVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    e6cVar.c = "d";
                }
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.f0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.f0.size();
            for (int i = 0; i < size; i++) {
                h6c h6cVar = (h6c) this.f0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, h6cVar, cyb.h(sb, h6cVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, y40.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.K = true;
        this.X = false;
        j6c.w1(true, false);
        if (this == j6c.I && j6c.M == null) {
            if (this != j6c.J) {
                z = false;
            }
            j6c.J1(this, z, -1, null);
        }
    }

    public final void s() {
        v18.f(this.I).n(this, v18.a2);
        v18.f(this.I).n(this, v18.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.a0 = iArr.length;
        this.f0 = new ArrayList();
        this.e0 = new SparseArray();
        this.g0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            h6c h6cVar = new h6c();
            h6cVar.a = iArr8[i];
            if (j6c.j1(h6cVar)) {
                h6cVar.z = true;
            }
            h6cVar.c = iArr[i];
            h6cVar.b = this;
            h6cVar.e = iArr2[i];
            h6cVar.f = iArr3[i];
            long j = iArr4[i];
            h6cVar.j = j;
            boolean z = this.W;
            if (z && h6cVar.a == j6c.n) {
                h6cVar.j = 4294967296L;
            } else {
                h6cVar.j = j;
            }
            if (z && h6cVar.a == j6c.n) {
                h6cVar.k = 4294967296L;
            } else {
                h6cVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && h6cVar.a == j6c.n) {
                    h6cVar.l = 4294967296L;
                } else {
                    h6cVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && h6cVar.a == j6c.n) {
                    h6cVar.m = 4294967296L;
                } else {
                    h6cVar.m = iArr7[i];
                }
            }
            h6cVar.p = iArr10[i] / 100.0f;
            h6cVar.n = iArr9[i];
            h6cVar.o = strArr[i];
            if ((j6c.j1(h6cVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                h6cVar.e = -14316059;
                h6cVar.f = -12422433;
                h6cVar.g = -8304937;
                h6cVar.h = -6340950;
                if (this.a.equals("Night")) {
                    h6cVar.p = -0.57f;
                    h6cVar.j = -9666650L;
                    h6cVar.k = -13749173L;
                    h6cVar.l = -8883033L;
                    h6cVar.m = -13421992L;
                }
            }
            this.e0.put(h6cVar.a, h6cVar);
            this.f0.add(h6cVar);
        }
        this.b0 = ((h6c) this.e0.get(0)).c;
    }

    public final void u(int i) {
        this.c0 = i;
        h6c i2 = i(false);
        if (i2 != null) {
            this.m0 = i2.y;
        }
    }

    public final void v(e6c e6cVar) {
        if (this.m0 != e6cVar) {
            h6c i = i(false);
            e6c e6cVar2 = this.m0;
            if (e6cVar2 != null) {
                e6cVar2.a();
            }
            if (e6cVar != null) {
                e6cVar.q = i;
                e6cVar.p = this;
                e6cVar.c();
            }
            this.m0 = e6cVar;
            if (i != null) {
                i.y = e6cVar;
            }
        }
    }

    public i6c() {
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
