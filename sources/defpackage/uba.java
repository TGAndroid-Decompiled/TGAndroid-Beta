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
public final class uba extends d01 implements ax7, zt3, lc4 {
    public String A2;
    public int B2;
    public final sba C2;
    public boolean D2;
    public final fo0 R1;
    public final int S1;
    public boolean T1;
    public final uba U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final hk7 Y1;
    public final ubf Z1;
    public dc7 a2;
    public boolean b2;
    public boolean c2;
    public final FrameLayout d2;
    public final v22 e2;
    public final ju3 f2;
    public final a75 g2;
    public final cd0 h2;
    public f8f i2;
    public dc7 j2;
    public String k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public String p2;
    public int q2;
    public final sba r2;
    public String s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public k2d w2;
    public boolean x2;
    public boolean y2;
    public int z2;

    public uba(Context context, boolean z, uba ubaVar, ubf ubfVar, y73 y73Var) {
        super(2, (ule) y73Var, context, true);
        kn0 kn0Var;
        int M;
        i63 i63Var = i63.h;
        this.R1 = new fo0(0, this, i63Var, 380L, false);
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.q2 = -1;
        this.r2 = new Runnable(this) {
            public final uba b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        uba ubaVar2 = this.b;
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
                                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                        tL_message.out = r4;
                                        tL_message.id = i;
                                        tL_message.peer_id = new TLObject();
                                        ?? tLObject = new TLObject();
                                        tL_message.from_id = tLObject;
                                        ukc ukcVar = tL_message.peer_id;
                                        this = r3;
                                        try {
                                            long e = t9f.h(ubaVar2.a).e();
                                            tLObject.user_id = e;
                                            ukcVar.user_id = e;
                                            tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                            tL_message.message = "";
                                            tL_message.attachPath = string3;
                                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                            tL_message.media = tL_messageMediaDocument;
                                            tL_messageMediaDocument.flags |= 3;
                                            tL_messageMediaDocument.document = new TLRPC.TL_document();
                                            tL_message.flags |= 768;
                                            String F = pg4.F(file);
                                            TLRPC.Document document = tL_message.media.document;
                                            document.id = 0L;
                                            document.access_hash = 0L;
                                            document.file_reference = new byte[0];
                                            document.date = tL_message.date;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("audio/");
                                            if (F.length() <= 0) {
                                                F = "mp3";
                                            }
                                            sb.append(F);
                                            document.mime_type = sb.toString();
                                            tL_message.media.document.size = (int) file.length();
                                            tL_message.media.document.dc_id = 0;
                                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                            tL_documentAttributeAudio.duration = i2;
                                            tL_documentAttributeAudio.title = string2;
                                            tL_documentAttributeAudio.performer = string;
                                            tL_documentAttributeAudio.flags |= 3;
                                            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                            ?? tLObject2 = new TLObject();
                                            tLObject2.file_name = file.getName();
                                            tL_message.media.document.attributes.add(tLObject2);
                                            arrayList.add(new dc7(ubaVar2.a, tL_message, false, true));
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
                                        ug4.g(e, true);
                                        nm.h3(new t8a(ubaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
                        nm.h3(new t8a(ubaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
            public final uba b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        uba ubaVar2 = this.b;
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
                                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                        tL_message.out = r4;
                                        tL_message.id = i;
                                        tL_message.peer_id = new TLObject();
                                        ?? tLObject = new TLObject();
                                        tL_message.from_id = tLObject;
                                        ukc ukcVar = tL_message.peer_id;
                                        this = r3;
                                        try {
                                            long e = t9f.h(ubaVar2.a).e();
                                            tLObject.user_id = e;
                                            ukcVar.user_id = e;
                                            tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                            tL_message.message = "";
                                            tL_message.attachPath = string3;
                                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                            tL_message.media = tL_messageMediaDocument;
                                            tL_messageMediaDocument.flags |= 3;
                                            tL_messageMediaDocument.document = new TLRPC.TL_document();
                                            tL_message.flags |= 768;
                                            String F = pg4.F(file);
                                            TLRPC.Document document = tL_message.media.document;
                                            document.id = 0L;
                                            document.access_hash = 0L;
                                            document.file_reference = new byte[0];
                                            document.date = tL_message.date;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("audio/");
                                            if (F.length() <= 0) {
                                                F = "mp3";
                                            }
                                            sb.append(F);
                                            document.mime_type = sb.toString();
                                            tL_message.media.document.size = (int) file.length();
                                            tL_message.media.document.dc_id = 0;
                                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                            tL_documentAttributeAudio.duration = i2;
                                            tL_documentAttributeAudio.title = string2;
                                            tL_documentAttributeAudio.performer = string;
                                            tL_documentAttributeAudio.flags |= 3;
                                            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                            ?? tLObject2 = new TLObject();
                                            tLObject2.file_name = file.getName();
                                            tL_message.media.document.attributes.add(tLObject2);
                                            arrayList.add(new dc7(ubaVar2.a, tL_message, false, true));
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
                                        ug4.g(e, true);
                                        nm.h3(new t8a(ubaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
                        nm.h3(new t8a(ubaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
        this.B1 = nm.M(4.0f);
        this.C1 = nm.M(-20.0f);
        this.T1 = z;
        this.S1 = bu3.q(this.a).k();
        this.U1 = ubaVar;
        this.Z1 = ubfVar;
        a75 d = this.Y0.d(new tba(this));
        this.g2 = d;
        if (Build.VERSION.SDK_INT >= 31 && apa.f()) {
            ju3 ju3Var = new ju3(false);
            this.f2 = ju3Var;
            this.Y0.a(ju3Var);
            e75 e75Var = new e75(d);
            e75Var.f = d;
            e75Var.d = ju3Var;
            e75Var.e = -2;
            kn0Var = new kn0(e75Var, e75Var, e75Var);
            kn0Var.k = true;
            if (tuh.e(262144)) {
                M = nm.M(8.0f);
            } else {
                M = nm.M(48.0f);
            }
            kn0Var.d = M;
            kn0Var.e = M;
            kn0Var.j = this.Y0;
        } else {
            this.f2 = null;
            kn0Var = new kn0(d, d, d);
        }
        this.h2 = new cd0(this, (byte) 11);
        int i = yle.U6;
        v22 v22Var = new v22(context, i, y73Var);
        this.e2 = v22Var;
        v22Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d2 = frameLayout;
        jv4 jv4Var = new jv4(context, y73Var);
        jv4Var.r.setOnFocusChangeListener(new dx3(this, (byte) 4));
        jv4Var.x = true;
        jv4Var.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
        jv4Var.updateColors();
        jv4Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        jv4Var.r.addTextChangedListener(new i25(this, (byte) 20));
        jv4Var.r.setHint(fj6.M0(2131745365, null));
        frameLayout.addView(v22Var, euh.g());
        frameLayout.addView(jv4Var, euh.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        jv4Var.setupBlurredBackground(kn0Var.c(jv4Var, awg.o(y73Var), false));
        frameLayout.setPadding(nm.M(8.0f) + this.v0, 0, nm.M(8.0f) + this.v0, 0);
        this.b.addView(frameLayout, euh.e(-1, -2, 55));
        q0(i);
        ch9 ch9Var = this.m1;
        int i2 = this.v0;
        ch9Var.setPadding(i2, 0, i2, 0);
        this.m1.z1();
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63Var);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        if (!z) {
            int i3 = this.a;
            hk7 hk7Var = new hk7(i3, t9f.h(i3).e());
            this.Y1 = hk7Var;
            hk7Var.b();
            Y0();
            X0();
        } else {
            this.Y1 = null;
            if (this.T1 && !this.D2) {
                this.D2 = true;
                Utilities.e.b(new Runnable(this) {
                    public final uba b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                uba ubaVar2 = this.b;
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
                                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                                tL_message.out = r4;
                                                tL_message.id = i4;
                                                tL_message.peer_id = new TLObject();
                                                ?? tLObject = new TLObject();
                                                tL_message.from_id = tLObject;
                                                ukc ukcVar = tL_message.peer_id;
                                                this = r3;
                                                try {
                                                    long e = t9f.h(ubaVar2.a).e();
                                                    tLObject.user_id = e;
                                                    ukcVar.user_id = e;
                                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                                    tL_message.message = "";
                                                    tL_message.attachPath = string3;
                                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                                    tL_message.media = tL_messageMediaDocument;
                                                    tL_messageMediaDocument.flags |= 3;
                                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                                    tL_message.flags |= 768;
                                                    String F = pg4.F(file);
                                                    TLRPC.Document document = tL_message.media.document;
                                                    document.id = 0L;
                                                    document.access_hash = 0L;
                                                    document.file_reference = new byte[0];
                                                    document.date = tL_message.date;
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append("audio/");
                                                    if (F.length() <= 0) {
                                                        F = "mp3";
                                                    }
                                                    sb.append(F);
                                                    document.mime_type = sb.toString();
                                                    tL_message.media.document.size = (int) file.length();
                                                    tL_message.media.document.dc_id = 0;
                                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                                    tL_documentAttributeAudio.duration = i22;
                                                    tL_documentAttributeAudio.title = string2;
                                                    tL_documentAttributeAudio.performer = string;
                                                    tL_documentAttributeAudio.flags |= 3;
                                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                                    ?? tLObject2 = new TLObject();
                                                    tLObject2.file_name = file.getName();
                                                    tL_message.media.document.attributes.add(tLObject2);
                                                    arrayList.add(new dc7(ubaVar2.a, tL_message, false, true));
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
                                                ug4.g(e, true);
                                                nm.h3(new t8a(ubaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
                                nm.h3(new t8a(ubaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
        this.m1.setOnScrollListener(new xd7(this, (byte) 21));
        this.m1.setOnItemClickListener(new us(this, ubfVar, y73Var, (byte) 4));
        this.Y0.b(this.m1);
        this.Y0.i(this.b);
        this.Y0.a = new tba(this);
    }

    public static boolean Z0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !y69.s(" ", str, lowerCase)) {
                String N3 = nm.N3(lowerCase);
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
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, false, new rba(this, (byte) 0), this.K0);
        this.i2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        int i2;
        if (i == 0) {
            v22 v22Var = this.e2;
            v22Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            v22Var.setVisibility(i2);
        }
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        a1();
        super.N0(canvas, view);
    }

    @Override
    public final void T(String str) {
        dc7 dc7Var = this.a2;
        if (dc7Var != null && TextUtils.equals(dc7Var.W0(), str)) {
            this.Z1.a(this.a2);
            uba ubaVar = this.U1;
            if (ubaVar != null) {
                ubaVar.dismiss();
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
            String N3 = nm.N3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                dc7 dc7Var = (dc7) obj;
                if (!z) {
                    dc7Var.a6(this.k2, true);
                    arrayList3.add(dc7Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.W1) {
                    String D1 = dc7Var.D1(true);
                    String B1 = dc7Var.B1(true);
                    if (Z0(lowerCase, N3, D1) || Z0(lowerCase, N3, B1)) {
                        dc7Var.a6(this.k2, true);
                        arrayList3.add(dc7Var);
                    }
                } else {
                    dc7Var.a6(null, true);
                    arrayList3.add(dc7Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(v6f.E(null));
                    i2 = nm.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.i2.V();
                arrayList.add(v6f.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    y22 y22Var = new y22(this, (byte) 9);
                    int i5 = xoa.b;
                    v6f M = v6f.M(xoa.class);
                    M.H = (dc7) obj2;
                    M.I = y22Var;
                    arrayList.add(M);
                    i2 += nm.M(56.0f);
                }
                if (z2) {
                    arrayList.add(v6f.p(4));
                    arrayList.add(v6f.p(4));
                    arrayList.add(v6f.p(4));
                    i2 += nm.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    v6f c = v6f.c(i, 2131230875, fj6.M0(2131744862, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += nm.M(50.0f);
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
        String str = (String) mk7.w1(this.a).r4.X.g;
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
                    k2d k2dVar = this.w2;
                    if (k2dVar == null) {
                        TLObject g2 = mk7.w1(this.a).g2(str);
                        if (g2 instanceof k2d) {
                            k2dVar = (k2d) g2;
                        } else {
                            k2dVar = null;
                        }
                        this.w2 = k2dVar;
                    }
                    if (k2dVar == null) {
                        if (!this.x2 && !this.y2) {
                            this.x2 = true;
                            mk7.w1(this.a).e2().a(str, null, new fq9(this, (byte) 4));
                            return;
                        }
                        return;
                    }
                    this.u2 = true;
                    k2d f = t9f.h(this.a).f();
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = mk7.w1(this.a).u1(this.w2);
                    tLMethod.peer = mk7.q1(f);
                    tLMethod.offset = (this.X1.isEmpty() || (r0 = this.s2) == null) ? "" : "";
                    String str5 = this.k2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.A2 = str4;
                    tLMethod.query = str4;
                    this.z2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new rba(this, (byte) 1));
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
                    dc7 dc7Var = (dc7) h50.g(1, arrayList);
                    tLMethod.offset_id = dc7Var.j1();
                    tLMethod.offset_rate = this.l2;
                    tLMethod.offset_peer = mk7.w1(this.a).n1(dc7.G1(dc7Var.k.peer_id));
                } else {
                    tLMethod.offset_rate = 0;
                    tLMethod.offset_id = 0;
                    tLMethod.offset_peer = new TLObject();
                }
                this.q2 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new yj5(this, (byte) 29));
                this.i2.O(true);
            }
        }
    }

    public final void a1() {
        float f = nm.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            ch9 ch9Var = this.m1;
            if (i >= ch9Var.getChildCount()) {
                break;
            }
            View childAt = ch9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.d2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + nm.m, f));
        if (f <= org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + nm.m) {
            z = true;
        }
        this.R1.a(z, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.a4) {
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
    public final void m0() {
        try {
            super.m0();
            a75 a75Var = this.g2;
            if (a75Var != null) {
                a75Var.a(yle.u0(yle.X5, this.K0));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.a).b(this, ex7.a4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.a).n(this, ex7.a4);
    }

    @Override
    public final void H(boolean z) {
    }

    @Override
    public final void V(float f, int i) {
    }

    @Override
    public final void j(long j, long j2) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
