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
public final class j62 extends r32 {
    public byte M;
    public final x52 N;
    public final x52 O;
    public final b62 P;
    public final b62 Q;
    public final il4 R;
    public final i62 S;
    public final f52 T;
    public final g3b U;
    public final g3b V;
    public final jp4 W;
    public AnimatorSet a0;
    public final js4 b0;
    public boolean c0;
    public final w52 d0;
    public float e0;
    public boolean f0;
    public File g0;
    public boolean h0;
    public z52 i0;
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
    public final vk v0;
    public ValueAnimator w0;
    public boolean x0;

    public j62(int i, d42 d42Var, f6c f6cVar, Context context) {
        super(d42Var, f6cVar, context);
        boolean z;
        boolean z2;
        int i2;
        Cursor cursor;
        String str;
        this.h0 = false;
        this.j0 = new HashMap();
        this.k0 = new ArrayList();
        this.l0 = new HashMap();
        this.n0 = -1;
        this.r0 = -1;
        int i3 = 3;
        this.v0 = new vk(this, (byte) 3);
        b62 b62Var = new b62(this, context);
        this.P = b62Var;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.p0 = z;
        if (i == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.u0 = z2;
        this.t0 = hwa.I0;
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
                            if (j <= ep7.s1(ztc.w0).q4.c1.f() * 1000) {
                                try {
                                    if (j2 <= ep7.s1(ztc.w0).q4.b1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        c62 c62Var = new c62();
                                        c62Var.b = file.getName();
                                        c62Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        if (split.length > 1) {
                                            str = split[split.length - 1];
                                        } else {
                                            str = "?";
                                        }
                                        c62Var.d = str;
                                        c62Var.c = cm.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            c62Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.P.h).add(c62Var);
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
                    pj4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) b62Var.h, new t52(this, (byte) 1));
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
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
        f3b C = this.d.k2.C();
        g3b a = C.a(0, 2131232516);
        a.N();
        a.H0 = new i30(this, (byte) 2);
        this.U = a;
        a.setSearchFieldHint(on6.M0(2131745440, null));
        a.setContentDescription(on6.M0(2131745440, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i4 = j6c.d5;
        m7c.X(searchField, i4, f6cVar);
        m7c.v(searchField, i4, f6cVar);
        m7c.D(searchField, j6c.Ge, f6cVar);
        if (this.t0) {
            i2 = 2131232116;
        } else {
            i2 = 2131232115;
        }
        g3b a2 = C.a(6, i2);
        this.V = a2;
        a2.setContentDescription(on6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        js4 js4Var = new js4(context, f6cVar);
        this.b0 = js4Var;
        addView(js4Var);
        w52 w52Var = new w52(this, context, js4Var, f6cVar);
        this.d0 = w52Var;
        addView(w52Var, zdf.c(-1.0f, -1));
        w52Var.setVisibility(8);
        w52Var.setOnTouchListener(new bsc((byte) 1));
        x52 x52Var = new x52(this, context, f6cVar, (byte) 0);
        this.O = x52Var;
        x52Var.setSectionsType(2);
        x52Var.setVerticalScrollBarEnabled(false);
        il4 il4Var = new il4(cm.M(56.0f), 0, x52Var);
        this.R = il4Var;
        x52Var.setLayoutManager(il4Var);
        x52Var.setClipToPadding(false);
        b62 b62Var2 = new b62(this, context);
        this.Q = b62Var2;
        x52Var.setAdapter(b62Var2);
        addView(x52Var, zdf.c(-1.0f, -1));
        x52Var.setVisibility(8);
        x52 x52Var2 = new x52(this, context, f6cVar, (byte) 1);
        this.N = x52Var2;
        x52Var2.y1();
        setBlur3Capture(x52Var2);
        this.r = true;
        this.n = true;
        x52Var2.setSectionsType(2);
        x52Var2.setVerticalScrollBarEnabled(false);
        f52 f52Var = new f52(this, cm.M(56.0f) + this.d.W.c, x52Var2, (byte) 1);
        this.T = f52Var;
        x52Var2.setLayoutManager(f52Var);
        x52Var2.setClipToPadding(false);
        x52Var2.setAdapter(this.P);
        addView(x52Var2, zdf.c(-1.0f, -1));
        this.S = new i62(this, context);
        x52Var2.setOnScrollListener(new x(this, (byte) 20));
        x52Var2.setOnItemClickListener(new pm9(this) {
            public final j62 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i5, View view) {
                hp4 hp4Var;
                byte b = r2;
                j62 j62Var = this.b;
                switch (b) {
                    case 0:
                        j62Var.e0(i5, view);
                        return;
                    default:
                        jp4 jp4Var = j62Var.W;
                        jp4Var.O0(true);
                        i62 i62Var = j62Var.S;
                        ArrayList arrayList = jp4Var.j3;
                        if (arrayList.isEmpty()) {
                            hp4Var = jp4.o3[i5];
                        } else {
                            hp4Var = (hp4) arrayList.get(i5);
                        }
                        d42 d42Var2 = i62Var.b0.d;
                        ArrayList arrayList2 = i62Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (hp4Var.b((hp4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(hp4Var);
                        d42Var2.k2.setSearchFilter(hp4Var);
                        d42Var2.k2.setSearchFieldText("");
                        i62Var.a0(null, null, true);
                        return;
                }
            }
        });
        x52Var2.setOnItemLongClickListener(new wf1(this, (byte) 15));
        jp4 jp4Var = new jp4(context, f6cVar);
        this.W = jp4Var;
        jp4Var.setOnItemClickListener(new pm9(this) {
            public final j62 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i5, View view) {
                hp4 hp4Var;
                byte b = r2;
                j62 j62Var = this.b;
                switch (b) {
                    case 0:
                        j62Var.e0(i5, view);
                        return;
                    default:
                        jp4 jp4Var2 = j62Var.W;
                        jp4Var2.O0(true);
                        i62 i62Var = j62Var.S;
                        ArrayList arrayList = jp4Var2.j3;
                        if (arrayList.isEmpty()) {
                            hp4Var = jp4.o3[i5];
                        } else {
                            hp4Var = (hp4) arrayList.get(i5);
                        }
                        d42 d42Var2 = i62Var.b0.d;
                        ArrayList arrayList2 = i62Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (hp4Var.b((hp4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(hp4Var);
                        d42Var2.k2.setSearchFilter(hp4Var);
                        d42Var2.k2.setSearchFieldText("");
                        i62Var.a0(null, null, true);
                        return;
                }
            }
        });
        m7c.h(j6c.b5, f6cVar, jp4Var);
        addView(jp4Var, zdf.e(-1, 44, 48));
        jp4Var.setTranslationY(-cm.M(44.0f));
        jp4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        x52 x52Var = this.N;
        View childAt = x52Var.getChildAt(0);
        co9 J = x52Var.J(childAt);
        int i = -x52Var.getPaddingTop();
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
            n0();
        } else {
            this.U.setVisibility(8);
        }
    }

    @Override
    public final void I(int i) {
        int i2;
        if (i == 6) {
            hwa.I0 = !hwa.I0;
            SharedPreferences.Editor edit = ep7.e1().edit();
            edit.putBoolean("sortFilesByName", hwa.I0);
            edit.apply();
            this.t0 = hwa.I0;
            b62 b62Var = this.P;
            Collections.sort((ArrayList) b62Var.h, new t52(this, (byte) 1));
            if (this.g0 != null) {
                Collections.sort(b62Var.e, new t52(this, (byte) 0));
            }
            b62Var.f();
            if (this.t0) {
                i2 = 2131232116;
            } else {
                i2 = 2131232115;
            }
            this.V.setIcon(i2);
        }
    }

    @Override
    public final void M(int i, int i2) {
        boolean z;
        int M;
        int i3;
        d42 d42Var = this.d;
        z2b z2bVar = d42Var.k2;
        m32 m32Var = d42Var.B2;
        if (!z2bVar.Q && m32Var.J() <= cm.M(20.0f)) {
            z = false;
        } else {
            z = true;
        }
        d42Var.M = !z;
        if (!z && m32Var.J() <= cm.M(20.0f)) {
            if (d42Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - cm.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        } else {
            M = cm.M(56.0f);
        }
        this.N.x1(0, M + d42Var.W.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.W.getLayoutParams()).topMargin = d42Var.N0() + d42Var.W.c;
    }

    @Override
    public final void N() {
        b62 b62Var = this.P;
        if (b62Var != null) {
            b62Var.f();
        }
        i62 i62Var = this.S;
        if (i62Var != null) {
            i62Var.f();
        }
    }

    @Override
    public final void T(r32 r32Var) {
        this.j0.clear();
        this.l0.clear();
        this.S.V.clear();
        this.k0.clear();
        this.P.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(on6.M0(2131745255, null));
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
        for (ho4 ho4Var : hashMap.keySet()) {
            arrayList.add((ug7) hashMap.get(ho4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.k0);
        d42 d42Var = this.d;
        CharSequence[] charSequenceArr = {d42Var.i0().getText()};
        final ArrayList Y = l47.d0(d42Var.Q2).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return ek.Y(d42Var.Q2, d42Var.j0(), d42Var.e0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new yvc() {
            @Override
            public final void a(Object obj) {
                j62 j62Var = j62.this;
                j62Var.c0 = true;
                j62Var.i0.m(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                j62Var.d.V(true);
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
        File k = kj4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    c62 c62Var = new c62();
                    c62Var.b = file2.getName();
                    c62Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    if (split.length > 1) {
                        str = split[split.length - 1];
                    } else {
                        str = "?";
                    }
                    c62Var.d = str;
                    c62Var.c = cm.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        c62Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.P.h).add(c62Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(kj4.E(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && t2a.i.contains(mimeTypeFromExtension)) {
            if (file.length() > ep7.s1(ztc.w0).q4.b1.f()) {
                new d51(this.d.b, null).u(on6.a0("TooLargeError", null, 2131743563, new Object[0]), on6.a0("ErrorRingtoneSizeTooBig", null, 2131751061, Integer.valueOf(ep7.s1(ztc.w0).q4.b1.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= ep7.s1(ztc.w0).q4.c1.f() * 1000) {
                return true;
            }
            new d51(this.d.b, null).u(on6.a0("TooLongError", null, 2131743562, new Object[0]), on6.a0("ErrorRingtoneDurationTooLong", null, 2131751063, Integer.valueOf(ep7.s1(ztc.w0).q4.c1.f())), null).j();
            return false;
        }
        new d51(this.d.b, null).u(on6.a0("InvalidFormatError", null, 2131748866, new Object[0]), on6.M0(2131751062, null), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        boolean z;
        zw1 zw1Var;
        boolean z2;
        int i2;
        gn9 adapter = this.N.getAdapter();
        b62 b62Var = this.P;
        if (adapter == b62Var) {
            O = b62Var.E(i);
        } else {
            i62 i62Var = this.S;
            O = i62Var.O(i62Var.S(i), i62Var.Q(i));
        }
        if (O instanceof c62) {
            c62 c62Var = (c62) O;
            File file = c62Var.f;
            if (Build.VERSION.SDK_INT >= 30) {
                z = Environment.isExternalStorageManager();
            } else {
                z = false;
            }
            String str = null;
            p25 p25Var = null;
            if (!g31.b && (((i2 = c62Var.a) == 2131231079 || i2 == 2131231077) && !z)) {
                d42 d42Var = this.d;
                m32 m32Var = d42Var.B2;
                f6c f6cVar = d42Var.a;
                int i3 = d42Var.Q2;
                if (d42Var.O2 != null && d42Var.O0 - d42Var.P0 < 0) {
                    if (!ep7.s1(i3).N3() && ep7.s1(i3).q4.r1.f() > d42Var.P0) {
                        new d51(m32Var, f6cVar).f(ep7.s1(i3).q4.r1.f(), new us0(d42Var, (byte) 8)).j();
                        return;
                    } else {
                        cyb.v(null, 2131743562, new d51(m32Var, f6cVar), f6cVar);
                        return;
                    }
                }
                this.i0.D();
                return;
            } else if (file == null) {
                int i4 = c62Var.a;
                if (i4 == 2131231076) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    e eVar = this.d.n1;
                    if (eVar instanceof zw1) {
                        zw1Var = (zw1) eVar;
                    } else {
                        zw1Var = null;
                    }
                    fq fqVar = new fq((byte) 4);
                    if (t25.n != null) {
                        p25Var = t25.n.d;
                    }
                    fqVar.q(p25Var, new dz1((byte) 8));
                    f07 f07Var = (f07) fqVar.f;
                    if (zw1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    so8 so8Var = new so8(0, f07Var, hashMap, arrayList, 0, z2, zw1Var, false);
                    so8Var.p0 = true;
                    so8Var.w0 = new p97(this, hashMap, arrayList);
                    so8Var.r0(this.n0, false);
                    e eVar2 = this.d.n1;
                    if (eVar2 != null) {
                        eVar2.presentFragment(so8Var);
                    } else {
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            Q.presentFragment(so8Var);
                        }
                    }
                    this.d.V(true);
                    return;
                } else if (i4 == 2131231078) {
                    z52 z52Var = this.i0;
                    if (z52Var != null) {
                        z52Var.Y();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    i0();
                    a62 a62Var = (a62) nk4.n(1, this.P.f);
                    setHeaderTitle(a62Var.b);
                    File file2 = a62Var.a;
                    if (file2 != null) {
                        f0(file2);
                    } else {
                        g0();
                    }
                    n0();
                    this.T.g1(0, topForScroll);
                    j0(2);
                    return;
                }
            } else if (file.isDirectory()) {
                ?? obj = new Object();
                View childAt = this.N.getChildAt(0);
                co9 J = this.N.J(childAt);
                if (J != null) {
                    J.b();
                    childAt.getTop();
                    obj.a = this.g0;
                    if (getHeaderTitle() != null) {
                        str = getHeaderTitle().toString();
                    }
                    obj.b = str;
                    i0();
                    this.P.f.add(obj);
                    if (!f0(file)) {
                        this.P.f.remove((Object) obj);
                        return;
                    }
                    j0(1);
                    setHeaderTitle(c62Var.b);
                    return;
                }
                return;
            } else {
                h0(view, c62Var);
                return;
            }
        }
        h0(view, O);
    }

    public final boolean f0(File file) {
        File file2;
        b62 b62Var;
        String str;
        this.f0 = false;
        boolean canRead = file.canRead();
        x52 x52Var = this.N;
        String str2 = null;
        b62 b62Var2 = this.P;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.g0 = file;
                b62Var2.e.clear();
                Environment.getExternalStorageState();
                cm.y(x52Var);
                this.m0 = true;
                b62Var2.f();
                return true;
            }
            k0(on6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(on6.M0(2131743401, null));
                return false;
            }
            this.g0 = file;
            ArrayList arrayList = b62Var2.e;
            ArrayList arrayList2 = b62Var2.f;
            ArrayList arrayList3 = b62Var2.e;
            arrayList.clear();
            File k = kj4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    b62Var = b62Var2;
                } else {
                    c62 c62Var = new c62();
                    c62Var.b = file3.getName();
                    c62Var.f = file3;
                    if (file3.isDirectory()) {
                        c62Var.a = 2131231075;
                        c62Var.c = on6.M0(2131750639, str2);
                        b62Var = b62Var2;
                    } else {
                        this.f0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        c62Var.d = str;
                        b62Var = b62Var2;
                        c62Var.c = cm.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            c62Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(c62Var);
                }
                i++;
                b62Var2 = b62Var;
                str2 = null;
            }
            b62 b62Var3 = b62Var2;
            c62 c62Var2 = new c62();
            c62Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((a62) y40.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    c62Var2.c = on6.M0(2131750639, null);
                } else {
                    c62Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                c62Var2.c = on6.M0(2131750639, null);
            }
            c62Var2.a = 2131231075;
            c62Var2.f = file2;
            arrayList3.add(0, c62Var2);
            if (this.g0 != null) {
                Collections.sort(b62Var3.e, new t52(this, (byte) 0));
            }
            n0();
            cm.y(x52Var);
            this.m0 = true;
            int topForScroll = getTopForScroll();
            b62Var3.f();
            this.T.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            k0(e.getLocalizedMessage());
            return false;
        }
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j62.g0():void");
    }

    @Override
    public int getButtonsHideOffset() {
        return cm.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        x52 x52Var = this.N;
        if (x52Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = x52Var.getChildAt(0);
        lm9 lm9Var = (lm9) x52Var.J(childAt);
        int y = ((((int) childAt.getY()) - this.d.W.c) - cm.M(4.0f)) - cm.M(8.0f);
        if (y > 0 && lm9Var != null && lm9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || lm9Var == null || lm9Var.b() != 0) {
            y = i;
        }
        return cm.M(13.0f) + y;
    }

    @Override
    public int getFirstOffset() {
        return cm.M(5.0f) + getListTopPadding();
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
    public ArrayList<o7c> getThemeDescriptions() {
        ArrayList<o7c> arrayList = new ArrayList<>();
        arrayList.add(new o7c(this.U.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.d5));
        int i = j6c.u5;
        x52 x52Var = this.N;
        arrayList.add(new o7c(x52Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(x52Var, 32, new Class[]{aua.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.V6));
        arrayList.add(new o7c(x52Var, 48, new Class[]{aua.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.U6));
        arrayList.add(new o7c(x52Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.c6));
        arrayList.add(new o7c(x52Var, 0, new Class[]{View.class}, j6c.h0, (Drawable[]) null, (n7c) null, j6c.X6));
        arrayList.add(new o7c(x52Var, 4, new Class[]{jwa.class}, new String[]{"nameTextView"}, (Drawable[]) null, (n7c) null, j6c.A6));
        arrayList.add(new o7c(x52Var, 4, new Class[]{jwa.class}, new String[]{"dateTextView"}, (Drawable[]) null, (n7c) null, j6c.u6));
        arrayList.add(new o7c(x52Var, 8192, new Class[]{jwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.c7));
        arrayList.add(new o7c(x52Var, 16384, new Class[]{jwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.e7));
        arrayList.add(new o7c(x52Var, 8, new Class[]{jwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (n7c) null, j6c.ij));
        arrayList.add(new o7c(x52Var, 40, new Class[]{jwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (n7c) null, j6c.jj));
        arrayList.add(new o7c(x52Var, 4, new Class[]{jwa.class}, new String[]{"extTextView"}, (Drawable[]) null, (n7c) null, j6c.kj));
        return arrayList;
    }

    public final boolean h0(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j62.h0(android.view.View, java.lang.Object):boolean");
    }

    @Override
    public final void i() {
        g3b g3bVar = this.U;
        if (g3bVar != null) {
            try {
                if (g3bVar.getSearchField() != null) {
                    g3bVar.getSearchField().setCursorColor(j6c.u0(j6c.d5, this.c));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        b62 b62Var = this.Q;
        b62Var.f.clear();
        ArrayList arrayList = b62Var.f;
        b62 b62Var2 = this.P;
        arrayList.addAll(b62Var2.f);
        ArrayList arrayList2 = b62Var.e;
        arrayList2.clear();
        arrayList2.addAll(b62Var2.e);
        ArrayList arrayList3 = (ArrayList) b62Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) b62Var2.h);
        b62Var.f();
        x52 x52Var = this.O;
        x52Var.setVisibility(0);
        x52 x52Var2 = this.N;
        x52Var.setPadding(x52Var2.getPaddingLeft(), x52Var2.getPaddingTop(), x52Var2.getPaddingRight(), x52Var2.getPaddingBottom());
        f52 f52Var = this.T;
        int K0 = f52Var.K0();
        if (K0 >= 0 && (m = f52Var.m(K0)) != null) {
            this.R.g1(K0, m.getTop() - x52Var.getPaddingTop());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.d0);
        x52 x52Var = this.O;
        int indexOfChild = indexOfChild(x52Var);
        x52 x52Var2 = this.N;
        if (indexOfChild < indexOfChild(x52Var2)) {
            arrayList.add(x52Var);
            arrayList.add(x52Var2);
            return;
        }
        arrayList.add(x52Var2);
        arrayList.add(x52Var);
    }

    public final void j0(final int i) {
        x52 x52Var;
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
            x52Var = this.N;
            if (i2 < childCount) {
                if (getChildAt(i2) == x52Var) {
                    break;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        x52 x52Var2 = this.O;
        if (i == 1) {
            M = cm.M(150.0f);
            x52Var2.setAlpha(1.0f);
            x52Var2.setScaleX(1.0f);
            x52Var2.setScaleY(1.0f);
            x52Var2.setTranslationX(0.0f);
            removeView(x52Var2);
            addView(x52Var2, i2);
            x52Var2.setVisibility(0);
            x52Var.setTranslationX(M);
            x52Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.w0 = ofFloat;
        } else {
            M = cm.M(150.0f);
            x52Var.setAlpha(0.0f);
            x52Var.setScaleX(0.95f);
            x52Var.setScaleY(0.95f);
            x52Var2.setScaleX(1.0f);
            x52Var2.setScaleY(1.0f);
            x52Var2.setTranslationX(0.0f);
            x52Var2.setAlpha(1.0f);
            removeView(x52Var2);
            addView(x52Var2, i2 + 1);
            x52Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                j62 j62Var = j62.this;
                x52 x52Var3 = j62Var.N;
                x52 x52Var4 = j62Var.O;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    x52Var3.setTranslationX(f);
                    x52Var3.setAlpha(1.0f - floatValue);
                    x52Var3.invalidate();
                    x52Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    x52Var4.setScaleX(f2);
                    x52Var4.setScaleY(f2);
                    return;
                }
                x52Var4.setTranslationX(f);
                x52Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                x52Var4.invalidate();
                x52Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                x52Var3.setScaleX(f3);
                x52Var3.setScaleY(f3);
                x52Var4.invalidate();
            }
        });
        this.w0.addListener(new fa1(this, (byte) 17));
        ValueAnimator valueAnimator2 = this.w0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.w0.setInterpolator(i83.f);
        this.w0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = on6.M0(2131689472, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = str;
        y40.v(null, 2131747437, alertDialog$Builder, null);
    }

    public final void l0() {
        gn9 adapter = this.N.getAdapter();
        int i = 0;
        boolean z = true;
        i62 i62Var = this.S;
        if (adapter != i62Var ? this.P.b() != 1 : !(i62Var.s.isEmpty() && i62Var.T.isEmpty())) {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.d0.setVisibility(i);
        m0();
    }

    public final void m0() {
        View childAt;
        w52 w52Var = this.d0;
        if (w52Var.getVisibility() != 0 || (childAt = this.N.getChildAt(0)) == null) {
            return;
        }
        float translationY = w52Var.getTranslationY();
        this.e0 = (childAt.getTop() + (w52Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        w52Var.setTranslationY(translationY);
    }

    public final void n0() {
        int i;
        g3b g3bVar = this.U;
        if (g3bVar != null && !g3bVar.w()) {
            if (this.x0 && (this.f0 || this.P.f.isEmpty())) {
                i = 0;
            } else {
                i = 8;
            }
            g3bVar.setVisibility(i);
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
        b62 b62Var = this.P;
        if (b62Var.f.size() <= 0) {
            return false;
        }
        i0();
        a62 a62Var = (a62) nk4.n(1, b62Var.f);
        setHeaderTitle(a62Var.b);
        int topForScroll = getTopForScroll();
        File file = a62Var.a;
        if (file != null) {
            f0(file);
        } else {
            g0();
        }
        n0();
        this.T.g1(0, topForScroll);
        j0(2);
        return true;
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.o0 = z;
    }

    public void setDelegate(z52 z52Var) {
        this.i0 = z52Var;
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
            pj4.g(e, true);
        }
        this.d.k2.w(true);
        f3b C = this.d.k2.C();
        C.removeView(this.V);
        C.removeView(this.U);
    }
}
