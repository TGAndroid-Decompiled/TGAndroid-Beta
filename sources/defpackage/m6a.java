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
public final class m6a extends zy0 implements kr7, qr3, y94 {
    public boolean A2;
    public final qm0 O1;
    public final int P1;
    public boolean Q1;
    public final m6a R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ag7 V1;
    public final vhc W1;
    public z77 X1;
    public boolean Y1;
    public boolean Z1;
    public final FrameLayout a2;
    public final i22 b2;
    public final as3 c2;
    public final d25 d2;
    public final xr0 e2;
    public qec f2;
    public z77 g2;
    public String h2;
    public int i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public String m2;
    public int n2;
    public final k6a o2;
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
    public final k6a z2;

    public m6a(Context context, boolean z, m6a m6aVar, vhc vhcVar, d73 d73Var) {
        super(2, (atb) d73Var, context, true);
        wl0 wl0Var;
        int M;
        q53 q53Var = q53.h;
        this.O1 = new qm0(0, this, q53Var, 380L, false);
        this.S1 = new ArrayList();
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.n2 = -1;
        this.o2 = new Runnable(this) {
            public final m6a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        m6a m6aVar2 = this.b;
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
                                long e = dgc.h(m6aVar2.a).e();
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
                                String E = ud4.E(file);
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
                                arrayList.add(new z77(m6aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                        }
                        gl.d3(new ko9(m6aVar2, arrayList, (byte) 27));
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
            public final m6a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        m6a m6aVar2 = this.b;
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
                                long e = dgc.h(m6aVar2.a).e();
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
                                String E = ud4.E(file);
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
                                arrayList.add(new z77(m6aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                        }
                        gl.d3(new ko9(m6aVar2, arrayList, (byte) 27));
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
        this.y1 = gl.M(4.0f);
        this.z1 = gl.M(-20.0f);
        this.Q1 = z;
        this.P1 = sr3.q(this.a).k();
        this.R1 = m6aVar;
        this.W1 = vhcVar;
        d25 d = this.V0.d(new l6a(this));
        this.d2 = d;
        if (Build.VERSION.SDK_INT >= 31 && wja.f()) {
            as3 as3Var = new as3(false);
            this.c2 = as3Var;
            this.V0.a(as3Var);
            g25 g25Var = new g25(d);
            g25Var.f = d;
            g25Var.d = as3Var;
            g25Var.e = -2;
            wl0Var = new wl0(g25Var, g25Var, g25Var);
            wl0Var.k = true;
            if (mb6.e(262144)) {
                M = gl.M(8.0f);
            } else {
                M = gl.M(48.0f);
            }
            wl0Var.d = M;
            wl0Var.e = M;
            wl0Var.j = this.V0;
        } else {
            this.c2 = null;
            wl0Var = new wl0(d, d, d);
        }
        this.e2 = new xr0(this, (byte) 10);
        int i = etb.a7;
        i22 i22Var = new i22(context, i, d73Var);
        this.b2 = i22Var;
        i22Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a2 = frameLayout;
        ps4 ps4Var = new ps4(context, d73Var);
        ps4Var.r.setOnFocusChangeListener(new vu3(this, (byte) 3));
        ps4Var.x = true;
        ps4Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        ps4Var.updateColors();
        ps4Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        ps4Var.r.addTextChangedListener(new uk6(this, (byte) 11));
        ps4Var.r.setHint(ue6.M0(2131745554, null));
        frameLayout.addView(i22Var, vxe.g());
        frameLayout.addView(ps4Var, vxe.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        ps4Var.setupBlurredBackground(wl0Var.c(ps4Var, izd.n(d73Var), false));
        frameLayout.setPadding(gl.M(8.0f) + this.s0, 0, gl.M(8.0f) + this.s0, 0);
        this.b.addView(frameLayout, vxe.e(-1, -2, 55));
        p0(i);
        ub9 ub9Var = this.j1;
        int i2 = this.s0;
        ub9Var.setPadding(i2, 0, i2, 0);
        this.j1.x1();
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53Var);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        if (!z) {
            int i3 = this.a;
            ag7 ag7Var = new ag7(i3, dgc.h(i3).e());
            this.V1 = ag7Var;
            ag7Var.b();
            X0();
            W0();
        } else {
            this.V1 = null;
            if (this.Q1 && !this.A2) {
                this.A2 = true;
                Utilities.e.c(new Runnable(this) {
                    public final m6a b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                m6a m6aVar2 = this.b;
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
                                        long e = dgc.h(m6aVar2.a).e();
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
                                        String E = ud4.E(file);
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
                                        arrayList.add(new z77(m6aVar2.a, tL_message, false, true));
                                        i4--;
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    zd4.g(e2, true);
                                }
                                gl.d3(new ko9(m6aVar2, arrayList, (byte) 27));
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
        this.j1.setOnScrollListener(new wt7(this, (byte) 17));
        this.j1.setOnItemClickListener(new hr(this, vhcVar, d73Var, (byte) 4));
        this.V0.b(this.j1);
        this.V0.i(this.b);
        this.V0.a = new l6a(this);
    }

    public static boolean Y0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !nm9.s(" ", str, lowerCase)) {
                String J3 = gl.J3(lowerCase);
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
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, false, new j6a(this, (byte) 0), this.H0);
        this.f2 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131744252, null);
    }

    @Override
    public final void M0(Canvas canvas, View view) {
        Z0();
        super.M0(canvas, view);
    }

    @Override
    public final void O(String str) {
        z77 z77Var = this.X1;
        if (z77Var != null && TextUtils.equals(z77Var.S0(), str)) {
            this.W1.a(this.X1);
            m6a m6aVar = this.R1;
            if (m6aVar != null) {
                m6aVar.dismiss();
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
            String J3 = gl.J3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                z77 z77Var = (z77) obj;
                if (!z) {
                    z77Var.J5(this.h2, true);
                    arrayList3.add(z77Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.T1) {
                    String y1 = z77Var.y1(true);
                    String w1 = z77Var.w1(true);
                    if (Y0(lowerCase, J3, y1) || Y0(lowerCase, J3, w1)) {
                        z77Var.J5(this.h2, true);
                        arrayList3.add(z77Var);
                    }
                } else {
                    z77Var.J5(null, true);
                    arrayList3.add(z77Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(hdc.D(null));
                    i2 = gl.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.f2.V();
                arrayList.add(hdc.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    l22 l22Var = new l22(this, (byte) 8);
                    int i5 = tja.b;
                    hdc L = hdc.L(tja.class);
                    L.H = (z77) obj2;
                    L.I = l22Var;
                    arrayList.add(L);
                    i2 += gl.M(56.0f);
                }
                if (z2) {
                    arrayList.add(hdc.p(4));
                    arrayList.add(hdc.p(4));
                    arrayList.add(hdc.p(4));
                    i2 += gl.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    hdc c = hdc.c(i, 2131230874, ue6.M0(2131745057, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += gl.M(50.0f);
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
        String str = fg7.s1(this.a).l4.Q.f;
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
                        TLObject c2 = fg7.s1(this.a).c2(str);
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
                            fg7.s1(this.a).a2().a(str, null, new lm9(this, (byte) 3));
                            return;
                        }
                        return;
                    }
                    this.r2 = true;
                    TLRPC.User f = dgc.h(this.a).f();
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = fg7.s1(this.a).q1(this.t2);
                    tL_messages_getInlineBotResults.peer = fg7.n1(f);
                    tL_messages_getInlineBotResults.offset = (this.U1.isEmpty() || (r0 = this.p2) == null) ? "" : "";
                    String str5 = this.h2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.x2 = str4;
                    tL_messages_getInlineBotResults.query = str4;
                    this.w2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_getInlineBotResults, new hc((byte) 0), new j6a(this, (byte) 1));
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
                    z77 z77Var = (z77) m00.g(1, arrayList);
                    tL_messages_searchGlobal.offset_id = z77Var.e1();
                    tL_messages_searchGlobal.offset_rate = this.i2;
                    tL_messages_searchGlobal.offset_peer = fg7.s1(this.a).j1(z77.B1(z77Var.k.peer_id));
                } else {
                    tL_messages_searchGlobal.offset_rate = 0;
                    tL_messages_searchGlobal.offset_id = 0;
                    tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                this.n2 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_searchGlobal, new su9(this, (byte) 1));
                this.f2.O(true);
            }
        }
    }

    public final void Z0() {
        float f = gl.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            ub9 ub9Var = this.j1;
            if (i >= ub9Var.getChildCount()) {
                break;
            }
            View childAt = ub9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.a2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.m, f));
        if (f <= org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.m) {
            z = true;
        }
        this.O1.a(z, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.V3) {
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
            d25 d25Var = this.d2;
            if (d25Var != null) {
                d25Var.a(etb.v0(etb.d6, this.H0));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.a).b(this, or7.V3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.a).n(this, or7.V3);
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        int i2;
        if (i == 0) {
            i22 i22Var = this.b2;
            i22Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            i22Var.setVisibility(i2);
        }
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public final void h(long j, long j2) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
