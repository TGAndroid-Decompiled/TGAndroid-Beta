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
public final class c4a extends oy0 implements ap7, tq3, b94 {
    public int A2;
    public String B2;
    public int C2;
    public final a4a D2;
    public boolean E2;
    public final fm0 S1;
    public final int T1;
    public boolean U1;
    public final c4a V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final xd7 Z1;
    public final gfc a2;
    public y57 b2;
    public boolean c2;
    public boolean d2;
    public final FrameLayout e2;
    public final r12 f2;
    public final dr3 g2;
    public final l05 h2;
    public final mr0 i2;
    public ccc j2;
    public y57 k2;
    public String l2;
    public int m2;
    public boolean n2;
    public boolean o2;
    public boolean p2;
    public String q2;
    public int r2;
    public final a4a s2;
    public String t2;
    public boolean u2;
    public boolean v2;
    public boolean w2;
    public TLRPC.User x2;
    public boolean y2;
    public boolean z2;

    public c4a(Context context, boolean z, c4a c4aVar, gfc gfcVar, g63 g63Var) {
        super(2, (kqb) g63Var, context, true);
        ll0 ll0Var;
        int M;
        t43 t43Var = t43.h;
        this.S1 = new fm0(0, this, t43Var, 380L, false);
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.r2 = -1;
        this.s2 = new Runnable(this) {
            public final c4a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        c4a c4aVar2 = this.b;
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
                                long e = pdc.h(c4aVar2.a).e();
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
                                String E = tc4.E(file);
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
                                arrayList.add(new y57(c4aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                        }
                        gl.d3(new ep9(c4aVar2, arrayList, (byte) 25));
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
            public final c4a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        c4a c4aVar2 = this.b;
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
                                long e = pdc.h(c4aVar2.a).e();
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
                                String E = tc4.E(file);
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
                                arrayList.add(new y57(c4aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                        }
                        gl.d3(new ep9(c4aVar2, arrayList, (byte) 25));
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
        this.C1 = gl.M(4.0f);
        this.D1 = gl.M(-20.0f);
        this.U1 = z;
        this.T1 = vq3.q(this.a).k();
        this.V1 = c4aVar;
        this.a2 = gfcVar;
        l05 d = this.X0.d(new b4a(this));
        this.h2 = d;
        if (Build.VERSION.SDK_INT >= 31 && kha.f()) {
            dr3 dr3Var = new dr3(false);
            this.g2 = dr3Var;
            this.X0.a(dr3Var);
            o05 o05Var = new o05(d);
            o05Var.f = d;
            o05Var.d = dr3Var;
            o05Var.e = -2;
            ll0Var = new ll0(o05Var, o05Var, o05Var);
            ll0Var.k = true;
            if (l96.e(262144)) {
                M = gl.M(8.0f);
            } else {
                M = gl.M(48.0f);
            }
            ll0Var.d = M;
            ll0Var.e = M;
            ll0Var.j = this.X0;
        } else {
            this.g2 = null;
            ll0Var = new ll0(d, d, d);
        }
        this.i2 = new mr0(this, (byte) 10);
        int i = pqb.a7;
        r12 r12Var = new r12(i, g63Var, context);
        this.f2 = r12Var;
        r12Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e2 = frameLayout;
        or4 or4Var = new or4(context, g63Var);
        or4Var.r.setOnFocusChangeListener(new xt3(this, (byte) 3));
        or4Var.x = true;
        or4Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        or4Var.updateColors();
        or4Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        or4Var.r.addTextChangedListener(new si6(this, (byte) 11));
        or4Var.r.setHint(sc6.M0(2131745556, null));
        frameLayout.addView(r12Var, que.g());
        frameLayout.addView(or4Var, que.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        or4Var.setupBlurredBackground(ll0Var.c(or4Var, awd.n(g63Var), false));
        frameLayout.setPadding(gl.M(8.0f) + this.u0, 0, gl.M(8.0f) + this.u0, 0);
        this.b.addView(frameLayout, que.e(-1, -2, 55));
        t0(i);
        l99 l99Var = this.n1;
        int i2 = this.u0;
        l99Var.setPadding(i2, 0, i2, 0);
        this.n1.u1();
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43Var);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        if (!z) {
            int i3 = this.a;
            xd7 xd7Var = new xd7(i3, pdc.h(i3).e());
            this.Z1 = xd7Var;
            xd7Var.b();
            d1();
            c1();
        } else {
            this.Z1 = null;
            if (this.U1 && !this.E2) {
                this.E2 = true;
                Utilities.e.c(new Runnable(this) {
                    public final c4a b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                c4a c4aVar2 = this.b;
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
                                        long e = pdc.h(c4aVar2.a).e();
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
                                        String E = tc4.E(file);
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
                                        arrayList.add(new y57(c4aVar2.a, tL_message, false, true));
                                        i4--;
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    yc4.g(e2, true);
                                }
                                gl.d3(new ep9(c4aVar2, arrayList, (byte) 25));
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
        this.n1.setOnScrollListener(new cb8(this, (byte) 16));
        this.n1.setOnItemClickListener(new ir(this, gfcVar, g63Var, (byte) 4));
        this.X0.b(this.n1);
        this.X0.i(this.b);
        sz4 sz4Var = this.X0;
        sz4Var.a = new b4a(this);
        sz4Var.d = new d05(gl.M(48.0f));
    }

    public static boolean e1(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !ck9.t(" ", str, lowerCase)) {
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
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, false, new z3a(this, (byte) 0), this.J0);
        this.j2 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131744254, null);
    }

    @Override
    public final void M(String str) {
        y57 y57Var = this.b2;
        if (y57Var != null && TextUtils.equals(y57Var.S0(), str)) {
            this.a2.a(this.b2);
            c4a c4aVar = this.V1;
            if (c4aVar != null) {
                c4aVar.dismiss();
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
            String J3 = gl.J3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                y57 y57Var = (y57) obj;
                if (!z) {
                    y57Var.J5(this.l2, true);
                    arrayList3.add(y57Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.X1) {
                    String y1 = y57Var.y1(true);
                    String w1 = y57Var.w1(true);
                    if (e1(lowerCase, J3, y1) || e1(lowerCase, J3, w1)) {
                        y57Var.J5(this.l2, true);
                        arrayList3.add(y57Var);
                    }
                } else {
                    y57Var.J5(null, true);
                    arrayList3.add(y57Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(tac.C(null));
                    i2 = gl.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.j2.V();
                arrayList.add(tac.u(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    u12 u12Var = new u12(this, (byte) 8);
                    int i5 = hha.b;
                    tac K = tac.K(hha.class);
                    K.H = (y57) obj2;
                    K.I = u12Var;
                    arrayList.add(K);
                    i2 += gl.M(56.0f);
                }
                if (z2) {
                    arrayList.add(tac.p(4));
                    arrayList.add(tac.p(4));
                    arrayList.add(tac.p(4));
                    i2 += gl.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    tac c = tac.c(i, 2131230874, sc6.M0(2131745059, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += gl.M(50.0f);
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
        String str = ce7.s1(this.a).l4.Q.f;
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
                        TLObject c2 = ce7.s1(this.a).c2(str);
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
                            ce7.s1(this.a).a2().a(str, null, new ak9(this, (byte) 3));
                            return;
                        }
                        return;
                    }
                    this.v2 = true;
                    TLRPC.User f = pdc.h(this.a).f();
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = ce7.s1(this.a).q1(this.x2);
                    tL_messages_getInlineBotResults.peer = ce7.n1(f);
                    tL_messages_getInlineBotResults.offset = (this.Y1.isEmpty() || (r0 = this.t2) == null) ? "" : "";
                    String str5 = this.l2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.B2 = str4;
                    tL_messages_getInlineBotResults.query = str4;
                    this.A2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_getInlineBotResults, new hc((byte) 0), new z3a(this, (byte) 1));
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
                    y57 y57Var = (y57) b00.g(1, arrayList);
                    tL_messages_searchGlobal.offset_id = y57Var.e1();
                    tL_messages_searchGlobal.offset_rate = this.m2;
                    tL_messages_searchGlobal.offset_peer = ce7.s1(this.a).j1(y57.B1(y57Var.k.peer_id));
                } else {
                    tL_messages_searchGlobal.offset_rate = 0;
                    tL_messages_searchGlobal.offset_id = 0;
                    tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                this.r2 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_searchGlobal, new is9(this, (byte) 1));
                this.j2.O(true);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.W3) {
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
        float f = gl.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            l99 l99Var = this.n1;
            if (i >= l99Var.getChildCount()) {
                break;
            }
            View childAt = l99Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.e2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.m, f));
        if (f <= org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.m) {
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
        ep7.f(this.a).b(this, ep7.W3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.a).n(this, ep7.W3);
    }

    @Override
    public final void p0() {
        try {
            super.p0();
            l05 l05Var = this.h2;
            if (l05Var != null) {
                l05Var.a(pqb.v0(pqb.d6, this.J0));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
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
    public final void B(boolean z) {
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void l(long j, long j2) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
