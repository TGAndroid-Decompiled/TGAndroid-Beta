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
public final class b52 extends i22 {
    public byte J;
    public final p42 K;
    public final p42 L;
    public final t42 M;
    public final t42 N;
    public final qh4 O;
    public final a52 P;
    public final x32 Q;
    public final kxa R;
    public final kxa S;
    public final ol4 T;
    public AnimatorSet U;
    public final po4 V;
    public boolean W;
    public final o42 a0;
    public float b0;
    public boolean c0;
    public File d0;
    public boolean e0;
    public r42 f0;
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

    public b52(int i, u22 u22Var, k0c k0cVar, Context context) {
        super(u22Var, k0cVar, context);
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
        t42 t42Var = new t42(this, context);
        this.M = t42Var;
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
        this.q0 = hqa.J0;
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
                            if (j <= pk7.u1(znc.t0).n4.h1.f() * 1000) {
                                try {
                                    if (j2 <= pk7.u1(znc.t0).n4.g1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        u42 u42Var = new u42();
                                        u42Var.b = file.getName();
                                        u42Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        if (split.length > 1) {
                                            str = split[split.length - 1];
                                        } else {
                                            str = "?";
                                        }
                                        u42Var.d = str;
                                        u42Var.c = bm.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            u42Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.M.h).add(u42Var);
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
                    zf4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) t42Var.h, new l42(this, (byte) 1));
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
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
        jxa D = this.d.h2.D();
        kxa a = D.a(0, 2131232516);
        a.N();
        a.E0 = new y20(this, (byte) 2);
        this.R = a;
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        a.setContentDescription(wi6.M0(2131745426, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i4 = p0c.d5;
        r1c.X(searchField, i4, k0cVar);
        r1c.v(searchField, i4, k0cVar);
        r1c.D(searchField, p0c.Ge, k0cVar);
        if (this.q0) {
            i2 = 2131232116;
        } else {
            i2 = 2131232115;
        }
        kxa a2 = D.a(6, i2);
        this.S = a2;
        a2.setContentDescription(wi6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        po4 po4Var = new po4(context, k0cVar);
        this.V = po4Var;
        addView(po4Var);
        o42 o42Var = new o42(this, context, po4Var, k0cVar);
        this.a0 = o42Var;
        addView(o42Var, n6f.c(-1.0f, -1));
        o42Var.setVisibility(8);
        o42Var.setOnTouchListener(new amc((byte) 1));
        p42 p42Var = new p42(this, context, k0cVar, (byte) 0);
        this.L = p42Var;
        p42Var.setSectionsType(2);
        p42Var.setVerticalScrollBarEnabled(false);
        qh4 qh4Var = new qh4(bm.M(56.0f), 0, p42Var);
        this.O = qh4Var;
        p42Var.setLayoutManager(qh4Var);
        p42Var.setClipToPadding(false);
        t42 t42Var2 = new t42(this, context);
        this.N = t42Var2;
        p42Var.setAdapter(t42Var2);
        addView(p42Var, n6f.c(-1.0f, -1));
        p42Var.setVisibility(8);
        p42 p42Var2 = new p42(this, context, k0cVar, (byte) 1);
        this.K = p42Var2;
        p42Var2.z1();
        setBlur3Capture(p42Var2);
        this.r = true;
        this.n = true;
        p42Var2.setSectionsType(2);
        p42Var2.setVerticalScrollBarEnabled(false);
        x32 x32Var = new x32(this, bm.M(56.0f) + this.d.T.c, p42Var2, (byte) 1);
        this.Q = x32Var;
        p42Var2.setLayoutManager(x32Var);
        p42Var2.setClipToPadding(false);
        p42Var2.setAdapter(this.M);
        addView(p42Var2, n6f.c(-1.0f, -1));
        this.P = new a52(this, context);
        p42Var2.setOnScrollListener(new y(this, (byte) 20));
        p42Var2.setOnItemClickListener(new ph9(this) {
            public final b52 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i5, View view) {
                ml4 ml4Var;
                byte b = r2;
                b52 b52Var = this.b;
                switch (b) {
                    case 0:
                        b52Var.e0(i5, view);
                        return;
                    default:
                        ol4 ol4Var = b52Var.T;
                        ol4Var.P0(true);
                        a52 a52Var = b52Var.P;
                        ArrayList arrayList = ol4Var.f3;
                        if (arrayList.isEmpty()) {
                            ml4Var = ol4.k3[i5];
                        } else {
                            ml4Var = (ml4) arrayList.get(i5);
                        }
                        u22 u22Var2 = a52Var.Y.d;
                        ArrayList arrayList2 = a52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (ml4Var.b((ml4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(ml4Var);
                        u22Var2.h2.setSearchFilter(ml4Var);
                        u22Var2.h2.setSearchFieldText("");
                        a52Var.a0(null, null, true);
                        return;
                }
            }
        });
        p42Var2.setOnItemLongClickListener(new bf1(this, (byte) 15));
        ol4 ol4Var = new ol4(context, k0cVar);
        this.T = ol4Var;
        ol4Var.setOnItemClickListener(new ph9(this) {
            public final b52 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i5, View view) {
                ml4 ml4Var;
                byte b = r2;
                b52 b52Var = this.b;
                switch (b) {
                    case 0:
                        b52Var.e0(i5, view);
                        return;
                    default:
                        ol4 ol4Var2 = b52Var.T;
                        ol4Var2.P0(true);
                        a52 a52Var = b52Var.P;
                        ArrayList arrayList = ol4Var2.f3;
                        if (arrayList.isEmpty()) {
                            ml4Var = ol4.k3[i5];
                        } else {
                            ml4Var = (ml4) arrayList.get(i5);
                        }
                        u22 u22Var2 = a52Var.Y.d;
                        ArrayList arrayList2 = a52Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (ml4Var.b((ml4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(ml4Var);
                        u22Var2.h2.setSearchFilter(ml4Var);
                        u22Var2.h2.setSearchFieldText("");
                        a52Var.a0(null, null, true);
                        return;
                }
            }
        });
        r1c.h(p0c.b5, k0cVar, ol4Var);
        addView(ol4Var, n6f.e(-1, 44, 48));
        ol4Var.setTranslationY(-bm.M(44.0f));
        ol4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        p42 p42Var = this.K;
        View childAt = p42Var.getChildAt(0);
        cj9 J = p42Var.J(childAt);
        int i = -p42Var.getPaddingTop();
        if (J != null && J.b() == 0) {
            return childAt.getTop() + i;
        }
        return i;
    }

    @Override
    public final void B(boolean z) {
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
            hqa.J0 = !hqa.J0;
            SharedPreferences.Editor edit = pk7.e1().edit();
            edit.putBoolean("sortFilesByName", hqa.J0);
            edit.apply();
            this.q0 = hqa.J0;
            t42 t42Var = this.M;
            Collections.sort((ArrayList) t42Var.h, new l42(this, (byte) 1));
            if (this.d0 != null) {
                Collections.sort(t42Var.e, new l42(this, (byte) 0));
            }
            t42Var.f();
            if (this.q0) {
                i2 = 2131232116;
            } else {
                i2 = 2131232115;
            }
            this.S.setIcon(i2);
        }
    }

    @Override
    public final void N(int i, int i2) {
        boolean z;
        int M;
        int i3;
        u22 u22Var = this.d;
        dxa dxaVar = u22Var.h2;
        d22 d22Var = u22Var.y2;
        if (!dxaVar.N && d22Var.J() <= bm.M(20.0f)) {
            z = false;
        } else {
            z = true;
        }
        u22Var.J = !z;
        if (!z && d22Var.J() <= bm.M(20.0f)) {
            if (u22Var.l()) {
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
        this.K.y1(0, M + u22Var.T.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.T.getLayoutParams()).topMargin = u22Var.N0() + u22Var.T.c;
    }

    @Override
    public final void O() {
        t42 t42Var = this.M;
        if (t42Var != null) {
            t42Var.f();
        }
        a52 a52Var = this.P;
        if (a52Var != null) {
            a52Var.f();
        }
    }

    @Override
    public final void T(i22 i22Var) {
        this.g0.clear();
        this.i0.clear();
        this.P.S.clear();
        this.h0.clear();
        this.M.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(wi6.M0(2131745241, null));
        this.Q.g1(0, 0);
    }

    @Override
    public final void V() {
        this.K.E0(0);
    }

    @Override
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.g0.size();
        HashMap hashMap = this.i0;
        if ((size == 0 && hashMap.size() == 0) || this.f0 == null || this.W) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        for (nk4 nk4Var : hashMap.keySet()) {
            arrayList.add((fc7) hashMap.get(nk4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.h0);
        u22 u22Var = this.d;
        CharSequence[] charSequenceArr = {u22Var.i0().getText()};
        final ArrayList Z = uz6.e0(u22Var.N2).Z(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return dk.Y(u22Var.N2, u22Var.j0(), u22Var.e0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new cqc() {
            @Override
            public final void a(Object obj) {
                b52 b52Var = b52.this;
                b52Var.W = true;
                b52Var.f0.l(arrayList2, charSequence, Z, arrayList, z, i, j, z2, ((Long) obj).longValue());
                b52Var.d.V(true);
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
        File k = uf4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    u42 u42Var = new u42();
                    u42Var.b = file2.getName();
                    u42Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    if (split.length > 1) {
                        str = split[split.length - 1];
                    } else {
                        str = "?";
                    }
                    u42Var.d = str;
                    u42Var.c = bm.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        u42Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.M.h).add(u42Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(uf4.F(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && rx9.i.contains(mimeTypeFromExtension)) {
            if (file.length() > pk7.u1(znc.t0).n4.g1.f()) {
                new j41(this.d.b, null).u(wi6.a0("TooLargeError", null, 2131743518, new Object[0]), wi6.a0("ErrorRingtoneSizeTooBig", null, 2131751058, Integer.valueOf(pk7.u1(znc.t0).n4.g1.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= pk7.u1(znc.t0).n4.h1.f() * 1000) {
                return true;
            }
            new j41(this.d.b, null).u(wi6.a0("TooLongError", null, 2131743517, new Object[0]), wi6.a0("ErrorRingtoneDurationTooLong", null, 2131751060, Integer.valueOf(pk7.u1(znc.t0).n4.h1.f())), null).j();
            return false;
        }
        new j41(this.d.b, null).u(wi6.a0("InvalidFormatError", null, 2131748853, new Object[0]), wi6.M0(2131751059, null), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        boolean z;
        zv1 zv1Var;
        boolean z2;
        int i2;
        gi9 adapter = this.K.getAdapter();
        t42 t42Var = this.M;
        if (adapter == t42Var) {
            O = t42Var.E(i);
        } else {
            a52 a52Var = this.P;
            O = a52Var.O(a52Var.S(i), a52Var.Q(i));
        }
        if (O instanceof u42) {
            u42 u42Var = (u42) O;
            File file = u42Var.f;
            if (Build.VERSION.SDK_INT >= 30) {
                z = Environment.isExternalStorageManager();
            } else {
                z = false;
            }
            String str = null;
            sy4 sy4Var = null;
            if (!l21.b && (((i2 = u42Var.a) == 2131231079 || i2 == 2131231077) && !z)) {
                u22 u22Var = this.d;
                d22 d22Var = u22Var.y2;
                k0c k0cVar = u22Var.a;
                int i3 = u22Var.N2;
                if (u22Var.L2 != null && u22Var.L0 - u22Var.M0 < 0) {
                    if (!pk7.u1(i3).P3() && pk7.u1(i3).n4.w1.f() > u22Var.M0) {
                        new j41(d22Var, k0cVar).f(pk7.u1(i3).n4.w1.f(), new cs0(u22Var, (byte) 8)).j();
                        return;
                    } else {
                        m0c.x(null, 2131743517, new j41(d22Var, k0cVar), k0cVar);
                        return;
                    }
                }
                this.f0.A();
                return;
            } else if (file == null) {
                int i4 = u42Var.a;
                if (i4 == 2131231076) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    e eVar = this.d.k1;
                    if (eVar instanceof zv1) {
                        zv1Var = (zv1) eVar;
                    } else {
                        zv1Var = null;
                    }
                    eq eqVar = new eq((byte) 5);
                    if (wy4.n != null) {
                        sy4Var = wy4.n.d;
                    }
                    eqVar.q(sy4Var, new i32((byte) 5));
                    mv6 mv6Var = (mv6) eqVar.f;
                    if (zv1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    rj8 rj8Var = new rj8(0, mv6Var, hashMap, arrayList, 0, z2, zv1Var, false);
                    rj8Var.m0 = true;
                    rj8Var.t0 = new b57(this, hashMap, arrayList);
                    rj8Var.k0(this.k0, false);
                    e eVar2 = this.d.k1;
                    if (eVar2 != null) {
                        eVar2.presentFragment(rj8Var);
                    } else {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            R.presentFragment(rj8Var);
                        }
                    }
                    this.d.V(true);
                    return;
                } else if (i4 == 2131231078) {
                    r42 r42Var = this.f0;
                    if (r42Var != null) {
                        r42Var.S();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    i0();
                    s42 s42Var = (s42) ho4.l(1, this.M.f);
                    setHeaderTitle(s42Var.b);
                    File file2 = s42Var.a;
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
                cj9 J = this.K.J(childAt);
                if (J != null) {
                    J.b();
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
                    setHeaderTitle(u42Var.b);
                    return;
                }
                return;
            } else {
                h0(view, u42Var);
                return;
            }
        }
        h0(view, O);
    }

    public final boolean f0(File file) {
        File file2;
        t42 t42Var;
        String str;
        this.c0 = false;
        boolean canRead = file.canRead();
        p42 p42Var = this.K;
        String str2 = null;
        t42 t42Var2 = this.M;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.d0 = file;
                t42Var2.e.clear();
                Environment.getExternalStorageState();
                bm.y(p42Var);
                this.j0 = true;
                t42Var2.f();
                return true;
            }
            k0(wi6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(wi6.M0(2131743356, null));
                return false;
            }
            this.d0 = file;
            ArrayList arrayList = t42Var2.e;
            ArrayList arrayList2 = t42Var2.f;
            ArrayList arrayList3 = t42Var2.e;
            arrayList.clear();
            File k = uf4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    t42Var = t42Var2;
                } else {
                    u42 u42Var = new u42();
                    u42Var.b = file3.getName();
                    u42Var.f = file3;
                    if (file3.isDirectory()) {
                        u42Var.a = 2131231075;
                        u42Var.c = wi6.M0(2131750636, str2);
                        t42Var = t42Var2;
                    } else {
                        this.c0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        u42Var.d = str;
                        t42Var = t42Var2;
                        u42Var.c = bm.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            u42Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(u42Var);
                }
                i++;
                t42Var2 = t42Var;
                str2 = null;
            }
            t42 t42Var3 = t42Var2;
            u42 u42Var2 = new u42();
            u42Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((s42) o40.h(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    u42Var2.c = wi6.M0(2131750636, null);
                } else {
                    u42Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                u42Var2.c = wi6.M0(2131750636, null);
            }
            u42Var2.a = 2131231075;
            u42Var2.f = file2;
            arrayList3.add(0, u42Var2);
            if (this.d0 != null) {
                Collections.sort(t42Var3.e, new l42(this, (byte) 0));
            }
            n0();
            bm.y(p42Var);
            this.j0 = true;
            int topForScroll = getTopForScroll();
            t42Var3.f();
            this.Q.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            k0(e.getLocalizedMessage());
            return false;
        }
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b52.g0():void");
    }

    @Override
    public int getButtonsHideOffset() {
        return bm.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        p42 p42Var = this.K;
        if (p42Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = p42Var.getChildAt(0);
        lh9 lh9Var = (lh9) p42Var.J(childAt);
        int y = ((((int) childAt.getY()) - this.d.T.c) - bm.M(4.0f)) - bm.M(8.0f);
        if (y > 0 && lh9Var != null && lh9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || lh9Var == null || lh9Var.b() != 0) {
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
    public ArrayList<t1c> getThemeDescriptions() {
        ArrayList<t1c> arrayList = new ArrayList<>();
        arrayList.add(new t1c(this.R.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.d5));
        int i = p0c.u5;
        p42 p42Var = this.K;
        arrayList.add(new t1c(p42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(p42Var, 32, new Class[]{aoa.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.V6));
        arrayList.add(new t1c(p42Var, 48, new Class[]{aoa.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.U6));
        arrayList.add(new t1c(p42Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.c6));
        arrayList.add(new t1c(p42Var, 0, new Class[]{View.class}, p0c.h0, (Drawable[]) null, (s1c) null, p0c.X6));
        arrayList.add(new t1c(p42Var, 4, new Class[]{jqa.class}, new String[]{"nameTextView"}, (Drawable[]) null, (s1c) null, p0c.A6));
        arrayList.add(new t1c(p42Var, 4, new Class[]{jqa.class}, new String[]{"dateTextView"}, (Drawable[]) null, (s1c) null, p0c.u6));
        arrayList.add(new t1c(p42Var, 8192, new Class[]{jqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.c7));
        arrayList.add(new t1c(p42Var, 16384, new Class[]{jqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.e7));
        arrayList.add(new t1c(p42Var, 8, new Class[]{jqa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (s1c) null, p0c.ij));
        arrayList.add(new t1c(p42Var, 40, new Class[]{jqa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (s1c) null, p0c.jj));
        arrayList.add(new t1c(p42Var, 4, new Class[]{jqa.class}, new String[]{"extTextView"}, (Drawable[]) null, (s1c) null, p0c.kj));
        return arrayList;
    }

    public final boolean h0(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b52.h0(android.view.View, java.lang.Object):boolean");
    }

    @Override
    public final void i() {
        kxa kxaVar = this.R;
        if (kxaVar != null) {
            try {
                if (kxaVar.getSearchField() != null) {
                    kxaVar.getSearchField().setCursorColor(p0c.u0(p0c.d5, this.c));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        t42 t42Var = this.N;
        t42Var.f.clear();
        ArrayList arrayList = t42Var.f;
        t42 t42Var2 = this.M;
        arrayList.addAll(t42Var2.f);
        ArrayList arrayList2 = t42Var.e;
        arrayList2.clear();
        arrayList2.addAll(t42Var2.e);
        ArrayList arrayList3 = (ArrayList) t42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) t42Var2.h);
        t42Var.f();
        p42 p42Var = this.L;
        p42Var.setVisibility(0);
        p42 p42Var2 = this.K;
        p42Var.setPadding(p42Var2.getPaddingLeft(), p42Var2.getPaddingTop(), p42Var2.getPaddingRight(), p42Var2.getPaddingBottom());
        x32 x32Var = this.Q;
        int K0 = x32Var.K0();
        if (K0 >= 0 && (m = x32Var.m(K0)) != null) {
            this.O.g1(K0, m.getTop() - p42Var.getPaddingTop());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        p42 p42Var = this.L;
        int indexOfChild = indexOfChild(p42Var);
        p42 p42Var2 = this.K;
        if (indexOfChild < indexOfChild(p42Var2)) {
            arrayList.add(p42Var);
            arrayList.add(p42Var2);
            return;
        }
        arrayList.add(p42Var2);
        arrayList.add(p42Var);
    }

    public final void j0(final int i) {
        p42 p42Var;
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
            p42Var = this.K;
            if (i2 < childCount) {
                if (getChildAt(i2) == p42Var) {
                    break;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        p42 p42Var2 = this.L;
        if (i == 1) {
            M = bm.M(150.0f);
            p42Var2.setAlpha(1.0f);
            p42Var2.setScaleX(1.0f);
            p42Var2.setScaleY(1.0f);
            p42Var2.setTranslationX(0.0f);
            removeView(p42Var2);
            addView(p42Var2, i2);
            p42Var2.setVisibility(0);
            p42Var.setTranslationX(M);
            p42Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.t0 = ofFloat;
        } else {
            M = bm.M(150.0f);
            p42Var.setAlpha(0.0f);
            p42Var.setScaleX(0.95f);
            p42Var.setScaleY(0.95f);
            p42Var2.setScaleX(1.0f);
            p42Var2.setScaleY(1.0f);
            p42Var2.setTranslationX(0.0f);
            p42Var2.setAlpha(1.0f);
            removeView(p42Var2);
            addView(p42Var2, i2 + 1);
            p42Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.t0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                b52 b52Var = b52.this;
                p42 p42Var3 = b52Var.K;
                p42 p42Var4 = b52Var.L;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    p42Var3.setTranslationX(f);
                    p42Var3.setAlpha(1.0f - floatValue);
                    p42Var3.invalidate();
                    p42Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    p42Var4.setScaleX(f2);
                    p42Var4.setScaleY(f2);
                    return;
                }
                p42Var4.setTranslationX(f);
                p42Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                p42Var4.invalidate();
                p42Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                p42Var3.setScaleX(f3);
                p42Var3.setScaleY(f3);
                p42Var4.invalidate();
            }
        });
        this.t0.addListener(new l91(this, (byte) 16));
        ValueAnimator valueAnimator2 = this.t0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.t0.setInterpolator(a73.f);
        this.t0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = wi6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = str;
        o40.v(null, 2131747424, alertDialog$Builder, null);
    }

    public final void l0() {
        gi9 adapter = this.K.getAdapter();
        int i = 0;
        boolean z = true;
        a52 a52Var = this.P;
        if (adapter != a52Var ? this.M.b() != 1 : !(a52Var.s.isEmpty() && a52Var.Q.isEmpty())) {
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
        o42 o42Var = this.a0;
        if (o42Var.getVisibility() != 0 || (childAt = this.K.getChildAt(0)) == null) {
            return;
        }
        float translationY = o42Var.getTranslationY();
        this.b0 = (childAt.getTop() + (o42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        o42Var.setTranslationY(translationY);
    }

    public final void n0() {
        int i;
        kxa kxaVar = this.R;
        if (kxaVar != null && !kxaVar.w()) {
            if (this.u0 && (this.c0 || this.M.f.isEmpty())) {
                i = 0;
            } else {
                i = 8;
            }
            kxaVar.setVisibility(i);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    @Override
    public final int r() {
        return 1;
    }

    @Override
    public final boolean s() {
        t42 t42Var = this.M;
        if (t42Var.f.size() <= 0) {
            return false;
        }
        i0();
        s42 s42Var = (s42) ho4.l(1, t42Var.f);
        setHeaderTitle(s42Var.b);
        int topForScroll = getTopForScroll();
        File file = s42Var.a;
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

    public void setDelegate(r42 r42Var) {
        this.f0 = r42Var;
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
            zf4.g(e, true);
        }
        this.d.h2.w(true);
        jxa D = this.d.h2.D();
        D.removeView(this.S);
        D.removeView(this.R);
    }
}
