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
    public byte J;
    public final q42 K;
    public final q42 L;
    public final u42 M;
    public final u42 N;
    public final mg4 O;
    public final b52 P;
    public final y32 Q;
    public final ira R;
    public final ira S;
    public final mk4 T;
    public AnimatorSet U;
    public final ln4 V;
    public boolean W;
    public final p42 a0;
    public float b0;
    public boolean c0;
    public File d0;
    public boolean e0;
    public s42 f0;
    public final HashMap g0;
    public final ArrayList h0;
    public final HashMap i0;
    public boolean j0;
    public int k0;
    public boolean l0;
    public final boolean m0;
    public boolean n0;
    public int o0;
    public int p0;
    public boolean q0;
    public boolean r0;
    public final hk s0;
    public ValueAnimator t0;
    public boolean u0;

    public c52(int i, w22 w22Var, stb stbVar, Context context) {
        super(w22Var, stbVar, context);
        boolean z;
        boolean z2;
        int i2;
        Cursor cursor;
        String str;
        this.e0 = false;
        this.g0 = new HashMap();
        this.h0 = new ArrayList();
        this.i0 = new HashMap();
        this.k0 = -1;
        this.o0 = -1;
        int i3 = 3;
        this.s0 = new hk(this, (byte) 3);
        u42 u42Var = new u42(this, context);
        this.M = u42Var;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.m0 = z;
        if (i == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.r0 = z2;
        this.q0 = mka.H0;
        try {
            if (z2) {
                try {
                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "duration", "_size", "mime_type"}, "is_music != 0", null, "date_added DESC");
                    while (query.moveToNext()) {
                        try {
                            File file = new File(query.getString(1));
                            long j = query.getLong(2);
                            long j2 = query.getLong(i3);
                            String string = query.getString(4);
                            cursor = query;
                            if (j <= zg7.s1(ygc.t0).l4.b1.f() * 1000) {
                                try {
                                    if (j2 <= zg7.s1(ygc.t0).l4.a1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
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
                                        v42Var.c = ol.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            v42Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.M.h).add(v42Var);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th2;
                                }
                            }
                            query = cursor;
                            i3 = 3;
                        } catch (Throwable th3) {
                            th = th3;
                            cursor = query;
                        }
                    }
                    query.close();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) u42Var.h, new m42(this, (byte) 1));
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        this.n0 = false;
        if (!this.e0) {
            this.e0 = true;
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
                a.b.registerReceiver(this.s0, intentFilter, 4);
            } else {
                a.b.registerReceiver(this.s0, intentFilter);
            }
        }
        hra E = this.d.h2.E();
        ira a = E.a(0, 2131232506);
        a.N();
        a.E0 = new o20(this, (byte) 2);
        this.R = a;
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        a.setContentDescription(pf6.M0(2131745551, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i4 = xtb.j5;
        vub.X(searchField, i4, stbVar);
        vub.v(searchField, i4, stbVar);
        vub.D(searchField, xtb.Me, stbVar);
        if (this.q0) {
            i2 = 2131232110;
        } else {
            i2 = 2131232109;
        }
        ira a2 = E.a(6, i2);
        this.S = a2;
        a2.setContentDescription(pf6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        ln4 ln4Var = new ln4(context, stbVar);
        this.V = ln4Var;
        addView(ln4Var);
        p42 p42Var = new p42(this, context, ln4Var, stbVar);
        this.a0 = p42Var;
        addView(p42Var, tye.c(-1.0f, -1));
        p42Var.setVisibility(8);
        p42Var.setOnTouchListener(new d12((byte) 1));
        q42 q42Var = new q42(this, context, stbVar, (byte) 0);
        this.L = q42Var;
        q42Var.setSectionsType(2);
        q42Var.setVerticalScrollBarEnabled(false);
        mg4 mg4Var = new mg4(ol.M(56.0f), 0, q42Var);
        this.O = mg4Var;
        q42Var.setLayoutManager(mg4Var);
        q42Var.setClipToPadding(false);
        u42 u42Var2 = new u42(this, context);
        this.N = u42Var2;
        q42Var.setAdapter(u42Var2);
        addView(q42Var, tye.c(-1.0f, -1));
        q42Var.setVisibility(8);
        q42 q42Var2 = new q42(this, context, stbVar, (byte) 1);
        this.K = q42Var2;
        q42Var2.y1();
        setBlur3Capture(q42Var2);
        this.r = true;
        this.n = true;
        q42Var2.setSectionsType(2);
        q42Var2.setVerticalScrollBarEnabled(false);
        y32 y32Var = new y32(this, ol.M(56.0f) + this.d.T.c, q42Var2, (byte) 1);
        this.Q = y32Var;
        q42Var2.setLayoutManager(y32Var);
        q42Var2.setClipToPadding(false);
        q42Var2.setAdapter(this.M);
        addView(q42Var2, tye.c(-1.0f, -1));
        this.P = new b52(this, context);
        q42Var2.setOnScrollListener(new y(this, (byte) 20));
        q42Var2.setOnItemClickListener(new ac9(this) {
            public final c52 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i5, View view) {
                kk4 kk4Var;
                byte b = r2;
                c52 c52Var = this.b;
                switch (b) {
                    case 0:
                        c52Var.e0(i5, view);
                        return;
                    default:
                        mk4 mk4Var = c52Var.T;
                        mk4Var.M0(true);
                        b52 b52Var = c52Var.P;
                        ArrayList arrayList = mk4Var.f3;
                        if (arrayList.isEmpty()) {
                            kk4Var = mk4.k3[i5];
                        } else {
                            kk4Var = (kk4) arrayList.get(i5);
                        }
                        w22 w22Var2 = b52Var.Y.d;
                        ArrayList arrayList2 = b52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (kk4Var.b((kk4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(kk4Var);
                        w22Var2.h2.setSearchFilter(kk4Var);
                        w22Var2.h2.setSearchFieldText("");
                        b52Var.a0(null, null, true);
                        return;
                }
            }
        });
        q42Var2.setOnItemLongClickListener(new re1(this, (byte) 16));
        mk4 mk4Var = new mk4(context, stbVar);
        this.T = mk4Var;
        mk4Var.setOnItemClickListener(new ac9(this) {
            public final c52 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i5, View view) {
                kk4 kk4Var;
                byte b = r2;
                c52 c52Var = this.b;
                switch (b) {
                    case 0:
                        c52Var.e0(i5, view);
                        return;
                    default:
                        mk4 mk4Var2 = c52Var.T;
                        mk4Var2.M0(true);
                        b52 b52Var = c52Var.P;
                        ArrayList arrayList = mk4Var2.f3;
                        if (arrayList.isEmpty()) {
                            kk4Var = mk4.k3[i5];
                        } else {
                            kk4Var = (kk4) arrayList.get(i5);
                        }
                        w22 w22Var2 = b52Var.Y.d;
                        ArrayList arrayList2 = b52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (kk4Var.b((kk4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(kk4Var);
                        w22Var2.h2.setSearchFilter(kk4Var);
                        w22Var2.h2.setSearchFieldText("");
                        b52Var.a0(null, null, true);
                        return;
                }
            }
        });
        vub.h(xtb.h5, stbVar, mk4Var);
        addView(mk4Var, tye.e(-1, 44, 48));
        mk4Var.setTranslationY(-ol.M(44.0f));
        mk4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        q42 q42Var = this.K;
        View childAt = q42Var.getChildAt(0);
        pd9 H = q42Var.H(childAt);
        int i = -q42Var.getPaddingTop();
        if (H != null && H.b() == 0) {
            return childAt.getTop() + i;
        }
        return i;
    }

    @Override
    public final void J(int i) {
        int i2;
        if (i == 6) {
            mka.H0 = !mka.H0;
            SharedPreferences.Editor edit = zg7.e1().edit();
            edit.putBoolean("sortFilesByName", mka.H0);
            edit.apply();
            this.q0 = mka.H0;
            u42 u42Var = this.M;
            Collections.sort((ArrayList) u42Var.h, new m42(this, (byte) 1));
            if (this.d0 != null) {
                Collections.sort(u42Var.e, new m42(this, (byte) 0));
            }
            u42Var.f();
            if (this.q0) {
                i2 = 2131232110;
            } else {
                i2 = 2131232109;
            }
            this.S.setIcon(i2);
        }
    }

    @Override
    public final void N(int i, int i2) {
        boolean z;
        int M;
        int i3;
        w22 w22Var = this.d;
        bra braVar = w22Var.h2;
        f22 f22Var = w22Var.y2;
        if (!braVar.N && f22Var.R() <= ol.M(20.0f)) {
            z = false;
        } else {
            z = true;
        }
        w22Var.J = !z;
        if (!z && f22Var.R() <= ol.M(20.0f)) {
            if (w22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - ol.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        } else {
            M = ol.M(56.0f);
        }
        this.K.x1(0, M + w22Var.T.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.T.getLayoutParams()).topMargin = w22Var.N0() + w22Var.T.c;
    }

    @Override
    public final void O() {
        u42 u42Var = this.M;
        if (u42Var != null) {
            u42Var.f();
        }
        b52 b52Var = this.P;
        if (b52Var != null) {
            b52Var.f();
        }
    }

    @Override
    public final void T(k22 k22Var) {
        this.g0.clear();
        this.i0.clear();
        this.P.S.clear();
        this.h0.clear();
        this.M.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(pf6.M0(2131745372, null));
        this.Q.g1(0, 0);
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.g0.size();
        HashMap hashMap = this.i0;
        if ((size == 0 && hashMap.size() == 0) || this.f0 == null || this.W) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        for (mj4 mj4Var : hashMap.keySet()) {
            arrayList.add((t87) hashMap.get(mj4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.h0);
        w22 w22Var = this.d;
        CharSequence[] charSequenceArr = {w22Var.j0().getText()};
        final ArrayList Y = hw6.d0(w22Var.N2).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return qj.Y(w22Var.N2, w22Var.k0(), w22Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new qic() {
            @Override
            public final void a(Object obj) {
                c52 c52Var = c52.this;
                c52Var.W = true;
                c52Var.f0.l(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                c52Var.d.W(true);
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final void c0(File file) {
        String str;
        File[] listFiles = file.listFiles();
        File k = qe4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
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
                    v42Var.c = ol.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        v42Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.M.h).add(v42Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(qe4.E(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && hs9.i.contains(mimeTypeFromExtension)) {
            if (file.length() > zg7.s1(ygc.t0).l4.a1.f()) {
                new b41(this.d.b, null).u(pf6.a0("TooLargeError", null, 2131743682, new Object[0]), pf6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(zg7.s1(ygc.t0).l4.a1.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= zg7.s1(ygc.t0).l4.b1.f() * 1000) {
                return true;
            }
            new b41(this.d.b, null).u(pf6.a0("TooLongError", null, 2131743681, new Object[0]), pf6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(zg7.s1(ygc.t0).l4.b1.f())), null).j();
            return false;
        }
        new b41(this.d.b, null).u(pf6.a0("InvalidFormatError", null, 2131748927, new Object[0]), pf6.M0(2131751060, null), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        boolean z;
        bw1 bw1Var;
        boolean z2;
        int i2;
        sc9 adapter = this.K.getAdapter();
        u42 u42Var = this.M;
        if (adapter == u42Var) {
            O = u42Var.E(i);
        } else {
            b52 b52Var = this.P;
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
            ex4 ex4Var = null;
            if (!d21.b && (((i2 = v42Var.a) == 2131231079 || i2 == 2131231077) && !z)) {
                w22 w22Var = this.d;
                f22 f22Var = w22Var.y2;
                stb stbVar = w22Var.a;
                int i3 = w22Var.N2;
                if (w22Var.L2 != null && w22Var.L0 - w22Var.M0 < 0) {
                    if (!zg7.s1(i3).L3() && zg7.s1(i3).l4.q1.f() > w22Var.M0) {
                        new b41(f22Var, stbVar).f(zg7.s1(i3).l4.q1.f(), new sr0(w22Var, (byte) 8)).j();
                        return;
                    } else {
                        utb.x(null, 2131743681, new b41(f22Var, stbVar), stbVar);
                        return;
                    }
                }
                this.f0.z();
                return;
            } else if (file == null) {
                int i4 = v42Var.a;
                if (i4 == 2131231076) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    e eVar = this.d.k1;
                    if (eVar instanceof bw1) {
                        bw1Var = (bw1) eVar;
                    } else {
                        bw1Var = null;
                    }
                    qp qpVar = new qp((byte) 4);
                    if (ix4.n != null) {
                        ex4Var = ix4.n.d;
                    }
                    qpVar.q(ex4Var, new k32((byte) 5));
                    bs6 bs6Var = (bs6) qpVar.f;
                    if (bw1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ke8 ke8Var = new ke8(0, bs6Var, hashMap, arrayList, 0, z2, bw1Var, false);
                    ke8Var.m0 = true;
                    ke8Var.t0 = new o17(this, hashMap, arrayList);
                    ke8Var.k0(this.k0, false);
                    e eVar2 = this.d.k1;
                    if (eVar2 != null) {
                        eVar2.presentFragment(ke8Var);
                    } else {
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            Q.presentFragment(ke8Var);
                        }
                    }
                    this.d.W(true);
                    return;
                } else if (i4 == 2131231078) {
                    s42 s42Var = this.f0;
                    if (s42Var != null) {
                        s42Var.T();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    i0();
                    t42 t42Var = (t42) jg4.l(1, this.M.f);
                    setHeaderTitle(t42Var.b);
                    File file2 = t42Var.a;
                    if (file2 != null) {
                        f0(file2);
                    } else {
                        g0();
                    }
                    n0();
                    this.Q.g1(0, topForScroll);
                    j0(2);
                    return;
                }
            } else if (file.isDirectory()) {
                ?? obj = new Object();
                View childAt = this.K.getChildAt(0);
                pd9 H = this.K.H(childAt);
                if (H != null) {
                    H.b();
                    childAt.getTop();
                    obj.a = this.d0;
                    if (getHeaderTitle() != null) {
                        str = getHeaderTitle().toString();
                    }
                    obj.b = str;
                    i0();
                    this.M.f.add(obj);
                    if (!f0(file)) {
                        this.M.f.remove((Object) obj);
                        return;
                    }
                    j0(1);
                    setHeaderTitle(v42Var.b);
                    return;
                }
                return;
            } else {
                h0(view, v42Var);
                return;
            }
        }
        h0(view, O);
    }

    public final boolean f0(File file) {
        File file2;
        u42 u42Var;
        String str;
        this.c0 = false;
        boolean canRead = file.canRead();
        q42 q42Var = this.K;
        String str2 = null;
        u42 u42Var2 = this.M;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.d0 = file;
                u42Var2.e.clear();
                Environment.getExternalStorageState();
                ol.y(q42Var);
                this.j0 = true;
                u42Var2.f();
                return true;
            }
            k0(pf6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(pf6.M0(2131743520, null));
                return false;
            }
            this.d0 = file;
            ArrayList arrayList = u42Var2.e;
            ArrayList arrayList2 = u42Var2.f;
            ArrayList arrayList3 = u42Var2.e;
            arrayList.clear();
            File k = qe4.k(6);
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
                        v42Var.a = 2131231075;
                        v42Var.c = pf6.M0(2131750637, str2);
                        u42Var = u42Var2;
                    } else {
                        this.c0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        v42Var.d = str;
                        u42Var = u42Var2;
                        v42Var.c = ol.j0(file3.length(), false, false);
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
                File file4 = ((t42) z00.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    v42Var2.c = pf6.M0(2131750637, null);
                } else {
                    v42Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                v42Var2.c = pf6.M0(2131750637, null);
            }
            v42Var2.a = 2131231075;
            v42Var2.f = file2;
            arrayList3.add(0, v42Var2);
            if (this.d0 != null) {
                Collections.sort(u42Var3.e, new m42(this, (byte) 0));
            }
            n0();
            ol.y(q42Var);
            this.j0 = true;
            int topForScroll = getTopForScroll();
            u42Var3.f();
            this.Q.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            k0(e.getLocalizedMessage());
            return false;
        }
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c52.g0():void");
    }

    @Override
    public int getButtonsHideOffset() {
        return ol.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        q42 q42Var = this.K;
        if (q42Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = q42Var.getChildAt(0);
        wb9 wb9Var = (wb9) q42Var.H(childAt);
        int y = ((((int) childAt.getY()) - this.d.T.c) - ol.M(4.0f)) - ol.M(8.0f);
        if (y > 0 && wb9Var != null && wb9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || wb9Var == null || wb9Var.b() != 0) {
            y = i;
        }
        return ol.M(13.0f) + y;
    }

    @Override
    public int getFirstOffset() {
        return ol.M(5.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return this.i0.size() + this.g0.size();
    }

    @Override
    public ArrayList<xub> getThemeDescriptions() {
        ArrayList<xub> arrayList = new ArrayList<>();
        arrayList.add(new xub(this.R.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.j5));
        int i = xtb.A5;
        q42 q42Var = this.K;
        arrayList.add(new xub(q42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(q42Var, 32, new Class[]{fia.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.b7));
        arrayList.add(new xub(q42Var, 48, new Class[]{fia.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.a7));
        arrayList.add(new xub(q42Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.i6));
        arrayList.add(new xub(q42Var, 0, new Class[]{View.class}, xtb.j0, (Drawable[]) null, (wub) null, xtb.d7));
        arrayList.add(new xub(q42Var, 4, new Class[]{oka.class}, new String[]{"nameTextView"}, (Drawable[]) null, (wub) null, xtb.G6));
        arrayList.add(new xub(q42Var, 4, new Class[]{oka.class}, new String[]{"dateTextView"}, (Drawable[]) null, (wub) null, xtb.A6));
        arrayList.add(new xub(q42Var, 8192, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.i7));
        arrayList.add(new xub(q42Var, 16384, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.k7));
        arrayList.add(new xub(q42Var, 8, new Class[]{oka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (wub) null, xtb.qj));
        arrayList.add(new xub(q42Var, 40, new Class[]{oka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (wub) null, xtb.rj));
        arrayList.add(new xub(q42Var, 4, new Class[]{oka.class}, new String[]{"extTextView"}, (Drawable[]) null, (wub) null, xtb.sj));
        return arrayList;
    }

    public final boolean h0(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c52.h0(android.view.View, java.lang.Object):boolean");
    }

    @Override
    public final void i() {
        ira iraVar = this.R;
        if (iraVar != null) {
            try {
                if (iraVar.getSearchField() != null) {
                    iraVar.getSearchField().setCursorColor(xtb.v0(xtb.j5, this.c));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        u42 u42Var = this.N;
        u42Var.f.clear();
        ArrayList arrayList = u42Var.f;
        u42 u42Var2 = this.M;
        arrayList.addAll(u42Var2.f);
        ArrayList arrayList2 = u42Var.e;
        arrayList2.clear();
        arrayList2.addAll(u42Var2.e);
        ArrayList arrayList3 = (ArrayList) u42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) u42Var2.h);
        u42Var.f();
        q42 q42Var = this.L;
        q42Var.setVisibility(0);
        q42 q42Var2 = this.K;
        q42Var.setPadding(q42Var2.getPaddingLeft(), q42Var2.getPaddingTop(), q42Var2.getPaddingRight(), q42Var2.getPaddingBottom());
        y32 y32Var = this.Q;
        int K0 = y32Var.K0();
        if (K0 >= 0 && (m = y32Var.m(K0)) != null) {
            this.O.g1(K0, m.getTop() - q42Var.getPaddingTop());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        q42 q42Var = this.L;
        int indexOfChild = indexOfChild(q42Var);
        q42 q42Var2 = this.K;
        if (indexOfChild < indexOfChild(q42Var2)) {
            arrayList.add(q42Var);
            arrayList.add(q42Var2);
            return;
        }
        arrayList.add(q42Var2);
        arrayList.add(q42Var);
    }

    public final void j0(final int i) {
        q42 q42Var;
        final float M;
        ValueAnimator ofFloat;
        ValueAnimator valueAnimator = this.t0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.J = i;
        int i2 = 0;
        while (true) {
            int childCount = getChildCount();
            q42Var = this.K;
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
        q42 q42Var2 = this.L;
        if (i == 1) {
            M = ol.M(150.0f);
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
            this.t0 = ofFloat;
        } else {
            M = ol.M(150.0f);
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
            this.t0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                c52 c52Var = c52.this;
                q42 q42Var3 = c52Var.K;
                q42 q42Var4 = c52Var.L;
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
        this.t0.addListener(new z81(this, (byte) 16));
        ValueAnimator valueAnimator2 = this.t0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.t0.setInterpolator(j63.f);
        this.t0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = pf6.M0(2131689472, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = str;
        z00.u(null, 2131747545, alertDialog$Builder, null);
    }

    public final void l0() {
        sc9 adapter = this.K.getAdapter();
        int i = 0;
        boolean z = true;
        b52 b52Var = this.P;
        if (adapter != b52Var ? this.M.b() != 1 : !(b52Var.s.isEmpty() && b52Var.Q.isEmpty())) {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.a0.setVisibility(i);
        m0();
    }

    public final void m0() {
        View childAt;
        p42 p42Var = this.a0;
        if (p42Var.getVisibility() != 0 || (childAt = this.K.getChildAt(0)) == null) {
            return;
        }
        float translationY = p42Var.getTranslationY();
        this.b0 = (childAt.getTop() + (p42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        p42Var.setTranslationY(translationY);
    }

    public final void n0() {
        int i;
        ira iraVar = this.R;
        if (iraVar != null && !iraVar.w()) {
            if (this.u0 && (this.c0 || this.M.f.isEmpty())) {
                i = 0;
            } else {
                i = 8;
            }
            iraVar.setVisibility(i);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    @Override
    public final int q() {
        return 1;
    }

    @Override
    public final boolean r() {
        u42 u42Var = this.M;
        if (u42Var.f.size() <= 0) {
            return false;
        }
        i0();
        t42 t42Var = (t42) jg4.l(1, u42Var.f);
        setHeaderTitle(t42Var.b);
        int topForScroll = getTopForScroll();
        File file = t42Var.a;
        if (file != null) {
            f0(file);
        } else {
            g0();
        }
        n0();
        this.Q.g1(0, topForScroll);
        j0(2);
        return true;
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.l0 = z;
    }

    public void setDelegate(s42 s42Var) {
        this.f0 = s42Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.k0 = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override
    public final void v() {
        try {
            if (this.e0) {
                a.b.unregisterReceiver(this.s0);
                this.e0 = false;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        this.d.h2.w(true);
        hra E = this.d.h2.E();
        E.removeView(this.S);
        E.removeView(this.R);
    }

    @Override
    public final void z(boolean z) {
        int i;
        this.u0 = z;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.S.setVisibility(i);
        if (z) {
            n0();
        } else {
            this.R.setVisibility(8);
        }
    }
}
