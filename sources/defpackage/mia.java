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
public final class mia extends k01 implements r18, zv3, df4 {
    public String A2;
    public int B2;
    public final kia C2;
    public boolean D2;
    public final fo0 R1;
    public final int S1;
    public boolean T1;
    public final mia U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final zo7 Y1;
    public final yvc Z1;
    public ug7 a2;
    public boolean b2;
    public boolean c2;
    public final FrameLayout d2;
    public final c42 e2;
    public final jw3 f2;
    public final y95 g2;
    public final uc0 h2;
    public ksc i2;
    public ug7 j2;
    public String k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public String p2;
    public int q2;
    public final kia r2;
    public String s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public TLRPC.User w2;
    public boolean x2;
    public boolean y2;
    public int z2;

    public mia(Context context, boolean z, mia miaVar, yvc yvcVar, y93 y93Var) {
        super(2, (f6c) y93Var, context, true);
        jn0 jn0Var;
        int M;
        i83 i83Var = i83.h;
        this.R1 = new fo0(0, this, i83Var, 380L, false);
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.q2 = -1;
        this.r2 = new Runnable(this) {
            public final mia b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        mia miaVar2 = this.b;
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
                                long e = ztc.h(miaVar2.a).e();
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
                                String E = kj4.E(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (E.length() <= 0) {
                                    E = "mp3";
                                }
                                sb.append(E);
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
                                arrayList.add(new ug7(miaVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                        }
                        cm.f3(new ay9(miaVar2, arrayList, (byte) 29));
                        return;
                    case 1:
                        this.b.X0();
                        return;
                    default:
                        this.b.W0();
                        return;
                }
            }
        };
        this.z2 = -1;
        this.B2 = -2000000000;
        this.C2 = new Runnable(this) {
            public final mia b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        mia miaVar2 = this.b;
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
                                long e = ztc.h(miaVar2.a).e();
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
                                String E = kj4.E(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (E.length() <= 0) {
                                    E = "mp3";
                                }
                                sb.append(E);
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
                                arrayList.add(new ug7(miaVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                        }
                        cm.f3(new ay9(miaVar2, arrayList, (byte) 29));
                        return;
                    case 1:
                        this.b.X0();
                        return;
                    default:
                        this.b.W0();
                        return;
                }
            }
        };
        this.t1 = 0.35f;
        D();
        O0();
        this.B1 = cm.M(4.0f);
        this.C1 = cm.M(-20.0f);
        this.T1 = z;
        this.S1 = bw3.q(this.a).k();
        this.U1 = miaVar;
        this.Z1 = yvcVar;
        y95 d = this.Y0.d(new lia(this));
        this.g2 = d;
        if (Build.VERSION.SDK_INT >= 31 && hwa.f()) {
            jw3 jw3Var = new jw3(false);
            this.f2 = jw3Var;
            this.Y0.a(jw3Var);
            ca5 ca5Var = new ca5(d);
            ca5Var.f = d;
            ca5Var.d = jw3Var;
            ca5Var.e = -2;
            jn0Var = new jn0(ca5Var, ca5Var, ca5Var);
            jn0Var.k = true;
            if (fk6.e(262144)) {
                M = cm.M(8.0f);
            } else {
                M = cm.M(48.0f);
            }
            jn0Var.d = M;
            jn0Var.e = M;
            jn0Var.j = this.Y0;
        } else {
            this.f2 = null;
            jn0Var = new jn0(d, d, d);
        }
        this.h2 = new uc0(this, (byte) 11);
        int i = j6c.U6;
        c42 c42Var = new c42(context, i, y93Var);
        this.e2 = c42Var;
        c42Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d2 = frameLayout;
        ky4 ky4Var = new ky4(context, y93Var);
        ky4Var.r.setOnFocusChangeListener(new bz3(this, (byte) 3));
        ky4Var.x = true;
        ky4Var.setPadding(cm.M(3.0f), cm.M(3.0f), cm.M(3.0f), cm.M(3.0f));
        ky4Var.updateColors();
        ky4Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        ky4Var.r.addTextChangedListener(new xr6(this, (byte) 13));
        ky4Var.r.setHint(on6.M0(2131745440, null));
        frameLayout.addView(c42Var, zdf.g());
        frameLayout.addView(ky4Var, zdf.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        ky4Var.setupBlurredBackground(jn0Var.c(ky4Var, pfe.n(y93Var), false));
        frameLayout.setPadding(cm.M(8.0f) + this.v0, 0, cm.M(8.0f) + this.v0, 0);
        this.b.addView(frameLayout, zdf.e(-1, -2, 55));
        o0(i);
        bn9 bn9Var = this.m1;
        int i2 = this.v0;
        bn9Var.setPadding(i2, 0, i2, 0);
        this.m1.y1();
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83Var);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        if (!z) {
            int i3 = this.a;
            zo7 zo7Var = new zo7(i3, ztc.h(i3).e());
            this.Y1 = zo7Var;
            zo7Var.b();
            X0();
            W0();
        } else {
            this.Y1 = null;
            if (this.T1 && !this.D2) {
                this.D2 = true;
                Utilities.e.b(new Runnable(this) {
                    public final mia b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                mia miaVar2 = this.b;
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
                                        long e = ztc.h(miaVar2.a).e();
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
                                        String E = kj4.E(file);
                                        TLRPC.Document document = tL_message.media.document;
                                        document.id = 0L;
                                        document.access_hash = 0L;
                                        document.file_reference = new byte[0];
                                        document.date = tL_message.date;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("audio/");
                                        if (E.length() <= 0) {
                                            E = "mp3";
                                        }
                                        sb.append(E);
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
                                        arrayList.add(new ug7(miaVar2.a, tL_message, false, true));
                                        i4--;
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    pj4.g(e2, true);
                                }
                                cm.f3(new ay9(miaVar2, arrayList, (byte) 29));
                                return;
                            case 1:
                                this.b.X0();
                                return;
                            default:
                                this.b.W0();
                                return;
                        }
                    }
                });
            }
        }
        this.m1.setOnScrollListener(new xu7(this, (byte) 19));
        this.m1.setOnItemClickListener(new js(this, yvcVar, y93Var, (byte) 4));
        this.Y0.b(this.m1);
        this.Y0.i(this.b);
        this.Y0.a = new lia(this);
    }

    public static boolean Y0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !le9.t(" ", str, lowerCase)) {
                String L3 = cm.L3(lowerCase);
                if (!L3.startsWith(str2) && !L3.contains(" ".concat(str2))) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, false, new jia(this, (byte) 0), this.K0);
        this.i2 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131744129, null);
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        int i2;
        if (i == 0) {
            c42 c42Var = this.e2;
            c42Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            c42Var.setVisibility(i2);
        }
    }

    @Override
    public final void M0(Canvas canvas, View view) {
        Z0();
        super.M0(canvas, view);
    }

    @Override
    public final void S(String str) {
        ug7 ug7Var = this.a2;
        if (ug7Var != null && TextUtils.equals(ug7Var.T0(), str)) {
            this.Z1.a(this.a2);
            mia miaVar = this.U1;
            if (miaVar != null) {
                miaVar.dismiss();
            }
            dismiss();
        }
    }

    public final int T0(boolean z, ArrayList arrayList, String str, ArrayList arrayList2, boolean z2, boolean z3, int i) {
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
            String L3 = cm.L3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                ug7 ug7Var = (ug7) obj;
                if (!z) {
                    ug7Var.R5(this.k2, true);
                    arrayList3.add(ug7Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.W1) {
                    String z1 = ug7Var.z1(true);
                    String x1 = ug7Var.x1(true);
                    if (Y0(lowerCase, L3, z1) || Y0(lowerCase, L3, x1)) {
                        ug7Var.R5(this.k2, true);
                        arrayList3.add(ug7Var);
                    }
                } else {
                    ug7Var.R5(null, true);
                    arrayList3.add(ug7Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(zqc.E(null));
                    i2 = cm.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.i2.V();
                arrayList.add(zqc.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    f42 f42Var = new f42(this, (byte) 9);
                    int i5 = ewa.b;
                    zqc M = zqc.M(ewa.class);
                    M.H = (ug7) obj2;
                    M.I = f42Var;
                    arrayList.add(M);
                    i2 += cm.M(56.0f);
                }
                if (z2) {
                    arrayList.add(zqc.p(4));
                    arrayList.add(zqc.p(4));
                    arrayList.add(zqc.p(4));
                    i2 += cm.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    zqc c = zqc.c(i, 2131230874, on6.M0(2131744937, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += cm.M(50.0f);
                }
                this.i2.U();
                return i2;
            }
        }
        return 0;
    }

    public final void U0() {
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

    public final void V0() {
        if (this.q2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.q2, true);
        }
        this.q2 = -1;
        this.l2 = 0;
        this.W1.clear();
        this.n2 = false;
        this.o2 = false;
    }

    public final void W0() {
        String str = ep7.s1(this.a).q4.T.f;
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.A2;
            String str3 = this.k2;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            if (!TextUtils.equals(str2, str3)) {
                U0();
            }
            if (!this.u2 && !TextUtils.isEmpty(this.k2) && this.k2.length() >= 3) {
                if (this.X1.isEmpty() || this.t2) {
                    TLRPC.User user = this.w2;
                    if (user == null) {
                        TLObject c2 = ep7.s1(this.a).c2(str);
                        if (c2 instanceof TLRPC.User) {
                            user = (TLRPC.User) c2;
                        } else {
                            user = null;
                        }
                        this.w2 = user;
                    }
                    if (user == null) {
                        if (!this.x2 && !this.y2) {
                            this.x2 = true;
                            ep7.s1(this.a).a2().a(str, null, new nx9(this, (byte) 3));
                            return;
                        }
                        return;
                    }
                    this.u2 = true;
                    TLRPC.User f = ztc.h(this.a).f();
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = ep7.s1(this.a).q1(this.w2);
                    tL_messages_getInlineBotResults.peer = ep7.n1(f);
                    tL_messages_getInlineBotResults.offset = (this.X1.isEmpty() || (r0 = this.s2) == null) ? "" : "";
                    String str5 = this.k2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.A2 = str4;
                    tL_messages_getInlineBotResults.query = str4;
                    this.z2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_getInlineBotResults, new tc((byte) 0), new jia(this, (byte) 1));
                    this.i2.O(true);
                }
            }
        }
    }

    public final void X0() {
        if (!this.T1) {
            String str = this.p2;
            String str2 = this.k2;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            if (!TextUtils.equals(str, str2)) {
                V0();
            }
            if (!this.n2) {
                ArrayList arrayList = this.W1;
                if (!arrayList.isEmpty() && !this.m2) {
                    return;
                }
                this.n2 = true;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
                tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
                String str4 = this.k2;
                if (str4 != null) {
                    str3 = str4;
                }
                this.p2 = str3;
                tL_messages_searchGlobal.q = str3;
                tL_messages_searchGlobal.limit = 20;
                if (arrayList.size() > 0) {
                    ug7 ug7Var = (ug7) y40.g(1, arrayList);
                    tL_messages_searchGlobal.offset_id = ug7Var.f1();
                    tL_messages_searchGlobal.offset_rate = this.l2;
                    tL_messages_searchGlobal.offset_peer = ep7.s1(this.a).j1(ug7.C1(ug7Var.k.peer_id));
                } else {
                    tL_messages_searchGlobal.offset_rate = 0;
                    tL_messages_searchGlobal.offset_id = 0;
                    tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                this.q2 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_searchGlobal, new u2a(this, (byte) 2));
                this.i2.O(true);
            }
        }
    }

    public final void Z0() {
        float f = cm.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            bn9 bn9Var = this.m1;
            if (i >= bn9Var.getChildCount()) {
                break;
            }
            View childAt = bn9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.d2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cm.m, f));
        if (f <= org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cm.m) {
            z = true;
        }
        this.R1.a(z, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.X3) {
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
    public final void k0() {
        try {
            super.k0();
            y95 y95Var = this.g2;
            if (y95Var != null) {
                y95Var.a(j6c.u0(j6c.X5, this.K0));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.X3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.a).n(this, v18.X3);
    }

    @Override
    public final void F(boolean z) {
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void n(long j, long j2) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
