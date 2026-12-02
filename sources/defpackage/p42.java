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
public final class p42 extends x12 {
    public byte J;
    public final d42 K;
    public final d42 L;
    public final h42 M;
    public final h42 N;
    public final qf4 O;
    public final o42 P;
    public final l32 Q;
    public final sqa R;
    public final sqa S;
    public final sj4 T;
    public AnimatorSet U;
    public final rm4 V;
    public boolean W;
    public final c42 a0;
    public float b0;
    public boolean c0;
    public File d0;
    public boolean e0;
    public f42 f0;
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
    public final zj s0;
    public ValueAnimator t0;
    public boolean u0;

    public p42(int i, j22 j22Var, atb atbVar, Context context) {
        super(j22Var, atbVar, context);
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
        this.s0 = new zj(this, (byte) 3);
        h42 h42Var = new h42(this, context);
        this.M = h42Var;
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
        this.q0 = wja.I0;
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
                            if (j <= fg7.s1(dgc.t0).l4.b1.f() * 1000) {
                                try {
                                    if (j2 <= fg7.s1(dgc.t0).l4.a1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        i42 i42Var = new i42();
                                        i42Var.b = file.getName();
                                        i42Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        if (split.length > 1) {
                                            str = split[split.length - 1];
                                        } else {
                                            str = "?";
                                        }
                                        i42Var.d = str;
                                        i42Var.c = gl.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            i42Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.M.h).add(i42Var);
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
                    zd4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) h42Var.h, new z32(this, (byte) 1));
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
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
        rqa F = this.d.h2.F();
        sqa a = F.a(0, 2131232506);
        a.N();
        a.E0 = new b20(this, (byte) 2);
        this.R = a;
        a.setSearchFieldHint(ue6.M0(2131745551, null));
        a.setContentDescription(ue6.M0(2131745551, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i4 = etb.j5;
        cub.X(searchField, i4, atbVar);
        cub.v(searchField, i4, atbVar);
        cub.D(searchField, etb.Me, atbVar);
        if (this.q0) {
            i2 = 2131232110;
        } else {
            i2 = 2131232109;
        }
        sqa a2 = F.a(6, i2);
        this.S = a2;
        a2.setContentDescription(ue6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        rm4 rm4Var = new rm4(context, atbVar);
        this.V = rm4Var;
        addView(rm4Var);
        c42 c42Var = new c42(this, context, rm4Var, atbVar);
        this.a0 = c42Var;
        addView(c42Var, vxe.c(-1.0f, -1));
        c42Var.setVisibility(8);
        c42Var.setOnTouchListener(new q02((byte) 1));
        d42 d42Var = new d42(this, context, atbVar, (byte) 0);
        this.L = d42Var;
        d42Var.setSectionsType(2);
        d42Var.setVerticalScrollBarEnabled(false);
        qf4 qf4Var = new qf4(gl.M(56.0f), 0, d42Var);
        this.O = qf4Var;
        d42Var.setLayoutManager(qf4Var);
        d42Var.setClipToPadding(false);
        h42 h42Var2 = new h42(this, context);
        this.N = h42Var2;
        d42Var.setAdapter(h42Var2);
        addView(d42Var, vxe.c(-1.0f, -1));
        d42Var.setVisibility(8);
        d42 d42Var2 = new d42(this, context, atbVar, (byte) 1);
        this.K = d42Var2;
        d42Var2.x1();
        setBlur3Capture(d42Var2);
        this.r = true;
        this.n = true;
        d42Var2.setSectionsType(2);
        d42Var2.setVerticalScrollBarEnabled(false);
        l32 l32Var = new l32(this, gl.M(56.0f) + this.d.T.c, d42Var2, (byte) 1);
        this.Q = l32Var;
        d42Var2.setLayoutManager(l32Var);
        d42Var2.setClipToPadding(false);
        d42Var2.setAdapter(this.M);
        addView(d42Var2, vxe.c(-1.0f, -1));
        this.P = new o42(this, context);
        d42Var2.setOnScrollListener(new y(this, (byte) 20));
        d42Var2.setOnItemClickListener(new ib9(this) {
            public final p42 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i5, View view) {
                qj4 qj4Var;
                byte b = r2;
                p42 p42Var = this.b;
                switch (b) {
                    case 0:
                        p42Var.e0(i5, view);
                        return;
                    default:
                        sj4 sj4Var = p42Var.T;
                        sj4Var.M0(true);
                        o42 o42Var = p42Var.P;
                        ArrayList arrayList = sj4Var.f3;
                        if (arrayList.isEmpty()) {
                            qj4Var = sj4.k3[i5];
                        } else {
                            qj4Var = (qj4) arrayList.get(i5);
                        }
                        j22 j22Var2 = o42Var.Y.d;
                        ArrayList arrayList2 = o42Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (qj4Var.b((qj4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(qj4Var);
                        j22Var2.h2.setSearchFilter(qj4Var);
                        j22Var2.h2.setSearchFieldText("");
                        o42Var.a0(null, null, true);
                        return;
                }
            }
        });
        d42Var2.setOnItemLongClickListener(new fe1(this, (byte) 16));
        sj4 sj4Var = new sj4(context, atbVar);
        this.T = sj4Var;
        sj4Var.setOnItemClickListener(new ib9(this) {
            public final p42 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i5, View view) {
                qj4 qj4Var;
                byte b = r2;
                p42 p42Var = this.b;
                switch (b) {
                    case 0:
                        p42Var.e0(i5, view);
                        return;
                    default:
                        sj4 sj4Var2 = p42Var.T;
                        sj4Var2.M0(true);
                        o42 o42Var = p42Var.P;
                        ArrayList arrayList = sj4Var2.f3;
                        if (arrayList.isEmpty()) {
                            qj4Var = sj4.k3[i5];
                        } else {
                            qj4Var = (qj4) arrayList.get(i5);
                        }
                        j22 j22Var2 = o42Var.Y.d;
                        ArrayList arrayList2 = o42Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (qj4Var.b((qj4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(qj4Var);
                        j22Var2.h2.setSearchFilter(qj4Var);
                        j22Var2.h2.setSearchFieldText("");
                        o42Var.a0(null, null, true);
                        return;
                }
            }
        });
        cub.h(etb.h5, atbVar, sj4Var);
        addView(sj4Var, vxe.e(-1, 44, 48));
        sj4Var.setTranslationY(-gl.M(44.0f));
        sj4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        d42 d42Var = this.K;
        View childAt = d42Var.getChildAt(0);
        zc9 H = d42Var.H(childAt);
        int i = -d42Var.getPaddingTop();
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
            wja.I0 = !wja.I0;
            SharedPreferences.Editor edit = fg7.e1().edit();
            edit.putBoolean("sortFilesByName", wja.I0);
            edit.apply();
            this.q0 = wja.I0;
            h42 h42Var = this.M;
            Collections.sort((ArrayList) h42Var.h, new z32(this, (byte) 1));
            if (this.d0 != null) {
                Collections.sort(h42Var.e, new z32(this, (byte) 0));
            }
            h42Var.f();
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
        j22 j22Var = this.d;
        lqa lqaVar = j22Var.h2;
        s12 s12Var = j22Var.y2;
        if (!lqaVar.N && s12Var.Q() <= gl.M(20.0f)) {
            z = false;
        } else {
            z = true;
        }
        j22Var.J = !z;
        if (!z && s12Var.Q() <= gl.M(20.0f)) {
            if (j22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - gl.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        } else {
            M = gl.M(56.0f);
        }
        this.K.w1(0, M + j22Var.T.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.T.getLayoutParams()).topMargin = j22Var.N0() + j22Var.T.c;
    }

    @Override
    public final void O() {
        h42 h42Var = this.M;
        if (h42Var != null) {
            h42Var.f();
        }
        o42 o42Var = this.P;
        if (o42Var != null) {
            o42Var.f();
        }
    }

    @Override
    public final void T(x12 x12Var) {
        this.g0.clear();
        this.i0.clear();
        this.P.S.clear();
        this.h0.clear();
        this.M.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(ue6.M0(2131745372, null));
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
        for (ri4 ri4Var : hashMap.keySet()) {
            arrayList.add((z77) hashMap.get(ri4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.h0);
        j22 j22Var = this.d;
        CharSequence[] charSequenceArr = {j22Var.j0().getText()};
        final ArrayList Y = nv6.d0(j22Var.N2).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return ij.Y(j22Var.N2, j22Var.k0(), j22Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new vhc() {
            @Override
            public final void a(Object obj) {
                p42 p42Var = p42.this;
                p42Var.W = true;
                p42Var.f0.k(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                p42Var.d.W(true);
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
        File k = ud4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    i42 i42Var = new i42();
                    i42Var.b = file2.getName();
                    i42Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    if (split.length > 1) {
                        str = split[split.length - 1];
                    } else {
                        str = "?";
                    }
                    i42Var.d = str;
                    i42Var.c = gl.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        i42Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.M.h).add(i42Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ud4.E(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && rr9.i.contains(mimeTypeFromExtension)) {
            if (file.length() > fg7.s1(dgc.t0).l4.a1.f()) {
                new p31(this.d.b, null).u(ue6.a0("TooLargeError", null, 2131743683, new Object[0]), ue6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(fg7.s1(dgc.t0).l4.a1.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= fg7.s1(dgc.t0).l4.b1.f() * 1000) {
                return true;
            }
            new p31(this.d.b, null).u(ue6.a0("TooLongError", null, 2131743682, new Object[0]), ue6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(fg7.s1(dgc.t0).l4.b1.f())), null).j();
            return false;
        }
        new p31(this.d.b, null).u(ue6.a0("InvalidFormatError", null, 2131748927, new Object[0]), ue6.M0(2131751060, null), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        boolean z;
        ov1 ov1Var;
        boolean z2;
        int i2;
        cc9 adapter = this.K.getAdapter();
        h42 h42Var = this.M;
        if (adapter == h42Var) {
            O = h42Var.E(i);
        } else {
            o42 o42Var = this.P;
            O = o42Var.O(o42Var.S(i), o42Var.Q(i));
        }
        if (O instanceof i42) {
            i42 i42Var = (i42) O;
            File file = i42Var.f;
            if (Build.VERSION.SDK_INT >= 30) {
                z = Environment.isExternalStorageManager();
            } else {
                z = false;
            }
            String str = null;
            jw4 jw4Var = null;
            if (!r11.b && (((i2 = i42Var.a) == 2131231079 || i2 == 2131231077) && !z)) {
                j22 j22Var = this.d;
                s12 s12Var = j22Var.y2;
                atb atbVar = j22Var.a;
                int i3 = j22Var.N2;
                if (j22Var.L2 != null && j22Var.L0 - j22Var.M0 < 0) {
                    if (!fg7.s1(i3).M3() && fg7.s1(i3).l4.q1.f() > j22Var.M0) {
                        new p31(s12Var, atbVar).f(fg7.s1(i3).l4.q1.f(), new gr0(j22Var, (byte) 8)).j();
                        return;
                    } else {
                        psb.y(null, 2131743682, new p31(s12Var, atbVar), atbVar);
                        return;
                    }
                }
                this.f0.z();
                return;
            } else if (file == null) {
                int i4 = i42Var.a;
                if (i4 == 2131231076) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    e eVar = this.d.k1;
                    if (eVar instanceof ov1) {
                        ov1Var = (ov1) eVar;
                    } else {
                        ov1Var = null;
                    }
                    dp dpVar = new dp((byte) 4);
                    if (nw4.n != null) {
                        jw4Var = nw4.n.d;
                    }
                    dpVar.q(jw4Var, new x22((byte) 5));
                    hr6 hr6Var = (hr6) dpVar.f;
                    if (ov1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ud8 ud8Var = new ud8(0, hr6Var, hashMap, arrayList, 0, z2, ov1Var, false);
                    ud8Var.m0 = true;
                    ud8Var.t0 = new u07(this, hashMap, arrayList);
                    ud8Var.k0(this.k0, false);
                    e eVar2 = this.d.k1;
                    if (eVar2 != null) {
                        eVar2.presentFragment(ud8Var);
                    } else {
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            Q.presentFragment(ud8Var);
                        }
                    }
                    this.d.W(true);
                    return;
                } else if (i4 == 2131231078) {
                    f42 f42Var = this.f0;
                    if (f42Var != null) {
                        f42Var.T();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    i0();
                    g42 g42Var = (g42) nf4.m(1, this.M.f);
                    setHeaderTitle(g42Var.b);
                    File file2 = g42Var.a;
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
                zc9 H = this.K.H(childAt);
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
                    setHeaderTitle(i42Var.b);
                    return;
                }
                return;
            } else {
                h0(view, i42Var);
                return;
            }
        }
        h0(view, O);
    }

    public final boolean f0(File file) {
        File file2;
        h42 h42Var;
        String str;
        this.c0 = false;
        boolean canRead = file.canRead();
        d42 d42Var = this.K;
        String str2 = null;
        h42 h42Var2 = this.M;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.d0 = file;
                h42Var2.e.clear();
                Environment.getExternalStorageState();
                gl.y(d42Var);
                this.j0 = true;
                h42Var2.f();
                return true;
            }
            k0(ue6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(ue6.M0(2131743521, null));
                return false;
            }
            this.d0 = file;
            ArrayList arrayList = h42Var2.e;
            ArrayList arrayList2 = h42Var2.f;
            ArrayList arrayList3 = h42Var2.e;
            arrayList.clear();
            File k = ud4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    h42Var = h42Var2;
                } else {
                    i42 i42Var = new i42();
                    i42Var.b = file3.getName();
                    i42Var.f = file3;
                    if (file3.isDirectory()) {
                        i42Var.a = 2131231075;
                        i42Var.c = ue6.M0(2131750637, str2);
                        h42Var = h42Var2;
                    } else {
                        this.c0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        i42Var.d = str;
                        h42Var = h42Var2;
                        i42Var.c = gl.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            i42Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(i42Var);
                }
                i++;
                h42Var2 = h42Var;
                str2 = null;
            }
            h42 h42Var3 = h42Var2;
            i42 i42Var2 = new i42();
            i42Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((g42) m00.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    i42Var2.c = ue6.M0(2131750637, null);
                } else {
                    i42Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                i42Var2.c = ue6.M0(2131750637, null);
            }
            i42Var2.a = 2131231075;
            i42Var2.f = file2;
            arrayList3.add(0, i42Var2);
            if (this.d0 != null) {
                Collections.sort(h42Var3.e, new z32(this, (byte) 0));
            }
            n0();
            gl.y(d42Var);
            this.j0 = true;
            int topForScroll = getTopForScroll();
            h42Var3.f();
            this.Q.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            k0(e.getLocalizedMessage());
            return false;
        }
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p42.g0():void");
    }

    @Override
    public int getButtonsHideOffset() {
        return gl.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        d42 d42Var = this.K;
        if (d42Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = d42Var.getChildAt(0);
        eb9 eb9Var = (eb9) d42Var.H(childAt);
        int y = ((((int) childAt.getY()) - this.d.T.c) - gl.M(4.0f)) - gl.M(8.0f);
        if (y > 0 && eb9Var != null && eb9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || eb9Var == null || eb9Var.b() != 0) {
            y = i;
        }
        return gl.M(13.0f) + y;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(5.0f) + getListTopPadding();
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
    public ArrayList<eub> getThemeDescriptions() {
        ArrayList<eub> arrayList = new ArrayList<>();
        arrayList.add(new eub(this.R.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.j5));
        int i = etb.A5;
        d42 d42Var = this.K;
        arrayList.add(new eub(d42Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(d42Var, 32, new Class[]{pha.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.b7));
        arrayList.add(new eub(d42Var, 48, new Class[]{pha.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.a7));
        arrayList.add(new eub(d42Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.i6));
        arrayList.add(new eub(d42Var, 0, new Class[]{View.class}, etb.j0, (Drawable[]) null, (dub) null, etb.d7));
        arrayList.add(new eub(d42Var, 4, new Class[]{yja.class}, new String[]{"nameTextView"}, (Drawable[]) null, (dub) null, etb.G6));
        arrayList.add(new eub(d42Var, 4, new Class[]{yja.class}, new String[]{"dateTextView"}, (Drawable[]) null, (dub) null, etb.A6));
        arrayList.add(new eub(d42Var, 8192, new Class[]{yja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.i7));
        arrayList.add(new eub(d42Var, 16384, new Class[]{yja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.k7));
        arrayList.add(new eub(d42Var, 8, new Class[]{yja.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dub) null, etb.qj));
        arrayList.add(new eub(d42Var, 40, new Class[]{yja.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dub) null, etb.rj));
        arrayList.add(new eub(d42Var, 4, new Class[]{yja.class}, new String[]{"extTextView"}, (Drawable[]) null, (dub) null, etb.sj));
        return arrayList;
    }

    public final boolean h0(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p42.h0(android.view.View, java.lang.Object):boolean");
    }

    @Override
    public final void i() {
        sqa sqaVar = this.R;
        if (sqaVar != null) {
            try {
                if (sqaVar.getSearchField() != null) {
                    sqaVar.getSearchField().setCursorColor(etb.v0(etb.j5, this.c));
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        h42 h42Var = this.N;
        h42Var.f.clear();
        ArrayList arrayList = h42Var.f;
        h42 h42Var2 = this.M;
        arrayList.addAll(h42Var2.f);
        ArrayList arrayList2 = h42Var.e;
        arrayList2.clear();
        arrayList2.addAll(h42Var2.e);
        ArrayList arrayList3 = (ArrayList) h42Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) h42Var2.h);
        h42Var.f();
        d42 d42Var = this.L;
        d42Var.setVisibility(0);
        d42 d42Var2 = this.K;
        d42Var.setPadding(d42Var2.getPaddingLeft(), d42Var2.getPaddingTop(), d42Var2.getPaddingRight(), d42Var2.getPaddingBottom());
        l32 l32Var = this.Q;
        int K0 = l32Var.K0();
        if (K0 >= 0 && (m = l32Var.m(K0)) != null) {
            this.O.g1(K0, m.getTop() - d42Var.getPaddingTop());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        d42 d42Var = this.L;
        int indexOfChild = indexOfChild(d42Var);
        d42 d42Var2 = this.K;
        if (indexOfChild < indexOfChild(d42Var2)) {
            arrayList.add(d42Var);
            arrayList.add(d42Var2);
            return;
        }
        arrayList.add(d42Var2);
        arrayList.add(d42Var);
    }

    public final void j0(final int i) {
        d42 d42Var;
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
            d42Var = this.K;
            if (i2 < childCount) {
                if (getChildAt(i2) == d42Var) {
                    break;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        d42 d42Var2 = this.L;
        if (i == 1) {
            M = gl.M(150.0f);
            d42Var2.setAlpha(1.0f);
            d42Var2.setScaleX(1.0f);
            d42Var2.setScaleY(1.0f);
            d42Var2.setTranslationX(0.0f);
            removeView(d42Var2);
            addView(d42Var2, i2);
            d42Var2.setVisibility(0);
            d42Var.setTranslationX(M);
            d42Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.t0 = ofFloat;
        } else {
            M = gl.M(150.0f);
            d42Var.setAlpha(0.0f);
            d42Var.setScaleX(0.95f);
            d42Var.setScaleY(0.95f);
            d42Var2.setScaleX(1.0f);
            d42Var2.setScaleY(1.0f);
            d42Var2.setTranslationX(0.0f);
            d42Var2.setAlpha(1.0f);
            removeView(d42Var2);
            addView(d42Var2, i2 + 1);
            d42Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.t0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                p42 p42Var = p42.this;
                d42 d42Var3 = p42Var.K;
                d42 d42Var4 = p42Var.L;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    d42Var3.setTranslationX(f);
                    d42Var3.setAlpha(1.0f - floatValue);
                    d42Var3.invalidate();
                    d42Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    d42Var4.setScaleX(f2);
                    d42Var4.setScaleY(f2);
                    return;
                }
                d42Var4.setTranslationX(f);
                d42Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                d42Var4.invalidate();
                d42Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                d42Var3.setScaleX(f3);
                d42Var3.setScaleY(f3);
                d42Var4.invalidate();
            }
        });
        this.t0.addListener(new n81(this, (byte) 16));
        ValueAnimator valueAnimator2 = this.t0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.t0.setInterpolator(q53.f);
        this.t0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = ue6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = str;
        m00.u(null, 2131747545, alertDialog$Builder, null);
    }

    public final void l0() {
        cc9 adapter = this.K.getAdapter();
        int i = 0;
        boolean z = true;
        o42 o42Var = this.P;
        if (adapter != o42Var ? this.M.b() != 1 : !(o42Var.s.isEmpty() && o42Var.Q.isEmpty())) {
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
        c42 c42Var = this.a0;
        if (c42Var.getVisibility() != 0 || (childAt = this.K.getChildAt(0)) == null) {
            return;
        }
        float translationY = c42Var.getTranslationY();
        this.b0 = (childAt.getTop() + (c42Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        c42Var.setTranslationY(translationY);
    }

    public final void n0() {
        int i;
        sqa sqaVar = this.R;
        if (sqaVar != null && !sqaVar.w()) {
            if (this.u0 && (this.c0 || this.M.f.isEmpty())) {
                i = 0;
            } else {
                i = 8;
            }
            sqaVar.setVisibility(i);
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
        h42 h42Var = this.M;
        if (h42Var.f.size() <= 0) {
            return false;
        }
        i0();
        g42 g42Var = (g42) nf4.m(1, h42Var.f);
        setHeaderTitle(g42Var.b);
        int topForScroll = getTopForScroll();
        File file = g42Var.a;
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

    public void setDelegate(f42 f42Var) {
        this.f0 = f42Var;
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
            zd4.g(e, true);
        }
        this.d.h2.x(true);
        rqa F = this.d.h2.F();
        F.removeView(this.S);
        F.removeView(this.R);
    }
}
