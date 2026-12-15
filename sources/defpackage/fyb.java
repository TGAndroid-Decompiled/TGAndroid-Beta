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
public final class fyb implements qv7 {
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
    public byb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public fyb(fyb fybVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = fybVar.a;
        this.b = fybVar.b;
        this.c = fybVar.c;
        this.d = fybVar.d;
        this.e = fybVar.e;
        this.f = fybVar.f;
        this.h = fybVar.h;
        this.n = fybVar.n;
        this.r = fybVar.r;
        this.s = fybVar.s;
        this.w = fybVar.w;
        this.x = fybVar.x;
        this.y = fybVar.y;
        this.E = fybVar.E;
        this.F = fybVar.F;
        this.G = fybVar.G;
        this.H = fybVar.H;
        this.I = fybVar.I;
        this.J = fybVar.J;
        this.K = fybVar.K;
        this.L = fybVar.L;
        this.M = fybVar.M;
        this.N = fybVar.N;
        this.O = fybVar.O;
        this.P = fybVar.P;
        this.Q = fybVar.Q;
        this.R = fybVar.R;
        this.S = fybVar.S;
        this.T = fybVar.T;
        this.U = fybVar.U;
        this.V = fybVar.V;
        this.W = fybVar.W;
        this.X = fybVar.X;
        this.Y = fybVar.Y;
        this.Z = fybVar.Z;
        this.a0 = fybVar.a0;
        this.b0 = fybVar.b0;
        this.c0 = fybVar.c0;
        this.d0 = fybVar.d0;
        this.g0 = fybVar.g0;
        this.h0 = fybVar.h0;
        this.i0 = fybVar.i0;
        this.j0 = fybVar.j0;
    }

    public static boolean a(eyb eybVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = gyb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = gyb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = gyb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = gyb.Y0(i9);
            }
            i6 = bm.t1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != eybVar.c && themeSettings.outbox_accent_color == eybVar.d && i == eybVar.e && i2 == eybVar.f && i3 == eybVar.g && i4 == eybVar.h && themeSettings.message_colors_animated == eybVar.i && i5 == eybVar.j && j == eybVar.k && j4 == eybVar.l && j3 == eybVar.m && i6 == eybVar.n && TextUtils.equals(str, eybVar.o) && Math.abs(f - eybVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != eybVar.c) {
        }
        return z;
    }

    public static fyb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            fyb fybVar = new fyb();
            fybVar.a = jSONObject.getString("name");
            fybVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                fybVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                fybVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                fybVar.H = jSONObject.getBoolean("loaded");
            }
            return fybVar;
        } catch (Exception e) {
            cg4.g(e, true);
            return null;
        }
    }

    public static fyb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        fyb fybVar = new fyb();
        fybVar.a = split[0];
        fybVar.b = split[1];
        return fybVar;
    }

    public static void g(eyb eybVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        eybVar.c = themeSettings.accent_color;
        eybVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        eybVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        eybVar.f = i2;
        if (eybVar.e == i2) {
            eybVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        eybVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        eybVar.h = i4;
        eybVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                eybVar.j = 4294967296L;
            } else {
                eybVar.j = gyb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                eybVar.k = 4294967296L;
            } else {
                eybVar.k = gyb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                eybVar.l = 4294967296L;
            } else {
                eybVar.l = gyb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                eybVar.m = 4294967296L;
            } else {
                eybVar.m = gyb.Y0(wallPaperSettings4.fourth_background_color);
            }
            eybVar.n = bm.t1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                eybVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                eybVar.p = wallPaperSettings5.intensity / 100.0f;
                eybVar.q = wallPaperSettings5.motion;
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
                    W0 = ao7.g(this.r, this.s, i, this.x);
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
            return h6d.c(g1, compressFormat, new File(str));
        } catch (Throwable th) {
            cg4.g(th, true);
            return false;
        }
    }

    public final eyb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            eyb eybVar = (eyb) longSparseArray.get(j);
            if (eybVar != null) {
                return eybVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            eyb eybVar2 = new eyb();
            g(eybVar2, themeSettings);
            eybVar2.b = this;
            eybVar2.a = i2;
            eybVar2.r = tL_theme;
            eybVar2.t = i;
            longSparseArray.put(i2, eybVar2);
            return eybVar2;
        }
        eyb eybVar3 = (eyb) this.d0.get(j);
        if (eybVar3 != null) {
            return eybVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        eyb eybVar4 = new eyb();
        g(eybVar4, themeSettings);
        eybVar4.b = this;
        eybVar4.a = i3;
        eybVar4.r = tL_theme;
        eybVar4.t = i;
        this.b0.put(i3, eybVar4);
        this.c0.add(0, eybVar4);
        gyb.I1(this);
        this.d0.put(j, eybVar4);
        return eybVar4;
    }

    public final eyb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = uv7.a2;
        if (i == i3 || i == uv7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.b(new cpb(this, (File) objArr[1], (byte) 2));
                } else if (str.equals(xf4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        fyb i0 = gyb.i0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(i0.F).sendRequest(getwallpaper, new w2b(this, i0, (byte) 12));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(eyb eybVar, boolean z) {
        String o;
        String k;
        if (eybVar == null) {
            eybVar = i(false);
        }
        if (eybVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                k = ss9.k(sb, eybVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                k = ss9.k(sb2, eybVar.a, "_wp");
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

    public final eyb i(boolean z) {
        eyb eybVar;
        if (this.c0 == null || (eybVar = (eyb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            eyb eybVar2 = new eyb();
            eybVar2.c = eybVar.c;
            eybVar2.d = eybVar.d;
            eybVar2.e = eybVar.e;
            eybVar2.f = eybVar.f;
            eybVar2.g = eybVar.g;
            eybVar2.h = eybVar.h;
            eybVar2.i = eybVar.i;
            eybVar2.j = eybVar.j;
            eybVar2.k = eybVar.k;
            eybVar2.l = eybVar.l;
            eybVar2.m = eybVar.m;
            eybVar2.n = eybVar.n;
            eybVar2.o = eybVar.o;
            eybVar2.p = eybVar.p;
            eybVar2.q = eybVar.q;
            eybVar2.b = this;
            byb bybVar = this.j0;
            if (bybVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = bybVar.c;
                obj.d = bybVar.d;
                obj.e = bybVar.e;
                obj.f = bybVar.f;
                obj.g = bybVar.g;
                obj.h = bybVar.h;
                obj.i = bybVar.i;
                obj.j = bybVar.j;
                obj.k = bybVar.k;
                obj.p = this;
                obj.q = eybVar2;
                if (!TextUtils.isEmpty(bybVar.a)) {
                    try {
                        File e = h6d.e(bybVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        h6d.a(e, h6d.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        cg4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(bybVar.b)) {
                    if (!bybVar.b.equals(bybVar.a)) {
                        try {
                            File e3 = h6d.e(bybVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            h6d.a(e3, h6d.e(h2));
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
                eybVar2.y = obj;
            }
            this.a0 = this.Z;
            eybVar2.a = i;
            this.Z = i;
            this.j0 = eybVar2.y;
            this.b0.put(i, eybVar2);
            this.c0.add(0, eybVar2);
            gyb.I1(this);
            return eybVar2;
        }
        return eybVar;
    }

    public final int j(int i) {
        eyb eybVar = (eyb) this.b0.get(i);
        if (eybVar != null) {
            return eybVar.c;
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
            return ki6.M0(2131743742, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return ki6.M0(2131743739, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return ki6.M0(2131743743, null);
        }
        if ("Day".equals(this.a)) {
            return ki6.M0(2131743738, null);
        }
        if ("Night".equals(this.a)) {
            return ki6.M0(2131743731, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == gyb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == gyb.n) {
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
            gyb.D(gyb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, eyb eybVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                byb bybVar = new byb();
                bybVar.a = jSONObject.getString("wall");
                bybVar.b = jSONObject.getString("owall");
                bybVar.d = jSONObject.getInt("pColor");
                bybVar.e = jSONObject.getInt("pGrColor");
                bybVar.f = jSONObject.optInt("pGrColor2");
                bybVar.g = jSONObject.optInt("pGrColor3");
                bybVar.h = jSONObject.getInt("pGrAngle");
                bybVar.c = jSONObject.getString("wallSlug");
                bybVar.i = jSONObject.getBoolean("wBlur");
                bybVar.j = jSONObject.getBoolean("wMotion");
                bybVar.k = (float) jSONObject.getDouble("pIntensity");
                bybVar.p = this;
                bybVar.q = eybVar;
                if (eybVar != null) {
                    eybVar.y = bybVar;
                } else {
                    this.j0 = bybVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    bybVar.c = "d";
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
                eyb eybVar = (eyb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, eybVar, ss9.k(sb, eybVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, o40.l(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        gyb.w1(true, false);
        if (this == gyb.I && gyb.M == null) {
            if (this != gyb.J) {
                z = false;
            }
            gyb.J1(this, z, -1, null);
        }
    }

    public final void s() {
        uv7.f(this.F).n(this, uv7.a2);
        uv7.f(this.F).n(this, uv7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            eyb eybVar = new eyb();
            eybVar.a = iArr8[i];
            if (gyb.j1(eybVar)) {
                eybVar.z = true;
            }
            eybVar.c = iArr[i];
            eybVar.b = this;
            eybVar.e = iArr2[i];
            eybVar.f = iArr3[i];
            long j = iArr4[i];
            eybVar.j = j;
            boolean z = this.T;
            if (z && eybVar.a == gyb.n) {
                eybVar.j = 4294967296L;
            } else {
                eybVar.j = j;
            }
            if (z && eybVar.a == gyb.n) {
                eybVar.k = 4294967296L;
            } else {
                eybVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && eybVar.a == gyb.n) {
                    eybVar.l = 4294967296L;
                } else {
                    eybVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && eybVar.a == gyb.n) {
                    eybVar.m = 4294967296L;
                } else {
                    eybVar.m = iArr7[i];
                }
            }
            eybVar.p = iArr10[i] / 100.0f;
            eybVar.n = iArr9[i];
            eybVar.o = strArr[i];
            if ((gyb.j1(eybVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                eybVar.e = -14316059;
                eybVar.f = -12422433;
                eybVar.g = -8304937;
                eybVar.h = -6340950;
                if (this.a.equals("Night")) {
                    eybVar.p = -0.57f;
                    eybVar.j = -9666650L;
                    eybVar.k = -13749173L;
                    eybVar.l = -8883033L;
                    eybVar.m = -13421992L;
                }
            }
            this.b0.put(eybVar.a, eybVar);
            this.c0.add(eybVar);
        }
        this.Y = ((eyb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        eyb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(byb bybVar) {
        if (this.j0 != bybVar) {
            eyb i = i(false);
            byb bybVar2 = this.j0;
            if (bybVar2 != null) {
                bybVar2.a();
            }
            if (bybVar != null) {
                bybVar.q = i;
                bybVar.p = this;
                bybVar.c();
            }
            this.j0 = bybVar;
            if (i != null) {
                i.y = bybVar;
            }
        }
    }

    public fyb() {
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
