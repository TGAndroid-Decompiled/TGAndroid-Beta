package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Canvas;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u5a extends sz0 implements ss7, js3, ka4 {
    public String A2;
    public int B2;
    public final s5a C2;
    public boolean D2;
    public final zn0 R1;
    public final int S1;
    public boolean T1;
    public final u5a U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final bg7 Y1;
    public final yjf Z1;
    public z77 a2;
    public boolean b2;
    public boolean c2;
    public final FrameLayout d2;
    public final r12 e2;
    public final ts3 f2;
    public final g45 g2;
    public final xc0 h2;
    public kgf i2;
    public z77 j2;
    public String k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public String p2;
    public int q2;
    public final s5a r2;
    public String s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public s8d w2;
    public boolean x2;
    public boolean y2;
    public int z2;

    public u5a(Context context, boolean z, u5a u5aVar, yjf yjfVar, j63 j63Var) {
        super(2, (wue) j63Var, context, true);
        en0 en0Var;
        int M;
        t43 t43Var = t43.h;
        this.R1 = new zn0(0, this, t43Var, 380L, false);
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.q2 = -1;
        this.r2 = new Runnable(this) {
            public final u5a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        u5a u5aVar2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        ?? r3 = 3;
                        ?? r4 = 1;
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    try {
                                        query.getInt(0);
                                        String string = query.getString(r4);
                                        String string2 = query.getString(2);
                                        String string3 = query.getString(r3);
                                        int i2 = (int) (query.getLong(4) / 1000);
                                        query.getString(5);
                                        File file = new File(string3);
                                        fac facVar = new fac();
                                        facVar.out = r4;
                                        facVar.id = i;
                                        facVar.peer_id = new TLObject();
                                        ?? tLObject = new TLObject();
                                        facVar.from_id = tLObject;
                                        bnc bncVar = facVar.peer_id;
                                        this = r3;
                                        try {
                                            long e = zhf.h(u5aVar2.a).e();
                                            tLObject.user_id = e;
                                            bncVar.user_id = e;
                                            facVar.date = (int) (System.currentTimeMillis() / 1000);
                                            facVar.message = "";
                                            facVar.attachPath = string3;
                                            mfc mfcVar = new mfc();
                                            facVar.media = mfcVar;
                                            mfcVar.flags |= 3;
                                            mfcVar.document = new TLRPC.TL_document();
                                            facVar.flags |= 768;
                                            String F = le4.F(file);
                                            TLRPC.Document document = facVar.media.document;
                                            document.id = 0L;
                                            document.access_hash = 0L;
                                            document.file_reference = new byte[0];
                                            document.date = facVar.date;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("audio/");
                                            if (F.length() <= 0) {
                                                F = "mp3";
                                            }
                                            sb.append(F);
                                            document.mime_type = sb.toString();
                                            facVar.media.document.size = (int) file.length();
                                            facVar.media.document.dc_id = 0;
                                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                            tL_documentAttributeAudio.duration = i2;
                                            tL_documentAttributeAudio.title = string2;
                                            tL_documentAttributeAudio.performer = string;
                                            tL_documentAttributeAudio.flags |= 3;
                                            facVar.media.document.attributes.add(tL_documentAttributeAudio);
                                            ?? tLObject2 = new TLObject();
                                            tLObject2.file_name = file.getName();
                                            facVar.media.document.attributes.add(tLObject2);
                                            arrayList.add(new z77(u5aVar2.a, facVar, false, true));
                                            i--;
                                            r4 = 1;
                                            r3 = this;
                                        } catch (Throwable th) {
                                            th = th;
                                            Throwable th2 = th;
                                            if (query != null) {
                                                query.close();
                                            }
                                            throw th2;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        qe4.g(e, true);
                                        pm.h3(new s2a(u5aVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            this = r3;
                            query.close();
                        } catch (Exception e3) {
                            e = e3;
                            this = 3;
                        }
                        pm.h3(new s2a(u5aVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
                        return;
                    case 1:
                        this.b.Y0();
                        return;
                    default:
                        this.b.X0();
                        return;
                }
            }
        };
        this.z2 = -1;
        this.B2 = -2000000000;
        this.C2 = new Runnable(this) {
            public final u5a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        u5a u5aVar2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        ?? r3 = 3;
                        ?? r4 = 1;
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    try {
                                        query.getInt(0);
                                        String string = query.getString(r4);
                                        String string2 = query.getString(2);
                                        String string3 = query.getString(r3);
                                        int i2 = (int) (query.getLong(4) / 1000);
                                        query.getString(5);
                                        File file = new File(string3);
                                        fac facVar = new fac();
                                        facVar.out = r4;
                                        facVar.id = i;
                                        facVar.peer_id = new TLObject();
                                        ?? tLObject = new TLObject();
                                        facVar.from_id = tLObject;
                                        bnc bncVar = facVar.peer_id;
                                        this = r3;
                                        try {
                                            long e = zhf.h(u5aVar2.a).e();
                                            tLObject.user_id = e;
                                            bncVar.user_id = e;
                                            facVar.date = (int) (System.currentTimeMillis() / 1000);
                                            facVar.message = "";
                                            facVar.attachPath = string3;
                                            mfc mfcVar = new mfc();
                                            facVar.media = mfcVar;
                                            mfcVar.flags |= 3;
                                            mfcVar.document = new TLRPC.TL_document();
                                            facVar.flags |= 768;
                                            String F = le4.F(file);
                                            TLRPC.Document document = facVar.media.document;
                                            document.id = 0L;
                                            document.access_hash = 0L;
                                            document.file_reference = new byte[0];
                                            document.date = facVar.date;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("audio/");
                                            if (F.length() <= 0) {
                                                F = "mp3";
                                            }
                                            sb.append(F);
                                            document.mime_type = sb.toString();
                                            facVar.media.document.size = (int) file.length();
                                            facVar.media.document.dc_id = 0;
                                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                            tL_documentAttributeAudio.duration = i2;
                                            tL_documentAttributeAudio.title = string2;
                                            tL_documentAttributeAudio.performer = string;
                                            tL_documentAttributeAudio.flags |= 3;
                                            facVar.media.document.attributes.add(tL_documentAttributeAudio);
                                            ?? tLObject2 = new TLObject();
                                            tLObject2.file_name = file.getName();
                                            facVar.media.document.attributes.add(tLObject2);
                                            arrayList.add(new z77(u5aVar2.a, facVar, false, true));
                                            i--;
                                            r4 = 1;
                                            r3 = this;
                                        } catch (Throwable th) {
                                            th = th;
                                            Throwable th2 = th;
                                            if (query != null) {
                                                query.close();
                                            }
                                            throw th2;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        qe4.g(e, true);
                                        pm.h3(new s2a(u5aVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            this = r3;
                            query.close();
                        } catch (Exception e3) {
                            e = e3;
                            this = 3;
                        }
                        pm.h3(new s2a(u5aVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
                        return;
                    case 1:
                        this.b.Y0();
                        return;
                    default:
                        this.b.X0();
                        return;
                }
            }
        };
        this.t1 = 0.35f;
        D();
        P0();
        this.B1 = pm.M(4.0f);
        this.C1 = pm.M(-20.0f);
        this.T1 = z;
        this.S1 = ls3.q(this.a).k();
        this.U1 = u5aVar;
        this.Z1 = yjfVar;
        g45 d = this.Y0.d(new t5a(this));
        this.g2 = d;
        if (Build.VERSION.SDK_INT >= 31 && oia.f()) {
            ts3 ts3Var = new ts3(false);
            this.f2 = ts3Var;
            this.Y0.a(ts3Var);
            k45 k45Var = new k45(d);
            k45Var.f = d;
            k45Var.d = ts3Var;
            k45Var.e = -2;
            en0Var = new en0(k45Var, k45Var, k45Var);
            en0Var.k = true;
            if (a3i.e(262144)) {
                M = pm.M(8.0f);
            } else {
                M = pm.M(48.0f);
            }
            en0Var.d = M;
            en0Var.e = M;
            en0Var.j = this.Y0;
        } else {
            this.f2 = null;
            en0Var = new en0(d, d, d);
        }
        this.h2 = new xc0(this, (byte) 11);
        int i = ave.U6;
        r12 r12Var = new r12(context, i, j63Var);
        this.e2 = r12Var;
        r12Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d2 = frameLayout;
        vs4 vs4Var = new vs4(context, j63Var);
        vs4Var.r.setOnFocusChangeListener(new mv3(this, (byte) 4));
        vs4Var.x = true;
        vs4Var.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
        vs4Var.updateColors();
        vs4Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        vs4Var.r.addTextChangedListener(new ez4(this, (byte) 25));
        vs4Var.r.setHint(rf6.M0(2131745365, null));
        frameLayout.addView(r12Var, g2i.g());
        frameLayout.addView(vs4Var, g2i.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        vs4Var.setupBlurredBackground(en0Var.c(vs4Var, u3h.o(j63Var), false));
        frameLayout.setPadding(pm.M(8.0f) + this.v0, 0, pm.M(8.0f) + this.v0, 0);
        this.b.addView(frameLayout, g2i.e(-1, -2, 55));
        p0(i);
        rb9 rb9Var = this.m1;
        int i2 = this.v0;
        rb9Var.setPadding(i2, 0, i2, 0);
        this.m1.z1();
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43Var);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        if (!z) {
            int i3 = this.a;
            bg7 bg7Var = new bg7(i3, zhf.h(i3).e());
            this.Y1 = bg7Var;
            bg7Var.b();
            Y0();
            X0();
        } else {
            this.Y1 = null;
            if (this.T1 && !this.D2) {
                this.D2 = true;
                Utilities.e.b(new Runnable(this) {
                    public final u5a b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                u5a u5aVar2 = this.b;
                                String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                                ArrayList arrayList = new ArrayList();
                                ?? r3 = 3;
                                ?? r4 = 1;
                                try {
                                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                                    int i4 = -2000000000;
                                    while (query.moveToNext()) {
                                        try {
                                            try {
                                                query.getInt(0);
                                                String string = query.getString(r4);
                                                String string2 = query.getString(2);
                                                String string3 = query.getString(r3);
                                                int i22 = (int) (query.getLong(4) / 1000);
                                                query.getString(5);
                                                File file = new File(string3);
                                                fac facVar = new fac();
                                                facVar.out = r4;
                                                facVar.id = i4;
                                                facVar.peer_id = new TLObject();
                                                ?? tLObject = new TLObject();
                                                facVar.from_id = tLObject;
                                                bnc bncVar = facVar.peer_id;
                                                this = r3;
                                                try {
                                                    long e = zhf.h(u5aVar2.a).e();
                                                    tLObject.user_id = e;
                                                    bncVar.user_id = e;
                                                    facVar.date = (int) (System.currentTimeMillis() / 1000);
                                                    facVar.message = "";
                                                    facVar.attachPath = string3;
                                                    mfc mfcVar = new mfc();
                                                    facVar.media = mfcVar;
                                                    mfcVar.flags |= 3;
                                                    mfcVar.document = new TLRPC.TL_document();
                                                    facVar.flags |= 768;
                                                    String F = le4.F(file);
                                                    TLRPC.Document document = facVar.media.document;
                                                    document.id = 0L;
                                                    document.access_hash = 0L;
                                                    document.file_reference = new byte[0];
                                                    document.date = facVar.date;
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append("audio/");
                                                    if (F.length() <= 0) {
                                                        F = "mp3";
                                                    }
                                                    sb.append(F);
                                                    document.mime_type = sb.toString();
                                                    facVar.media.document.size = (int) file.length();
                                                    facVar.media.document.dc_id = 0;
                                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                                    tL_documentAttributeAudio.duration = i22;
                                                    tL_documentAttributeAudio.title = string2;
                                                    tL_documentAttributeAudio.performer = string;
                                                    tL_documentAttributeAudio.flags |= 3;
                                                    facVar.media.document.attributes.add(tL_documentAttributeAudio);
                                                    ?? tLObject2 = new TLObject();
                                                    tLObject2.file_name = file.getName();
                                                    facVar.media.document.attributes.add(tLObject2);
                                                    arrayList.add(new z77(u5aVar2.a, facVar, false, true));
                                                    i4--;
                                                    r4 = 1;
                                                    r3 = this;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    Throwable th2 = th;
                                                    if (query != null) {
                                                        query.close();
                                                    }
                                                    throw th2;
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                qe4.g(e, true);
                                                pm.h3(new s2a(u5aVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
                                                return;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    }
                                    this = r3;
                                    query.close();
                                } catch (Exception e3) {
                                    e = e3;
                                    this = 3;
                                }
                                pm.h3(new s2a(u5aVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
                                return;
                            case 1:
                                this.b.Y0();
                                return;
                            default:
                                this.b.X0();
                                return;
                        }
                    }
                });
            }
        }
        this.m1.setOnScrollListener(new q87(this, (byte) 22));
        this.m1.setOnItemClickListener(new ws(this, yjfVar, j63Var, (byte) 4));
        this.Y0.b(this.m1);
        this.Y0.i(this.b);
        this.Y0.a = new t5a(this);
    }

    public static boolean Z0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !dd8.t(" ", str, lowerCase)) {
                String N3 = pm.N3(lowerCase);
                if (!N3.startsWith(str2) && !N3.contains(" ".concat(str2))) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, false, new r5a(this, (byte) 0), this.K0);
        this.i2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131744022, null);
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        a1();
        super.N0(canvas, view);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        int i2;
        if (i == 0) {
            r12 r12Var = this.e2;
            r12Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            r12Var.setVisibility(i2);
        }
    }

    @Override
    public final void S(String str) {
        z77 z77Var = this.a2;
        if (z77Var != null && TextUtils.equals(z77Var.W0(), str)) {
            this.Z1.a(this.a2);
            u5a u5aVar = this.U1;
            if (u5aVar != null) {
                u5aVar.dismiss();
            }
            dismiss();
        }
    }

    public final int U0(boolean z, ArrayList arrayList, String str, ArrayList arrayList2, boolean z2, boolean z3, int i) {
        String lowerCase;
        int i2;
        int i3 = 0;
        if (arrayList2 != null && (!arrayList2.isEmpty() || z2)) {
            ArrayList arrayList3 = new ArrayList();
            String str2 = this.k2;
            if (str2 == null) {
                lowerCase = null;
            } else {
                lowerCase = str2.toLowerCase();
            }
            String N3 = pm.N3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                z77 z77Var = (z77) obj;
                if (!z) {
                    z77Var.a6(this.k2, true);
                    arrayList3.add(z77Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.W1) {
                    String D1 = z77Var.D1(true);
                    String B1 = z77Var.B1(true);
                    if (Z0(lowerCase, N3, D1) || Z0(lowerCase, N3, B1)) {
                        z77Var.a6(this.k2, true);
                        arrayList3.add(z77Var);
                    }
                } else {
                    z77Var.a6(null, true);
                    arrayList3.add(z77Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(aff.E(null));
                    i2 = pm.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.i2.V();
                arrayList.add(aff.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    u12 u12Var = new u12(this, (byte) 9);
                    int i5 = lia.b;
                    aff M = aff.M(lia.class);
                    M.H = (z77) obj2;
                    M.I = u12Var;
                    arrayList.add(M);
                    i2 += pm.M(56.0f);
                }
                if (z2) {
                    arrayList.add(aff.p(4));
                    arrayList.add(aff.p(4));
                    arrayList.add(aff.p(4));
                    i2 += pm.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    aff c = aff.c(i, 2131230875, rf6.M0(2131744862, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += pm.M(50.0f);
                }
                this.i2.U();
                return i2;
            }
        }
        return 0;
    }

    public final void V0() {
        if (this.z2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.z2, true);
        }
        this.z2 = -1;
        this.s2 = "";
        this.t2 = false;
        this.X1.clear();
        this.u2 = false;
        this.v2 = false;
    }

    public final void W0() {
        if (this.q2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.q2, true);
        }
        this.q2 = -1;
        this.l2 = 0;
        this.W1.clear();
        this.n2 = false;
        this.o2 = false;
    }

    public final void X0() {
        String str = (String) gg7.w1(this.a).r4.X.g;
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.A2;
            String str3 = this.k2;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            if (!TextUtils.equals(str2, str3)) {
                V0();
            }
            if (!this.u2 && !TextUtils.isEmpty(this.k2) && this.k2.length() >= 3) {
                if (this.X1.isEmpty() || this.t2) {
                    s8d s8dVar = this.w2;
                    if (s8dVar == null) {
                        TLObject g2 = gg7.w1(this.a).g2(str);
                        if (g2 instanceof s8d) {
                            s8dVar = (s8d) g2;
                        } else {
                            s8dVar = null;
                        }
                        this.w2 = s8dVar;
                    }
                    if (s8dVar == null) {
                        if (!this.x2 && !this.y2) {
                            this.x2 = true;
                            gg7.w1(this.a).e2().A(str, null, new pk9(this, (byte) 4));
                            return;
                        }
                        return;
                    }
                    this.u2 = true;
                    s8d f = zhf.h(this.a).f();
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = gg7.w1(this.a).u1(this.w2);
                    tLMethod.peer = gg7.q1(f);
                    tLMethod.offset = (this.X1.isEmpty() || (r0 = this.s2) == null) ? "" : "";
                    String str5 = this.k2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.A2 = str4;
                    tLMethod.query = str4;
                    this.z2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new mc((byte) 0), new r5a(this, (byte) 1));
                    this.i2.O(true);
                }
            }
        }
    }

    public final void Y0() {
        if (!this.T1) {
            String str = this.p2;
            String str2 = this.k2;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            if (!TextUtils.equals(str, str2)) {
                W0();
            }
            if (!this.n2) {
                ArrayList arrayList = this.W1;
                if (!arrayList.isEmpty() && !this.m2) {
                    return;
                }
                this.n2 = true;
                ?? tLMethod = new TLMethod();
                tLMethod.filter = new TLObject();
                String str4 = this.k2;
                if (str4 != null) {
                    str3 = str4;
                }
                this.p2 = str3;
                tLMethod.q = str3;
                tLMethod.limit = 20;
                if (arrayList.size() > 0) {
                    z77 z77Var = (z77) c50.g(1, arrayList);
                    tLMethod.offset_id = z77Var.j1();
                    tLMethod.offset_rate = this.l2;
                    tLMethod.offset_peer = gg7.w1(this.a).n1(z77.G1(z77Var.k.peer_id));
                } else {
                    tLMethod.offset_rate = 0;
                    tLMethod.offset_id = 0;
                    tLMethod.offset_peer = new TLObject();
                }
                this.q2 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new zg5(this, (byte) 29));
                this.i2.O(true);
            }
        }
    }

    public final void a1() {
        float f = pm.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i >= rb9Var.getChildCount()) {
                break;
            }
            View childAt = rb9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.d2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.m, f));
        if (f <= org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.m) {
            z = true;
        }
        this.R1.a(z, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.a4) {
            this.i2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (this.j2 != null && MediaController.x().H(this.j2)) {
            MediaController.x().l(true, true, false, false);
        }
        this.j2 = null;
    }

    @Override
    public final int getObserverTag() {
        return this.S1;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            g45 g45Var = this.g2;
            if (g45Var != null) {
                g45Var.a(ave.u0(ave.X5, this.K0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.a4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.a4);
    }

    @Override
    public final void G(boolean z) {
    }

    @Override
    public final void G0(float f, int i) {
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
