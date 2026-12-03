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
public final class d52 extends l22 {
    public byte J;
    public final r42 K;
    public final r42 L;
    public final v42 M;
    public final v42 N;
    public final mg4 O;
    public final c52 P;
    public final z32 Q;
    public final ira R;
    public final ira S;
    public final mk4 T;
    public AnimatorSet U;
    public final mn4 V;
    public boolean W;
    public final q42 a0;
    public float b0;
    public boolean c0;
    public File d0;
    public boolean e0;
    public t42 f0;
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
    public final ik s0;
    public ValueAnimator t0;
    public boolean u0;

    public d52(int i, x22 x22Var, stb stbVar, Context context) {
        super(x22Var, stbVar, context);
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
        this.s0 = new ik(this, (byte) 3);
        v42 v42Var = new v42(this, context);
        this.M = v42Var;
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
                            if (j <= ah7.s1(ygc.t0).n4.c1.f() * 1000) {
                                try {
                                    if (j2 <= ah7.s1(ygc.t0).n4.b1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        w42 w42Var = new w42();
                                        w42Var.b = file.getName();
                                        w42Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        if (split.length > 1) {
                                            str = split[split.length - 1];
                                        } else {
                                            str = "?";
                                        }
                                        w42Var.d = str;
                                        w42Var.c = pl.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            w42Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.M.h).add(w42Var);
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
                Collections.sort((ArrayList) v42Var.h, new n42(this, (byte) 1));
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
        hra C = this.d.h2.C();
        ira a = C.a(0, 2131232506);
        a.N();
        a.E0 = new p20(this, (byte) 2);
        this.R = a;
        a.setSearchFieldHint(qf6.M0(2131745548, null));
        a.setContentDescription(qf6.M0(2131745548, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i4 = wtb.j5;
        uub.X(searchField, i4, stbVar);
        uub.v(searchField, i4, stbVar);
        uub.D(searchField, wtb.Me, stbVar);
        if (this.q0) {
            i2 = 2131232110;
        } else {
            i2 = 2131232109;
        }
        ira a2 = C.a(6, i2);
        this.S = a2;
        a2.setContentDescription(qf6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        mn4 mn4Var = new mn4(context, stbVar);
        this.V = mn4Var;
        addView(mn4Var);
        q42 q42Var = new q42(this, context, mn4Var, stbVar);
        this.a0 = q42Var;
        addView(q42Var, sye.c(-1.0f, -1));
        q42Var.setVisibility(8);
        q42Var.setOnTouchListener(new e12((byte) 1));
        r42 r42Var = new r42(this, context, stbVar, (byte) 0);
        this.L = r42Var;
        r42Var.setSectionsType(2);
        r42Var.setVerticalScrollBarEnabled(false);
        mg4 mg4Var = new mg4(pl.M(56.0f), 0, r42Var);
        this.O = mg4Var;
        r42Var.setLayoutManager(mg4Var);
        r42Var.setClipToPadding(false);
        v42 v42Var2 = new v42(this, context);
        this.N = v42Var2;
        r42Var.setAdapter(v42Var2);
        addView(r42Var, sye.c(-1.0f, -1));
        r42Var.setVisibility(8);
        r42 r42Var2 = new r42(this, context, stbVar, (byte) 1);
        this.K = r42Var2;
        r42Var2.y1();
        setBlur3Capture(r42Var2);
        this.r = true;
        this.n = true;
        r42Var2.setSectionsType(2);
        r42Var2.setVerticalScrollBarEnabled(false);
        z32 z32Var = new z32(this, pl.M(56.0f) + this.d.T.c, r42Var2, (byte) 1);
        this.Q = z32Var;
        r42Var2.setLayoutManager(z32Var);
        r42Var2.setClipToPadding(false);
        r42Var2.setAdapter(this.M);
        addView(r42Var2, sye.c(-1.0f, -1));
        this.P = new c52(this, context);
        r42Var2.setOnScrollListener(new y(this, (byte) 20));
        r42Var2.setOnItemClickListener(new ac9(this) {
            public final d52 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i5, View view) {
                kk4 kk4Var;
                byte b = r2;
                d52 d52Var = this.b;
                switch (b) {
                    case 0:
                        d52Var.e0(i5, view);
                        return;
                    default:
                        mk4 mk4Var = d52Var.T;
                        mk4Var.M0(true);
                        c52 c52Var = d52Var.P;
                        ArrayList arrayList = mk4Var.f3;
                        if (arrayList.isEmpty()) {
                            kk4Var = mk4.k3[i5];
                        } else {
                            kk4Var = (kk4) arrayList.get(i5);
                        }
                        x22 x22Var2 = c52Var.Y.d;
                        ArrayList arrayList2 = c52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (kk4Var.b((kk4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(kk4Var);
                        x22Var2.h2.setSearchFilter(kk4Var);
                        x22Var2.h2.setSearchFieldText("");
                        c52Var.a0(null, null, true);
                        return;
                }
            }
        });
        r42Var2.setOnItemLongClickListener(new se1(this, (byte) 16));
        mk4 mk4Var = new mk4(context, stbVar);
        this.T = mk4Var;
        mk4Var.setOnItemClickListener(new ac9(this) {
            public final d52 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i5, View view) {
                kk4 kk4Var;
                byte b = r2;
                d52 d52Var = this.b;
                switch (b) {
                    case 0:
                        d52Var.e0(i5, view);
                        return;
                    default:
                        mk4 mk4Var2 = d52Var.T;
                        mk4Var2.M0(true);
                        c52 c52Var = d52Var.P;
                        ArrayList arrayList = mk4Var2.f3;
                        if (arrayList.isEmpty()) {
                            kk4Var = mk4.k3[i5];
                        } else {
                            kk4Var = (kk4) arrayList.get(i5);
                        }
                        x22 x22Var2 = c52Var.Y.d;
                        ArrayList arrayList2 = c52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (kk4Var.b((kk4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(kk4Var);
                        x22Var2.h2.setSearchFilter(kk4Var);
                        x22Var2.h2.setSearchFieldText("");
                        c52Var.a0(null, null, true);
                        return;
                }
            }
        });
        uub.h(wtb.h5, stbVar, mk4Var);
        addView(mk4Var, sye.e(-1, 44, 48));
        mk4Var.setTranslationY(-pl.M(44.0f));
        mk4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        r42 r42Var = this.K;
        View childAt = r42Var.getChildAt(0);
        pd9 H = r42Var.H(childAt);
        int i = -r42Var.getPaddingTop();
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
            SharedPreferences.Editor edit = ah7.e1().edit();
            edit.putBoolean("sortFilesByName", mka.H0);
            edit.apply();
            this.q0 = mka.H0;
            v42 v42Var = this.M;
            Collections.sort((ArrayList) v42Var.h, new n42(this, (byte) 1));
            if (this.d0 != null) {
                Collections.sort(v42Var.e, new n42(this, (byte) 0));
            }
            v42Var.f();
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
        x22 x22Var = this.d;
        bra braVar = x22Var.h2;
        g22 g22Var = x22Var.y2;
        if (!braVar.N && g22Var.R() <= pl.M(20.0f)) {
            z = false;
        } else {
            z = true;
        }
        x22Var.J = !z;
        if (!z && g22Var.R() <= pl.M(20.0f)) {
            if (x22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - pl.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        } else {
            M = pl.M(56.0f);
        }
        this.K.x1(0, M + x22Var.T.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.T.getLayoutParams()).topMargin = x22Var.N0() + x22Var.T.c;
    }

    @Override
    public final void O() {
        v42 v42Var = this.M;
        if (v42Var != null) {
            v42Var.f();
        }
        c52 c52Var = this.P;
        if (c52Var != null) {
            c52Var.f();
        }
    }

    @Override
    public final void T(l22 l22Var) {
        this.g0.clear();
        this.i0.clear();
        this.P.S.clear();
        this.h0.clear();
        this.M.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(qf6.M0(2131745369, null));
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
            arrayList.add((u87) hashMap.get(mj4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.h0);
        x22 x22Var = this.d;
        CharSequence[] charSequenceArr = {x22Var.j0().getText()};
        final ArrayList Y = iw6.d0(x22Var.N2).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return rj.Y(x22Var.N2, x22Var.k0(), x22Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new qic() {
            @Override
            public final void a(Object obj) {
                d52 d52Var = d52.this;
                d52Var.W = true;
                d52Var.f0.l(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                d52Var.d.W(true);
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
                    w42 w42Var = new w42();
                    w42Var.b = file2.getName();
                    w42Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    if (split.length > 1) {
                        str = split[split.length - 1];
                    } else {
                        str = "?";
                    }
                    w42Var.d = str;
                    w42Var.c = pl.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        w42Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.M.h).add(w42Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(qe4.E(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && hs9.i.contains(mimeTypeFromExtension)) {
            if (file.length() > ah7.s1(ygc.t0).n4.b1.f()) {
                new c41(this.d.b, null).u(qf6.a0("TooLargeError", null, 2131743679, new Object[0]), qf6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(ah7.s1(ygc.t0).n4.b1.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= ah7.s1(ygc.t0).n4.c1.f() * 1000) {
                return true;
            }
            new c41(this.d.b, null).u(qf6.a0("TooLongError", null, 2131743678, new Object[0]), qf6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(ah7.s1(ygc.t0).n4.c1.f())), null).j();
            return false;
        }
        new c41(this.d.b, null).u(qf6.a0("InvalidFormatError", null, 2131748927, new Object[0]), qf6.M0(2131751060, null), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        boolean z;
        cw1 cw1Var;
        boolean z2;
        int i2;
        sc9 adapter = this.K.getAdapter();
        v42 v42Var = this.M;
        if (adapter == v42Var) {
            O = v42Var.E(i);
        } else {
            c52 c52Var = this.P;
            O = c52Var.O(c52Var.S(i), c52Var.Q(i));
        }
        if (O instanceof w42) {
            w42 w42Var = (w42) O;
            File file = w42Var.f;
            if (Build.VERSION.SDK_INT >= 30) {
                z = Environment.isExternalStorageManager();
            } else {
                z = false;
            }
            String str = null;
            fx4 fx4Var = null;
            if (!e21.b && (((i2 = w42Var.a) == 2131231079 || i2 == 2131231077) && !z)) {
                x22 x22Var = this.d;
                g22 g22Var = x22Var.y2;
                stb stbVar = x22Var.a;
                int i3 = x22Var.N2;
                if (x22Var.L2 != null && x22Var.L0 - x22Var.M0 < 0) {
                    if (!ah7.s1(i3).N3() && ah7.s1(i3).n4.r1.f() > x22Var.M0) {
                        new c41(g22Var, stbVar).f(ah7.s1(i3).n4.r1.f(), new tr0(x22Var, (byte) 8)).j();
                        return;
                    } else {
                        zzb.x(null, 2131743678, new c41(g22Var, stbVar), stbVar);
                        return;
                    }
                }
                this.f0.z();
                return;
            } else if (file == null) {
                int i4 = w42Var.a;
                if (i4 == 2131231076) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    e eVar = this.d.k1;
                    if (eVar instanceof cw1) {
                        cw1Var = (cw1) eVar;
                    } else {
                        cw1Var = null;
                    }
                    rp rpVar = new rp((byte) 4);
                    if (jx4.n != null) {
                        fx4Var = jx4.n.d;
                    }
                    rpVar.q(fx4Var, new l32((byte) 5));
                    cs6 cs6Var = (cs6) rpVar.f;
                    if (cw1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ke8 ke8Var = new ke8(0, cs6Var, hashMap, arrayList, 0, z2, cw1Var, false);
                    ke8Var.m0 = true;
                    ke8Var.t0 = new p17(this, hashMap, arrayList);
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
                    t42 t42Var = this.f0;
                    if (t42Var != null) {
                        t42Var.T();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    i0();
                    u42 u42Var = (u42) en4.l(1, this.M.f);
                    setHeaderTitle(u42Var.b);
                    File file2 = u42Var.a;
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
                    setHeaderTitle(w42Var.b);
                    return;
                }
                return;
            } else {
                h0(view, w42Var);
                return;
            }
        }
        h0(view, O);
    }

    public final boolean f0(File file) {
        File file2;
        v42 v42Var;
        String str;
        this.c0 = false;
        boolean canRead = file.canRead();
        r42 r42Var = this.K;
        String str2 = null;
        v42 v42Var2 = this.M;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.d0 = file;
                v42Var2.e.clear();
                Environment.getExternalStorageState();
                pl.y(r42Var);
                this.j0 = true;
                v42Var2.f();
                return true;
            }
            k0(qf6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(qf6.M0(2131743517, null));
                return false;
            }
            this.d0 = file;
            ArrayList arrayList = v42Var2.e;
            ArrayList arrayList2 = v42Var2.f;
            ArrayList arrayList3 = v42Var2.e;
            arrayList.clear();
            File k = qe4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    v42Var = v42Var2;
                } else {
                    w42 w42Var = new w42();
                    w42Var.b = file3.getName();
                    w42Var.f = file3;
                    if (file3.isDirectory()) {
                        w42Var.a = 2131231075;
                        w42Var.c = qf6.M0(2131750637, str2);
                        v42Var = v42Var2;
                    } else {
                        this.c0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        w42Var.d = str;
                        v42Var = v42Var2;
                        w42Var.c = pl.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            w42Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(w42Var);
                }
                i++;
                v42Var2 = v42Var;
                str2 = null;
            }
            v42 v42Var3 = v42Var2;
            w42 w42Var2 = new w42();
            w42Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((u42) a10.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    w42Var2.c = qf6.M0(2131750637, null);
                } else {
                    w42Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                w42Var2.c = qf6.M0(2131750637, null);
            }
            w42Var2.a = 2131231075;
            w42Var2.f = file2;
            arrayList3.add(0, w42Var2);
            if (this.d0 != null) {
                Collections.sort(v42Var3.e, new n42(this, (byte) 0));
            }
            n0();
            pl.y(r42Var);
            this.j0 = true;
            int topForScroll = getTopForScroll();
            v42Var3.f();
            this.Q.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            k0(e.getLocalizedMessage());
            return false;
        }
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d52.g0():void");
    }

    @Override
    public int getButtonsHideOffset() {
        return pl.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        r42 r42Var = this.K;
        if (r42Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = r42Var.getChildAt(0);
        wb9 wb9Var = (wb9) r42Var.H(childAt);
        int y = ((((int) childAt.getY()) - this.d.T.c) - pl.M(4.0f)) - pl.M(8.0f);
        if (y > 0 && wb9Var != null && wb9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || wb9Var == null || wb9Var.b() != 0) {
            y = i;
        }
        return pl.M(13.0f) + y;
    }

    @Override
    public int getFirstOffset() {
        return pl.M(5.0f) + getListTopPadding();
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
    public ArrayList<wub> getThemeDescriptions() {
        ArrayList<wub> arrayList = new ArrayList<>();
        arrayList.add(new wub(this.R.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.j5));
        int i = wtb.A5;
        r42 r42Var = this.K;
        arrayList.add(new wub(r42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(r42Var, 32, new Class[]{fia.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.b7));
        arrayList.add(new wub(r42Var, 48, new Class[]{fia.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.a7));
        arrayList.add(new wub(r42Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.i6));
        arrayList.add(new wub(r42Var, 0, new Class[]{View.class}, wtb.j0, (Drawable[]) null, (vub) null, wtb.d7));
        arrayList.add(new wub(r42Var, 4, new Class[]{oka.class}, new String[]{"nameTextView"}, (Drawable[]) null, (vub) null, wtb.G6));
        arrayList.add(new wub(r42Var, 4, new Class[]{oka.class}, new String[]{"dateTextView"}, (Drawable[]) null, (vub) null, wtb.A6));
        arrayList.add(new wub(r42Var, 8192, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.i7));
        arrayList.add(new wub(r42Var, 16384, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.k7));
        arrayList.add(new wub(r42Var, 8, new Class[]{oka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (vub) null, wtb.qj));
        arrayList.add(new wub(r42Var, 40, new Class[]{oka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (vub) null, wtb.rj));
        arrayList.add(new wub(r42Var, 4, new Class[]{oka.class}, new String[]{"extTextView"}, (Drawable[]) null, (vub) null, wtb.sj));
        return arrayList;
    }

    public final boolean h0(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d52.h0(android.view.View, java.lang.Object):boolean");
    }

    @Override
    public final void i() {
        ira iraVar = this.R;
        if (iraVar != null) {
            try {
                if (iraVar.getSearchField() != null) {
                    iraVar.getSearchField().setCursorColor(wtb.v0(wtb.j5, this.c));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        v42 v42Var = this.N;
        v42Var.f.clear();
        ArrayList arrayList = v42Var.f;
        v42 v42Var2 = this.M;
        arrayList.addAll(v42Var2.f);
        ArrayList arrayList2 = v42Var.e;
        arrayList2.clear();
        arrayList2.addAll(v42Var2.e);
        ArrayList arrayList3 = (ArrayList) v42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) v42Var2.h);
        v42Var.f();
        r42 r42Var = this.L;
        r42Var.setVisibility(0);
        r42 r42Var2 = this.K;
        r42Var.setPadding(r42Var2.getPaddingLeft(), r42Var2.getPaddingTop(), r42Var2.getPaddingRight(), r42Var2.getPaddingBottom());
        z32 z32Var = this.Q;
        int K0 = z32Var.K0();
        if (K0 >= 0 && (m = z32Var.m(K0)) != null) {
            this.O.g1(K0, m.getTop() - r42Var.getPaddingTop());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        r42 r42Var = this.L;
        int indexOfChild = indexOfChild(r42Var);
        r42 r42Var2 = this.K;
        if (indexOfChild < indexOfChild(r42Var2)) {
            arrayList.add(r42Var);
            arrayList.add(r42Var2);
            return;
        }
        arrayList.add(r42Var2);
        arrayList.add(r42Var);
    }

    public final void j0(final int i) {
        r42 r42Var;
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
            r42Var = this.K;
            if (i2 < childCount) {
                if (getChildAt(i2) == r42Var) {
                    break;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        r42 r42Var2 = this.L;
        if (i == 1) {
            M = pl.M(150.0f);
            r42Var2.setAlpha(1.0f);
            r42Var2.setScaleX(1.0f);
            r42Var2.setScaleY(1.0f);
            r42Var2.setTranslationX(0.0f);
            removeView(r42Var2);
            addView(r42Var2, i2);
            r42Var2.setVisibility(0);
            r42Var.setTranslationX(M);
            r42Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.t0 = ofFloat;
        } else {
            M = pl.M(150.0f);
            r42Var.setAlpha(0.0f);
            r42Var.setScaleX(0.95f);
            r42Var.setScaleY(0.95f);
            r42Var2.setScaleX(1.0f);
            r42Var2.setScaleY(1.0f);
            r42Var2.setTranslationX(0.0f);
            r42Var2.setAlpha(1.0f);
            removeView(r42Var2);
            addView(r42Var2, i2 + 1);
            r42Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.t0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                d52 d52Var = d52.this;
                r42 r42Var3 = d52Var.K;
                r42 r42Var4 = d52Var.L;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    r42Var3.setTranslationX(f);
                    r42Var3.setAlpha(1.0f - floatValue);
                    r42Var3.invalidate();
                    r42Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    r42Var4.setScaleX(f2);
                    r42Var4.setScaleY(f2);
                    return;
                }
                r42Var4.setTranslationX(f);
                r42Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                r42Var4.invalidate();
                r42Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                r42Var3.setScaleX(f3);
                r42Var3.setScaleY(f3);
                r42Var4.invalidate();
            }
        });
        this.t0.addListener(new a91(this, (byte) 16));
        ValueAnimator valueAnimator2 = this.t0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.t0.setInterpolator(k63.f);
        this.t0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = qf6.M0(2131689472, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = str;
        a10.u(null, 2131747545, alertDialog$Builder, null);
    }

    public final void l0() {
        sc9 adapter = this.K.getAdapter();
        int i = 0;
        boolean z = true;
        c52 c52Var = this.P;
        if (adapter != c52Var ? this.M.b() != 1 : !(c52Var.s.isEmpty() && c52Var.Q.isEmpty())) {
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
        q42 q42Var = this.a0;
        if (q42Var.getVisibility() != 0 || (childAt = this.K.getChildAt(0)) == null) {
            return;
        }
        float translationY = q42Var.getTranslationY();
        this.b0 = (childAt.getTop() + (q42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        q42Var.setTranslationY(translationY);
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
        v42 v42Var = this.M;
        if (v42Var.f.size() <= 0) {
            return false;
        }
        i0();
        u42 u42Var = (u42) en4.l(1, v42Var.f);
        setHeaderTitle(u42Var.b);
        int topForScroll = getTopForScroll();
        File file = u42Var.a;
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

    public void setDelegate(t42 t42Var) {
        this.f0 = t42Var;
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
        hra C = this.d.h2.C();
        C.removeView(this.S);
        C.removeView(this.R);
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
