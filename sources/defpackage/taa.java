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
public final class taa extends wz0 implements qv7, jt3, qb4 {
    public boolean A2;
    public final on0 O1;
    public final int P1;
    public boolean Q1;
    public final taa R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final jj7 V1;
    public final cnc W1;
    public db7 X1;
    public boolean Y1;
    public boolean Z1;
    public final FrameLayout a2;
    public final a32 b2;
    public final tt3 c2;
    public final l55 d2;
    public final jc0 e2;
    public vjc f2;
    public db7 g2;
    public String h2;
    public int i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public String m2;
    public int n2;
    public final raa o2;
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
    public final raa z2;

    public taa(Context context, boolean z, taa taaVar, cnc cncVar, s83 s83Var) {
        super(2, (cyb) s83Var, context, true);
        tm0 tm0Var;
        int M;
        f73 f73Var = f73.h;
        this.O1 = new on0(0, this, f73Var, 380L, false);
        this.S1 = new ArrayList();
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.n2 = -1;
        this.o2 = new Runnable(this) {
            public final taa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        taa taaVar2 = this.b;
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
                                long e = ilc.h(taaVar2.a).e();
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
                                String E = xf4.E(file);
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
                                arrayList.add(new db7(taaVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                        }
                        bm.f3(new wy9(taaVar2, arrayList, (byte) 16));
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
            public final taa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        taa taaVar2 = this.b;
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
                                long e = ilc.h(taaVar2.a).e();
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
                                String E = xf4.E(file);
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
                                arrayList.add(new db7(taaVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                        }
                        bm.f3(new wy9(taaVar2, arrayList, (byte) 16));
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
        G();
        O0();
        this.y1 = bm.M(4.0f);
        this.z1 = bm.M(-20.0f);
        this.Q1 = z;
        this.P1 = lt3.q(this.a).k();
        this.R1 = taaVar;
        this.W1 = cncVar;
        l55 d = this.V0.d(new saa(this));
        this.d2 = d;
        if (Build.VERSION.SDK_INT >= 31 && joa.f()) {
            tt3 tt3Var = new tt3(false);
            this.c2 = tt3Var;
            this.V0.a(tt3Var);
            p55 p55Var = new p55(d);
            p55Var.f = d;
            p55Var.d = tt3Var;
            p55Var.e = -2;
            tm0Var = new tm0(p55Var, p55Var, p55Var);
            tm0Var.k = true;
            if (bf6.e(262144)) {
                M = bm.M(8.0f);
            } else {
                M = bm.M(48.0f);
            }
            tm0Var.d = M;
            tm0Var.e = M;
            tm0Var.j = this.V0;
        } else {
            this.c2 = null;
            tm0Var = new tm0(d, d, d);
        }
        this.e2 = new jc0(this, (byte) 11);
        int i = gyb.U6;
        a32 a32Var = new a32(context, i, s83Var);
        this.b2 = a32Var;
        a32Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a2 = frameLayout;
        pu4 pu4Var = new pu4(context, s83Var);
        pu4Var.r.setOnFocusChangeListener(new ow3(this, (byte) 3));
        pu4Var.x = true;
        pu4Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        pu4Var.updateColors();
        pu4Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        pu4Var.r.addTextChangedListener(new sm6(this, (byte) 13));
        pu4Var.r.setHint(ki6.M0(2131745476, null));
        frameLayout.addView(a32Var, l3f.g());
        frameLayout.addView(pu4Var, l3f.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        pu4Var.setupBlurredBackground(tm0Var.c(pu4Var, u4e.n(s83Var), false));
        frameLayout.setPadding(bm.M(8.0f) + this.s0, 0, bm.M(8.0f) + this.s0, 0);
        this.b.addView(frameLayout, l3f.e(-1, -2, 55));
        p0(i);
        gg9 gg9Var = this.j1;
        int i2 = this.s0;
        gg9Var.setPadding(i2, 0, i2, 0);
        this.j1.y1();
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73Var);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        if (!z) {
            int i3 = this.a;
            jj7 jj7Var = new jj7(i3, ilc.h(i3).e());
            this.V1 = jj7Var;
            jj7Var.b();
            X0();
            W0();
        } else {
            this.V1 = null;
            if (this.Q1 && !this.A2) {
                this.A2 = true;
                Utilities.e.b(new Runnable(this) {
                    public final taa b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                taa taaVar2 = this.b;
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
                                        long e = ilc.h(taaVar2.a).e();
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
                                        String E = xf4.E(file);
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
                                        arrayList.add(new db7(taaVar2.a, tL_message, false, true));
                                        i4--;
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    cg4.g(e2, true);
                                }
                                bm.f3(new wy9(taaVar2, arrayList, (byte) 16));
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
        this.j1.setOnScrollListener(new cp7(this, (byte) 19));
        this.j1.setOnItemClickListener(new is(this, cncVar, s83Var, (byte) 4));
        this.V0.b(this.j1);
        this.V0.i(this.b);
        this.V0.a = new saa(this);
    }

    public static boolean Y0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !ss9.s(" ", str, lowerCase)) {
                String L3 = bm.L3(lowerCase);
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
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.a, 0, false, new qaa(this, (byte) 0), this.H0);
        this.f2 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        return ki6.M0(2131744165, null);
    }

    @Override
    public final void M0(Canvas canvas, View view) {
        Z0();
        super.M0(canvas, view);
    }

    @Override
    public final void O(String str) {
        db7 db7Var = this.X1;
        if (db7Var != null && TextUtils.equals(db7Var.T0(), str)) {
            this.W1.a(this.X1);
            taa taaVar = this.R1;
            if (taaVar != null) {
                taaVar.dismiss();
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
            String L3 = bm.L3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                db7 db7Var = (db7) obj;
                if (!z) {
                    db7Var.O5(this.h2, true);
                    arrayList3.add(db7Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.T1) {
                    String z1 = db7Var.z1(true);
                    String x1 = db7Var.x1(true);
                    if (Y0(lowerCase, L3, z1) || Y0(lowerCase, L3, x1)) {
                        db7Var.O5(this.h2, true);
                        arrayList3.add(db7Var);
                    }
                } else {
                    db7Var.O5(null, true);
                    arrayList3.add(db7Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(kic.E(null));
                    i2 = bm.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.f2.V();
                arrayList.add(kic.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    d32 d32Var = new d32(this, (byte) 9);
                    int i5 = goa.b;
                    kic M = kic.M(goa.class);
                    M.H = (db7) obj2;
                    M.I = d32Var;
                    arrayList.add(M);
                    i2 += bm.M(56.0f);
                }
                if (z2) {
                    arrayList.add(kic.p(4));
                    arrayList.add(kic.p(4));
                    arrayList.add(kic.p(4));
                    i2 += bm.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    kic c = kic.c(i, 2131230874, ki6.M0(2131744973, null));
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
        String str = oj7.s1(this.a).n4.S.f;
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
                        TLObject c2 = oj7.s1(this.a).c2(str);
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
                            oj7.s1(this.a).a2().a(str, null, new kp9(this, (byte) 4));
                            return;
                        }
                        return;
                    }
                    this.r2 = true;
                    TLRPC.User f = ilc.h(this.a).f();
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = oj7.s1(this.a).q1(this.t2);
                    tL_messages_getInlineBotResults.peer = oj7.n1(f);
                    tL_messages_getInlineBotResults.offset = (this.U1.isEmpty() || (r0 = this.p2) == null) ? "" : "";
                    String str5 = this.h2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.x2 = str4;
                    tL_messages_getInlineBotResults.query = str4;
                    this.w2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_getInlineBotResults, new tc((byte) 0), new qaa(this, (byte) 1));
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
                    db7 db7Var = (db7) o40.h(1, arrayList);
                    tL_messages_searchGlobal.offset_id = db7Var.f1();
                    tL_messages_searchGlobal.offset_rate = this.i2;
                    tL_messages_searchGlobal.offset_peer = oj7.s1(this.a).j1(db7.C1(db7Var.k.peer_id));
                } else {
                    tL_messages_searchGlobal.offset_rate = 0;
                    tL_messages_searchGlobal.offset_id = 0;
                    tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                this.n2 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_searchGlobal, new xv9(this, (byte) 2));
                this.f2.O(true);
            }
        }
    }

    public final void Z0() {
        float f = bm.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            gg9 gg9Var = this.j1;
            if (i >= gg9Var.getChildCount()) {
                break;
            }
            View childAt = gg9Var.getChildAt(i);
            if (RecyclerView.T(childAt) >= 1 && childAt.getY() < f) {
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
        if (i == uv7.X3) {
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
            l55 l55Var = this.d2;
            if (l55Var != null) {
                l55Var.a(gyb.u0(gyb.X5, this.H0));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.a).b(this, uv7.X3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.a).n(this, uv7.X3);
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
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
    public final void E(float f, int i) {
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
