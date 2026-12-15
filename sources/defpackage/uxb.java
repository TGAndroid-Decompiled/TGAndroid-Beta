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
public final class uxb implements kv7 {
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
    public qxb j0;
    public int k0;
    public boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public uxb(uxb uxbVar) {
        this.y = 45;
        this.H = true;
        this.V = true;
        this.a0 = -1;
        this.e0 = new LongSparseArray();
        this.f0 = 0;
        this.g0 = 100;
        this.k0 = -1;
        this.a = uxbVar.a;
        this.b = uxbVar.b;
        this.c = uxbVar.c;
        this.d = uxbVar.d;
        this.e = uxbVar.e;
        this.f = uxbVar.f;
        this.h = uxbVar.h;
        this.n = uxbVar.n;
        this.r = uxbVar.r;
        this.s = uxbVar.s;
        this.w = uxbVar.w;
        this.x = uxbVar.x;
        this.y = uxbVar.y;
        this.E = uxbVar.E;
        this.F = uxbVar.F;
        this.G = uxbVar.G;
        this.H = uxbVar.H;
        this.I = uxbVar.I;
        this.J = uxbVar.J;
        this.K = uxbVar.K;
        this.L = uxbVar.L;
        this.M = uxbVar.M;
        this.N = uxbVar.N;
        this.O = uxbVar.O;
        this.P = uxbVar.P;
        this.Q = uxbVar.Q;
        this.R = uxbVar.R;
        this.S = uxbVar.S;
        this.T = uxbVar.T;
        this.U = uxbVar.U;
        this.V = uxbVar.V;
        this.W = uxbVar.W;
        this.X = uxbVar.X;
        this.Y = uxbVar.Y;
        this.Z = uxbVar.Z;
        this.a0 = uxbVar.a0;
        this.b0 = uxbVar.b0;
        this.c0 = uxbVar.c0;
        this.d0 = uxbVar.d0;
        this.g0 = uxbVar.g0;
        this.h0 = uxbVar.h0;
        this.i0 = uxbVar.i0;
        this.j0 = uxbVar.j0;
    }

    public static boolean a(txb txbVar, TLRPC.ThemeSettings themeSettings) {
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
            i5 = vxb.Y0(wallPaperSettings.background_color);
            int i7 = themeSettings.wallpaper.settings.second_background_color;
            j3 = 4294967296L;
            if (i7 == 0) {
                j = 4294967296L;
            } else {
                j = vxb.Y0(i7);
            }
            int i8 = themeSettings.wallpaper.settings.third_background_color;
            if (i8 == 0) {
                j2 = 4294967296L;
            } else {
                j2 = vxb.Y0(i8);
            }
            int i9 = themeSettings.wallpaper.settings.fourth_background_color;
            if (i9 != 0) {
                j3 = vxb.Y0(i9);
            }
            i6 = bm.t1(themeSettings.wallpaper.settings.rotation, false);
            z = false;
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            z2 = true;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                str = wallPaper2.slug;
                f = wallPaper2.settings.intensity / 100.0f;
                long j4 = j2;
                if (themeSettings.accent_color != txbVar.c && themeSettings.outbox_accent_color == txbVar.d && i == txbVar.e && i2 == txbVar.f && i3 == txbVar.g && i4 == txbVar.h && themeSettings.message_colors_animated == txbVar.i && i5 == txbVar.j && j == txbVar.k && j4 == txbVar.l && j3 == txbVar.m && i6 == txbVar.n && TextUtils.equals(str, txbVar.o) && Math.abs(f - txbVar.p) < 0.001d) {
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
        if (themeSettings.accent_color != txbVar.c) {
        }
        return z;
    }

    public static uxb e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            uxb uxbVar = new uxb();
            uxbVar.a = jSONObject.getString("name");
            uxbVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                uxbVar.F = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                SerializedData serializedData = new SerializedData(Utilities.v(jSONObject.getString("info")));
                uxbVar.G = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            }
            if (jSONObject.has("loaded")) {
                uxbVar.H = jSONObject.getBoolean("loaded");
            }
            return uxbVar;
        } catch (Exception e) {
            zf4.g(e, true);
            return null;
        }
    }

    public static uxb f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        uxb uxbVar = new uxb();
        uxbVar.a = split[0];
        uxbVar.b = split[1];
        return uxbVar;
    }

    public static void g(txb txbVar, TLRPC.ThemeSettings themeSettings) {
        int i;
        int i2;
        int i3;
        int i4;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i5;
        txbVar.c = themeSettings.accent_color;
        txbVar.d = themeSettings.outbox_accent_color;
        if (themeSettings.message_colors.size() > 0) {
            i = themeSettings.message_colors.get(0).intValue() | (-16777216);
        } else {
            i = 0;
        }
        txbVar.e = i;
        if (themeSettings.message_colors.size() > 1) {
            i2 = themeSettings.message_colors.get(1).intValue() | (-16777216);
        } else {
            i2 = 0;
        }
        txbVar.f = i2;
        if (txbVar.e == i2) {
            txbVar.f = 0;
        }
        if (themeSettings.message_colors.size() > 2) {
            i3 = themeSettings.message_colors.get(2).intValue() | (-16777216);
        } else {
            i3 = 0;
        }
        txbVar.g = i3;
        if (themeSettings.message_colors.size() > 3) {
            i4 = themeSettings.message_colors.get(3).intValue() | (-16777216);
        } else {
            i4 = 0;
        }
        txbVar.h = i4;
        txbVar.i = themeSettings.message_colors_animated;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null) {
            if (wallPaperSettings.background_color == 0) {
                txbVar.j = 4294967296L;
            } else {
                txbVar.j = vxb.Y0(i5);
            }
            TLRPC.WallPaperSettings wallPaperSettings2 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings2.flags & 16) != 0 && wallPaperSettings2.second_background_color == 0) {
                txbVar.k = 4294967296L;
            } else {
                txbVar.k = vxb.Y0(wallPaperSettings2.second_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings3 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings3.flags & 32) != 0 && wallPaperSettings3.third_background_color == 0) {
                txbVar.l = 4294967296L;
            } else {
                txbVar.l = vxb.Y0(wallPaperSettings3.third_background_color);
            }
            TLRPC.WallPaperSettings wallPaperSettings4 = themeSettings.wallpaper.settings;
            if ((wallPaperSettings4.flags & 64) != 0 && wallPaperSettings4.fourth_background_color == 0) {
                txbVar.m = 4294967296L;
            } else {
                txbVar.m = vxb.Y0(wallPaperSettings4.fourth_background_color);
            }
            txbVar.n = bm.t1(themeSettings.wallpaper.settings.rotation, false);
            TLRPC.WallPaper wallPaper2 = themeSettings.wallpaper;
            if (!(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) && wallPaper2.pattern) {
                txbVar.o = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings5 = wallPaper2.settings;
                txbVar.p = wallPaperSettings5.intensity / 100.0f;
                txbVar.q = wallPaperSettings5.motion;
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
                    W0 = un7.g(this.r, this.s, i, this.x);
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
            return t5d.c(g1, compressFormat, new File(str));
        } catch (Throwable th) {
            zf4.g(th, true);
            return false;
        }
    }

    public final txb c(long j, TLRPC.ThemeSettings themeSettings, TLRPC.TL_theme tL_theme, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.e0;
            txb txbVar = (txb) longSparseArray.get(j);
            if (txbVar != null) {
                return txbVar;
            }
            int i2 = this.f0 + 1;
            this.f0 = i2;
            txb txbVar2 = new txb();
            g(txbVar2, themeSettings);
            txbVar2.b = this;
            txbVar2.a = i2;
            txbVar2.r = tL_theme;
            txbVar2.t = i;
            longSparseArray.put(i2, txbVar2);
            return txbVar2;
        }
        txb txbVar3 = (txb) this.d0.get(j);
        if (txbVar3 != null) {
            return txbVar3;
        }
        int i3 = this.g0 + 1;
        this.g0 = i3;
        txb txbVar4 = new txb();
        g(txbVar4, themeSettings);
        txbVar4.b = this;
        txbVar4.a = i3;
        txbVar4.r = tL_theme;
        txbVar4.t = i;
        this.b0.put(i3, txbVar4);
        this.c0.add(0, txbVar4);
        vxb.I1(this);
        this.d0.put(j, txbVar4);
        return txbVar4;
    }

    public final txb d(TLRPC.TL_theme tL_theme, int i, int i2) {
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
        int i3 = ov7.a2;
        if (i == i3 || i == ov7.b2) {
            String str = (String) objArr[0];
            TLRPC.TL_theme tL_theme = this.G;
            if (tL_theme != null && tL_theme.document != null) {
                if (str.equals(this.h0)) {
                    this.h0 = null;
                    Utilities.e.b(new zrb(this, (File) objArr[1], (byte) 1));
                } else if (str.equals(uf4.s(null, this.G.document))) {
                    s();
                    if (i == i3) {
                        File file = new File(this.b);
                        TLRPC.TL_theme tL_theme2 = this.G;
                        uxb i0 = vxb.i0(file, tL_theme2.title, tL_theme2);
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
                            ConnectionsManager.getInstance(i0.F).sendRequest(getwallpaper, new q2b(this, i0, (byte) 12));
                            return;
                        }
                        r();
                    }
                }
            }
        }
    }

    public final String h(txb txbVar, boolean z) {
        String o;
        String k;
        if (txbVar == null) {
            txbVar = i(false);
        }
        if (txbVar != null) {
            String str = this.a;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                k = ms9.k(sb, txbVar.a, "_wp_o");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                k = ms9.k(sb2, txbVar.a, "_wp");
            }
            return k + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            o = go4.o(str2, "_wp_o");
        } else {
            o = go4.o(str2, "_wp");
        }
        return o + Utilities.b.nextInt() + ".jpg";
    }

    public final txb i(boolean z) {
        txb txbVar;
        if (this.c0 == null || (txbVar = (txb) this.b0.get(this.Z)) == null) {
            return null;
        }
        if (z) {
            int i = this.g0 + 1;
            this.g0 = i;
            txb txbVar2 = new txb();
            txbVar2.c = txbVar.c;
            txbVar2.d = txbVar.d;
            txbVar2.e = txbVar.e;
            txbVar2.f = txbVar.f;
            txbVar2.g = txbVar.g;
            txbVar2.h = txbVar.h;
            txbVar2.i = txbVar.i;
            txbVar2.j = txbVar.j;
            txbVar2.k = txbVar.k;
            txbVar2.l = txbVar.l;
            txbVar2.m = txbVar.m;
            txbVar2.n = txbVar.n;
            txbVar2.o = txbVar.o;
            txbVar2.p = txbVar.p;
            txbVar2.q = txbVar.q;
            txbVar2.b = this;
            qxb qxbVar = this.j0;
            if (qxbVar != null) {
                ?? obj = new Object();
                obj.a = "";
                obj.b = "";
                obj.c = "";
                obj.c = qxbVar.c;
                obj.d = qxbVar.d;
                obj.e = qxbVar.e;
                obj.f = qxbVar.f;
                obj.g = qxbVar.g;
                obj.h = qxbVar.h;
                obj.i = qxbVar.i;
                obj.j = qxbVar.j;
                obj.k = qxbVar.k;
                obj.p = this;
                obj.q = txbVar2;
                if (!TextUtils.isEmpty(qxbVar.a)) {
                    try {
                        File e = t5d.e(qxbVar.a);
                        String h = obj.p.h(obj.q, false);
                        obj.a = h;
                        t5d.a(e, t5d.e(h));
                    } catch (Exception e2) {
                        obj.a = "";
                        zf4.g(e2, true);
                    }
                } else {
                    obj.a = "";
                }
                if (!TextUtils.isEmpty(qxbVar.b)) {
                    if (!qxbVar.b.equals(qxbVar.a)) {
                        try {
                            File e3 = t5d.e(qxbVar.b);
                            String h2 = obj.p.h(obj.q, true);
                            obj.b = h2;
                            t5d.a(e3, t5d.e(h2));
                        } catch (Exception e4) {
                            obj.b = "";
                            zf4.g(e4, true);
                        }
                    } else {
                        obj.b = obj.a;
                    }
                } else {
                    obj.b = "";
                }
                txbVar2.y = obj;
            }
            this.a0 = this.Z;
            txbVar2.a = i;
            this.Z = i;
            this.j0 = txbVar2.y;
            this.b0.put(i, txbVar2);
            this.c0.add(0, txbVar2);
            vxb.I1(this);
            return txbVar2;
        }
        return txbVar;
    }

    public final int j(int i) {
        txb txbVar = (txb) this.b0.get(i);
        if (txbVar != null) {
            return txbVar.c;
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
            return fi6.M0(2131743742, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return fi6.M0(2131743739, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return fi6.M0(2131743743, null);
        }
        if ("Day".equals(this.a)) {
            return fi6.M0(2131743738, null);
        }
        if ("Night".equals(this.a)) {
            return fi6.M0(2131743731, null);
        }
        TLRPC.TL_theme tL_theme = this.G;
        if (tL_theme != null) {
            return tL_theme.title;
        }
        return this.a;
    }

    public final int m() {
        if (this.T && this.Z == vxb.n) {
            return -3155485;
        }
        return this.M;
    }

    public final int n() {
        if (this.T && this.Z == vxb.n) {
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
            vxb.D(vxb.R0(new File(this.b), null, new String[1]), this);
        }
        if (this.k0 != 1) {
            return false;
        }
        return true;
    }

    public final void p(SharedPreferences sharedPreferences, txb txbVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                qxb qxbVar = new qxb();
                qxbVar.a = jSONObject.getString("wall");
                qxbVar.b = jSONObject.getString("owall");
                qxbVar.d = jSONObject.getInt("pColor");
                qxbVar.e = jSONObject.getInt("pGrColor");
                qxbVar.f = jSONObject.optInt("pGrColor2");
                qxbVar.g = jSONObject.optInt("pGrColor3");
                qxbVar.h = jSONObject.getInt("pGrAngle");
                qxbVar.c = jSONObject.getString("wallSlug");
                qxbVar.i = jSONObject.getBoolean("wBlur");
                qxbVar.j = jSONObject.getBoolean("wMotion");
                qxbVar.k = (float) jSONObject.getDouble("pIntensity");
                qxbVar.p = this;
                qxbVar.q = txbVar;
                if (txbVar != null) {
                    txbVar.y = qxbVar;
                } else {
                    this.j0 = qxbVar;
                }
                if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                    qxbVar.c = "d";
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.c0;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.c0.size();
            for (int i = 0; i < size; i++) {
                txb txbVar = (txb) this.c0.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append("_");
                p(sharedPreferences, txbVar, ms9.k(sb, txbVar.a, "_owp"));
            }
            return;
        }
        p(sharedPreferences, null, o40.l(new StringBuilder(), this.a, "_owp"));
    }

    public final void r() {
        boolean z = true;
        this.H = true;
        this.U = false;
        vxb.w1(true, false);
        if (this == vxb.I && vxb.M == null) {
            if (this != vxb.J) {
                z = false;
            }
            vxb.J1(this, z, -1, null);
        }
    }

    public final void s() {
        ov7.f(this.F).n(this, ov7.a2);
        ov7.f(this.F).n(this, ov7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.X = iArr.length;
        this.c0 = new ArrayList();
        this.b0 = new SparseArray();
        this.d0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            txb txbVar = new txb();
            txbVar.a = iArr8[i];
            if (vxb.j1(txbVar)) {
                txbVar.z = true;
            }
            txbVar.c = iArr[i];
            txbVar.b = this;
            txbVar.e = iArr2[i];
            txbVar.f = iArr3[i];
            long j = iArr4[i];
            txbVar.j = j;
            boolean z = this.T;
            if (z && txbVar.a == vxb.n) {
                txbVar.j = 4294967296L;
            } else {
                txbVar.j = j;
            }
            if (z && txbVar.a == vxb.n) {
                txbVar.k = 4294967296L;
            } else {
                txbVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && txbVar.a == vxb.n) {
                    txbVar.l = 4294967296L;
                } else {
                    txbVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && txbVar.a == vxb.n) {
                    txbVar.m = 4294967296L;
                } else {
                    txbVar.m = iArr7[i];
                }
            }
            txbVar.p = iArr10[i] / 100.0f;
            txbVar.n = iArr9[i];
            txbVar.o = strArr[i];
            if ((vxb.j1(txbVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                txbVar.e = -14316059;
                txbVar.f = -12422433;
                txbVar.g = -8304937;
                txbVar.h = -6340950;
                if (this.a.equals("Night")) {
                    txbVar.p = -0.57f;
                    txbVar.j = -9666650L;
                    txbVar.k = -13749173L;
                    txbVar.l = -8883033L;
                    txbVar.m = -13421992L;
                }
            }
            this.b0.put(txbVar.a, txbVar);
            this.c0.add(txbVar);
        }
        this.Y = ((txb) this.b0.get(0)).c;
    }

    public final void u(int i) {
        this.Z = i;
        txb i2 = i(false);
        if (i2 != null) {
            this.j0 = i2.y;
        }
    }

    public final void v(qxb qxbVar) {
        if (this.j0 != qxbVar) {
            txb i = i(false);
            qxb qxbVar2 = this.j0;
            if (qxbVar2 != null) {
                qxbVar2.a();
            }
            if (qxbVar != null) {
                qxbVar.q = i;
                qxbVar.p = this;
                qxbVar.c();
            }
            this.j0 = qxbVar;
            if (i != null) {
                i.y = qxbVar;
            }
        }
    }

    public uxb() {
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
