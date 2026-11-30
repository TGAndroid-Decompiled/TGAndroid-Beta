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
public final class j5a extends oy0 implements hq7, wq3, d94 {
    public int A2;
    public String B2;
    public int C2;
    public final h5a D2;
    public boolean E2;
    public final fm0 S1;
    public final int T1;
    public boolean U1;
    public final j5a V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ze7 Z1;
    public final ngc a2;
    public a77 b2;
    public boolean c2;
    public boolean d2;
    public final FrameLayout e2;
    public final r12 f2;
    public final gr3 g2;
    public final g15 h2;
    public final mr0 i2;
    public jdc j2;
    public a77 k2;
    public String l2;
    public int m2;
    public boolean n2;
    public boolean o2;
    public boolean p2;
    public String q2;
    public int r2;
    public final h5a s2;
    public String t2;
    public boolean u2;
    public boolean v2;
    public boolean w2;
    public TLRPC.User x2;
    public boolean y2;
    public boolean z2;

    public j5a(Context context, boolean z, j5a j5aVar, ngc ngcVar, j63 j63Var) {
        super(2, (trb) j63Var, context, true);
        ll0 ll0Var;
        int M;
        v43 v43Var = v43.h;
        this.S1 = new fm0(0, this, v43Var, 380L, false);
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.r2 = -1;
        this.s2 = new Runnable(this) {
            public final j5a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        j5a j5aVar2 = this.b;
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
                                long e = wec.h(j5aVar2.a).e();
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
                                String E = zc4.E(file);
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
                                arrayList.add(new a77(j5aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                        }
                        hl.d3(new fp9(j5aVar2, arrayList, (byte) 26));
                        return;
                    case 1:
                        this.b.d1();
                        return;
                    default:
                        this.b.c1();
                        return;
                }
            }
        };
        this.A2 = -1;
        this.C2 = -2000000000;
        this.D2 = new Runnable(this) {
            public final j5a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        j5a j5aVar2 = this.b;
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
                                long e = wec.h(j5aVar2.a).e();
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
                                String E = zc4.E(file);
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
                                arrayList.add(new a77(j5aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                        }
                        hl.d3(new fp9(j5aVar2, arrayList, (byte) 26));
                        return;
                    case 1:
                        this.b.d1();
                        return;
                    default:
                        this.b.c1();
                        return;
                }
            }
        };
        this.u1 = 0.35f;
        J();
        U0();
        this.C1 = hl.M(4.0f);
        this.D1 = hl.M(-20.0f);
        this.U1 = z;
        this.T1 = yq3.q(this.a).k();
        this.V1 = j5aVar;
        this.a2 = ngcVar;
        g15 d = this.X0.d(new i5a(this));
        this.h2 = d;
        if (Build.VERSION.SDK_INT >= 31 && qia.f()) {
            gr3 gr3Var = new gr3(false);
            this.g2 = gr3Var;
            this.X0.a(gr3Var);
            j15 j15Var = new j15(d);
            j15Var.f = d;
            j15Var.d = gr3Var;
            j15Var.e = -2;
            ll0Var = new ll0(j15Var, j15Var, j15Var);
            ll0Var.k = true;
            if (oa6.e(262144)) {
                M = hl.M(8.0f);
            } else {
                M = hl.M(48.0f);
            }
            ll0Var.d = M;
            ll0Var.e = M;
            ll0Var.j = this.X0;
        } else {
            this.g2 = null;
            ll0Var = new ll0(d, d, d);
        }
        this.i2 = new mr0(this, (byte) 10);
        int i = xrb.a7;
        r12 r12Var = new r12(i, j63Var, context);
        this.f2 = r12Var;
        r12Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e2 = frameLayout;
        tr4 tr4Var = new tr4(context, j63Var);
        tr4Var.r.setOnFocusChangeListener(new bu3(this, (byte) 3));
        tr4Var.x = true;
        tr4Var.setPadding(hl.M(3.0f), hl.M(3.0f), hl.M(3.0f), hl.M(3.0f));
        tr4Var.updateColors();
        tr4Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        tr4Var.r.addTextChangedListener(new xj6(this, (byte) 11));
        tr4Var.r.setHint(xd6.M0(2131745556, null));
        frameLayout.addView(r12Var, rwe.g());
        frameLayout.addView(tr4Var, rwe.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        tr4Var.setupBlurredBackground(ll0Var.c(tr4Var, cyd.n(j63Var), false));
        frameLayout.setPadding(hl.M(8.0f) + this.u0, 0, hl.M(8.0f) + this.u0, 0);
        this.b.addView(frameLayout, rwe.e(-1, -2, 55));
        u0(i);
        ra9 ra9Var = this.n1;
        int i2 = this.u0;
        ra9Var.setPadding(i2, 0, i2, 0);
        this.n1.u1();
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43Var);
        lc3Var.n(350L);
        this.n1.setItemAnimator(lc3Var);
        if (!z) {
            int i3 = this.a;
            ze7 ze7Var = new ze7(i3, wec.h(i3).e());
            this.Z1 = ze7Var;
            ze7Var.b();
            d1();
            c1();
        } else {
            this.Z1 = null;
            if (this.U1 && !this.E2) {
                this.E2 = true;
                Utilities.e.c(new Runnable(this) {
                    public final j5a b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                j5a j5aVar2 = this.b;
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
                                        long e = wec.h(j5aVar2.a).e();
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
                                        String E = zc4.E(file);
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
                                        arrayList.add(new a77(j5aVar2.a, tL_message, false, true));
                                        i4--;
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    ed4.g(e2, true);
                                }
                                hl.d3(new fp9(j5aVar2, arrayList, (byte) 26));
                                return;
                            case 1:
                                this.b.d1();
                                return;
                            default:
                                this.b.c1();
                                return;
                        }
                    }
                });
            }
        }
        this.n1.setOnScrollListener(new jc8(this, (byte) 16));
        this.n1.setOnItemClickListener(new ir(this, ngcVar, j63Var, (byte) 4));
        this.X0.b(this.n1);
        this.X0.i(this.b);
        n05 n05Var = this.X0;
        n05Var.a = new i5a(this);
        n05Var.d = new y05(hl.M(48.0f));
    }

    public static boolean e1(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !jl9.s(" ", str, lowerCase)) {
                String J3 = hl.J3(lowerCase);
                if (!J3.startsWith(str2) && !J3.contains(" ".concat(str2))) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        int i2;
        if (i == 0) {
            r12 r12Var = this.f2;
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
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, false, new g5a(this, (byte) 0), this.J0);
        this.j2 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131744254, null);
    }

    @Override
    public final void M(String str) {
        a77 a77Var = this.b2;
        if (a77Var != null && TextUtils.equals(a77Var.S0(), str)) {
            this.a2.a(this.b2);
            j5a j5aVar = this.V1;
            if (j5aVar != null) {
                j5aVar.dismiss();
            }
            dismiss();
        }
    }

    @Override
    public final void S0(Canvas canvas, View view) {
        f1();
        super.S0(canvas, view);
    }

    public final int Z0(boolean z, ArrayList arrayList, String str, ArrayList arrayList2, boolean z2, boolean z3, int i) {
        String lowerCase;
        int i2;
        int i3 = 0;
        if (arrayList2 != null && (!arrayList2.isEmpty() || z2)) {
            ArrayList arrayList3 = new ArrayList();
            String str2 = this.l2;
            if (str2 == null) {
                lowerCase = null;
            } else {
                lowerCase = str2.toLowerCase();
            }
            String J3 = hl.J3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                a77 a77Var = (a77) obj;
                if (!z) {
                    a77Var.J5(this.l2, true);
                    arrayList3.add(a77Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.X1) {
                    String y1 = a77Var.y1(true);
                    String w1 = a77Var.w1(true);
                    if (e1(lowerCase, J3, y1) || e1(lowerCase, J3, w1)) {
                        a77Var.J5(this.l2, true);
                        arrayList3.add(a77Var);
                    }
                } else {
                    a77Var.J5(null, true);
                    arrayList3.add(a77Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(acc.C(null));
                    i2 = hl.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.j2.V();
                arrayList.add(acc.u(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    u12 u12Var = new u12(this, (byte) 8);
                    int i5 = nia.b;
                    acc K = acc.K(nia.class);
                    K.H = (a77) obj2;
                    K.I = u12Var;
                    arrayList.add(K);
                    i2 += hl.M(56.0f);
                }
                if (z2) {
                    arrayList.add(acc.p(4));
                    arrayList.add(acc.p(4));
                    arrayList.add(acc.p(4));
                    i2 += hl.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    acc c = acc.c(i, 2131230874, xd6.M0(2131745059, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += hl.M(50.0f);
                }
                this.j2.U();
                return i2;
            }
        }
        return 0;
    }

    public final void a1() {
        if (this.A2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.A2, true);
        }
        this.A2 = -1;
        this.t2 = "";
        this.u2 = false;
        this.Y1.clear();
        this.v2 = false;
        this.w2 = false;
    }

    public final void b1() {
        if (this.r2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.r2, true);
        }
        this.r2 = -1;
        this.m2 = 0;
        this.X1.clear();
        this.o2 = false;
        this.p2 = false;
    }

    public final void c1() {
        String str = ef7.s1(this.a).l4.Q.f;
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.B2;
            String str3 = this.l2;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            if (!TextUtils.equals(str2, str3)) {
                a1();
            }
            if (!this.v2 && !TextUtils.isEmpty(this.l2) && this.l2.length() >= 3) {
                if (this.Y1.isEmpty() || this.u2) {
                    TLRPC.User user = this.x2;
                    if (user == null) {
                        TLObject c2 = ef7.s1(this.a).c2(str);
                        if (c2 instanceof TLRPC.User) {
                            user = (TLRPC.User) c2;
                        } else {
                            user = null;
                        }
                        this.x2 = user;
                    }
                    if (user == null) {
                        if (!this.y2 && !this.z2) {
                            this.y2 = true;
                            ef7.s1(this.a).a2().a(str, null, new hl9(this, (byte) 3));
                            return;
                        }
                        return;
                    }
                    this.v2 = true;
                    TLRPC.User f = wec.h(this.a).f();
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = ef7.s1(this.a).q1(this.x2);
                    tL_messages_getInlineBotResults.peer = ef7.n1(f);
                    tL_messages_getInlineBotResults.offset = (this.Y1.isEmpty() || (r0 = this.t2) == null) ? "" : "";
                    String str5 = this.l2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.B2 = str4;
                    tL_messages_getInlineBotResults.query = str4;
                    this.A2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_getInlineBotResults, new ic((byte) 0), new g5a(this, (byte) 1));
                    this.j2.O(true);
                }
            }
        }
    }

    public final void d1() {
        if (!this.U1) {
            String str = this.q2;
            String str2 = this.l2;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            if (!TextUtils.equals(str, str2)) {
                b1();
            }
            if (!this.o2) {
                ArrayList arrayList = this.X1;
                if (!arrayList.isEmpty() && !this.n2) {
                    return;
                }
                this.o2 = true;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
                tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
                String str4 = this.l2;
                if (str4 != null) {
                    str3 = str4;
                }
                this.q2 = str3;
                tL_messages_searchGlobal.q = str3;
                tL_messages_searchGlobal.limit = 20;
                if (arrayList.size() > 0) {
                    a77 a77Var = (a77) b00.g(1, arrayList);
                    tL_messages_searchGlobal.offset_id = a77Var.e1();
                    tL_messages_searchGlobal.offset_rate = this.m2;
                    tL_messages_searchGlobal.offset_peer = ef7.s1(this.a).j1(a77.B1(a77Var.k.peer_id));
                } else {
                    tL_messages_searchGlobal.offset_rate = 0;
                    tL_messages_searchGlobal.offset_id = 0;
                    tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                this.r2 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_searchGlobal, new pt9(this, (byte) 1));
                this.j2.O(true);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.V3) {
            this.j2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (this.k2 != null && MediaController.z().H(this.k2)) {
            MediaController.z().m(true, true, false, false);
        }
        this.k2 = null;
    }

    public final void f1() {
        float f = hl.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            ra9 ra9Var = this.n1;
            if (i >= ra9Var.getChildCount()) {
                break;
            }
            View childAt = ra9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.e2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hl.m, f));
        if (f <= org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hl.m) {
            z = true;
        }
        this.S1.a(z, true);
    }

    @Override
    public final int getObserverTag() {
        return this.T1;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.a).b(this, lq7.V3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.a).n(this, lq7.V3);
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            g15 g15Var = this.h2;
            if (g15Var != null) {
                g15Var.a(xrb.v0(xrb.d6, this.J0));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void A(boolean z) {
    }

    @Override
    public final void X(float f, int i) {
    }

    @Override
    public final void h(long j, long j2) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
