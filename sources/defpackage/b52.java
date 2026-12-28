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
public final class b52 extends j22 {
    public byte M;
    public final p42 N;
    public final p42 O;
    public final t42 P;
    public final t42 Q;
    public final mi4 R;
    public final a52 S;
    public final x32 T;
    public final tta U;
    public final tta V;
    public final mm4 W;
    public AnimatorSet a0;
    public final kp4 b0;
    public boolean c0;
    public final o42 d0;
    public float e0;
    public boolean f0;
    public File g0;
    public boolean h0;
    public r42 i0;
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

    public b52(int i, v22 v22Var, wie wieVar, Context context) {
        super(v22Var, wieVar, context);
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
        t42 t42Var = new t42(this, context);
        this.P = t42Var;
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
        this.t0 = fna.I0;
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
                        if (j <= gj7.w1(b6f.w0).r4.i1.f() * 1000 && j2 <= gj7.w1(b6f.w0).r4.h1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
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
                            u42Var.c = nm.j0(file.length(), false, false);
                            String lowerCase = name.toLowerCase();
                            if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                u42Var.e = file.getAbsolutePath();
                            }
                            ((ArrayList) this.P.h).add(u42Var);
                        }
                        i3 = 3;
                        i4 = 2;
                        i5 = 4;
                    }
                    query.close();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            } else {
                d0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) t42Var.h, new l42(this, (byte) 1));
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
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
        sta E = this.d.k2.E();
        tta a = E.a(0, 2131232517);
        a.N();
        a.H0 = new s30(this, (byte) 2);
        this.U = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        a.setContentDescription(ki6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i6 = aje.d5;
        cke.X(searchField, i6, wieVar);
        cke.v(searchField, i6, wieVar);
        cke.D(searchField, aje.Ge, wieVar);
        if (this.t0) {
            i2 = 2131232117;
        } else {
            i2 = 2131232116;
        }
        tta a2 = E.a(6, i2);
        this.V = a2;
        a2.setContentDescription(ki6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        kp4 kp4Var = new kp4(context, wieVar);
        this.b0 = kp4Var;
        addView(kp4Var);
        o42 o42Var = new o42(this, context, kp4Var, wieVar, (byte) 0);
        this.d0 = o42Var;
        addView(o42Var, nqh.c(-1.0f, -1));
        o42Var.setVisibility(8);
        o42Var.setOnTouchListener(new f4f((byte) 1));
        p42 p42Var = new p42(this, context, wieVar, (byte) 0);
        this.O = p42Var;
        p42Var.setSectionsType(2);
        p42Var.setVerticalScrollBarEnabled(false);
        mi4 mi4Var = new mi4(nm.M(56.0f), 0, p42Var);
        this.R = mi4Var;
        p42Var.setLayoutManager(mi4Var);
        p42Var.setClipToPadding(false);
        t42 t42Var2 = new t42(this, context);
        this.Q = t42Var2;
        p42Var.setAdapter(t42Var2);
        addView(p42Var, nqh.c(-1.0f, -1));
        p42Var.setVisibility(8);
        p42 p42Var2 = new p42(this, context, wieVar, (byte) 1);
        this.N = p42Var2;
        p42Var2.z1();
        setBlur3Capture(p42Var2);
        this.r = true;
        this.n = true;
        p42Var2.setSectionsType(2);
        p42Var2.setVerticalScrollBarEnabled(false);
        x32 x32Var = new x32(this, nm.M(56.0f) + this.d.W.c, p42Var2, (byte) 1);
        this.T = x32Var;
        p42Var2.setLayoutManager(x32Var);
        p42Var2.setClipToPadding(false);
        p42Var2.setAdapter(this.P);
        addView(p42Var2, nqh.c(-1.0f, -1));
        this.S = new a52(this, context);
        p42Var2.setOnScrollListener(new x(this, (byte) 21));
        p42Var2.setOnItemClickListener(new ye9(this) {
            public final b52 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i7, View view) {
                km4 km4Var;
                byte b = r2;
                b52 b52Var = this.b;
                switch (b) {
                    case 0:
                        b52Var.f0(i7, view);
                        return;
                    default:
                        mm4 mm4Var = b52Var.W;
                        mm4Var.P0(true);
                        a52 a52Var = b52Var.S;
                        ArrayList arrayList = mm4Var.i3;
                        if (arrayList.isEmpty()) {
                            km4Var = mm4.n3[i7];
                        } else {
                            km4Var = (km4) arrayList.get(i7);
                        }
                        v22 v22Var2 = a52Var.b0.d;
                        ArrayList arrayList2 = a52Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                                if (km4Var.b((km4) arrayList2.get(i8))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(km4Var);
                        v22Var2.k2.setSearchFilter(km4Var);
                        v22Var2.k2.setSearchFieldText("");
                        a52Var.a0(null, null, true);
                        return;
                }
            }
        });
        p42Var2.setOnItemLongClickListener(new ld1(this, (byte) 17));
        mm4 mm4Var = new mm4(context, wieVar);
        this.W = mm4Var;
        mm4Var.setOnItemClickListener(new ye9(this) {
            public final b52 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i7, View view) {
                km4 km4Var;
                byte b = r2;
                b52 b52Var = this.b;
                switch (b) {
                    case 0:
                        b52Var.f0(i7, view);
                        return;
                    default:
                        mm4 mm4Var2 = b52Var.W;
                        mm4Var2.P0(true);
                        a52 a52Var = b52Var.S;
                        ArrayList arrayList = mm4Var2.i3;
                        if (arrayList.isEmpty()) {
                            km4Var = mm4.n3[i7];
                        } else {
                            km4Var = (km4) arrayList.get(i7);
                        }
                        v22 v22Var2 = a52Var.b0.d;
                        ArrayList arrayList2 = a52Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                                if (km4Var.b((km4) arrayList2.get(i8))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(km4Var);
                        v22Var2.k2.setSearchFilter(km4Var);
                        v22Var2.k2.setSearchFieldText("");
                        a52Var.a0(null, null, true);
                        return;
                }
            }
        });
        cke.h(aje.b5, wieVar, mm4Var);
        addView(mm4Var, nqh.e(-1, 44, 48));
        mm4Var.setTranslationY(-nm.M(44.0f));
        mm4Var.setVisibility(4);
        h0();
        o0();
        m0();
    }

    private int getTopForScroll() {
        p42 p42Var = this.N;
        View childAt = p42Var.getChildAt(0);
        kg9 J = p42Var.J(childAt);
        int i = -p42Var.getPaddingTop();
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
            fna.I0 = !fna.I0;
            SharedPreferences.Editor edit = gj7.g1().edit();
            edit.putBoolean("sortFilesByName", fna.I0);
            edit.apply();
            this.t0 = fna.I0;
            t42 t42Var = this.P;
            Collections.sort((ArrayList) t42Var.h, new l42(this, (byte) 1));
            if (this.g0 != null) {
                Collections.sort(t42Var.e, new l42(this, (byte) 0));
            }
            t42Var.f();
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
        v22 v22Var = this.d;
        mta mtaVar = v22Var.k2;
        f22 f22Var = v22Var.B2;
        if (!mtaVar.Q && f22Var.J() <= nm.M(20.0f)) {
            z = false;
        } else {
            z = true;
        }
        v22Var.M = !z;
        if (!z && f22Var.J() <= nm.M(20.0f)) {
            if (v22Var.l()) {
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
        this.N.y1(0, M + v22Var.W.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.W.getLayoutParams()).topMargin = v22Var.N0() + v22Var.W.c;
    }

    @Override
    public final void N() {
        t42 t42Var = this.P;
        if (t42Var != null) {
            t42Var.f();
        }
        a52 a52Var = this.S;
        if (a52Var != null) {
            a52Var.f();
        }
    }

    @Override
    public final void T(j22 j22Var) {
        this.j0.clear();
        this.l0.clear();
        this.S.V.clear();
        this.k0.clear();
        this.P.f.clear();
        h0();
        o0();
        m0();
        setHeaderTitle(ki6.M0(2131745213, null));
        this.T.g1(0, 0);
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.j0.size();
        HashMap hashMap = this.l0;
        if ((size == 0 && hashMap.size() == 0) || this.i0 == null || this.c0) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        for (nl4 nl4Var : hashMap.keySet()) {
            arrayList.add((xa7) hashMap.get(nl4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.k0);
        v22 v22Var = this.d;
        CharSequence[] charSequenceArr = {v22Var.j0().getText()};
        final ArrayList Z = sy6.e0(v22Var.Q2).Z(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return qk.Y(v22Var.Q2, v22Var.k0(), v22Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new d8f() {
            @Override
            public final void a(Object obj) {
                b52 b52Var = b52.this;
                b52Var.c0 = true;
                b52Var.i0.m(arrayList2, charSequence, Z, arrayList, z, i, j, z2, ((Long) obj).longValue());
                b52Var.d.V(true);
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final void d0(File file) {
        String str;
        File[] listFiles = file.listFiles();
        File k = og4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    d0(file2);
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
                    u42Var.c = nm.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        u42Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.P.h).add(u42Var);
                }
            }
        }
    }

    public final boolean e0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(og4.F(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && uu9.i.contains(mimeTypeFromExtension)) {
            if (file.length() > gj7.w1(b6f.w0).r4.h1.f()) {
                new u41(this.d.b, null).u(ki6.a0("TooLargeError", null, 2131743490, new Object[0]), ki6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(gj7.w1(b6f.w0).r4.h1.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= gj7.w1(b6f.w0).r4.i1.f() * 1000) {
                return true;
            }
            new u41(this.d.b, null).u(ki6.a0("TooLongError", null, 2131743489, new Object[0]), ki6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(gj7.w1(b6f.w0).r4.i1.f())), null).j();
            return false;
        }
        new u41(this.d.b, null).u(ki6.a0("InvalidFormatError", null, 2131748823, new Object[0]), ki6.M0(2131751026, null), null).j();
        return false;
    }

    public final void f0(int i, View view) {
        Object O;
        boolean z;
        yv1 yv1Var;
        boolean z2;
        int i2;
        of9 adapter = this.N.getAdapter();
        t42 t42Var = this.P;
        if (adapter == t42Var) {
            O = t42Var.E(i);
        } else {
            a52 a52Var = this.S;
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
            nz4 nz4Var = null;
            if (!y21.b && (((i2 = u42Var.a) == 2131231080 || i2 == 2131231078) && !z)) {
                v22 v22Var = this.d;
                f22 f22Var = v22Var.B2;
                wie wieVar = v22Var.a;
                int i3 = v22Var.Q2;
                if (v22Var.O2 != null && v22Var.O0 - v22Var.P0 < 0) {
                    if (!gj7.w1(i3).T3() && gj7.w1(i3).r4.x1.f() > v22Var.P0) {
                        new u41(f22Var, wieVar).f(gj7.w1(i3).r4.x1.f(), new rs0(v22Var, (byte) 8)).j();
                        return;
                    } else {
                        emb.w(null, 2131743489, new u41(f22Var, wieVar), wieVar);
                        return;
                    }
                }
                this.i0.E();
                return;
            } else if (file == null) {
                int i4 = u42Var.a;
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
                    if (rz4.n != null) {
                        nz4Var = rz4.n.d;
                    }
                    qqVar.s(nz4Var, new zx1((byte) 8));
                    lu6 lu6Var = (lu6) qqVar.f;
                    if (yv1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sh8 sh8Var = new sh8(0, lu6Var, hashMap, arrayList, 0, z2, yv1Var, false);
                    sh8Var.p0 = true;
                    sh8Var.w0 = new w37(this, hashMap, arrayList);
                    sh8Var.s0(this.n0, false);
                    e eVar2 = this.d.n1;
                    if (eVar2 != null) {
                        eVar2.presentFragment(sh8Var);
                    } else {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            R.presentFragment(sh8Var);
                        }
                    }
                    this.d.V(true);
                    return;
                } else if (i4 == 2131231079) {
                    r42 r42Var = this.i0;
                    if (r42Var != null) {
                        r42Var.Z();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    j0();
                    s42 s42Var = (s42) rh4.n(1, this.P.f);
                    setHeaderTitle(s42Var.b);
                    File file2 = s42Var.a;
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
                kg9 J = this.N.J(childAt);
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
                    setHeaderTitle(u42Var.b);
                    return;
                }
                return;
            } else {
                i0(view, u42Var);
                return;
            }
        }
        i0(view, O);
    }

    public final boolean g0(File file) {
        File file2;
        t42 t42Var;
        String str;
        this.f0 = false;
        boolean canRead = file.canRead();
        p42 p42Var = this.N;
        String str2 = null;
        t42 t42Var2 = this.P;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.g0 = file;
                t42Var2.e.clear();
                Environment.getExternalStorageState();
                nm.y(p42Var);
                this.m0 = true;
                t42Var2.f();
                return true;
            }
            l0(ki6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                l0(ki6.M0(2131743328, null));
                return false;
            }
            this.g0 = file;
            ArrayList arrayList = t42Var2.e;
            ArrayList arrayList2 = t42Var2.f;
            ArrayList arrayList3 = t42Var2.e;
            arrayList.clear();
            File k = og4.k(6);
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
                        u42Var.a = 2131231076;
                        u42Var.c = ki6.M0(2131750603, str2);
                        t42Var = t42Var2;
                    } else {
                        this.f0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        u42Var.d = str;
                        t42Var = t42Var2;
                        u42Var.c = nm.j0(file3.length(), false, false);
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
                File file4 = ((s42) h50.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    u42Var2.c = ki6.M0(2131750603, null);
                } else {
                    u42Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                u42Var2.c = ki6.M0(2131750603, null);
            }
            u42Var2.a = 2131231076;
            u42Var2.f = file2;
            arrayList3.add(0, u42Var2);
            if (this.g0 != null) {
                Collections.sort(t42Var3.e, new l42(this, (byte) 0));
            }
            o0();
            nm.y(p42Var);
            this.m0 = true;
            int topForScroll = getTopForScroll();
            t42Var3.f();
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
        p42 p42Var = this.N;
        if (p42Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = p42Var.getChildAt(0);
        ue9 ue9Var = (ue9) p42Var.J(childAt);
        int y = ((((int) childAt.getY()) - this.d.W.c) - nm.M(4.0f)) - nm.M(8.0f);
        if (y > 0 && ue9Var != null && ue9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || ue9Var == null || ue9Var.b() != 0) {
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
    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        arrayList.add(new eke(this.U.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.d5));
        int i = aje.u5;
        p42 p42Var = this.N;
        arrayList.add(new eke(p42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(p42Var, 32, new Class[]{yka.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.V6));
        arrayList.add(new eke(p42Var, 48, new Class[]{yka.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.U6));
        arrayList.add(new eke(p42Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.c6));
        arrayList.add(new eke(p42Var, 0, new Class[]{View.class}, aje.h0, (Drawable[]) null, (dke) null, aje.X6));
        arrayList.add(new eke(p42Var, 4, new Class[]{hna.class}, new String[]{"nameTextView"}, (Drawable[]) null, (dke) null, aje.A6));
        arrayList.add(new eke(p42Var, 4, new Class[]{hna.class}, new String[]{"dateTextView"}, (Drawable[]) null, (dke) null, aje.u6));
        arrayList.add(new eke(p42Var, 8192, new Class[]{hna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.c7));
        arrayList.add(new eke(p42Var, 16384, new Class[]{hna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.e7));
        arrayList.add(new eke(p42Var, 8, new Class[]{hna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dke) null, aje.ij));
        arrayList.add(new eke(p42Var, 40, new Class[]{hna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dke) null, aje.jj));
        arrayList.add(new eke(p42Var, 4, new Class[]{hna.class}, new String[]{"extTextView"}, (Drawable[]) null, (dke) null, aje.kj));
        return arrayList;
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b52.h0():void");
    }

    @Override
    public final void i() {
        tta ttaVar = this.U;
        if (ttaVar != null) {
            try {
                if (ttaVar.getSearchField() != null) {
                    ttaVar.getSearchField().setCursorColor(aje.u0(aje.d5, this.c));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final boolean i0(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b52.i0(android.view.View, java.lang.Object):boolean");
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.d0);
        p42 p42Var = this.O;
        int indexOfChild = indexOfChild(p42Var);
        p42 p42Var2 = this.N;
        if (indexOfChild < indexOfChild(p42Var2)) {
            arrayList.add(p42Var);
            arrayList.add(p42Var2);
            return;
        }
        arrayList.add(p42Var2);
        arrayList.add(p42Var);
    }

    public final void j0() {
        View m;
        t42 t42Var = this.Q;
        t42Var.f.clear();
        ArrayList arrayList = t42Var.f;
        t42 t42Var2 = this.P;
        arrayList.addAll(t42Var2.f);
        ArrayList arrayList2 = t42Var.e;
        arrayList2.clear();
        arrayList2.addAll(t42Var2.e);
        ArrayList arrayList3 = (ArrayList) t42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) t42Var2.h);
        t42Var.f();
        p42 p42Var = this.O;
        p42Var.setVisibility(0);
        p42 p42Var2 = this.N;
        p42Var.setPadding(p42Var2.getPaddingLeft(), p42Var2.getPaddingTop(), p42Var2.getPaddingRight(), p42Var2.getPaddingBottom());
        x32 x32Var = this.T;
        int K0 = x32Var.K0();
        if (K0 >= 0 && (m = x32Var.m(K0)) != null) {
            this.R.g1(K0, m.getTop() - p42Var.getPaddingTop());
        }
    }

    public final void k0(final int i) {
        p42 p42Var;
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
            p42Var = this.N;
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
        p42 p42Var2 = this.O;
        if (i == 1) {
            M = nm.M(150.0f);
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
            this.w0 = ofFloat;
        } else {
            M = nm.M(150.0f);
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
            this.w0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                b52 b52Var = b52.this;
                p42 p42Var3 = b52Var.N;
                p42 p42Var4 = b52Var.O;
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
        this.w0.addListener(new sz0(this, (byte) 18));
        ValueAnimator valueAnimator2 = this.w0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.w0.setInterpolator(h63.f);
        this.w0.start();
    }

    public final void l0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = ki6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = str;
        h50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final void m0() {
        of9 adapter = this.N.getAdapter();
        int i = 0;
        boolean z = true;
        a52 a52Var = this.S;
        if (adapter != a52Var ? this.P.b() != 1 : !(a52Var.s.isEmpty() && a52Var.T.isEmpty())) {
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
        o42 o42Var = this.d0;
        if (o42Var.getVisibility() != 0 || (childAt = this.N.getChildAt(0)) == null) {
            return;
        }
        float translationY = o42Var.getTranslationY();
        this.e0 = (childAt.getTop() + (o42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        o42Var.setTranslationY(translationY);
    }

    public final void o0() {
        int i;
        tta ttaVar = this.U;
        if (ttaVar != null && !ttaVar.w()) {
            if (this.x0 && (this.f0 || this.P.f.isEmpty())) {
                i = 0;
            } else {
                i = 8;
            }
            ttaVar.setVisibility(i);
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
        t42 t42Var = this.P;
        if (t42Var.f.size() <= 0) {
            return false;
        }
        j0();
        s42 s42Var = (s42) rh4.n(1, t42Var.f);
        setHeaderTitle(s42Var.b);
        int topForScroll = getTopForScroll();
        File file = s42Var.a;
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

    public void setDelegate(r42 r42Var) {
        this.i0 = r42Var;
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
            tg4.g(e, true);
        }
        this.d.k2.y(true);
        sta E = this.d.k2.E();
        E.removeView(this.V);
        E.removeView(this.U);
    }
}
