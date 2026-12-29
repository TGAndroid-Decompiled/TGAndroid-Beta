package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class c52 extends k22 {
    public byte M;
    public final q42 N;
    public final q42 O;
    public final u42 P;
    public final u42 Q;
    public final ni4 R;
    public final b52 S;
    public final y32 T;
    public final nva U;
    public final nva V;
    public final nm4 W;
    public AnimatorSet a0;
    public final lp4 b0;
    public boolean c0;
    public final p42 d0;
    public float e0;
    public boolean f0;
    public File g0;
    public boolean h0;
    public s42 i0;
    public final HashMap j0;
    public final ArrayList k0;
    public final HashMap l0;
    public boolean m0;
    public int n0;
    public boolean o0;
    public final boolean p0;
    public boolean q0;
    public int r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public final gl v0;
    public ValueAnimator w0;
    public boolean x0;

    public c52(int i, w22 w22Var, ule uleVar, Context context) {
        super(w22Var, uleVar, context);
        boolean z;
        boolean z2;
        int i2;
        String str;
        this.h0 = false;
        this.j0 = new HashMap();
        this.k0 = new ArrayList();
        this.l0 = new HashMap();
        this.n0 = -1;
        this.r0 = -1;
        int i3 = 3;
        this.v0 = new gl(this, (byte) 3);
        u42 u42Var = new u42(this, context);
        this.P = u42Var;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.p0 = z;
        int i4 = 2;
        if (i == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.u0 = z2;
        this.t0 = apa.I0;
        int i5 = 4;
        try {
            if (z2) {
                try {
                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "duration", "_size", "mime_type"}, "is_music != 0", null, "date_added DESC");
                    while (query.moveToNext()) {
                        File file = new File(query.getString(1));
                        long j = query.getLong(i4);
                        long j2 = query.getLong(i3);
                        String string = query.getString(i5);
                        if (j <= mk7.w1(t9f.w0).r4.k1.f() * 1000 && j2 <= mk7.w1(t9f.w0).r4.j1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                            v42 v42Var = new v42();
                            v42Var.b = file.getName();
                            v42Var.f = file;
                            String name = file.getName();
                            String[] split = name.split("\\.");
                            if (split.length > 1) {
                                str = split[split.length - 1];
                            } else {
                                str = "?";
                            }
                            v42Var.d = str;
                            v42Var.c = nm.j0(file.length(), false, false);
                            String lowerCase = name.toLowerCase();
                            if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                v42Var.e = file.getAbsolutePath();
                            }
                            ((ArrayList) this.P.h).add(v42Var);
                        }
                        i3 = 3;
                        i4 = 2;
                        i5 = 4;
                    }
                    query.close();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            } else {
                d0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) u42Var.h, new m42(this, (byte) 1));
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        this.q0 = false;
        if (!this.h0) {
            this.h0 = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
            intentFilter.addAction("android.intent.action.MEDIA_CHECKING");
            intentFilter.addAction("android.intent.action.MEDIA_EJECT");
            intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_NOFS");
            intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
            intentFilter.addAction("android.intent.action.MEDIA_SHARED");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTABLE");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
            intentFilter.addDataScheme("file");
            if (Build.VERSION.SDK_INT >= 33) {
                a.b.registerReceiver(this.v0, intentFilter, 4);
            } else {
                a.b.registerReceiver(this.v0, intentFilter);
            }
        }
        mva E = this.d.k2.E();
        nva a = E.a(0, 2131232517);
        a.O();
        a.H0 = new s30(this, (byte) 2);
        this.U = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        a.setContentDescription(fj6.M0(2131745365, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i6 = yle.d5;
        ane.X(searchField, i6, uleVar);
        ane.v(searchField, i6, uleVar);
        ane.D(searchField, yle.Ge, uleVar);
        if (this.t0) {
            i2 = 2131232117;
        } else {
            i2 = 2131232116;
        }
        nva a2 = E.a(6, i2);
        this.V = a2;
        a2.setContentDescription(fj6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        lp4 lp4Var = new lp4(context, uleVar);
        this.b0 = lp4Var;
        addView(lp4Var);
        p42 p42Var = new p42(this, context, lp4Var, uleVar, (byte) 0);
        this.d0 = p42Var;
        addView(p42Var, euh.c(-1.0f, -1));
        p42Var.setVisibility(8);
        p42Var.setOnTouchListener(new w7f((byte) 1));
        q42 q42Var = new q42(this, context, uleVar, (byte) 0);
        this.O = q42Var;
        q42Var.setSectionsType(2);
        q42Var.setVerticalScrollBarEnabled(false);
        ni4 ni4Var = new ni4(nm.M(56.0f), 0, q42Var);
        this.R = ni4Var;
        q42Var.setLayoutManager(ni4Var);
        q42Var.setClipToPadding(false);
        u42 u42Var2 = new u42(this, context);
        this.Q = u42Var2;
        q42Var.setAdapter(u42Var2);
        addView(q42Var, euh.c(-1.0f, -1));
        q42Var.setVisibility(8);
        q42 q42Var2 = new q42(this, context, uleVar, (byte) 1);
        this.N = q42Var2;
        q42Var2.z1();
        setBlur3Capture(q42Var2);
        this.r = true;
        this.n = true;
        q42Var2.setSectionsType(2);
        q42Var2.setVerticalScrollBarEnabled(false);
        y32 y32Var = new y32(this, nm.M(56.0f) + this.d.W.c, q42Var2, (byte) 1);
        this.T = y32Var;
        q42Var2.setLayoutManager(y32Var);
        q42Var2.setClipToPadding(false);
        q42Var2.setAdapter(this.P);
        addView(q42Var2, euh.c(-1.0f, -1));
        this.S = new b52(this, context);
        q42Var2.setOnScrollListener(new x(this, (byte) 21));
        q42Var2.setOnItemClickListener(new qg9(this) {
            public final c52 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i7, View view) {
                lm4 lm4Var;
                byte b = r2;
                c52 c52Var = this.b;
                switch (b) {
                    case 0:
                        c52Var.f0(i7, view);
                        return;
                    default:
                        nm4 nm4Var = c52Var.W;
                        nm4Var.P0(true);
                        b52 b52Var = c52Var.S;
                        ArrayList arrayList = nm4Var.i3;
                        if (arrayList.isEmpty()) {
                            lm4Var = nm4.n3[i7];
                        } else {
                            lm4Var = (lm4) arrayList.get(i7);
                        }
                        w22 w22Var2 = b52Var.b0.d;
                        ArrayList arrayList2 = b52Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                                if (lm4Var.b((lm4) arrayList2.get(i8))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(lm4Var);
                        w22Var2.k2.setSearchFilter(lm4Var);
                        w22Var2.k2.setSearchFieldText("");
                        b52Var.a0(null, null, true);
                        return;
                }
            }
        });
        q42Var2.setOnItemLongClickListener(new md1(this, (byte) 17));
        nm4 nm4Var = new nm4(context, uleVar);
        this.W = nm4Var;
        nm4Var.setOnItemClickListener(new qg9(this) {
            public final c52 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i7, View view) {
                lm4 lm4Var;
                byte b = r2;
                c52 c52Var = this.b;
                switch (b) {
                    case 0:
                        c52Var.f0(i7, view);
                        return;
                    default:
                        nm4 nm4Var2 = c52Var.W;
                        nm4Var2.P0(true);
                        b52 b52Var = c52Var.S;
                        ArrayList arrayList = nm4Var2.i3;
                        if (arrayList.isEmpty()) {
                            lm4Var = nm4.n3[i7];
                        } else {
                            lm4Var = (lm4) arrayList.get(i7);
                        }
                        w22 w22Var2 = b52Var.b0.d;
                        ArrayList arrayList2 = b52Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                                if (lm4Var.b((lm4) arrayList2.get(i8))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(lm4Var);
                        w22Var2.k2.setSearchFilter(lm4Var);
                        w22Var2.k2.setSearchFieldText("");
                        b52Var.a0(null, null, true);
                        return;
                }
            }
        });
        ane.h(yle.b5, uleVar, nm4Var);
        addView(nm4Var, euh.e(-1, 44, 48));
        nm4Var.setTranslationY(-nm.M(44.0f));
        nm4Var.setVisibility(4);
        h0();
        o0();
        m0();
    }

    private int getTopForScroll() {
        q42 q42Var = this.N;
        View childAt = q42Var.getChildAt(0);
        ci9 J = q42Var.J(childAt);
        int i = -q42Var.getPaddingTop();
        if (J != null && J.b() == 0) {
            return childAt.getTop() + i;
        }
        return i;
    }

    @Override
    public final void A(boolean z) {
        int i;
        this.x0 = z;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.V.setVisibility(i);
        if (z) {
            o0();
        } else {
            this.U.setVisibility(8);
        }
    }

    @Override
    public final void J(int i) {
        int i2;
        if (i == 6) {
            apa.I0 = !apa.I0;
            SharedPreferences.Editor edit = mk7.g1().edit();
            edit.putBoolean("sortFilesByName", apa.I0);
            edit.apply();
            this.t0 = apa.I0;
            u42 u42Var = this.P;
            Collections.sort((ArrayList) u42Var.h, new m42(this, (byte) 1));
            if (this.g0 != null) {
                Collections.sort(u42Var.e, new m42(this, (byte) 0));
            }
            u42Var.f();
            if (this.t0) {
                i2 = 2131232117;
            } else {
                i2 = 2131232116;
            }
            this.V.setIcon(i2);
        }
    }

    @Override
    public final void M(int i, int i2) {
        boolean z;
        int M;
        int i3;
        w22 w22Var = this.d;
        gva gvaVar = w22Var.k2;
        g22 g22Var = w22Var.B2;
        if (!gvaVar.Q && g22Var.J() <= nm.M(20.0f)) {
            z = false;
        } else {
            z = true;
        }
        w22Var.M = !z;
        if (!z && g22Var.J() <= nm.M(20.0f)) {
            if (w22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - nm.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        } else {
            M = nm.M(56.0f);
        }
        this.N.y1(0, M + w22Var.W.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.W.getLayoutParams()).topMargin = w22Var.N0() + w22Var.W.c;
    }

    @Override
    public final void N() {
        u42 u42Var = this.P;
        if (u42Var != null) {
            u42Var.f();
        }
        b52 b52Var = this.S;
        if (b52Var != null) {
            b52Var.f();
        }
    }

    @Override
    public final void T(k22 k22Var) {
        this.j0.clear();
        this.l0.clear();
        this.S.V.clear();
        this.k0.clear();
        this.P.f.clear();
        h0();
        o0();
        m0();
        setHeaderTitle(fj6.M0(2131745180, null));
        this.T.g1(0, 0);
    }

    @Override
    public final void W() {
        this.N.E0(0);
    }

    @Override
    public final boolean X(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.j0.size();
        HashMap hashMap = this.l0;
        if ((size == 0 && hashMap.size() == 0) || this.i0 == null || this.c0) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        for (ol4 ol4Var : hashMap.keySet()) {
            arrayList.add((dc7) hashMap.get(ol4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.k0);
        w22 w22Var = this.d;
        CharSequence[] charSequenceArr = {w22Var.j0().getText()};
        final ArrayList Z = zz6.e0(w22Var.Q2).Z(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return qk.Y(w22Var.Q2, w22Var.k0(), w22Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new ubf() {
            @Override
            public final void a(Object obj) {
                c52 c52Var = c52.this;
                c52Var.c0 = true;
                c52Var.i0.m(arrayList2, charSequence, Z, arrayList, z, i, j, z2, ((Long) obj).longValue());
                c52Var.d.W(true);
            }
        }, 0L);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    public final void d0(File file) {
        String str;
        File[] listFiles = file.listFiles();
        File k = pg4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    d0(file2);
                } else if (!file2.equals(k)) {
                    v42 v42Var = new v42();
                    v42Var.b = file2.getName();
                    v42Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    if (split.length > 1) {
                        str = split[split.length - 1];
                    } else {
                        str = "?";
                    }
                    v42Var.d = str;
                    v42Var.c = nm.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        v42Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.P.h).add(v42Var);
                }
            }
        }
    }

    public final boolean e0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(pg4.F(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && ow9.i.contains(mimeTypeFromExtension)) {
            if (file.length() > mk7.w1(t9f.w0).r4.j1.f()) {
                new v41(this.d.b, null).u(fj6.a0("TooLargeError", null, 2131743456, new Object[0]), fj6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(mk7.w1(t9f.w0).r4.j1.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= mk7.w1(t9f.w0).r4.k1.f() * 1000) {
                return true;
            }
            new v41(this.d.b, null).u(fj6.a0("TooLongError", null, 2131743455, new Object[0]), fj6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(mk7.w1(t9f.w0).r4.k1.f())), null).j();
            return false;
        }
        new v41(this.d.b, null).u(fj6.a0("InvalidFormatError", null, 2131748823, new Object[0]), fj6.M0(2131751026, null), null).j();
        return false;
    }

    public final void f0(int i, View view) {
        Object O;
        boolean z;
        yv1 yv1Var;
        boolean z2;
        int i2;
        gh9 adapter = this.N.getAdapter();
        u42 u42Var = this.P;
        if (adapter == u42Var) {
            O = u42Var.E(i);
        } else {
            b52 b52Var = this.S;
            O = b52Var.O(b52Var.S(i), b52Var.Q(i));
        }
        if (O instanceof v42) {
            v42 v42Var = (v42) O;
            File file = v42Var.f;
            if (Build.VERSION.SDK_INT >= 30) {
                z = Environment.isExternalStorageManager();
            } else {
                z = false;
            }
            String str = null;
            oz4 oz4Var = null;
            if (!z21.b && (((i2 = v42Var.a) == 2131231080 || i2 == 2131231078) && !z)) {
                w22 w22Var = this.d;
                g22 g22Var = w22Var.B2;
                ule uleVar = w22Var.a;
                int i3 = w22Var.Q2;
                if (w22Var.O2 != null && w22Var.O0 - w22Var.P0 < 0) {
                    if (!mk7.w1(i3).R3() && mk7.w1(i3).r4.z1.f() > w22Var.P0) {
                        new v41(g22Var, uleVar).f(mk7.w1(i3).r4.z1.f(), new rs0(w22Var, (byte) 8)).j();
                        return;
                    } else {
                        mob.w(null, 2131743455, new v41(g22Var, uleVar), uleVar);
                        return;
                    }
                }
                this.i0.E();
                return;
            } else if (file == null) {
                int i4 = v42Var.a;
                if (i4 == 2131231077) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    e eVar = this.d.n1;
                    if (eVar instanceof yv1) {
                        yv1Var = (yv1) eVar;
                    } else {
                        yv1Var = null;
                    }
                    qq qqVar = new qq((byte) 5);
                    if (sz4.n != null) {
                        oz4Var = sz4.n.d;
                    }
                    qqVar.s(oz4Var, new ay1((byte) 8));
                    rv6 rv6Var = (rv6) qqVar.f;
                    if (yv1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    kj8 kj8Var = new kj8(0, rv6Var, hashMap, arrayList, 0, z2, yv1Var, false);
                    kj8Var.p0 = true;
                    kj8Var.w0 = new d57(this, hashMap, arrayList);
                    kj8Var.s0(this.n0, false);
                    e eVar2 = this.d.n1;
                    if (eVar2 != null) {
                        eVar2.presentFragment(kj8Var);
                    } else {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            R.presentFragment(kj8Var);
                        }
                    }
                    this.d.W(true);
                    return;
                } else if (i4 == 2131231079) {
                    s42 s42Var = this.i0;
                    if (s42Var != null) {
                        s42Var.a0();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    j0();
                    t42 t42Var = (t42) sh4.n(1, this.P.f);
                    setHeaderTitle(t42Var.b);
                    File file2 = t42Var.a;
                    if (file2 != null) {
                        g0(file2);
                    } else {
                        h0();
                    }
                    o0();
                    this.T.g1(0, topForScroll);
                    k0(2);
                    return;
                }
            } else if (file.isDirectory()) {
                ?? obj = new Object();
                View childAt = this.N.getChildAt(0);
                ci9 J = this.N.J(childAt);
                if (J != null) {
                    J.b();
                    childAt.getTop();
                    obj.a = this.g0;
                    if (getHeaderTitle() != null) {
                        str = getHeaderTitle().toString();
                    }
                    obj.b = str;
                    j0();
                    this.P.f.add(obj);
                    if (!g0(file)) {
                        this.P.f.remove((Object) obj);
                        return;
                    }
                    k0(1);
                    setHeaderTitle(v42Var.b);
                    return;
                }
                return;
            } else {
                i0(view, v42Var);
                return;
            }
        }
        i0(view, O);
    }

    public final boolean g0(File file) {
        File file2;
        u42 u42Var;
        String str;
        this.f0 = false;
        boolean canRead = file.canRead();
        q42 q42Var = this.N;
        String str2 = null;
        u42 u42Var2 = this.P;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.g0 = file;
                u42Var2.e.clear();
                Environment.getExternalStorageState();
                nm.y(q42Var);
                this.m0 = true;
                u42Var2.f();
                return true;
            }
            l0(fj6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                l0(fj6.M0(2131743294, null));
                return false;
            }
            this.g0 = file;
            ArrayList arrayList = u42Var2.e;
            ArrayList arrayList2 = u42Var2.f;
            ArrayList arrayList3 = u42Var2.e;
            arrayList.clear();
            File k = pg4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    u42Var = u42Var2;
                } else {
                    v42 v42Var = new v42();
                    v42Var.b = file3.getName();
                    v42Var.f = file3;
                    if (file3.isDirectory()) {
                        v42Var.a = 2131231076;
                        v42Var.c = fj6.M0(2131750603, str2);
                        u42Var = u42Var2;
                    } else {
                        this.f0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        v42Var.d = str;
                        u42Var = u42Var2;
                        v42Var.c = nm.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            v42Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(v42Var);
                }
                i++;
                u42Var2 = u42Var;
                str2 = null;
            }
            u42 u42Var3 = u42Var2;
            v42 v42Var2 = new v42();
            v42Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((t42) h50.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    v42Var2.c = fj6.M0(2131750603, null);
                } else {
                    v42Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                v42Var2.c = fj6.M0(2131750603, null);
            }
            v42Var2.a = 2131231076;
            v42Var2.f = file2;
            arrayList3.add(0, v42Var2);
            if (this.g0 != null) {
                Collections.sort(u42Var3.e, new m42(this, (byte) 0));
            }
            o0();
            nm.y(q42Var);
            this.m0 = true;
            int topForScroll = getTopForScroll();
            u42Var3.f();
            this.T.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            l0(e.getLocalizedMessage());
            return false;
        }
    }

    @Override
    public int getButtonsHideOffset() {
        return nm.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        q42 q42Var = this.N;
        if (q42Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = q42Var.getChildAt(0);
        mg9 mg9Var = (mg9) q42Var.J(childAt);
        int y = ((((int) childAt.getY()) - this.d.W.c) - nm.M(4.0f)) - nm.M(8.0f);
        if (y > 0 && mg9Var != null && mg9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || mg9Var == null || mg9Var.b() != 0) {
            y = i;
        }
        return nm.M(13.0f) + y;
    }

    @Override
    public int getFirstOffset() {
        return nm.M(5.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return this.l0.size() + this.j0.size();
    }

    @Override
    public ArrayList<cne> getThemeDescriptions() {
        ArrayList<cne> arrayList = new ArrayList<>();
        arrayList.add(new cne(this.U.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.d5));
        int i = yle.u5;
        q42 q42Var = this.N;
        arrayList.add(new cne(q42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(q42Var, 32, new Class[]{tma.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.V6));
        arrayList.add(new cne(q42Var, 48, new Class[]{tma.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.U6));
        arrayList.add(new cne(q42Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.c6));
        arrayList.add(new cne(q42Var, 0, new Class[]{View.class}, yle.h0, (Drawable[]) null, (bne) null, yle.X6));
        arrayList.add(new cne(q42Var, 4, new Class[]{cpa.class}, new String[]{"nameTextView"}, (Drawable[]) null, (bne) null, yle.A6));
        arrayList.add(new cne(q42Var, 4, new Class[]{cpa.class}, new String[]{"dateTextView"}, (Drawable[]) null, (bne) null, yle.u6));
        arrayList.add(new cne(q42Var, 8192, new Class[]{cpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.c7));
        arrayList.add(new cne(q42Var, 16384, new Class[]{cpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.e7));
        arrayList.add(new cne(q42Var, 8, new Class[]{cpa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bne) null, yle.ij));
        arrayList.add(new cne(q42Var, 40, new Class[]{cpa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bne) null, yle.jj));
        arrayList.add(new cne(q42Var, 4, new Class[]{cpa.class}, new String[]{"extTextView"}, (Drawable[]) null, (bne) null, yle.kj));
        return arrayList;
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c52.h0():void");
    }

    @Override
    public final void i() {
        nva nvaVar = this.U;
        if (nvaVar != null) {
            try {
                if (nvaVar.getSearchField() != null) {
                    nvaVar.getSearchField().setCursorColor(yle.u0(yle.d5, this.c));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final boolean i0(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c52.i0(android.view.View, java.lang.Object):boolean");
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.d0);
        q42 q42Var = this.O;
        int indexOfChild = indexOfChild(q42Var);
        q42 q42Var2 = this.N;
        if (indexOfChild < indexOfChild(q42Var2)) {
            arrayList.add(q42Var);
            arrayList.add(q42Var2);
            return;
        }
        arrayList.add(q42Var2);
        arrayList.add(q42Var);
    }

    public final void j0() {
        View m;
        u42 u42Var = this.Q;
        u42Var.f.clear();
        ArrayList arrayList = u42Var.f;
        u42 u42Var2 = this.P;
        arrayList.addAll(u42Var2.f);
        ArrayList arrayList2 = u42Var.e;
        arrayList2.clear();
        arrayList2.addAll(u42Var2.e);
        ArrayList arrayList3 = (ArrayList) u42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) u42Var2.h);
        u42Var.f();
        q42 q42Var = this.O;
        q42Var.setVisibility(0);
        q42 q42Var2 = this.N;
        q42Var.setPadding(q42Var2.getPaddingLeft(), q42Var2.getPaddingTop(), q42Var2.getPaddingRight(), q42Var2.getPaddingBottom());
        y32 y32Var = this.T;
        int K0 = y32Var.K0();
        if (K0 >= 0 && (m = y32Var.m(K0)) != null) {
            this.R.g1(K0, m.getTop() - q42Var.getPaddingTop());
        }
    }

    public final void k0(final int i) {
        q42 q42Var;
        final float M;
        ValueAnimator ofFloat;
        ValueAnimator valueAnimator = this.w0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M = i;
        int i2 = 0;
        while (true) {
            int childCount = getChildCount();
            q42Var = this.N;
            if (i2 < childCount) {
                if (getChildAt(i2) == q42Var) {
                    break;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        q42 q42Var2 = this.O;
        if (i == 1) {
            M = nm.M(150.0f);
            q42Var2.setAlpha(1.0f);
            q42Var2.setScaleX(1.0f);
            q42Var2.setScaleY(1.0f);
            q42Var2.setTranslationX(0.0f);
            removeView(q42Var2);
            addView(q42Var2, i2);
            q42Var2.setVisibility(0);
            q42Var.setTranslationX(M);
            q42Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.w0 = ofFloat;
        } else {
            M = nm.M(150.0f);
            q42Var.setAlpha(0.0f);
            q42Var.setScaleX(0.95f);
            q42Var.setScaleY(0.95f);
            q42Var2.setScaleX(1.0f);
            q42Var2.setScaleY(1.0f);
            q42Var2.setTranslationX(0.0f);
            q42Var2.setAlpha(1.0f);
            removeView(q42Var2);
            addView(q42Var2, i2 + 1);
            q42Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                c52 c52Var = c52.this;
                q42 q42Var3 = c52Var.N;
                q42 q42Var4 = c52Var.O;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    q42Var3.setTranslationX(f);
                    q42Var3.setAlpha(1.0f - floatValue);
                    q42Var3.invalidate();
                    q42Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    q42Var4.setScaleX(f2);
                    q42Var4.setScaleY(f2);
                    return;
                }
                q42Var4.setTranslationX(f);
                q42Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                q42Var4.invalidate();
                q42Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                q42Var3.setScaleX(f3);
                q42Var3.setScaleY(f3);
                q42Var4.invalidate();
            }
        });
        this.w0.addListener(new sz0(this, (byte) 18));
        ValueAnimator valueAnimator2 = this.w0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.w0.setInterpolator(i63.f);
        this.w0.start();
    }

    public final void l0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = fj6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = str;
        h50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public final void m0() {
        gh9 adapter = this.N.getAdapter();
        int i = 0;
        boolean z = true;
        b52 b52Var = this.S;
        if (adapter != b52Var ? this.P.b() != 1 : !(b52Var.s.isEmpty() && b52Var.T.isEmpty())) {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.d0.setVisibility(i);
        n0();
    }

    public final void n0() {
        View childAt;
        p42 p42Var = this.d0;
        if (p42Var.getVisibility() != 0 || (childAt = this.N.getChildAt(0)) == null) {
            return;
        }
        float translationY = p42Var.getTranslationY();
        this.e0 = (childAt.getTop() + (p42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        p42Var.setTranslationY(translationY);
    }

    public final void o0() {
        int i;
        nva nvaVar = this.U;
        if (nvaVar != null && !nvaVar.w()) {
            if (this.x0 && (this.f0 || this.P.f.isEmpty())) {
                i = 0;
            } else {
                i = 8;
            }
            nvaVar.setVisibility(i);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        n0();
    }

    @Override
    public final int r() {
        return 1;
    }

    @Override
    public final boolean s() {
        u42 u42Var = this.P;
        if (u42Var.f.size() <= 0) {
            return false;
        }
        j0();
        t42 t42Var = (t42) sh4.n(1, u42Var.f);
        setHeaderTitle(t42Var.b);
        int topForScroll = getTopForScroll();
        File file = t42Var.a;
        if (file != null) {
            g0(file);
        } else {
            h0();
        }
        o0();
        this.T.g1(0, topForScroll);
        k0(2);
        return true;
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.o0 = z;
    }

    public void setDelegate(s42 s42Var) {
        this.i0 = s42Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.n0 = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override
    public final void w() {
        try {
            if (this.h0) {
                a.b.unregisterReceiver(this.v0);
                this.h0 = false;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        this.d.k2.y(true);
        mva E = this.d.k2.E();
        E.removeView(this.V);
        E.removeView(this.U);
    }
}
