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
public final class q9a extends wz0 implements zu7, us3, ab4 {
    public boolean A2;
    public final nn0 O1;
    public final int P1;
    public boolean Q1;
    public final q9a R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final si7 V1;
    public final glc W1;
    public pa7 X1;
    public boolean Y1;
    public boolean Z1;
    public final FrameLayout a2;
    public final e32 b2;
    public final et3 c2;
    public final s45 d2;
    public final us0 e2;
    public bic f2;
    public pa7 g2;
    public String h2;
    public int i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public String m2;
    public int n2;
    public final o9a o2;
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
    public final o9a z2;

    public q9a(Context context, boolean z, q9a q9aVar, glc glcVar, g83 g83Var) {
        super(2, (iwb) g83Var, context, true);
        sm0 sm0Var;
        int M;
        t63 t63Var = t63.h;
        this.O1 = new nn0(0, this, t63Var, 380L, false);
        this.S1 = new ArrayList();
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.n2 = -1;
        this.o2 = new Runnable(this) {
            public final q9a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        q9a q9aVar2 = this.b;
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
                                long e = njc.h(q9aVar2.a).e();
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
                                String E = hf4.E(file);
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
                                arrayList.add(new pa7(q9aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                        }
                        bm.f3(new wx9(q9aVar2, arrayList, (byte) 15));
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
            public final q9a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        q9a q9aVar2 = this.b;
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
                                long e = njc.h(q9aVar2.a).e();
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
                                String E = hf4.E(file);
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
                                arrayList.add(new pa7(q9aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                        }
                        bm.f3(new wx9(q9aVar2, arrayList, (byte) 15));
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
        this.P1 = ws3.q(this.a).k();
        this.R1 = q9aVar;
        this.W1 = glcVar;
        s45 d = this.V0.d(new p9a(this));
        this.d2 = d;
        if (Build.VERSION.SDK_INT >= 31 && bna.f()) {
            et3 et3Var = new et3(false);
            this.c2 = et3Var;
            this.V0.a(et3Var);
            v45 v45Var = new v45(d);
            v45Var.f = d;
            v45Var.d = et3Var;
            v45Var.e = -2;
            sm0Var = new sm0(v45Var, v45Var, v45Var);
            sm0Var.k = true;
            if (be6.e(262144)) {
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
        this.e2 = new us0(this, (byte) 10);
        int i = nwb.a7;
        e32 e32Var = new e32(context, i, g83Var);
        this.b2 = e32Var;
        e32Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a2 = frameLayout;
        bu4 bu4Var = new bu4(context, g83Var);
        bu4Var.r.setOnFocusChangeListener(new zv3(this, (byte) 3));
        bu4Var.x = true;
        bu4Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        bu4Var.updateColors();
        bu4Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        bu4Var.r.addTextChangedListener(new sl6(this, (byte) 13));
        bu4Var.r.setHint(kh6.M0(2131745500, null));
        frameLayout.addView(e32Var, k1f.g());
        frameLayout.addView(bu4Var, k1f.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        bu4Var.setupBlurredBackground(sm0Var.c(bu4Var, v2e.n(g83Var), false));
        frameLayout.setPadding(bm.M(8.0f) + this.s0, 0, bm.M(8.0f) + this.s0, 0);
        this.b.addView(frameLayout, k1f.e(-1, -2, 55));
        p0(i);
        hf9 hf9Var = this.j1;
        int i2 = this.s0;
        hf9Var.setPadding(i2, 0, i2, 0);
        this.j1.y1();
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63Var);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        if (!z) {
            int i3 = this.a;
            si7 si7Var = new si7(i3, njc.h(i3).e());
            this.V1 = si7Var;
            si7Var.b();
            X0();
            W0();
        } else {
            this.V1 = null;
            if (this.Q1 && !this.A2) {
                this.A2 = true;
                Utilities.e.b(new Runnable(this) {
                    public final q9a b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                q9a q9aVar2 = this.b;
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
                                        long e = njc.h(q9aVar2.a).e();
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
                                        String E = hf4.E(file);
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
                                        arrayList.add(new pa7(q9aVar2.a, tL_message, false, true));
                                        i4--;
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    mf4.g(e2, true);
                                }
                                bm.f3(new wx9(q9aVar2, arrayList, (byte) 15));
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
        this.j1.setOnScrollListener(new no7(this, (byte) 19));
        this.j1.setOnItemClickListener(new hs(this, glcVar, g83Var, (byte) 4));
        this.V0.b(this.j1);
        this.V0.i(this.b);
        this.V0.a = new p9a(this);
    }

    public static boolean Y0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !op9.t(" ", str, lowerCase)) {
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
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, false, new n9a(this, (byte) 0), this.H0);
        this.f2 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131744195, null);
    }

    @Override
    public final void M0(Canvas canvas, View view) {
        Z0();
        super.M0(canvas, view);
    }

    @Override
    public final void O(String str) {
        pa7 pa7Var = this.X1;
        if (pa7Var != null && TextUtils.equals(pa7Var.T0(), str)) {
            this.W1.a(this.X1);
            q9a q9aVar = this.R1;
            if (q9aVar != null) {
                q9aVar.dismiss();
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
                pa7 pa7Var = (pa7) obj;
                if (!z) {
                    pa7Var.L5(this.h2, true);
                    arrayList3.add(pa7Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.T1) {
                    String z1 = pa7Var.z1(true);
                    String x1 = pa7Var.x1(true);
                    if (Y0(lowerCase, L3, z1) || Y0(lowerCase, L3, x1)) {
                        pa7Var.L5(this.h2, true);
                        arrayList3.add(pa7Var);
                    }
                } else {
                    pa7Var.L5(null, true);
                    arrayList3.add(pa7Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(sgc.D(null));
                    i2 = bm.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.f2.V();
                arrayList.add(sgc.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    h32 h32Var = new h32(this, (byte) 8);
                    int i5 = xma.b;
                    sgc L = sgc.L(xma.class);
                    L.H = (pa7) obj2;
                    L.I = h32Var;
                    arrayList.add(L);
                    i2 += bm.M(56.0f);
                }
                if (z2) {
                    arrayList.add(sgc.p(4));
                    arrayList.add(sgc.p(4));
                    arrayList.add(sgc.p(4));
                    i2 += bm.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    sgc c = sgc.c(i, 2131230874, kh6.M0(2131745003, null));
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
        String str = xi7.s1(this.a).n4.S.f;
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
                        TLObject c2 = xi7.s1(this.a).c2(str);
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
                            xi7.s1(this.a).a2().a(str, null, new xx9(this, (byte) 2));
                            return;
                        }
                        return;
                    }
                    this.r2 = true;
                    TLRPC.User f = njc.h(this.a).f();
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = xi7.s1(this.a).q1(this.t2);
                    tL_messages_getInlineBotResults.peer = xi7.n1(f);
                    tL_messages_getInlineBotResults.offset = (this.U1.isEmpty() || (r0 = this.p2) == null) ? "" : "";
                    String str5 = this.h2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.x2 = str4;
                    tL_messages_getInlineBotResults.query = str4;
                    this.w2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_getInlineBotResults, new tc((byte) 0), new n9a(this, (byte) 1));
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
                    pa7 pa7Var = (pa7) k10.g(1, arrayList);
                    tL_messages_searchGlobal.offset_id = pa7Var.f1();
                    tL_messages_searchGlobal.offset_rate = this.i2;
                    tL_messages_searchGlobal.offset_peer = xi7.s1(this.a).j1(pa7.C1(pa7Var.k.peer_id));
                } else {
                    tL_messages_searchGlobal.offset_rate = 0;
                    tL_messages_searchGlobal.offset_id = 0;
                    tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                this.n2 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_searchGlobal, new uu9(this, (byte) 2));
                this.f2.O(true);
            }
        }
    }

    public final void Z0() {
        float f = bm.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            hf9 hf9Var = this.j1;
            if (i >= hf9Var.getChildCount()) {
                break;
            }
            View childAt = hf9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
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
        if (i == dv7.X3) {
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
            s45 s45Var = this.d2;
            if (s45Var != null) {
                s45Var.a(nwb.w0(nwb.d6, this.H0));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.a).b(this, dv7.X3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.a).n(this, dv7.X3);
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        int i2;
        if (i == 0) {
            e32 e32Var = this.b2;
            e32Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            e32Var.setVisibility(i2);
        }
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public final void h(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
