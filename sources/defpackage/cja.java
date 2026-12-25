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
public final class cja extends j11 implements r28, ex3, fg4 {
    public String A2;
    public int B2;
    public final zia C2;
    public boolean D2;
    public final ep0 R1;
    public final int S1;
    public boolean T1;
    public final cja U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final xp7 Y1;
    public final cxc Z1;
    public qh7 a2;
    public boolean b2;
    public boolean c2;
    public final FrameLayout d2;
    public final x42 e2;
    public final ox3 f2;
    public final fb5 g2;
    public final ud0 h2;
    public jtc i2;
    public qh7 j2;
    public String k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public String p2;
    public int q2;
    public final zia r2;
    public String s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public TLRPC.User w2;
    public boolean x2;
    public boolean y2;
    public int z2;

    public cja(Context context, boolean z, cja cjaVar, cxc cxcVar, ab3 ab3Var) {
        super(2, (z6c) ab3Var, context, true);
        jo0 jo0Var;
        int M;
        k93 k93Var = k93.h;
        this.R1 = new ep0(0, this, k93Var, 380L, false);
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.q2 = -1;
        this.r2 = new Runnable(this) {
            public final cja b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        cja cjaVar2 = this.b;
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
                                long e = yuc.h(cjaVar2.a).e();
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
                                String F = mk4.F(file);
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
                                arrayList.add(new qh7(cjaVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                        }
                        cn.g3(new qy9(cjaVar2, arrayList, (byte) 29));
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
            public final cja b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        cja cjaVar2 = this.b;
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
                                long e = yuc.h(cjaVar2.a).e();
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
                                String F = mk4.F(file);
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
                                arrayList.add(new qh7(cjaVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                        }
                        cn.g3(new qy9(cjaVar2, arrayList, (byte) 29));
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
        this.S1 = gx3.q(this.a).k();
        this.U1 = cjaVar;
        this.Z1 = cxcVar;
        fb5 d = this.Y0.d(new bja(this));
        this.g2 = d;
        if (Build.VERSION.SDK_INT >= 31 && xwa.f()) {
            ox3 ox3Var = new ox3(false);
            this.f2 = ox3Var;
            this.Y0.a(ox3Var);
            jb5 jb5Var = new jb5(d);
            jb5Var.f = d;
            jb5Var.d = ox3Var;
            jb5Var.e = -2;
            jo0Var = new jo0(jb5Var, jb5Var, jb5Var);
            jo0Var.k = true;
            if (ml6.e(262144)) {
                M = cn.M(8.0f);
            } else {
                M = cn.M(48.0f);
            }
            jo0Var.d = M;
            jo0Var.e = M;
            jo0Var.j = this.Y0;
        } else {
            this.f2 = null;
            jo0Var = new jo0(d, d, d);
        }
        this.h2 = new ud0(this, (byte) 11);
        int i = d7c.U6;
        x42 x42Var = new x42(context, i, ab3Var);
        this.e2 = x42Var;
        x42Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d2 = frameLayout;
        mz4 mz4Var = new mz4(context, ab3Var);
        mz4Var.r.setOnFocusChangeListener(new h04(this, (byte) 3));
        mz4Var.x = true;
        mz4Var.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
        mz4Var.updateColors();
        mz4Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        mz4Var.r.addTextChangedListener(new ms6(this, (byte) 14));
        mz4Var.r.setHint(uo6.M0(2131745398, null));
        frameLayout.addView(x42Var, eff.g());
        frameLayout.addView(mz4Var, eff.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        mz4Var.setupBlurredBackground(jo0Var.c(mz4Var, che.o(ab3Var), false));
        frameLayout.setPadding(cn.M(8.0f) + this.v0, 0, cn.M(8.0f) + this.v0, 0);
        this.b.addView(frameLayout, eff.e(-1, -2, 55));
        p0(i);
        un9 un9Var = this.m1;
        int i2 = this.v0;
        un9Var.setPadding(i2, 0, i2, 0);
        this.m1.z1();
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93Var);
        rh3Var.n(350L);
        this.m1.setItemAnimator(rh3Var);
        if (!z) {
            int i3 = this.a;
            xp7 xp7Var = new xp7(i3, yuc.h(i3).e());
            this.Y1 = xp7Var;
            xp7Var.b();
            Y0();
            X0();
        } else {
            this.Y1 = null;
            if (this.T1 && !this.D2) {
                this.D2 = true;
                Utilities.e.b(new Runnable(this) {
                    public final cja b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                cja cjaVar2 = this.b;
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
                                        long e = yuc.h(cjaVar2.a).e();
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
                                        String F = mk4.F(file);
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
                                        arrayList.add(new qh7(cjaVar2.a, tL_message, false, true));
                                        i4--;
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    rk4.g(e2, true);
                                }
                                cn.g3(new qy9(cjaVar2, arrayList, (byte) 29));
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
        this.m1.setOnScrollListener(new wj7(this, (byte) 20));
        this.m1.setOnItemClickListener(new kt(this, cxcVar, ab3Var, (byte) 4));
        this.Y0.b(this.m1);
        this.Y0.i(this.b);
        this.Y0.a = new bja(this);
    }

    public static boolean Z0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !hd9.s(" ", str, lowerCase)) {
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
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, false, new yia(this, (byte) 0), this.K0);
        this.i2 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131744058, null);
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        a1();
        super.N0(canvas, view);
    }

    @Override
    public final void S(String str) {
        qh7 qh7Var = this.a2;
        if (qh7Var != null && TextUtils.equals(qh7Var.W0(), str)) {
            this.Z1.a(this.a2);
            cja cjaVar = this.U1;
            if (cjaVar != null) {
                cjaVar.dismiss();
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
                qh7 qh7Var = (qh7) obj;
                if (!z) {
                    qh7Var.Y5(this.k2, true);
                    arrayList3.add(qh7Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.W1) {
                    String C1 = qh7Var.C1(true);
                    String A1 = qh7Var.A1(true);
                    if (Z0(lowerCase, M3, C1) || Z0(lowerCase, M3, A1)) {
                        qh7Var.Y5(this.k2, true);
                        arrayList3.add(qh7Var);
                    }
                } else {
                    qh7Var.Y5(null, true);
                    arrayList3.add(qh7Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(yrc.E(null));
                    i2 = cn.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.i2.V();
                arrayList.add(yrc.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    a52 a52Var = new a52(this, (byte) 9);
                    int i5 = uwa.b;
                    yrc M = yrc.M(uwa.class);
                    M.H = (qh7) obj2;
                    M.I = a52Var;
                    arrayList.add(M);
                    i2 += cn.M(56.0f);
                }
                if (z2) {
                    arrayList.add(yrc.p(4));
                    arrayList.add(yrc.p(4));
                    arrayList.add(yrc.p(4));
                    i2 += cn.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    yrc c = yrc.c(i, 2131230875, uo6.M0(2131744895, null));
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
        String str = cq7.w1(this.a).r4.X.f;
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
                        TLObject g2 = cq7.w1(this.a).g2(str);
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
                            cq7.w1(this.a).e2().a(str, null, new yw9(this, (byte) 4));
                            return;
                        }
                        return;
                    }
                    this.u2 = true;
                    TLRPC.User f = yuc.h(this.a).f();
                    TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
                    tLMethod_messages_getInlineBotResults.bot = cq7.w1(this.a).u1(this.w2);
                    tLMethod_messages_getInlineBotResults.peer = cq7.r1(f);
                    tLMethod_messages_getInlineBotResults.offset = (this.X1.isEmpty() || (r0 = this.s2) == null) ? "" : "";
                    String str5 = this.k2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.A2 = str4;
                    tLMethod_messages_getInlineBotResults.query = str4;
                    this.z2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_getInlineBotResults, new oc((byte) 0), new yia(this, (byte) 1));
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
                    qh7 qh7Var = (qh7) y50.g(1, arrayList);
                    tLMethod_messages_searchGlobal.offset_id = qh7Var.i1();
                    tLMethod_messages_searchGlobal.offset_rate = this.l2;
                    tLMethod_messages_searchGlobal.offset_peer = cq7.w1(this.a).n1(qh7.F1(qh7Var.k.peer_id));
                } else {
                    tLMethod_messages_searchGlobal.offset_rate = 0;
                    tLMethod_messages_searchGlobal.offset_id = 0;
                    tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                this.q2 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_searchGlobal, new aja(this, (byte) 0));
                this.i2.O(true);
            }
        }
    }

    public final void a1() {
        float f = cn.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            un9 un9Var = this.m1;
            if (i >= un9Var.getChildCount()) {
                break;
            }
            View childAt = un9Var.getChildAt(i);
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
        if (i == v28.a4) {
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
            fb5 fb5Var = this.g2;
            if (fb5Var != null) {
                fb5Var.a(d7c.u0(d7c.X5, this.K0));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.a).b(this, v28.a4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.a).n(this, v28.a4);
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        int i2;
        if (i == 0) {
            x42 x42Var = this.e2;
            x42Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            x42Var.setVisibility(i2);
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
    public final void u0(float f, int i) {
    }
}
