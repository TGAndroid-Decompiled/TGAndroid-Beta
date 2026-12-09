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
public final class l52 extends t22 {
    public byte J;
    public final z42 K;
    public final z42 L;
    public final d52 M;
    public final d52 N;
    public final eh4 O;
    public final k52 P;
    public final h42 Q;
    public final eua R;
    public final eua S;
    public final dl4 T;
    public AnimatorSet U;
    public final bo4 V;
    public boolean W;
    public final y42 a0;
    public float b0;
    public boolean c0;
    public File d0;
    public boolean e0;
    public b52 f0;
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
    public final uk s0;
    public ValueAnimator t0;
    public boolean u0;

    public l52(int i, f32 f32Var, iwb iwbVar, Context context) {
        super(f32Var, iwbVar, context);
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
        this.s0 = new uk(this, (byte) 3);
        d52 d52Var = new d52(this, context);
        this.M = d52Var;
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
        this.q0 = bna.H0;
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
                            if (j <= xi7.s1(njc.t0).n4.d1.f() * 1000) {
                                try {
                                    if (j2 <= xi7.s1(njc.t0).n4.c1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        e52 e52Var = new e52();
                                        e52Var.b = file.getName();
                                        e52Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        if (split.length > 1) {
                                            str = split[split.length - 1];
                                        } else {
                                            str = "?";
                                        }
                                        e52Var.d = str;
                                        e52Var.c = bm.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            e52Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.M.h).add(e52Var);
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
                    mf4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) d52Var.h, new v42(this, (byte) 1));
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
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
        dua E = this.d.h2.E();
        eua a = E.a(0, 2131232512);
        a.N();
        a.E0 = new z20(this, (byte) 2);
        this.R = a;
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        a.setContentDescription(kh6.M0(2131745500, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i4 = nwb.j5;
        lxb.X(searchField, i4, iwbVar);
        lxb.v(searchField, i4, iwbVar);
        lxb.D(searchField, nwb.Me, iwbVar);
        if (this.q0) {
            i2 = 2131232112;
        } else {
            i2 = 2131232111;
        }
        eua a2 = E.a(6, i2);
        this.S = a2;
        a2.setContentDescription(kh6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        bo4 bo4Var = new bo4(context, iwbVar);
        this.V = bo4Var;
        addView(bo4Var);
        y42 y42Var = new y42(this, context, bo4Var, iwbVar);
        this.a0 = y42Var;
        addView(y42Var, k1f.c(-1.0f, -1));
        y42Var.setVisibility(8);
        y42Var.setOnTouchListener(new m12((byte) 1));
        z42 z42Var = new z42(this, context, iwbVar, (byte) 0);
        this.L = z42Var;
        z42Var.setSectionsType(2);
        z42Var.setVerticalScrollBarEnabled(false);
        eh4 eh4Var = new eh4(bm.M(56.0f), 0, z42Var);
        this.O = eh4Var;
        z42Var.setLayoutManager(eh4Var);
        z42Var.setClipToPadding(false);
        d52 d52Var2 = new d52(this, context);
        this.N = d52Var2;
        z42Var.setAdapter(d52Var2);
        addView(z42Var, k1f.c(-1.0f, -1));
        z42Var.setVisibility(8);
        z42 z42Var2 = new z42(this, context, iwbVar, (byte) 1);
        this.K = z42Var2;
        z42Var2.y1();
        setBlur3Capture(z42Var2);
        this.r = true;
        this.n = true;
        z42Var2.setSectionsType(2);
        z42Var2.setVerticalScrollBarEnabled(false);
        h42 h42Var = new h42(this, bm.M(56.0f) + this.d.T.c, z42Var2, (byte) 1);
        this.Q = h42Var;
        z42Var2.setLayoutManager(h42Var);
        z42Var2.setClipToPadding(false);
        z42Var2.setAdapter(this.M);
        addView(z42Var2, k1f.c(-1.0f, -1));
        this.P = new k52(this, context);
        z42Var2.setOnScrollListener(new y(this, (byte) 20));
        z42Var2.setOnItemClickListener(new ve9(this) {
            public final l52 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i5, View view) {
                bl4 bl4Var;
                byte b = r2;
                l52 l52Var = this.b;
                switch (b) {
                    case 0:
                        l52Var.e0(i5, view);
                        return;
                    default:
                        dl4 dl4Var = l52Var.T;
                        dl4Var.N0(true);
                        k52 k52Var = l52Var.P;
                        ArrayList arrayList = dl4Var.g3;
                        if (arrayList.isEmpty()) {
                            bl4Var = dl4.l3[i5];
                        } else {
                            bl4Var = (bl4) arrayList.get(i5);
                        }
                        f32 f32Var2 = k52Var.Y.d;
                        ArrayList arrayList2 = k52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (bl4Var.b((bl4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(bl4Var);
                        f32Var2.h2.setSearchFilter(bl4Var);
                        f32Var2.h2.setSearchFieldText("");
                        k52Var.a0(null, null, true);
                        return;
                }
            }
        });
        z42Var2.setOnItemLongClickListener(new cf1(this, (byte) 16));
        dl4 dl4Var = new dl4(context, iwbVar);
        this.T = dl4Var;
        dl4Var.setOnItemClickListener(new ve9(this) {
            public final l52 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i5, View view) {
                bl4 bl4Var;
                byte b = r2;
                l52 l52Var = this.b;
                switch (b) {
                    case 0:
                        l52Var.e0(i5, view);
                        return;
                    default:
                        dl4 dl4Var2 = l52Var.T;
                        dl4Var2.N0(true);
                        k52 k52Var = l52Var.P;
                        ArrayList arrayList = dl4Var2.g3;
                        if (arrayList.isEmpty()) {
                            bl4Var = dl4.l3[i5];
                        } else {
                            bl4Var = (bl4) arrayList.get(i5);
                        }
                        f32 f32Var2 = k52Var.Y.d;
                        ArrayList arrayList2 = k52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (bl4Var.b((bl4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(bl4Var);
                        f32Var2.h2.setSearchFilter(bl4Var);
                        f32Var2.h2.setSearchFieldText("");
                        k52Var.a0(null, null, true);
                        return;
                }
            }
        });
        lxb.h(nwb.h5, iwbVar, dl4Var);
        addView(dl4Var, k1f.e(-1, 44, 48));
        dl4Var.setTranslationY(-bm.M(44.0f));
        dl4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        z42 z42Var = this.K;
        View childAt = z42Var.getChildAt(0);
        ig9 H = z42Var.H(childAt);
        int i = -z42Var.getPaddingTop();
        if (H != null && H.b() == 0) {
            return childAt.getTop() + i;
        }
        return i;
    }

    @Override
    public final void A(boolean z) {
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

    @Override
    public final void J(int i) {
        int i2;
        if (i == 6) {
            bna.H0 = !bna.H0;
            SharedPreferences.Editor edit = xi7.e1().edit();
            edit.putBoolean("sortFilesByName", bna.H0);
            edit.apply();
            this.q0 = bna.H0;
            d52 d52Var = this.M;
            Collections.sort((ArrayList) d52Var.h, new v42(this, (byte) 1));
            if (this.d0 != null) {
                Collections.sort(d52Var.e, new v42(this, (byte) 0));
            }
            d52Var.f();
            if (this.q0) {
                i2 = 2131232112;
            } else {
                i2 = 2131232111;
            }
            this.S.setIcon(i2);
        }
    }

    @Override
    public final void N(int i, int i2) {
        boolean z;
        int M;
        int i3;
        f32 f32Var = this.d;
        xta xtaVar = f32Var.h2;
        o22 o22Var = f32Var.y2;
        if (!xtaVar.N && o22Var.J() <= bm.M(20.0f)) {
            z = false;
        } else {
            z = true;
        }
        f32Var.J = !z;
        if (!z && o22Var.J() <= bm.M(20.0f)) {
            if (f32Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - bm.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        } else {
            M = bm.M(56.0f);
        }
        this.K.x1(0, M + f32Var.T.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.T.getLayoutParams()).topMargin = f32Var.N0() + f32Var.T.c;
    }

    @Override
    public final void O() {
        d52 d52Var = this.M;
        if (d52Var != null) {
            d52Var.f();
        }
        k52 k52Var = this.P;
        if (k52Var != null) {
            k52Var.f();
        }
    }

    @Override
    public final void T(t22 t22Var) {
        this.g0.clear();
        this.i0.clear();
        this.P.S.clear();
        this.h0.clear();
        this.M.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(kh6.M0(2131745321, null));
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
        for (ck4 ck4Var : hashMap.keySet()) {
            arrayList.add((pa7) hashMap.get(ck4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.h0);
        f32 f32Var = this.d;
        CharSequence[] charSequenceArr = {f32Var.j0().getText()};
        final ArrayList Y = dy6.d0(f32Var.N2).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return dk.Y(f32Var.N2, f32Var.k0(), f32Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new glc() {
            @Override
            public final void a(Object obj) {
                l52 l52Var = l52.this;
                l52Var.W = true;
                l52Var.f0.l(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                l52Var.d.W(true);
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
        File k = hf4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    e52 e52Var = new e52();
                    e52Var.b = file2.getName();
                    e52Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    if (split.length > 1) {
                        str = split[split.length - 1];
                    } else {
                        str = "?";
                    }
                    e52Var.d = str;
                    e52Var.c = bm.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        e52Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.M.h).add(e52Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(hf4.E(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && tu9.i.contains(mimeTypeFromExtension)) {
            if (file.length() > xi7.s1(njc.t0).n4.c1.f()) {
                new m41(this.d.b, null).u(kh6.a0("TooLargeError", null, 2131743629, new Object[0]), kh6.a0("ErrorRingtoneSizeTooBig", null, 2131751060, Integer.valueOf(xi7.s1(njc.t0).n4.c1.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= xi7.s1(njc.t0).n4.d1.f() * 1000) {
                return true;
            }
            new m41(this.d.b, null).u(kh6.a0("TooLongError", null, 2131743628, new Object[0]), kh6.a0("ErrorRingtoneDurationTooLong", null, 2131751062, Integer.valueOf(xi7.s1(njc.t0).n4.d1.f())), null).j();
            return false;
        }
        new m41(this.d.b, null).u(kh6.a0("InvalidFormatError", null, 2131748919, new Object[0]), kh6.M0(2131751061, null), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        boolean z;
        kw1 kw1Var;
        boolean z2;
        int i2;
        mf9 adapter = this.K.getAdapter();
        d52 d52Var = this.M;
        if (adapter == d52Var) {
            O = d52Var.E(i);
        } else {
            k52 k52Var = this.P;
            O = k52Var.O(k52Var.S(i), k52Var.Q(i));
        }
        if (O instanceof e52) {
            e52 e52Var = (e52) O;
            File file = e52Var.f;
            if (Build.VERSION.SDK_INT >= 30) {
                z = Environment.isExternalStorageManager();
            } else {
                z = false;
            }
            String str = null;
            xx4 xx4Var = null;
            if (!o21.b && (((i2 = e52Var.a) == 2131231079 || i2 == 2131231077) && !z)) {
                f32 f32Var = this.d;
                o22 o22Var = f32Var.y2;
                iwb iwbVar = f32Var.a;
                int i3 = f32Var.N2;
                if (f32Var.L2 != null && f32Var.L0 - f32Var.M0 < 0) {
                    if (!xi7.s1(i3).N3() && xi7.s1(i3).n4.s1.f() > f32Var.M0) {
                        new m41(o22Var, iwbVar).f(xi7.s1(i3).n4.s1.f(), new ds0(f32Var, (byte) 8)).j();
                        return;
                    } else {
                        kwb.x(null, 2131743628, new m41(o22Var, iwbVar), iwbVar);
                        return;
                    }
                }
                this.f0.A();
                return;
            } else if (file == null) {
                int i4 = e52Var.a;
                if (i4 == 2131231076) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    e eVar = this.d.k1;
                    if (eVar instanceof kw1) {
                        kw1Var = (kw1) eVar;
                    } else {
                        kw1Var = null;
                    }
                    dq dqVar = new dq((byte) 4);
                    if (by4.n != null) {
                        xx4Var = by4.n.d;
                    }
                    dqVar.q(xx4Var, new t32((byte) 5));
                    xt6 xt6Var = (xt6) dqVar.f;
                    if (kw1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    eh8 eh8Var = new eh8(0, xt6Var, hashMap, arrayList, 0, z2, kw1Var, false);
                    eh8Var.m0 = true;
                    eh8Var.t0 = new j37(this, hashMap, arrayList);
                    eh8Var.k0(this.k0, false);
                    e eVar2 = this.d.k1;
                    if (eVar2 != null) {
                        eVar2.presentFragment(eh8Var);
                    } else {
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            Q.presentFragment(eh8Var);
                        }
                    }
                    this.d.W(true);
                    return;
                } else if (i4 == 2131231078) {
                    b52 b52Var = this.f0;
                    if (b52Var != null) {
                        b52Var.T();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    i0();
                    c52 c52Var = (c52) bh4.l(1, this.M.f);
                    setHeaderTitle(c52Var.b);
                    File file2 = c52Var.a;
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
                ig9 H = this.K.H(childAt);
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
                    setHeaderTitle(e52Var.b);
                    return;
                }
                return;
            } else {
                h0(view, e52Var);
                return;
            }
        }
        h0(view, O);
    }

    public final boolean f0(File file) {
        File file2;
        d52 d52Var;
        String str;
        this.c0 = false;
        boolean canRead = file.canRead();
        z42 z42Var = this.K;
        String str2 = null;
        d52 d52Var2 = this.M;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.d0 = file;
                d52Var2.e.clear();
                Environment.getExternalStorageState();
                bm.y(z42Var);
                this.j0 = true;
                d52Var2.f();
                return true;
            }
            k0(kh6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(kh6.M0(2131743467, null));
                return false;
            }
            this.d0 = file;
            ArrayList arrayList = d52Var2.e;
            ArrayList arrayList2 = d52Var2.f;
            ArrayList arrayList3 = d52Var2.e;
            arrayList.clear();
            File k = hf4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    d52Var = d52Var2;
                } else {
                    e52 e52Var = new e52();
                    e52Var.b = file3.getName();
                    e52Var.f = file3;
                    if (file3.isDirectory()) {
                        e52Var.a = 2131231075;
                        e52Var.c = kh6.M0(2131750638, str2);
                        d52Var = d52Var2;
                    } else {
                        this.c0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        e52Var.d = str;
                        d52Var = d52Var2;
                        e52Var.c = bm.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            e52Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(e52Var);
                }
                i++;
                d52Var2 = d52Var;
                str2 = null;
            }
            d52 d52Var3 = d52Var2;
            e52 e52Var2 = new e52();
            e52Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((c52) k10.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    e52Var2.c = kh6.M0(2131750638, null);
                } else {
                    e52Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                e52Var2.c = kh6.M0(2131750638, null);
            }
            e52Var2.a = 2131231075;
            e52Var2.f = file2;
            arrayList3.add(0, e52Var2);
            if (this.d0 != null) {
                Collections.sort(d52Var3.e, new v42(this, (byte) 0));
            }
            n0();
            bm.y(z42Var);
            this.j0 = true;
            int topForScroll = getTopForScroll();
            d52Var3.f();
            this.Q.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            k0(e.getLocalizedMessage());
            return false;
        }
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l52.g0():void");
    }

    @Override
    public int getButtonsHideOffset() {
        return bm.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        z42 z42Var = this.K;
        if (z42Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = z42Var.getChildAt(0);
        re9 re9Var = (re9) z42Var.H(childAt);
        int y = ((((int) childAt.getY()) - this.d.T.c) - bm.M(4.0f)) - bm.M(8.0f);
        if (y > 0 && re9Var != null && re9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || re9Var == null || re9Var.b() != 0) {
            y = i;
        }
        return bm.M(13.0f) + y;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(5.0f) + getListTopPadding();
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
    public ArrayList<nxb> getThemeDescriptions() {
        ArrayList<nxb> arrayList = new ArrayList<>();
        arrayList.add(new nxb(this.R.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.j5));
        int i = nwb.A5;
        z42 z42Var = this.K;
        arrayList.add(new nxb(z42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(z42Var, 32, new Class[]{ska.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.b7));
        arrayList.add(new nxb(z42Var, 48, new Class[]{ska.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.a7));
        arrayList.add(new nxb(z42Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.i6));
        arrayList.add(new nxb(z42Var, 0, new Class[]{View.class}, nwb.j0, (Drawable[]) null, (mxb) null, nwb.d7));
        arrayList.add(new nxb(z42Var, 4, new Class[]{dna.class}, new String[]{"nameTextView"}, (Drawable[]) null, (mxb) null, nwb.G6));
        arrayList.add(new nxb(z42Var, 4, new Class[]{dna.class}, new String[]{"dateTextView"}, (Drawable[]) null, (mxb) null, nwb.A6));
        arrayList.add(new nxb(z42Var, 8192, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.i7));
        arrayList.add(new nxb(z42Var, 16384, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.k7));
        arrayList.add(new nxb(z42Var, 8, new Class[]{dna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (mxb) null, nwb.oj));
        arrayList.add(new nxb(z42Var, 40, new Class[]{dna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (mxb) null, nwb.pj));
        arrayList.add(new nxb(z42Var, 4, new Class[]{dna.class}, new String[]{"extTextView"}, (Drawable[]) null, (mxb) null, nwb.qj));
        return arrayList;
    }

    public final boolean h0(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l52.h0(android.view.View, java.lang.Object):boolean");
    }

    @Override
    public final void i() {
        eua euaVar = this.R;
        if (euaVar != null) {
            try {
                if (euaVar.getSearchField() != null) {
                    euaVar.getSearchField().setCursorColor(nwb.w0(nwb.j5, this.c));
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        d52 d52Var = this.N;
        d52Var.f.clear();
        ArrayList arrayList = d52Var.f;
        d52 d52Var2 = this.M;
        arrayList.addAll(d52Var2.f);
        ArrayList arrayList2 = d52Var.e;
        arrayList2.clear();
        arrayList2.addAll(d52Var2.e);
        ArrayList arrayList3 = (ArrayList) d52Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) d52Var2.h);
        d52Var.f();
        z42 z42Var = this.L;
        z42Var.setVisibility(0);
        z42 z42Var2 = this.K;
        z42Var.setPadding(z42Var2.getPaddingLeft(), z42Var2.getPaddingTop(), z42Var2.getPaddingRight(), z42Var2.getPaddingBottom());
        h42 h42Var = this.Q;
        int K0 = h42Var.K0();
        if (K0 >= 0 && (m = h42Var.m(K0)) != null) {
            this.O.g1(K0, m.getTop() - z42Var.getPaddingTop());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        z42 z42Var = this.L;
        int indexOfChild = indexOfChild(z42Var);
        z42 z42Var2 = this.K;
        if (indexOfChild < indexOfChild(z42Var2)) {
            arrayList.add(z42Var);
            arrayList.add(z42Var2);
            return;
        }
        arrayList.add(z42Var2);
        arrayList.add(z42Var);
    }

    public final void j0(final int i) {
        z42 z42Var;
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
            z42Var = this.K;
            if (i2 < childCount) {
                if (getChildAt(i2) == z42Var) {
                    break;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        z42 z42Var2 = this.L;
        if (i == 1) {
            M = bm.M(150.0f);
            z42Var2.setAlpha(1.0f);
            z42Var2.setScaleX(1.0f);
            z42Var2.setScaleY(1.0f);
            z42Var2.setTranslationX(0.0f);
            removeView(z42Var2);
            addView(z42Var2, i2);
            z42Var2.setVisibility(0);
            z42Var.setTranslationX(M);
            z42Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.t0 = ofFloat;
        } else {
            M = bm.M(150.0f);
            z42Var.setAlpha(0.0f);
            z42Var.setScaleX(0.95f);
            z42Var.setScaleY(0.95f);
            z42Var2.setScaleX(1.0f);
            z42Var2.setScaleY(1.0f);
            z42Var2.setTranslationX(0.0f);
            z42Var2.setAlpha(1.0f);
            removeView(z42Var2);
            addView(z42Var2, i2 + 1);
            z42Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.t0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                l52 l52Var = l52.this;
                z42 z42Var3 = l52Var.K;
                z42 z42Var4 = l52Var.L;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    z42Var3.setTranslationX(f);
                    z42Var3.setAlpha(1.0f - floatValue);
                    z42Var3.invalidate();
                    z42Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    z42Var4.setScaleX(f2);
                    z42Var4.setScaleY(f2);
                    return;
                }
                z42Var4.setTranslationX(f);
                z42Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                z42Var4.invalidate();
                z42Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                z42Var3.setScaleX(f3);
                z42Var3.setScaleY(f3);
                z42Var4.invalidate();
            }
        });
        this.t0.addListener(new l91(this, (byte) 16));
        ValueAnimator valueAnimator2 = this.t0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.t0.setInterpolator(t63.f);
        this.t0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = kh6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = str;
        k10.u(null, 2131747497, alertDialog$Builder, null);
    }

    public final void l0() {
        mf9 adapter = this.K.getAdapter();
        int i = 0;
        boolean z = true;
        k52 k52Var = this.P;
        if (adapter != k52Var ? this.M.b() != 1 : !(k52Var.s.isEmpty() && k52Var.Q.isEmpty())) {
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
        y42 y42Var = this.a0;
        if (y42Var.getVisibility() != 0 || (childAt = this.K.getChildAt(0)) == null) {
            return;
        }
        float translationY = y42Var.getTranslationY();
        this.b0 = (childAt.getTop() + (y42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        y42Var.setTranslationY(translationY);
    }

    public final void n0() {
        int i;
        eua euaVar = this.R;
        if (euaVar != null && !euaVar.w()) {
            if (this.u0 && (this.c0 || this.M.f.isEmpty())) {
                i = 0;
            } else {
                i = 8;
            }
            euaVar.setVisibility(i);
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
        d52 d52Var = this.M;
        if (d52Var.f.size() <= 0) {
            return false;
        }
        i0();
        c52 c52Var = (c52) bh4.l(1, d52Var.f);
        setHeaderTitle(c52Var.b);
        int topForScroll = getTopForScroll();
        File file = c52Var.a;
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

    public void setDelegate(b52 b52Var) {
        this.f0 = b52Var;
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
    public final void w() {
        try {
            if (this.e0) {
                a.b.unregisterReceiver(this.s0);
                this.e0 = false;
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        this.d.h2.x(true);
        dua E = this.d.h2.E();
        E.removeView(this.S);
        E.removeView(this.R);
    }
}
