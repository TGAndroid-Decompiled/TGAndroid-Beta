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
public final class oca extends sz0 implements tw7, mt3, nb4 {
    public boolean A2;
    public final mn0 O1;
    public final int P1;
    public boolean Q1;
    public final oca R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final kk7 V1;
    public final cqc W1;
    public fc7 X1;
    public boolean Y1;
    public boolean Z1;
    public final FrameLayout a2;
    public final t22 b2;
    public final wt3 c2;
    public final u55 d2;
    public final jc0 e2;
    public jmc f2;
    public fc7 g2;
    public String h2;
    public int i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public String m2;
    public int n2;
    public final lca o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public boolean s2;
    public TLRPC.User t2;
    public boolean u2;
    public boolean v2;
    public int w2;
    public String x2;
    public int y2;
    public final lca z2;

    public oca(Context context, boolean z, oca ocaVar, cqc cqcVar, n83 n83Var) {
        super(2, (k0c) n83Var, context, true);
        sm0 sm0Var;
        int M;
        a73 a73Var = a73.h;
        this.O1 = new mn0(0, this, a73Var, 380L, false);
        this.S1 = new ArrayList();
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.n2 = -1;
        this.o2 = new Runnable(this) {
            public final oca b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        oca ocaVar2 = this.b;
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
                                long e = znc.h(ocaVar2.a).e();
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
                                String F = uf4.F(file);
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
                                arrayList.add(new fc7(ocaVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                        }
                        bm.g3(new ay9(ocaVar2, arrayList, (byte) 21));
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
        this.w2 = -1;
        this.y2 = -2000000000;
        this.z2 = new Runnable(this) {
            public final oca b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        oca ocaVar2 = this.b;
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
                                long e = znc.h(ocaVar2.a).e();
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
                                String F = uf4.F(file);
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
                                arrayList.add(new fc7(ocaVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                        }
                        bm.g3(new ay9(ocaVar2, arrayList, (byte) 21));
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
        this.q1 = 0.35f;
        F();
        P0();
        this.y1 = bm.M(4.0f);
        this.z1 = bm.M(-20.0f);
        this.Q1 = z;
        this.P1 = ot3.q(this.a).k();
        this.R1 = ocaVar;
        this.W1 = cqcVar;
        u55 d = this.V0.d(new nca(this));
        this.d2 = d;
        if (Build.VERSION.SDK_INT >= 31 && hqa.f()) {
            wt3 wt3Var = new wt3(false);
            this.c2 = wt3Var;
            this.V0.a(wt3Var);
            y55 y55Var = new y55(d);
            y55Var.f = d;
            y55Var.d = wt3Var;
            y55Var.e = -2;
            sm0Var = new sm0(y55Var, y55Var, y55Var);
            sm0Var.k = true;
            if (nf6.e(262144)) {
                M = bm.M(8.0f);
            } else {
                M = bm.M(48.0f);
            }
            sm0Var.d = M;
            sm0Var.e = M;
            sm0Var.j = this.V0;
        } else {
            this.c2 = null;
            sm0Var = new sm0(d, d, d);
        }
        this.e2 = new jc0(this, (byte) 11);
        int i = p0c.U6;
        t22 t22Var = new t22(context, i, n83Var);
        this.b2 = t22Var;
        t22Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a2 = frameLayout;
        ou4 ou4Var = new ou4(context, n83Var);
        ou4Var.r.setOnFocusChangeListener(new pw3(this, (byte) 3));
        ou4Var.x = true;
        ou4Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        ou4Var.updateColors();
        ou4Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        ou4Var.r.addTextChangedListener(new fn6(this, (byte) 13));
        ou4Var.r.setHint(wi6.M0(2131745426, null));
        frameLayout.addView(t22Var, o6f.g());
        frameLayout.addView(ou4Var, o6f.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        ou4Var.setupBlurredBackground(sm0Var.c(ou4Var, v7e.o(n83Var), false));
        frameLayout.setPadding(bm.M(8.0f) + this.s0, 0, bm.M(8.0f) + this.s0, 0);
        this.b.addView(frameLayout, o6f.e(-1, -2, 55));
        q0(i);
        bi9 bi9Var = this.j1;
        int i2 = this.s0;
        bi9Var.setPadding(i2, 0, i2, 0);
        this.j1.z1();
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73Var);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        if (!z) {
            int i3 = this.a;
            kk7 kk7Var = new kk7(i3, znc.h(i3).e());
            this.V1 = kk7Var;
            kk7Var.b();
            Y0();
            X0();
        } else {
            this.V1 = null;
            if (this.Q1 && !this.A2) {
                this.A2 = true;
                Utilities.e.b(new Runnable(this) {
                    public final oca b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                oca ocaVar2 = this.b;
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
                                        long e = znc.h(ocaVar2.a).e();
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
                                        String F = uf4.F(file);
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
                                        arrayList.add(new fc7(ocaVar2.a, tL_message, false, true));
                                        i4--;
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    zf4.g(e2, true);
                                }
                                bm.g3(new ay9(ocaVar2, arrayList, (byte) 21));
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
        this.j1.setOnScrollListener(new eq7(this, (byte) 19));
        this.j1.setOnItemClickListener(new is(this, cqcVar, n83Var, (byte) 4));
        this.V0.b(this.j1);
        this.V0.i(this.b);
        this.V0.a = new nca(this);
    }

    public static boolean Z0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !nu9.t(" ", str, lowerCase)) {
                String M3 = bm.M3(lowerCase);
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
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, false, new kca(this, (byte) 0), this.H0);
        this.f2 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final void N(String str) {
        fc7 fc7Var = this.X1;
        if (fc7Var != null && TextUtils.equals(fc7Var.W0(), str)) {
            this.W1.a(this.X1);
            oca ocaVar = this.R1;
            if (ocaVar != null) {
                ocaVar.dismiss();
            }
            dismiss();
        }
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        a1();
        super.N0(canvas, view);
    }

    public final int U0(boolean z, ArrayList arrayList, String str, ArrayList arrayList2, boolean z2, boolean z3, int i) {
        String lowerCase;
        int i2;
        int i3 = 0;
        if (arrayList2 != null && (!arrayList2.isEmpty() || z2)) {
            ArrayList arrayList3 = new ArrayList();
            String str2 = this.h2;
            if (str2 == null) {
                lowerCase = null;
            } else {
                lowerCase = str2.toLowerCase();
            }
            String M3 = bm.M3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                fc7 fc7Var = (fc7) obj;
                if (!z) {
                    fc7Var.W5(this.h2, true);
                    arrayList3.add(fc7Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.T1) {
                    String C1 = fc7Var.C1(true);
                    String A1 = fc7Var.A1(true);
                    if (Z0(lowerCase, M3, C1) || Z0(lowerCase, M3, A1)) {
                        fc7Var.W5(this.h2, true);
                        arrayList3.add(fc7Var);
                    }
                } else {
                    fc7Var.W5(null, true);
                    arrayList3.add(fc7Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(ykc.E(null));
                    i2 = bm.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.f2.V();
                arrayList.add(ykc.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    w22 w22Var = new w22(this, (byte) 9);
                    int i5 = eqa.b;
                    ykc M = ykc.M(eqa.class);
                    M.H = (fc7) obj2;
                    M.I = w22Var;
                    arrayList.add(M);
                    i2 += bm.M(56.0f);
                }
                if (z2) {
                    arrayList.add(ykc.p(4));
                    arrayList.add(ykc.p(4));
                    arrayList.add(ykc.p(4));
                    i2 += bm.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    ykc c = ykc.c(i, 2131230874, wi6.M0(2131744923, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += bm.M(50.0f);
                }
                this.f2.U();
                return i2;
            }
        }
        return 0;
    }

    public final void V0() {
        if (this.w2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.w2, true);
        }
        this.w2 = -1;
        this.p2 = "";
        this.q2 = false;
        this.U1.clear();
        this.r2 = false;
        this.s2 = false;
    }

    public final void W0() {
        if (this.n2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.n2, true);
        }
        this.n2 = -1;
        this.i2 = 0;
        this.T1.clear();
        this.k2 = false;
        this.l2 = false;
    }

    public final void X0() {
        String str = pk7.u1(this.a).n4.X.f;
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.x2;
            String str3 = this.h2;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            if (!TextUtils.equals(str2, str3)) {
                V0();
            }
            if (!this.r2 && !TextUtils.isEmpty(this.h2) && this.h2.length() >= 3) {
                if (this.U1.isEmpty() || this.q2) {
                    TLRPC.User user = this.t2;
                    if (user == null) {
                        TLObject e2 = pk7.u1(this.a).e2(str);
                        if (e2 instanceof TLRPC.User) {
                            user = (TLRPC.User) e2;
                        } else {
                            user = null;
                        }
                        this.t2 = user;
                    }
                    if (user == null) {
                        if (!this.u2 && !this.v2) {
                            this.u2 = true;
                            pk7.u1(this.a).c2().a(str, null, new gr9(this, (byte) 4));
                            return;
                        }
                        return;
                    }
                    this.r2 = true;
                    TLRPC.User f = znc.h(this.a).f();
                    TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
                    tLMethod_messages_getInlineBotResults.bot = pk7.u1(this.a).s1(this.t2);
                    tLMethod_messages_getInlineBotResults.peer = pk7.p1(f);
                    tLMethod_messages_getInlineBotResults.offset = (this.U1.isEmpty() || (r0 = this.p2) == null) ? "" : "";
                    String str5 = this.h2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.x2 = str4;
                    tLMethod_messages_getInlineBotResults.query = str4;
                    this.w2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_getInlineBotResults, new tc((byte) 0), new kca(this, (byte) 1));
                    this.f2.O(true);
                }
            }
        }
    }

    public final void Y0() {
        if (!this.Q1) {
            String str = this.m2;
            String str2 = this.h2;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            if (!TextUtils.equals(str, str2)) {
                W0();
            }
            if (!this.k2) {
                ArrayList arrayList = this.T1;
                if (!arrayList.isEmpty() && !this.j2) {
                    return;
                }
                this.k2 = true;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
                tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
                String str4 = this.h2;
                if (str4 != null) {
                    str3 = str4;
                }
                this.m2 = str3;
                tLMethod_messages_searchGlobal.q = str3;
                tLMethod_messages_searchGlobal.limit = 20;
                if (arrayList.size() > 0) {
                    fc7 fc7Var = (fc7) o40.h(1, arrayList);
                    tLMethod_messages_searchGlobal.offset_id = fc7Var.i1();
                    tLMethod_messages_searchGlobal.offset_rate = this.i2;
                    tLMethod_messages_searchGlobal.offset_peer = pk7.u1(this.a).l1(fc7.F1(fc7Var.k.peer_id));
                } else {
                    tLMethod_messages_searchGlobal.offset_rate = 0;
                    tLMethod_messages_searchGlobal.offset_id = 0;
                    tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                this.n2 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_searchGlobal, new mca(this, (byte) 0));
                this.f2.O(true);
            }
        }
    }

    public final void a1() {
        float f = bm.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            bi9 bi9Var = this.j1;
            if (i >= bi9Var.getChildCount()) {
                break;
            }
            View childAt = bi9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.a2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.m, f));
        if (f <= org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.m) {
            z = true;
        }
        this.O1.a(z, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.a4) {
            this.f2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (this.g2 != null && MediaController.y().H(this.g2)) {
            MediaController.y().l(true, true, false, false);
        }
        this.g2 = null;
    }

    @Override
    public final int getObserverTag() {
        return this.P1;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            u55 u55Var = this.d2;
            if (u55Var != null) {
                u55Var.a(p0c.u0(p0c.X5, this.H0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.a).b(this, xw7.a4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.a).n(this, xw7.a4);
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        int i2;
        if (i == 0) {
            t22 t22Var = this.b2;
            t22Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            t22Var.setVisibility(i2);
        }
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void h(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
