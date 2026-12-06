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
public final class v8a extends rz0 implements ut7, qs3, wa4 {
    public boolean A2;
    public final in0 O1;
    public final int P1;
    public boolean Q1;
    public final v8a R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final lh7 V1;
    public final mkc W1;
    public k97 X1;
    public boolean Y1;
    public boolean Z1;
    public final FrameLayout a2;
    public final a32 b2;
    public final at3 c2;
    public final n35 d2;
    public final ps0 e2;
    public hhc f2;
    public k97 g2;
    public String h2;
    public int i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public String m2;
    public int n2;
    public final t8a o2;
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
    public final t8a z2;

    public v8a(Context context, boolean z, v8a v8aVar, mkc mkcVar, b83 b83Var) {
        super(2, (nvb) b83Var, context, true);
        nm0 nm0Var;
        int M;
        n63 n63Var = n63.h;
        this.O1 = new in0(0, this, n63Var, 380L, false);
        this.S1 = new ArrayList();
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.n2 = -1;
        this.o2 = new Runnable(this) {
            public final v8a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        v8a v8aVar2 = this.b;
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
                                long e = uic.h(v8aVar2.a).e();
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
                                String E = df4.E(file);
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
                                arrayList.add(new k97(v8aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            if4.g(e2, true);
                        }
                        ul.e3(new b4a(v8aVar2, arrayList, (byte) 7));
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
        this.w2 = -1;
        this.y2 = -2000000000;
        this.z2 = new Runnable(this) {
            public final v8a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        v8a v8aVar2 = this.b;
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
                                long e = uic.h(v8aVar2.a).e();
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
                                String E = df4.E(file);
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
                                arrayList.add(new k97(v8aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            if4.g(e2, true);
                        }
                        ul.e3(new b4a(v8aVar2, arrayList, (byte) 7));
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
        this.q1 = 0.35f;
        F();
        O0();
        this.y1 = ul.M(4.0f);
        this.z1 = ul.M(-20.0f);
        this.Q1 = z;
        this.P1 = ss3.q(this.a).k();
        this.R1 = v8aVar;
        this.W1 = mkcVar;
        n35 d = this.V0.d(new u8a(this));
        this.d2 = d;
        if (Build.VERSION.SDK_INT >= 31 && fma.f()) {
            at3 at3Var = new at3(false);
            this.c2 = at3Var;
            this.V0.a(at3Var);
            q35 q35Var = new q35(d);
            q35Var.f = d;
            q35Var.d = at3Var;
            q35Var.e = -2;
            nm0Var = new nm0(q35Var, q35Var, q35Var);
            nm0Var.k = true;
            if (wc6.e(262144)) {
                M = ul.M(8.0f);
            } else {
                M = ul.M(48.0f);
            }
            nm0Var.d = M;
            nm0Var.e = M;
            nm0Var.j = this.V0;
        } else {
            this.c2 = null;
            nm0Var = new nm0(d, d, d);
        }
        this.e2 = new ps0(this, (byte) 10);
        int i = svb.a7;
        a32 a32Var = new a32(context, i, b83Var);
        this.b2 = a32Var;
        a32Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a2 = frameLayout;
        wt4 wt4Var = new wt4(context, b83Var);
        wt4Var.r.setOnFocusChangeListener(new vv3(this, (byte) 3));
        wt4Var.x = true;
        wt4Var.setPadding(ul.M(3.0f), ul.M(3.0f), ul.M(3.0f), ul.M(3.0f));
        wt4Var.updateColors();
        wt4Var.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        wt4Var.r.addTextChangedListener(new fm6(this, (byte) 11));
        wt4Var.r.setHint(fg6.M0(2131745509, null));
        frameLayout.addView(a32Var, n0f.g());
        frameLayout.addView(wt4Var, n0f.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        wt4Var.setupBlurredBackground(nm0Var.c(wt4Var, c2e.n(b83Var), false));
        frameLayout.setPadding(ul.M(8.0f) + this.s0, 0, ul.M(8.0f) + this.s0, 0);
        this.b.addView(frameLayout, n0f.e(-1, -2, 55));
        p0(i);
        ce9 ce9Var = this.j1;
        int i2 = this.s0;
        ce9Var.setPadding(i2, 0, i2, 0);
        this.j1.y1();
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63Var);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        if (!z) {
            int i3 = this.a;
            lh7 lh7Var = new lh7(i3, uic.h(i3).e());
            this.V1 = lh7Var;
            lh7Var.b();
            X0();
            W0();
        } else {
            this.V1 = null;
            if (this.Q1 && !this.A2) {
                this.A2 = true;
                Utilities.e.b(new Runnable(this) {
                    public final v8a b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                v8a v8aVar2 = this.b;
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
                                        long e = uic.h(v8aVar2.a).e();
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
                                        String E = df4.E(file);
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
                                        arrayList.add(new k97(v8aVar2.a, tL_message, false, true));
                                        i4--;
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    if4.g(e2, true);
                                }
                                ul.e3(new b4a(v8aVar2, arrayList, (byte) 7));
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
        this.j1.setOnScrollListener(new wr7(this, (byte) 18));
        this.j1.setOnItemClickListener(new as(this, mkcVar, b83Var, (byte) 4));
        this.V0.b(this.j1);
        this.V0.i(this.b);
        this.V0.a = new u8a(this);
    }

    public static boolean Y0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !to9.t(" ", str, lowerCase)) {
                String K3 = ul.K3(lowerCase);
                if (!K3.startsWith(str2) && !K3.contains(" ".concat(str2))) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, false, new s8a(this, (byte) 0), this.H0);
        this.f2 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131744204, null);
    }

    @Override
    public final void M0(Canvas canvas, View view) {
        Z0();
        super.M0(canvas, view);
    }

    @Override
    public final void O(String str) {
        k97 k97Var = this.X1;
        if (k97Var != null && TextUtils.equals(k97Var.T0(), str)) {
            this.W1.a(this.X1);
            v8a v8aVar = this.R1;
            if (v8aVar != null) {
                v8aVar.dismiss();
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
            String str2 = this.h2;
            if (str2 == null) {
                lowerCase = null;
            } else {
                lowerCase = str2.toLowerCase();
            }
            String K3 = ul.K3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                k97 k97Var = (k97) obj;
                if (!z) {
                    k97Var.L5(this.h2, true);
                    arrayList3.add(k97Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.T1) {
                    String z1 = k97Var.z1(true);
                    String x1 = k97Var.x1(true);
                    if (Y0(lowerCase, K3, z1) || Y0(lowerCase, K3, x1)) {
                        k97Var.L5(this.h2, true);
                        arrayList3.add(k97Var);
                    }
                } else {
                    k97Var.L5(null, true);
                    arrayList3.add(k97Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(yfc.D(null));
                    i2 = ul.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.f2.V();
                arrayList.add(yfc.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    d32 d32Var = new d32(this, (byte) 8);
                    int i5 = bma.b;
                    yfc L = yfc.L(bma.class);
                    L.H = (k97) obj2;
                    L.I = d32Var;
                    arrayList.add(L);
                    i2 += ul.M(56.0f);
                }
                if (z2) {
                    arrayList.add(yfc.p(4));
                    arrayList.add(yfc.p(4));
                    arrayList.add(yfc.p(4));
                    i2 += ul.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    yfc c = yfc.c(i, 2131230874, fg6.M0(2131745012, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += ul.M(50.0f);
                }
                this.f2.U();
                return i2;
            }
        }
        return 0;
    }

    public final void U0() {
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

    public final void V0() {
        if (this.n2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.n2, true);
        }
        this.n2 = -1;
        this.i2 = 0;
        this.T1.clear();
        this.k2 = false;
        this.l2 = false;
    }

    public final void W0() {
        String str = qh7.s1(this.a).n4.S.f;
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.x2;
            String str3 = this.h2;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            if (!TextUtils.equals(str2, str3)) {
                U0();
            }
            if (!this.r2 && !TextUtils.isEmpty(this.h2) && this.h2.length() >= 3) {
                if (this.U1.isEmpty() || this.q2) {
                    TLRPC.User user = this.t2;
                    if (user == null) {
                        TLObject c2 = qh7.s1(this.a).c2(str);
                        if (c2 instanceof TLRPC.User) {
                            user = (TLRPC.User) c2;
                        } else {
                            user = null;
                        }
                        this.t2 = user;
                    }
                    if (user == null) {
                        if (!this.u2 && !this.v2) {
                            this.u2 = true;
                            qh7.s1(this.a).a2().a(str, null, new ax9(this, (byte) 2));
                            return;
                        }
                        return;
                    }
                    this.r2 = true;
                    TLRPC.User f = uic.h(this.a).f();
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = qh7.s1(this.a).q1(this.t2);
                    tL_messages_getInlineBotResults.peer = qh7.n1(f);
                    tL_messages_getInlineBotResults.offset = (this.U1.isEmpty() || (r0 = this.p2) == null) ? "" : "";
                    String str5 = this.h2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.x2 = str4;
                    tL_messages_getInlineBotResults.query = str4;
                    this.w2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_getInlineBotResults, new sc((byte) 0), new s8a(this, (byte) 1));
                    this.f2.O(true);
                }
            }
        }
    }

    public final void X0() {
        if (!this.Q1) {
            String str = this.m2;
            String str2 = this.h2;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            if (!TextUtils.equals(str, str2)) {
                V0();
            }
            if (!this.k2) {
                ArrayList arrayList = this.T1;
                if (!arrayList.isEmpty() && !this.j2) {
                    return;
                }
                this.k2 = true;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
                tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
                String str4 = this.h2;
                if (str4 != null) {
                    str3 = str4;
                }
                this.m2 = str3;
                tL_messages_searchGlobal.q = str3;
                tL_messages_searchGlobal.limit = 20;
                if (arrayList.size() > 0) {
                    k97 k97Var = (k97) f10.g(1, arrayList);
                    tL_messages_searchGlobal.offset_id = k97Var.f1();
                    tL_messages_searchGlobal.offset_rate = this.i2;
                    tL_messages_searchGlobal.offset_peer = qh7.s1(this.a).j1(k97.C1(k97Var.k.peer_id));
                } else {
                    tL_messages_searchGlobal.offset_rate = 0;
                    tL_messages_searchGlobal.offset_id = 0;
                    tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                this.n2 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_searchGlobal, new yt9(this, (byte) 2));
                this.f2.O(true);
            }
        }
    }

    public final void Z0() {
        float f = ul.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            ce9 ce9Var = this.j1;
            if (i >= ce9Var.getChildCount()) {
                break;
            }
            View childAt = ce9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.a2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ul.m, f));
        if (f <= org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ul.m) {
            z = true;
        }
        this.O1.a(z, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.X3) {
            this.f2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (this.g2 != null && MediaController.z().H(this.g2)) {
            MediaController.z().m(true, true, false, false);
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
            n35 n35Var = this.d2;
            if (n35Var != null) {
                n35Var.a(svb.w0(svb.d6, this.H0));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.a).b(this, yt7.X3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.a).n(this, yt7.X3);
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        int i2;
        if (i == 0) {
            a32 a32Var = this.b2;
            a32Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            a32Var.setVisibility(i2);
        }
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void h(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
