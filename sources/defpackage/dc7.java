package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.LongSparseArray;
import java.io.File;
import java.net.URLEncoder;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.LaunchActivity;
public class dc7 {
    public static CharSequence[] A3;
    public static SpannableStringBuilder B3;
    public static SpannableStringBuilder C3;
    public static Pattern v3;
    public static Pattern w3;
    public static Pattern x3;
    public static final String[] y3 = {" vs. ", " vs ", " versus ", " ft. ", " ft ", " featuring ", " feat. ", " feat ", " presents ", " pres. ", " pres ", " and ", " & ", " . "};
    public static Pattern z3;
    public CharSequence A;
    public bw6 A0;
    public boolean A1;
    public qoc A2;
    public SpannableString B;
    public boolean B0;
    public ArrayList B1;
    public boolean B2;
    public dc7 C;
    public boolean C0;
    public String C1;
    public ArrayList C2;
    public int D;
    public String D0;
    public TLRPC.MessageMedia D1;
    public boolean D2;
    public long E;
    public boolean E0;
    public TLRPC.TL_document E1;
    public boolean E2;
    public long F;
    public StringBuilder F0;
    public ArrayList F1;
    public boolean F2;
    public String G;
    public boolean G0;
    public String G1;
    public boolean G2;
    public boolean H;
    public long H0;
    public final tqb H1;
    public boolean H2;
    public boolean I;
    public boolean I0;
    public BitmapDrawable I1;
    public boolean I2;
    public boolean J;
    public long J0;
    public Bitmap J1;
    public boolean J2;
    public boolean K;
    public HashSet K0;
    public final int K1;
    public boolean K2;
    public boolean L;
    public boolean L0;
    public final lub L1;
    public boolean L2;
    public boolean M;
    public boolean M0;
    public boolean M1;
    public boolean M2;
    public boolean N;
    public boolean N0;
    public yb7 N1;
    public boolean N2;
    public boolean O;
    public boolean O0;
    public boolean O1;
    public TLRPC.TL_textWithEntities O2;
    public boolean P;
    public boolean P0;
    public int P1;
    public boolean P2;
    public boolean Q;
    public boolean Q0;
    public int Q1;
    public boolean Q2;
    public boolean R;
    public byte[] R0;
    public int R1;
    public boolean R2;
    public byte S;
    public String S0;
    public boolean S1;
    public boolean S2;
    public long T;
    public String T0;
    public int T1;
    public boolean T2;
    public vb2 U;
    public boolean U0;
    public float U1;
    public boolean U2;
    public final int V;
    public TLRPC.Photo V0;
    public boolean V1;
    public boolean V2;
    public final String W;
    public String W0;
    public int W1;
    public boolean W2;
    public final int X;
    public String X0;
    public float X1;
    public Boolean X2;
    public final String Y;
    public String Y0;
    public boolean Y1;
    public boolean Y2;
    public boolean Z;
    public TLRPC.PeerColor Z0;
    public boolean Z1;
    public byte Z2;
    public byte a;
    public boolean a0;
    public TLRPC.MessageMedia a1;
    public StringBuilder a2;
    public byte a3;
    public final String b;
    public float b0;
    public boolean b1;
    public ArrayList b2;
    public byte b3;
    public String c;
    public float c0;
    public boolean c1;
    public boolean c2;
    public Integer c3;
    public long d;
    public int d0;
    public boolean d1;
    public CharSequence d2;
    public Boolean d3;
    public long e;
    public long e0;
    public int e1;
    public int e2;
    public SpannableString e3;
    public final boolean f;
    public long f0;
    public long f1;
    public au5 f2;
    public SpannableString f3;
    public final boolean g;
    public float g0;
    public TLRPC.TL_peerColorCollectible g1;
    public au5 g2;
    public Integer g3;
    public Boolean h;
    public float h0;
    public boolean h1;
    public boolean h2;
    public qz9 h3;
    public final boolean i;
    public int i0;
    public boolean i1;
    public ukc i2;
    public b4d i3;
    public jfb j;
    public int j0;
    public TLRPC.TL_forumTopic j1;
    public final Drawable[] j2;
    public int j3;
    public TLRPC.Message k;
    public double k0;
    public boolean k1;
    public final boolean k2;
    public e5d k3;
    public final TL_stories.StoryItem l;
    public boolean l0;
    public boolean l1;
    public final boolean l2;
    public boolean l3;
    public wfb m;
    public boolean m0;
    public int m1;
    public boolean m2;
    public Boolean m3;
    public TLRPC.Document n;
    public TLObject n0;
    public boolean n1;
    public Drawable n2;
    public ArrayList n3;
    public Long o;
    public TLRPC.Photo o0;
    public boolean o1;
    public boolean o2;
    public TLRPC.Document o3;
    public boolean p;
    public ArrayList p0;
    public boolean p1;
    public boolean p2;
    public xff p3;
    public boolean q;
    public ArrayList q0;
    public boolean q1;
    public final int q2;
    public xff q3;
    public boolean r;
    public ydf r0;
    public boolean r1;
    public ne r2;
    public xff r3;
    public TLRPC.VideoSize s;
    public ArrayList s0;
    public boolean s1;
    public byte[] s2;
    public boolean s3;
    public boolean t;
    public boolean t0;
    public boolean t1;
    public boolean t2;
    public Integer t3;
    public String u;
    public boolean u0;
    public boolean u1;
    public Boolean u2;
    public Float u3;
    public CharSequence v;
    public boolean v0;
    public boolean v1;
    public int v2;
    public CharSequence w;
    public long w0;
    public boolean w1;
    public int w2;
    public SpannableStringBuilder x;
    public int x0;
    public ArrayList x1;
    public boolean x2;
    public CharSequence y;
    public boolean y0;
    public CharSequence y1;
    public float y2;
    public CharSequence z;
    public boolean z0;
    public ArrayList z1;
    public xu9 z2;

    public dc7(int r38, defpackage.lub r39, java.util.ArrayList r40, java.util.HashMap r41, defpackage.bxb r42, int[] r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.<init>(int, lub, java.util.ArrayList, java.util.HashMap, bxb, int[], boolean):void");
    }

    public static boolean A(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        jmc jmcVar = tL_messageMediaPoll.results;
        if (jmcVar != null && !jmcVar.results.isEmpty()) {
            gmc gmcVar = tL_messageMediaPoll.poll;
            if (gmcVar.public_voters) {
                if (!gmcVar.closed && !gmcVar.creator) {
                    if (k5(tL_messageMediaPoll) && !tL_messageMediaPoll.poll.hide_results_until_close) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static String A1(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof TLRPC.TL_documentAttributeAudio) && !u0cVar.voice) {
                    String str = u0cVar.performer;
                    if (TextUtils.isEmpty(str)) {
                        return fj6.M0(2131753854, null);
                    }
                    return str;
                }
            }
        }
        return fj6.M0(2131753854, null);
    }

    public static boolean A3(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof w0c) {
                return ((w0c) u0cVar).free;
            }
        }
        return false;
    }

    public static int C0(TLRPC.TL_messageMediaToDo tL_messageMediaToDo) {
        hvc hvcVar = tL_messageMediaToDo.todo;
        if (hvcVar == null || hvcVar.list == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
            evc evcVar = tL_messageMediaToDo.completions.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= tL_messageMediaToDo.todo.list.size()) {
                    break;
                } else if (tL_messageMediaToDo.todo.list.get(i3).id == evcVar.id) {
                    i++;
                    break;
                } else {
                    i3++;
                }
            }
        }
        return i;
    }

    public static String C1(TLRPC.Document document) {
        if (document == null) {
            return fj6.M0(2131753853, null);
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                String str = u0cVar.title;
                if (str != null && !str.isEmpty()) {
                    return str;
                }
                String D = pg4.D(document);
                if (TextUtils.isEmpty(D)) {
                    return fj6.M0(2131753853, null);
                }
                return D;
            }
        }
        String D2 = pg4.D(document);
        if (!TextUtils.isEmpty(D2)) {
            return D2;
        }
        return fj6.M0(2131753853, null);
    }

    public static boolean E(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        jmc jmcVar = tL_messageMediaPoll.results;
        if (jmcVar != null && !jmcVar.results.isEmpty() && !tL_messageMediaPoll.poll.revoting_disabled) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long E0(TLRPC.Message message) {
        ukc ukcVar;
        long j = message.dialog_id;
        if (j == 0 && (ukcVar = message.peer_id) != null) {
            long j2 = ukcVar.chat_id;
            if (j2 != 0) {
                long j3 = -j2;
                message.dialog_id = j3;
                return j3;
            }
            long j4 = ukcVar.channel_id;
            if (j4 != 0) {
                long j5 = -j4;
                message.dialog_id = j5;
                return j5;
            }
            ukc ukcVar2 = message.from_id;
            if (ukcVar2 != null && !message.out && message.guestchat_via_from == null) {
                long j6 = ukcVar2.user_id;
                message.dialog_id = j6;
                return j6;
            }
            long j7 = ukcVar.user_id;
            message.dialog_id = j7;
            return j7;
        }
        return j;
    }

    public static boolean F3(wyf wyfVar) {
        if (wyfVar != null) {
            if (!wyfVar.e.equals("image/gif")) {
                if ("video/mp4".equals(wyfVar.e)) {
                    int i = 0;
                    int i2 = 0;
                    for (int i3 = 0; i3 < wyfVar.c.size(); i3++) {
                        u0c u0cVar = (u0c) wyfVar.c.get(i3);
                        if (!(u0cVar instanceof v0c) && (u0cVar instanceof b1c)) {
                            i = u0cVar.w;
                            i2 = u0cVar.h;
                        }
                    }
                    if (i <= 1280 && i2 <= 1280) {
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static CharSequence G() {
        if (C3 == null) {
            C3 = new SpannableStringBuilder("c");
            to2 to2Var = new to2(2131232174, 0);
            to2Var.L = 0.7f;
            to2Var.M = 0.7f;
            C3.setSpan(to2Var, 0, 1, 33);
        }
        return C3;
    }

    public static long G1(ukc ukcVar) {
        long j;
        if (ukcVar == null) {
            return 0L;
        }
        if (ukcVar instanceof jlc) {
            j = ukcVar.chat_id;
        } else if (ukcVar instanceof hlc) {
            j = ukcVar.channel_id;
        } else {
            return ukcVar.user_id;
        }
        return -j;
    }

    public static boolean G3(TLRPC.Document document, boolean z) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if ((str.equals("image/gif") && !z) || a4(document)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void G5(TLRPC.Message message) {
        ukc ukcVar = message.from_id;
        if (ukcVar == null) {
            message.flags &= -257;
        }
        if (ukcVar == null) {
            message.flags &= -5;
        }
        if (message.reply_to == null) {
            message.flags &= -9;
        }
        if (message.media == null) {
            message.flags &= -513;
        }
        if (message.reply_markup == null) {
            message.flags &= -65;
        }
        if (message.replies == null) {
            message.flags &= -8388609;
        }
        if (message.reactions == null) {
            message.flags &= -1048577;
        }
    }

    public static TLRPC.Photo H1(TLRPC.Message message) {
        qoc qocVar;
        if (message != null && (qocVar = message.rich_message) != null) {
            return X(qocVar, TL_iv.pageBlockGroup.unwrap(qocVar.blocks));
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return s1(message).webpage.photo;
        }
        if (s1(message) != null) {
            return s1(message).photo;
        }
        return null;
    }

    public static boolean H3(TLRPC.Message message) {
        boolean z;
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return G3(s1(message).webpage.document, false);
        }
        if (s1(message) != null) {
            TLRPC.Document document = s1(message).document;
            if (message.grouped_id != 0) {
                z = true;
            } else {
                z = false;
            }
            if (G3(document, z)) {
                return true;
            }
        }
        return false;
    }

    public static boolean H4(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof a1c) {
                    if (!"image/webp".equals(document.mime_type) && !"video/webm".equals(document.mime_type)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean I4(TLRPC.Document document) {
        oac oacVar;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof a1c) && (oacVar = u0cVar.stickerset) != null && !(oacVar instanceof vac)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence I5(int i, long j) {
        CharSequence w2;
        if (j >= 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            if (b2 != null) {
                return nm.E2(faf.r(b2));
            }
            return "";
        }
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            if (qe2.V(O0)) {
                w2 = G();
            } else {
                w2 = w2();
            }
            return new SpannableStringBuilder(w2).append((CharSequence) " ").append((CharSequence) nm.E2(O0.title));
        }
        return "";
    }

    public static TLRPC.Document J0(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        qoc qocVar;
        if (message != null && (qocVar = message.rich_message) != null) {
            return b0(qocVar, TL_iv.pageBlockGroup.unwrap(qocVar.blocks));
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return s1(message).webpage.document;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaGame) {
            return s1(message).game.document;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaStory) {
            TL_stories.StoryItem storyItem = ((TLRPC.TL_messageMediaStory) s1(message)).storyItem;
            if (storyItem != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                return document;
            }
        } else if (s1(message) instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) s1(message);
            if (tL_messageMediaPaidMedia.extended_media.size() == 1 && (tL_messageMediaPaidMedia.extended_media.get(0) instanceof xhc)) {
                return ((xhc) tL_messageMediaPaidMedia.extended_media.get(0)).media.document;
            }
        }
        if (s1(message) != null) {
            return s1(message).document;
        }
        return null;
    }

    public static hmc J1(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, byte[] bArr) {
        jmc jmcVar = tL_messageMediaPoll.results;
        if (jmcVar != null && !jmcVar.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                hmc hmcVar = tL_messageMediaPoll.results.results.get(i);
                if (Arrays.equals(hmcVar.option, bArr)) {
                    return hmcVar;
                }
            }
            return null;
        }
        return null;
    }

    public static boolean J4(TLRPC.Message message) {
        if (s1(message) != null && H4(s1(message).document)) {
            return true;
        }
        return false;
    }

    public static CharSequence J5(int i, ukc ukcVar, boolean z) {
        bxb O0;
        CharSequence w2;
        CharSequence w22;
        if (ukcVar instanceof llc) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(ukcVar.user_id));
            if (b2 != null) {
                if (z) {
                    return new SpannableStringBuilder(x6()).append((CharSequence) " ").append((CharSequence) faf.r(b2));
                }
                return faf.r(b2);
            }
            return "";
        } else if (ukcVar instanceof jlc) {
            bxb O02 = mk7.w1(i).O0(Long.valueOf(ukcVar.chat_id));
            if (O02 != null) {
                if (z) {
                    if (qe2.V(O02)) {
                        w22 = G();
                    } else {
                        w22 = w2();
                    }
                    return new SpannableStringBuilder(w22).append((CharSequence) " ").append((CharSequence) O02.title);
                }
                return O02.title;
            }
            return "";
        } else if ((ukcVar instanceof hlc) && (O0 = mk7.w1(i).O0(Long.valueOf(ukcVar.channel_id))) != null) {
            if (z) {
                if (qe2.V(O0)) {
                    w2 = G();
                } else {
                    w2 = w2();
                }
                return new SpannableStringBuilder(w2).append((CharSequence) " ").append((CharSequence) O0.title);
            }
            return O0.title;
        } else {
            return "";
        }
    }

    public static double K0(TLRPC.Document document) {
        if (document == null) {
            return 0.0d;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof b1c) {
                return u0cVar.duration;
            }
            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                return u0cVar.duration;
            }
        }
        return 0.0d;
    }

    public static TLRPC.VideoSize K1(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return document.video_thumbs.get(i);
                }
            }
        }
        return null;
    }

    public static boolean K2(TLRPC.Message message) {
        if (message != null && message.transcribed && !TextUtils.isEmpty(message.message)) {
            if (f5(message) || w4(message)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean K5(g8c g8cVar, g8c g8cVar2) {
        if (g8cVar == null) {
            if (g8cVar2 == null) {
                return true;
            }
        } else if (g8cVar2 != null) {
            if ((g8cVar instanceof m8c) && (g8cVar2 instanceof m8c)) {
                if (g8cVar.chat_id != g8cVar2.chat_id) {
                    return false;
                }
                return true;
            } else if ((g8cVar instanceof i8c) && (g8cVar2 instanceof i8c)) {
                if (g8cVar.channel_id != g8cVar2.channel_id) {
                    return false;
                }
                return true;
            } else if ((g8cVar instanceof q8c) && (g8cVar2 instanceof q8c)) {
                if (g8cVar.user_id != g8cVar2.user_id) {
                    return false;
                }
                return true;
            } else if (!(g8cVar instanceof p8c) || !(g8cVar2 instanceof p8c)) {
                return false;
            } else {
                return true;
            }
        }
        return false;
    }

    public static boolean L5(ukc ukcVar, ukc ukcVar2) {
        if (ukcVar == null) {
            if (ukcVar2 == null) {
                return true;
            }
        } else if (ukcVar2 != null) {
            if ((ukcVar instanceof jlc) && (ukcVar2 instanceof jlc)) {
                if (ukcVar.chat_id == ukcVar2.chat_id) {
                    return true;
                }
                return false;
            } else if ((ukcVar instanceof hlc) && (ukcVar2 instanceof hlc)) {
                if (ukcVar.channel_id == ukcVar2.channel_id) {
                    return true;
                }
                return false;
            } else if ((ukcVar instanceof llc) && (ukcVar2 instanceof llc) && ukcVar.user_id == ukcVar2.user_id) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public static SpannableStringBuilder M(boolean z) {
        String str;
        int i;
        if (z) {
            str = "✅";
            i = 2131231560;
        } else {
            str = "☑️";
            i = 2131231559;
        }
        return j6(i, str);
    }

    public static int M1(int i, TLRPC.Message message) {
        ib9 d;
        if (message == null) {
            return 0;
        }
        if ((message.flags & 1073741824) != 0) {
            return message.quick_reply_shortcut_id;
        }
        h9c h9cVar = message.quick_reply_shortcut;
        if (h9cVar instanceof j9c) {
            return ((j9c) h9cVar).shortcut_id;
        }
        String O1 = O1(message);
        if (O1 == null || (d = jb9.f(i).d(O1)) == null) {
            return 0;
        }
        return d.a;
    }

    public static boolean N(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() >= 2 && charSequence.length() <= 20480) {
            int length = charSequence.length();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            char c = 0;
            while (i < length) {
                char charAt = charSequence.charAt(i);
                if (charAt >= '0' && charAt <= '9') {
                    i2++;
                    if (i2 >= 6) {
                        return true;
                    }
                    i3 = 0;
                    i4 = 0;
                } else if (charAt == ' ' || i2 <= 0) {
                    i2 = 0;
                }
                if ((charAt != '@' && charAt != '#' && charAt != '/' && charAt != '$') || i != 0) {
                    if (i != 0) {
                        int i5 = i - 1;
                        if (charSequence.charAt(i5) != ' ') {
                            if (charSequence.charAt(i5) == '\n') {
                            }
                        }
                    }
                    if (charAt == ':') {
                        if (i3 == 0) {
                            i3 = 1;
                        }
                        i3 = 0;
                    } else if (charAt == '/') {
                        if (i3 == 2) {
                            return true;
                        }
                        if (i3 == 1) {
                            i3++;
                        }
                        i3 = 0;
                    } else {
                        if (charAt == '.') {
                            if (i4 == 0 && c != ' ') {
                                i4++;
                            }
                        } else if (charAt != ' ' && c == '.' && i4 == 1) {
                            return true;
                        }
                        i4 = 0;
                    }
                    i++;
                    c = charAt;
                }
                return true;
            }
        }
        return false;
    }

    public static TLRPC.VideoSize N0(TLRPC.Document document) {
        if (document != null && !document.video_thumbs.isEmpty()) {
            return document.video_thumbs.get(0);
        }
        return null;
    }

    public static int N1(TLRPC.Message message) {
        if (message == null) {
            return 0;
        }
        if ((message.flags & 1073741824) != 0) {
            return message.quick_reply_shortcut_id;
        }
        h9c h9cVar = message.quick_reply_shortcut;
        if (!(h9cVar instanceof j9c)) {
            return 0;
        }
        return ((j9c) h9cVar).shortcut_id;
    }

    public static TLRPC.TL_textWithEntities N5(TLRPC.TL_textWithEntities tL_textWithEntities) {
        if (tL_textWithEntities == null) {
            return null;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
        tL_textWithEntities2.text = tL_textWithEntities.text;
        for (int i = 0; i < tL_textWithEntities.entities.size(); i++) {
            TLRPC.MessageEntity messageEntity = tL_textWithEntities.entities.get(i);
            if (!(messageEntity instanceof TLRPC.TL_messageEntityUrl) && !(messageEntity instanceof TLRPC.TL_messageEntityTextUrl)) {
                tL_textWithEntities2.entities.add(messageEntity);
            }
        }
        return tL_textWithEntities2;
    }

    public static TLRPC.Document O0(d5d d5dVar, long j) {
        if (d5dVar.cached_page != null) {
            TLRPC.Document document = d5dVar.document;
            if (document != null && document.id == j) {
                return document;
            }
            for (int i = 0; i < d5dVar.cached_page.documents.size(); i++) {
                TLRPC.Document document2 = d5dVar.cached_page.documents.get(i);
                if (document2.id == j) {
                    return document2;
                }
            }
            return null;
        }
        return null;
    }

    public static String O1(TLRPC.Message message) {
        if (message == null) {
            return null;
        }
        h9c h9cVar = message.quick_reply_shortcut;
        if (!(h9cVar instanceof i9c)) {
            return null;
        }
        return ((i9c) h9cVar).shortcut;
    }

    public static boolean O4(dc7 dc7Var) {
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            if ((message instanceof TLRPC.TL_messageService) && (((TLRPC.TL_messageService) message).action instanceof zec)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void O5(CharSequence charSequence) {
        URLSpan[] uRLSpanArr;
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                if (!(uRLSpan instanceof ht4)) {
                    spannable.removeSpan(uRLSpan);
                }
            }
        }
    }

    public static boolean P4(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        n1(document);
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof w0c) {
                oac oacVar = u0cVar.stickerset;
                if ((oacVar instanceof wac) && oacVar.id == 1269403972611866647L) {
                    return true;
                }
                return ((w0c) u0cVar).text_color;
            }
        }
        return false;
    }

    public static Spannable Q5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z) {
        return R5(charSequence, arrayList, fontMetricsInt, z, 1.2f, 0);
    }

    public static boolean R4(dc7 dc7Var) {
        TLRPC.Message message;
        if (dc7Var == null || (message = dc7Var.k) == null) {
            return false;
        }
        aec aecVar = message.action;
        if (!(aecVar instanceof qhc) && !(aecVar instanceof rhc)) {
            return false;
        }
        return true;
    }

    public static Spannable R5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z, float f, int i) {
        Spannable spannableString;
        int i2;
        lz3 lz3Var;
        nn nnVar;
        lz3 lz3Var2;
        lz3 lz3Var3 = null;
        if (charSequence == null) {
            return null;
        }
        if (charSequence instanceof Spannable) {
            spannableString = (Spannable) charSequence;
        } else {
            spannableString = new SpannableString(charSequence);
        }
        if (arrayList != null) {
            if (apa.o() >= 2) {
                i2 = 100;
            } else {
                i2 = 50;
            }
            int i3 = i2 - i;
            lz3[] lz3VarArr = (lz3[]) spannableString.getSpans(0, spannableString.length(), lz3.class);
            int i4 = 0;
            while (i4 < arrayList.size() && i3 > 0) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i4);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i5 = 0;
                    while (i5 < lz3VarArr.length) {
                        lz3 lz3Var4 = lz3VarArr[i5];
                        if (lz3Var4 != null) {
                            int spanStart = spannableString.getSpanStart(lz3Var4);
                            int spanEnd = spannableString.getSpanEnd(lz3Var4);
                            int i6 = tL_messageEntityCustomEmoji.offset;
                            lz3Var2 = lz3Var3;
                            if (nm.D1(i6, tL_messageEntityCustomEmoji.length + i6, spanStart, spanEnd)) {
                                spannableString.removeSpan(lz3Var4);
                                lz3VarArr[i5] = lz3Var2;
                            }
                        } else {
                            lz3Var2 = lz3Var3;
                        }
                        i5++;
                        lz3Var3 = lz3Var2;
                    }
                    lz3Var = lz3Var3;
                    if (messageEntity.offset + messageEntity.length <= spannableString.length()) {
                        int i7 = messageEntity.offset;
                        nn[] nnVarArr = (nn[]) spannableString.getSpans(i7, messageEntity.length + i7, nn.class);
                        if (nnVarArr != null && nnVarArr.length > 0) {
                            for (nn nnVar2 : nnVarArr) {
                                spannableString.removeSpan(nnVar2);
                            }
                        }
                        if (tL_messageEntityCustomEmoji.document != null) {
                            nnVar = new nn(tL_messageEntityCustomEmoji.document, f, fontMetricsInt);
                        } else {
                            nnVar = new nn(tL_messageEntityCustomEmoji.document_id, f, fontMetricsInt);
                        }
                        nnVar.top = z;
                        int i8 = messageEntity.offset;
                        spannableString.setSpan(nnVar, i8, messageEntity.length + i8, 33);
                        i3--;
                    }
                } else {
                    lz3Var = lz3Var3;
                }
                i4++;
                lz3Var3 = lz3Var;
            }
        }
        return spannableString;
    }

    public static void S(Spanned spanned, ArrayList arrayList) {
        boolean z;
        boolean z2;
        String str;
        boolean z4;
        boolean z5;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        Object[] objArr = (xb9[]) spanned.getSpans(0, spanned.length(), xb9.class);
        int i6 = 0;
        while (true) {
            int i7 = 1;
            if (i6 >= objArr.length) {
                break;
            }
            xb9 xb9Var = objArr[i6];
            xb9Var.a.b = false;
            int spanStart = spanned.getSpanStart(xb9Var);
            int spanEnd = spanned.getSpanEnd(objArr[i6]);
            treeSet.add(Integer.valueOf(spanStart));
            Integer valueOf = Integer.valueOf(spanStart);
            if (hashMap.containsKey(Integer.valueOf(spanStart))) {
                i4 = ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue();
            } else {
                i4 = 0;
            }
            if (objArr[i6].a.e) {
                i7 = 16;
            }
            hashMap.put(valueOf, Integer.valueOf(i4 | i7));
            treeSet.add(Integer.valueOf(spanEnd));
            Integer valueOf2 = Integer.valueOf(spanEnd);
            if (hashMap.containsKey(Integer.valueOf(spanEnd))) {
                i5 = ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue();
            } else {
                i5 = 0;
            }
            hashMap.put(valueOf2, Integer.valueOf(i5 | 2));
            i6++;
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            if (intValue >= 0 && intValue < spanned.length() && hashMap.containsKey(num)) {
                int intValue2 = ((Integer) hashMap.get(num)).intValue();
                if ((intValue2 & 17) != 0 && (intValue2 & 2) != 0 && spanned.charAt(intValue) != '\n' && (intValue - 1 <= 0 || spanned.charAt(i3) != '\n')) {
                    it.remove();
                    hashMap.remove(num);
                }
            }
        }
        Object[] objArr2 = (dm2[]) spanned.getSpans(0, spanned.length(), dm2.class);
        for (int i8 = 0; i8 < objArr2.length; i8++) {
            int spanStart2 = spanned.getSpanStart(objArr2[i8]);
            int spanEnd2 = spanned.getSpanEnd(objArr2[i8]);
            treeSet.add(Integer.valueOf(spanStart2));
            Integer valueOf3 = Integer.valueOf(spanStart2);
            if (hashMap.containsKey(Integer.valueOf(spanStart2))) {
                i = ((Integer) hashMap.get(Integer.valueOf(spanStart2))).intValue();
            } else {
                i = 0;
            }
            hashMap.put(valueOf3, Integer.valueOf(i | 4));
            treeSet.add(Integer.valueOf(spanEnd2));
            Integer valueOf4 = Integer.valueOf(spanEnd2);
            if (hashMap.containsKey(Integer.valueOf(spanEnd2))) {
                i2 = ((Integer) hashMap.get(Integer.valueOf(spanEnd2))).intValue();
            } else {
                i2 = 0;
            }
            hashMap.put(valueOf4, Integer.valueOf(i2 | 8));
        }
        Iterator it2 = treeSet.iterator();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        boolean z6 = false;
        int i12 = 0;
        while (it2.hasNext()) {
            Integer num2 = (Integer) it2.next();
            int intValue3 = num2.intValue();
            int intValue4 = ((Integer) hashMap.get(num2)).intValue();
            if (i11 != intValue3) {
                int i13 = intValue3 - 1;
                if (i13 >= 0 && i13 < spanned.length() && spanned.charAt(i13) == '\n') {
                    intValue3--;
                }
                int i14 = intValue3;
                if ((intValue4 & 8) != 0 && i10 < objArr2.length) {
                    str = objArr2[i10].a;
                    i10++;
                } else {
                    str = null;
                }
                int i15 = i10;
                String str2 = str;
                if (i9 > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (i12 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                arrayList.add(new bc7(i11, i14, z4, z5, z6, str2));
                i11 = i14 + 1;
                if (i11 >= spanned.length() || spanned.charAt(i14) != '\n') {
                    i11 = i14;
                }
                i10 = i15;
            }
            if ((intValue4 & 2) != 0) {
                i9--;
            }
            if ((intValue4 & 1) != 0 || (intValue4 & 16) != 0) {
                i9++;
                if ((intValue4 & 16) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            if ((intValue4 & 8) != 0) {
                i12--;
            }
            if ((intValue4 & 4) != 0) {
                i12++;
            }
        }
        if (i11 < spanned.length()) {
            int length = spanned.length();
            if (i9 > 0) {
                z = true;
            } else {
                z = false;
            }
            if (i12 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            arrayList.add(new bc7(i11, length, z, z2, z6, null));
        }
    }

    public static boolean S3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof a1c) && u0cVar.mask) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int T(int i) {
        if (t3(i)) {
            return i & (-1879048193);
        }
        return i;
    }

    public static boolean T2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            if (document.attributes.get(i) instanceof w0c) {
                return true;
            }
        }
        return false;
    }

    public static CharSequence T5(CharSequence charSequence, String str, TLObject tLObject) {
        CharSequence charSequence2;
        String str2;
        String str3;
        o2c o2cVar;
        int indexOf = TextUtils.indexOf(charSequence, str);
        if (indexOf >= 0) {
            TLObject tLObject2 = null;
            if (tLObject instanceof k2d) {
                k2d k2dVar = (k2d) tLObject;
                charSequence2 = faf.r(k2dVar).replace('\n', ' ');
                str2 = String.valueOf(k2dVar.id);
            } else if (tLObject instanceof bxb) {
                bxb bxbVar = (bxb) tLObject;
                charSequence2 = bxbVar.title.replace('\n', ' ');
                str2 = String.valueOf(-bxbVar.id);
            } else if (tLObject instanceof j3c) {
                charSequence2 = ((j3c) tLObject).title.replace('\n', ' ');
                str2 = "game";
            } else {
                if (tLObject instanceof o2c) {
                    o2c o2cVar2 = (o2c) tLObject;
                    charSequence2 = o2cVar2.link.replace('\n', ' ');
                    str3 = "invite";
                    o2cVar = o2cVar2;
                } else if (tLObject instanceof TLRPC.ForumTopic) {
                    charSequence2 = lt4.j((TLRPC.ForumTopic) tLObject, null, null);
                    str3 = "topic";
                    o2cVar = tLObject;
                } else {
                    charSequence2 = "";
                    str2 = "0";
                }
                String str4 = str3;
                tLObject2 = o2cVar;
                str2 = str4;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.replace(charSequence, new String[]{str}, new CharSequence[]{charSequence2}));
            a7f a7fVar = new a7f(str2);
            a7fVar.c = tLObject2;
            spannableStringBuilder.setSpan(a7fVar, indexOf, charSequence2.length() + indexOf, 33);
            return spannableStringBuilder;
        }
        return charSequence;
    }

    public static boolean U3(TLRPC.Message message, boolean z) {
        if (message != null && s1(message) != null && !(s1(message) instanceof TLRPC.TL_messageMediaEmpty)) {
            if (!z || !(s1(message) instanceof TLRPC.TL_messageMediaWebPage)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static String V(TLRPC.Document document) {
        return W(document, "😀", null);
    }

    public static b1c V1(TLRPC.Document document) {
        if (document != null && document.attributes != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof b1c) && u0cVar.round_message) {
                    return (b1c) u0cVar;
                }
            }
        }
        return null;
    }

    public static String W(TLRPC.Document document, String str, Integer num) {
        if (document != null) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof w0c) || (u0cVar instanceof a1c)) {
                    if (num != null) {
                        TLRPC.TL_messages_stickerSet o0 = zz6.e0(num.intValue()).o0(u0cVar.stickerset, true);
                        StringBuilder sb = new StringBuilder("");
                        if (o0 != null && o0.packs != null) {
                            for (int i2 = 0; i2 < o0.packs.size(); i2++) {
                                iuc iucVar = o0.packs.get(i2);
                                if (iucVar.documents.contains(Long.valueOf(document.id))) {
                                    sb.append(iucVar.emoticon);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(sb)) {
                            return sb.toString();
                        }
                    }
                    return u0cVar.alt;
                }
            }
        }
        return str;
    }

    public static boolean W2(TLRPC.Document document, boolean z) {
        if (document != null && (("application/x-tgsticker".equals(document.mime_type) && !document.thumbs.isEmpty()) || "application/x-tgsdice".equals(document.mime_type))) {
            if (!z) {
                int size = document.attributes.size();
                for (int i = 0; i < size; i++) {
                    u0c u0cVar = document.attributes.get(i);
                    if (u0cVar instanceof a1c) {
                        return u0cVar.stickerset instanceof yac;
                    }
                    if (u0cVar instanceof w0c) {
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static int[] W5(TLRPC.Message message) {
        int i;
        int i2;
        ArrayList<qvc> arrayList = message.transcription_timestamps;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        String str = message.message;
        int length = str.length();
        while (length > 0 && Character.isWhitespace(str.charAt(length - 1))) {
            length--;
        }
        int size = arrayList.size() << 2;
        int[] iArr = new int[size];
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            qvc qvcVar = arrayList.get(i6);
            if (qvcVar != null && (i = qvcVar.offset) >= 0 && (i2 = qvcVar.time_ms) >= i3 && i2 >= 0) {
                while (i < length && Character.isWhitespace(str.charAt(i))) {
                    i++;
                }
                if (i > i4 && i < length) {
                    if (i5 > 0) {
                        int i7 = i;
                        while (i7 > i4 + 1 && Character.isWhitespace(str.charAt(i7 - 1))) {
                            i7--;
                        }
                        iArr[i5 - 3] = i7;
                        iArr[i5 - 1] = qvcVar.time_ms;
                    }
                    iArr[i5] = i;
                    iArr[i5 + 1] = length;
                    int i8 = i5 + 3;
                    int i9 = qvcVar.time_ms;
                    iArr[i5 + 2] = i9;
                    i5 += 4;
                    iArr[i8] = i9 + 600;
                    i3 = i9;
                    i4 = i;
                }
            }
        }
        if (i5 == 0) {
            return null;
        }
        if (i5 == size) {
            return iArr;
        }
        return Arrays.copyOf(iArr, i5);
    }

    public static TLRPC.Photo X(qoc qocVar, ArrayList arrayList) {
        if (arrayList != null && qocVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                    ArrayList<TLRPC.Photo> arrayList2 = qocVar.photos;
                    long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
                    Typeface typeface = nm.a;
                    if (arrayList2 != null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            TLRPC.Photo photo = arrayList2.get(i2);
                            if (photo != null && photo.id == j) {
                                return photo;
                            }
                        }
                    }
                    return null;
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    return X(qocVar, ((TL_iv.pageBlockCollage) pageBlock).items);
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        return X(qocVar, ((TL_iv.pageBlockSlideshow) pageBlock).items);
                    }
                }
            }
        }
        return null;
    }

    public static String X0(TLRPC.Message message) {
        TLRPC.PhotoSize y;
        if (s1(message) instanceof TLRPC.TL_messageMediaDocument) {
            return pg4.t(null, J0(message));
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaPhoto) {
            ArrayList<TLRPC.PhotoSize> arrayList = s1(message).photo.sizes;
            if (arrayList.size() > 0 && (y = pg4.y(arrayList, nm.b1(false), false, null, false)) != null) {
                return pg4.t(null, y);
            }
            return "";
        } else if ((s1(message) instanceof TLRPC.TL_messageMediaWebPage) && s1(message).webpage != null) {
            return pg4.t(null, s1(message).webpage.document);
        } else {
            return "";
        }
    }

    public static boolean X2(TLRPC.Message message) {
        boolean z;
        boolean B = gj3.B(message.dialog_id);
        if ((!B || message.stickerVerified == 1) && s1(message) != null) {
            TLRPC.Document document = s1(message).document;
            if (B && !message.out) {
                z = false;
            } else {
                z = true;
            }
            if (W2(document, z)) {
                return true;
            }
        }
        return false;
    }

    public static boolean X3(TLRPC.Document document) {
        u0c u0cVar;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                    return !u0cVar.voice;
                }
            }
            if (!TextUtils.isEmpty(document.mime_type)) {
                String lowerCase = document.mime_type.toLowerCase();
                if (lowerCase.equals("audio/flac") || lowerCase.equals("audio/ogg") || lowerCase.equals("audio/opus") || lowerCase.equals("audio/x-opus+ogg") || (lowerCase.equals("application/octet-stream") && pg4.D(document).endsWith(".opus"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TLRPC.PollAnswer Y(dc7 dc7Var, byte[] bArr) {
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        gmc gmcVar;
        TLRPC.MessageMedia r1 = r1(dc7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaPoll) && (gmcVar = (tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1).poll) != null && gmcVar.answers != null) {
            for (int i = 0; i < tL_messageMediaPoll.poll.answers.size(); i++) {
                TLRPC.PollAnswer pollAnswer = tL_messageMediaPoll.poll.answers.get(i);
                if (Arrays.equals(pollAnswer.option, bArr)) {
                    return pollAnswer;
                }
            }
        }
        return null;
    }

    public static String Y0(TLRPC.MessageMedia messageMedia) {
        d5d d5dVar;
        TLRPC.PhotoSize y;
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            return pg4.t(null, messageMedia.document);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            ArrayList<TLRPC.PhotoSize> arrayList = messageMedia.photo.sizes;
            if (arrayList.size() > 0 && (y = pg4.y(arrayList, nm.b1(false), false, null, false)) != null) {
                return pg4.t(null, y);
            }
            return "";
        } else if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (d5dVar = messageMedia.webpage) != null) {
            return pg4.t(null, d5dVar.document);
        } else {
            return "";
        }
    }

    public static long Y1(long j, TLRPC.Message message) {
        ukc ukcVar;
        ukc ukcVar2 = message.saved_peer_id;
        if (ukcVar2 != null) {
            long j2 = ukcVar2.chat_id;
            if (j2 == 0) {
                j2 = ukcVar2.channel_id;
                if (j2 == 0) {
                    return ukcVar2.user_id;
                }
            }
            return -j2;
        } else if (message.from_id.user_id != j) {
            return 0L;
        } else {
            zhc zhcVar = message.fwd_from;
            if (zhcVar != null && (ukcVar = zhcVar.saved_from_peer) != null) {
                return gj3.n(ukcVar);
            }
            if ((zhcVar == null || zhcVar.from_id == null) && zhcVar != null) {
                return 2666000L;
            }
            return j;
        }
    }

    public static boolean Y3(TLRPC.Message message) {
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return X3(s1(message).webpage.document);
        }
        if (s1(message) != null && X3(s1(message).document)) {
            return true;
        }
        return false;
    }

    public static boolean Y4(TLRPC.Document document) {
        int lastIndexOf;
        if (document != null) {
            String str = null;
            int i = 0;
            boolean z = false;
            int i2 = 0;
            int i3 = 0;
            boolean z2 = false;
            while (true) {
                if (i < document.attributes.size()) {
                    u0c u0cVar = document.attributes.get(i);
                    if (u0cVar instanceof b1c) {
                        if (u0cVar.round_message) {
                            break;
                        }
                        i2 = u0cVar.w;
                        i3 = u0cVar.h;
                        z2 = true;
                    } else if (u0cVar instanceof v0c) {
                        z = true;
                    } else if (u0cVar instanceof x0c) {
                        str = u0cVar.file_name;
                    }
                    i++;
                } else {
                    if (str != null && (lastIndexOf = str.lastIndexOf(".")) >= 0) {
                        switch (str.substring(lastIndexOf + 1).toLowerCase().hashCode()) {
                            case -1535907675:
                            case -1422950858:
                            case -1253501876:
                            case -907685685:
                            case -788047292:
                            case -338481545:
                            case 3106:
                            case 3184:
                            case 3215:
                            case 3401:
                            case 3479:
                            case 3494:
                            case 3580:
                            case 3581:
                            case 3593:
                            case 3632:
                            case 3669:
                            case 3756:
                            case 3804:
                            case 96400:
                            case 96586:
                            case 96796:
                            case 96801:
                            case 96894:
                            case 97013:
                            case 97300:
                            case 97301:
                            case 97543:
                            case 98437:
                            case 98472:
                            case 98618:
                            case 98689:
                            case 98719:
                            case 98789:
                            case 98808:
                            case 98819:
                            case 99338:
                            case 99351:
                            case 99548:
                            case 99556:
                            case 99582:
                            case 99640:
                            case 99752:
                            case 100208:
                            case 100511:
                            case 100542:
                            case 100730:
                            case 100882:
                            case 100958:
                            case 101460:
                            case 101671:
                            case 101854:
                            case 102556:
                            case 102572:
                            case 103404:
                            case 103438:
                            case 103637:
                            case 103649:
                            case 104074:
                            case 104269:
                            case 104417:
                            case 104430:
                            case 104435:
                            case 104474:
                            case 104479:
                            case 104582:
                            case 104587:
                            case 104987:
                            case 105532:
                            case 105543:
                            case 105551:
                            case 106202:
                            case 106496:
                            case 107141:
                            case 107305:
                            case 107932:
                            case 107988:
                            case 107989:
                            case 108341:
                            case 108382:
                            case 108413:
                            case 108419:
                            case 108426:
                            case 108430:
                            case 108570:
                            case 109824:
                            case 109860:
                            case 110754:
                            case 110801:
                            case 110834:
                            case 110883:
                            case 110968:
                            case 110989:
                            case 111052:
                            case 111220:
                            case 111265:
                            case 111269:
                            case 111390:
                            case 111420:
                            case 111482:
                            case 111494:
                            case 112185:
                            case 112712:
                            case 112788:
                            case 112862:
                            case 113115:
                            case 113132:
                            case 113291:
                            case 113698:
                            case 113700:
                            case 113837:
                            case 113854:
                            case 114101:
                            case 114130:
                            case 114276:
                            case 114381:
                            case 114809:
                            case 114922:
                            case 114970:
                            case 115161:
                            case 115312:
                            case 115639:
                            case 116079:
                            case 116537:
                            case 116551:
                            case 116609:
                            case 117218:
                            case 117537:
                            case 117840:
                            case 117938:
                            case 118023:
                            case 118026:
                            case 118028:
                            case 118439:
                            case 118783:
                            case 118807:
                            case 118939:
                            case 120703:
                            case 3003834:
                            case 3016404:
                            case 3088960:
                            case 3213227:
                            case 3271912:
                            case 3358271:
                            case 3444044:
                            case 3446979:
                            case 3447940:
                            case 3524225:
                            case 3524692:
                            case 3526257:
                            case 3682393:
                            case 35379135:
                            case 114035747:
                                break;
                        }
                    }
                    if (z && (i2 > 1280 || i3 > 1280)) {
                        z = false;
                    }
                    if (apa.x0 && !z2 && "video/x-matroska".equals(document.mime_type)) {
                        z2 = true;
                    }
                    if (!z2 || z) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static int Z(int i, String str, String str2) {
        if (str == null || str2 == null) {
            return -1;
        }
        if (i == -1) {
            return str.indexOf(str2);
        }
        if (str2.length() + i < str.length() && str.startsWith(str2, i)) {
            return i;
        }
        int indexOf = str.indexOf(str2, i);
        int lastIndexOf = str.lastIndexOf(str2, i);
        if (indexOf != -1 && (lastIndexOf == -1 || indexOf - i < i - lastIndexOf)) {
            return indexOf;
        }
        return lastIndexOf;
    }

    public static boolean Z2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = document.attributes.get(i);
            if ((u0cVar instanceof a1c) || (u0cVar instanceof w0c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Z4(TLRPC.Message message) {
        qoc qocVar;
        if (message != null && (qocVar = message.rich_message) != null) {
            return Y4(b0(qocVar, TL_iv.pageBlockGroup.unwrap(qocVar.blocks)));
        }
        if (s1(message) == null || !b5(s1(message).document)) {
            if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                return Y4(s1(message).webpage.document);
            }
            if (s1(message) != null && Y4(s1(message).document)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void a(Spannable spannable, ArrayList arrayList, boolean z) {
        b(spannable, arrayList, z, false, false, false, 0);
    }

    public static gvc a0(int i, dc7 dc7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        hvc hvcVar;
        TLRPC.MessageMedia r1 = r1(dc7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaToDo) && (hvcVar = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) r1).todo) != null && hvcVar.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.todo.list.size(); i2++) {
                gvc gvcVar = tL_messageMediaToDo.todo.list.get(i2);
                if (gvcVar.id == i) {
                    return gvcVar;
                }
            }
        }
        return null;
    }

    public static boolean a3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockTable) && !(pageBlock instanceof TL_iv.pageBlockMath) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow)) {
            return false;
        }
        return true;
    }

    public static boolean a4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                u0c u0cVar = document.attributes.get(i3);
                if (u0cVar instanceof v0c) {
                    z = true;
                } else if (u0cVar instanceof b1c) {
                    i = u0cVar.w;
                    i2 = u0cVar.h;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(java.lang.CharSequence r20, java.util.ArrayList r21, boolean r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.b(java.lang.CharSequence, java.util.ArrayList, boolean, boolean, boolean, boolean, int):boolean");
    }

    public static TLRPC.Document b0(qoc qocVar, ArrayList arrayList) {
        if (arrayList != null && qocVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return nm.a0(((TL_iv.pageBlockVideo) pageBlock).video_id, qocVar.documents);
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    return b0(qocVar, ((TL_iv.pageBlockCollage) pageBlock).items);
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        return b0(qocVar, ((TL_iv.pageBlockSlideshow) pageBlock).items);
                    }
                }
            }
        }
        return null;
    }

    public static boolean b5(TLRPC.Document document) {
        if (document != null && c5(document)) {
            return true;
        }
        return false;
    }

    public static void c0(ArrayList arrayList, long j) {
        if (arrayList != null && !arrayList.isEmpty() && j != 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                if (message instanceof TLRPC.TL_messageEmpty) {
                    ?? tLObject = new TLObject();
                    message.peer_id = tLObject;
                    tLObject.channel_id = j;
                }
            }
        }
    }

    public static boolean c5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof a1c) || (u0cVar instanceof w0c)) {
                    return "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static void c6(int i, TLRPC.Message message) {
        boolean z;
        boolean z2 = false;
        if ((i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        message.unread = z;
        if ((i & 2) == 0) {
            z2 = true;
        }
        message.media_unread = z2;
    }

    public static void d(CharSequence charSequence, boolean z) {
        e(z, charSequence, true, false, false);
    }

    public static void d0(TL_iv.PageBlock pageBlock, int i, SpannableStringBuilder spannableStringBuilder, qoc qocVar) {
        if (!(pageBlock instanceof TL_iv.pageBlockTitle) && !(pageBlock instanceof TL_iv.pageBlockHeader) && !(pageBlock instanceof TL_iv.pageBlockSubheader) && !(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            int i2 = 0;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !(pageBlock instanceof TL_iv.pageBlockKicker)) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    while (i2 < pageblockblockquoteblocks.blocks.size()) {
                        if (i2 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(pageblockblockquoteblocks.blocks.get(i2), i, spannableStringBuilder, qocVar);
                        if (spannableStringBuilder.length() >= i) {
                            spannableStringBuilder.delete(i, spannableStringBuilder.length());
                            spannableStringBuilder.append("…");
                            return;
                        }
                        i2++;
                    }
                    return;
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    g0(((TL_iv.pageBlockDetails) pageBlock).title, i, spannableStringBuilder, 0);
                    return;
                } else if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
                    g0(((TL_iv.pageBlockAuthorDate) pageBlock).author, i, spannableStringBuilder, 0);
                    return;
                } else {
                    TLRPC.Document document = null;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        spannableStringBuilder.append((CharSequence) j6(2131231565, "fx")).append(" ").append((CharSequence) fj6.M0(2131754859, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131748296, null));
                        yjc yjcVar = pageBlock.caption;
                        if (yjcVar != null && !(yjcVar.text instanceof TL_iv.textEmpty)) {
                            spannableStringBuilder.append("  ");
                            g0(pageBlock.caption.text, i, spannableStringBuilder, 0);
                            return;
                        }
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                        g0(pageBlock.text, i, spannableStringBuilder, 4);
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockList) {
                        TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                        for (int i3 = 0; i3 < pageblocklist.items.size(); i3++) {
                            if (i3 > 0) {
                                spannableStringBuilder.append("  ");
                            }
                            zjc zjcVar = pageblocklist.items.get(i3);
                            if (zjcVar instanceof ckc) {
                                ckc ckcVar = (ckc) zjcVar;
                                if (ckcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(ckcVar.checked)).append(" ");
                                } else {
                                    spannableStringBuilder.append("• ");
                                }
                                g0(ckcVar.text, i, spannableStringBuilder, 0);
                            } else if (zjcVar instanceof akc) {
                                akc akcVar = (akc) zjcVar;
                                if (akcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(akcVar.checked)).append(" ");
                                } else {
                                    spannableStringBuilder.append("• ");
                                }
                                for (int i4 = 0; i4 < akcVar.blocks.size(); i4++) {
                                    if (i4 > 0) {
                                        spannableStringBuilder.append("  ");
                                    }
                                    d0(akcVar.blocks.get(i4), i, spannableStringBuilder, qocVar);
                                    if (spannableStringBuilder.length() >= i) {
                                        spannableStringBuilder.delete(i, spannableStringBuilder.length());
                                        spannableStringBuilder.append("…");
                                        return;
                                    }
                                }
                            }
                            if (spannableStringBuilder.length() >= i) {
                                spannableStringBuilder.delete(i, spannableStringBuilder.length());
                                spannableStringBuilder.append("…");
                                return;
                            }
                        }
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                        TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                        for (int i5 = 0; i5 < pageblockorderedlist.items.size(); i5++) {
                            if (i5 > 0) {
                                spannableStringBuilder.append("  ");
                            }
                            ekc ekcVar = pageblockorderedlist.items.get(i5);
                            if (ekcVar instanceof gkc) {
                                gkc gkcVar = (gkc) ekcVar;
                                spannableStringBuilder.append((CharSequence) gkcVar.num);
                                spannableStringBuilder.append(". ");
                                if (gkcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(gkcVar.checked)).append(" ");
                                }
                                g0(gkcVar.text, i, spannableStringBuilder, 0);
                            } else if (ekcVar instanceof fkc) {
                                fkc fkcVar = (fkc) ekcVar;
                                spannableStringBuilder.append((CharSequence) fkcVar.num);
                                spannableStringBuilder.append(". ");
                                if (fkcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(fkcVar.checked)).append(" ");
                                }
                                for (int i6 = 0; i6 < fkcVar.blocks.size(); i6++) {
                                    if (i6 > 0) {
                                        spannableStringBuilder.append("  ");
                                    }
                                    d0(fkcVar.blocks.get(i6), i, spannableStringBuilder, qocVar);
                                    if (spannableStringBuilder.length() >= i) {
                                        spannableStringBuilder.delete(i, spannableStringBuilder.length());
                                        spannableStringBuilder.append("…");
                                        return;
                                    }
                                }
                            }
                            if (spannableStringBuilder.length() >= i) {
                                spannableStringBuilder.delete(i, spannableStringBuilder.length());
                                spannableStringBuilder.append("…");
                                return;
                            }
                        }
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                        spannableStringBuilder.append((CharSequence) j6(2131231587, "⊞")).append(" ");
                        TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            g0(richText, i, spannableStringBuilder, 0);
                            return;
                        } else {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131754850, null));
                            return;
                        }
                    } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                        TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                        while (true) {
                            if (i2 >= qocVar.documents.size()) {
                                break;
                            } else if (qocVar.documents.get(i2).id == pageblockaudio.audio_id) {
                                document = qocVar.documents.get(i2);
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (document != null) {
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) nm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes);
                            x0c x0cVar = (x0c) nm.W(x0c.class, document.attributes);
                            if (tL_documentAttributeAudio != null) {
                                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title) && !TextUtils.isEmpty(tL_documentAttributeAudio.performer)) {
                                    spannableStringBuilder.append((CharSequence) j6(2131231557, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.performer).append(" – ").append((CharSequence) tL_documentAttributeAudio.title);
                                    return;
                                } else if (!TextUtils.isEmpty(tL_documentAttributeAudio.title)) {
                                    spannableStringBuilder.append((CharSequence) j6(2131231557, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.title);
                                    return;
                                } else if (x0cVar != null && x0cVar.file_name != null) {
                                    spannableStringBuilder.append((CharSequence) j6(2131231557, "🎵")).append(" ").append((CharSequence) x0cVar.file_name);
                                    return;
                                } else {
                                    return;
                                }
                            } else if (x0cVar != null && x0cVar.file_name != null) {
                                spannableStringBuilder.append((CharSequence) j6(2131231557, "🎵")).append(" ").append((CharSequence) x0cVar.file_name);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
                        TLRPC.Document a0 = nm.a0(((TL_iv.pageBlockDocument) pageBlock).document_id, qocVar.documents);
                        if (a0 != null) {
                            String D = pg4.D(a0);
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) j6(2131232150, "📎")).append(" ");
                            if (TextUtils.isEmpty(D)) {
                                D = fj6.M0(2131753928, null);
                            }
                            append.append((CharSequence) D);
                            return;
                        }
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockCover) {
                        d0(((TL_iv.pageBlockCover) pageBlock).cover, i, spannableStringBuilder, qocVar);
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131753901, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131753886, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131754891, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131754851, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131743248, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                        TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                        for (int i7 = 0; i7 < pageblockbuttonrow.buttons.size(); i7++) {
                            if (i7 > 0) {
                                spannableStringBuilder.append("  ");
                            }
                            g0(pageblockbuttonrow.buttons.get(i7).text, i, spannableStringBuilder, 0);
                        }
                        return;
                    } else {
                        return;
                    }
                }
            }
            g0(pageBlock.text, i, spannableStringBuilder, 0);
            return;
        }
        g0(pageBlock.text, i, spannableStringBuilder, 1);
    }

    public static void e(boolean z, CharSequence charSequence, boolean z2, boolean z4, boolean z5) {
        if ((charSequence instanceof Spannable) && N(charSequence)) {
            try {
                nm.c((Spannable) charSequence, 1, z5, false);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            h(z, charSequence, z2, 0, 0, z4);
        }
    }

    public static SpannableStringBuilder e0(qoc qocVar) {
        return f0(qocVar, 1024);
    }

    public static long e1(TLRPC.Message message) {
        return G1(message.from_id);
    }

    public static boolean e3(int i, dc7 dc7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        hvc hvcVar;
        TLRPC.MessageMedia r1 = r1(dc7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaToDo) && (hvcVar = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) r1).todo) != null && hvcVar.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
                if (tL_messageMediaToDo.completions.get(i2).id == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                    return u0cVar.voice;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder f0(qoc qocVar, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (qocVar != null) {
            ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(qocVar.blocks);
            for (int i2 = 0; i2 < unwrap.size(); i2++) {
                TL_iv.PageBlock pageBlock = unwrap.get(i2);
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) "  ");
                }
                d0(pageBlock, i, spannableStringBuilder, qocVar);
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append((CharSequence) "…");
                    return spannableStringBuilder;
                }
            }
        }
        return spannableStringBuilder;
    }

    public static CharSequence f2(yyb yybVar) {
        String str;
        if (yybVar instanceof zyb) {
            return fj6.M0(2131754244, null);
        }
        if (yybVar instanceof bzb) {
            bzb bzbVar = (bzb) yybVar;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < bzbVar.reactions.size(); i++) {
                if (i != 0) {
                    spannableStringBuilder.append((CharSequence) " ");
                }
                TLRPC.Reaction reaction = bzbVar.reactions.get(i);
                if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    str = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
                } else if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d");
                    spannableStringBuilder2.setSpan(new nn(((TLRPC.TL_reactionCustomEmoji) reaction).document_id, (Paint.FontMetricsInt) null), 0, 1, 0);
                    str = spannableStringBuilder2;
                } else {
                    str = "";
                }
                spannableStringBuilder.append(oz3.m(str, null, false, null, 0));
            }
            return spannableStringBuilder;
        }
        return fj6.M0(2131747711, null);
    }

    public static boolean f4(TLRPC.Message message) {
        TLRPC.Photo photo;
        qoc qocVar;
        if (message != null && (qocVar = message.rich_message) != null) {
            if (X(qocVar, TL_iv.pageBlockGroup.unwrap(qocVar.blocks)) != null) {
                return true;
            }
            return false;
        } else if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            if ((s1(message).webpage.photo instanceof TLRPC.TL_photo) && !(s1(message).webpage.document instanceof TLRPC.TL_document)) {
                return true;
            }
            return false;
        } else {
            aec aecVar = message.action;
            if (aecVar != null && (photo = aecVar.photo) != null) {
                return photo instanceof TLRPC.TL_photo;
            }
            return s1(message) instanceof TLRPC.TL_messageMediaPhoto;
        }
    }

    public static boolean f5(TLRPC.Message message) {
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return e5(s1(message).webpage.document);
        }
        if (s1(message) != null && e5(s1(message).document)) {
            return true;
        }
        return false;
    }

    public static void g(int i, iic iicVar, int i2, long j, boolean z) {
        lic licVar = null;
        boolean z2 = false;
        TLRPC.ReactionCount reactionCount = null;
        for (int i3 = 0; i3 < iicVar.results.size(); i3++) {
            if (iicVar.results.get(i3).reaction instanceof TLRPC.TL_reactionPaid) {
                reactionCount = iicVar.results.get(i3);
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 >= iicVar.top_reactors.size()) {
                break;
            } else if (iicVar.top_reactors.get(i4).my) {
                licVar = iicVar.top_reactors.get(i4);
                break;
            } else {
                i4++;
            }
        }
        if (reactionCount == null && i2 > 0) {
            reactionCount = new TLRPC.TL_reactionCount();
            reactionCount.reaction = new TLRPC.TL_reactionPaid();
            iicVar.results.add(0, reactionCount);
        }
        if (reactionCount != null) {
            reactionCount.chosen = z;
            int max = Math.max(0, reactionCount.count + i2);
            reactionCount.count = max;
            if (max <= 0) {
                iicVar.results.remove(reactionCount);
            }
        }
        lic licVar2 = licVar;
        licVar2 = licVar;
        if (licVar == null && i2 > 0) {
            ?? tLObject = new TLObject();
            tLObject.my = true;
            iicVar.top_reactors.add(tLObject);
            licVar2 = tLObject;
        }
        if (licVar2 != null) {
            licVar2.count = Math.max(0, licVar2.count + i2);
            int i5 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
            if (i5 == 0) {
                z2 = true;
            }
            licVar2.anonymous = z2;
            if (j != 0 && i5 != 0) {
                licVar2.peer_id = mk7.w1(i).C1(j);
            } else {
                licVar2.peer_id = mk7.w1(i).C1(t9f.h(i).e());
            }
            if (licVar2.count <= 0) {
                iicVar.top_reactors.remove(licVar2);
            }
        }
    }

    public static void g0(TL_iv.RichText richText, int i, SpannableStringBuilder spannableStringBuilder, int i2) {
        if (richText != null) {
            int length = spannableStringBuilder.length();
            if (richText instanceof TL_iv.textPlain) {
                spannableStringBuilder.append((CharSequence) ((TL_iv.textPlain) richText).text);
            } else if (richText instanceof TL_iv.textButton) {
                g0(richText.text, i, spannableStringBuilder, i2);
            } else if (richText instanceof TL_iv.textBold) {
                g0(richText.text, i, spannableStringBuilder, i2 | 1);
            } else if (richText instanceof TL_iv.textItalic) {
                g0(richText.text, i, spannableStringBuilder, i2 | 2);
            } else if (richText instanceof TL_iv.textUnderline) {
                g0(richText.text, i, spannableStringBuilder, i2 | 16);
            } else if (richText instanceof TL_iv.textStrike) {
                g0(richText.text, i, spannableStringBuilder, i2 | 8);
            } else if (richText instanceof TL_iv.textFixed) {
                g0(richText.text, i, spannableStringBuilder, i2 | 4);
            } else if (richText instanceof TL_iv.textSpoiler) {
                g0(richText.text, i, spannableStringBuilder, i2 | 256);
            } else if (richText instanceof TL_iv.textUrl) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    ?? obj = new Object();
                    obj.a = i2;
                    spannableStringBuilder.setSpan(new x6f(richText.url, obj), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textEmail) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    ?? obj2 = new Object();
                    obj2.a = i2;
                    spannableStringBuilder.setSpan(new b7f("mailto:" + richText.email, obj2), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textMath) {
                spannableStringBuilder.append((CharSequence) j6(2131231565, "fx")).append(" ").append((CharSequence) fj6.M0(2131754859, null));
            } else if (richText instanceof TL_iv.textPhone) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i3 = kh8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i3 = h50.i("+", i3);
                    }
                    ?? obj3 = new Object();
                    obj3.a = i2;
                    spannableStringBuilder.setSpan(new z6f(h50.i("tel:", i3), (oke) obj3), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textConcat) {
                ArrayList<TL_iv.RichText> arrayList = ((TL_iv.textConcat) richText).texts;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    TL_iv.RichText richText2 = arrayList.get(i4);
                    i4++;
                    g0(richText2, i, spannableStringBuilder, i2);
                    if (spannableStringBuilder.length() >= i) {
                        spannableStringBuilder.delete(i, spannableStringBuilder.length());
                        spannableStringBuilder.append("…");
                        return;
                    }
                }
            }
            if (spannableStringBuilder.length() > length && i2 != 0) {
                ?? obj4 = new Object();
                obj4.a = i2;
                spannableStringBuilder.setSpan(new pke(obj4, 0), length, spannableStringBuilder.length(), 33);
            }
        }
    }

    public static int g1(aec aecVar) {
        return Math.round(aecVar.days / 30.0f);
    }

    public static void h(boolean r18, java.lang.CharSequence r19, boolean r20, int r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.h(boolean, java.lang.CharSequence, boolean, int, int, boolean):void");
    }

    public static long h2(int i, TLRPC.Message message, int i2) {
        long j2 = j2(i, message, uvg.a(i2, 1), uvg.a(i2, 4));
        if (j2 == 0 && uvg.a(i2, 8)) {
            return -1L;
        }
        return j2;
    }

    public static boolean h4(juc jucVar) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet;
        if (jucVar != null && (stickerSet = jucVar.set) != null && !stickerSet.emojis) {
            return false;
        }
        if (jucVar instanceof luc) {
            arrayList = ((luc) jucVar).documents;
        } else {
            arrayList = jucVar.covers;
        }
        if (jucVar != null && arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (!A3(arrayList.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h6(TLRPC.Message message) {
        int i;
        if ((message == null || message.media == null || ((!e5(J0(message)) && !w4(message)) || message.media.ttl_seconds != Integer.MAX_VALUE)) && !(s1(message) instanceof TLRPC.TL_messageMediaPaidMedia)) {
            if (message instanceof TLRPC.TL_message_secret) {
                if (((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || Z4(message)) && (i = message.ttl) > 0 && i <= 60) {
                    return true;
                }
                return false;
            } else if (((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || (s1(message) instanceof TLRPC.TL_messageMediaDocument)) && s1(message).ttl_seconds != 0) {
                return true;
            } else {
                return false;
            }
        }
        return true;
    }

    public static CharSequence i0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        yle.M();
        TextPaint textPaint = yle.m2;
        if (textPaint == null) {
            textPaint = new TextPaint(1);
            textPaint.setTypeface(nm.o());
            textPaint.setTextSize(nm.M(Math.max(16, apa.S0) - 2));
        }
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long i2(int i, TLRPC.Message message, boolean z) {
        return j2(i, message, z, false);
    }

    public static boolean i4(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        if ((tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) && tL_messages_stickerSet != null && tL_messages_stickerSet.documents != null) {
            for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                if (!A3(tL_messages_stickerSet.documents.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i5(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        jmc jmcVar;
        if (tL_messageMediaPoll != null && (jmcVar = tL_messageMediaPoll.results) != null && !jmcVar.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).voters > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence j0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, TextPaint textPaint) {
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long j2(int i, TLRPC.Message message, boolean z, boolean z2) {
        int i2;
        long e = t9f.h(i).e();
        if (z2) {
            return z1(message);
        }
        if ((message.flags & 1073741824) != 0 && gj3.n(message.peer_id) == e) {
            i2 = message.quick_reply_shortcut_id;
        } else if (!z && i >= 0 && gj3.n(message.peer_id) == e) {
            return Y1(e, message);
        } else {
            aec aecVar = message.action;
            if (aecVar instanceof qhc) {
                i2 = message.id;
            } else {
                TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                if (messageReplyHeader != null && messageReplyHeader.forum_topic) {
                    if ((message instanceof TLRPC.TL_messageService) && !(aecVar instanceof hgc)) {
                        i2 = messageReplyHeader.reply_to_msg_id;
                        if (i2 == 0) {
                            i2 = messageReplyHeader.reply_to_top_id;
                        }
                    } else {
                        i2 = messageReplyHeader.reply_to_top_id;
                        if (i2 == 0) {
                            i2 = messageReplyHeader.reply_to_msg_id;
                        }
                    }
                } else if (z) {
                    return 1L;
                } else {
                    return 0L;
                }
            }
        }
        return i2;
    }

    public static boolean j3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof y0c) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder j6(int i, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new to2(i, 0), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static CharSequence k0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, boolean z2, TextPaint textPaint) {
        if (tL_textWithEntities != null && tL_textWithEntities.text != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            b(spannableStringBuilder, tL_textWithEntities.entities, z, false, z2, false, 0);
            return Q5(oz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        return "";
    }

    public static int k1(ntb ntbVar) {
        int t2 = (int) t2(ntbVar.content);
        if (t2 == 0) {
            return (int) t2(ntbVar.thumb);
        }
        return t2;
    }

    public static int k2(TLRPC.Message message) {
        int i = !message.unread ? 1 : 0;
        if (!message.media_unread) {
            return i | 2;
        }
        return i;
    }

    public static boolean k3(TLRPC.Document document) {
        if (document != null && !document.thumbs.isEmpty()) {
            int size = document.thumbs.size();
            for (int i = 0; i < size; i++) {
                TLRPC.PhotoSize photoSize = document.thumbs.get(i);
                if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoSizeEmpty) && (!(photoSize.location instanceof TLRPC.TL_fileLocationUnavailable) || photoSize.bytes != null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean k4(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean k5(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        jmc jmcVar;
        if (tL_messageMediaPoll != null && (jmcVar = tL_messageMediaPoll.results) != null && !jmcVar.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int[] l1(ntb ntbVar) {
        int[] u2 = u2(ntbVar.content);
        if (u2 == null) {
            int[] u22 = u2(ntbVar.thumb);
            return u22 == null ? new int[]{0, 0} : u22;
        }
        return u2;
    }

    public static oac n1(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = document.attributes.get(i);
            if ((u0cVar instanceof a1c) || (u0cVar instanceof w0c)) {
                oac oacVar = u0cVar.stickerset;
                if (oacVar instanceof vac) {
                    return null;
                }
                return oacVar;
            }
        }
        return null;
    }

    public static String n2(TLObject tLObject, ArrayList arrayList, int i) {
        String str;
        String K;
        long j;
        String str2;
        long j2;
        String str3 = null;
        if (tLObject == null) {
            str2 = "";
            j2 = 0;
        } else {
            if (tLObject instanceof k2d) {
                k2d k2dVar = (k2d) tLObject;
                if (k2dVar.deleted) {
                    str = fj6.M0(2131748970, null);
                } else {
                    str = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                }
                K = faf.p(k2dVar);
                j = k2dVar.id;
            } else {
                bxb bxbVar = (bxb) tLObject;
                str = bxbVar.title;
                K = qe2.K(bxbVar, false);
                j = -bxbVar.id;
            }
            str2 = str;
            str3 = K;
            j2 = j;
        }
        if (i >= 0) {
            TLRPC.TL_messageEntityMentionName tL_messageEntityMentionName = new TLRPC.TL_messageEntityMentionName();
            tL_messageEntityMentionName.user_id = j2;
            tL_messageEntityMentionName.offset = i;
            tL_messageEntityMentionName.length = str2.length();
            arrayList.add(tL_messageEntityMentionName);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (i >= 0) {
                TLRPC.TL_messageEntityMentionName tL_messageEntityMentionName2 = new TLRPC.TL_messageEntityMentionName();
                tL_messageEntityMentionName2.user_id = j2;
                tL_messageEntityMentionName2.offset = str2.length() + i + 2;
                tL_messageEntityMentionName2.length = str3.length() + 1;
                arrayList.add(tL_messageEntityMentionName2);
            }
            return String.format("%1$s (@%2$s)", str2, str3);
        }
        return str2;
    }

    public static oac o1(TLRPC.Message message) {
        TLRPC.Document J0 = J0(message);
        if (J0 != null) {
            return n1(J0);
        }
        return null;
    }

    public static String o2(ArrayList arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < arrayList.size(); i++) {
                sb.append("@");
                sb.append((String) arrayList.get(i));
                if (i < arrayList.size() - 1) {
                    sb.append(", ");
                }
            }
            return sb.toString();
        }
        return fj6.M0(2131743076, null).toLowerCase();
    }

    public static boolean o4(TLRPC.Message message) {
        if (message != null) {
            if ((message.flags & 1073741824) != 0 || message.quick_reply_shortcut != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean p(TLRPC.Document document) {
        if ((W2(document, true) || c5(document)) && tuh.e(1)) {
            return true;
        }
        return false;
    }

    public static void p6(int i, long j, TLRPC.TL_messageMediaToDo tL_messageMediaToDo, int i2, boolean z, int i3) {
        int i4 = 0;
        while (i4 < tL_messageMediaToDo.completions.size()) {
            if (tL_messageMediaToDo.completions.get(i4).id == i2) {
                tL_messageMediaToDo.completions.remove(i4);
                if (tL_messageMediaToDo.completions.isEmpty()) {
                    tL_messageMediaToDo.flags &= -2;
                }
                i4--;
            }
            i4++;
        }
        if (z) {
            ?? tLObject = new TLObject();
            tLObject.id = i2;
            tLObject.completed_by = mk7.w1(i).C1(j);
            tLObject.date = i3;
            tL_messageMediaToDo.flags |= 1;
            tL_messageMediaToDo.completions.add(tLObject);
        }
    }

    public static boolean q3(TLRPC.Message message) {
        if (message != null) {
            if (t3(message.id) || message.ephemeralReceiverBotId != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean r(int i, boolean z, TLRPC.Message message, bxb bxbVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ukc ukcVar;
        if (message != null) {
            if (!qe2.V(bxbVar) || !(message.action instanceof uec)) {
                if (message.id >= 0) {
                    if (bxbVar == null && (ukcVar = message.peer_id) != null && ukcVar.channel_id != 0) {
                        bxbVar = mk7.w1(i).O0(Long.valueOf(message.peer_id.channel_id));
                    }
                    if (qe2.T(bxbVar)) {
                        if (z && !bxbVar.megagroup) {
                            if (!bxbVar.creator) {
                                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = bxbVar.admin_rights;
                                if (tL_chatAdminRights2 != null) {
                                    if (!tL_chatAdminRights2.delete_messages && !message.out) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            }
                        } else {
                            boolean z2 = message.out;
                            if (z2 && (message instanceof TLRPC.TL_messageService)) {
                                if (message.id == 1 || !qe2.y(13, bxbVar)) {
                                    return false;
                                }
                            } else if (!z) {
                                if (message.id != 1) {
                                    if (!bxbVar.creator && (((tL_chatAdminRights = bxbVar.admin_rights) == null || (!tL_chatAdminRights.delete_messages && (!z2 || (!bxbVar.megagroup && !tL_chatAdminRights.post_messages)))) && (!bxbVar.megagroup || !z2))) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            }
                        }
                    } else if (!z && !message.out && qe2.T(bxbVar)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static TLRPC.MessageMedia r1(dc7 dc7Var) {
        TLRPC.Message message;
        if (dc7Var != null && (message = dc7Var.k) != null) {
            TLRPC.MessageMedia messageMedia = dc7Var.a1;
            if (messageMedia != null) {
                return messageMedia;
            }
            return s1(message);
        }
        return null;
    }

    public static int r2(TLRPC.TL_document tL_document) {
        if (tL_document != null) {
            int size = tL_document.attributes.size();
            for (int i = 0; i < size; i++) {
                u0c u0cVar = tL_document.attributes.get(i);
                if (u0cVar instanceof b1c) {
                    return u0cVar.w;
                }
            }
        }
        return 0;
    }

    public static boolean r5(TLRPC.Message message) {
        if (q3(message)) {
            if (message.ephemeralReceiverBotId == -1 || message.ephemeralAnchorMsgId != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static TLRPC.MessageMedia s1(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (message.media.extended_media.get(0) instanceof xhc)) {
            return ((xhc) message.media.extended_media.get(0)).media;
        }
        return message.media;
    }

    public static boolean s3(TLRPC.Message message) {
        if (q3(message) && !r5(message)) {
            return true;
        }
        return false;
    }

    public static void s6(ArrayList arrayList, List list) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
            if (photoSize != null) {
                int size2 = list.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) list.get(i2);
                        if (!(photoSize2 instanceof TLRPC.TL_photoSizeEmpty) && !(photoSize2 instanceof TLRPC.TL_photoCachedSize) && photoSize2 != null && photoSize2.type.equals(photoSize.type)) {
                            photoSize.location = photoSize2.location;
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
    }

    public static double t2(z4d z4dVar) {
        if (z4dVar == null) {
            return 0.0d;
        }
        int size = z4dVar.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = z4dVar.attributes.get(i);
            if (u0cVar instanceof b1c) {
                return u0cVar.duration;
            }
            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                return u0cVar.duration;
            }
        }
        return 0.0d;
    }

    public static boolean t3(int i) {
        if ((i & 1879048192) == 1610612736) {
            return true;
        }
        return false;
    }

    public static void t5(TLRPC.Message message, TLRPC.Message message2) {
        if (message != null && message2 != null) {
            message2.via_bot_id = message.via_bot_id;
            message2.via_bot_name = message.via_bot_name;
            int i = message.flags & 2048;
            int i2 = message2.flags;
            if (i != 0) {
                message2.flags = i2 | 2048;
            } else {
                message2.flags = i2 & (-2049);
            }
        }
    }

    public static void t6(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, jmc jmcVar) {
        gmc gmcVar;
        ArrayList<hmc> arrayList;
        ArrayList arrayList2;
        byte[] bArr;
        ArrayList<hmc> arrayList3;
        if (tL_messageMediaPoll != null && jmcVar != null) {
            int i = jmcVar.flags & 2;
            boolean z = jmcVar.min;
            if (i != 0) {
                if (z && (arrayList3 = tL_messageMediaPoll.results.results) != null) {
                    int size = arrayList3.size();
                    arrayList2 = null;
                    bArr = null;
                    for (int i2 = 0; i2 < size; i2++) {
                        hmc hmcVar = tL_messageMediaPoll.results.results.get(i2);
                        if (hmcVar.chosen) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(hmcVar.option);
                        }
                        if (hmcVar.correct) {
                            bArr = hmcVar.option;
                        }
                    }
                } else {
                    arrayList2 = null;
                    bArr = null;
                }
                jmc jmcVar2 = tL_messageMediaPoll.results;
                ArrayList<hmc> arrayList4 = jmcVar.results;
                jmcVar2.results = arrayList4;
                if (arrayList2 != null || bArr != null) {
                    int size2 = arrayList4.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        hmc hmcVar2 = tL_messageMediaPoll.results.results.get(i3);
                        if (arrayList2 != null) {
                            int size3 = arrayList2.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size3) {
                                    break;
                                } else if (Arrays.equals(hmcVar2.option, (byte[]) arrayList2.get(i4))) {
                                    hmcVar2.chosen = true;
                                    arrayList2.remove(i4);
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList2 = null;
                            }
                        }
                        if (bArr != null && Arrays.equals(hmcVar2.option, bArr)) {
                            hmcVar2.correct = true;
                            bArr = null;
                        }
                        if (arrayList2 == null && bArr == null) {
                            break;
                        }
                    }
                }
                tL_messageMediaPoll.results.flags |= 2;
            } else if (!z && (gmcVar = tL_messageMediaPoll.poll) != null && gmcVar.hide_results_until_close && ((arrayList = jmcVar.results) == null || arrayList.isEmpty())) {
                tL_messageMediaPoll.results.results = new ArrayList<>();
                jmc jmcVar3 = tL_messageMediaPoll.results;
                jmcVar3.flags = uvg.b(jmcVar3.flags, 2, false);
            }
            if ((jmcVar.flags & 4) != 0) {
                jmc jmcVar4 = tL_messageMediaPoll.results;
                jmcVar4.total_voters = jmcVar.total_voters;
                jmcVar4.flags |= 4;
            }
            if ((jmcVar.flags & 8) != 0) {
                jmc jmcVar5 = tL_messageMediaPoll.results;
                jmcVar5.recent_voters = jmcVar.recent_voters;
                jmcVar5.flags |= 8;
            }
            if ((jmcVar.flags & 16) != 0) {
                jmc jmcVar6 = tL_messageMediaPoll.results;
                jmcVar6.solution = jmcVar.solution;
                jmcVar6.solution_entities = jmcVar.solution_entities;
                jmcVar6.flags |= 16;
            }
            if (!jmcVar.min) {
                jmc jmcVar7 = tL_messageMediaPoll.results;
                jmcVar7.has_unread_votes = jmcVar.has_unread_votes;
                jmcVar7.can_view_stats = jmcVar.can_view_stats;
            }
        }
    }

    public static String u0(TLRPC.Document document, boolean z) {
        String str;
        if (document != null && !"audio/ogg".equals(document.mime_type)) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                u0c u0cVar = document.attributes.get(i);
                if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                    if (!u0cVar.voice) {
                        String str2 = u0cVar.performer;
                        String str3 = u0cVar.title;
                        if (!TextUtils.isEmpty(str2)) {
                            for (int i2 = 0; i2 < 14; i2++) {
                                str2 = str2.replace(y3[i2], " ");
                            }
                        }
                        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
                            try {
                                StringBuilder sb = new StringBuilder();
                                sb.append("athumb://itunes.apple.com/search?term=");
                                sb.append(URLEncoder.encode(str2 + " - " + str3, "UTF-8"));
                                sb.append("&entity=song&limit=4");
                                if (z) {
                                    str = "&s=1";
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                return sb.toString();
                            } catch (Exception unused) {
                                continue;
                            }
                        } else {
                            return null;
                        }
                    } else {
                        return null;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static long u1(TLRPC.MessageMedia messageMedia) {
        TLRPC.Document document;
        d5d d5dVar;
        if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (d5dVar = messageMedia.webpage) != null) {
            document = d5dVar.document;
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            document = messageMedia.game.document;
        } else if (messageMedia != null) {
            document = messageMedia.document;
        } else {
            document = null;
        }
        if (document != null) {
            return document.size;
        }
        return 0L;
    }

    public static int[] u2(z4d z4dVar) {
        if (z4dVar == null) {
            return null;
        }
        int size = z4dVar.attributes.size();
        for (int i = 0; i < size; i++) {
            u0c u0cVar = z4dVar.attributes.get(i);
            if (u0cVar instanceof z0c) {
                return new int[]{u0cVar.w, u0cVar.h};
            }
            if (u0cVar instanceof b1c) {
                return new int[]{u0cVar.w, u0cVar.h};
            }
        }
        return null;
    }

    public static boolean v4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                u0c u0cVar = document.attributes.get(i3);
                if (u0cVar instanceof b1c) {
                    i = u0cVar.w;
                    i2 = u0cVar.h;
                    z = u0cVar.round_message;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static StaticLayout v5(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, boolean z, Layout.Alignment alignment, boolean z2) {
        if (i <= 0) {
            i = 1;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            StaticLayout.Builder alignment2 = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setLineSpacing(f2, f).setBreakStrategy(!z2 ? 1 : 0).setHyphenationFrequency(0).setAlignment(alignment);
            if (z) {
                alignment2.setIncludePad(false);
            }
            if (i2 >= 28) {
                alignment2.setUseLineSpacingFromFallbacks(false);
            }
            StaticLayout build = alignment2.build();
            for (int i3 = 0; i3 < build.getLineCount(); i3++) {
                if (build.getLineRight(i3) > i) {
                    StaticLayout.Builder alignment3 = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setLineSpacing(f2, f).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(alignment);
                    if (z) {
                        alignment3.setIncludePad(false);
                    }
                    if (Build.VERSION.SDK_INT >= 28) {
                        alignment3.setUseLineSpacingFromFallbacks(false);
                    }
                    return alignment3.build();
                }
            }
            return build;
        }
        return new StaticLayout(charSequence, textPaint, i, alignment, f, f2, false);
    }

    public static void v6(TLRPC.Message message, iic iicVar) {
        if (message != null && iicVar != null) {
            iic iicVar2 = message.reactions;
            if (iicVar2 != null) {
                int size = iicVar2.results.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    TLRPC.ReactionCount reactionCount = message.reactions.results.get(i);
                    int size2 = iicVar.results.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        TLRPC.ReactionCount reactionCount2 = iicVar.results.get(i2);
                        if (bf9.g(reactionCount.reaction, reactionCount2.reaction)) {
                            if (!z && iicVar.min && reactionCount.chosen) {
                                reactionCount2.chosen = true;
                                z = true;
                            }
                            reactionCount2.lastDrawnPosition = reactionCount.lastDrawnPosition;
                        }
                    }
                    if (reactionCount.chosen) {
                        z = true;
                    }
                }
            }
            message.reactions = iicVar;
            message.flags |= 1048576;
        }
    }

    public static long w0(TLRPC.Message message) {
        ukc ukcVar = message.peer_id;
        if (ukcVar != null) {
            return ukcVar.channel_id;
        }
        return 0L;
    }

    public static CharSequence w2() {
        if (B3 == null) {
            B3 = new SpannableStringBuilder("g");
            to2 to2Var = new to2(2131232175, 0);
            to2Var.L = 0.7f;
            to2Var.M = 0.7f;
            B3.setSpan(to2Var, 0, 1, 33);
        }
        return B3;
    }

    public static boolean w4(TLRPC.Message message) {
        if ((s1(message) instanceof TLRPC.TL_messageMediaWebPage) && s1(message).webpage != null) {
            return v4(s1(message).webpage.document);
        }
        if (s1(message) != null && v4(s1(message).document)) {
            return true;
        }
        return false;
    }

    public static StaticLayout w5(CharSequence charSequence, TextPaint textPaint, int i, float f, boolean z) {
        return v5(charSequence, textPaint, i, 1.0f, f, z, Layout.Alignment.ALIGN_NORMAL, false);
    }

    public static CharSequence x6() {
        CharSequence[] charSequenceArr = A3;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            A3 = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            to2 to2Var = new to2(2131231984, 0);
            to2Var.K = 0.9f;
            to2Var.r = 0.0f;
            to2Var.s = nm.M(1.0f);
            ((SpannableStringBuilder) A3[0]).setSpan(to2Var, 0, 1, 33);
        }
        return A3[0];
    }

    public static boolean y(TLRPC.Document document) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if ((k3(document) && (str.equalsIgnoreCase("image/png") || str.equalsIgnoreCase("image/jpg") || str.equalsIgnoreCase("image/jpeg"))) || (Build.VERSION.SDK_INT >= 26 && str.equalsIgnoreCase("image/heic"))) {
                for (int i = 0; i < document.attributes.size(); i++) {
                    u0c u0cVar = document.attributes.get(i);
                    if (u0cVar instanceof z0c) {
                        z0c z0cVar = (z0c) u0cVar;
                        if (z0cVar.w >= 6000 || z0cVar.h >= 6000) {
                            return false;
                        }
                        return true;
                    }
                }
            } else {
                boolean z = z21.a;
            }
        }
        return false;
    }

    public static long z1(TLRPC.Message message) {
        ukc ukcVar;
        if (message == null || (ukcVar = message.saved_peer_id) == null) {
            return 0L;
        }
        long j = ukcVar.chat_id;
        if (j == 0) {
            j = ukcVar.channel_id;
            if (j == 0) {
                return ukcVar.user_id;
            }
        }
        return -j;
    }

    public static boolean z3(TLRPC.Message message) {
        if ((message.flags & 4) != 0 && message.fwd_from != null) {
            return true;
        }
        return false;
    }

    public static boolean z4(TLRPC.Message message) {
        if (message instanceof TLRPC.TL_message_secret) {
            if (((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || w4(message) || Z4(message)) && s1(message).ttl_seconds != 0) {
                return true;
            }
            return false;
        } else if (message instanceof TLRPC.TL_message) {
            if (((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || (s1(message) instanceof TLRPC.TL_messageMediaDocument)) && s1(message).ttl_seconds != 0) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final int A0() {
        if (z2()) {
            return nm.M(52.0f);
        }
        return 0;
    }

    public final boolean A2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean A4() {
        int i;
        TLRPC.Message message = this.k;
        if (message.send_state != 2 || message.id >= 0) {
            if (this.r1 && message.id > 0) {
                int i2 = message.date;
                int currentTime = ConnectionsManager.getInstance(this.K1).getCurrentTime();
                if (this.k.video_processing_pending) {
                    i = 300;
                } else {
                    i = 60;
                }
                if (i2 < currentTime - i) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public boolean A5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.A5():boolean");
    }

    public final boolean B() {
        if (P2(true)) {
            return true;
        }
        TLRPC.Document I0 = I0();
        if (I0 != null && !(I0 instanceof TLRPC.TL_documentEncrypted)) {
            if (apa.w0) {
                return true;
            }
            for (int i = 0; i < I0.attributes.size(); i++) {
                u0c u0cVar = I0.attributes.get(i);
                if (u0cVar instanceof b1c) {
                    return u0cVar.supports_streaming;
                }
            }
            if (apa.x0 && "video/x-matroska".equals(I0.mime_type)) {
                return true;
            }
        }
        return false;
    }

    public final int B0() {
        if (apa.B0 && !c4() && d3()) {
            return nm.M(3.0f);
        }
        return 0;
    }

    public final java.lang.String B1(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.B1(boolean):java.lang.String");
    }

    public final boolean B2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        if (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof yhc)) {
            return false;
        }
        return true;
    }

    public final boolean B3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.B3():boolean");
    }

    public final boolean B4() {
        TLRPC.Message message = this.k;
        if (message.send_state == 1 && message.id < 0) {
            return true;
        }
        return false;
    }

    public final boolean B5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.B5():boolean");
    }

    public final boolean C() {
        if (this.k != null && !this.R2 && !this.M2 && h5()) {
            TLRPC.Message message = this.k;
            if (message.voiceTranscriptionFinal && !TextUtils.isEmpty(message.voiceTranscription)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean C2() {
        ArrayList arrayList = this.b2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean C3() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        ukc ukcVar = message.peer_id;
        bxb bxbVar = null;
        if (ukcVar != null) {
            long j = ukcVar.channel_id;
            if (j != 0) {
                bxbVar = x0(null, null, j);
            }
        }
        if (!(this.k.from_id instanceof hlc) || !qe2.T(bxbVar) || !bxbVar.megagroup) {
            return false;
        }
        return true;
    }

    public final boolean C4() {
        int i;
        bxb O0;
        Boolean bool = this.u2;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.k != null && (((i = this.D) == 1 || i == 3 || i == 9 || i == 8 || i == 5) && !this.B0 && !this.k2 && !c4())) {
            TLRPC.Message message = this.k;
            if (message.send_state == 0) {
                if (!message.restriction_reason.isEmpty()) {
                    for (int i2 = 0; i2 < this.k.restriction_reason.size(); i2++) {
                        ooc oocVar = this.k.restriction_reason.get(i2);
                        if ("sensitive".equals(oocVar.reason)) {
                            if (!"all".equals(oocVar.platform)) {
                                if ("android".equals(oocVar.platform) || "android-ios".equals(oocVar.platform) || "ios-android".equals(oocVar.platform)) {
                                    a.t();
                                    if (!z21.a()) {
                                    }
                                }
                                if ("android-all".equals(oocVar.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                if (E0(this.k) < 0 && (O0 = mk7.w1(this.K1).O0(Long.valueOf(-E0(this.k)))) != null && O0.restriction_reason != null) {
                    for (int i3 = 0; i3 < O0.restriction_reason.size(); i3++) {
                        ooc oocVar2 = O0.restriction_reason.get(i3);
                        if ("sensitive".equals(oocVar2.reason)) {
                            if (!"all".equals(oocVar2.platform)) {
                                if ("android".equals(oocVar2.platform) || "android-ios".equals(oocVar2.platform) || "ios-android".equals(oocVar2.platform)) {
                                    a.t();
                                    if (!z21.a()) {
                                    }
                                }
                                if ("android-all".equals(oocVar2.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                this.u2 = Boolean.FALSE;
            }
        }
        return false;
    }

    public final boolean C5() {
        if (!this.k2) {
            if (!B2()) {
                TLRPC.Message message = this.k;
                if (message instanceof TLRPC.TL_message_secret) {
                    int max = Math.max(message.ttl, s1(message).ttl_seconds);
                    if (max > 0) {
                        if ((((s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || Z4(this.k) || H3(this.k)) && max <= 60) || u4()) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                } else if ((message instanceof TLRPC.TL_message) && s1(message) != null && s1(this.k).ttl_seconds != 0) {
                    if ((s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument)) {
                        return true;
                    }
                    return false;
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean D() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return E((TLRPC.TL_messageMediaPoll) s1);
    }

    public final long D0() {
        return E0(this.k);
    }

    public final String D1(boolean z) {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            for (int i = 0; i < L0.attributes.size(); i++) {
                u0c u0cVar = L0.attributes.get(i);
                if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                    if (u0cVar.voice) {
                        if (!z) {
                            return null;
                        }
                        return fj6.s(this.k.date, true);
                    }
                    String str = u0cVar.title;
                    if (str != null && str.length() != 0) {
                        return str;
                    }
                    String D = pg4.D(L0);
                    if (TextUtils.isEmpty(D) && z) {
                        return fj6.M0(2131753853, null);
                    }
                    return D;
                } else if ((u0cVar instanceof b1c) && u0cVar.round_message) {
                    boolean o4 = o4(this.k);
                    TLRPC.Message message = this.k;
                    if (o4) {
                        StringBuilder sb = new StringBuilder("/");
                        String O1 = O1(message);
                        if (O1 == null) {
                            ib9 c = jb9.f(this.K1).c(N1(this.k));
                            if (c != null) {
                                O1 = c.b;
                            } else {
                                O1 = "";
                            }
                        }
                        sb.append(O1);
                        return fj6.a0(null, null, 2131752669, sb.toString());
                    }
                    return fj6.s(message.date, true);
                }
            }
            String D2 = pg4.D(L0);
            if (!TextUtils.isEmpty(D2)) {
                return D2;
            }
        }
        return fj6.M0(2131753853, null);
    }

    public final boolean D2() {
        TLRPC.Message message;
        if (!this.G0 && !this.k2 && (message = this.k) != null) {
            if (!this.P2) {
                TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
                if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                    return true;
                }
            }
            if (this.r2 != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean D3() {
        TLRPC.Message message = this.k;
        if ((message.from_id instanceof llc) && !message.post) {
            return true;
        }
        return false;
    }

    public final boolean D4() {
        TLRPC.Message message = this.k;
        if (message.send_state != 0 && message.id <= 0) {
            return false;
        }
        return true;
    }

    public boolean D5() {
        zhc zhcVar;
        if (this.D != 23 || u3()) {
            if (E0(this.k) != 489000) {
                boolean z = this.o2;
                TLRPC.Message message = this.k;
                int i = this.K1;
                if (z) {
                    if (message != null && message.fwd_from != null) {
                        long e = t9f.h(i).e();
                        long Y1 = Y1(e, this.k);
                        long n = gj3.n(this.k.fwd_from.saved_from_peer);
                        if (n >= 0) {
                            n = gj3.n(this.k.fwd_from.from_id);
                        }
                        if (n == 0) {
                            if (Y1 >= 0 && Y1 != 2666000) {
                                return true;
                            }
                            return false;
                        } else if (Y1 != n && n != e) {
                            return true;
                        } else {
                            return false;
                        }
                    }
                    return false;
                } else if (((message.flags & 4) != 0 || (r1(this) instanceof TLRPC.TL_messageMediaPaidMedia)) && (zhcVar = this.k.fwd_from) != null && !zhcVar.imported) {
                    ukc ukcVar = zhcVar.saved_from_peer;
                    if (ukcVar != null) {
                        ukc ukcVar2 = zhcVar.from_id;
                        if ((ukcVar2 instanceof hlc) && ukcVar.channel_id == ukcVar2.channel_id) {
                            return false;
                        }
                    }
                    if (t9f.h(i).e() != E0(this.k)) {
                        return true;
                    }
                    return false;
                } else {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public final Long E1() {
        iic iicVar;
        ArrayList<lic> arrayList;
        TLRPC.Message message = this.k;
        if (message == null || (iicVar = message.reactions) == null || (arrayList = iicVar.top_reactors) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            lic licVar = arrayList.get(i);
            i++;
            lic licVar2 = licVar;
            if (licVar2 != null && licVar2.my) {
                if (licVar2.anonymous) {
                    return 2666000L;
                }
                ukc ukcVar = licVar2.peer_id;
                if (ukcVar != null) {
                    return Long.valueOf(gj3.n(ukcVar));
                }
            }
        }
        return null;
    }

    public final boolean E2() {
        TLRPC.MessageMedia messageMedia;
        if ((!this.k2 && (((messageMedia = this.k.media) != null && messageMedia.spoiler) || C5())) || L3()) {
            return true;
        }
        return false;
    }

    public final boolean E3() {
        return H3(this.k);
    }

    public final boolean E4() {
        if (this.R0 != null) {
            return true;
        }
        return false;
    }

    public boolean E5() {
        TLRPC.Message message;
        zhc zhcVar;
        if (!this.k2 && !this.Y2 && E0(this.k) != 489000) {
            boolean z = this.o2;
            int i = this.K1;
            if (z) {
                long j = t9f.h(i).n;
                long Y1 = Y1(j, this.k);
                if (Y1 != j && Y1 != 2666000 && (message = this.k) != null && (zhcVar = message.fwd_from) != null) {
                    if (zhcVar.from_id != null || zhcVar.saved_from_id != null) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (this.D != 27 && !E4() && !this.D2 && !this.t1 && !this.r1 && this.T == 0) {
                if (this.q2 != 2) {
                    TLRPC.Message message2 = this.k;
                    if (!message2.noforwards) {
                        if (message2.fwd_from != null && !c4()) {
                            TLRPC.Message message3 = this.k;
                            if (message3.fwd_from.saved_from_peer != null && E0(message3) == t9f.h(i).e()) {
                                return true;
                            }
                        }
                        int i2 = this.D;
                        if (i2 != 13 && i2 != 15 && i2 != 19) {
                            zhc zhcVar2 = this.k.fwd_from;
                            if (zhcVar2 == null || !(zhcVar2.from_id instanceof hlc) || c4()) {
                                if (D3()) {
                                    k2d b2 = mk7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
                                    if (b2 == null || !b2.bot || (!"reviews_bot".equals(faf.p(b2)) && !"ReviewInsightsBot".equals(faf.p(b2)))) {
                                        if (!(s1(this.k) instanceof TLRPC.TL_messageMediaEmpty) && s1(this.k) != null) {
                                            if (!(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || (s1(this.k).webpage instanceof e5d)) {
                                                if (b2 == null || !b2.bot || A2()) {
                                                    if (!b4()) {
                                                        if (!(s1(this.k) instanceof TLRPC.TL_messageMediaGame)) {
                                                            if ((!(s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) || A2()) && !(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage)) {
                                                                ukc ukcVar = this.k.peer_id;
                                                                bxb bxbVar = null;
                                                                if (ukcVar != null) {
                                                                    long j2 = ukcVar.channel_id;
                                                                    if (j2 != 0) {
                                                                        bxbVar = x0(null, null, j2);
                                                                    }
                                                                }
                                                                if (qe2.T(bxbVar) && bxbVar.megagroup && qe2.t0(bxbVar) && !(s1(this.k) instanceof TLRPC.TL_messageMediaContact) && !(s1(this.k) instanceof TLRPC.TL_messageMediaGeo)) {
                                                                    return true;
                                                                }
                                                                return false;
                                                            }
                                                            return true;
                                                        }
                                                        return true;
                                                    }
                                                    return false;
                                                }
                                                return true;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return true;
                                }
                                TLRPC.Message message4 = this.k;
                                if ((message4.from_id instanceof hlc) || message4.post) {
                                    if (!(s1(message4) instanceof TLRPC.TL_messageMediaWebPage) || c4()) {
                                        if (!N4()) {
                                            TLRPC.Message message5 = this.k;
                                            if (message5.peer_id.channel_id != 0) {
                                                if (message5.via_bot_id != 0 || message5.reply_to != null) {
                                                    int i3 = this.D;
                                                    if (i3 != 13 && i3 != 15) {
                                                        return true;
                                                    }
                                                    return false;
                                                }
                                                return true;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return true;
                                }
                                return false;
                            }
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean F() {
        int i;
        if (this.k.action == null) {
            if (!I2()) {
                dc7 dc7Var = this.C;
                if (dc7Var == null || dc7Var.k.replies == null) {
                    TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
                    if (messageReplyHeader != null) {
                        i = messageReplyHeader.reply_to_top_id;
                    } else {
                        i = 0;
                    }
                    if (i != 0) {
                        return true;
                    }
                } else {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public final String F0() {
        if (!h3()) {
            return null;
        }
        TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) s1(this.k);
        if (TextUtils.isEmpty(tL_messageMediaDice.emoticon)) {
            return "🎲";
        }
        return tL_messageMediaDice.emoticon.replace("️", "");
    }

    public final int F1() {
        int i;
        int M;
        int i2;
        if (this.t1 && (i2 = this.e2) > 0) {
            return i2;
        }
        if (nm.S1()) {
            if (this.D == 36) {
                Point point = nm.q;
                i = point.x;
                if (!nm.E) {
                    if (!nm.R1() || i > point.y) {
                        M = nm.o1(i, 0, 0);
                    } else {
                        return i;
                    }
                } else {
                    return i;
                }
            } else {
                return nm.S0();
            }
        } else {
            Point point2 = nm.q;
            i = point2.x;
            if (i > point2.y) {
                M = nm.M(50.0f);
            } else {
                return i;
            }
        }
        return i - M;
    }

    public final boolean F2() {
        TLRPC.Message message = this.k;
        if (message != null && message.entities != null) {
            for (int i = 0; i < this.k.entities.size(); i++) {
                if (!(this.k.entities.get(i) instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean F4() {
        TLRPC.Message message = this.k;
        if (message != null) {
            aec aecVar = message.action;
            if ((aecVar instanceof ugc) || (aecVar instanceof ygc)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean F5() {
        long E0 = E0(this.k);
        int i = this.K1;
        if (qe2.o0(i, E0) && d1() != t9f.h(i).e() && !c4()) {
            return true;
        }
        return false;
    }

    public final int G0() {
        if (s1(this.k) instanceof TLRPC.TL_messageMediaDice) {
            return ((TLRPC.TL_messageMediaDice) s1(this.k)).value;
        }
        return -1;
    }

    public final boolean G2(af9 af9Var) {
        if (H2() && af9Var != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (af9Var.f(this.k.reactions.results.get(i).reaction)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean G4() {
        int i = this.D;
        if (i != 1000) {
            if (i != 13) {
                return false;
            }
            return true;
        }
        TLRPC.Document L0 = L0();
        if (!H4(L0) && !b5(L0)) {
            return false;
        }
        return true;
    }

    public final void H() {
        nn[] nnVarArr;
        int i;
        this.n = null;
        this.o = null;
        if (this.P1 == 1 && !(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && !(s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && ((s1(this.k) instanceof TLRPC.TL_messageMediaEmpty) || s1(this.k) == null)) {
            TLRPC.Message message = this.k;
            if (message.grouped_id == 0) {
                boolean isEmpty = message.entities.isEmpty();
                int i2 = this.K1;
                if (isEmpty) {
                    String str = this.v;
                    int indexOf = TextUtils.indexOf(str, "🏻");
                    if (indexOf >= 0) {
                        this.u = "_c1";
                        str = str.subSequence(0, indexOf);
                    } else {
                        indexOf = TextUtils.indexOf(str, "🏼");
                        if (indexOf >= 0) {
                            this.u = "_c2";
                            str = str.subSequence(0, indexOf);
                        } else {
                            indexOf = TextUtils.indexOf(str, "🏽");
                            if (indexOf >= 0) {
                                this.u = "_c3";
                                str = str.subSequence(0, indexOf);
                            } else {
                                indexOf = TextUtils.indexOf(str, "🏾");
                                if (indexOf >= 0) {
                                    this.u = "_c4";
                                    str = str.subSequence(0, indexOf);
                                } else {
                                    indexOf = TextUtils.indexOf(str, "🏿");
                                    if (indexOf >= 0) {
                                        this.u = "_c5";
                                        str = str.subSequence(0, indexOf);
                                    } else {
                                        this.u = "";
                                    }
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(this.u) && (i = indexOf + 2) < this.v.length()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str.toString());
                        CharSequence charSequence = this.v;
                        sb.append(charSequence.subSequence(i, charSequence.length()).toString());
                        str = sb.toString();
                    }
                    if (TextUtils.isEmpty(this.u) || g14.k.contains(str.toString())) {
                        this.n = zz6.e0(i2).W(str);
                    }
                } else if (this.k.entities.size() == 1 && (this.k.entities.get(0) instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                    try {
                        Long valueOf = Long.valueOf(((TLRPC.TL_messageEntityCustomEmoji) this.k.entities.get(0)).document_id);
                        this.o = valueOf;
                        TLRPC.Document e = cn.e(i2, valueOf.longValue());
                        this.n = e;
                        if (e == null) {
                            CharSequence charSequence2 = this.v;
                            if ((charSequence2 instanceof Spanned) && (nnVarArr = (nn[]) ((Spanned) charSequence2).getSpans(0, charSequence2.length(), nn.class)) != null && nnVarArr.length == 1) {
                                this.n = nnVarArr[0].document;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (this.n == null && this.o == null) {
            o0(null);
        } else if (G4()) {
            this.D = 13;
        } else if (V2()) {
            this.D = 15;
        } else {
            this.D = 1000;
        }
    }

    public defpackage.qoc H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.H0():qoc");
    }

    public final boolean H2() {
        iic iicVar = this.k.reactions;
        if (iicVar != null && !iicVar.results.isEmpty()) {
            return true;
        }
        return false;
    }

    public final ne7 H5() {
        TLRPC.Message message;
        dc7 dc7Var = this.C;
        if (dc7Var != null && (message = dc7Var.k) != null) {
            zuc zucVar = message.suggested_post;
            if (zucVar != null) {
                return ne7.b(zucVar);
            }
            aec aecVar = message.action;
            if (aecVar instanceof lhc) {
                lhc lhcVar = (lhc) aecVar;
                return new ne7(uk.m(lhcVar.price), lhcVar.schedule_date);
            }
        }
        return null;
    }

    public final void I(int[] iArr) {
        Integer valueOf;
        int length;
        int length2;
        int length3;
        int length4;
        int length5;
        boolean z;
        boolean z2;
        TextPaint textPaint;
        if (iArr == null) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(iArr[0]);
        }
        int i = -1;
        if (valueOf != null && valueOf.intValue() >= 1 && this.k != null && !F2()) {
            CharSequence charSequence = this.v;
            lz3[] lz3VarArr = (lz3[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), lz3.class);
            CharSequence charSequence2 = this.v;
            nn[] nnVarArr = (nn[]) ((Spannable) charSequence2).getSpans(0, charSequence2.length(), nn.class);
            int intValue = valueOf.intValue();
            if (lz3VarArr == null) {
                length = 0;
            } else {
                length = lz3VarArr.length;
            }
            if (nnVarArr == null) {
                length2 = 0;
            } else {
                length2 = nnVarArr.length;
            }
            this.P1 = Math.max(intValue, length + length2);
            if (nnVarArr == null) {
                length3 = 0;
            } else {
                length3 = nnVarArr.length;
            }
            this.R1 = length3;
            this.Q1 = 0;
            if (nnVarArr != null) {
                for (nn nnVar : nnVarArr) {
                    if (!nnVar.standard) {
                        this.Q1++;
                    }
                }
            }
            int i2 = this.P1;
            if (lz3VarArr == null) {
                length4 = 0;
            } else {
                length4 = lz3VarArr.length;
            }
            int i3 = i2 - length4;
            if (nnVarArr == null) {
                length5 = 0;
            } else {
                length5 = nnVarArr.length;
            }
            if (i3 - length5 > 0) {
                z = true;
            } else {
                z = false;
            }
            this.O1 = z;
            if (i2 != 0 && !z) {
                int i4 = this.Q1;
                if (i2 == i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i5 = 2;
                switch (Math.max(i2, i4)) {
                    case 0:
                    case 1:
                    case 2:
                        TextPaint[] textPaintArr = yle.s2;
                        if (z2) {
                            textPaint = textPaintArr[0];
                        } else {
                            textPaint = textPaintArr[2];
                        }
                        i5 = 1;
                        break;
                    case 3:
                        TextPaint[] textPaintArr2 = yle.s2;
                        if (z2) {
                            textPaint = textPaintArr2[1];
                        } else {
                            textPaint = textPaintArr2[3];
                        }
                        i5 = 1;
                        break;
                    case 4:
                        TextPaint[] textPaintArr3 = yle.s2;
                        if (z2) {
                            textPaint = textPaintArr3[2];
                        } else {
                            textPaint = textPaintArr3[4];
                        }
                        i5 = 1;
                        break;
                    case 5:
                        TextPaint[] textPaintArr4 = yle.s2;
                        if (z2) {
                            textPaint = textPaintArr4[3];
                            break;
                        } else {
                            textPaint = textPaintArr4[5];
                            break;
                        }
                    case 6:
                        TextPaint[] textPaintArr5 = yle.s2;
                        if (z2) {
                            textPaint = textPaintArr5[4];
                            break;
                        } else {
                            textPaint = textPaintArr5[5];
                            break;
                        }
                    default:
                        if (this.P1 > 9) {
                            i = 0;
                        }
                        textPaint = yle.s2[5];
                        i5 = i;
                        break;
                }
                int textSize = (int) (textPaint.getTextSize() + nm.M(4.0f));
                if (lz3VarArr != null && lz3VarArr.length > 0) {
                    for (lz3 lz3Var : lz3VarArr) {
                        lz3Var.a = textPaint.getFontMetricsInt();
                        lz3Var.c = textSize;
                    }
                }
                if (nnVarArr != null && nnVarArr.length > 0) {
                    for (int i6 = 0; i6 < nnVarArr.length; i6++) {
                        nnVarArr[i6].replaceFontMetrics(textPaint.getFontMetricsInt(), textSize, i5);
                        nnVarArr[i6].full = true;
                    }
                    return;
                }
                return;
            } else if (nnVarArr != null && nnVarArr.length > 0) {
                for (int i7 = 0; i7 < nnVarArr.length; i7++) {
                    nnVarArr[i7].replaceFontMetrics(yle.i2.getFontMetricsInt(), (int) (yle.i2.getTextSize() + nm.M(4.0f)), -1);
                    nnVarArr[i7].full = false;
                }
                return;
            } else {
                return;
            }
        }
        CharSequence charSequence3 = this.v;
        nn[] nnVarArr2 = (nn[]) ((Spannable) charSequence3).getSpans(0, charSequence3.length(), nn.class);
        if (nnVarArr2 != null && nnVarArr2.length > 0) {
            this.R1 = nnVarArr2.length;
            for (int i8 = 0; i8 < nnVarArr2.length; i8++) {
                nnVarArr2[i8].replaceFontMetrics(yle.i2.getFontMetricsInt(), (int) (yle.i2.getTextSize() + nm.M(4.0f)), -1);
                nnVarArr2[i8].full = false;
            }
            return;
        }
        this.R1 = 0;
    }

    public final TLRPC.Document I0() {
        xff xffVar;
        TLRPC.Document document = this.n;
        if (document != null) {
            return document;
        }
        if (P2(true) && (xffVar = this.p3) != null) {
            return xffVar.g;
        }
        return J0(this.k);
    }

    public final long I1() {
        if (this.D != 17) {
            return 0L;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return 0L;
        }
        return ((TLRPC.TL_messageMediaPoll) s1).poll.id;
    }

    public final boolean I2() {
        nic nicVar = this.k.replies;
        if (nicVar != null && nicVar.replies > 0) {
            return true;
        }
        return false;
    }

    public final boolean I3() {
        if (this.D == 26) {
            return true;
        }
        return false;
    }

    public final boolean J() {
        CharSequence charSequence;
        k2d k2dVar;
        TextPaint textPaint;
        int[] iArr;
        int F1;
        float f;
        int M;
        int i = this.D;
        if ((i == 0 || i == 19 || i == 36) && this.k.peer_id != null && (charSequence = this.v) != null && (charSequence.length() != 0 || this.Z1)) {
            if (this.S1) {
                if (nm.S1() && this.T != 0) {
                    F1 = nm.M(530.0f);
                } else {
                    F1 = F1();
                }
                TextPaint textPaint2 = yle.i2;
                if (textPaint2 != null) {
                    f = textPaint2.getTextSize();
                } else {
                    f = 0.0f;
                }
                if (this.D == 36) {
                    M = 0;
                } else {
                    M = nm.M(52.0f);
                }
                if (Math.abs(this.T1 - F1) > M || this.U1 != nm.p || this.X1 != f || this.V1 != apa.B0 || this.W1 != A0()) {
                    this.S1 = false;
                }
            }
            if (!this.S1) {
                this.S1 = true;
                if (D3()) {
                    k2dVar = mk7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id));
                } else {
                    k2dVar = null;
                }
                if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                    textPaint = yle.r2;
                } else {
                    textPaint = yle.i2;
                }
                if (i()) {
                    iArr = new int[1];
                } else {
                    iArr = null;
                }
                CharSequence m = oz3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
                this.v = m;
                Spannable P5 = P5(m, textPaint.getFontMetricsInt());
                this.v = P5;
                if (iArr != null && iArr[0] > 1) {
                    S5(P5, iArr);
                }
                I(iArr);
                H();
                b6();
                o0(k2dVar);
                if (this.z != null) {
                    this.z = null;
                    l0();
                }
                return true;
            }
        }
        return false;
    }

    public final boolean J2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        if (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof xhc)) {
            return false;
        }
        return true;
    }

    public final boolean J3() {
        if (!I3() && !K3()) {
            return false;
        }
        return true;
    }

    public final void K() {
        L(true);
    }

    public final boolean K3() {
        if (this.D == 28) {
            return true;
        }
        return false;
    }

    public final boolean K4() {
        if (this.l != null) {
            return true;
        }
        return false;
    }

    public final void L(boolean z) {
        int i;
        xff xffVar;
        File P;
        boolean z2;
        this.y0 = false;
        this.z0 = false;
        int i2 = this.D;
        int i3 = this.K1;
        if (i2 == 20) {
            yhc yhcVar = (yhc) this.k.media.extended_media.get(0);
            if (yhcVar.thumb != null) {
                pg4.I(i3);
                File M = pg4.M(yhcVar.thumb, null, z, true);
                if (!this.z0) {
                    if (!ch4.e(M) && !(yhcVar.thumb instanceof TLRPC.TL_photoStrippedSize)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    this.z0 = z2;
                }
            }
        } else if (i2 == 1 && pg4.y(this.p0, nm.b1(true), false, null, false) != null) {
            pg4.I(i3);
            File P2 = pg4.P(this.k, false, z);
            if (C5()) {
                this.z0 = ch4.e(new File(P2.getAbsolutePath() + ".enc"));
            }
            if (!this.z0) {
                this.z0 = ch4.e(P2);
            }
        }
        if ((!this.z0 && this.D == 8) || (i = this.D) == 3 || i == 9 || i == 2 || i == 14 || i == 5) {
            String str = this.k.attachPath;
            if (str != null && str.length() > 0) {
                this.y0 = ch4.e(new File(this.k.attachPath));
            }
            if (!this.y0) {
                if (this.D == 3 && C5() && R3() && L0() != null) {
                    pg4.I(i3);
                    P = pg4.M(L0(), null, true, z);
                } else {
                    pg4.I(i3);
                    P = pg4.P(this.k, false, z);
                }
                if ((this.D == 3 && C5()) || g5() || t4()) {
                    this.z0 = ch4.e(new File(P.getAbsolutePath() + ".enc"));
                }
                if (!this.z0) {
                    this.z0 = ch4.e(P);
                }
            }
        }
        if (!this.z0) {
            TLRPC.Document L0 = L0();
            if (L0 != null) {
                if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage != null && "telegram_background".equals(s1(this.k).webpage.type)) {
                    pg4.I(i3);
                    this.z0 = ch4.e(pg4.M(L0, null, true, z));
                } else {
                    pg4.I(i3);
                    this.z0 = ch4.e(pg4.M(L0, null, false, z));
                }
            } else {
                int i4 = this.D;
                if (i4 == 0) {
                    TLRPC.PhotoSize y = pg4.y(this.p0, nm.b1(false), false, null, false);
                    if (y != null) {
                        pg4.I(i3);
                        this.z0 = ch4.e(pg4.M(y, null, true, z));
                    } else {
                        return;
                    }
                } else if (i4 == 11) {
                    TLRPC.Photo photo = this.k.action.photo;
                    if (photo != null && !photo.video_sizes.isEmpty()) {
                        pg4.I(i3);
                        this.z0 = ch4.e(pg4.M(photo.video_sizes.get(0), null, true, z));
                    } else {
                        return;
                    }
                }
            }
        }
        u6(z);
        if (!this.z0 && Boolean.TRUE.equals(this.m3) && (xffVar = this.p3) != null) {
            this.z0 = xffVar.b();
        }
    }

    public final TLRPC.Document L0() {
        TLRPC.Document document = this.n;
        if (document != null) {
            return document;
        }
        return J0(this.k);
    }

    public float L1() {
        return 0.0f;
    }

    public final boolean L2() {
        int i;
        if (h1() != 0) {
            ArrayList arrayList = this.p0;
            if ((arrayList != null && !arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || W3() || i3()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean L3() {
        if (C4() && !mk7.w1(this.K1).l5()) {
            return true;
        }
        return false;
    }

    public final boolean L4() {
        TLRPC.Message message = this.k;
        if (message != null && (message.media instanceof TLRPC.TL_messageMediaStory)) {
            return true;
        }
        return false;
    }

    public final String M0() {
        return pg4.D(L0());
    }

    public final boolean M2() {
        int i;
        if (h1() != 0) {
            ArrayList arrayList = this.p0;
            if ((arrayList != null && !arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || i == 14 || i == 9) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean M3() {
        zhc zhcVar = this.k.fwd_from;
        if (zhcVar != null && zhcVar.imported) {
            return true;
        }
        return false;
    }

    public final boolean M4() {
        if (this.D == 24 && !u3()) {
            return true;
        }
        return false;
    }

    public final boolean M5() {
        if (!g5() && I0() != null && ow9.i.contains(I0().mime_type) && I0().size < (mk7.w1(this.K1).r4.j1.f() << 1)) {
            for (int i = 0; i < I0().attributes.size(); i++) {
                u0c u0cVar = I0().attributes.get(i);
                if ((u0cVar instanceof TLRPC.TL_documentAttributeAudio) && u0cVar.duration < 5.0d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N2() {
        dc7 dc7Var;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.Message message = this.k;
        if ((message == null || (messageReplyHeader = message.reply_to) == null || !messageReplyHeader.forum_topic || messageReplyHeader.reply_to_msg_id != messageReplyHeader.reply_to_top_id) && (dc7Var = this.C) != null) {
            TLRPC.Message message2 = dc7Var.k;
            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                aec aecVar = message2.action;
                if (!(aecVar instanceof qfc) && !(aecVar instanceof qhc)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
    }

    public final boolean N4() {
        if (this.g) {
            return true;
        }
        Boolean bool = this.h;
        if (bool != null) {
            return bool.booleanValue();
        }
        ukc ukcVar = this.k.peer_id;
        if (ukcVar != null) {
            long j = ukcVar.channel_id;
            if (j != 0) {
                bxb x0 = x0(null, null, j);
                if (x0 == null) {
                    return false;
                }
                boolean z = x0.megagroup;
                this.h = Boolean.valueOf(z);
                return z;
            }
        }
        this.h = Boolean.FALSE;
        return false;
    }

    public final void O(dc7 dc7Var) {
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.ReactionCount> arrayList2;
        iic iicVar;
        this.m1 = dc7Var.m1;
        TLRPC.Message message = this.k;
        message.premiumEffectWasPlayed = dc7Var.k.premiumEffectWasPlayed;
        this.R = dc7Var.R;
        this.Y1 = dc7Var.Y1;
        iic iicVar2 = message.reactions;
        int i = 0;
        if (iicVar2 != null && (arrayList2 = iicVar2.results) != null && !arrayList2.isEmpty() && (iicVar = dc7Var.k.reactions) != null && iicVar.results != null) {
            for (int i2 = 0; i2 < this.k.reactions.results.size(); i2++) {
                TLRPC.ReactionCount reactionCount = this.k.reactions.results.get(i2);
                for (int i3 = 0; i3 < dc7Var.k.reactions.results.size(); i3++) {
                    TLRPC.ReactionCount reactionCount2 = dc7Var.k.reactions.results.get(i3);
                    if (bf9.g(reactionCount.reaction, reactionCount2.reaction)) {
                        reactionCount.lastDrawnPosition = reactionCount2.lastDrawnPosition;
                    }
                }
            }
        }
        boolean z = dc7Var.N0;
        this.N0 = z;
        TLRPC.Message message2 = this.k;
        TLRPC.Message message3 = dc7Var.k;
        message2.replyStory = message3.replyStory;
        TLRPC.MessageMedia messageMedia2 = message2.media;
        if (messageMedia2 != null && (messageMedia = message3.media) != null) {
            messageMedia2.storyItem = messageMedia.storyItem;
        }
        if (z && (arrayList = this.C2) != null) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((zb7) obj).y.clear();
            }
        }
    }

    public final boolean O2() {
        return P2(true);
    }

    public final boolean O3() {
        d5d d5dVar;
        String str = null;
        if (!this.G0 && !this.P2 && (s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (s1(this.k).webpage instanceof e5d)) {
            d5dVar = s1(this.k).webpage;
        } else {
            d5dVar = null;
        }
        if (d5dVar != null) {
            str = d5dVar.type;
        }
        if (d5dVar == null || !TextUtils.isEmpty(d5dVar.description) || !TextUtils.isEmpty(d5dVar.title)) {
            if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_chat".equals(str)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void P(int i, lub lubVar, ArrayList arrayList, HashMap hashMap, boolean z) {
        String str = this.W;
        if (((ArrayList) hashMap.get(str)) == null) {
            hashMap.put(str, new ArrayList());
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = fj6.u(lubVar.date, false);
            tL_message.id = 0;
            tL_message.date = lubVar.date;
            dc7 dc7Var = new dc7(i, tL_message, false, false);
            dc7Var.D = 10;
            dc7Var.U = vb2.b;
            dc7Var.l0 = true;
            if (z) {
                arrayList.add(0, dc7Var);
            } else {
                arrayList.add(dc7Var);
            }
        }
    }

    public final double P0() {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        double d = this.k0;
        if (d > 0.0d) {
            return d;
        }
        TLRPC.Document L0 = L0();
        if (L0 == null && this.D == 23 && (storyItem = s1(this.k).storyItem) != null && (messageMedia = storyItem.media) != null) {
            L0 = messageMedia.document;
        }
        if (L0 == null) {
            return 0.0d;
        }
        int i = this.j0;
        if (i > 0) {
            return i;
        }
        for (int i2 = 0; i2 < L0.attributes.size(); i2++) {
            u0c u0cVar = L0.attributes.get(i2);
            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                double d2 = u0cVar.duration;
                this.k0 = d2;
                return d2;
            } else if (u0cVar instanceof b1c) {
                double d3 = u0cVar.duration;
                this.k0 = d3;
                return d3;
            }
        }
        return this.j0;
    }

    public final cic P1() {
        ArrayList<cic> arrayList;
        iic iicVar = this.k.reactions;
        if (iicVar != null && (arrayList = iicVar.recent_reactions) != null && !arrayList.isEmpty()) {
            return this.k.reactions.recent_reactions.get(0);
        }
        return null;
    }

    public final boolean P2(boolean z) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.MessageMedia messageMedia2;
        ArrayList X;
        if (this.m3 == null) {
            try {
                TLRPC.Message message = this.k;
                boolean z2 = false;
                if (message != null && (messageMedia = message.media) != null && messageMedia.document != null && !messageMedia.alt_documents.isEmpty()) {
                    int i = this.K1;
                    TLRPC.Message message2 = this.k;
                    if (message2 != null) {
                        messageMedia2 = message2.media;
                    } else {
                        messageMedia2 = null;
                    }
                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                        int i2 = yff.s0;
                        X = new ArrayList();
                    } else {
                        X = yff.X(i, messageMedia2.document, messageMedia2.alt_documents, 0, z);
                    }
                    this.n3 = X;
                    if (X.size() > 1) {
                        z2 = true;
                    }
                    this.m3 = Boolean.valueOf(z2);
                    this.p3 = yff.a0(this.n3);
                    this.q3 = yff.b0(this.n3);
                    this.r3 = yff.O(this.n3);
                } else {
                    this.m3 = Boolean.FALSE;
                    return false;
                }
            } catch (Exception e) {
                ug4.g(e, true);
                this.m3 = Boolean.FALSE;
            }
        }
        return this.m3.booleanValue();
    }

    public final boolean P3(long j) {
        nic nicVar = this.k.replies;
        if (nicVar != null) {
            if (j == 0 || nicVar.channel_id == j) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Spannable P5(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        return Q5(charSequence, S0(), fontMetricsInt, false);
    }

    public final void Q(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.Q(boolean):void");
    }

    public final ksb Q0() {
        TLRPC.Message message = this.k;
        if (message != null && (message.flags2 & 4) != 0) {
            return mk7.w1(this.K1).b1(this.k.effect);
        }
        return null;
    }

    public final int Q1() {
        TLRPC.Message message = this.k;
        int i = message.realId;
        if (i != 0) {
            return i;
        }
        return message.id;
    }

    public final boolean Q2() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return i5((TLRPC.TL_messageMediaPoll) s1);
    }

    public final boolean Q3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaGeoLive;
    }

    public final boolean Q4() {
        if (this.D == 17 && (s1(this.k) instanceof TLRPC.TL_messageMediaToDo)) {
            return true;
        }
        return false;
    }

    public final void R() {
        if (this.p0 != null) {
            if ((apa.o() == 2 || B2()) && this.I1 == null) {
                try {
                    String str = "b";
                    if (u4()) {
                        str = "br";
                    }
                    int size = this.p0.size();
                    for (int i = 0; i < size; i++) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            this.I1 = new BitmapDrawable(a.b.getResources(), zt5.B(str, photoSize.bytes));
                            return;
                        }
                    }
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
        }
    }

    public final long R0() {
        TLRPC.Message message = this.k;
        if (message != null && (message.flags2 & 4) != 0) {
            return message.effect;
        }
        return 0L;
    }

    public final int R1() {
        nic nicVar = this.k.replies;
        if (nicVar != null) {
            return nicVar.replies;
        }
        return 0;
    }

    public final boolean R2() {
        if (S2() && T2(I0())) {
            return true;
        }
        return false;
    }

    public final boolean R3() {
        TLRPC.MessageMedia r1 = r1(this);
        if (r1 != null && r1.live_photo) {
            return true;
        }
        return false;
    }

    public final ArrayList S0() {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message = this.k;
        if (message != null) {
            boolean z = this.N2;
            boolean z2 = this.M2;
            if (z) {
                if (z2 && (tL_textWithEntities = message.translatedSummaryText) != null) {
                    return tL_textWithEntities.entities;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities2 = message.summaryText;
                if (tL_textWithEntities2 != null) {
                    return tL_textWithEntities2.entities;
                }
                return null;
            } else if (z2) {
                if (message.voiceTranscriptionOpen) {
                    TLRPC.TL_textWithEntities tL_textWithEntities3 = message.translatedVoiceTranscription;
                    if (tL_textWithEntities3 != null) {
                        return tL_textWithEntities3.entities;
                    }
                    return null;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities4 = message.translatedText;
                if (tL_textWithEntities4 != null) {
                    return tL_textWithEntities4.entities;
                }
                return null;
            } else {
                return message.entities;
            }
        }
        return null;
    }

    public final int S1() {
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null) {
            return messageReplyHeader.reply_to_msg_id;
        }
        return 0;
    }

    public final boolean S2() {
        if (this.n == null && this.o == null) {
            return false;
        }
        return true;
    }

    public final boolean S4() {
        if (C() && !this.k.voiceTranscriptionExpanded) {
            return true;
        }
        return false;
    }

    public final void S5(Spannable spannable, int[] iArr) {
        int length;
        boolean z;
        CharSequence charSequence;
        if (nu8.B(spannable)) {
            Object[] objArr = (lz3[]) spannable.getSpans(0, spannable.length(), lz3.class);
            nn[] nnVarArr = (nn[]) spannable.getSpans(0, spannable.length(), nn.class);
            if (objArr != null) {
                int length2 = iArr[0] - objArr.length;
                if (nnVarArr == null) {
                    length = 0;
                } else {
                    length = nnVarArr.length;
                }
                if (length2 - length <= 0) {
                    for (int i = 0; i < objArr.length; i++) {
                        String str = objArr[i].d;
                        if (oz3.b(str)) {
                            z = true;
                            charSequence = str.subSequence(0, str.length() - 2);
                        } else {
                            z = false;
                            charSequence = str;
                        }
                        TLRPC.Document W = zz6.e0(this.K1).W(charSequence);
                        if (W != null) {
                            int spanStart = spannable.getSpanStart(objArr[i]);
                            int spanEnd = spannable.getSpanEnd(objArr[i]);
                            spannable.removeSpan(objArr[i]);
                            nn nnVar = new nn(W, objArr[i].a);
                            nnVar.standard = true;
                            nnVar.invert = z;
                            spannable.setSpan(nnVar, spanStart, spanEnd, 33);
                        }
                    }
                }
            }
        }
    }

    public final int T0() {
        if (q3(this.k)) {
            return T(this.k.id);
        }
        return 0;
    }

    public final CharSequence T1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z;
        CharSequence J5;
        TLRPC.Message message = this.k;
        if (message == null) {
            return "";
        }
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        int i = this.K1;
        if (messageReplyHeader == null) {
            boolean y = gj3.y(E0(message));
            TLRPC.Message message2 = this.k;
            if (y) {
                J5 = I5(i, E0(message2));
                charSequence2 = J5;
                charSequence = null;
            } else {
                charSequence = I5(i, E0(message2));
                charSequence2 = null;
            }
        } else {
            if (messageReplyHeader.reply_from != null) {
                ukc ukcVar = messageReplyHeader.reply_to_peer_id;
                if (ukcVar != null && gj3.n(ukcVar) == E0(this.k)) {
                    z = false;
                } else {
                    z = true;
                }
                zhc zhcVar = this.k.reply_to.reply_from;
                ukc ukcVar2 = zhcVar.from_id;
                if (ukcVar2 != null) {
                    if (ukcVar2 instanceof llc) {
                        charSequence = J5(i, ukcVar2, z);
                        charSequence2 = null;
                    } else {
                        J5 = J5(i, ukcVar2, z);
                        charSequence2 = J5;
                        charSequence = null;
                    }
                } else {
                    ukc ukcVar3 = zhcVar.saved_from_peer;
                    if (ukcVar3 != null) {
                        if (ukcVar3 instanceof llc) {
                            charSequence = J5(i, ukcVar3, z);
                        } else {
                            J5 = J5(i, ukcVar3, z);
                            charSequence2 = J5;
                            charSequence = null;
                        }
                    } else if (!TextUtils.isEmpty(zhcVar.from_name)) {
                        if (z) {
                            charSequence = new SpannableStringBuilder(x6()).append((CharSequence) " ").append((CharSequence) this.k.reply_to.reply_from.from_name);
                        } else {
                            charSequence = new SpannableStringBuilder(this.k.reply_to.reply_from.from_name);
                        }
                    }
                    charSequence2 = null;
                }
            }
            charSequence = null;
            charSequence2 = null;
        }
        ukc ukcVar4 = this.k.reply_to.reply_to_peer_id;
        if (ukcVar4 != null && gj3.n(ukcVar4) != E0(this.k)) {
            ukc ukcVar5 = this.k.reply_to.reply_to_peer_id;
            boolean z2 = ukcVar5 instanceof llc;
            if (z2) {
                charSequence = J5(i, ukcVar5, true);
            } else {
                charSequence2 = J5(i, ukcVar5, !z2);
            }
        }
        dc7 dc7Var = this.C;
        if (dc7Var != null) {
            if (gj3.y(dc7Var.Z1())) {
                if (charSequence2 == null) {
                    charSequence2 = I5(i, this.C.Z1());
                }
            } else if (charSequence == null) {
                charSequence = I5(i, this.C.Z1());
            }
        }
        if (charSequence2 != null) {
            if (charSequence != null) {
                return new SpannableStringBuilder(charSequence).append((CharSequence) " ").append(charSequence2);
            }
            return charSequence2;
        } else if (charSequence != null) {
            return charSequence;
        } else {
            return fj6.M0(2131748415, null);
        }
    }

    public final boolean T3() {
        return U3(this.k, true);
    }

    public final boolean T4() {
        TLRPC.Message message = this.k;
        if (message != null && message.unread) {
            return true;
        }
        return false;
    }

    public final boolean U(dc7 dc7Var) {
        if (dc7Var == null || j1() != dc7Var.j1() || E0(this.k) != E0(dc7Var.k)) {
            return false;
        }
        return true;
    }

    public final String U0() {
        String str;
        String W0 = W0();
        int lastIndexOf = W0.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str = W0.substring(lastIndexOf + 1);
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            str = I0().mime_type;
        }
        if (str == null) {
            str = "";
        }
        return str.toUpperCase();
    }

    public final int U1(boolean z) {
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null) {
            if (z && (messageReplyHeader.flags & 2) > 0 && messageReplyHeader.reply_to_top_id == 0) {
                return 1;
            }
            return messageReplyHeader.reply_to_top_id;
        }
        return 0;
    }

    public final boolean U2() {
        if (this.D == 19) {
            return true;
        }
        return false;
    }

    public final boolean U4() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported;
    }

    public final CharSequence U5(String str, ArrayList arrayList, AbstractMap abstractMap, sp6 sp6Var) {
        k2d k2dVar;
        if (TextUtils.indexOf(str, "un2") >= 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
            for (int i = 0; i < arrayList.size(); i++) {
                if (abstractMap != null) {
                    k2dVar = (k2d) abstractMap.get(arrayList.get(i));
                } else if (sp6Var != null) {
                    k2dVar = (k2d) sp6Var.f(((Long) arrayList.get(i)).longValue());
                } else {
                    k2dVar = null;
                }
                if (k2dVar == null) {
                    k2dVar = mk7.w1(this.K1).b2((Long) arrayList.get(i));
                }
                if (k2dVar != null) {
                    String r = faf.r(k2dVar);
                    int length = spannableStringBuilder.length();
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                    spannableStringBuilder.append((CharSequence) r);
                    spannableStringBuilder.setSpan(new a7f(String.valueOf(k2dVar.id)), length, r.length() + length, 33);
                }
            }
            return TextUtils.replace(str, new String[]{"un2"}, new CharSequence[]{spannableStringBuilder});
        }
        return str;
    }

    public final x2c V0() {
        x2c x2cVar;
        jc4 b = jc4.b(this.K1);
        LongSparseArray longSparseArray = b.c;
        LongSparseArray longSparseArray2 = b.b;
        TLRPC.Message message = this.k;
        if (message != null && (x2cVar = message.factcheck) != null) {
            if (!x2cVar.need_check) {
                if (longSparseArray2.get(x2cVar.hash) == null) {
                    x2c x2cVar2 = this.k.factcheck;
                    longSparseArray2.put(x2cVar2.hash, x2cVar2);
                    x2c x2cVar3 = this.k.factcheck;
                    int i = b.a;
                    if (x2cVar3 != null) {
                        cn7 c0 = cn7.c0(i);
                        c0.a.b(new c04(c0, x2cVar3, (byte) 14));
                        if (!b.f) {
                            b.f = true;
                            cn7 c02 = cn7.c0(i);
                            c02.a.b(new rk7(c02, (byte) 9));
                        }
                    }
                }
                return this.k.factcheck;
            }
            long E0 = E0(message);
            int j1 = j1();
            long j = this.k.factcheck.hash;
            ic4 ic4Var = new ic4(E0, j1, j);
            if (j1 < 0) {
                return null;
            }
            x2c x2cVar4 = (x2c) longSparseArray2.get(j);
            if (x2cVar4 != null) {
                this.k.factcheck = x2cVar4;
                return x2cVar4;
            } else if (b.d.contains(ic4Var)) {
                return this.k.factcheck;
            } else {
                HashMap hashMap = (HashMap) longSparseArray.get(E0);
                if (hashMap == null) {
                    hashMap = new HashMap();
                    longSparseArray.put(E0, hashMap);
                }
                if (!hashMap.containsKey(ic4Var)) {
                    hashMap.put(ic4Var, new xi7(b, ic4Var, this, (byte) 19));
                    xy3 xy3Var = b.e;
                    nm.r(xy3Var);
                    nm.i3(xy3Var, 80L);
                }
                return this.k.factcheck;
            }
        }
        return null;
    }

    public final boolean V2() {
        int i = this.D;
        boolean z = false;
        if (i != 1000) {
            if (i != 15) {
                return false;
            }
            return true;
        }
        boolean B = gj3.B(E0(this.k));
        if (B && this.k.stickerVerified != 1) {
            return false;
        }
        if (this.o != null && this.n == null) {
            return true;
        }
        TLRPC.Document L0 = L0();
        if (this.n != null || !B || b4()) {
            z = true;
        }
        return W2(L0, z);
    }

    public final boolean V3() {
        TLRPC.Message message = this.k;
        if (message != null && s1(message) != null && !(s1(message) instanceof TLRPC.TL_messageMediaEmpty)) {
            return false;
        }
        return true;
    }

    public final boolean V4() {
        return Z4(this.k);
    }

    public final void V5() {
        this.b0 = 0.0f;
        this.i0 = 0;
        this.g0 = 0.0f;
    }

    public final String W0() {
        if (I0() != null) {
            return pg4.t(null, I0());
        }
        return X0(this.k);
    }

    public final qz9 W1(int i) {
        b4d p2 = p2();
        qz9 qz9Var = null;
        if (p2 == null) {
            return null;
        }
        if (i <= 0) {
            i = 30;
        }
        if (this.i3 != p2 || this.j3 != i) {
            this.i3 = p2;
            this.j3 = i;
            b1c V1 = V1(I0());
            if (V1 != null) {
                qz9Var = qz9.c(p2, V1.w, V1.h, i);
            }
            this.h3 = qz9Var;
        }
        return this.h3;
    }

    public final boolean W3() {
        if (Y3(this.k) && !Z4(this.k) && !u4()) {
            return true;
        }
        return false;
    }

    public final boolean W4() {
        TLRPC.Photo photo;
        aec aecVar = this.k.action;
        if (aecVar != null && (photo = aecVar.photo) != null && !photo.video_sizes.isEmpty()) {
            return true;
        }
        return false;
    }

    public final long X1() {
        return Y1(t9f.h(this.K1).e(), this.k);
    }

    public final boolean X4() {
        aec aecVar = this.k.action;
        if (!(aecVar instanceof ggc) || !aecVar.video) {
            if ((aecVar instanceof yec) && aecVar.video) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean X5(defpackage.af9 r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.X5(af9, boolean):boolean");
    }

    public final boolean Y2() {
        int i = this.D;
        if (i != 13 && i != 15 && i != 19) {
            return false;
        }
        return true;
    }

    public final void Y5() {
        this.k.unread = false;
    }

    public final String Z0() {
        if (L0() != null) {
            return pg4.t(null, L0());
        }
        return X0(this.k);
    }

    public final long Z1() {
        ukc ukcVar;
        TLRPC.Message message = this.k;
        zhc zhcVar = message.fwd_from;
        if (zhcVar != null && (ukcVar = zhcVar.saved_from_peer) != null) {
            long j = ukcVar.user_id;
            if (j != 0) {
                ukc ukcVar2 = zhcVar.from_id;
                if (ukcVar2 instanceof llc) {
                    return ukcVar2.user_id;
                }
                return j;
            } else if (ukcVar.channel_id != 0) {
                if (x4()) {
                    ukc ukcVar3 = this.k.fwd_from.from_id;
                    if (ukcVar3 instanceof llc) {
                        return ukcVar3.user_id;
                    }
                }
                zhc zhcVar2 = this.k.fwd_from;
                ukc ukcVar4 = zhcVar2.from_id;
                if (ukcVar4 instanceof hlc) {
                    return -ukcVar4.channel_id;
                }
                if (ukcVar4 instanceof jlc) {
                    return -ukcVar4.chat_id;
                }
                return -zhcVar2.saved_from_peer.channel_id;
            } else {
                long j2 = ukcVar.chat_id;
                if (j2 != 0) {
                    ukc ukcVar5 = zhcVar.from_id;
                    if (ukcVar5 instanceof llc) {
                        return ukcVar5.user_id;
                    }
                    if (ukcVar5 instanceof hlc) {
                        return -ukcVar5.channel_id;
                    }
                    if (ukcVar5 instanceof jlc) {
                        return -ukcVar5.chat_id;
                    }
                    return -j2;
                }
            }
        } else {
            ukc ukcVar6 = message.from_id;
            if (ukcVar6 instanceof llc) {
                return ukcVar6.user_id;
            }
            if (ukcVar6 instanceof hlc) {
                return -ukcVar6.channel_id;
            }
            if (ukcVar6 instanceof jlc) {
                return -ukcVar6.chat_id;
            }
            if (message.post) {
                return message.peer_id.channel_id;
            }
        }
        return 0L;
    }

    public final boolean Z3() {
        if (s1(this.k) != null && a4(L0())) {
            return true;
        }
        return false;
    }

    public final void Z5(long j) {
        iic iicVar;
        ArrayList<lic> arrayList;
        boolean z;
        TLRPC.Message message = this.k;
        if (message != null && (iicVar = message.reactions) != null && (arrayList = iicVar.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                lic licVar = arrayList.get(i);
                i++;
                lic licVar2 = licVar;
                if (licVar2 != null && licVar2.my) {
                    if (j == 2666000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    licVar2.anonymous = z;
                    int i2 = licVar2.flags;
                    if (z) {
                        licVar2.flags = i2 & (-9);
                        licVar2.peer_id = null;
                    } else {
                        licVar2.flags = i2 | 8;
                        licVar2.peer_id = mk7.w1(this.K1).C1(j);
                    }
                }
            }
        }
    }

    public final Long a1() {
        zhc zhcVar;
        ukc ukcVar;
        TLRPC.Message message = this.k;
        if (message == null || (zhcVar = message.fwd_from) == null || (ukcVar = zhcVar.from_id) == null) {
            return null;
        }
        return Long.valueOf(gj3.n(ukcVar));
    }

    public final long a2() {
        xff xffVar = this.p3;
        if (xffVar != null) {
            return xffVar.g.size;
        }
        xff xffVar2 = this.q3;
        if (xffVar2 != null) {
            return xffVar2.g.size;
        }
        xff xffVar3 = this.r3;
        if (xffVar3 != null) {
            return xffVar3.g.size;
        }
        return u1(s1(this.k));
    }

    public final boolean a5() {
        if (I0() != null && c5(I0())) {
            return true;
        }
        return false;
    }

    public final void a6(String str, boolean z) {
        String str2;
        int indexOf;
        if (TextUtils.isEmpty(str)) {
            this.b2 = null;
            this.d2 = null;
            this.c2 = true;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String lowerCase = str.trim().toLowerCase();
        String[] split = lowerCase.split("[^\\p{L}#$]+");
        ArrayList arrayList2 = new ArrayList();
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null && !TextUtils.isEmpty(messageReplyHeader.quote_text)) {
            String lowerCase2 = this.k.reply_to.quote_text.trim().toLowerCase();
            if (lowerCase2.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                x2(arrayList, split, true, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase2.split("[^\\p{L}#$]+")));
        }
        if (!TextUtils.isEmpty(this.k.message)) {
            String lowerCase3 = this.k.message.trim().toLowerCase();
            if (lowerCase3.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                x2(arrayList, split, false, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase3.split("[^\\p{L}#$]+")));
        }
        if (I0() != null) {
            String lowerCase4 = pg4.D(I0()).toLowerCase();
            if (lowerCase4.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase4.split("[^\\p{L}#$]+")));
        }
        if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (s1(this.k).webpage instanceof e5d)) {
            d5d d5dVar = s1(this.k).webpage;
            String str3 = d5dVar.title;
            if (str3 == null) {
                str3 = d5dVar.site_name;
            }
            if (str3 != null) {
                String lowerCase5 = str3.toLowerCase();
                if (lowerCase5.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                    arrayList.add(lowerCase);
                }
                arrayList2.addAll(Arrays.asList(lowerCase5.split("[^\\p{L}#$]+")));
            }
        }
        String B1 = B1(true);
        if (B1 != null) {
            String lowerCase6 = B1.toLowerCase();
            if (lowerCase6.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase6.split("[^\\p{L}#$]+")));
        }
        for (String str4 : split) {
            if (str4.length() >= 2) {
                for (int i = 0; i < arrayList2.size(); i++) {
                    if (!arrayList.contains(arrayList2.get(i)) && (indexOf = (str2 = (String) arrayList2.get(i)).indexOf(str4.charAt(0))) >= 0) {
                        int max = Math.max(str4.length(), str2.length());
                        if (indexOf != 0) {
                            str2 = str2.substring(indexOf);
                        }
                        int min = Math.min(str4.length(), str2.length());
                        int i2 = 0;
                        for (int i3 = 0; i3 < min && str2.charAt(i3) == str4.charAt(i3); i3++) {
                            i2++;
                        }
                        if (i2 / max >= 0.5d) {
                            arrayList.add((String) arrayList2.get(i));
                        }
                    }
                }
            }
        }
        x2(arrayList, split, false, z);
    }

    public final TLObject b1() {
        Long a1 = a1();
        if (a1 == null) {
            return null;
        }
        return mk7.w1(this.K1).f2(a1.longValue());
    }

    public final long b2() {
        ged gedVar;
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaDice) || (gedVar = ((TLRPC.TL_messageMediaDice) s1).game_outcome) == null) {
            return 0L;
        }
        long j = gedVar.ton_amount;
        if (j > 0) {
            return j;
        }
        return -gedVar.stake_ton_amount;
    }

    public final boolean b3() {
        k2d k2dVar;
        byte b = this.Z2;
        if (b == 0) {
            if (E0(this.k) > 0) {
                k2dVar = mk7.w1(this.K1).b2(Long.valueOf(E0(this.k)));
            } else {
                k2dVar = null;
            }
            if (k2dVar != null && k2dVar.bot) {
                b = 2;
            } else {
                b = 1;
            }
            this.Z2 = b;
        }
        if (b == 2) {
            return true;
        }
        return false;
    }

    public boolean b4() {
        return this.k.out;
    }

    public final void b6() {
        int i;
        int i2;
        int i3 = this.D;
        this.D = 1000;
        this.S = (byte) 0;
        boolean E4 = E4();
        int i4 = this.K1;
        if (E4) {
            this.D = 0;
        } else {
            int i5 = 1;
            if (this.h1) {
                this.U = vb2.a;
                this.D = 27;
                this.i1 = mk7.w1(i4).d4.getBoolean("c" + E0(this.k) + "_rec", true);
            } else {
                TLRPC.Message message = this.k;
                if (!(message instanceof TLRPC.TL_message) && !(message instanceof TLRPC.TL_messageForwarded_old2)) {
                    lub lubVar = this.L1;
                    if (lubVar != null) {
                        mub mubVar = lubVar.action;
                        if (mubVar instanceof dvb) {
                            dvb dvbVar = (dvb) mubVar;
                            this.U = vb2.b;
                            m4d m4dVar = dvbVar.new_value;
                            if ((m4dVar instanceof r4d) && m4dVar.id == 0 && m4dVar.settings == null) {
                                this.D = 10;
                            } else {
                                this.D = 22;
                                ArrayList arrayList = new ArrayList();
                                this.p0 = arrayList;
                                TLRPC.Document document = dvbVar.new_value.document;
                                if (document != null) {
                                    arrayList.addAll(document.thumbs);
                                    this.n0 = dvbVar.new_value.document;
                                }
                            }
                        }
                    }
                    if (message instanceof TLRPC.TL_messageService) {
                        aec aecVar = message.action;
                        if (!(aecVar instanceof fec) && !(aecVar instanceof ufc) && !(aecVar instanceof tfc)) {
                            if (aecVar instanceof TLRPC.TL_messageActionSetSameChatWallPaper) {
                                this.U = vb2.b;
                                this.D = 10;
                            } else if (aecVar instanceof qgc) {
                                this.U = vb2.b;
                                this.D = 22;
                                qgc qgcVar = (qgc) aecVar;
                                ArrayList arrayList2 = new ArrayList();
                                this.p0 = arrayList2;
                                TLRPC.Document document2 = qgcVar.wallpaper.document;
                                if (document2 != null) {
                                    arrayList2.addAll(document2.thumbs);
                                    this.n0 = qgcVar.wallpaper.document;
                                }
                            } else if (aecVar instanceof khc) {
                                this.U = vb2.b;
                                this.D = 21;
                                ArrayList arrayList3 = new ArrayList();
                                this.p0 = arrayList3;
                                arrayList3.addAll(this.k.action.photo.sizes);
                                this.n0 = this.k.action.photo;
                            } else if (aecVar instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                this.D = 0;
                            } else {
                                boolean z = aecVar instanceof efc;
                                if (z && ((efc) aecVar).boost_peer != null) {
                                    this.U = vb2.b;
                                    this.D = 25;
                                } else if (!(aecVar instanceof ffc) && !z) {
                                    if (!(aecVar instanceof gfc) && !(aecVar instanceof ugc) && !(aecVar instanceof kgc) && ((!(aecVar instanceof ygc) || !((ygc) aecVar).refunded) && !(aecVar instanceof hfc))) {
                                        if (!(aecVar instanceof qec) && !(aecVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                            if (aecVar instanceof TLRPC.TL_messageEncryptedAction) {
                                                TLRPC.DecryptedMessageAction decryptedMessageAction = aecVar.encryptedAction;
                                                if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                                                    this.U = vb2.y;
                                                    this.D = -1;
                                                } else {
                                                    this.U = vb2.b;
                                                    this.D = 10;
                                                }
                                            } else if (aecVar instanceof qfc) {
                                                this.U = vb2.y;
                                                this.D = -1;
                                            } else if (!(aecVar instanceof ggc) && !(aecVar instanceof yec)) {
                                                if ((aecVar instanceof ogc) && (((ogc) aecVar).theme instanceof ezb)) {
                                                    this.D = 31;
                                                    this.U = vb2.b;
                                                } else if (d38.o(message)) {
                                                    this.D = 10;
                                                    this.U = vb2.b;
                                                } else {
                                                    aec aecVar2 = this.k.action;
                                                    if (!(aecVar2 instanceof wgc) && !(aecVar2 instanceof vgc)) {
                                                        if ((aecVar2 instanceof eec) && ((eec) aecVar2).community_id != 0) {
                                                            this.D = 37;
                                                            this.U = vb2.b;
                                                        } else if (aecVar2 instanceof xgc) {
                                                            this.D = 34;
                                                            this.U = vb2.b;
                                                        } else if (aecVar2 instanceof jhc) {
                                                            this.D = 32;
                                                            this.U = vb2.b;
                                                        } else if (aecVar2 instanceof vfc) {
                                                            this.D = 35;
                                                            this.U = vb2.b;
                                                        } else {
                                                            this.U = vb2.b;
                                                            this.D = 10;
                                                        }
                                                    } else {
                                                        this.D = 33;
                                                        this.U = vb2.b;
                                                    }
                                                }
                                            } else {
                                                this.D = 16;
                                            }
                                        } else {
                                            this.U = vb2.b;
                                            this.D = 11;
                                        }
                                    } else {
                                        this.U = vb2.b;
                                        this.D = 30;
                                    }
                                } else {
                                    this.U = vb2.b;
                                    this.D = 18;
                                }
                            }
                        } else {
                            this.U = vb2.b;
                            this.D = 10;
                        }
                    }
                } else if (s1(message) instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.U = vb2.s;
                    this.D = 38;
                } else if (this.G0) {
                    this.D = 0;
                } else {
                    TLRPC.Message message2 = this.k;
                    if (message2.rich_message == null && !(s1(message2) instanceof TLRPC.TL_messageMediaWidget)) {
                        if (this.n == null && this.o == null) {
                            TLRPC.Message message3 = this.k;
                            if (message3.media instanceof TLRPC.TL_messageMediaPaidMedia) {
                                this.D = 29;
                            } else if (U3(message3, false) && !h3() && !E4() && this.P1 >= 1 && !this.O1 && this.k != null && !F2()) {
                                this.D = 19;
                            } else if (T3()) {
                                this.D = 0;
                                if (TextUtils.isEmpty(this.v) && this.T == 0) {
                                    this.v = "";
                                }
                            } else if (B2()) {
                                this.D = 20;
                            } else if (s1(this.k).ttl_seconds != 0 && ((s1(this.k).photo instanceof TLRPC.TL_photoEmpty) || (L0() instanceof TLRPC.TL_documentEmpty) || (((s1(this.k) instanceof TLRPC.TL_messageMediaDocument) && L0() == null) || this.I0))) {
                                this.U = vb2.b;
                                this.D = 10;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGiveaway) {
                                this.D = 26;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                this.D = 28;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaDice) {
                                this.D = 15;
                                if (s1(this.k).document == null) {
                                    s1(this.k).document = new TLRPC.TL_document();
                                    s1(this.k).document.file_reference = new byte[0];
                                    s1(this.k).document.mime_type = "application/x-tgsdice";
                                    s1(this.k).document.dc_id = Integer.MIN_VALUE;
                                    s1(this.k).document.id = -2147483648L;
                                    ?? tLObject = new TLObject();
                                    tLObject.w = 512;
                                    tLObject.h = 512;
                                    s1(this.k).document.attributes.add(tLObject);
                                }
                            } else {
                                boolean z2 = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
                                TLRPC.Message message4 = this.k;
                                if (z2) {
                                    if (Z4(message4)) {
                                        i5 = 3;
                                    }
                                    this.D = i5;
                                } else if (!(s1(message4) instanceof TLRPC.TL_messageMediaGeo) && !(s1(this.k) instanceof TLRPC.TL_messageMediaVenue) && !(s1(this.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                                    if (u4()) {
                                        this.D = 5;
                                    } else if (Z4(this.k)) {
                                        this.D = 3;
                                    } else if (f5(this.k)) {
                                        this.D = 2;
                                    } else if (W3()) {
                                        this.D = 14;
                                    } else if (s1(this.k) instanceof TLRPC.TL_messageMediaContact) {
                                        this.D = 12;
                                    } else if (!(s1(this.k) instanceof TLRPC.TL_messageMediaPoll) && !(s1(this.k) instanceof TLRPC.TL_messageMediaToDo)) {
                                        if (s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported) {
                                            this.D = 0;
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                                            TLRPC.Document L0 = L0();
                                            if (L0 != null && L0.mime_type != null) {
                                                if (G3(L0, L2())) {
                                                    this.D = 8;
                                                } else if (G4()) {
                                                    this.D = 13;
                                                } else if (V2()) {
                                                    this.D = 15;
                                                } else {
                                                    this.D = 9;
                                                }
                                            } else {
                                                this.D = 9;
                                            }
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                                            this.D = 0;
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                            this.D = 0;
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaStory) {
                                            if (s1(this.k).via_mention) {
                                                i = 24;
                                            } else {
                                                i = 23;
                                            }
                                            this.D = i;
                                            if (i == 24) {
                                                this.U = vb2.b;
                                            }
                                        }
                                    } else {
                                        this.D = 17;
                                        this.x1 = new ArrayList();
                                    }
                                } else {
                                    this.D = 4;
                                }
                            }
                        } else if (G4()) {
                            this.D = 13;
                        } else {
                            this.D = 15;
                        }
                    } else {
                        this.D = 36;
                    }
                }
            }
        }
        if (i3 != 1000 && i3 != (i2 = this.D) && i2 != 19) {
            r6(mk7.w1(i4).d, mk7.w1(i4).b, null, null);
            s0(false);
        }
    }

    public final boolean c(CharSequence charSequence, boolean z, boolean z2) {
        if (charSequence == null) {
            return false;
        }
        if (!this.G0 && !(s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported)) {
            return b(charSequence, S0(), c4(), true, z, z2, 0);
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
        tL_messageEntityItalic.offset = 0;
        tL_messageEntityItalic.length = charSequence.length();
        arrayList.add(tL_messageEntityItalic);
        return b(charSequence, arrayList, c4(), true, z, z2, 0);
    }

    public final String c1() {
        zhc zhcVar = this.k.fwd_from;
        if (zhcVar != null) {
            ukc ukcVar = zhcVar.from_id;
            boolean z = ukcVar instanceof hlc;
            int i = this.K1;
            if (z) {
                bxb O0 = mk7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
                if (O0 != null) {
                    return O0.title;
                }
                return null;
            } else if (ukcVar instanceof jlc) {
                bxb O02 = mk7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
                if (O02 != null) {
                    return O02.title;
                }
                return null;
            } else if (ukcVar instanceof llc) {
                k2d b2 = mk7.w1(i).b2(Long.valueOf(this.k.fwd_from.from_id.user_id));
                if (b2 != null) {
                    return faf.r(b2);
                }
                return null;
            } else {
                String str = zhcVar.from_name;
                if (str != null) {
                    return str;
                }
                return null;
            }
        }
        return null;
    }

    public final String c2() {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            ArrayList<u0c> arrayList = L0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                u0c u0cVar = arrayList.get(i);
                i++;
                u0c u0cVar2 = u0cVar;
                if (u0cVar2 instanceof a1c) {
                    return u0cVar2.alt;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean c3() {
        byte b = this.a3;
        if (b == 0) {
            if (E0(this.k) < 0 && qe2.V(mk7.w1(this.K1).O0(Long.valueOf(-E0(this.k))))) {
                b = 2;
            } else {
                b = 1;
            }
            this.a3 = b;
        }
        if (b == 2) {
            return true;
        }
        return false;
    }

    public boolean c4() {
        boolean z = true;
        if (this.u1) {
            return true;
        }
        Boolean bool = this.d3;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (r5(this.k) && !p5()) {
            this.d3 = Boolean.FALSE;
            return false;
        }
        long e = t9f.h(this.K1).e();
        if (!this.o2 && E0(this.k) != e) {
            ukc ukcVar = this.k.peer_id;
            bxb bxbVar = null;
            if (ukcVar != null) {
                long j = ukcVar.channel_id;
                if (j != 0) {
                    bxbVar = x0(null, null, j);
                }
            }
            TLRPC.Message message = this.k;
            if (message.out) {
                ukc ukcVar2 = message.from_id;
                if ((ukcVar2 instanceof llc) || ((ukcVar2 instanceof hlc) && !qe2.V(bxbVar))) {
                    TLRPC.Message message2 = this.k;
                    if (!message2.post) {
                        zhc zhcVar = message2.fwd_from;
                        if (zhcVar == null) {
                            this.d3 = Boolean.TRUE;
                            return true;
                        }
                        ukc ukcVar3 = zhcVar.saved_from_peer;
                        if (ukcVar3 != null && ukcVar3.user_id != e) {
                            z = false;
                        }
                        this.d3 = Boolean.valueOf(z);
                        return z;
                    }
                }
            }
            this.d3 = Boolean.FALSE;
            return false;
        }
        zhc zhcVar2 = this.k.fwd_from;
        if (zhcVar2 != null) {
            ukc ukcVar4 = zhcVar2.from_id;
            if ((ukcVar4 == null || ukcVar4.user_id != e) && !zhcVar2.saved_out) {
                z = false;
            }
            this.d3 = Boolean.valueOf(z);
            return z;
        }
        this.d3 = Boolean.TRUE;
        return true;
    }

    public final long d1() {
        return G1(this.k.from_id);
    }

    public final String d2() {
        TLRPC.Document I0 = I0();
        if (I0 == null) {
            return null;
        }
        for (int i = 0; i < I0.attributes.size(); i++) {
            u0c u0cVar = I0.attributes.get(i);
            if ((u0cVar instanceof a1c) || (u0cVar instanceof w0c)) {
                String str = u0cVar.alt;
                if (str != null && str.length() > 0) {
                    return u0cVar.alt;
                }
                return null;
            }
        }
        return null;
    }

    public final boolean d3() {
        if (!c3()) {
            if (!b3() || c4()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean d4() {
        TLRPC.Message message = this.k;
        if (message != null) {
            if (message.paid_suggested_post_stars || message.paid_suggested_post_ton) {
                int i = this.K1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime - this.k.date < mk7.w1(i).r4.h.g(TimeUnit.SECONDS)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean d5() {
        return f5(this.k);
    }

    public final boolean d6() {
        if (this.Y1) {
            if (this.D != 5 && !f5(this.k)) {
                if (!Y2() || this.N1 == null) {
                    if (this.v != null && this.N1 != null) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final d5d e2() {
        if (!M4()) {
            return null;
        }
        e5d e5dVar = this.k3;
        if (e5dVar != null) {
            return e5dVar;
        }
        ?? d5dVar = new d5d();
        d5dVar.type = "telegram_story";
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory = new TLRPC.TL_webPageAttributeStory();
        tL_webPageAttributeStory.id = this.k.media.id;
        tL_webPageAttributeStory.peer = mk7.w1(this.K1).C1(this.k.media.user_id);
        TL_stories.StoryItem storyItem = this.k.media.storyItem;
        if (storyItem != null) {
            tL_webPageAttributeStory.flags |= 1;
            tL_webPageAttributeStory.storyItem = storyItem;
        }
        d5dVar.attributes.add(tL_webPageAttributeStory);
        this.k3 = d5dVar;
        return d5dVar;
    }

    public final boolean e4() {
        return f4(this.k);
    }

    public final boolean e6() {
        if (this.k2) {
            return false;
        }
        return true;
    }

    public final void f(int i, long j, boolean z) {
        boolean z2;
        TLRPC.Message message = this.k;
        if (message.reactions == null) {
            message.reactions = new iic();
            TLRPC.Message message2 = this.k;
            iic iicVar = message2.reactions;
            boolean z4 = false;
            if (E0(message2) == t9f.h(this.K1).e()) {
                z2 = true;
            } else {
                z2 = false;
            }
            iicVar.reactions_as_tags = z2;
            iic iicVar2 = this.k.reactions;
            if (C3() || D3()) {
                z4 = true;
            }
            iicVar2.can_see_list = z4;
        }
        g(this.K1, this.k.reactions, i, j, z);
    }

    public final TLObject f1() {
        TLRPC.Message message = this.k;
        if (message != null) {
            ukc ukcVar = message.from_id;
            boolean z = ukcVar instanceof hlc;
            int i = this.K1;
            if (z) {
                return mk7.w1(i).O0(Long.valueOf(this.k.from_id.channel_id));
            }
            if (ukcVar instanceof llc) {
                return mk7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
            }
            if (ukcVar instanceof jlc) {
                return mk7.w1(i).O0(Long.valueOf(this.k.from_id.chat_id));
            }
            return null;
        }
        return null;
    }

    public final boolean f3() {
        return this.k.media_unread;
    }

    public final boolean f6() {
        if (!E4()) {
            int i = this.D;
            if (i == 13 || i == 15 || i == 5 || i == 19 || u3()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long g2() {
        int i = this.K1;
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-E0(this.k)));
        return h2(i, this.k, uvg.b(uvg.b(uvg.b(0, 1, qe2.c0(O0)), 4, qe2.p0(O0)), 8, faf.w(mk7.w1(i).b2(Long.valueOf(E0(this.k))))));
    }

    public final boolean g3() {
        TLRPC.Message message;
        aec aecVar;
        l2d c2;
        m4d m4dVar;
        if (!l5() || (message = this.k) == null || (aecVar = message.action) == null || aecVar.wallpaper == null || (c2 = mk7.w1(this.K1).c2(E0(this.k))) == null || (m4dVar = c2.wallpaper) == null || !c2.wallpaper_overridden || this.k.action.wallpaper.id != m4dVar.id) {
            return false;
        }
        return true;
    }

    public final boolean g4() {
        if (this.D == 17 && (s1(this.k) instanceof TLRPC.TL_messageMediaPoll)) {
            return true;
        }
        return false;
    }

    public final boolean g5() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (f5(this.k) && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public final boolean g6() {
        return h6(this.k);
    }

    public final Spannable h0(gvc gvcVar) {
        CharSequence i0 = i0(gvcVar.title, c4());
        if (!(i0 instanceof Spannable)) {
            i0 = new SpannableStringBuilder(i0);
        }
        Spannable spannable = (Spannable) i0;
        spannable.setSpan(new z6f("task?" + gvcVar.id, 0), 0, i0.length(), 33);
        return spannable;
    }

    public final long h1() {
        long j = this.d;
        if (j != 0) {
            return j;
        }
        return i1();
    }

    public final boolean h3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaDice;
    }

    public final boolean h5() {
        TLRPC.Message message = this.k;
        if (message != null) {
            if (f5(message) || (u4() && a1f.p(this))) {
                TLRPC.Message message2 = this.k;
                if (message2.voiceTranscriptionOpen && message2.voiceTranscription != null) {
                    if (message2.voiceTranscriptionFinal || a1f.o(this)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean i() {
        ukc ukcVar;
        if (!apa.P0) {
            return false;
        }
        TLRPC.Message message = this.k;
        if (message != null && (ukcVar = message.peer_id) != null && (ukcVar.channel_id != 0 || ukcVar.chat_id != 0)) {
            mk7 w1 = mk7.w1(this.K1);
            ukc ukcVar2 = this.k.peer_id;
            long j = ukcVar2.channel_id;
            if (j == 0) {
                j = ukcVar2.chat_id;
            }
            bxb O0 = w1.O0(Long.valueOf(j));
            if ((O0 == null || !O0.gigagroup) && O0 != null && ((qe2.C(O0.banned_rights, 8) || qe2.C(O0.default_banned_rights, 8)) && !qe2.N(O0))) {
                return false;
            }
        }
        return true;
    }

    public final long i1() {
        long j = this.e;
        if (j != 0) {
            return j;
        }
        return this.k.grouped_id;
    }

    public final boolean i3() {
        if (L0() != null && !Z4(this.k) && !W3() && !f5(this.k) && !Y2()) {
            return true;
        }
        return false;
    }

    public final boolean i6() {
        TLRPC.Message message = this.k;
        if (message != null && message.peer_id != null && !b4() && !E4() && mk7.w1(this.K1).Q2(E0(this.k))) {
            return true;
        }
        return false;
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.j():void");
    }

    public final int j1() {
        TLRPC.Message message = this.k;
        int i = message.ephemeralAnchorMsgId;
        if (i != 0) {
            return i;
        }
        return message.id;
    }

    public final boolean j4() {
        if (s1(this.k) != null && s1(this.k).nopremium) {
            return false;
        }
        return k4(I0());
    }

    public final boolean j5() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return k5((TLRPC.TL_messageMediaPoll) s1);
    }

    public final void k(CharSequence charSequence) {
        k2d k2dVar;
        TextPaint textPaint;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        int[] iArr = null;
        if (D3()) {
            k2dVar = mk7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id));
        } else {
            k2dVar = null;
        }
        this.v = charSequence;
        ArrayList S0 = S0();
        if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
            textPaint = yle.r2;
        } else {
            textPaint = yle.i2;
        }
        if (i()) {
            iArr = new int[1];
        }
        CharSequence m = oz3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
        this.v = m;
        Spannable Q5 = Q5(m, S0, textPaint.getFontMetricsInt(), false);
        this.v = Q5;
        if (iArr != null && iArr[0] > 1) {
            S5(Q5, iArr);
        }
        I(iArr);
        o0(k2dVar);
        b6();
    }

    public final void k6() {
        TLRPC.Message message;
        if (!this.L2 && this.v != null && (message = this.k) != null && message.entities != null) {
            ukc ukcVar = message.from_id;
            if (ukcVar instanceof llc) {
                long j = ukcVar.user_id;
                if (j == 777000 || j == 489000) {
                    Pattern pattern = z3;
                    if (pattern == null) {
                        pattern = Pattern.compile("[\\d\\-]{5,8}");
                        z3 = pattern;
                    }
                    try {
                        Matcher matcher = pattern.matcher(this.v);
                        if (matcher.find()) {
                            TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = new TLRPC.TL_messageEntitySpoiler();
                            tL_messageEntitySpoiler.offset = matcher.start();
                            tL_messageEntitySpoiler.length = matcher.end() - tL_messageEntitySpoiler.offset;
                            this.k.entities.add(tL_messageEntitySpoiler);
                        }
                    } catch (Exception e) {
                        ug4.g(e, false);
                    }
                    this.L2 = true;
                }
            }
        }
    }

    public final void l(int i, String str) {
        TLRPC.Message message = this.k;
        if (message == null) {
            return;
        }
        if (i != 0) {
            message.flags |= 1073741824;
            message.quick_reply_shortcut_id = i;
            ?? tLObject = new TLObject();
            tLObject.shortcut_id = i;
            this.k.quick_reply_shortcut = tLObject;
        } else if (str != null) {
            ?? tLObject2 = new TLObject();
            tLObject2.shortcut = str;
            this.k.quick_reply_shortcut = tLObject2;
        } else {
            message.flags &= -1073741825;
            message.quick_reply_shortcut_id = 0;
            message.quick_reply_shortcut = null;
        }
    }

    public final void l0() {
        boolean z;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        boolean z2;
        boolean z4;
        TL_stories.StoryItem storyItem;
        boolean z5;
        if (!u4()) {
            if (K2(this.k)) {
                this.z = null;
                return;
            }
            boolean i6 = i6();
            if (this.z != null) {
                if (this.M2) {
                    TLRPC.Message message = this.k;
                    if (message.translatedText != null || (this.N2 && message.translatedSummaryText != null)) {
                        z5 = true;
                        if (z5 == this.T2 && this.N2 == this.V2 && i6 == this.U2) {
                            return;
                        }
                    }
                }
                z5 = false;
                if (z5 == this.T2) {
                    return;
                }
            }
            this.U2 = i6;
            TLRPC.Message message2 = this.k;
            String str = message2.message;
            ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
            if (this.D == 23) {
                TLRPC.MessageMedia messageMedia = message2.media;
                if (messageMedia != null && (storyItem = messageMedia.storyItem) != null) {
                    str = storyItem.caption;
                    arrayList = storyItem.entities;
                    z = true;
                    TLRPC.Message message3 = this.k;
                    tL_textWithEntities = message3.translatedSummaryText;
                    if (tL_textWithEntities == null && this.N2 && this.M2) {
                        this.V2 = true;
                        this.T2 = true;
                        str = tL_textWithEntities.text;
                        arrayList = tL_textWithEntities.entities;
                    } else {
                        tL_textWithEntities2 = message3.summaryText;
                        if (tL_textWithEntities2 == null && this.N2) {
                            this.V2 = true;
                            this.T2 = false;
                            str = tL_textWithEntities2.text;
                            arrayList = tL_textWithEntities2.entities;
                        } else {
                            tL_textWithEntities3 = message3.translatedText;
                            if (tL_textWithEntities3 == null && this.M2) {
                                this.V2 = false;
                                this.T2 = true;
                                str = tL_textWithEntities3.text;
                                arrayList = tL_textWithEntities3.entities;
                            } else {
                                this.V2 = false;
                                this.T2 = false;
                            }
                        }
                    }
                    if (T3() && !(s1(this.k) instanceof TLRPC.TL_messageMediaGame) && !TextUtils.isEmpty(str)) {
                        CharSequence m = oz3.m(str, yle.i2.getFontMetricsInt(), false, null, 0);
                        this.z = m;
                        this.z = Q5(m, arrayList, yle.i2.getFontMetricsInt(), false);
                        if (this.k.send_state != 0) {
                            z2 = false;
                        } else {
                            z2 = !arrayList.isEmpty();
                        }
                        if (!z && (z2 || (this.T == 0 && !(s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_old) && !(s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer68) && !(s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer74) && !(s1(this.k) instanceof TLRPC.TL_messageMediaDocument_old) && !(s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer68) && !(s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer74) && ((!b4() || this.k.send_state == 0) && this.k.id >= 0)))) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            if (N(this.z)) {
                                try {
                                    nm.c((Spannable) this.z, 5, false, true);
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                            }
                            h(c4(), this.z, true, 0, 0, true);
                        }
                        c(this.z, false, z4);
                        this.z = ht4.a(this.z, true);
                        if (Z4(this.k)) {
                            h(c4(), this.z, true, 3, (int) P0(), false);
                        } else if (W3() || f5(this.k)) {
                            h(c4(), this.z, true, 4, (int) P0(), false);
                        }
                        n(this.z);
                        if (this.U2) {
                            O5(this.z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                arrayList = new ArrayList<>();
                str = "";
            } else if (A2()) {
                TLRPC.Message message4 = this.k;
                str = message4.media.description;
                message4.message = str;
            }
            z = false;
            TLRPC.Message message32 = this.k;
            tL_textWithEntities = message32.translatedSummaryText;
            if (tL_textWithEntities == null) {
            }
            tL_textWithEntities2 = message32.summaryText;
            if (tL_textWithEntities2 == null) {
            }
            tL_textWithEntities3 = message32.translatedText;
            if (tL_textWithEntities3 == null) {
            }
            this.V2 = false;
            this.T2 = false;
            if (T3()) {
            }
        }
    }

    public final int l2() {
        TLRPC.Message message;
        if (this.M2 && !this.N2 && (message = this.k) != null && !message.voiceTranscriptionOpen && message.translatedText != null) {
            return message.translatedUntranslatedStart;
        }
        return -1;
    }

    public final boolean l3() {
        TLRPC.Message message = this.k;
        if (message != null && (message.flags & 32768) != 0 && message.edit_date != 0 && !message.edit_hide) {
            return true;
        }
        return false;
    }

    public final boolean l4() {
        zhc zhcVar = this.k.fwd_from;
        if (zhcVar != null && !TextUtils.isEmpty(zhcVar.from_name)) {
            return true;
        }
        return false;
    }

    public final boolean l5() {
        if (this.D != 22) {
            TLRPC.Message message = this.k;
            if (message == null || !(message.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int l6() {
        int i;
        xu9 xu9Var = this.z2;
        if (xu9Var != null) {
            return xu9Var.t();
        }
        if (this.C2 == null) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.C2.size(); i3++) {
            int i4 = ((zb7) this.C2.get(i3)).f;
            zb7 zb7Var = (zb7) this.C2.get(i3);
            if (zb7Var.N && zb7Var.h()) {
                i = zb7Var.J;
            } else {
                i = zb7Var.w;
            }
            i2 += i + i4 + ((zb7) this.C2.get(i3)).h;
        }
        return i2;
    }

    public final void m() {
        n(this.v);
    }

    public final void m0() {
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        jmc jmcVar;
        if (this.D != 17) {
            return;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if ((s1 instanceof TLRPC.TL_messageMediaPoll) && (jmcVar = ((TLRPC.TL_messageMediaPoll) s1).results) != null) {
            str = jmcVar.solution;
            arrayList = jmcVar.solution_entities;
        } else {
            str = null;
            arrayList = null;
        }
        if (str != null) {
            CharSequence m = oz3.m(str, yle.V2.getFontMetricsInt(), false, null, 0);
            this.A = m;
            Spannable Q5 = Q5(m, arrayList, yle.V2.getFontMetricsInt(), false);
            this.A = Q5;
            b(Q5, arrayList, c4(), true, false, false, 0);
            return;
        }
        this.A = null;
    }

    public final oac m1() {
        return o1(this.k);
    }

    public final k2d m2(AbstractMap abstractMap, sp6 sp6Var, long j) {
        k2d k2dVar;
        if (abstractMap != null) {
            k2dVar = (k2d) abstractMap.get(Long.valueOf(j));
        } else if (sp6Var != null) {
            k2dVar = (k2d) sp6Var.f(j);
        } else {
            k2dVar = null;
        }
        if (k2dVar == null) {
            return mk7.w1(this.K1).b2(Long.valueOf(j));
        }
        return k2dVar;
    }

    public final boolean m3() {
        TLRPC.Message message = this.k;
        if (message.send_state == 3 && message.id > 0) {
            return true;
        }
        return false;
    }

    public final boolean m4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return ((TLRPC.TL_messageMediaPoll) s1).poll.public_voters;
    }

    public final boolean m5() {
        TLRPC.Message message;
        if (l5() && (message = this.k) != null) {
            aec aecVar = message.action;
            if ((aecVar instanceof qgc) && ((qgc) aecVar).for_both) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int m6(wd2 wd2Var) {
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            i += ((zb7) this.C2.get(i2)).m(wd2Var) + ((zb7) this.C2.get(i2)).f + ((zb7) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void n(CharSequence charSequence) {
        TLRPC.Message message;
        dc7 dc7Var = this.C;
        if (dc7Var != null) {
            if (dc7Var.s5()) {
                h(c4(), charSequence, false, 3, Integer.MAX_VALUE, false);
            } else if (Z4(dc7Var.k)) {
                h(c4(), charSequence, false, 3, (int) dc7Var.P0(), false);
            } else {
                if (dc7Var.W3() || f5(dc7Var.k)) {
                    h(c4(), charSequence, false, 4, (int) dc7Var.P0(), false);
                }
                if (charSequence == this.v && (message = this.k) != null) {
                    aec aecVar = message.action;
                    if ((aecVar instanceof phc) || (aecVar instanceof ohc)) {
                        q6();
                    }
                }
            }
        }
    }

    public final void n0(k2d k2dVar) {
        j3c j3cVar;
        int i = this.K1;
        if (k2dVar == null && D3()) {
            k2dVar = mk7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        }
        dc7 dc7Var = this.C;
        if (dc7Var != null && r1(dc7Var) != null && r1(this.C).game != null) {
            j3cVar = r1(this.C).game;
        } else {
            j3cVar = null;
        }
        if (j3cVar == null) {
            if (k2dVar != null && k2dVar.id == t9f.h(i).e()) {
                this.v = fj6.a0("ActionYouScored", null, 2131754485, fj6.G(this.k.action.score, "Points", new Object[0]));
                return;
            } else {
                this.v = T5(fj6.a0("ActionUserScored", null, 2131754499, fj6.G(this.k.action.score, "Points", new Object[0])), "un1", k2dVar);
                return;
            }
        }
        if (k2dVar != null && k2dVar.id == t9f.h(i).e()) {
            this.v = fj6.a0("ActionYouScoredInGame", null, 2131754484, fj6.G(this.k.action.score, "Points", new Object[0]));
        } else {
            this.v = T5(fj6.a0("ActionUserScoredInGame", null, 2131754498, fj6.G(this.k.action.score, "Points", new Object[0])), "un1", k2dVar);
        }
        this.v = T5(this.v, "un2", j3cVar);
    }

    public final boolean n3() {
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        if (z) {
            if (s1(message).photo.id == 0) {
                return true;
            }
            return false;
        } else if ((s1(message) instanceof TLRPC.TL_messageMediaDocument) && s1(this.k).document.dc_id == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean n4() {
        return o4(this.k);
    }

    public final boolean n5() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaWebPage;
    }

    public final int n6() {
        int i;
        xu9 xu9Var = this.z2;
        if (xu9Var != null) {
            return xu9Var.t();
        }
        Integer num = this.c3;
        if (num != null) {
            return num.intValue();
        }
        if (this.C2 == null) {
            this.c3 = 0;
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.C2.size(); i3++) {
            int i4 = ((zb7) this.C2.get(i3)).f;
            zb7 zb7Var = (zb7) this.C2.get(i3);
            if (zb7Var.N) {
                i = zb7Var.J;
            } else {
                i = zb7Var.w;
            }
            i2 += i4 + i + ((zb7) this.C2.get(i3)).h;
        }
        this.c3 = Integer.valueOf(i2);
        return i2;
    }

    public final boolean o() {
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaToDo) || z3(this.k)) {
            return false;
        }
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) s1;
        if (tL_messageMediaToDo.todo.list.size() >= mk7.w1(this.K1).r4.P3.f()) {
            return false;
        }
        if (!c4()) {
            hvc hvcVar = tL_messageMediaToDo.todo;
            if (!hvcVar.others_can_complete || !hvcVar.others_can_append) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void o0(defpackage.k2d r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.o0(k2d):void");
    }

    public final boolean o3() {
        TLRPC.MessageMedia messageMedia;
        d5d d5dVar;
        TLRPC.MessageMedia messageMedia2;
        Boolean bool = this.X2;
        TLRPC.Message message = this.k;
        boolean z = false;
        if (bool != null) {
            if (message == null || (messageMedia2 = message.media) == null || messageMedia2.webpage == null || !bool.booleanValue()) {
                return false;
            }
            return true;
        }
        if (message != null && (messageMedia = message.media) != null && (d5dVar = messageMedia.webpage) != null && !TextUtils.isEmpty(vzf.e(d5dVar.url))) {
            z = true;
        }
        this.X2 = Boolean.valueOf(z);
        return z;
    }

    public final boolean o5() {
        if (!(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || s1(this.k).webpage.document == null || G3(s1(this.k).webpage.document, false)) {
            return false;
        }
        return true;
    }

    public final void o6() {
        boolean z = !this.i1;
        this.i1 = z;
        mk7.w1(this.K1).d4.edit().putBoolean("c" + E0(this.k) + "_rec", z).apply();
    }

    public final void p0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.p0():void");
    }

    public final int p1() {
        xu9 xu9Var = this.z2;
        if (xu9Var != null) {
            ArrayList arrayList = xu9Var.h;
            ArrayList arrayList2 = xu9Var.g;
            if (!arrayList2.isEmpty() && !xu9Var.d && !xu9Var.H()) {
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((qt9) obj).b >= arrayList2.size() - 1) {
                            return xu9Var.C;
                        }
                    }
                }
                tt9 tt9Var = (tt9) h50.g(1, arrayList2);
                if (tt9Var.w()) {
                    return xu9Var.C;
                }
                return tt9Var.K();
            }
            return xu9Var.C;
        }
        return this.v2;
    }

    public final b4d p2() {
        b1c V1;
        if (!u4() || (V1 = V1(I0())) == null) {
            return null;
        }
        return V1.display_metadata;
    }

    public final boolean p3() {
        return q3(this.k);
    }

    public final boolean p4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return ((TLRPC.TL_messageMediaPoll) s1).poll.quiz;
    }

    public final boolean p5() {
        TLRPC.Message message = this.k;
        if (q3(message) && message.ephemeralAnchorMsgId != 0) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaToDo) || z3(this.k)) {
            return false;
        }
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) s1;
        if (!c4() && !tL_messageMediaToDo.todo.others_can_complete) {
            return false;
        }
        return true;
    }

    public final void q0(k2d k2dVar, boolean z) {
        String str;
        String str2;
        String a0;
        if (k2dVar == null) {
            k2dVar = mk7.w1(this.K1).b2(Long.valueOf(E0(this.k)));
        }
        if (k2dVar != null) {
            str = faf.k(k2dVar, true);
        } else {
            str = "";
        }
        try {
            if ("XTR".equals(this.k.action.currency)) {
                str2 = "XTR " + this.k.action.total_amount;
            } else {
                fj6 D0 = fj6.D0();
                aec aecVar = this.k.action;
                str2 = D0.p(aecVar.total_amount, aecVar.currency);
            }
        } catch (Exception e) {
            ug4.g(e, true);
            str2 = "<error>";
        }
        dc7 dc7Var = this.C;
        if (dc7Var != null && (r1(dc7Var) instanceof TLRPC.TL_messageMediaInvoice)) {
            aec aecVar2 = this.k.action;
            if (aecVar2.subscription_until_date != 0) {
                dc7 dc7Var2 = this.C;
                if (z) {
                    a0 = fj6.a0(null, null, 2131746896, str, str2, r1(dc7Var2).title, fj6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                } else {
                    a0 = fj6.a0(null, null, 2131746892, str2, str, r1(dc7Var2).title, fj6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                }
            } else if (aecVar2.recurring_init && !z) {
                a0 = fj6.a0(null, null, 2131746893, str2, str, r1(this.C).title);
                this.v = a0;
            } else {
                a0 = fj6.a0(null, null, 2131746898, str2, str, r1(this.C).title);
                this.v = a0;
            }
        } else {
            aec aecVar3 = this.k.action;
            int i = aecVar3.subscription_until_date;
            if (i != 0) {
                long j = i;
                if (z) {
                    a0 = fj6.a0(null, null, 2131746897, str, str2, fj6.x(j, false));
                    this.v = a0;
                } else {
                    a0 = fj6.a0(null, null, 2131746891, str2, str, fj6.x(j, false));
                    this.v = a0;
                }
            } else if (aecVar3.recurring_init && !z) {
                a0 = fj6.a0(null, null, 2131746894, str2, str);
                this.v = a0;
            } else {
                a0 = fj6.a0(null, null, 2131746895, str2, str);
                this.v = a0;
            }
        }
        this.v = l9b.b1(a0);
    }

    public final int q1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.q1():int");
    }

    public final int q2() {
        String str;
        Integer num = this.t3;
        if (num != null) {
            return num.intValue();
        }
        if (!Z4(this.k)) {
            this.t3 = -1;
            return -1;
        }
        TLRPC.MessageMedia r1 = r1(this);
        int i = r1.video_timestamp;
        if (i != 0) {
            return i;
        }
        d5d d5dVar = r1.webpage;
        if (d5dVar != null && (str = d5dVar.url) != null) {
            try {
                int V = LaunchActivity.V(Uri.parse(str));
                this.t3 = Integer.valueOf(V);
                return V;
            } catch (Exception unused) {
            }
        }
        this.t3 = -1;
        return -1;
    }

    public final boolean q4() {
        if (!m3() && !E4() && D4() && !q3(this.k) && !u3() && z()) {
            return true;
        }
        return false;
    }

    public final boolean q5() {
        return r5(this.k);
    }

    public final void q6() {
        int i = this.K1;
        r6(mk7.w1(i).d, mk7.w1(i).b, null, null);
    }

    public final void r0(bxb bxbVar, k2d k2dVar) {
        boolean z;
        String r;
        if (k2dVar == null && bxbVar == null) {
            boolean D3 = D3();
            int i = this.K1;
            if (D3) {
                k2dVar = mk7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
            }
            if (k2dVar == null) {
                ukc ukcVar = this.k.peer_id;
                if (ukcVar instanceof hlc) {
                    bxbVar = mk7.w1(i).O0(Long.valueOf(this.k.peer_id.channel_id));
                } else if (ukcVar instanceof jlc) {
                    bxbVar = mk7.w1(i).O0(Long.valueOf(this.k.peer_id.chat_id));
                }
            }
        }
        dc7 dc7Var = this.C;
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            if (!(message instanceof TLRPC.TL_messageEmpty) && !(message.action instanceof qfc)) {
                if (dc7Var.W3()) {
                    String M0 = fj6.M0(2131754587, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M0, "un1", bxbVar);
                    return;
                } else if (Z4(this.C.k)) {
                    String M02 = fj6.M0(2131754579, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M02, "un1", bxbVar);
                    return;
                } else if (H3(this.C.k)) {
                    String M03 = fj6.M0(2131754588, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M03, "un1", bxbVar);
                    return;
                } else if (f5(this.C.k)) {
                    String M04 = fj6.M0(2131754578, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M04, "un1", bxbVar);
                    return;
                } else if (this.C.u4()) {
                    String M05 = fj6.M0(2131754582, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M05, "un1", bxbVar);
                    return;
                } else if ((this.C.G4() || this.C.V2()) && !this.C.S2()) {
                    String M06 = fj6.M0(2131754581, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M06, "un1", bxbVar);
                    return;
                } else if (r1(this.C) instanceof TLRPC.TL_messageMediaDocument) {
                    String M07 = fj6.M0(2131754592, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M07, "un1", bxbVar);
                    return;
                } else if (r1(this.C) instanceof TLRPC.TL_messageMediaGeo) {
                    String M08 = fj6.M0(2131754590, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M08, "un1", bxbVar);
                    return;
                } else if (r1(this.C) instanceof TLRPC.TL_messageMediaGeoLive) {
                    String M09 = fj6.M0(2131754589, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M09, "un1", bxbVar);
                    return;
                } else if (r1(this.C) instanceof TLRPC.TL_messageMediaContact) {
                    String M010 = fj6.M0(2131754593, null);
                    if (k2dVar != 0) {
                        bxbVar = k2dVar;
                    }
                    this.v = T5(M010, "un1", bxbVar);
                    return;
                } else {
                    boolean z2 = r1(this.C) instanceof TLRPC.TL_messageMediaPoll;
                    dc7 dc7Var2 = this.C;
                    if (z2) {
                        if (((TLRPC.TL_messageMediaPoll) r1(dc7Var2)).poll.quiz) {
                            String M011 = fj6.M0(2131754583, null);
                            if (k2dVar != 0) {
                                bxbVar = k2dVar;
                            }
                            this.v = T5(M011, "un1", bxbVar);
                            return;
                        }
                        String M012 = fj6.M0(2131754584, null);
                        if (k2dVar != 0) {
                            bxbVar = k2dVar;
                        }
                        this.v = T5(M012, "un1", bxbVar);
                        return;
                    } else if (r1(dc7Var2) instanceof TLRPC.TL_messageMediaPhoto) {
                        String M013 = fj6.M0(2131754585, null);
                        if (k2dVar != 0) {
                            bxbVar = k2dVar;
                        }
                        this.v = T5(M013, "un1", bxbVar);
                        return;
                    } else {
                        boolean z4 = r1(this.C) instanceof TLRPC.TL_messageMediaPaidMedia;
                        dc7 dc7Var3 = this.C;
                        if (z4) {
                            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) r1(dc7Var3);
                            if (bxbVar != null) {
                                r = bxbVar.title;
                            } else {
                                r = faf.r(k2dVar);
                            }
                            this.v = fj6.G((int) tL_messageMediaPaidMedia.stars_amount, "NotificationPinnedPaidMedia", r);
                            return;
                        }
                        boolean z5 = r1(dc7Var3) instanceof TLRPC.TL_messageMediaGame;
                        dc7 dc7Var4 = this.C;
                        if (z5) {
                            String a0 = fj6.a0("ActionPinnedGame", null, 2131754591, "🎮 " + r1(dc7Var4).game.title);
                            if (k2dVar != 0) {
                                bxbVar = k2dVar;
                            }
                            CharSequence T5 = T5(a0, "un1", bxbVar);
                            this.v = T5;
                            this.v = oz3.m(T5, yle.i2.getFontMetricsInt(), false, null, 0);
                            return;
                        }
                        CharSequence charSequence = dc7Var4.v;
                        if (charSequence != null && charSequence.length() > 0) {
                            CharSequence cloneSpans = nn.cloneSpans(this.C.v);
                            if (cloneSpans.length() > 20) {
                                cloneSpans = cloneSpans.subSequence(0, 20);
                                z = true;
                            } else {
                                z = false;
                            }
                            SpannableStringBuilder m = oz3.m(cloneSpans, yle.i2.getFontMetricsInt(), true, null, 0);
                            dc7 dc7Var5 = this.C;
                            if (dc7Var5 != null && dc7Var5.k != null) {
                                m = dc7Var5.P5(m, yle.i2.getFontMetricsInt());
                            }
                            zz6.g(this.C, (Spannable) m);
                            if (z) {
                                if (m instanceof SpannableStringBuilder) {
                                    ((SpannableStringBuilder) m).append((CharSequence) "...");
                                } else if (m != null) {
                                    m = new SpannableStringBuilder(m).append((CharSequence) "...");
                                }
                            }
                            SpannableStringBuilder n0 = nm.n0(fj6.M0(2131754580, null), m);
                            if (k2dVar != 0) {
                                bxbVar = k2dVar;
                            }
                            this.v = T5(n0, "un1", bxbVar);
                            return;
                        }
                        String M014 = fj6.M0(2131754586, null);
                        if (k2dVar != 0) {
                            bxbVar = k2dVar;
                        }
                        this.v = T5(M014, "un1", bxbVar);
                        return;
                    }
                }
            }
        }
        String M015 = fj6.M0(2131754586, null);
        if (k2dVar != null) {
            bxbVar = k2dVar;
        }
        this.v = T5(M015, "un1", bxbVar);
    }

    public final boolean r3() {
        return s3(this.k);
    }

    public final boolean r4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        dc7 dc7Var = this.C;
        if ((dc7Var == null || !(dc7Var.k instanceof TLRPC.TL_messageEmpty)) && (messageReplyHeader = (message = this.k).reply_to) != null) {
            if ((messageReplyHeader.reply_to_msg_id != 0 || messageReplyHeader.reply_to_random_id != 0) && (message.flags & 8) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r6(java.util.AbstractMap r38, java.util.AbstractMap r39, defpackage.sp6 r40, defpackage.sp6 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.r6(java.util.AbstractMap, java.util.AbstractMap, sp6, sp6):void");
    }

    public boolean s(bxb bxbVar, boolean z) {
        TLRPC.Message message;
        boolean K4 = K4();
        int i = this.K1;
        if (!K4 || (message = this.k) == null || message.dialog_id != t9f.h(i).e()) {
            if ((this.T == 0 && this.R0 == null && r(i, z, this.k, bxbVar)) || q3(this.k)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void s0(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        qoc qocVar;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        boolean B2 = B2();
        TLRPC.Message message = this.k;
        if (B2) {
            yhc yhcVar = (yhc) message.media.extended_media.get(0);
            if (!z) {
                this.p0 = new ArrayList(Collections.singletonList(yhcVar.thumb));
            } else {
                s6(this.p0, Collections.singletonList(yhcVar.thumb));
            }
            this.n0 = this.k;
            if (this.I1 == null) {
                R();
            }
        } else if (message instanceof TLRPC.TL_messageService) {
            aec aecVar = message.action;
            if (aecVar instanceof qec) {
                TLRPC.Photo photo = aecVar.photo;
                if (!z) {
                    this.p0 = new ArrayList(photo.sizes);
                } else {
                    ArrayList arrayList12 = this.p0;
                    if (arrayList12 != null && !arrayList12.isEmpty()) {
                        for (int i = 0; i < this.p0.size(); i++) {
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                            int i2 = 0;
                            while (true) {
                                if (i2 < photo.sizes.size()) {
                                    TLRPC.PhotoSize photoSize2 = photo.sizes.get(i2);
                                    if (!(photoSize2 instanceof TLRPC.TL_photoSizeEmpty) && photoSize2.type.equals(photoSize.type)) {
                                        photoSize.location = photoSize2.location;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        }
                    }
                }
                if (photo.dc_id != 0 && (arrayList11 = this.p0) != null) {
                    int size = arrayList11.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.p0.get(i3)).location;
                        if (fileLocation != null) {
                            fileLocation.dc_id = photo.dc_id;
                            fileLocation.file_reference = photo.file_reference;
                        }
                    }
                }
                this.n0 = this.k.action.photo;
            }
        } else if (this.n == null && this.o == null) {
            TLRPC.MessageMedia s1 = s1(message);
            TLRPC.Photo photo2 = null;
            if (s1 != null && !(s1(this.k) instanceof TLRPC.TL_messageMediaEmpty)) {
                boolean z2 = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
                TLRPC.Message message2 = this.k;
                if (z2) {
                    TLRPC.Photo photo3 = s1(message2).photo;
                    if (z && ((arrayList10 = this.p0) == null || arrayList10.size() == photo3.sizes.size())) {
                        ArrayList arrayList13 = this.p0;
                        if (arrayList13 != null && !arrayList13.isEmpty()) {
                            for (int i4 = 0; i4 < this.p0.size(); i4++) {
                                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) this.p0.get(i4);
                                if (photoSize3 != null) {
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= photo3.sizes.size()) {
                                            break;
                                        }
                                        TLRPC.PhotoSize photoSize4 = photo3.sizes.get(i5);
                                        if (photoSize4 != null && !(photoSize4 instanceof TLRPC.TL_photoSizeEmpty)) {
                                            if (photoSize4.type.equals(photoSize3.type)) {
                                                photoSize3.location = photoSize4.location;
                                                break;
                                            } else if ("s".equals(photoSize3.type) && (photoSize4 instanceof TLRPC.TL_photoStrippedSize)) {
                                                this.p0.set(i4, photoSize4);
                                                break;
                                            }
                                        }
                                        i5++;
                                    }
                                }
                            }
                        }
                    } else {
                        this.p0 = new ArrayList(photo3.sizes);
                    }
                    this.n0 = s1(this.k).photo;
                    return;
                }
                boolean z4 = s1(message2) instanceof TLRPC.TL_messageMediaDocument;
                TLRPC.Message message3 = this.k;
                if (z4) {
                    TLRPC.Photo photo4 = ((TLRPC.TL_messageMediaDocument) s1(message3)).video_cover;
                    if (photo4 != null) {
                        if (z && ((arrayList9 = this.p0) == null || arrayList9.size() == photo4.sizes.size())) {
                            ArrayList arrayList14 = this.p0;
                            if (arrayList14 != null && !arrayList14.isEmpty()) {
                                for (int i6 = 0; i6 < this.p0.size(); i6++) {
                                    TLRPC.PhotoSize photoSize5 = (TLRPC.PhotoSize) this.p0.get(i6);
                                    if (photoSize5 != null) {
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= photo4.sizes.size()) {
                                                break;
                                            }
                                            TLRPC.PhotoSize photoSize6 = photo4.sizes.get(i7);
                                            if (photoSize6 != null && !(photoSize6 instanceof TLRPC.TL_photoSizeEmpty)) {
                                                if (photoSize6.type.equals(photoSize5.type)) {
                                                    photoSize5.location = photoSize6.location;
                                                    break;
                                                } else if ("s".equals(photoSize5.type) && (photoSize6 instanceof TLRPC.TL_photoStrippedSize)) {
                                                    this.p0.set(i6, photoSize6);
                                                    break;
                                                }
                                            }
                                            i7++;
                                        }
                                    }
                                }
                            }
                        } else {
                            this.p0 = new ArrayList(photo4.sizes);
                        }
                        this.n0 = photo4;
                        return;
                    }
                    TLRPC.Document L0 = L0();
                    if (k3(L0)) {
                        if (z && (arrayList8 = this.p0) != null) {
                            if (!arrayList8.isEmpty()) {
                                s6(this.p0, L0.thumbs);
                            }
                        } else {
                            ArrayList arrayList15 = new ArrayList();
                            this.p0 = arrayList15;
                            arrayList15.addAll(L0.thumbs);
                        }
                        this.n0 = L0;
                        return;
                    }
                    return;
                }
                boolean z5 = s1(message3) instanceof TLRPC.TL_messageMediaGame;
                TLRPC.Message message4 = this.k;
                if (z5) {
                    TLRPC.Document document = s1(message4).game.document;
                    if (document != null && k3(document)) {
                        if (!z) {
                            ArrayList arrayList16 = new ArrayList();
                            this.p0 = arrayList16;
                            arrayList16.addAll(document.thumbs);
                        } else {
                            ArrayList arrayList17 = this.p0;
                            if (arrayList17 != null && !arrayList17.isEmpty()) {
                                s6(this.p0, document.thumbs);
                            }
                        }
                        this.n0 = document;
                    }
                    TLRPC.Photo photo5 = s1(this.k).game.photo;
                    if (photo5 != null) {
                        if (z && (arrayList7 = this.q0) != null) {
                            if (!arrayList7.isEmpty()) {
                                s6(this.q0, photo5.sizes);
                            }
                        } else {
                            this.q0 = new ArrayList(photo5.sizes);
                        }
                        this.o0 = photo5;
                    }
                    if (this.p0 == null && (arrayList6 = this.q0) != null) {
                        this.p0 = arrayList6;
                        this.q0 = null;
                        this.n0 = this.o0;
                        this.o0 = null;
                        return;
                    }
                    return;
                } else if (s1(message4) instanceof TLRPC.TL_messageMediaWebPage) {
                    TLRPC.Photo photo6 = s1(this.k).webpage.photo;
                    TLRPC.Document document2 = s1(this.k).webpage.document;
                    if (photo6 != null) {
                        if (z && (arrayList5 = this.p0) != null) {
                            if (!arrayList5.isEmpty()) {
                                s6(this.p0, photo6.sizes);
                            }
                        } else {
                            this.p0 = new ArrayList(photo6.sizes);
                        }
                        this.n0 = photo6;
                        return;
                    } else if (document2 != null && k3(document2)) {
                        if (!z) {
                            ArrayList arrayList18 = new ArrayList();
                            this.p0 = arrayList18;
                            arrayList18.addAll(document2.thumbs);
                        } else {
                            ArrayList arrayList19 = this.p0;
                            if (arrayList19 != null && !arrayList19.isEmpty()) {
                                s6(this.p0, document2.thumbs);
                            }
                        }
                        this.n0 = document2;
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            TLRPC.Message message5 = this.k;
            if (message5 != null && (qocVar = message5.rich_message) != null) {
                TLRPC.Document b0 = b0(qocVar, TL_iv.pageBlockGroup.unwrap(qocVar.blocks));
                qoc qocVar2 = this.k.rich_message;
                if (qocVar2 != null) {
                    photo2 = X(qocVar2, TL_iv.pageBlockGroup.unwrap(qocVar2.blocks));
                }
                if (b0 != null) {
                    if (k3(b0)) {
                        if (!z) {
                            ArrayList arrayList20 = new ArrayList();
                            this.p0 = arrayList20;
                            arrayList20.addAll(b0.thumbs);
                        } else {
                            ArrayList arrayList21 = this.p0;
                            if (arrayList21 != null && !arrayList21.isEmpty()) {
                                s6(this.p0, b0.thumbs);
                            }
                        }
                        this.n0 = b0;
                        return;
                    }
                    return;
                } else if (photo2 != null) {
                    if (z && (arrayList4 = this.p0) != null) {
                        if (!arrayList4.isEmpty()) {
                            s6(this.p0, photo2.sizes);
                        }
                    } else {
                        this.p0 = new ArrayList(photo2.sizes);
                    }
                    this.n0 = photo2;
                    if (this.I1 == null) {
                        R();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            TLRPC.MessageMedia messageMedia = this.a1;
            if (messageMedia != null) {
                TLRPC.Photo photo7 = messageMedia.photo;
                TLRPC.Document document3 = messageMedia.document;
                if (photo7 != null) {
                    if (z && (arrayList3 = this.p0) != null) {
                        if (!arrayList3.isEmpty()) {
                            s6(this.p0, photo7.sizes);
                        }
                    } else {
                        this.p0 = new ArrayList(photo7.sizes);
                    }
                    this.n0 = photo7;
                } else if (document3 != null && k3(document3)) {
                    if (!z) {
                        ArrayList arrayList22 = new ArrayList();
                        this.p0 = arrayList22;
                        arrayList22.addAll(document3.thumbs);
                    } else {
                        ArrayList arrayList23 = this.p0;
                        if (arrayList23 != null && !arrayList23.isEmpty()) {
                            s6(this.p0, document3.thumbs);
                        }
                    }
                    this.n0 = document3;
                }
            } else if (this.V0 != null) {
                if (z && (arrayList2 = this.p0) != null) {
                    if (!arrayList2.isEmpty()) {
                        s6(this.p0, this.V0.sizes);
                    }
                } else {
                    this.p0 = new ArrayList(this.V0.sizes);
                }
                this.n0 = this.V0;
                if (this.I1 == null) {
                    R();
                }
            }
        } else if (TextUtils.isEmpty(this.u) && k3(this.n)) {
            if (z && (arrayList = this.p0) != null) {
                if (!arrayList.isEmpty()) {
                    s6(this.p0, this.n.thumbs);
                }
            } else {
                ArrayList arrayList24 = new ArrayList();
                this.p0 = arrayList24;
                arrayList24.addAll(this.n.thumbs);
            }
            this.n0 = this.n;
        }
    }

    public final CharSequence s2() {
        String str;
        String str2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message = this.k;
        if (message == null || (str = message.voiceTranscription) == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            SpannableString spannableString = new SpannableString(fj6.M0(2131747664, null));
            spannableString.setSpan(new zv4((byte) 2), 0, spannableString.length(), 33);
            return spannableString;
        }
        if (this.M2 && (tL_textWithEntities = this.k.translatedVoiceTranscription) != null) {
            str2 = tL_textWithEntities.text;
        } else {
            str2 = this.k.voiceTranscription;
        }
        if (!TextUtils.isEmpty(str2)) {
            return oz3.m(str2, yle.i2.getFontMetricsInt(), false, null, 0);
        }
        return str2;
    }

    public final boolean s4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        dc7 dc7Var = this.C;
        if ((dc7Var == null || !(dc7Var.k instanceof TLRPC.TL_messageEmpty)) && (messageReplyHeader = (message = this.k).reply_to) != null && messageReplyHeader.story_id != 0 && (message.flags & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean s5() {
        if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage != null && !TextUtils.isEmpty(s1(this.k).webpage.embed_url) && "YouTube".equals(s1(this.k).webpage.site_name)) {
            return true;
        }
        return false;
    }

    public final boolean t() {
        if (!y4() && !s3(this.k)) {
            if (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) {
                return true;
            }
            if (s1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                if (f5(this.k) || G4() || V2() || u4()) {
                    return false;
                }
                return true;
            } else if (T3()) {
                return true;
            }
        }
        return false;
    }

    public final android.text.SpannableStringBuilder t0(java.lang.String r18, java.lang.String r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.t0(java.lang.String, java.lang.String):android.text.SpannableStringBuilder");
    }

    public final int t1() {
        boolean z = this.y0;
        if (this.z0) {
            return (z ? 1 : 0) | 2;
        }
        return z ? 1 : 0;
    }

    public final boolean t4() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (u4() && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public final boolean u(defpackage.bxb r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.u(bxb):boolean");
    }

    public final boolean u3() {
        int i = this.D;
        if ((i == 23 || i == 24) && (this.k.media.storyItem instanceof TL_stories.TL_storyItemDeleted)) {
            return true;
        }
        return false;
    }

    public final boolean u4() {
        byte b = this.S;
        if (b == 0) {
            if (this.D != 5 && !w4(this.k)) {
                b = 2;
            } else {
                b = 1;
            }
            this.S = b;
        }
        if (b == 1) {
            return true;
        }
        return false;
    }

    public final void u5() {
        if (this.n == null && this.o != null && !this.t) {
            this.t = true;
            cn.g(this.K1).b(this.o.longValue(), new tb7(this, (byte) 0));
        }
    }

    public final void u6(boolean z) {
        ArrayList arrayList = this.n3;
        if (arrayList == null) {
            this.r3 = null;
            P2(z);
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((vff) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((xff) obj2).e(z);
            }
        }
        this.p3 = yff.a0(this.n3);
        this.q3 = yff.b0(this.n3);
        this.r3 = yff.O(this.n3);
    }

    public final boolean v(bxb bxbVar) {
        TLRPC.Message message = this.k;
        if (!message.video_processing_pending) {
            if (bxbVar != null || message.peer_id.channel_id == 0 || (bxbVar = mk7.w1(this.K1).O0(Long.valueOf(message.peer_id.channel_id))) != null) {
                if (qe2.T(bxbVar) && !bxbVar.megagroup && !bxbVar.creator) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = bxbVar.admin_rights;
                    if (tL_chatAdminRights != null) {
                        if (!tL_chatAdminRights.edit_messages && !message.out) {
                            return false;
                        }
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final String v0(boolean z) {
        return u0(L0(), z);
    }

    public final java.lang.CharSequence v1(org.telegram.tgnet.TLRPC.MessageMedia r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.v1(org.telegram.tgnet.TLRPC$MessageMedia):java.lang.CharSequence");
    }

    public final ArrayList v2() {
        d5d d5dVar;
        xjc xjcVar;
        ArrayList arrayList = new ArrayList();
        if (s1(this.k) != null && s1(this.k).webpage != null && (xjcVar = (d5dVar = s1(this.k).webpage).cached_page) != null) {
            ArrayList<TL_iv.PageBlock> arrayList2 = xjcVar.blocks;
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_iv.PageBlock pageBlock = arrayList2.get(i);
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                    for (int i2 = 0; i2 < pageblockslideshow.items.size(); i2++) {
                        arrayList.add(w1(d5dVar, pageblockslideshow.items.get(i2)));
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                    for (int i3 = 0; i3 < pageblockcollage.items.size(); i3++) {
                        arrayList.add(w1(d5dVar, pageblockcollage.items.get(i3)));
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean v3() {
        if (j1() >= 0 && !E4()) {
            int i = this.D;
            if (i == 0 || i == 2 || i == 1 || i == 3 || i == 8 || i == 9) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean w() {
        int i;
        if (o4(this.k) || (i = this.D) == 30 || i == 31 || i == 32 || i == 33 || i == 35 || i == 37 || (this.k instanceof TLRPC.TL_message_secret) || C5() || Q3() || this.D == 16 || E4() || this.k.noforwards) {
            return false;
        }
        return true;
    }

    public final dc7 w1(d5d d5dVar, TL_iv.PageBlock pageBlock) {
        TLRPC.TL_message tL_message = null;
        r2 = null;
        TLRPC.Photo photo = null;
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
            if (d5dVar.cached_page != null) {
                TLRPC.Photo photo2 = d5dVar.photo;
                if (photo2 != null && photo2.id == j) {
                    photo = photo2;
                } else {
                    int i = 0;
                    while (true) {
                        if (i >= d5dVar.cached_page.photos.size()) {
                            break;
                        }
                        TLRPC.Photo photo3 = d5dVar.cached_page.photos.get(i);
                        if (photo3.id == j) {
                            photo = photo3;
                            break;
                        }
                        i++;
                    }
                }
            }
            if (photo != d5dVar.photo) {
                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
                tL_message2.media = tL_messageMediaPhoto;
                tL_messageMediaPhoto.photo = photo;
                tL_message = tL_message2;
                tL_message.message = "";
                tL_message.realId = j1();
                tL_message.id = Utilities.b.nextInt();
                TLRPC.Message message = this.k;
                tL_message.date = message.date;
                tL_message.peer_id = message.peer_id;
                tL_message.out = message.out;
                tL_message.from_id = message.from_id;
                return new dc7(this.K1, tL_message, false, true);
            }
            return this;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            if (O0(d5dVar, pageblockvideo.video_id) != d5dVar.document) {
                tL_message = new TLRPC.TL_message();
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.document = O0(d5dVar, pageblockvideo.video_id);
            }
            return this;
        }
        tL_message.message = "";
        tL_message.realId = j1();
        tL_message.id = Utilities.b.nextInt();
        TLRPC.Message message2 = this.k;
        tL_message.date = message2.date;
        tL_message.peer_id = message2.peer_id;
        tL_message.out = message2.out;
        tL_message.from_id = message2.from_id;
        return new dc7(this.K1, tL_message, false, true);
    }

    public final boolean w3() {
        if (this.a != 0) {
            return true;
        }
        return false;
    }

    public final boolean w6(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.w6(boolean):boolean");
    }

    public final boolean x() {
        return y(I0());
    }

    public final bxb x0(AbstractMap abstractMap, sp6 sp6Var, long j) {
        bxb bxbVar;
        if (abstractMap != null) {
            bxbVar = (bxb) abstractMap.get(Long.valueOf(j));
        } else if (sp6Var != null) {
            bxbVar = (bxb) sp6Var.f(j);
        } else {
            bxbVar = null;
        }
        if (bxbVar == null) {
            return mk7.w1(this.K1).O0(Long.valueOf(j));
        }
        return bxbVar;
    }

    public final CharSequence x1(xb7 xb7Var, int[] iArr) {
        String str;
        if (this.M2 || this.G0) {
            return null;
        }
        if (this.N2) {
            return this.v;
        }
        int i = this.D;
        if (i == 19 || i == 15 || i == 13) {
            return null;
        }
        CharSequence g7 = yv1.g7(this, xb7Var, iArr);
        if (g7 == null && g4()) {
            try {
                gmc gmcVar = ((TLRPC.TL_messageMediaPoll) this.k.media).poll;
                StringBuilder sb = new StringBuilder(gmcVar.question.text);
                sb.append("\n");
                ArrayList<TLRPC.PollAnswer> arrayList = gmcVar.answers;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.PollAnswer pollAnswer = arrayList.get(i2);
                    i2++;
                    sb.append("\n🔘 ");
                    TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                    if (tL_textWithEntities == null) {
                        str = "";
                    } else {
                        str = tL_textWithEntities.text;
                    }
                    sb.append(str);
                }
                g7 = sb.toString();
            } catch (Exception unused) {
            }
        }
        if (g7 == null && U3(this.k, true)) {
            g7 = yv1.i7(0L, this, false);
        }
        if (g7 != null && oz3.d(g7)) {
            return null;
        }
        return g7;
    }

    public final void x2(ArrayList arrayList, String[] strArr, boolean z, boolean z2) {
        CharSequence charSequence;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!arrayList.isEmpty()) {
            boolean z4 = false;
            for (int i = 0; i < arrayList.size(); i++) {
                int i2 = 0;
                while (true) {
                    if (i2 >= strArr.length) {
                        break;
                    } else if (((String) arrayList.get(i)).contains(strArr[i2])) {
                        z4 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z4) {
                    break;
                }
            }
            if (z4) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < strArr.length) {
                            if (!((String) arrayList.get(i3)).contains(strArr[i4])) {
                                i4++;
                            }
                        } else {
                            arrayList.remove(i3);
                            i3--;
                            break;
                        }
                    }
                    i3++;
                }
                if (arrayList.size() > 0) {
                    Collections.sort(arrayList, new wf6((byte) 17));
                    arrayList.clear();
                    arrayList.add((String) arrayList.get(0));
                }
            }
            this.b2 = arrayList;
            if (this.k.message != null) {
                j();
                if (!TextUtils.isEmpty(this.z)) {
                    charSequence = this.z;
                } else if (K2(this.k)) {
                    charSequence = this.k.message;
                } else {
                    charSequence = this.v;
                }
                CharSequence N2 = nm.N2(charSequence, " ", "\n");
                if (z && (message = this.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.quote_text != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.k.reply_to.quote_text);
                    b(spannableStringBuilder, this.k.reply_to.quote_entities, c4(), false, false, false, 0);
                    SpannableString spannableString = new SpannableString("q ");
                    to2 to2Var = new to2(2131231980, 0);
                    to2Var.y = yle.v0(null, yle.k6, false);
                    spannableString.setSpan(to2Var, 0, 1, 33);
                    N2 = new SpannableStringBuilder(spannableString).append((CharSequence) spannableStringBuilder).append('\n').append(N2);
                }
                String charSequence2 = N2.toString();
                int length = charSequence2.length();
                int indexOf = charSequence2.toLowerCase().indexOf((String) arrayList.get(0));
                if (indexOf < 0) {
                    indexOf = 0;
                }
                if (length > 120 && z2) {
                    int max = Math.max(0, indexOf - 12);
                    int min = Math.min(length, (indexOf - max) + indexOf + 108);
                    if (max > 0) {
                        while (max < indexOf && !Character.isWhitespace(charSequence2.charAt(max))) {
                            max++;
                        }
                        while (max < indexOf && Character.isWhitespace(charSequence2.charAt(max))) {
                            max++;
                        }
                    }
                    N2 = N2.subSequence(max, min);
                    if (max > 0) {
                        N2 = new SpannableStringBuilder("…").append(N2);
                    }
                }
                this.d2 = N2;
                this.c2 = z2;
            }
        }
    }

    public final boolean x3() {
        return z3(this.k);
    }

    public final boolean x4() {
        ukc ukcVar;
        zhc zhcVar = this.k.fwd_from;
        if (zhcVar != null && (ukcVar = zhcVar.saved_from_peer) != null && ukcVar.channel_id != 0) {
            return qe2.n0(mk7.w1(this.K1).O0(Long.valueOf(this.k.fwd_from.saved_from_peer.channel_id)));
        }
        return false;
    }

    public final void x5() {
        iic iicVar = this.k.reactions;
        if (iicVar != null && iicVar.recent_reactions != null) {
            boolean z = false;
            for (int i = 0; i < this.k.reactions.recent_reactions.size(); i++) {
                if (this.k.reactions.recent_reactions.get(i).unread) {
                    this.k.reactions.recent_reactions.get(i).unread = false;
                    z = true;
                }
            }
            if (z) {
                int i2 = this.K1;
                cn7 c0 = cn7.c0(i2);
                TLRPC.Message message = this.k;
                c0.L(new ql7(c0, message.dialog_id, j2(i2, message, false, false), this.k.id, (byte) 7));
            }
        }
    }

    public final long y0() {
        ukc ukcVar = this.k.peer_id;
        if (ukcVar instanceof jlc) {
            return ukcVar.chat_id;
        }
        if (ukcVar instanceof hlc) {
            return ukcVar.channel_id;
        }
        return 0L;
    }

    public final String y1() {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            return L0.mime_type;
        }
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
        TLRPC.Message message = this.k;
        if (z) {
            z4d z4dVar = ((TLRPC.TL_messageMediaInvoice) s1(message)).webPhoto;
            if (z4dVar != null) {
                return z4dVar.mime_type;
            }
            return "";
        } else if (s1(message) instanceof TLRPC.TL_messageMediaPhoto) {
            return "image/jpeg";
        } else {
            if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage.photo != null) {
                return "image/jpeg";
            }
            return "";
        }
    }

    public final boolean y2() {
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        if (z) {
            if (s1(message).photo == null || !s1(this.k).photo.has_stickers) {
                return false;
            }
            return true;
        } else if (!(s1(message) instanceof TLRPC.TL_messageMediaDocument)) {
            return false;
        } else {
            return j3(s1(this.k).document);
        }
    }

    public final boolean y3() {
        zhc zhcVar;
        TLRPC.Message message = this.k;
        ukc ukcVar = message.from_id;
        if ((ukcVar instanceof hlc) && (zhcVar = message.fwd_from) != null && zhcVar.channel_post != 0) {
            ukc ukcVar2 = zhcVar.saved_from_peer;
            if ((ukcVar2 instanceof hlc) && ukcVar.channel_id == ukcVar2.channel_id) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean y4() {
        int i;
        TLRPC.Message message = this.k;
        if (message instanceof TLRPC.TL_message_secret) {
            if ((((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || H3(this.k)) && (i = this.k.ttl) > 0 && i <= 60) || f5(this.k) || u4() || Z4(this.k)) {
                return true;
            }
            return false;
        } else if ((message instanceof TLRPC.TL_message) && s1(message) != null && s1(this.k).ttl_seconds != 0 && ((s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument))) {
            return true;
        } else {
            return false;
        }
    }

    public final void y5() {
        boolean z;
        int i;
        iic iicVar;
        CharSequence m;
        boolean z2;
        boolean z4;
        zuc zucVar;
        TLRPC.Message message;
        if (!this.G0) {
            this.x0 = 0;
            this.r2 = null;
            ArrayList arrayList = new ArrayList();
            boolean i6 = i6();
            this.P2 = i6;
            if (!i6 && (message = this.k) != null) {
                TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                    if (tL_replyInlineMarkup.rows != null) {
                        for (int i2 = 0; i2 < tL_replyInlineMarkup.rows.size(); i2++) {
                            ArrayList<TL_keyboard.KeyboardInlineButton> arrayList2 = tL_replyInlineMarkup.rows.get(i2).buttons;
                            ds0[] ds0VarArr = new ds0[arrayList2.size()];
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ds0VarArr[i3] = new ds0(arrayList2.get(i3));
                            }
                            arrayList.add(ds0VarArr);
                        }
                    }
                }
            }
            TLRPC.Message message2 = this.k;
            if (message2 != null && (zucVar = message2.suggested_post) != null && !zucVar.rejected && !zucVar.accepted && !A4() && !B4()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                long e = t9f.h(this.K1).e();
                long n = gj3.n(this.k.saved_peer_id);
                long n2 = gj3.n(this.k.from_id);
                if (e == n) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (n == n2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z2 ? !z4 : z4) {
                    z = false;
                }
            }
            if (z) {
                if (!arrayList.isEmpty()) {
                    i = 1 << (arrayList.size() - 1);
                } else {
                    i = 0;
                }
                arrayList.add(new cs0[]{new es0(1, 2131746619, 2131231091), new es0(2, 2131746620, 2131231090)});
                arrayList.add(new cs0[]{new es0(3, 2131746618, 2131231092)});
            } else {
                i = 0;
            }
            if (!arrayList.isEmpty()) {
                this.r2 = new ne((cs0[][]) arrayList.toArray(new cs0[arrayList.size()]), i, (byte) 2);
            }
            ne neVar = this.r2;
            if ((neVar != null && !A2()) || ((iicVar = this.k.reactions) != null && !iicVar.results.isEmpty())) {
                yle.N();
                StringBuilder sb = this.F0;
                if (sb == null) {
                    this.F0 = new StringBuilder();
                } else {
                    sb.setLength(0);
                }
            }
            if (neVar != null) {
                cs0[][] cs0VarArr = (cs0[][]) neVar.c;
                if (!A2()) {
                    for (int i4 = 0; i4 < cs0VarArr.length; i4++) {
                        int length = cs0VarArr[i4].length;
                        int i5 = 0;
                        for (int i7 = 0; i7 < length; i7++) {
                            cs0 cs0Var = cs0VarArr[i4][i7];
                            StringBuilder sb2 = this.F0;
                            sb2.append(i4);
                            sb2.append(i7);
                            if ((cs0Var instanceof ds0) && hmd.c(((ds0) cs0Var).a, TL_keyboard.TL_inlineButtonTypeBuy.class) && (s1(this.k).flags & 4) != 0) {
                                m = fj6.M0(2131746914, null);
                            } else {
                                String d = cs0Var.d();
                                if (d == null) {
                                    d = "";
                                }
                                m = oz3.m(d, yle.q2.getFontMetricsInt(), false, null, 0);
                            }
                            StaticLayout staticLayout = new StaticLayout(m, yle.q2, nm.M(2000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            if (staticLayout.getLineCount() > 0) {
                                float lineWidth = staticLayout.getLineWidth(0);
                                float lineLeft = staticLayout.getLineLeft(0);
                                if (lineLeft < lineWidth) {
                                    lineWidth -= lineLeft;
                                }
                                if (cs0Var.c() != 0) {
                                    lineWidth += nm.M(36.0f);
                                }
                                if (cs0Var.b() != 0) {
                                    lineWidth += nm.M(36.0f);
                                }
                                i5 = zt6.e(4.0f, (int) Math.ceil(lineWidth), i5);
                            }
                        }
                        this.x0 = Math.max(this.x0, ((length - 1) * nm.M(5.0f)) + ((nm.M(12.0f) + i5) * length));
                    }
                }
            }
        }
    }

    public final boolean z() {
        if (q3(this.k)) {
            return false;
        }
        TLRPC.Message message = this.k;
        if (message instanceof TLRPC.TL_messageService) {
            return message.reactions_are_possible;
        }
        return true;
    }

    public final ArrayList z0() {
        ArrayList arrayList = new ArrayList();
        if (this.k.reactions != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (this.k.reactions.results.get(i).chosen) {
                    arrayList.add(af9.e(this.k.reactions.results.get(i).reaction));
                }
            }
        }
        return arrayList;
    }

    public final boolean z2() {
        TLRPC.Message message;
        if (apa.B0 && !c4() && !this.Y2 && this.D != 27 && !E4() && (message = this.k) != null && !message.isThreadMessage) {
            byte b = this.b3;
            if (b == 0) {
                if (B5()) {
                    b = 2;
                } else {
                    b = 1;
                }
                this.b3 = b;
            }
            if ((b == 2 || E0(this.k) > 0) && !d3()) {
                if (this.G != null || d1() != 0 || this.k.post) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean z5() {
        xff xffVar;
        if (P2(true) && (xffVar = this.p3) != null) {
            return xffVar.b();
        }
        return this.z0;
    }

    public dc7(int i, TLRPC.Message message, String str, String str2, String str3, boolean z, boolean z2, boolean z4, boolean z5) {
        this.D = 1000;
        this.U = vb2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        this.a = z ? (byte) 2 : (byte) 1;
        this.K1 = i;
        this.b = str2;
        this.c = str3;
        this.v = str;
        this.k = message;
        this.f = z2;
        this.g = z4;
        this.i = z5;
    }

    public dc7(int i, TLRPC.Message message, boolean z, boolean z2) {
        this(i, message, null, null, null, null, null, z, z2, 0L);
    }

    public dc7(int i, TLRPC.Message message, dc7 dc7Var, boolean z, boolean z2) {
        this(i, message, dc7Var, null, null, null, null, z, z2, 0L);
    }

    public dc7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2) {
        this(i, message, abstractMap, abstractMap2, z, z2, 0L);
    }

    public dc7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2, long j) {
        this(i, message, null, abstractMap, abstractMap2, null, null, z, z2, j);
    }

    public dc7(int i, TLRPC.Message message, sp6 sp6Var, sp6 sp6Var2, boolean z, boolean z2) {
        this(i, message, null, null, null, sp6Var, sp6Var2, z, z2, 0L, false, false, false, 0);
    }

    public dc7(int i, TLRPC.Message message, dc7 dc7Var, AbstractMap abstractMap, AbstractMap abstractMap2, sp6 sp6Var, sp6 sp6Var2, boolean z, boolean z2, long j) {
        this(i, message, dc7Var, abstractMap, abstractMap2, sp6Var, sp6Var2, z, z2, j, false, false, false, 0);
    }

    public dc7(int i, TLRPC.Message message, dc7 dc7Var, AbstractMap abstractMap, AbstractMap abstractMap2, sp6 sp6Var, sp6 sp6Var2, boolean z, boolean z2, long j, boolean z4, boolean z5, boolean z6, int i2) {
        AbstractMap abstractMap3;
        sp6 sp6Var3;
        ?? r15;
        TextPaint textPaint;
        this.D = 1000;
        this.U = vb2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        yle.N();
        this.k2 = z4;
        this.l2 = z5;
        this.o2 = z6 || E0(message) == t9f.h(i).e();
        this.q2 = i2;
        this.K1 = i;
        this.k = message;
        this.C = dc7Var;
        this.T = j;
        this.n1 = !message.out && message.unread;
        TLRPC.Message message2 = message.replyMessage;
        if (message2 != null) {
            sp6Var3 = sp6Var;
            r15 = 0;
            abstractMap3 = abstractMap;
            this.C = new dc7(i, message2, null, abstractMap3, abstractMap2, sp6Var3, sp6Var2, false, z2, j);
        } else {
            abstractMap3 = abstractMap;
            sp6Var3 = sp6Var;
            r15 = 0;
        }
        ukc ukcVar = message.from_id;
        if (ukcVar instanceof llc) {
            m2(abstractMap3, sp6Var3, ukcVar.user_id);
        }
        if (!K2(message)) {
            if (message.voiceTranscription != null && !message.voiceTranscriptionLocal && message.voiceTranscriptionId == 0 && message.voiceTranscriptionFinal && message.voiceTranscriptionRated) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionOpen = r15;
                message.voiceTranscriptionFinal = r15;
                message.voiceTranscriptionRated = r15;
                message.voiceTranscriptionExpanded = r15;
            }
        } else if (!message.voiceTranscriptionLocal || message.voiceTranscription == null) {
            if (message.message.equals(message.voiceTranscription) && message.voiceTranscriptionFinal) {
                message.voiceTranscriptionWords = W5(message);
            } else {
                boolean z7 = message.voiceTranscription == null ? true : r15;
                message.voiceTranscription = message.message;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionRated = true;
                message.voiceTranscriptionId = 0L;
                message.voiceTranscriptionWords = W5(message);
                if (z7 && !message.voiceTranscriptionExpanded) {
                    message.voiceTranscriptionOpen = true;
                }
            }
        }
        r6(abstractMap3, abstractMap2, sp6Var3, sp6Var2);
        b6();
        if (z) {
            mk7.w1(i).o4.b(this.k);
            w6(r15);
        }
        y5();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(this.k.date * 1000);
        int i3 = gregorianCalendar.get(6);
        int i4 = gregorianCalendar.get(1);
        int i5 = gregorianCalendar.get(2);
        Integer valueOf = Integer.valueOf(i4);
        Integer valueOf2 = Integer.valueOf(i5);
        Integer valueOf3 = Integer.valueOf(i3);
        Object[] objArr = new Object[3];
        objArr[r15] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = valueOf3;
        this.W = String.format("%d_%02d_%02d", objArr);
        this.X = (i3 * 1000000) + (i5 * 10000) + i4;
        Integer valueOf4 = Integer.valueOf(i4);
        Integer valueOf5 = Integer.valueOf(i5);
        Object[] objArr2 = new Object[2];
        objArr2[r15] = valueOf4;
        objArr2[1] = valueOf5;
        this.Y = String.format("%d_%02d", objArr2);
        Q(r15);
        l0();
        if (z) {
            if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                textPaint = yle.r2;
            } else {
                textPaint = yle.i2;
            }
            int[] iArr = i() ? new int[1] : null;
            CharSequence m = oz3.m(this.v, textPaint.getFontMetricsInt(), r15, iArr, r15);
            this.v = m;
            Spannable P5 = P5(m, textPaint.getFontMetricsInt());
            this.v = P5;
            if (iArr != null && iArr[r15] > 1) {
                S5(P5, iArr);
            }
            I(iArr);
            H();
            b6();
            TLRPC.Document L0 = L0();
            if (L0 != null) {
                this.H1 = bt3.f(L0, yle.Wc, 1.0f, null);
            }
        }
        this.S1 = z;
        s0(r15);
        if (z2) {
            L(true);
        }
    }

    public dc7(int i, TL_stories.StoryItem storyItem) {
        this.D = 1000;
        this.U = vb2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        this.K1 = i;
        this.l = storyItem;
        if (storyItem != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            this.k = tL_message;
            tL_message.id = storyItem.messageId;
            tL_message.realId = storyItem.id;
            tL_message.date = storyItem.date;
            tL_message.dialog_id = storyItem.dialogId;
            tL_message.message = storyItem.caption;
            tL_message.entities = storyItem.entities;
            tL_message.media = storyItem.media;
            tL_message.attachPath = storyItem.attachPath;
        }
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
    }
}
