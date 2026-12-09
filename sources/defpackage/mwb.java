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
public final class mwb implements zu7 {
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
    public hwb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public mwb(mwb mwbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = mwbVar.a;
        this.b = mwbVar.b;
        this.c = mwbVar.c;
        this.d = mwbVar.d;
        this.e = mwbVar.e;
        this.f = mwbVar.f;
        this.h = mwbVar.h;
        this.n = mwbVar.n;
        this.r = mwbVar.r;
        this.s = mwbVar.s;
        this.w = mwbVar.w;
        this.x = mwbVar.x;
        this.y = mwbVar.y;
        this.E = mwbVar.E;
        this.F = mwbVar.F;
        this.G = mwbVar.G;
        this.H = mwbVar.H;
        this.I = mwbVar.I;
        this.J = mwbVar.J;
        this.K = mwbVar.K;
        this.L = mwbVar.L;
        this.M = mwbVar.M;
        this.N = mwbVar.N;
        this.O = mwbVar.O;
        this.P = mwbVar.P;
        this.Q = mwbVar.Q;
        this.R = mwbVar.R;
        this.S = mwbVar.S;
        this.T = mwbVar.T;
        this.U = mwbVar.U;
        this.V = mwbVar.V;
        this.W = mwbVar.W;
        this.X = mwbVar.X;
        this.Y = mwbVar.Y;
        this.Z = mwbVar.Z;
        this.a0 = mwbVar.a0;
        this.b0 = mwbVar.b0;
        this.c0 = mwbVar.c0;
        this.d0 = mwbVar.d0;
        this.g0 = mwbVar.g0;
        this.h0 = mwbVar.h0;
        this.i0 = mwbVar.i0;
        this.j0 = mwbVar.j0;
    }

    public static boolean a(lwb lwbVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = nwb.Z0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = nwb.Z0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = nwb.Z0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = nwb.Z0(i9);
            }
            i6 = bm.t1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != lwbVar.c && themeSettings.outbox_accent_color == lwbVar.d && i == lwbVar.e && i2 == lwbVar.f && i3 == lwbVar.g && i4 == lwbVar.h && themeSettings.message_colors_animated == lwbVar.i && i5 == lwbVar.j && j == lwbVar.k && j4 == lwbVar.l && j3 == lwbVar.m && i6 == lwbVar.n && TextUtils.equals(str, lwbVar.o) && Math.abs(f - lwbVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != lwbVar.c) {
        }
        return z;
    }

    public static mwb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            mwb mwbVar = new mwb();
            mwbVar.a = jSONObject.getString("name");
            mwbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                mwbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                mwbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                mwbVar.H = jSONObject.getBoolean("loaded");
            }
            return mwbVar;
        } catch (Exception e) {
            mf4.g(e, true);
            return null;
        }
    }

    public static mwb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        mwb mwbVar = new mwb();
        mwbVar.a = split[0];
        mwbVar.b = split[1];
        return mwbVar;
    }

    public static void g(lwb lwbVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        lwbVar.c = themeSettings.accent_color;
        lwbVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        lwbVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        lwbVar.f = i2;
        if (lwbVar.e == i2) {
            lwbVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        lwbVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        lwbVar.h = i4;
        lwbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                lwbVar.j = 4294967296L;
            } else {
                lwbVar.j = nwb.Z0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                lwbVar.k = 4294967296L;
            } else {
                lwbVar.k = nwb.Z0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                lwbVar.l = 4294967296L;
            } else {
                lwbVar.l = nwb.Z0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                lwbVar.m = 4294967296L;
            } else {
                lwbVar.m = nwb.Z0(wallPaperSettings4.fourth_background_color);
            }
            lwbVar.n = bm.t1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                lwbVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                lwbVar.p = wallPaperSettings5.intensity / 100.0f;
                lwbVar.q = wallPaperSettings5.motion;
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
                    W0 = kn7.f(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        W0 = bm.x0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(gf0.c(this.y), new int[]{this.r, this.s});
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
            return k4d.c(g1, compressFormat, new File(str));
        } catch (Throwable th) {
            mf4.g(th, true);
            return false;
        }
    }

    public final lwb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            lwb lwbVar = (lwb) longSparseArray.get(j);
            if (lwbVar != null) {
                return lwbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            lwb lwbVar2 = new lwb();
            g(lwbVar2, themeSettings);
            lwbVar2.b = this;
            lwbVar2.a = i2;
            lwbVar2.r = tL_theme;
            lwbVar2.t = i;
            longSparseArray.put(i2, lwbVar2);
            return lwbVar2;
        }
        lwb lwbVar3 = (lwb) this.d0.get(j);
        if (lwbVar3 != null) {
            return lwbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        lwb lwbVar4 = new lwb();
        g(lwbVar4, themeSettings);
        lwbVar4.b = this;
        lwbVar4.a = i3;
        lwbVar4.r = tL_theme;
        lwbVar4.t = i;
        this.b0.put(i3, lwbVar4);
        this.c0.add(0, lwbVar4);
        nwb.J1(this);
        this.d0.put(j, lwbVar4);
        return lwbVar4;
    }

    public final lwb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = dv7.a2;
        if (i == i3 || i == dv7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.b(new rqb(this, (File) objArr[1], (byte) 1));
                } else if (str.equals(hf4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        mwb k0 = nwb.k0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(k0.F).sendRequest(getwallpaper, new u0b(this, k0, (byte) 13));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(lwb lwbVar, boolean z) {
        String o;
        String l;
        if (lwbVar == null) {
            lwbVar = i(false);
        }
        if (lwbVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                l = op9.l(sb, lwbVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                l = op9.l(sb2, lwbVar.a, "_wp");
            }
            return l + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            o = bh4.o(str2, "_wp_o");
        } else {
            o = bh4.o(str2, "_wp");
        }
        return o + Utilities.b.nextInt() + ".jpg";
    }

    public final lwb i(boolean z) {
        lwb lwbVar;
        if (this.c0 == null || (lwbVar = (lwb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            lwb lwbVar2 = new lwb();
            lwbVar2.c = lwbVar.c;
            lwbVar2.d = lwbVar.d;
            lwbVar2.e = lwbVar.e;
            lwbVar2.f = lwbVar.f;
            lwbVar2.g = lwbVar.g;
            lwbVar2.h = lwbVar.h;
            lwbVar2.i = lwbVar.i;
            lwbVar2.j = lwbVar.j;
            lwbVar2.k = lwbVar.k;
            lwbVar2.l = lwbVar.l;
            lwbVar2.m = lwbVar.m;
            lwbVar2.n = lwbVar.n;
            lwbVar2.o = lwbVar.o;
            lwbVar2.p = lwbVar.p;
            lwbVar2.q = lwbVar.q;
            lwbVar2.b = this;
            hwb hwbVar = this.j0;
            if (hwbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = hwbVar.c;
                obj.d = hwbVar.d;
                obj.e = hwbVar.e;
                obj.f = hwbVar.f;
                obj.g = hwbVar.g;
                obj.h = hwbVar.h;
                obj.i = hwbVar.i;
                obj.j = hwbVar.j;
                obj.k = hwbVar.k;
                obj.p = this;
                obj.q = lwbVar2;
                if (!TextUtils.isEmpty(hwbVar.a)) {
                    try {
                        File e = k4d.e(hwbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        k4d.a(e, k4d.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        mf4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(hwbVar.b)) {
                    if (!hwbVar.b.equals(hwbVar.a)) {
                        try {
                            File e3 = k4d.e(hwbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            k4d.a(e3, k4d.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            mf4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                lwbVar2.y = obj;
            }
            this.a0 = this.Z;
            lwbVar2.a = i;
            this.Z = i;
            this.j0 = lwbVar2.y;
            this.b0.put(i, lwbVar2);
            this.c0.add(0, lwbVar2);
            nwb.J1(this);
            return lwbVar2;
        }
        return lwbVar;
    }

    public final int j(int i) {
        lwb lwbVar = (lwb) this.b0.get(i);
        if (lwbVar != null) {
            return lwbVar.c;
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
            return kh6.M0(2131743772, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return kh6.M0(2131743769, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return kh6.M0(2131743773, null);
        }
        if ("Day".equals(this.a)) {
            return kh6.M0(2131743768, null);
        }
        if ("Night".equals(this.a)) {
            return kh6.M0(2131743761, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == nwb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == nwb.n) {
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
            nwb.G(nwb.S0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, lwb lwbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                hwb hwbVar = new hwb();
                hwbVar.a = jSONObject.getString("wall");
                hwbVar.b = jSONObject.getString("owall");
                hwbVar.d = jSONObject.getInt("pColor");
                hwbVar.e = jSONObject.getInt("pGrColor");
                hwbVar.f = jSONObject.optInt("pGrColor2");
                hwbVar.g = jSONObject.optInt("pGrColor3");
                hwbVar.h = jSONObject.getInt("pGrAngle");
                hwbVar.c = jSONObject.getString("wallSlug");
                hwbVar.i = jSONObject.getBoolean("wBlur");
                hwbVar.j = jSONObject.getBoolean("wMotion");
                hwbVar.k = (float) jSONObject.getDouble("pIntensity");
                hwbVar.p = this;
                hwbVar.q = lwbVar;
                if (lwbVar != null) {
                    lwbVar.y = hwbVar;
                } else {
                    this.j0 = hwbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    hwbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                lwb lwbVar = (lwb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, lwbVar, op9.l(sb, lwbVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, k10.k(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        nwb.y1(true, false);
        if (this == nwb.I && nwb.M == null) {
            if (this != nwb.J) {
                z = false;
            }
            nwb.K1(this, z, -1, null);
        }
    }

    public final void s() {
        dv7.f(this.F).n(this, dv7.a2);
        dv7.f(this.F).n(this, dv7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            lwb lwbVar = new lwb();
            lwbVar.a = iArr8[i];
            if (nwb.l1(lwbVar)) {
                lwbVar.z = true;
            }
            lwbVar.c = iArr[i];
            lwbVar.b = this;
            lwbVar.e = iArr2[i];
            lwbVar.f = iArr3[i];
            long j = iArr4[i];
            lwbVar.j = j;
            boolean z = this.T;
            if (z && lwbVar.a == nwb.n) {
                lwbVar.j = 4294967296L;
            } else {
                lwbVar.j = j;
            }
            if (z && lwbVar.a == nwb.n) {
                lwbVar.k = 4294967296L;
            } else {
                lwbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && lwbVar.a == nwb.n) {
                    lwbVar.l = 4294967296L;
                } else {
                    lwbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && lwbVar.a == nwb.n) {
                    lwbVar.m = 4294967296L;
                } else {
                    lwbVar.m = iArr7[i];
                }
            }
            lwbVar.p = iArr10[i] / 100.0f;
            lwbVar.n = iArr9[i];
            lwbVar.o = strArr[i];
            if ((nwb.l1(lwbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                lwbVar.e = -14316059;
                lwbVar.f = -12422433;
                lwbVar.g = -8304937;
                lwbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    lwbVar.p = -0.57f;
                    lwbVar.j = -9666650L;
                    lwbVar.k = -13749173L;
                    lwbVar.l = -8883033L;
                    lwbVar.m = -13421992L;
                }
            }
            this.b0.put(lwbVar.a, lwbVar);
            this.c0.add(lwbVar);
        }
        this.Y = ((lwb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        lwb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(hwb hwbVar) {
        if (this.j0 != hwbVar) {
            lwb i = i(false);
            hwb hwbVar2 = this.j0;
            if (hwbVar2 != null) {
                hwbVar2.a();
            }
            if (hwbVar != null) {
                hwbVar.q = i;
                hwbVar.p = this;
                hwbVar.c();
            }
            this.j0 = hwbVar;
            if (i != null) {
                i.y = hwbVar;
            }
        }
    }

    public mwb() {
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
