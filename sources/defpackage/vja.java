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
public final class vja extends e11 implements a38, ax3, ag4 {
    public String A2;
    public int B2;
    public final rja C2;
    public boolean D2;
    public final bp0 R1;
    public final int S1;
    public boolean T1;
    public final vja U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final fq7 Y1;
    public final qhe Z1;
    public vh7 a2;
    public boolean b2;
    public boolean c2;
    public final FrameLayout d2;
    public final s42 e2;
    public final kx3 f2;
    public final bb5 g2;
    public final sd0 h2;
    public wde i2;
    public vh7 j2;
    public String k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public String p2;
    public int q2;
    public final rja r2;
    public String s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public TLRPC.User w2;
    public boolean x2;
    public boolean y2;
    public int z2;

    public vja(Context context, boolean z, vja vjaVar, qhe qheVar, ua3 ua3Var) {
        super(2, (krd) ua3Var, context, true);
        go0 go0Var;
        int M;
        d93 d93Var = d93.h;
        this.R1 = new bp0(0, this, d93Var, 380L, false);
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.q2 = -1;
        this.r2 = new Runnable(this) {
            public final vja b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        vja vjaVar2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i = -2000000000;
                            while (query.moveToNext()) {
                                query.getInt(0);
                                String string = query.getString(1);
                                String string2 = query.getString(2);
                                String string3 = query.getString(3);
                                int i2 = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(string3);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = mfe.h(vjaVar2.a).e();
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
                                String F = hk4.F(file);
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
                                arrayList.add(new vh7(vjaVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                        }
                        an.h3(new tja(vjaVar2, arrayList, (byte) 1));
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
            public final vja b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        vja vjaVar2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i = -2000000000;
                            while (query.moveToNext()) {
                                query.getInt(0);
                                String string = query.getString(1);
                                String string2 = query.getString(2);
                                String string3 = query.getString(3);
                                int i2 = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(string3);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = mfe.h(vjaVar2.a).e();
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
                                String F = hk4.F(file);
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
                                arrayList.add(new vh7(vjaVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                        }
                        an.h3(new tja(vjaVar2, arrayList, (byte) 1));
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
        this.B1 = an.M(4.0f);
        this.C1 = an.M(-20.0f);
        this.T1 = z;
        this.S1 = cx3.q(this.a).k();
        this.U1 = vjaVar;
        this.Z1 = qheVar;
        bb5 d = this.Y0.d(new uja(this));
        this.g2 = d;
        if (Build.VERSION.SDK_INT >= 31 && pxa.f()) {
            kx3 kx3Var = new kx3(false);
            this.f2 = kx3Var;
            this.Y0.a(kx3Var);
            fb5 fb5Var = new fb5(d);
            fb5Var.f = d;
            fb5Var.d = kx3Var;
            fb5Var.e = -2;
            go0Var = new go0(fb5Var, fb5Var, fb5Var);
            go0Var.k = true;
            if (il6.e(262144)) {
                M = an.M(8.0f);
            } else {
                M = an.M(48.0f);
            }
            go0Var.d = M;
            go0Var.e = M;
            go0Var.j = this.Y0;
        } else {
            this.f2 = null;
            go0Var = new go0(d, d, d);
        }
        this.h2 = new sd0(this, (byte) 11);
        int i = ord.U6;
        s42 s42Var = new s42(context, i, ua3Var);
        this.e2 = s42Var;
        s42Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d2 = frameLayout;
        iz4 iz4Var = new iz4(context, ua3Var);
        iz4Var.r.setOnFocusChangeListener(new d04(this, (byte) 3));
        iz4Var.x = true;
        iz4Var.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
        iz4Var.updateColors();
        iz4Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        iz4Var.r.addTextChangedListener(new is6(this, (byte) 15));
        iz4Var.r.setHint(qo6.M0(2131745398, null));
        frameLayout.addView(s42Var, tzg.g());
        frameLayout.addView(iz4Var, tzg.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        iz4Var.setupBlurredBackground(go0Var.c(iz4Var, r1g.o(ua3Var), false));
        frameLayout.setPadding(an.M(8.0f) + this.v0, 0, an.M(8.0f) + this.v0, 0);
        this.b.addView(frameLayout, tzg.e(-1, -2, 55));
        q0(i);
        oo9 oo9Var = this.m1;
        int i2 = this.v0;
        oo9Var.setPadding(i2, 0, i2, 0);
        this.m1.z1();
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93Var);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        if (!z) {
            int i3 = this.a;
            fq7 fq7Var = new fq7(i3, mfe.h(i3).e());
            this.Y1 = fq7Var;
            fq7Var.b();
            Y0();
            X0();
        } else {
            this.Y1 = null;
            if (this.T1 && !this.D2) {
                this.D2 = true;
                Utilities.e.b(new Runnable(this) {
                    public final vja b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                vja vjaVar2 = this.b;
                                String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                                ArrayList arrayList = new ArrayList();
                                try {
                                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                                    int i4 = -2000000000;
                                    while (query.moveToNext()) {
                                        query.getInt(0);
                                        String string = query.getString(1);
                                        String string2 = query.getString(2);
                                        String string3 = query.getString(3);
                                        int i22 = (int) (query.getLong(4) / 1000);
                                        query.getString(5);
                                        File file = new File(string3);
                                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                        tL_message.out = true;
                                        tL_message.id = i4;
                                        tL_message.peer_id = new TLRPC.TL_peerUser();
                                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                        tL_message.from_id = tL_peerUser;
                                        TLRPC.Peer peer = tL_message.peer_id;
                                        long e = mfe.h(vjaVar2.a).e();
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
                                        String F = hk4.F(file);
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
                                        arrayList.add(new vh7(vjaVar2.a, tL_message, false, true));
                                        i4--;
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    mk4.g(e2, true);
                                }
                                an.h3(new tja(vjaVar2, arrayList, (byte) 1));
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
        this.m1.setOnScrollListener(new bk7(this, (byte) 20));
        this.m1.setOnItemClickListener(new ht(this, qheVar, ua3Var, (byte) 4));
        this.Y0.b(this.m1);
        this.Y0.i(this.b);
        this.Y0.a = new uja(this);
    }

    public static boolean Z0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !de9.s(" ", str, lowerCase)) {
                String N3 = an.N3(lowerCase);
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
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, false, new qja(this, (byte) 0), this.K0);
        this.i2 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131744058, null);
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        a1();
        super.N0(canvas, view);
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        int i2;
        if (i == 0) {
            s42 s42Var = this.e2;
            s42Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            s42Var.setVisibility(i2);
        }
    }

    @Override
    public final void S(String str) {
        vh7 vh7Var = this.a2;
        if (vh7Var != null && TextUtils.equals(vh7Var.W0(), str)) {
            this.Z1.a(this.a2);
            vja vjaVar = this.U1;
            if (vjaVar != null) {
                vjaVar.dismiss();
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
            String N3 = an.N3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                vh7 vh7Var = (vh7) obj;
                if (!z) {
                    vh7Var.Y5(this.k2, true);
                    arrayList3.add(vh7Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.W1) {
                    String C1 = vh7Var.C1(true);
                    String A1 = vh7Var.A1(true);
                    if (Z0(lowerCase, N3, C1) || Z0(lowerCase, N3, A1)) {
                        vh7Var.Y5(this.k2, true);
                        arrayList3.add(vh7Var);
                    }
                } else {
                    vh7Var.Y5(null, true);
                    arrayList3.add(vh7Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(lce.E(null));
                    i2 = an.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.i2.V();
                arrayList.add(lce.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    v42 v42Var = new v42(this, (byte) 9);
                    int i5 = mxa.b;
                    lce M = lce.M(mxa.class);
                    M.H = (vh7) obj2;
                    M.I = v42Var;
                    arrayList.add(M);
                    i2 += an.M(56.0f);
                }
                if (z2) {
                    arrayList.add(lce.p(4));
                    arrayList.add(lce.p(4));
                    arrayList.add(lce.p(4));
                    i2 += an.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    lce c = lce.c(i, 2131230875, qo6.M0(2131744895, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += an.M(50.0f);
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
        String str = kq7.w1(this.a).r4.X.f;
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
                        TLObject g2 = kq7.w1(this.a).g2(str);
                        if (g2 instanceof TLRPC.User) {
                            user = (TLRPC.User) g2;
                        } else {
                            user = null;
                        }
                        this.w2 = user;
                    }
                    if (user == null) {
                        if (!this.x2 && !this.y2) {
                            this.x2 = true;
                            kq7.w1(this.a).e2().a(str, null, new rx9(this, (byte) 4));
                            return;
                        }
                        return;
                    }
                    this.u2 = true;
                    TLRPC.User f = mfe.h(this.a).f();
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = kq7.w1(this.a).u1(this.w2);
                    tLMethod.peer = kq7.r1(f);
                    tLMethod.offset = (this.X1.isEmpty() || (r0 = this.s2) == null) ? "" : "";
                    String str5 = this.k2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.A2 = str4;
                    tLMethod.query = str4;
                    this.z2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new oc((byte) 0), new qja(this, (byte) 1));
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
                tLMethod.filter = new TLRPC.TL_inputMessagesFilterMusic();
                String str4 = this.k2;
                if (str4 != null) {
                    str3 = str4;
                }
                this.p2 = str3;
                tLMethod.q = str3;
                tLMethod.limit = 20;
                if (arrayList.size() > 0) {
                    vh7 vh7Var = (vh7) w50.g(1, arrayList);
                    tLMethod.offset_id = vh7Var.i1();
                    tLMethod.offset_rate = this.l2;
                    tLMethod.offset_peer = kq7.w1(this.a).n1(vh7.F1(vh7Var.k.peer_id));
                } else {
                    tLMethod.offset_rate = 0;
                    tLMethod.offset_id = 0;
                    tLMethod.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                this.q2 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new sja(this, (byte) 0));
                this.i2.O(true);
            }
        }
    }

    public final void a1() {
        float f = an.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            oo9 oo9Var = this.m1;
            if (i >= oo9Var.getChildCount()) {
                break;
            }
            View childAt = oo9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.d2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + an.m, f));
        if (f <= org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + an.m) {
            z = true;
        }
        this.R1.a(z, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.a4) {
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
            bb5 bb5Var = this.g2;
            if (bb5Var != null) {
                bb5Var.a(ord.u0(ord.X5, this.K0));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.a).b(this, e38.a4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.a).n(this, e38.a4);
    }

    @Override
    public final void F(boolean z) {
    }

    @Override
    public final void e0(float f, int i) {
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
