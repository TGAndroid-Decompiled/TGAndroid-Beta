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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
public final class cka extends k11 implements f38, gx3, hg4 {
    public String A2;
    public int B2;
    public final zja C2;
    public boolean D2;
    public final fp0 R1;
    public final int S1;
    public boolean T1;
    public final cka U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final kq7 Y1;
    public final kyc Z1;
    public fi7 a2;
    public boolean b2;
    public boolean c2;
    public final FrameLayout d2;
    public final z42 e2;
    public final qx3 f2;
    public final hb5 g2;
    public final ud0 h2;
    public suc i2;
    public fi7 j2;
    public String k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public String p2;
    public int q2;
    public final zja r2;
    public String s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public TLRPC.User w2;
    public boolean x2;
    public boolean y2;
    public int z2;

    public cka(Context context, boolean z, cka ckaVar, kyc kycVar, cb3 cb3Var) {
        super(2, (h8c) cb3Var, context, true);
        ko0 ko0Var;
        int M;
        m93 m93Var = m93.h;
        this.R1 = new fp0(0, this, m93Var, 380L, false);
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.q2 = -1;
        this.r2 = new Runnable(this) {
            public final cka b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        cka ckaVar2 = this.b;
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
                                        tL_message.peer_id = new TLRPC.TL_peerUser();
                                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                        tL_message.from_id = tL_peerUser;
                                        TLRPC.Peer peer = tL_message.peer_id;
                                        this = r3;
                                        try {
                                            long e = hwc.h(ckaVar2.a).e();
                                            tL_peerUser.user_id = e;
                                            peer.user_id = e;
                                            tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                            tL_message.message = "";
                                            tL_message.attachPath = string3;
                                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                            tL_message.media = tL_messageMediaDocument;
                                            tL_messageMediaDocument.flags |= 3;
                                            tL_messageMediaDocument.document = new TLRPC.TL_document();
                                            tL_message.flags |= 768;
                                            String F = ok4.F(file);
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
                                            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                            tL_documentAttributeFilename.file_name = file.getName();
                                            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                            arrayList.add(new fi7(ckaVar2.a, tL_message, false, true));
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
                                        tk4.g(e, true);
                                        cn.g3(new aha(ckaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
                        cn.g3(new aha(ckaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
            public final cka b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        cka ckaVar2 = this.b;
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
                                        tL_message.peer_id = new TLRPC.TL_peerUser();
                                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                        tL_message.from_id = tL_peerUser;
                                        TLRPC.Peer peer = tL_message.peer_id;
                                        this = r3;
                                        try {
                                            long e = hwc.h(ckaVar2.a).e();
                                            tL_peerUser.user_id = e;
                                            peer.user_id = e;
                                            tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                            tL_message.message = "";
                                            tL_message.attachPath = string3;
                                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                            tL_message.media = tL_messageMediaDocument;
                                            tL_messageMediaDocument.flags |= 3;
                                            tL_messageMediaDocument.document = new TLRPC.TL_document();
                                            tL_message.flags |= 768;
                                            String F = ok4.F(file);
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
                                            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                            tL_documentAttributeFilename.file_name = file.getName();
                                            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                            arrayList.add(new fi7(ckaVar2.a, tL_message, false, true));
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
                                        tk4.g(e, true);
                                        cn.g3(new aha(ckaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
                        cn.g3(new aha(ckaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
        E();
        P0();
        this.B1 = cn.M(4.0f);
        this.C1 = cn.M(-20.0f);
        this.T1 = z;
        this.S1 = ix3.q(this.a).k();
        this.U1 = ckaVar;
        this.Z1 = kycVar;
        hb5 d = this.Y0.d(new bka(this));
        this.g2 = d;
        if (Build.VERSION.SDK_INT >= 31 && yxa.f()) {
            qx3 qx3Var = new qx3(false);
            this.f2 = qx3Var;
            this.Y0.a(qx3Var);
            lb5 lb5Var = new lb5(d);
            lb5Var.f = d;
            lb5Var.d = qx3Var;
            lb5Var.e = -2;
            ko0Var = new ko0(lb5Var, lb5Var, lb5Var);
            ko0Var.k = true;
            if (ol6.e(262144)) {
                M = cn.M(8.0f);
            } else {
                M = cn.M(48.0f);
            }
            ko0Var.d = M;
            ko0Var.e = M;
            ko0Var.j = this.Y0;
        } else {
            this.f2 = null;
            ko0Var = new ko0(d, d, d);
        }
        this.h2 = new ud0(this, (byte) 11);
        int i = l8c.U6;
        z42 z42Var = new z42(context, i, cb3Var);
        this.e2 = z42Var;
        z42Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d2 = frameLayout;
        oz4 oz4Var = new oz4(context, cb3Var);
        oz4Var.r.setOnFocusChangeListener(new j04(this, (byte) 3));
        oz4Var.x = true;
        oz4Var.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
        oz4Var.updateColors();
        oz4Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        oz4Var.r.addTextChangedListener(new os6(this, (byte) 14));
        oz4Var.r.setHint(xo6.M0(2131745395, null));
        frameLayout.addView(z42Var, mgf.g());
        frameLayout.addView(oz4Var, mgf.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        oz4Var.setupBlurredBackground(ko0Var.c(oz4Var, fie.o(cb3Var), false));
        frameLayout.setPadding(cn.M(8.0f) + this.v0, 0, cn.M(8.0f) + this.v0, 0);
        this.b.addView(frameLayout, mgf.e(-1, -2, 55));
        p0(i);
        uo9 uo9Var = this.m1;
        int i2 = this.v0;
        uo9Var.setPadding(i2, 0, i2, 0);
        this.m1.z1();
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93Var);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        if (!z) {
            int i3 = this.a;
            kq7 kq7Var = new kq7(i3, hwc.h(i3).e());
            this.Y1 = kq7Var;
            kq7Var.b();
            Y0();
            X0();
        } else {
            this.Y1 = null;
            if (this.T1 && !this.D2) {
                this.D2 = true;
                Utilities.e.b(new Runnable(this) {
                    public final cka b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                cka ckaVar2 = this.b;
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
                                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                                tL_message.from_id = tL_peerUser;
                                                TLRPC.Peer peer = tL_message.peer_id;
                                                this = r3;
                                                try {
                                                    long e = hwc.h(ckaVar2.a).e();
                                                    tL_peerUser.user_id = e;
                                                    peer.user_id = e;
                                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                                    tL_message.message = "";
                                                    tL_message.attachPath = string3;
                                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                                    tL_message.media = tL_messageMediaDocument;
                                                    tL_messageMediaDocument.flags |= 3;
                                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                                    tL_message.flags |= 768;
                                                    String F = ok4.F(file);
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
                                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                                    tL_documentAttributeFilename.file_name = file.getName();
                                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                                    arrayList.add(new fi7(ckaVar2.a, tL_message, false, true));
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
                                                tk4.g(e, true);
                                                cn.g3(new aha(ckaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
                                cn.g3(new aha(ckaVar2, arrayList, this == 1 ? (byte) 1 : (byte) 0));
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
        this.m1.setOnScrollListener(new lk7(this, (byte) 20));
        this.m1.setOnItemClickListener(new kt(this, kycVar, cb3Var, (byte) 4));
        this.Y0.b(this.m1);
        this.Y0.i(this.b);
        this.Y0.a = new bka(this);
    }

    public static boolean Z0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !dg9.t(" ", str, lowerCase)) {
                String M3 = cn.M3(lowerCase);
                if (!M3.startsWith(str2) && !M3.contains(" ".concat(str2))) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, false, new yja(this, (byte) 0), this.K0);
        this.i2 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131744055, null);
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        a1();
        super.N0(canvas, view);
    }

    @Override
    public final void S(String str) {
        fi7 fi7Var = this.a2;
        if (fi7Var != null && TextUtils.equals(fi7Var.W0(), str)) {
            this.Z1.a(this.a2);
            cka ckaVar = this.U1;
            if (ckaVar != null) {
                ckaVar.dismiss();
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
            String M3 = cn.M3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                fi7 fi7Var = (fi7) obj;
                if (!z) {
                    fi7Var.Y5(this.k2, true);
                    arrayList3.add(fi7Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.W1) {
                    String C1 = fi7Var.C1(true);
                    String A1 = fi7Var.A1(true);
                    if (Z0(lowerCase, M3, C1) || Z0(lowerCase, M3, A1)) {
                        fi7Var.Y5(this.k2, true);
                        arrayList3.add(fi7Var);
                    }
                } else {
                    fi7Var.Y5(null, true);
                    arrayList3.add(fi7Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(htc.E(null));
                    i2 = cn.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.i2.V();
                arrayList.add(htc.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    c52 c52Var = new c52(this, (byte) 9);
                    int i5 = vxa.b;
                    htc M = htc.M(vxa.class);
                    M.H = (fi7) obj2;
                    M.I = c52Var;
                    arrayList.add(M);
                    i2 += cn.M(56.0f);
                }
                if (z2) {
                    arrayList.add(htc.p(4));
                    arrayList.add(htc.p(4));
                    arrayList.add(htc.p(4));
                    i2 += cn.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    htc c = htc.c(i, 2131230875, xo6.M0(2131744892, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += cn.M(50.0f);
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
        String str = pq7.v1(this.a).r4.X.f;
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
                    TLRPC.User user = this.w2;
                    if (user == null) {
                        TLObject f2 = pq7.v1(this.a).f2(str);
                        if (f2 instanceof TLRPC.User) {
                            user = (TLRPC.User) f2;
                        } else {
                            user = null;
                        }
                        this.w2 = user;
                    }
                    if (user == null) {
                        if (!this.x2 && !this.y2) {
                            this.x2 = true;
                            pq7.v1(this.a).d2().a(str, null, new fz9(this, (byte) 3));
                            return;
                        }
                        return;
                    }
                    this.u2 = true;
                    TLRPC.User f = hwc.h(this.a).f();
                    TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
                    tLMethod_messages_getInlineBotResults.bot = pq7.v1(this.a).t1(this.w2);
                    tLMethod_messages_getInlineBotResults.peer = pq7.q1(f);
                    tLMethod_messages_getInlineBotResults.offset = (this.X1.isEmpty() || (r0 = this.s2) == null) ? "" : "";
                    String str5 = this.k2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.A2 = str4;
                    tLMethod_messages_getInlineBotResults.query = str4;
                    this.z2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_getInlineBotResults, new oc((byte) 0), new yja(this, (byte) 1));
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
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
                tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
                String str4 = this.k2;
                if (str4 != null) {
                    str3 = str4;
                }
                this.p2 = str3;
                tLMethod_messages_searchGlobal.q = str3;
                tLMethod_messages_searchGlobal.limit = 20;
                if (arrayList.size() > 0) {
                    fi7 fi7Var = (fi7) y50.g(1, arrayList);
                    tLMethod_messages_searchGlobal.offset_id = fi7Var.i1();
                    tLMethod_messages_searchGlobal.offset_rate = this.l2;
                    tLMethod_messages_searchGlobal.offset_peer = pq7.v1(this.a).m1(fi7.F1(fi7Var.k.peer_id));
                } else {
                    tLMethod_messages_searchGlobal.offset_rate = 0;
                    tLMethod_messages_searchGlobal.offset_id = 0;
                    tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                this.q2 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_searchGlobal, new aka(this, (byte) 0));
                this.i2.O(true);
            }
        }
    }

    public final void a1() {
        float f = cn.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            uo9 uo9Var = this.m1;
            if (i >= uo9Var.getChildCount()) {
                break;
            }
            View childAt = uo9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.d2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.m, f));
        if (f <= org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.m) {
            z = true;
        }
        this.R1.a(z, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.a4) {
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
            hb5 hb5Var = this.g2;
            if (hb5Var != null) {
                hb5Var.a(l8c.u0(l8c.X5, this.K0));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.a).b(this, j38.a4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.a).n(this, j38.a4);
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        int i2;
        if (i == 0) {
            z42 z42Var = this.e2;
            z42Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            z42Var.setVisibility(i2);
        }
    }

    @Override
    public final void G(boolean z) {
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void n(long j, long j2) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
