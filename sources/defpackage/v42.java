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
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class v42 extends g22 {
    public final u42 E;
    public final r32 F;
    public final r7 G;
    public final r7 H;
    public final xi4 I;
    public AnimatorSet J;
    public final xl4 K;
    public boolean L;
    public final i42 M;
    public float N;
    public boolean O;
    public File P;
    public boolean Q;
    public l42 R;
    public final HashMap S;
    public final ArrayList T;
    public final HashMap U;
    public boolean V;
    public int W;
    public boolean a0;
    public final boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public final al f0;
    public ValueAnimator g0;
    public byte n;
    public final j42 r;
    public final j42 s;
    public final n42 w;
    public final n42 x;
    public final we4 y;

    public v42(int i, o22 o22Var, wqb wqbVar, Context context) {
        super(o22Var, wqbVar, context);
        boolean z;
        boolean z2;
        int i2;
        Cursor cursor;
        String str;
        this.Q = false;
        this.S = new HashMap();
        this.T = new ArrayList();
        this.U = new HashMap();
        this.W = -1;
        int i3 = 3;
        this.f0 = new al(this, (byte) 3);
        n42 n42Var = new n42(this, context);
        this.w = n42Var;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = z;
        if (i == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e0 = z2;
        this.d0 = rha.I0;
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
                            if (j <= ye7.t1(aec.t0).m4.a1.f() * 1000) {
                                try {
                                    if (j2 <= ye7.t1(aec.t0).m4.Z0.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        o42 o42Var = new o42();
                                        o42Var.b = file.getName();
                                        o42Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        if (split.length > 1) {
                                            str = split[split.length - 1];
                                        } else {
                                            str = "?";
                                        }
                                        o42Var.d = str;
                                        o42Var.c = hm.i0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            o42Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.w.h).add(o42Var);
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
                    fd4.g(e, true);
                }
            } else {
                O(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) n42Var.h, new f42(this, (byte) 1));
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        this.c0 = false;
        if (!this.Q) {
            this.Q = true;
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
                a.b.registerReceiver(this.f0, intentFilter, 4);
            } else {
                a.b.registerReceiver(this.f0, intentFilter);
            }
        }
        r6 u = this.b.U2.u();
        r7 a = u.a(0, 2131232503);
        a.N();
        a.I = new q20(this, (byte) 2);
        this.G = a;
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        a.setContentDescription(nd6.M0(2131745532, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i4 = brb.j5;
        asb.X(searchField, i4, wqbVar);
        asb.v(searchField, i4, wqbVar);
        asb.D(searchField, brb.Me, wqbVar);
        if (this.d0) {
            i2 = 2131232108;
        } else {
            i2 = 2131232107;
        }
        r7 a2 = u.a(6, i2);
        this.H = a2;
        a2.setContentDescription(nd6.M0(2131754887, null));
        xl4 xl4Var = new xl4(context, wqbVar);
        this.K = xl4Var;
        addView(xl4Var);
        i42 i42Var = new i42(this, context, xl4Var, wqbVar);
        this.M = i42Var;
        addView(i42Var, dve.c(-1.0f, -1));
        i42Var.setVisibility(8);
        i42Var.setOnTouchListener(new a12((byte) 1));
        j42 j42Var = new j42(this, context, wqbVar, (byte) 0);
        this.s = j42Var;
        j42Var.setSectionsType(2);
        j42Var.setVerticalScrollBarEnabled(false);
        we4 we4Var = new we4(hm.L(56.0f), 0, j42Var);
        this.y = we4Var;
        j42Var.setLayoutManager(we4Var);
        j42Var.setClipToPadding(false);
        n42 n42Var2 = new n42(this, context);
        this.x = n42Var2;
        j42Var.setAdapter(n42Var2);
        addView(j42Var, dve.c(-1.0f, -1));
        j42Var.setVisibility(8);
        j42 j42Var2 = new j42(this, context, wqbVar, (byte) 1);
        this.r = j42Var2;
        j42Var2.t1();
        setBlur3Capture(j42Var2);
        this.d = j42Var2;
        this.h = true;
        this.f = true;
        j42Var2.setSectionsType(2);
        j42Var2.setVerticalScrollBarEnabled(false);
        r32 r32Var = new r32(this, hm.L(56.0f) + hm.m, j42Var2, (byte) 1);
        this.F = r32Var;
        j42Var2.setLayoutManager(r32Var);
        j42Var2.setClipToPadding(false);
        j42Var2.setAdapter(this.w);
        addView(j42Var2, dve.c(-1.0f, -1));
        this.E = new u42(this, context);
        j42Var2.setOnScrollListener(new y(this, (byte) 20));
        j42Var2.setOnItemClickListener(new i99(this) {
            public final v42 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i5, View view) {
                vi4 vi4Var;
                byte b = r2;
                v42 v42Var = this.b;
                switch (b) {
                    case 0:
                        v42Var.Q(i5, view);
                        return;
                    default:
                        xi4 xi4Var = v42Var.I;
                        xi4Var.K0(true);
                        u42 u42Var = v42Var.E;
                        ArrayList arrayList = xi4Var.f3;
                        if (arrayList.isEmpty()) {
                            vi4Var = xi4.k3[i5];
                        } else {
                            vi4Var = (vi4) arrayList.get(i5);
                        }
                        o22 o22Var2 = u42Var.Y.b;
                        ArrayList arrayList2 = u42Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (vi4Var.b((vi4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(vi4Var);
                        o22Var2.U2.setSearchFilter(vi4Var);
                        o22Var2.U2.setSearchFieldText("");
                        u42Var.a0(null, null, true);
                        return;
                }
            }
        });
        j42Var2.setOnItemLongClickListener(new yc1(this, (byte) 18));
        xi4 xi4Var = new xi4(context, wqbVar);
        this.I = xi4Var;
        xi4Var.setOnItemClickListener(new i99(this) {
            public final v42 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i5, View view) {
                vi4 vi4Var;
                byte b = r2;
                v42 v42Var = this.b;
                switch (b) {
                    case 0:
                        v42Var.Q(i5, view);
                        return;
                    default:
                        xi4 xi4Var2 = v42Var.I;
                        xi4Var2.K0(true);
                        u42 u42Var = v42Var.E;
                        ArrayList arrayList = xi4Var2.f3;
                        if (arrayList.isEmpty()) {
                            vi4Var = xi4.k3[i5];
                        } else {
                            vi4Var = (vi4) arrayList.get(i5);
                        }
                        o22 o22Var2 = u42Var.Y.b;
                        ArrayList arrayList2 = u42Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (vi4Var.b((vi4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(vi4Var);
                        o22Var2.U2.setSearchFilter(vi4Var);
                        o22Var2.U2.setSearchFieldText("");
                        u42Var.a0(null, null, true);
                        return;
                }
            }
        });
        asb.h(brb.h5, wqbVar, xi4Var);
        addView(xi4Var, dve.e(-1, 44, 48));
        xi4Var.setTranslationY(-hm.L(44.0f));
        xi4Var.setVisibility(4);
        S();
        a0();
        Y();
    }

    private int getTopForScroll() {
        j42 j42Var = this.r;
        View childAt = j42Var.getChildAt(0);
        xa9 H = j42Var.H(childAt);
        int i = -j42Var.getPaddingTop();
        if (H != null && H.b() == 0) {
            return childAt.getTop() + i;
        }
        return i;
    }

    @Override
    public final void C(int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v42.C(int, int):void");
    }

    @Override
    public final void D() {
        n42 n42Var = this.w;
        if (n42Var != null) {
            n42Var.f();
        }
        u42 u42Var = this.E;
        if (u42Var != null) {
            u42Var.f();
        }
    }

    @Override
    public final void H(g22 g22Var) {
        this.S.clear();
        this.U.clear();
        this.E.S.clear();
        this.T.clear();
        this.w.f.clear();
        S();
        a0();
        Y();
        this.b.U2.setTitle(nd6.M0(2131745353, null));
        this.H.setVisibility(0);
        this.F.g1(0, 0);
    }

    @Override
    public final void J() {
        this.r.A0(0);
    }

    @Override
    public final boolean K(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.S.size();
        HashMap hashMap = this.U;
        if ((size == 0 && hashMap.size() == 0) || this.R == null || this.L) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        for (wh4 wh4Var : hashMap.keySet()) {
            arrayList.add((s67) hashMap.get(wh4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.T);
        o22 o22Var = this.b;
        CharSequence[] charSequenceArr = {o22Var.V0().getText()};
        final ArrayList Y = iu6.d0(o22Var.G3).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return jk.Y(o22Var.G3, o22Var.W0(), o22Var.S0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new rfc() {
            @Override
            public final void a(Object obj) {
                v42 v42Var = v42.this;
                v42Var.L = true;
                v42Var.R.k(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                v42Var.b.a(true);
            }
        }, 0L);
    }

    public final void O(File file) {
        String str;
        File[] listFiles = file.listFiles();
        File j = ad4.j(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    O(file2);
                } else if (!file2.equals(j)) {
                    o42 o42Var = new o42();
                    o42Var.b = file2.getName();
                    o42Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    if (split.length > 1) {
                        str = split[split.length - 1];
                    } else {
                        str = "?";
                    }
                    o42Var.d = str;
                    o42Var.c = hm.i0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        o42Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.w.h).add(o42Var);
                }
            }
        }
    }

    public final boolean P(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ad4.D(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && qp9.i.contains(mimeTypeFromExtension)) {
            if (file.length() > ye7.t1(aec.t0).m4.Z0.f()) {
                new d41(this.b.c, null).u(nd6.a0("TooLargeError", null, 2131743664, new Object[0]), nd6.a0("ErrorRingtoneSizeTooBig", null, 2131751035, Integer.valueOf(ye7.t1(aec.t0).m4.Z0.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= ye7.t1(aec.t0).m4.a1.f() * 1000) {
                return true;
            }
            new d41(this.b.c, null).u(nd6.a0("TooLongError", null, 2131743663, new Object[0]), nd6.a0("ErrorRingtoneDurationTooLong", null, 2131751037, Integer.valueOf(ye7.t1(aec.t0).m4.a1.f())), null).j();
            return false;
        }
        new d41(this.b.c, null).u(nd6.a0("InvalidFormatError", null, 2131748903, new Object[0]), nd6.M0(2131751036, null), null).j();
        return false;
    }

    public final void Q(int i, View view) {
        Object O;
        boolean z;
        zv1 zv1Var;
        boolean z2;
        int i2;
        aa9 adapter = this.r.getAdapter();
        n42 n42Var = this.w;
        if (adapter == n42Var) {
            O = n42Var.E(i);
        } else {
            u42 u42Var = this.E;
            O = u42Var.O(u42Var.S(i), u42Var.Q(i));
        }
        if (O instanceof o42) {
            o42 o42Var = (o42) O;
            File file = o42Var.f;
            if (Build.VERSION.SDK_INT >= 30) {
                z = Environment.isExternalStorageManager();
            } else {
                z = false;
            }
            nv4 nv4Var = null;
            if (!f21.b && (((i2 = o42Var.a) == 2131231077 || i2 == 2131231075) && !z)) {
                o22 o22Var = this.b;
                b22 b22Var = o22Var.o3;
                int i3 = o22Var.G3;
                if (o22Var.E3 != null && o22Var.E1 - o22Var.F1 < 0) {
                    if (!ye7.t1(i3).N3() && ye7.t1(i3).m4.p1.f() > o22Var.F1) {
                        new d41(b22Var, o22Var.J0).f(ye7.t1(i3).m4.p1.f(), new vr0(o22Var, (byte) 5)).j();
                        return;
                    } else {
                        new d41(b22Var, o22Var.J0).t(nd6.M0(2131743663, null), o22Var.J0).j();
                        return;
                    }
                }
                this.R.y();
                return;
            } else if (file == null) {
                int i4 = o42Var.a;
                if (i4 == 2131231074) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    e eVar = this.b.Z1;
                    if (eVar instanceof zv1) {
                        zv1Var = (zv1) eVar;
                    } else {
                        zv1Var = null;
                    }
                    eq eqVar = new eq((byte) 4);
                    if (rv4.n != null) {
                        nv4Var = rv4.n.d;
                    }
                    eqVar.q(nv4Var, new d32((byte) 5));
                    bq6 bq6Var = (bq6) eqVar.f;
                    if (zv1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb8 sb8Var = new sb8(0, bq6Var, hashMap, arrayList, 0, z2, zv1Var, false);
                    sb8Var.m0 = true;
                    sb8Var.t0 = new oz6(this, hashMap, arrayList);
                    sb8Var.k0(this.W, false);
                    e eVar2 = this.b.Z1;
                    if (eVar2 != null) {
                        eVar2.presentFragment(sb8Var);
                    } else {
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            Q.presentFragment(sb8Var);
                        }
                    }
                    this.b.a(true);
                    return;
                } else if (i4 == 2131231076) {
                    l42 l42Var = this.R;
                    if (l42Var != null) {
                        l42Var.S();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    U();
                    m42 m42Var = (m42) te4.l(1, this.w.f);
                    this.b.U2.setTitle(m42Var.b);
                    File file2 = m42Var.a;
                    if (file2 != null) {
                        R(file2);
                    } else {
                        S();
                    }
                    a0();
                    this.F.g1(0, topForScroll);
                    V(2);
                    return;
                }
            } else if (file.isDirectory()) {
                ?? obj = new Object();
                View childAt = this.r.getChildAt(0);
                xa9 H = this.r.H(childAt);
                if (H != null) {
                    H.b();
                    childAt.getTop();
                    obj.a = this.P;
                    obj.b = this.b.U2.getTitle();
                    U();
                    this.w.f.add(obj);
                    if (!R(file)) {
                        this.w.f.remove((Object) obj);
                        return;
                    }
                    V(1);
                    this.b.U2.setTitle(o42Var.b);
                    return;
                }
                return;
            } else {
                T(view, o42Var);
                return;
            }
        }
        T(view, O);
    }

    public final boolean R(File file) {
        File file2;
        n42 n42Var;
        String str;
        this.O = false;
        boolean canRead = file.canRead();
        j42 j42Var = this.r;
        String str2 = null;
        n42 n42Var2 = this.w;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.P = file;
                n42Var2.e.clear();
                Environment.getExternalStorageState();
                hm.y(j42Var);
                this.V = true;
                n42Var2.f();
                return true;
            }
            W(nd6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                W(nd6.M0(2131743502, null));
                return false;
            }
            this.P = file;
            ArrayList arrayList = n42Var2.e;
            ArrayList arrayList2 = n42Var2.f;
            ArrayList arrayList3 = n42Var2.e;
            arrayList.clear();
            File j = ad4.j(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(j)) {
                    n42Var = n42Var2;
                } else {
                    o42 o42Var = new o42();
                    o42Var.b = file3.getName();
                    o42Var.f = file3;
                    if (file3.isDirectory()) {
                        o42Var.a = 2131231073;
                        o42Var.c = nd6.M0(2131750613, str2);
                        n42Var = n42Var2;
                    } else {
                        this.O = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        o42Var.d = str;
                        n42Var = n42Var2;
                        o42Var.c = hm.i0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            o42Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(o42Var);
                }
                i++;
                n42Var2 = n42Var;
                str2 = null;
            }
            n42 n42Var3 = n42Var2;
            o42 o42Var2 = new o42();
            o42Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((m42) b10.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    o42Var2.c = nd6.M0(2131750613, null);
                } else {
                    o42Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                o42Var2.c = nd6.M0(2131750613, null);
            }
            o42Var2.a = 2131231073;
            o42Var2.f = file2;
            arrayList3.add(0, o42Var2);
            if (this.P != null) {
                Collections.sort(n42Var3.e, new f42(this, (byte) 0));
            }
            a0();
            hm.y(j42Var);
            this.V = true;
            int topForScroll = getTopForScroll();
            n42Var3.f();
            this.F.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            W(e.getLocalizedMessage());
            return false;
        }
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v42.S():void");
    }

    public final boolean T(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v42.T(android.view.View, java.lang.Object):boolean");
    }

    public final void U() {
        View m;
        n42 n42Var = this.x;
        n42Var.f.clear();
        ArrayList arrayList = n42Var.f;
        n42 n42Var2 = this.w;
        arrayList.addAll(n42Var2.f);
        ArrayList arrayList2 = n42Var.e;
        arrayList2.clear();
        arrayList2.addAll(n42Var2.e);
        ArrayList arrayList3 = (ArrayList) n42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) n42Var2.h);
        n42Var.f();
        j42 j42Var = this.s;
        j42Var.setVisibility(0);
        j42 j42Var2 = this.r;
        j42Var.setPadding(j42Var2.getPaddingLeft(), j42Var2.getPaddingTop(), j42Var2.getPaddingRight(), j42Var2.getPaddingBottom());
        r32 r32Var = this.F;
        int K0 = r32Var.K0();
        if (K0 >= 0 && (m = r32Var.m(K0)) != null) {
            this.y.g1(K0, m.getTop() - j42Var.getPaddingTop());
        }
    }

    public final void V(final int i) {
        j42 j42Var;
        final float L;
        ValueAnimator ofFloat;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.n = i;
        int i2 = 0;
        while (true) {
            int childCount = getChildCount();
            j42Var = this.r;
            if (i2 < childCount) {
                if (getChildAt(i2) == j42Var) {
                    break;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        j42 j42Var2 = this.s;
        if (i == 1) {
            L = hm.L(150.0f);
            j42Var2.setAlpha(1.0f);
            j42Var2.setScaleX(1.0f);
            j42Var2.setScaleY(1.0f);
            j42Var2.setTranslationX(0.0f);
            removeView(j42Var2);
            addView(j42Var2, i2);
            j42Var2.setVisibility(0);
            j42Var.setTranslationX(L);
            j42Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.g0 = ofFloat;
        } else {
            L = hm.L(150.0f);
            j42Var.setAlpha(0.0f);
            j42Var.setScaleX(0.95f);
            j42Var.setScaleY(0.95f);
            j42Var2.setScaleX(1.0f);
            j42Var2.setScaleY(1.0f);
            j42Var2.setTranslationX(0.0f);
            j42Var2.setAlpha(1.0f);
            removeView(j42Var2);
            addView(j42Var2, i2 + 1);
            j42Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.g0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                v42 v42Var = v42.this;
                j42 j42Var3 = v42Var.r;
                j42 j42Var4 = v42Var.s;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = L * floatValue;
                if (b == 1) {
                    j42Var3.setTranslationX(f);
                    j42Var3.setAlpha(1.0f - floatValue);
                    j42Var3.invalidate();
                    j42Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    j42Var4.setScaleX(f2);
                    j42Var4.setScaleY(f2);
                    return;
                }
                j42Var4.setTranslationX(f);
                j42Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                j42Var4.invalidate();
                j42Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                j42Var3.setScaleX(f3);
                j42Var3.setScaleY(f3);
                j42Var4.invalidate();
            }
        });
        this.g0.addListener(new c91(this, (byte) 17));
        ValueAnimator valueAnimator2 = this.g0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.g0.setInterpolator(r53.f);
        this.g0.start();
    }

    public final void W(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
        String M0 = nd6.M0(2131689472, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = str;
        b10.u(null, 2131747526, alertDialog$Builder, null);
    }

    public final void Y() {
        aa9 adapter = this.r.getAdapter();
        int i = 0;
        boolean z = true;
        u42 u42Var = this.E;
        if (adapter != u42Var ? this.w.b() != 1 : !(u42Var.s.isEmpty() && u42Var.Q.isEmpty())) {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.M.setVisibility(i);
        Z();
    }

    public final void Z() {
        View childAt;
        i42 i42Var = this.M;
        if (i42Var.getVisibility() != 0 || (childAt = this.r.getChildAt(0)) == null) {
            return;
        }
        float translationY = i42Var.getTranslationY();
        this.N = (childAt.getTop() + (i42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        i42Var.setTranslationY(translationY);
    }

    public final void a0() {
        int i;
        r7 r7Var = this.G;
        if (r7Var != null && !r7Var.w()) {
            if (!this.O && !this.w.f.isEmpty()) {
                i = 8;
            } else {
                i = 0;
            }
            r7Var.setVisibility(i);
        }
    }

    @Override
    public final void d() {
        r7 r7Var = this.G;
        if (r7Var != null) {
            try {
                if (r7Var.getSearchField() != null) {
                    r7Var.getSearchField().setCursorColor(brb.v0(brb.j5, this.a));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override
    public int getButtonsHideOffset() {
        return hm.L(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        j42 j42Var = this.r;
        if (j42Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = j42Var.getChildAt(0);
        e99 e99Var = (e99) j42Var.H(childAt);
        int y = ((((int) childAt.getY()) - hm.m) - hm.L(4.0f)) - hm.L(8.0f);
        if (y > 0 && e99Var != null && e99Var.b() == 0) {
            i = y;
        }
        if (y < 0 || e99Var == null || e99Var.b() != 0) {
            y = i;
        }
        return hm.L(13.0f) + y;
    }

    @Override
    public int getFirstOffset() {
        return hm.L(5.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return this.U.size() + this.S.size();
    }

    @Override
    public ArrayList<csb> getThemeDescriptions() {
        ArrayList<csb> arrayList = new ArrayList<>();
        arrayList.add(new csb(this.G.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.j5));
        int i = brb.A5;
        j42 j42Var = this.r;
        arrayList.add(new csb(j42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(j42Var, 32, new Class[]{kfa.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.b7));
        arrayList.add(new csb(j42Var, 48, new Class[]{kfa.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.a7));
        arrayList.add(new csb(j42Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.i6));
        arrayList.add(new csb(j42Var, 0, new Class[]{View.class}, brb.j0, (Drawable[]) null, (bsb) null, brb.d7));
        arrayList.add(new csb(j42Var, 4, new Class[]{tha.class}, new String[]{"nameTextView"}, (Drawable[]) null, (bsb) null, brb.G6));
        arrayList.add(new csb(j42Var, 4, new Class[]{tha.class}, new String[]{"dateTextView"}, (Drawable[]) null, (bsb) null, brb.A6));
        arrayList.add(new csb(j42Var, 8192, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.i7));
        arrayList.add(new csb(j42Var, 16384, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.k7));
        arrayList.add(new csb(j42Var, 8, new Class[]{tha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bsb) null, brb.qj));
        arrayList.add(new csb(j42Var, 40, new Class[]{tha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bsb) null, brb.rj));
        arrayList.add(new csb(j42Var, 4, new Class[]{tha.class}, new String[]{"extTextView"}, (Drawable[]) null, (bsb) null, brb.sj));
        return arrayList;
    }

    @Override
    public final int j() {
        return 1;
    }

    @Override
    public final boolean k() {
        n42 n42Var = this.w;
        if (n42Var.f.size() <= 0) {
            return false;
        }
        U();
        m42 m42Var = (m42) te4.l(1, n42Var.f);
        this.b.U2.setTitle(m42Var.b);
        int topForScroll = getTopForScroll();
        File file = m42Var.a;
        if (file != null) {
            R(file);
        } else {
            S();
        }
        a0();
        this.F.g1(0, topForScroll);
        V(2);
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Z();
    }

    @Override
    public final void p() {
        try {
            if (this.Q) {
                a.b.unregisterReceiver(this.f0);
                this.Q = false;
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        this.b.U2.p(true);
        r6 u = this.b.U2.u();
        u.removeView(this.H);
        u.removeView(this.G);
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.a0 = z;
    }

    public void setDelegate(l42 l42Var) {
        this.R = l42Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.W = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    @Override
    public final void u() {
        this.H.setVisibility(8);
        this.G.setVisibility(8);
    }

    @Override
    public final void w(int i) {
        int i2;
        if (i == 6) {
            rha.I0 = !rha.I0;
            SharedPreferences.Editor edit = ye7.f1().edit();
            edit.putBoolean("sortFilesByName", rha.I0);
            edit.apply();
            this.d0 = rha.I0;
            n42 n42Var = this.w;
            Collections.sort((ArrayList) n42Var.h, new f42(this, (byte) 1));
            if (this.P != null) {
                Collections.sort(n42Var.e, new f42(this, (byte) 0));
            }
            n42Var.f();
            if (this.d0) {
                i2 = 2131232108;
            } else {
                i2 = 2131232107;
            }
            this.H.setIcon(i2);
        }
    }
}
